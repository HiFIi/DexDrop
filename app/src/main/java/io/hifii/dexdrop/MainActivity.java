package io.hifii.dexdrop;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.example.dexdrop.model.AppModel;
import com.example.dexdrop.model.AppRepository;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import io.hifii.dexdrop.adapter.AppAdapter;
import io.hifii.dexdrop.ui.animation.fluidgradient.CustomizableFluidGradient;
import io.hifii.dexdrop.ui.views.HeaderTextView;

public class MainActivity extends AppCompatActivity {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static final String UPDATE_URL = "https://hifii.github.io/updates.json";

    private AppAdapter appAdapter;
    private List<AppModel> appList;
    private CustomizableFluidGradient cfg;
    
    private MaterialCardView latestUpdateCard;
    private HeaderTextView updateDetailText;
    private Button btnDownloadLatest;
    private ProgressBar loadingProgress;
    private String latestApkUrl;

    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    setupBackgroundCheck();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        checkNotificationPermission();

        cfg = findViewById(R.id.cfg);
        if (cfg != null) {
            cfg.setAnimationType(CustomizableFluidGradient.AnimationType.FAST_DYNAMIC_FLUID);
        }

        // --- App List Setup ---
        appList = new java.util.ArrayList<>(AppRepository.getAppList());
        RecyclerView recyclerView = findViewById(R.id.appRecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        appAdapter = new AppAdapter(appList, (app, position) -> startDownload(app.getApkUrl()));
        recyclerView.setAdapter(appAdapter);

        // --- UI Elements ---
        latestUpdateCard = findViewById(R.id.latestUpdateCard);
        updateDetailText = findViewById(R.id.updateDetailText);
        btnDownloadLatest = findViewById(R.id.btnDownloadLatest);
        loadingProgress = findViewById(R.id.loadingProgress);
        
        findViewById(R.id.btnRefresh).setOnClickListener(v -> syncFromGitHub());
        btnDownloadLatest.setOnClickListener(v -> startDownload(latestApkUrl));

        syncFromGitHub();
        setupBackgroundCheck();
    }

    private void checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) !=
                    PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }
    }

    private void setupBackgroundCheck() {
        Constraints constraints = new Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build();

        PeriodicWorkRequest workRequest = new PeriodicWorkRequest.Builder(
                io.hifii.dexdrop.worker.BuildCheckWorker.class,
                15, java.util.concurrent.TimeUnit.MINUTES)
                .setConstraints(constraints)
                .build();

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
                "BuildCheck",
                ExistingPeriodicWorkPolicy.KEEP,
                workRequest);
    }

    private void syncFromGitHub() {
        loadingProgress.setVisibility(View.VISIBLE);
        executor.execute(() -> {
            try {
                JSONArray array = fetchUpdates();
                
                JSONObject latest = null;
                int latestVersionCode = -1;

                for (int i = 0; i < array.length(); i++) {
                    JSONObject obj = array.getJSONObject(i);
                    String appName = obj.optString("name");
                    String versionName = obj.optString("versionName");
                    String apkUrl = obj.optString("apkUrl");
                    int versionCode = obj.optInt("versionCode", -1);

                    // Update local list
                    for (AppModel app : appList) {
                        if (app.getName().equalsIgnoreCase(appName)) {
                            app.setVersionName(versionName);
                            app.setApkUrl(apkUrl);
                        }
                    }

                    if (versionCode > latestVersionCode) {
                        latestVersionCode = versionCode;
                        latest = obj;
                    }
                }

                JSONObject finalLatest = latest;
                int finalLatestVersionCode = latestVersionCode;
                
                runOnUiThread(() -> {
                    loadingProgress.setVisibility(View.GONE);
                    appAdapter.notifyDataSetChanged();
                    
                    if (finalLatest != null && finalLatestVersionCode > BuildConfig.VERSION_CODE) {
                        showLatestUpdateHighlight(finalLatest);
                    }
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    loadingProgress.setVisibility(View.GONE);
                    Toast.makeText(this, "Failed to reach GitHub", Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void showLatestUpdateHighlight(JSONObject update) {
        String versionName = update.optString("versionName");
        latestApkUrl = update.optString("apkUrl");
        
        updateDetailText.setText("Version " + versionName + " is now available.");
        latestUpdateCard.setVisibility(View.VISIBLE);
        
        // Also show the traditional dialog
        showUpdateDialog(latestApkUrl, update.optString("changelog"), versionName);
    }

    private JSONArray fetchUpdates() throws Exception {
        URL url = new URL(UPDATE_URL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setConnectTimeout(5000);
        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) sb.append(line);
        return new JSONArray(sb.toString());
    }

    private void showUpdateDialog(String apkUrl, String changelog, String versionName) {
        if (isFinishing()) return;
        View view = getLayoutInflater().inflate(R.layout.dialog_changelog, null);
        ((TextView) view.findViewById(R.id.dialog_title)).setText("New Drop Available");
        ((TextView) view.findViewById(R.id.dialog_version)).setText("Version: " + versionName);
        ((TextView) view.findViewById(R.id.changelog_container)).setText(changelog);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setView(view)
                .setCancelable(true)
                .create();

        view.findViewById(R.id.btn_later).setOnClickListener(v -> dialog.dismiss());
        view.findViewById(R.id.btn_update).setOnClickListener(v -> {
            dialog.dismiss();
            startDownload(apkUrl);
        });
        dialog.show();
    }

    private void startDownload(String apkUrl) {
        if (apkUrl == null || apkUrl.isEmpty()) {
            Toast.makeText(this, "Link not available", Toast.LENGTH_SHORT).show();
            return;
        }
        Toast.makeText(this, "Fetching build from GitHub...", Toast.LENGTH_LONG).show();
        // Here you would trigger actual download logic or open in browser
        System.out.println("Downloading: " + apkUrl);
    }
}