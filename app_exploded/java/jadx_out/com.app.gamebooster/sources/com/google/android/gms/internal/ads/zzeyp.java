package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzeyp implements zzfdv {
    private final zzher zza;
    private final zzdys zzb;
    private final String zzc;
    private final zzfmj zzd;

    public zzeyp(zzher zzherVar, zzdys zzdysVar, zzfmj zzfmjVar, String str) {
        this.zza = zzherVar;
        this.zzb = zzdysVar;
        this.zzd = zzfmjVar;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzeyo
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzeyp.this.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 17;
    }

    public final /* synthetic */ zzeyq zzc() {
        zzfmj zzfmjVar = this.zzd;
        zzdys zzdysVar = this.zzb;
        return new zzeyq(zzdysVar.zzb(zzfmjVar.zzg, this.zzc), zzdysVar.zzc());
    }
}
