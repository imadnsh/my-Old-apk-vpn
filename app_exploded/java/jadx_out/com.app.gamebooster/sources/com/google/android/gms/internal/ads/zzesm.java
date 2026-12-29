package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzesm implements zzend {
    private final Context zza;
    private final zzcxv zzb;
    private final zzbkm zzc;
    private final zzher zzd;
    private final zzfqv zze;

    public zzesm(Context context, zzcxv zzcxvVar, zzfqv zzfqvVar, zzher zzherVar, zzbkm zzbkmVar) {
        this.zza = context;
        this.zzb = zzcxvVar;
        this.zze = zzfqvVar;
        this.zzd = zzherVar;
        this.zzc = zzbkmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzflv zzflvVar;
        return (this.zzc == null || (zzflvVar = zzflqVar.zzs) == null || zzflvVar.zza == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final ListenableFuture zzb(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzesi zzesiVar = new zzesi(this, new View(this.zza), null, zzesk.zza, (zzflr) zzflqVar.zzu.get(0));
        zzcwr zzf = this.zzb.zzf(new zzczo(zzfmbVar, zzflqVar, null), zzesiVar);
        zzesl zzl = zzf.zzl();
        zzflv zzflvVar = zzflqVar.zzs;
        final zzbkh zzbkhVar = new zzbkh(zzl, zzflvVar.zzb, zzflvVar.zza);
        zzfqp zzfqpVar = zzfqp.CUSTOM_RENDER_SYN;
        zzfqv zzfqvVar = this.zze;
        Objects.requireNonNull(zzfqvVar);
        return zzfqg.zzd(new zzfqb() { // from class: com.google.android.gms.internal.ads.zzesj
            @Override // com.google.android.gms.internal.ads.zzfqb
            public final /* synthetic */ void zza() {
                zzesm.this.zzc(zzbkhVar);
            }
        }, this.zzd, zzfqpVar, zzfqvVar).zzj(zzfqp.CUSTOM_RENDER_ACK).zze(zzheh.zza(zzf.zzi())).zzi();
    }

    public final /* synthetic */ void zzc(zzbkh zzbkhVar) {
        this.zzc.zze(zzbkhVar);
    }
}
