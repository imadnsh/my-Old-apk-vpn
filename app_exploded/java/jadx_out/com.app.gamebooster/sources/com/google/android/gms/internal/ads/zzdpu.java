package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.ironsource.C5126m4;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdpu implements zzbqs {
    private final WeakReference zza;

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final void zza(Object obj, Map map) {
        zzdpy zzdpyVar = (zzdpy) this.zza.get();
        if (zzdpyVar != null && "_ac".equals((String) map.get(C5126m4.i.f35978m0))) {
            zzdpyVar.zzD().onAdClicked();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmz)).booleanValue()) {
                zzdpyVar.zzE().zzdv();
                if (TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                    return;
                }
                zzdpyVar.zzE().zzdU();
            }
        }
    }
}
