package com.speedchecker.android.sdk.Models.Probe;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class SpeedTestCmd {

    @JQ1("СonnectTimeout")
    private Integer connectTimeout;

    @JQ1("DownloadTime")
    private Integer downloadTime;

    @JQ1("SampleInterval")
    private Integer sampleInterval;

    @JQ1("UploadThreads")
    private Integer uploadThreads;

    @JQ1("UploadTime")
    private Integer uploadTime;

    @JQ1("DynamicThreads")
    private Boolean useDynamicThreads;

    @JQ1("SimServers")
    private List<ServerSpeedTestCmd> simServers = new ArrayList();

    @JQ1("WifiServers")
    private List<ServerSpeedTestCmd> wifiServers = new ArrayList();

    @JQ1("UseRoaming")
    private Boolean useRoaming = Boolean.FALSE;

    @JQ1("PingCount")
    private Integer pingCount = 3;

    @JQ1("DownloadThreads")
    private Integer downloadThreads = 3;

    public SpeedTestCmd() {
        Integer valueOf = Integer.valueOf(UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL);
        this.downloadTime = valueOf;
        this.uploadThreads = 3;
        this.uploadTime = valueOf;
        this.connectTimeout = 10000;
        this.sampleInterval = 100;
        this.useDynamicThreads = Boolean.TRUE;
    }

    public Integer getConnectTimeout() {
        return this.connectTimeout;
    }

    public Integer getDownloadThreads() {
        Integer num = this.downloadThreads;
        return Integer.valueOf(num != null ? num.intValue() : 3);
    }

    public Integer getDownloadTime() {
        Integer num = this.downloadTime;
        return Integer.valueOf(num != null ? num.intValue() : UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL);
    }

    public Integer getPingCount() {
        Integer num = this.pingCount;
        return Integer.valueOf(num != null ? num.intValue() : 3);
    }

    public Integer getSampleInterval() {
        Integer num = this.sampleInterval;
        return Integer.valueOf(num != null ? num.intValue() : 100);
    }

    public List<ServerSpeedTestCmd> getSimServers() {
        return this.simServers;
    }

    public Integer getUploadThreads() {
        Integer num = this.uploadThreads;
        return Integer.valueOf(num != null ? num.intValue() : 3);
    }

    public Integer getUploadTime() {
        Integer num = this.uploadTime;
        return Integer.valueOf(num != null ? num.intValue() : UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL);
    }

    public Boolean getUseDynamicThreads() {
        Boolean bool = this.useDynamicThreads;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : true);
    }

    public Boolean getUseRoaming() {
        Boolean bool = this.useRoaming;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    public List<ServerSpeedTestCmd> getWifiServers() {
        return this.wifiServers;
    }

    public void setConnectTimeout(Integer num) {
        this.connectTimeout = num;
    }

    public void setDownloadThreads(Integer num) {
        this.downloadThreads = num;
    }

    public void setDownloadTime(Integer num) {
        this.downloadTime = num;
    }

    public void setPingCount(Integer num) {
        this.pingCount = num;
    }

    public void setSampleInterval(Integer num) {
        this.sampleInterval = num;
    }

    public void setSimServers(List<ServerSpeedTestCmd> list) {
        this.simServers = list;
    }

    public void setUploadThreads(Integer num) {
        this.uploadThreads = num;
    }

    public void setUploadTime(Integer num) {
        this.uploadTime = num;
    }

    public void setUseRoaming(Boolean bool) {
        this.useRoaming = bool;
    }

    public void setWifiServers(List<ServerSpeedTestCmd> list) {
        this.wifiServers = list;
    }
}
