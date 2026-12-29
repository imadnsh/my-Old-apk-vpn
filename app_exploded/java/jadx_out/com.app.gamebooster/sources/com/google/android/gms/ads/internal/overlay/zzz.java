package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzcgv;
import com.google.android.gms.internal.ads.zzcly;
import com.google.android.gms.internal.ads.zzgtm;
import com.google.android.gms.internal.ads.zzgtn;
import com.google.android.gms.internal.ads.zzgto;
import com.google.android.gms.internal.ads.zzgtp;
import com.google.android.gms.internal.ads.zzgui;
import com.google.android.gms.internal.ads.zzguk;
import com.google.android.gms.internal.ads.zzgul;
import com.google.android.gms.internal.ads.zzgum;
import com.google.android.gms.internal.ads.zzgun;
import com.google.android.gms.internal.ads.zzgva;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzz {
    private zzgul zzf;
    private zzcly zzc = null;
    private boolean zze = false;
    private String zza = null;
    private zzgto zzd = null;
    private String zzb = null;

    private final void zzl() {
        if (this.zzf == null) {
            this.zzf = new zzx(this);
        }
    }

    private final zzgun zzm() {
        zzgum zzc = zzgun.zzc();
        if (!((Boolean) zzba.zzc().zzd(zzbjr.zznr)).booleanValue() || TextUtils.isEmpty(this.zzb)) {
            String str = this.zza;
            if (str != null) {
                zzc.zza(str);
            } else {
                zzg("Missing session token and/or appId", "onLMDupdate");
            }
        } else {
            zzc.zzb(this.zzb);
        }
        return zzc.zzc();
    }

    public final synchronized void zza(zzcly zzclyVar, Context context) {
        this.zzc = zzclyVar;
        if (!zzb(context)) {
            zzg("Unable to bind", "on_play_store_bind");
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("action", "fetch_completed");
        zzi("on_play_store_bind", hashMap);
    }

    public final synchronized boolean zzb(Context context) {
        if (!zzgva.zza(context)) {
            return false;
        }
        try {
            this.zzd = zzgtp.zza(context);
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.util.zze.zza("Error connecting LMD Overlay service");
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "LastMileDeliveryOverlay.bindLastMileDeliveryService");
        }
        if (this.zzd == null) {
            this.zze = false;
            return false;
        }
        zzl();
        this.zze = true;
        return true;
    }

    public final void zzc(zzcly zzclyVar, zzgui zzguiVar) {
        if (zzclyVar == null) {
            zzg("adWebview missing", "onLMDShow");
            return;
        }
        this.zzc = zzclyVar;
        if (!this.zze && !zzb(zzclyVar.getContext())) {
            zzg("LMDOverlay not bound", "on_play_store_bind");
            return;
        }
        if (((Boolean) zzba.zzc().zzd(zzbjr.zznr)).booleanValue()) {
            this.zzb = zzguiVar.zzb();
        }
        zzl();
        zzgto zzgtoVar = this.zzd;
        if (zzgtoVar != null) {
            zzgtoVar.zza(zzguiVar, this.zzf);
        }
    }

    public final void zzd() {
        zzgto zzgtoVar;
        if (!this.zze || (zzgtoVar = this.zzd) == null) {
            com.google.android.gms.ads.internal.util.zze.zza("LastMileDelivery not connected");
        } else {
            zzgtoVar.zzd(zzm(), this.zzf);
            zzh("onLMDOverlayExpand");
        }
    }

    public final void zze() {
        zzgto zzgtoVar;
        if (!this.zze || (zzgtoVar = this.zzd) == null) {
            com.google.android.gms.ads.internal.util.zze.zza("LastMileDelivery not connected");
        } else {
            zzgtoVar.zzc(zzm(), this.zzf);
            zzh("onLMDOverlayCollapse");
        }
    }

    public final void zzf() {
        zzgto zzgtoVar;
        if (!this.zze || (zzgtoVar = this.zzd) == null) {
            com.google.android.gms.ads.internal.util.zze.zza("LastMileDelivery not connected");
            return;
        }
        zzgtm zzc = zzgtn.zzc();
        if (!((Boolean) zzba.zzc().zzd(zzbjr.zznr)).booleanValue() || TextUtils.isEmpty(this.zzb)) {
            String str = this.zza;
            if (str != null) {
                zzc.zza(str);
            } else {
                zzg("Missing session token and/or appId", "onLMDupdate");
            }
        } else {
            zzc.zzb(this.zzb);
        }
        zzgtoVar.zzb(zzc.zzc(), this.zzf);
    }

    public final void zzg(String str, String str2) {
        com.google.android.gms.ads.internal.util.zze.zza(str);
        if (this.zzc != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("message", str);
            hashMap.put("action", str2);
            zzi("onError", hashMap);
        }
    }

    public final void zzh(String str) {
        zzi(str, new HashMap());
    }

    public final void zzi(final String str, final Map map) {
        zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzz.this.zzk(str, map);
            }
        });
    }

    public final void zzj(zzguk zzgukVar) {
        if (!TextUtils.isEmpty(zzgukVar.zzb())) {
            if (!((Boolean) zzba.zzc().zzd(zzbjr.zznr)).booleanValue()) {
                this.zza = zzgukVar.zzb();
            }
        }
        switch (zzgukVar.zza()) {
            case 8152:
                zzh("onLMDOverlayOpened");
                break;
            case 8153:
                zzh("onLMDOverlayClicked");
                break;
            case 8155:
                zzh("onLMDOverlayClose");
                break;
            case 8157:
                this.zza = null;
                this.zzb = null;
                this.zze = false;
                break;
            case 8160:
            case 8161:
            case 8162:
                HashMap hashMap = new HashMap();
                hashMap.put("error", String.valueOf(zzgukVar.zza()));
                zzi("onLMDOverlayFailedToOpen", hashMap);
                break;
        }
    }

    public final /* synthetic */ void zzk(String str, Map map) {
        zzcly zzclyVar = this.zzc;
        if (zzclyVar != null) {
            zzclyVar.zze(str, map);
        }
    }
}
