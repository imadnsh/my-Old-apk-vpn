package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzeo {
    final /* synthetic */ zzes zza;
    private final WeakReference zzb;
    private final Executor zzc;

    public zzeo(zzes zzesVar, zzem zzemVar, Executor executor) {
        Objects.requireNonNull(zzesVar);
        this.zza = zzesVar;
        this.zzb = new WeakReference(zzemVar);
        this.zzc = executor;
    }

    public final boolean zza() {
        return this.zzb.get() == null;
    }

    public final void zzb() {
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzen
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzeo.this.zzc();
            }
        });
    }

    public final /* synthetic */ void zzc() {
        zzem zzemVar = (zzem) this.zzb.get();
        if (zzemVar != null) {
            zzemVar.zza(this.zza.zzc());
        }
    }
}
