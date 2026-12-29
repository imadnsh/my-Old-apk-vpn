package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzfaz implements zzfdv {
    private final zzher zza;
    private final zzfmj zzb;

    public zzfaz(zzher zzherVar, zzfmj zzfmjVar) {
        this.zza = zzherVar;
        this.zzb = zzfmjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfay
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzfaz.this.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 21;
    }

    public final /* synthetic */ zzfba zzc() {
        return new zzfba("requester_type_2".equals(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzc(this.zzb.zzd)));
    }
}
