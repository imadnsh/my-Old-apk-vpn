package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class zziox {
    public static zziox zzb(Class cls) {
        return System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik") ? new zzios(cls.getSimpleName()) : new zziou(cls.getSimpleName());
    }

    public abstract void zza(String str);
}
