package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcjw extends com.google.android.gms.ads.internal.util.zzb {
    final zzcir zza;
    final zzcke zzb;
    private final String zzc;
    private final String[] zzd;

    public zzcjw(zzcir zzcirVar, zzcke zzckeVar, String str, String[] strArr) {
        this.zza = zzcirVar;
        this.zzb = zzckeVar;
        this.zzc = str;
        this.zzd = strArr;
        com.google.android.gms.ads.internal.zzt.zzB().zzc(this);
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final void zza() {
        try {
            this.zzb.zzf(this.zzc, this.zzd);
        } finally {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcju(this));
        }
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final ListenableFuture zzb() {
        return (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcP)).booleanValue() && (this.zzb instanceof zzckn)) ? zzcgv.zzf.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzcjv
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzcjw.this.zze();
            }
        }) : super.zzb();
    }

    public final String zzd() {
        return this.zzc;
    }

    public final /* synthetic */ Boolean zze() {
        return Boolean.valueOf(this.zzb.zzg(this.zzc, this.zzd, this));
    }
}
