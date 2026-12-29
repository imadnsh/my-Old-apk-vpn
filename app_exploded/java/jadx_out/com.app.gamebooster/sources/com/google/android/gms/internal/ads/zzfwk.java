package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfwk extends zzfwg {
    private final zzfwi zza;
    private zzfzo zzc;
    private zzfyk zzd;
    private final String zzg;
    private final zzfxv zzb = new zzfxv();
    private boolean zze = false;
    private boolean zzf = false;
    private final zzfwn zzh = new zzfwn();

    public zzfwk(zzfwh zzfwhVar, zzfwi zzfwiVar, String str) {
        this.zza = zzfwiVar;
        this.zzg = str;
        zzk(null);
        if (zzfwiVar.zzi() == zzfwj.HTML || zzfwiVar.zzi() == zzfwj.JAVASCRIPT) {
            this.zzd = new zzfyl(str, zzfwiVar.zzf());
        } else {
            this.zzd = new zzfyp(str, zzfwiVar.zze(), null);
        }
        this.zzd.zza();
        zzfxr.zza().zzb(this);
        this.zzd.zzj(zzfwhVar);
    }

    private final void zzk(View view) {
        this.zzc = new zzfzo(view);
    }

    @Override // com.google.android.gms.internal.ads.zzfwg
    public final void zza() {
        if (this.zze || this.zzd == null) {
            return;
        }
        this.zze = true;
        zzfxr.zza().zzc(this);
        this.zzd.zzo(zzfxz.zza().zzg());
        this.zzd.zzn(zzfxp.zza().zzb());
        zzfyk zzfykVar = this.zzd;
        List<zzfxa> zzd = zzfxb.zza(zzfxw.zza().zzb()).zzd();
        try {
            JSONArray jSONArray = new JSONArray();
            for (zzfxa zzfxaVar : zzd) {
                for (String str : zzfxaVar.zzd()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("mechanism", zzfxaVar.zza());
                    jSONObject.put("executionEnvironment", zzfxaVar.zzb().toString());
                    jSONObject.put("version", str);
                    jSONArray.put(jSONObject);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            zzfyt.zzc(jSONObject2, "supportedAttestationMechanisms", jSONArray);
            zzfxy.zza().zzj(zzfykVar.zzd(), jSONObject2);
        } catch (JSONException e) {
            zzfyu.zza("Error creating JSON object publishSupportedAttestationMechanisms", e);
        }
        this.zzd.zzk(this, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfwg
    public final void zzb(View view) {
        if (this.zzf || zzi() == view) {
            return;
        }
        this.zzh.zza(view);
        zzk(view);
        this.zzd.zzp();
        Collection<zzfwk> zze = zzfxr.zza().zze();
        if (zze == null || zze.isEmpty()) {
            return;
        }
        for (zzfwk zzfwkVar : zze) {
            if (zzfwkVar != this && zzfwkVar.zzi() == view) {
                zzfwkVar.zzc.clear();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfwg
    public final void zzc() {
        if (this.zzf) {
            return;
        }
        this.zzh.zzb();
        this.zzc.clear();
        if (!this.zzf) {
            this.zzb.zzc();
        }
        this.zzf = true;
        this.zzd.zzm();
        zzfxr.zza().zzd(this);
        this.zzd.zzb();
        this.zzd = null;
    }

    @Override // com.google.android.gms.internal.ads.zzfwg
    public final void zzd(View view, zzfwq zzfwqVar, String str) {
        if (this.zzf) {
            return;
        }
        this.zzb.zzb(view, zzfwqVar, "Ad overlay");
    }

    public final List zzf() {
        return this.zzb.zza();
    }

    public final zzfyk zzg() {
        return this.zzd;
    }

    public final String zzh() {
        return this.zzg;
    }

    public final View zzi() {
        return (View) this.zzc.get();
    }

    public final boolean zzj() {
        return this.zze && !this.zzf;
    }
}
