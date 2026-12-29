package com.speedchecker.android.sdk.Models.Config;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AlarmWakeupIntervalPerApp {

    @JQ1(RemoteConfigConstants.RequestFieldKey.APP_ID)
    private String appId;

    @JQ1("value")
    private Long value;

    public String getAppId() {
        return this.appId;
    }

    public Long getValue() {
        return this.value;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setValue(Long l) {
        this.value = l;
    }

    public String toString() {
        return "AlarmWakeupIntervalPerApp{appId='" + this.appId + "', value=" + this.value + '}';
    }
}
