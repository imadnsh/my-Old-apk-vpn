package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfpa {
    private final zzfos zza;
    private final ListenableFuture zzb;
    private boolean zzc = false;
    private boolean zzd = false;

    public zzfpa(final zzfny zzfnyVar, final zzfor zzforVar, final zzfos zzfosVar) {
        this.zza = zzfosVar;
        this.zzb = zzheh.zzh(zzheh.zzj(zzforVar.zza(zzfosVar), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfoz
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzfpa.this.zzc(zzforVar, zzfnyVar, zzfosVar, (zzfoh) obj);
            }
        }, zzfosVar.zza()), Exception.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfox
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzfpa.this.zzd(zzforVar, (Exception) obj);
            }
        }, zzfosVar.zza());
    }

    public final synchronized void zza(zzhed zzhedVar) {
        zzfos zzfosVar = this.zza;
        zzheh.zzs(zzheh.zzj(this.zzb, zzfoy.zza, zzfosVar.zza()), zzhedVar, zzfosVar.zza());
    }

    public final synchronized ListenableFuture zzb(zzfos zzfosVar) {
        if (!this.zzd && !this.zzc) {
            zzfos zzfosVar2 = this.zza;
            if (zzfosVar2.zzb() != null && zzfosVar.zzb() != null && zzfosVar2.zzb().equals(zzfosVar.zzb())) {
                this.zzc = true;
                return this.zzb;
            }
        }
        return null;
    }

    public final /* synthetic */ ListenableFuture zzc(zzfor zzforVar, zzfny zzfnyVar, zzfos zzfosVar, zzfoh zzfohVar) {
        synchronized (this) {
            try {
                this.zzd = true;
                zzforVar.zzb(zzfohVar);
                if (this.zzc) {
                    return zzheh.zza(new zzfoq(zzfohVar, zzfosVar));
                }
                zzfnyVar.zzb(zzfosVar.zzb(), zzfohVar);
                return zzheh.zza(null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ ListenableFuture zzd(zzfor zzforVar, Exception exc) {
        synchronized (this) {
            this.zzd = true;
            throw exc;
        }
    }
}
