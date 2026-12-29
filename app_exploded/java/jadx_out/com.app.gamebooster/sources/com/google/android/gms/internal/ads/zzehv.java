package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzehv implements zzdhi {
    private final Context zza;
    private final zzcfd zzb;

    public zzehv(Context context, zzcfd zzcfdVar) {
        this.zza = context;
        this.zzb = zzcfdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdQ(zzcch zzcchVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdR(zzfmb zzfmbVar) {
        String str = zzfmbVar.zzb.zzb.zze;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zzcfd zzcfdVar = this.zzb;
        Context context = this.zza;
        zzcfdVar.zzd(context, zzfmbVar.zza.zza.zzd);
        zzcfdVar.zzn(context, str);
    }
}
