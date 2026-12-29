package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzexc implements zzfdv {
    private final Executor zza;
    private final zzcgh zzb;

    public zzexc(Executor executor, zzcgh zzcghVar) {
        this.zza = executor;
        this.zzb = zzcghVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzea)).booleanValue()) {
            return zzheh.zza(new zzexd(null));
        }
        zzcgh zzcghVar = this.zzb;
        return zzheh.zzk(zzcghVar.zzr(), zzexb.zza, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 10;
    }
}
