package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000.C1969bi;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdte implements zzdew {
    private final zzdre zza;
    private final zzdrj zzb;
    private final Executor zzc;
    private final Executor zzd;

    public zzdte(zzdre zzdreVar, zzdrj zzdrjVar, Executor executor, Executor executor2) {
        this.zza = zzdreVar;
        this.zzb = zzdrjVar;
        this.zzc = executor;
        this.zzd = executor2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final void zza(final zzcly zzclyVar) {
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdtd
            @Override // java.lang.Runnable
            public final void run() {
                zzcly.this.zze("onSdkImpression", new C1969bi(0));
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        if (this.zzb.zzd()) {
            zzdre zzdreVar = this.zza;
            zzemy zzZ = zzdreVar.zzZ();
            if (zzZ == null && zzdreVar.zzX() != null && ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgE)).booleanValue()) {
                ListenableFuture zzX = zzdreVar.zzX();
                zzcha zzY = zzdreVar.zzY();
                if (zzX == null || zzY == null) {
                    return;
                }
                zzheh.zzs(zzheh.zzr(zzX, zzY), new zzdtc(this), this.zzd);
                return;
            }
            if (zzZ != null) {
                zzcly zzW = zzdreVar.zzW();
                zzcly zzT = zzdreVar.zzT();
                if (zzW == null) {
                    zzW = zzT == null ? null : zzT;
                }
                if (zzW != null) {
                    zza(zzW);
                }
            }
        }
    }
}
