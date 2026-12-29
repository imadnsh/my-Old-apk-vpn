package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcvv implements zzbfr {
    private zzcly zza;
    private final Executor zzb;
    private final zzcvh zzc;
    private final Clock zzd;
    private boolean zze = false;
    private boolean zzf = false;
    private final zzcvk zzg = new zzcvk();

    public zzcvv(Executor executor, zzcvh zzcvhVar, Clock clock) {
        this.zzb = executor;
        this.zzc = zzcvhVar;
        this.zzd = clock;
    }

    private final void zzg() {
        try {
            final JSONObject zzb = this.zzc.zzb(this.zzg);
            if (this.zza != null) {
                this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcvu
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzcvv.this.zzf(zzb);
                    }
                });
            }
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Failed to call video active view js", e);
        }
    }

    public final void zza(zzcly zzclyVar) {
        this.zza = zzclyVar;
    }

    public final void zzb() {
        this.zze = false;
    }

    public final void zzd() {
        this.zze = true;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzbfr
    public final void zzdk(zzbfq zzbfqVar) {
        boolean z = this.zzf ? false : zzbfqVar.zzj;
        zzcvk zzcvkVar = this.zzg;
        zzcvkVar.zza = z;
        zzcvkVar.zzd = this.zzd.elapsedRealtime();
        zzcvkVar.zzf = zzbfqVar;
        if (this.zze) {
            zzg();
        }
    }

    public final void zze(boolean z) {
        this.zzf = z;
    }

    public final /* synthetic */ void zzf(JSONObject jSONObject) {
        String obj = jSONObject.toString();
        String m2530l = GD0.m2530l("Calling AFMA_updateActiveView(", obj, new StringBuilder(obj.length() + 31), ")");
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd(m2530l);
        this.zza.zzb("AFMA_updateActiveView", jSONObject);
    }
}
