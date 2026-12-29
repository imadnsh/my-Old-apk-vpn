package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfqe {
    final /* synthetic */ zzfqn zza;
    private final Object zzb;
    private final List zzc;

    public /* synthetic */ zzfqe(zzfqn zzfqnVar, Object obj, List list, byte[] bArr) {
        Objects.requireNonNull(zzfqnVar);
        this.zza = zzfqnVar;
        this.zzb = obj;
        this.zzc = list;
    }

    public final zzfqm zza(Callable callable) {
        List list = this.zzc;
        zzhef zzp = zzheh.zzp(list);
        ListenableFuture zza = zzp.zza(zzfqd.zza, zzcgv.zzh);
        zzfqn zzfqnVar = this.zza;
        return new zzfqm(zzfqnVar, this.zzb, null, zza, list, zzp.zza(callable, zzfqnVar.zze()), null);
    }
}
