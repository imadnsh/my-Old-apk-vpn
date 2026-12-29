package com.speedchecker.android.sdk.Public.Model;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class SDKState {
    Long lastConfigSpeedTestTimestamp;

    public Long getLastConfigSpeedTestTimestamp() {
        return this.lastConfigSpeedTestTimestamp;
    }

    public void setLastConfigSpeedTestTimestamp(Long l) {
        if (l.longValue() < 0) {
            l = null;
        }
        this.lastConfigSpeedTestTimestamp = l;
    }
}
