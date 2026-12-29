package com.google.android.gms.internal.consent_sdk;

import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzrj {
    private final zzri zza;

    private zzrj(zzsz zzszVar, Object obj, zzsz zzszVar2, Object obj2) {
        this.zza = new zzri(zzszVar, "", zzszVar2, obj2);
    }

    public static int zzb(zzri zzriVar, Object obj, Object obj2) {
        return zzqf.zza(zzriVar.zza, 1, obj) + zzqf.zza(zzriVar.zzb, 2, obj2);
    }

    public static zzrj zzd(zzsz zzszVar, Object obj, zzsz zzszVar2, Object obj2) {
        return new zzrj(zzszVar, "", zzszVar2, obj2);
    }

    public final int zza(int i, Object obj, Object obj2) {
        zzri zzriVar = this.zza;
        int zzC = zzpv.zzC(i << 3);
        int zzb = zzb(zzriVar, obj, obj2);
        return MA2.m4674w(zzb, zzb, zzC);
    }

    public final zzri zzc() {
        return this.zza;
    }
}
