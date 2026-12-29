package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzctj implements zzcsz {
    private final zzeec zza;

    public zzctj(zzeec zzeecVar) {
        this.zza = zzeecVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcsz
    public final void zza(JSONObject jSONObject) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkS)).booleanValue()) {
            this.zza.zzp(jSONObject);
        }
    }
}
