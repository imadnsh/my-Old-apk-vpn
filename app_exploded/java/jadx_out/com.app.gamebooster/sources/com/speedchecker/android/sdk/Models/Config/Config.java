package com.speedchecker.android.sdk.Models.Config;

import android.content.Context;
import java.util.List;
import p000.AbstractC10684dr2;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class Config {

    @JQ1("checkInterval")
    private long checkInterval;

    @JQ1("disabledGDPRApps")
    public List<String> disabledGDPRApps;

    @JQ1("jobs")
    private List<Job> jobs;

    @JQ1("lastModified")
    private long lastModified;

    @JQ1("launchJobs")
    public List<LaunchJob> launchJobs;

    @JQ1("maxMobileMB")
    private long maxMobileMB;

    @JQ1("maxMobileMBPerApp")
    private List<MaxMobileMBPerApp> maxMobileMBPerApp;

    @JQ1("minBatteryPercent")
    public Integer minBatteryPercent;

    @JQ1("nonAppIspMb")
    public Long nonAppIspMb;

    @JQ1("sendAdID")
    private boolean sendAdID;

    @JQ1("sendSignalStrengthDetails")
    public boolean sendSignalStrengthDetails;

    @JQ1("settings")
    private Settings settings;

    @JQ1("smTrafficMb")
    public Long smTrafficMb;

    @JQ1("version")
    private long version;

    public Config() {
        this.sendAdID = false;
        this.jobs = null;
        this.launchJobs = null;
        this.settings = null;
        this.maxMobileMBPerApp = null;
        this.disabledGDPRApps = null;
        this.sendSignalStrengthDetails = false;
    }

    public long getCheckInterval() {
        return this.checkInterval;
    }

    public List<Job> getJobs() {
        return this.jobs;
    }

    public long getLastModified() {
        return this.lastModified;
    }

    public LaunchJob getLaunchJob(Context context) {
        String packageName = context.getPackageName();
        List<LaunchJob> list = this.launchJobs;
        if (list == null) {
            return null;
        }
        for (LaunchJob launchJob : list) {
            for (String str : launchJob.appIds) {
                if ((str != null && str.contentEquals(packageName)) || (AbstractC10684dr2.m28924b() && "<FREE>".equals(str))) {
                    return launchJob;
                }
            }
        }
        return null;
    }

    public long getMaxMobileMB() {
        return this.maxMobileMB;
    }

    public List<MaxMobileMBPerApp> getMaxMobileMBPerApp() {
        return this.maxMobileMBPerApp;
    }

    public String getServersUrl(Context context) {
        Settings settings = this.settings;
        if (settings == null || settings.getGetServers() == null || this.settings.getGetServers().getUrl(context) == null) {
            return null;
        }
        return this.settings.getGetServers().getUrl(context);
    }

    public Settings getSettings() {
        return this.settings;
    }

    public long getVersion() {
        return this.version;
    }

    public boolean isLocationOptional(String str) {
        if (getSettings() == null || getSettings().getGeneral() == null) {
            return false;
        }
        return getSettings().getGeneral().isLocationOptional(str);
    }

    public boolean isOptionalLocationAllowedByCountry(String str) {
        if (getSettings() == null || getSettings().getGeneral() == null) {
            return true;
        }
        return getSettings().getGeneral().isLocationOptionalCountryAllowed(str);
    }

    public boolean isSendAdID() {
        return this.sendAdID;
    }

    public void setCheckInterval(long j) {
        this.checkInterval = j;
    }

    public void setJobs(List<Job> list) {
        this.jobs = list;
    }

    public void setLastModified(long j) {
        this.lastModified = j;
    }

    public void setMaxMobileMB(long j) {
        this.maxMobileMB = j;
    }

    public void setMaxMobileMBPerApp(List<MaxMobileMBPerApp> list) {
        this.maxMobileMBPerApp = list;
    }

    public void setSendAdID(boolean z) {
        this.sendAdID = z;
    }

    public void setSettings(Settings settings) {
        this.settings = settings;
    }

    public void setVersion(long j) {
        this.version = j;
    }

    public String toString() {
        return "Config{version=" + this.version + ", lastModified=" + this.lastModified + ", checkInterval=" + this.checkInterval + ", maxMobileMB=" + this.maxMobileMB + ", sendAdID=" + this.sendAdID + ", jobs=" + this.jobs + ", settings=" + this.settings + ", maxMobileMBPerApp=" + this.maxMobileMBPerApp + '}';
    }

    public Config(long j, long j2, long j3, boolean z, long j4, List<Job> list, Settings settings) {
        this.launchJobs = null;
        this.maxMobileMBPerApp = null;
        this.disabledGDPRApps = null;
        this.sendSignalStrengthDetails = false;
        this.version = j;
        this.lastModified = j2;
        this.checkInterval = j3;
        this.maxMobileMB = j4;
        this.sendAdID = z;
        this.jobs = list;
        this.settings = settings;
    }
}
