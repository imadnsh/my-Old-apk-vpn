package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdyn {
    private final zzfnf zza;
    private final zzdyk zzb;

    public zzdyn(zzfnf zzfnfVar, zzdyk zzdykVar) {
        this.zza = zzfnfVar;
        this.zzb = zzdykVar;
    }

    public final zzfnh zza(String str, JSONObject jSONObject) throws zzfmq {
        zzbwj zza;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                zza = new zzbxh(new AdMobAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                zza = new zzbxh(new zzbyy());
            } else {
                zzbwg zzd = zzd();
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    try {
                        String string = jSONObject.getString("class_name");
                        zza = zzd.zzb(string) ? zzd.zza("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter") : zzd.zzc(string) ? zzd.zza(string) : zzd.zza("com.google.ads.mediation.customevent.CustomEventAdapter");
                    } catch (JSONException e) {
                        int i = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Invalid custom event.", e);
                    }
                }
                zza = zzd.zza(str);
            }
            zzfnh zzfnhVar = new zzfnh(zza);
            this.zzb.zza(str, zzfnhVar);
            return zzfnhVar;
        } catch (Throwable th) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkZ)).booleanValue()) {
                this.zzb.zza(str, null);
            }
            throw new zzfmq(th);
        }
    }

    public final zzbyf zzb(String str) throws RemoteException {
        zzbyf zzd = zzd().zzd(str);
        this.zzb.zzb(str, zzd);
        return zzd;
    }

    public final boolean zzc() {
        return this.zza.zzd() != null;
    }

    public final zzbwg zzd() throws RemoteException {
        zzbwg zzd = this.zza.zzd();
        if (zzd != null) {
            return zzd;
        }
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Unexpected call to adapter creator.");
        throw new RemoteException();
    }
}
