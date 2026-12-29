package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.os.Build;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzev {
    static final boolean zza;

    static {
        ClassLoader classLoader;
        int i = zzey.zza;
        boolean z = true;
        if (!zzgvh.zze("robolectric", Build.FINGERPRINT) && (((classLoader = zzey.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        zza = z;
    }
}
