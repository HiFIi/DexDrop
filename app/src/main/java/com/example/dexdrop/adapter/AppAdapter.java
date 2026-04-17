package io.hifii.dexdrop.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import io.hifii.dexdrop.R;
import com.example.dexdrop.model.AppModel;
import io.hifii.dexdrop.ui.views.HeaderTextView;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class AppAdapter extends RecyclerView.Adapter<AppAdapter.AppViewHolder> {
    public interface OnDownloadClickListener {
        void onDownloadClick(AppModel app, int position);
    }

    private final List<AppModel> appList;
    private final OnDownloadClickListener downloadClickListener;

    public AppAdapter(List<AppModel> appList, OnDownloadClickListener downloadClickListener) {
        this.appList = appList;
        this.downloadClickListener = downloadClickListener;
    }

    @NonNull
    @Override
    public AppViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.item_app_card, parent, false);
        return new AppViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppViewHolder holder, int position) {
        AppModel app = appList.get(position);
        holder.nameView.setText(app.getName());
        
        String version = app.getVersionName();
        holder.versionView.setText(version != null ? version : "Latest");
        
        holder.downloadBtn.setEnabled(app.getApkUrl() != null);
        holder.downloadBtn.setOnClickListener(v -> downloadClickListener.onDownloadClick(app, position));
    }

    @Override
    public int getItemCount() {
        return appList.size();
    }

    public void updateApp(int position) {
        notifyItemChanged(position);
    }

    static class AppViewHolder extends RecyclerView.ViewHolder {
        HeaderTextView nameView;
        HeaderTextView versionView;
        Button downloadBtn;
        AppViewHolder(@NonNull View itemView) {
            super(itemView);
            nameView = itemView.findViewById(R.id.app_name);
            versionView = itemView.findViewById(R.id.app_version);
            downloadBtn = itemView.findViewById(R.id.download_btn);
        }
    }
}
