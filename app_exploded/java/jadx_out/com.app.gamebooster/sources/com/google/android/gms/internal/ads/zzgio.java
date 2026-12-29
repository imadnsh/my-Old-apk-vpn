package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzgio implements zzhdo {
    final /* synthetic */ zzgit zza;

    public zzgio(zzgit zzgitVar) {
        Objects.requireNonNull(zzgitVar);
        this.zza = zzgitVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* bridge */ /* synthetic */ ListenableFuture zza(Object obj) throws Exception {
        zzgim zzgimVar = (zzgim) obj;
        if (zzgimVar != null) {
            return zzheh.zza(zzgimVar);
        }
        zzgit zzgitVar = this.zza;
        zzgitVar.zza().zzb(51);
        return zzgitVar.zzd(zzgitVar.zze());
    }
}
