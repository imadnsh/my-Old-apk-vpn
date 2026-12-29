package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbvy implements zzhdo {
    private final String zza = "google.afma.activeView.handleUpdate";
    private final ListenableFuture zzb;

    public zzbvy(ListenableFuture listenableFuture, String str, zzbvf zzbvfVar, zzbve zzbveVar) {
        this.zzb = listenableFuture;
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final ListenableFuture zza(Object obj) throws Exception {
        return zzb(obj);
    }

    public final ListenableFuture zzb(final Object obj) {
        return zzheh.zzj(this.zzb, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzbvx
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj2) {
                return zzbvy.this.zzc(obj, (zzbuz) obj2);
            }
        }, zzcgv.zzh);
    }

    public final /* synthetic */ ListenableFuture zzc(Object obj, zzbuz zzbuzVar) {
        zzcha zzchaVar = new zzcha();
        com.google.android.gms.ads.internal.zzt.zzc();
        String uuid = UUID.randomUUID().toString();
        zzbqr.zzo.zzb(uuid, new zzbvw(this, zzchaVar));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", uuid);
        jSONObject.put("args", (JSONObject) obj);
        zzbuzVar.zzb(this.zza, jSONObject);
        return zzchaVar;
    }
}
