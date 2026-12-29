package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbdk implements Callable {
    private final zzbcr zza;
    private final zzayj zzb;

    public zzbdk(zzbcr zzbcrVar, zzayj zzayjVar) {
        this.zza = zzbcrVar;
        this.zzb = zzayjVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzbcr zzbcrVar = this.zza;
        if (zzbcrVar.zzm() != null) {
            zzbcrVar.zzm().get();
        }
        zzazk zzl = zzbcrVar.zzl();
        if (zzl == null) {
            return null;
        }
        try {
            zzayj zzayjVar = this.zzb;
            synchronized (zzayjVar) {
                zzayjVar.zzaY(zzl.zzaN(), zzigm.zzb());
            }
            return null;
        } catch (zzihu | NullPointerException unused) {
            return null;
        }
    }
}
