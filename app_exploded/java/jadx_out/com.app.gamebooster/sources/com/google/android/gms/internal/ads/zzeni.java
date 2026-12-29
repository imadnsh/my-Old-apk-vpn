package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeni {
    private final String zzc;
    private zzflt zzd = null;
    private zzflq zze = null;
    private com.google.android.gms.ads.internal.client.zzv zzf = null;
    private final Map zzb = AbstractC8432xM.m35727m();
    private final List zza = Collections.synchronizedList(new ArrayList());

    public zzeni(String str) {
        this.zzc = str;
    }

    private final synchronized void zzj(zzflq zzflqVar, int i) {
        Map map = this.zzb;
        String zzl = zzl(zzflqVar);
        if (map.containsKey(zzl)) {
            return;
        }
        Bundle bundle = new Bundle();
        JSONObject jSONObject = zzflqVar.zzv;
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                bundle.putString(next, jSONObject.getString(next));
            } catch (JSONException unused) {
            }
        }
        com.google.android.gms.ads.internal.client.zzv zzvVar = new com.google.android.gms.ads.internal.client.zzv(zzflqVar.zzE, 0L, null, bundle, zzflqVar.zzF, zzflqVar.zzG, zzflqVar.zzH, zzflqVar.zzI);
        try {
            this.zza.add(i, zzvVar);
        } catch (IndexOutOfBoundsException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdapterResponseInfoCollector.addAdapterResponseInfoEntryAtLocation");
        }
        this.zzb.put(zzl, zzvVar);
    }

    private final void zzk(zzflq zzflqVar, long j, com.google.android.gms.ads.internal.client.zze zzeVar, boolean z) {
        Map map = this.zzb;
        String zzl = zzl(zzflqVar);
        if (map.containsKey(zzl)) {
            if (this.zze == null) {
                this.zze = zzflqVar;
            }
            com.google.android.gms.ads.internal.client.zzv zzvVar = (com.google.android.gms.ads.internal.client.zzv) map.get(zzl);
            zzvVar.zzb = j;
            zzvVar.zzc = zzeVar;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhW)).booleanValue() && z) {
                this.zzf = zzvVar;
            }
        }
    }

    private static String zzl(zzflq zzflqVar) {
        return ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue() ? zzflqVar.zzap : zzflqVar.zzw;
    }

    public final void zza(zzflt zzfltVar) {
        this.zzd = zzfltVar;
    }

    public final void zzb(zzflq zzflqVar) {
        zzj(zzflqVar, this.zza.size());
    }

    public final synchronized void zzc(String str, List list) {
        Map map = this.zzb;
        if (map.containsKey(str)) {
            com.google.android.gms.ads.internal.client.zzv zzvVar = (com.google.android.gms.ads.internal.client.zzv) map.get(str);
            List list2 = this.zza;
            int indexOf = list2.indexOf(zzvVar);
            try {
                list2.remove(indexOf);
            } catch (IndexOutOfBoundsException e) {
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "AdapterResponseInfoCollector.replaceAdapterResponseInfoEntry");
            }
            this.zzb.remove(str);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzj((zzflq) it.next(), indexOf);
                indexOf++;
            }
        }
    }

    public final void zzd(zzflq zzflqVar, long j, com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzk(zzflqVar, j, null, true);
    }

    public final void zze(zzflq zzflqVar, long j, com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzk(zzflqVar, j, zzeVar, false);
    }

    public final zzddv zzf() {
        return new zzddv(this.zze, "", this, this.zzd, this.zzc);
    }

    public final com.google.android.gms.ads.internal.client.zzv zzg() {
        return this.zzf;
    }

    public final List zzh() {
        return this.zza;
    }

    public final void zzi(zzflq zzflqVar) {
        Map map = this.zzb;
        Object obj = map.get(zzl(zzflqVar));
        List list = this.zza;
        int indexOf = list.indexOf(obj);
        if (indexOf < 0 || indexOf >= map.size()) {
            indexOf = list.indexOf(this.zzf);
        }
        if (indexOf < 0 || indexOf >= map.size()) {
            return;
        }
        this.zzf = (com.google.android.gms.ads.internal.client.zzv) list.get(indexOf);
        while (true) {
            indexOf++;
            if (indexOf >= list.size()) {
                return;
            }
            com.google.android.gms.ads.internal.client.zzv zzvVar = (com.google.android.gms.ads.internal.client.zzv) list.get(indexOf);
            zzvVar.zzb = 0L;
            zzvVar.zzc = null;
        }
    }
}
