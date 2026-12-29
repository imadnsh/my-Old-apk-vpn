package com.google.android.gms.internal.ads;

import p000.C10456cU1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdrn {
    zzboe zza;
    zzbob zzb;
    zzbor zzc;
    zzboo zzd;
    zzbto zze;
    final C10456cU1 zzf = new C10456cU1(0);
    final C10456cU1 zzg = new C10456cU1(0);

    public final zzdrn zza(zzboe zzboeVar) {
        this.zza = zzboeVar;
        return this;
    }

    public final zzdrn zzb(zzbob zzbobVar) {
        this.zzb = zzbobVar;
        return this;
    }

    public final zzdrn zzc(zzbor zzborVar) {
        this.zzc = zzborVar;
        return this;
    }

    public final zzdrn zzd(zzboo zzbooVar) {
        this.zzd = zzbooVar;
        return this;
    }

    public final zzdrn zze(zzbto zzbtoVar) {
        this.zze = zzbtoVar;
        return this;
    }

    public final zzdrn zzf(String str, zzbok zzbokVar, zzboh zzbohVar) {
        this.zzf.put(str, zzbokVar);
        if (zzbohVar != null) {
            this.zzg.put(str, zzbohVar);
        }
        return this;
    }

    public final zzdro zzg() {
        return new zzdro(this, null);
    }
}
