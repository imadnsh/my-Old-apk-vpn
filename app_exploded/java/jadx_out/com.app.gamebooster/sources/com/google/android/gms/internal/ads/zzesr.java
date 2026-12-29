package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzesr implements zzend {
    private final zzbkm zza;
    private final zzher zzb;
    private final zzfqv zzc;
    private final zzeta zzd;

    public zzesr(zzfqv zzfqvVar, zzher zzherVar, zzbkm zzbkmVar, zzeta zzetaVar) {
        this.zzc = zzfqvVar;
        this.zzb = zzherVar;
        this.zza = zzbkmVar;
        this.zzd = zzetaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzflv zzflvVar;
        return (this.zza == null || (zzflvVar = zzflqVar.zzs) == null || zzflvVar.zza == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final ListenableFuture zzb(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzcha zzchaVar = new zzcha();
        zzesw zzeswVar = new zzesw();
        zzeswVar.zzd(new zzesp(this, zzchaVar, zzfmbVar, zzflqVar, zzeswVar));
        zzflv zzflvVar = zzflqVar.zzs;
        final zzbkh zzbkhVar = new zzbkh(zzeswVar, zzflvVar.zzb, zzflvVar.zza);
        zzfqp zzfqpVar = zzfqp.CUSTOM_RENDER_SYN;
        zzfqv zzfqvVar = this.zzc;
        Objects.requireNonNull(zzfqvVar);
        return zzfqg.zzd(new zzfqb() { // from class: com.google.android.gms.internal.ads.zzesq
            @Override // com.google.android.gms.internal.ads.zzfqb
            public final /* synthetic */ void zza() {
                zzesr.this.zzc(zzbkhVar);
            }
        }, this.zzb, zzfqpVar, zzfqvVar).zzj(zzfqp.CUSTOM_RENDER_ACK).zze(zzchaVar).zzi();
    }

    public final /* synthetic */ void zzc(zzbkh zzbkhVar) {
        this.zza.zze(zzbkhVar);
    }

    public final /* synthetic */ zzeta zzd() {
        return this.zzd;
    }
}
