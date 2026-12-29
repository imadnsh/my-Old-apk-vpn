package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbvv {
    private final zzbuy zza;
    private ListenableFuture zzb;

    public zzbvv(zzbuy zzbuyVar) {
        this.zza = zzbuyVar;
    }

    private final void zzd() {
        if (this.zzb == null) {
            final zzcha zzchaVar = new zzcha();
            this.zzb = zzchaVar;
            this.zza.zzb(null).zze(new zzche() { // from class: com.google.android.gms.internal.ads.zzbvu
                @Override // com.google.android.gms.internal.ads.zzche
                public final /* synthetic */ void zza(Object obj) {
                    zzcha.this.zzc((zzbuz) obj);
                }
            }, new zzchc() { // from class: com.google.android.gms.internal.ads.zzbvr
                @Override // com.google.android.gms.internal.ads.zzchc
                public final /* synthetic */ void zza() {
                    zzcha.this.zzd(new zzbvb("Cannot get Javascript Engine"));
                }
            });
        }
    }

    public final zzbvy zza(String str, zzbvf zzbvfVar, zzbve zzbveVar) {
        zzd();
        return new zzbvy(this.zzb, "google.afma.activeView.handleUpdate", zzbvfVar, zzbveVar);
    }

    public final void zzb(final String str, final zzbqs zzbqsVar) {
        zzd();
        this.zzb = zzheh.zzj(this.zzb, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzbvs
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                zzbuz zzbuzVar = (zzbuz) obj;
                zzbuzVar.zzm(str, zzbqsVar);
                return zzheh.zza(zzbuzVar);
            }
        }, zzcgv.zzh);
    }

    public final void zzc(final String str, final zzbqs zzbqsVar) {
        this.zzb = zzheh.zzk(this.zzb, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzbvt
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzbuz zzbuzVar = (zzbuz) obj;
                zzbuzVar.zzn(str, zzbqsVar);
                return zzbuzVar;
            }
        }, zzcgv.zzh);
    }
}
