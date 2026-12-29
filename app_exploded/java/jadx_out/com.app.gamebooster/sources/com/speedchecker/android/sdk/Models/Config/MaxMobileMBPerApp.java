package com.speedchecker.android.sdk.Models.Config;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class MaxMobileMBPerApp {

    @JQ1(RemoteConfigConstants.RequestFieldKey.APP_ID)
    private String appId;

    @JQ1("limit")
    private Long limit;

    public String getAppId() {
        return this.appId;
    }

    public Long getLimit() {
        return this.limit;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setLimit(Long l) {
        this.limit = l;
    }

    public String toString() {
        return "MaxMobileMBPerApp{appId='" + this.appId + "', limit=" + this.limit + '}';
    }
}
