package com.speedchecker.android.sdk.Models.Config;

import android.content.Context;
import com.speedchecker.android.sdk.Models.LocationHelperType;
import java.util.List;
import p000.AbstractC0804Lz;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class LocationHelper {

    @JQ1("minValidAccuracy")
    private Integer minValidAccuracy = 100;

    @JQ1("maxValidAccuracy")
    private Integer maxValidAccuracy = 500;

    @JQ1("maxValidTimeMs")
    private Integer maxValidTimeMs = 60000;

    @JQ1("locationTimeout")
    private Integer locationTimeout = 10000;

    @JQ1("type")
    private String type = LocationHelperType.SC_MAIN;

    @JQ1("appIds")
    private List<String> appIds = null;

    private boolean allowForAppId(Context context) {
        if (getAppIds() != null && !getAppIds().isEmpty()) {
            String packageName = context.getApplicationContext().getPackageName();
            for (String str : getAppIds()) {
                if (str != null && str.contentEquals(packageName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<String> getAppIds() {
        return this.appIds;
    }

    public Integer getLocationTimeout(Context context) {
        return Integer.valueOf((this.locationTimeout == null || !allowForAppId(context)) ? 10000 : this.locationTimeout.intValue());
    }

    public int getMaxAccuracy(Context context) {
        if (this.maxValidAccuracy == null || !allowForAppId(context)) {
            return 500;
        }
        return this.maxValidAccuracy.intValue();
    }

    public Integer getMaxValidTimeMs(Context context) {
        return Integer.valueOf((this.maxValidTimeMs == null || !allowForAppId(context)) ? 60000 : this.maxValidTimeMs.intValue());
    }

    public int getMinAccuracy(Context context) {
        if (this.minValidAccuracy == null || !allowForAppId(context)) {
            return 100;
        }
        return this.minValidAccuracy.intValue();
    }

    public String getType(Context context) {
        return (this.type == null || !allowForAppId(context)) ? LocationHelperType.SC_MAIN : this.type;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LocationHelper{minValidAccuracy=");
        sb.append(this.minValidAccuracy);
        sb.append(", maxValidTimeMs=");
        sb.append(this.maxValidTimeMs);
        sb.append(", type='");
        return AbstractC0804Lz.m4595l(this.type, "'}", sb);
    }
}
