package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdpx implements zzbqs {
    private final WeakReference zza;
    private final zzftx zzb;
    private final com.google.android.gms.ads.internal.util.client.zzv zzc;
    private final zzfrt zzd;

    public /* synthetic */ zzdpx(zzdpy zzdpyVar, zzftx zzftxVar, com.google.android.gms.ads.internal.util.client.zzv zzvVar, zzfrt zzfrtVar, byte[] bArr) {
        this.zza = new WeakReference(zzdpyVar);
        this.zzb = zzftxVar;
        this.zzc = zzvVar;
        this.zzd = zzfrtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final void zza(Object obj, Map map) {
        zzdpy zzdpyVar = (zzdpy) this.zza.get();
        String str = (String) map.get("u");
        if (zzdpyVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.zzb.zzb(str, this.zzc, this.zzd, zzdpyVar.zzF());
    }
}
