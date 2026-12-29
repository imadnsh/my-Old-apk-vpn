package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbjj {
    private final List zza = new ArrayList();
    private final List zzb = new ArrayList();
    private final List zzc = new ArrayList();

    public final void zza(zzbji zzbjiVar) {
        this.zza.add(zzbjiVar);
    }

    public final void zzb(zzbji zzbjiVar) {
        this.zzb.add(zzbjiVar);
    }

    public final void zzc(zzbji zzbjiVar) {
        this.zzc.add(zzbjiVar);
    }

    public final void zzd(SharedPreferences.Editor editor, int i, JSONObject jSONObject) {
        for (zzbji zzbjiVar : this.zza) {
            if (zzbjiVar.zzm() == 1) {
                zzbjiVar.zzb(editor, zzbjiVar.zzc(jSONObject));
            }
        }
        if (jSONObject != null) {
            editor.putString("flag_configuration", jSONObject.toString());
        } else {
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Flag Json is null.");
        }
    }

    public final List zze() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.zzb.iterator();
        while (it.hasNext()) {
            String str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd((zzbji) it.next());
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        arrayList.addAll(zzbjs.zza());
        return arrayList;
    }

    public final List zzf() {
        List zze = zze();
        Iterator it = this.zzc.iterator();
        while (it.hasNext()) {
            String str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd((zzbji) it.next());
            if (!TextUtils.isEmpty(str)) {
                zze.add(str);
            }
        }
        zze.addAll(zzbjs.zzb());
        return zze;
    }
}
