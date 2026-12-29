package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzery implements zzenf {
    private final zzetc zza;
    private final zzdyn zzb;

    public zzery(zzetc zzetcVar, zzdyn zzdynVar) {
        this.zza = zzetcVar;
        this.zzb = zzdynVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenf
    public final zzeng zza(String str, JSONObject jSONObject) throws zzfmq {
        zzbyf zzbyfVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcx)).booleanValue()) {
            try {
                zzbyfVar = this.zzb.zzb(str);
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Coundn't create RTB adapter: ", e);
                zzbyfVar = null;
            }
        } else {
            zzbyfVar = this.zza.zzb(str);
        }
        if (zzbyfVar == null) {
            return null;
        }
        return new zzeng(zzbyfVar, new zzeos(), str);
    }
}
