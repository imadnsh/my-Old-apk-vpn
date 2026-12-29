package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzepb implements zzdoz {
    private final zzflq zza;
    private final zzbyf zzb;
    private final AdFormat zzc;
    private zzdeu zzd = null;

    public zzepb(zzflq zzflqVar, zzbyf zzbyfVar, AdFormat adFormat) {
        this.zza = zzflqVar;
        this.zzb = zzbyfVar;
        this.zzc = adFormat;
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final void zza(boolean z, Context context, zzdep zzdepVar) throws zzdoy {
        boolean zzk;
        try {
            AdFormat adFormat = AdFormat.BANNER;
            int ordinal = this.zzc.ordinal();
            if (ordinal == 1) {
                zzk = this.zzb.zzk(ObjectWrapper.wrap(context));
            } else {
                if (ordinal != 2) {
                    if (ordinal == 5) {
                        zzk = this.zzb.zzt(ObjectWrapper.wrap(context));
                    }
                    throw new zzdoy("Adapter failed to show.");
                }
                zzk = this.zzb.zzm(ObjectWrapper.wrap(context));
            }
            if (zzk) {
                zzdeu zzdeuVar = this.zzd;
                if (zzdeuVar == null) {
                    return;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcp)).booleanValue() || this.zza.zzY != 2) {
                    return;
                }
                zzdeuVar.zza();
                return;
            }
            throw new zzdoy("Adapter failed to show.");
        } catch (Throwable th) {
            throw new zzdoy(th);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final zzflq zzb() {
        return this.zza;
    }

    public final void zzc(zzdeu zzdeuVar) {
        this.zzd = zzdeuVar;
    }
}
