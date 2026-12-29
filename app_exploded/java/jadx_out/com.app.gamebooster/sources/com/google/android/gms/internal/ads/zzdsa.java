package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.ViewGroup;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdsa implements zzbmt {
    final /* synthetic */ zzdtb zza;
    final /* synthetic */ ViewGroup zzb;

    public zzdsa(zzdtb zzdtbVar, ViewGroup viewGroup) {
        this.zza = zzdtbVar;
        this.zzb = viewGroup;
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final void zza() {
        zzgzb zzgzbVar = zzdrz.zza;
        zzdtb zzdtbVar = this.zza;
        Map zzi = zzdtbVar.zzi();
        if (zzi == null) {
            return;
        }
        int size = zzgzbVar.size();
        int i = 0;
        while (i < size) {
            Object obj = zzi.get((String) zzgzbVar.get(i));
            i++;
            if (obj != null) {
                zzdtbVar.onClick(this.zzb);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final void zzb(MotionEvent motionEvent) {
        this.zza.onTouch(null, motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final JSONObject zzc() {
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzbmt
    public final JSONObject zzd() {
        return this.zza.zzo();
    }
}
