package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.internal.ads.zzbiw;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdzw implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;

    private zzdzw(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar4;
    }

    public static zzdzw zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4) {
        return new zzdzw(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set set;
        final String zza = ((zzfgf) this.zza).zza();
        Context zza2 = ((zzcox) this.zzb).zza();
        zzher zzc = zzfpl.zzc();
        Map zzb = ((zzipj) this.zzc).zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgr)).booleanValue()) {
            zzbiq zzbiqVar = new zzbiq(new zzbiv(zza2));
            zzbiqVar.zzb(new zzbip() { // from class: com.google.android.gms.internal.ads.zzdzx
                @Override // com.google.android.gms.internal.ads.zzbip
                public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                    zzaVar.zzh(zza);
                }
            });
            set = Collections.singleton(new zzdmb(new zzdzz(zzbiqVar, zzb), zzc));
        } else {
            set = Collections.EMPTY_SET;
        }
        zzipn.zzb(set);
        return set;
    }
}
