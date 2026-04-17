package io.hifii.dexdrop.worker;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import io.hifii.dexdrop.BuildConfig;
import io.hifii.dexdrop.MainActivity;
import io.hifii.dexdrop.R;

public class BuildCheckWorker extends Worker {
    private static final String UPDATE_URL = "https://hifii.github.io/updates.json";
    private static final String CHANNEL_ID = "dexdrop_updates";

    public BuildCheckWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        try {
            JSONArray array = fetchUpdates();
            int latestVersionCode = -1;
            JSONObject latest = null;

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                int versionCode = obj.optInt("versionCode", -1);
                if (versionCode > latestVersionCode) {
                    latestVersionCode = versionCode;
                    latest = obj;
                }
            }

            if (latest != null && latestVersionCode > BuildConfig.VERSION_CODE) {
                showNotification(
                        "New Build Available!",
                        "Version " + latest.optString("versionName") + " has been dropped."
                );
            }

            return Result.success();
        } catch (Exception e) {
            return Result.retry();
        }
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

    private void showNotification(String title, String message) {
        NotificationManager manager = (NotificationManager) getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "DexDrop Updates", NotificationManager.IMPORTANCE_HIGH);
            manager.createNotificationChannel(channel);
        }

        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(getApplicationContext(), 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_tab_updates)
                .setContentTitle(title)
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent);

        manager.notify(1, builder.build());
    }
}
