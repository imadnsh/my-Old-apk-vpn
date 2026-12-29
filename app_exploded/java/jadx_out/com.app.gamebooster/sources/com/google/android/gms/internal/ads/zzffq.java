package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzffq implements zzfdv {
    public zzffq(zzcfw zzcfwVar, zzher zzherVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        final ListenableFuture zza = zzheh.zza(null);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhb)).booleanValue()) {
            zza = zzheh.zza(null);
        }
        final ListenableFuture zza2 = zzheh.zza(null);
        return zzheh.zzo(zza, zza2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzffp
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new zzffr((String) ListenableFuture.this.get(), (String) zza2.get());
            }
        }, zzcgv.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 47;
    }
}
