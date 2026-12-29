package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class zzdno {
    private final zzdoz zza;
    private final zzcly zzb;

    public zzdno(zzdoz zzdozVar, zzcly zzclyVar) {
        this.zza = zzdozVar;
        this.zzb = zzclyVar;
    }

    public final zzdoz zza() {
        return this.zza;
    }

    public final zzcly zzb() {
        return this.zzb;
    }

    public final View zzc() {
        zzcly zzclyVar = this.zzb;
        if (zzclyVar != null) {
            return zzclyVar.zzD();
        }
        return null;
    }

    public final View zzd() {
        zzcly zzclyVar = this.zzb;
        if (zzclyVar == null) {
            return null;
        }
        return zzclyVar.zzD();
    }

    public Set zze(zzdcr zzdcrVar) {
        return Collections.singleton(new zzdmb(zzdcrVar, zzcgv.zzh));
    }

    public Set zzf(zzdcr zzdcrVar) {
        return Collections.singleton(new zzdmb(zzdcrVar, zzcgv.zzh));
    }

    public final zzdmb zzg(Executor executor) {
        final zzcly zzclyVar = this.zzb;
        return new zzdmb(new zzdiz() { // from class: com.google.android.gms.internal.ads.zzdnm
            @Override // com.google.android.gms.internal.ads.zzdiz
            public final /* synthetic */ void zza() {
                com.google.android.gms.ads.internal.overlay.zzm zzL;
                zzcly zzclyVar2 = zzcly.this;
                if (zzclyVar2 == null || (zzL = zzclyVar2.zzL()) == null) {
                    return;
                }
                zzL.zza();
            }
        }, executor);
    }
}
