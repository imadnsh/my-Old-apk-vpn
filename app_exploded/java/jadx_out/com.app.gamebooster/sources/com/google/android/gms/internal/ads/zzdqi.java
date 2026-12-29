package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdqi implements zzipf {
    private final zzipo zza;

    private zzdqi(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
    }

    public static zzdqi zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzdqi(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        VersionInfoParcel zza = ((zzcpn) this.zza).zza();
        com.google.android.gms.ads.internal.zzt.zzc();
        return new zzbfo(UUID.randomUUID().toString(), zza, "native", new JSONObject(), false, true);
    }
}
