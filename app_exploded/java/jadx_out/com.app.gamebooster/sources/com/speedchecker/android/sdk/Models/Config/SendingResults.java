package com.speedchecker.android.sdk.Models.Config;

import android.content.Context;
import java.util.List;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class SendingResults {

    @JQ1("wifiOnly")
    public Boolean wifiOnly = null;

    @JQ1("url")
    private String url = null;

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

    public String getUrl(Context context) {
        if (allowForAppId(context)) {
            return this.url;
        }
        return null;
    }

    public String toString() {
        return "SendingResults{url='" + this.url + "', appIds=" + this.appIds + '}';
    }
}
