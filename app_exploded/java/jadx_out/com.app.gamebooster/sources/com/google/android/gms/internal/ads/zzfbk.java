package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfbk implements zzfdv {
    private final zzher zza;
    private final zzeec zzb;

    public zzfbk(zzher zzherVar, zzeec zzeecVar) {
        this.zza = zzherVar;
        this.zzb = zzeecVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfbj
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzfbk.this.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 23;
    }

    public final /* synthetic */ zzfbl zzc() {
        zzeec zzeecVar = this.zzb;
        return new zzfbl(zzeecVar.zzg(), zzeecVar.zzd(), com.google.android.gms.ads.internal.zzt.zzo().zzk(), zzeecVar.zzq(), zzeecVar.zzm());
    }
}
