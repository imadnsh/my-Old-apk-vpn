package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzcgv;
import com.google.android.gms.internal.ads.zzddh;
import com.google.android.gms.internal.ads.zzddi;
import com.google.android.gms.internal.ads.zzdmy;
import com.google.android.gms.internal.ads.zzfqc;
import com.google.android.gms.internal.ads.zzfqp;
import com.google.android.gms.internal.ads.zzfqv;
import com.google.android.gms.internal.ads.zzheh;
import com.google.android.gms.internal.ads.zzipf;
import com.google.android.gms.internal.ads.zzipo;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzay implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;

    private zzay(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
    }

    public static zzay zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzay(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfqv zzfqvVar = (zzfqv) this.zza.zzb();
        zzba zzb = ((zzbb) this.zzb).zzb();
        zzddh zzb2 = ((zzddi) this.zzc).zzb();
        zzdmy zzdmyVar = (zzdmy) this.zzd.zzb();
        zzfqc zzi = zzfqvVar.zza(zzfqp.GENERATE_SIGNALS, zzb2.zzb()).zzc(zzb).zzh(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgQ)).intValue(), TimeUnit.SECONDS).zzi();
        zzheh.zzs(zzi, new zzar(zzdmyVar), zzcgv.zza);
        return zzi;
    }
}
