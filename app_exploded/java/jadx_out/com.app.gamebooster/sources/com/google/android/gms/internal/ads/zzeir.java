package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeir {
    private final zzcoo zza;
    private final Context zzb;
    private final Executor zzc;

    public zzeir(zzcoo zzcooVar, Context context, Executor executor) {
        this.zza = zzcooVar;
        this.zzb = context;
        this.zzc = executor;
    }

    public final void zza() {
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeiq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzeir.this.zzb();
            }
        });
    }

    public final /* synthetic */ void zzb() {
        zzeit zzh = this.zza.zzh();
        zzh.zzb(this.zzb);
        zzh.zza().zza().zza();
    }
}
