package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﮣ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4770 extends AbstractC4768 {

    /* renamed from: ﻛ */
    public Context f34182;

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4768
    /* renamed from: ﻛ */
    public final boolean mo21016() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f34182.getSystemService(StringFog.decrypt("qpnsmNbD5zw=\n", "y/qY8aCqk0U=\n"))).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = this.f34182.getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4768
    /* renamed from: ﾒ */
    public final Activity mo21018() {
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4768
    /* renamed from: ﾒ */
    public final synchronized void mo21019(Application application, Activity activity) {
        try {
            if (application != null) {
                this.f34182 = application.getApplicationContext();
            } else if (activity != null) {
                this.f34182 = activity.getApplicationContext();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
