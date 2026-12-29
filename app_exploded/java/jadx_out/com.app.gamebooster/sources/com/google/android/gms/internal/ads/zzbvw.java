package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbvw implements zzbrk {
    private final zzcha zza;

    public zzbvw(zzbvy zzbvyVar, zzcha zzchaVar) {
        Objects.requireNonNull(zzbvyVar);
        this.zza = zzchaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zza(JSONObject jSONObject) {
        try {
            this.zza.zzc(jSONObject);
        } catch (IllegalStateException unused) {
        } catch (JSONException e) {
            this.zza.zzd(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzb(String str) {
        try {
            if (str == null) {
                this.zza.zzd(new zzbvb());
            } else {
                this.zza.zzd(new zzbvb(str));
            }
        } catch (IllegalStateException unused) {
        }
    }
}
