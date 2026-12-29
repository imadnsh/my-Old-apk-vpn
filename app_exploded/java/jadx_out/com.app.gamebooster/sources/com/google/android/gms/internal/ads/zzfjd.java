package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfjd {
    private final zzfny zza;
    private final zzddk zzb;
    private final Executor zzc;
    private zzfjb zzd;

    public zzfjd(zzfny zzfnyVar, zzddk zzddkVar, Executor executor) {
        this.zza = zzfnyVar;
        this.zzb = zzddkVar;
        this.zzc = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    /* renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final zzfoi zzb() {
        zzfmj zzb = this.zzb.zzb();
        return this.zza.zzd(zzb.zzd, zzb.zzg, zzb.zzk);
    }

    public final ListenableFuture zza() {
        ListenableFuture listenableFuture;
        zzfjb zzfjbVar = this.zzd;
        if (zzfjbVar != null) {
            return zzheh.zza(zzfjbVar);
        }
        if (((Boolean) zzblz.zza.zze()).booleanValue()) {
            zzhdy zzw = zzhdy.zzw(this.zzb.zza().zze(this.zza.zze()));
            zzfja zzfjaVar = new zzfja(this);
            Executor executor = this.zzc;
            listenableFuture = (zzhdy) zzheh.zzg((zzhdy) zzheh.zzk(zzw, zzfjaVar, executor), zzeic.class, new zzfiz(this), executor);
        } else {
            zzfjb zzfjbVar2 = new zzfjb(null, zzb(), null);
            this.zzd = zzfjbVar2;
            listenableFuture = zzheh.zza(zzfjbVar2);
        }
        return zzheh.zzk(listenableFuture, zzfjc.zza, this.zzc);
    }

    public final /* synthetic */ zzfjb zzc() {
        return this.zzd;
    }

    public final /* synthetic */ void zzd(zzfjb zzfjbVar) {
        this.zzd = zzfjbVar;
    }
}
