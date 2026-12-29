package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfzn extends zzfzi {
    public zzfzn(zzfzb zzfzbVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(zzfzbVar, hashSet, jSONObject, j);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        zzfzb zzfzbVar = this.zzd;
        JSONObject jSONObject = this.zzb;
        if (zzfyt.zzg(jSONObject, zzfzbVar.zzd())) {
            return null;
        }
        zzfzbVar.zze(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfzj, android.os.AsyncTask
    /* renamed from: zza */
    public final void onPostExecute(String str) {
        zzfxr zza;
        if (!TextUtils.isEmpty(str) && (zza = zzfxr.zza()) != null) {
            for (zzfwk zzfwkVar : zza.zze()) {
                if (((zzfzi) this).zza.contains(zzfwkVar.zzh())) {
                    zzfwkVar.zzg().zzh(str, this.zzc);
                }
            }
        }
        super.onPostExecute(str);
    }
}
