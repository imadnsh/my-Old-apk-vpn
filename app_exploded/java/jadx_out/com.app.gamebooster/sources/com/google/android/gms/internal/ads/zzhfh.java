package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhfh extends zzheo {
    final /* synthetic */ zzhfj zza;
    private final zzhdn zzb;

    public zzhfh(zzhfj zzhfjVar, zzhdn zzhdnVar) {
        Objects.requireNonNull(zzhfjVar);
        this.zza = zzhfjVar;
        this.zzb = zzhdnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzheo
    public final /* bridge */ /* synthetic */ Object zza() throws Exception {
        zzhdn zzhdnVar = this.zzb;
        ListenableFuture zza = zzhdnVar.zza();
        zzgvz.zzk(zza, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzhdnVar);
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzheo
    public final String zzc() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzheo
    public final boolean zzd() {
        return this.zza.isDone();
    }

    @Override // com.google.android.gms.internal.ads.zzheo
    public final /* synthetic */ void zzf(Object obj) {
        this.zza.zzk((ListenableFuture) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzheo
    public final void zzg(Throwable th) {
        this.zza.zzb(th);
    }
}
