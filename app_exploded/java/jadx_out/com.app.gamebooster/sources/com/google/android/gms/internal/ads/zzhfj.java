package com.google.android.gms.internal.ads;

import com.ironsource.C5126m4;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhfj extends zzhdx implements RunnableFuture {
    private volatile zzheo zza;

    public zzhfj(zzhdn zzhdnVar) {
        this.zza = new zzhfh(this, zzhdnVar);
    }

    public static zzhfj zze(Runnable runnable, Object obj) {
        return new zzhfj(Executors.callable(runnable, obj));
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        zzheo zzheoVar = this.zza;
        if (zzheoVar != null) {
            zzheoVar.run();
        }
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhcz
    public final void zzc() {
        zzheo zzheoVar;
        if (zzj() && (zzheoVar = this.zza) != null) {
            zzheoVar.zzh();
        }
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhcz
    public final String zzd() {
        zzheo zzheoVar = this.zza;
        if (zzheoVar == null) {
            return super.zzd();
        }
        String zzheoVar2 = zzheoVar.toString();
        return GD0.m2530l("task=[", zzheoVar2, new StringBuilder(zzheoVar2.length() + 7), C5126m4.j.f36039e);
    }

    public zzhfj(Callable callable) {
        this.zza = new zzhfi(this, callable);
    }
}
