package com.speedchecker.android.sdk.Models.Config;

import android.content.Context;
import java.util.Arrays;
import java.util.List;
import p000.Dz2;
import p000.GD0;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class DebugCmd {

    @JQ1("appIds")
    private List<String> appIds = null;

    @JQ1("uniqueIds")
    private List<String> uniqueIds = null;

    public boolean allowForAppId(Context context) {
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

    public boolean allowForUniqueId(Context context) {
        if (getUniqueIds() == null || getUniqueIds().isEmpty()) {
            return true;
        }
        String m1715y = Dz2.m1692h(context).m1715y();
        for (String str : getUniqueIds()) {
            if (str != null && str.contentEquals(m1715y)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getAppIds() {
        return this.appIds;
    }

    public List<String> getUniqueIds() {
        return this.uniqueIds;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DebugCmd{appIds=");
        sb.append(Arrays.toString(new List[]{this.appIds}));
        sb.append(", uniqueIds=");
        return GD0.m2531m(sb, Arrays.toString(new List[]{this.uniqueIds}), '}');
    }
}
