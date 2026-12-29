package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfcd implements zzfdv {
    private final zzher zza;
    private final zzebz zzb;

    public zzfcd(zzher zzherVar, zzebz zzebzVar) {
        this.zza = zzherVar;
        this.zzb = zzebzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfcc
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzfcd.this.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 62;
    }

    public final /* synthetic */ zzfce zzc() {
        return new zzfce(this.zzb.zzb());
    }
}
