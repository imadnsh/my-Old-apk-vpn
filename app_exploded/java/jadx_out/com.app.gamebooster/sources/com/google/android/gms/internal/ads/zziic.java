package com.google.android.gms.internal.ads;

import java.io.IOException;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zziic {
    private final zziib zza;

    private zziic(zzijx zzijxVar, Object obj, zzijx zzijxVar2, Object obj2) {
        this.zza = new zziib(zzijxVar, "", zzijxVar2, obj2);
    }

    public static zziic zza(zzijx zzijxVar, Object obj, zzijx zzijxVar2, Object obj2) {
        return new zziic(zzijxVar, "", zzijxVar2, obj2);
    }

    public static void zzb(zzigh zzighVar, zziib zziibVar, Object obj, Object obj2) throws IOException {
        zzigr.zze(zzighVar, zziibVar.zza, 1, obj);
        zzigr.zze(zzighVar, zziibVar.zzc, 2, obj2);
    }

    public static int zzc(zziib zziibVar, Object obj, Object obj2) {
        return zzigr.zzf(zziibVar.zza, 1, obj) + zzigr.zzf(zziibVar.zzc, 2, obj2);
    }

    public final int zzd(int i, Object obj, Object obj2) {
        int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i << 3) * 9;
        int zzc = zzc(this.zza, obj, obj2);
        return ((352 - numberOfLeadingZeros) >>> 6) + (AbstractC8323vk.m35190a(zzc, 9, 352) >>> 6) + zzc;
    }

    public final zziib zze() {
        return this.zza;
    }
}
