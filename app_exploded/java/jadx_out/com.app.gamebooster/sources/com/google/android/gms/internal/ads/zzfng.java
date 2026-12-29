package com.google.android.gms.internal.ads;

import android.content.Context;
import p000.AbstractC13186t92;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfng {
    public static void zza(int i, Throwable th, String str) {
        String m34591i = AbstractC13186t92.m34591i(i, "Ad failed to load : ", new StringBuilder(String.valueOf(i).length() + 20));
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh(m34591i);
        com.google.android.gms.ads.internal.util.zze.zzb(str, th);
        if (i == 3) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.zzh().zzi(th, str);
    }

    public static void zzb(Context context, boolean z) {
        if (z) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("This request is sent from a test device.");
            return;
        }
        com.google.android.gms.ads.internal.client.zzay.zza();
        String zzF = com.google.android.gms.ads.internal.util.client.zzf.zzF(context);
        String m2530l = GD0.m2530l("Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"", zzF, new StringBuilder(String.valueOf(zzF).length() + 102), "\")) to get test ads on this device.");
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh(m2530l);
    }
}
