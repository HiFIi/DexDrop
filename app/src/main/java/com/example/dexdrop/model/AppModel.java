package com.example.dexdrop.model;

import androidx.annotation.Nullable;

public class AppModel {
    private final String name;
    private final String repoName;
    private String branch;
    private AppBuildStatus status;
    private int progress;
    @Nullable
    private String apkUrl;
    @Nullable
    private String versionName;

    public AppModel(String name, String repoName) {
        this(name, repoName, "main", AppBuildStatus.IDLE, null);
    }

    public AppModel(String name, String repoName, String branch, AppBuildStatus status, @Nullable String apkUrl) {
        this.name = name;
        this.repoName = repoName;
        this.branch = branch;
        this.status = status;
        this.progress = 0;
        this.apkUrl = apkUrl;
    }

    public String getName() { return name; }
    public String getRepoName() { return repoName; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public AppBuildStatus getStatus() { return status; }
    public void setStatus(AppBuildStatus status) { this.status = status; }
    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }
    @Nullable
    public String getApkUrl() { return apkUrl; }
    public void setApkUrl(@Nullable String apkUrl) { this.apkUrl = apkUrl; }
    @Nullable
    public String getVersionName() { return versionName; }
    public void setVersionName(@Nullable String versionName) { this.versionName = versionName; }
}

