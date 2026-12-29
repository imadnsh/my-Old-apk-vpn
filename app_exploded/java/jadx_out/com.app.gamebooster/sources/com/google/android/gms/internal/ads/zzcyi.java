package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcyi implements zzbfr {
    private final zzcly zza;
    private final Executor zzb;
    private final AtomicReference zzc = new AtomicReference();

    public zzcyi(zzcly zzclyVar, Executor executor) {
        this.zza = zzclyVar;
        this.zzb = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzbfr
    public final synchronized void zzdk(zzbfq zzbfqVar) {
        final zzcly zzclyVar = this.zza;
        if (zzclyVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzox)).booleanValue()) {
                if (zzbfqVar.zzj) {
                    AtomicReference atomicReference = this.zzc;
                    Boolean bool = Boolean.TRUE;
                    if (!bool.equals(atomicReference.getAndSet(bool))) {
                        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcyh
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzcly.this.onResume();
                            }
                        });
                    }
                } else {
                    AtomicReference atomicReference2 = this.zzc;
                    Boolean bool2 = Boolean.FALSE;
                    if (!bool2.equals(atomicReference2.getAndSet(bool2))) {
                        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcyg
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzcly.this.onPause();
                            }
                        });
                    }
                }
            }
        }
    }
}
