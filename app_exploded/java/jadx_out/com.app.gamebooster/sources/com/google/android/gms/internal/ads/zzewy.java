package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzewy implements zzfdv {
    private final zzher zza;
    private final zzfmj zzb;
    private final zzcgm zzc;

    public zzewy(zzher zzherVar, zzfmj zzfmjVar, zzcgm zzcgmVar) {
        this.zza = zzherVar;
        this.zzb = zzfmjVar;
        this.zzc = zzcgmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzewx
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzewy.this.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 9;
    }

    public final /* synthetic */ zzewz zzc() {
        return new zzewz(this.zzb.zzk, this.zzc.zzl());
    }
}
