package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzedx {
    private final zzedh zza;
    private final zzdyk zzb;
    private final Object zzc = new Object();
    private final List zzd = new ArrayList();
    private boolean zze;

    public zzedx(zzedh zzedhVar, zzdyk zzdykVar) {
        this.zza = zzedhVar;
        this.zzb = zzdykVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final void zzc(List list) {
        String str;
        zzdyj zzc;
        zzbyu zzbyuVar;
        synchronized (this.zzc) {
            try {
                if (this.zze) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzbst zzbstVar = (zzbst) it.next();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkY)).booleanValue()) {
                        zzdyj zzc2 = this.zzb.zzc(zzbstVar.zza);
                        if (zzc2 != null && (zzbyuVar = zzc2.zzc) != null) {
                            str = zzbyuVar.toString();
                        }
                        str = "";
                    } else {
                        str = "";
                    }
                    String str2 = str;
                    boolean z = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkZ)).booleanValue() && (zzc = this.zzb.zzc(zzbstVar.zza)) != null && zzc.zzd;
                    List list2 = this.zzd;
                    String str3 = zzbstVar.zza;
                    list2.add(new zzedw(str3, str2, this.zzb.zzd(str3), zzbstVar.zzb ? 1 : 0, zzbstVar.zzd, zzbstVar.zzc, z));
                }
                this.zze = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zza() {
        this.zza.zzb(new zzedv(this));
    }

    public final JSONArray zzb() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.zzc) {
            try {
                if (!this.zze) {
                    zzedh zzedhVar = this.zza;
                    if (!zzedhVar.zze()) {
                        zza();
                        return jSONArray;
                    }
                    zzc(zzedhVar.zzd());
                }
                Iterator it = this.zzd.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((zzedw) it.next()).zza());
                }
                return jSONArray;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
