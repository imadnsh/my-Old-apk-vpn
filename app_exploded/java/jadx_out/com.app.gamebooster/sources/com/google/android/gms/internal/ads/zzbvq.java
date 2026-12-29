package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbvq implements zzbvc {
    private final zzbve zza;
    private final zzbvf zzb;
    private final zzbuy zzc;
    private final String zzd;

    public zzbvq(zzbuy zzbuyVar, String str, zzbvf zzbvfVar, zzbve zzbveVar) {
        this.zzc = zzbuyVar;
        this.zzd = str;
        this.zzb = zzbvfVar;
        this.zza = zzbveVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final ListenableFuture zza(Object obj) throws Exception {
        return zzb(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    public final ListenableFuture zzb(Object obj) {
        zzcha zzchaVar = new zzcha();
        zzbus zzb = this.zzc.zzb(null);
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise created");
        zzb.zze(new zzbvn(this, zzb, obj, zzchaVar), new zzbvo(this, zzchaVar, zzb));
        return zzchaVar;
    }

    public final /* synthetic */ void zzc(zzbus zzbusVar, zzbuz zzbuzVar, Object obj, zzcha zzchaVar) {
        try {
            com.google.android.gms.ads.internal.zzt.zzc();
            String uuid = UUID.randomUUID().toString();
            zzbqr.zzo.zzb(uuid, new zzbvp(this, zzbusVar, zzchaVar));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", uuid);
            jSONObject.put("args", this.zzb.zzb(obj));
            zzbuzVar.zzb(this.zzd, jSONObject);
        } catch (Exception e) {
            try {
                zzchaVar.zzd(e);
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to invokeJavascript", e);
            } finally {
                zzbusVar.zza();
            }
        }
    }

    public final /* synthetic */ zzbve zzd() {
        return this.zza;
    }
}
