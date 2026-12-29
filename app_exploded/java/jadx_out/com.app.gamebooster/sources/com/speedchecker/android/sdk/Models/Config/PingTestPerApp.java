package com.speedchecker.android.sdk.Models.Config;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class PingTestPerApp {

    @JQ1(RemoteConfigConstants.RequestFieldKey.APP_ID)
    private String appId;

    @JQ1("intervalSeconds")
    private Long intervalSeconds = 30L;

    public String getAppId() {
        return this.appId;
    }

    public Long getIntervalSeconds() {
        return this.intervalSeconds;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setIntervalSeconds(Long l) {
        this.intervalSeconds = l;
    }

    public String toString() {
        return "PingTestPerApp{appId='" + this.appId + "', intervalSeconds=" + this.intervalSeconds + '}';
    }
}
