package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbvp implements zzbrk {
    final /* synthetic */ zzbvq zza;
    private final zzbus zzb;
    private final zzcha zzc;

    public zzbvp(zzbvq zzbvqVar, zzbus zzbusVar, zzcha zzchaVar) {
        Objects.requireNonNull(zzbvqVar);
        this.zza = zzbvqVar;
        this.zzb = zzbusVar;
        this.zzc = zzchaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zza(JSONObject jSONObject) {
        try {
            try {
                this.zzc.zzc(this.zza.zzd().zza(jSONObject));
            } catch (IllegalStateException unused) {
            } catch (JSONException e) {
                this.zzc.zzd(e);
            }
        } finally {
            this.zzb.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzb(String str) {
        try {
            if (str == null) {
                this.zzc.zzd(new zzbvb());
            } else {
                this.zzc.zzd(new zzbvb(str));
            }
        } catch (IllegalStateException unused) {
        } catch (Throwable th) {
            this.zzb.zza();
            throw th;
        }
        this.zzb.zza();
    }
}
