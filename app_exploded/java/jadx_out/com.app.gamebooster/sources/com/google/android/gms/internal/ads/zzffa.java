package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzffa implements zzfdv {
    private final Executor zza;
    private final String zzb;

    public zzffa(zzcfz zzcfzVar, Executor executor, String str, PackageInfo packageInfo, int i) {
        this.zza = executor;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        ListenableFuture zza = zzheh.zza(this.zzb);
        zzfez zzfezVar = zzfez.zza;
        Executor executor = this.zza;
        return zzheh.zzh(zzheh.zzk(zza, zzfezVar, executor), Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfey
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzffa.this.zzc((Throwable) obj);
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 41;
    }

    public final /* synthetic */ ListenableFuture zzc(Throwable th) {
        return zzheh.zza(new zzffb(this.zzb));
    }
}
