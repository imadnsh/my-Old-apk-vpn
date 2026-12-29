package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.ironsource.C5126m4;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final /* synthetic */ class zzbqh implements zzbqs {
    static final /* synthetic */ zzbqh zza = new zzbqh();

    private /* synthetic */ zzbqh() {
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* synthetic */ void zza(Object obj, Map map) {
        zzcnl zzcnlVar = (zzcnl) obj;
        zzbqs zzbqsVar = zzbqr.zza;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjL)).booleanValue()) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("canOpenAppGmsgHandler disabled.");
            return;
        }
        String str = (String) map.get(C5126m4.i.f35952Y);
        if (TextUtils.isEmpty(str)) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Package name missing in canOpenApp GMSG.");
            return;
        }
        HashMap hashMap = new HashMap();
        Boolean valueOf = Boolean.valueOf(zzcnlVar.getContext().getPackageManager().getLaunchIntentForPackage(str) != null);
        hashMap.put(str, valueOf);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 13 + valueOf.toString().length());
        sb.append("/canOpenApp;");
        sb.append(str);
        sb.append(";");
        sb.append(valueOf);
        com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
        ((zzbtq) zzcnlVar).zze("openableApp", hashMap);
    }
}
