package com.speedchecker.android.sdk.Models.Config;

import android.content.Context;
import java.util.List;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AppSettings {

    @JQ1("appIds")
    public List<String> appIds = null;

    @JQ1("fusedLocationRequestInterval")
    public Long fusedLocationRequestInterval = null;

    @JQ1("expectedCollectionTimeSec")
    public Integer expectedCollectionTimeSec = null;

    @JQ1("maxCollectionTimeSec")
    public Integer maxCollectionTimeSec = null;

    @JQ1("maxValidLocationTime")
    public Integer maxValidLocationTime = null;

    @JQ1("maxWorkerSessionTime")
    public Integer maxWorkerSessionTime = null;

    @JQ1("passiveGridSize")
    public Integer passiveGridSize = null;

    @JQ1("passiveGridInterval")
    public Integer passiveGridInterval = null;

    public boolean allowForAppId(Context context) {
        List<String> list = this.appIds;
        if (list != null && !list.isEmpty()) {
            String packageName = context.getApplicationContext().getPackageName();
            for (String str : this.appIds) {
                if (str != null && str.contentEquals(packageName)) {
                    return true;
                }
            }
        }
        return false;
    }
}
