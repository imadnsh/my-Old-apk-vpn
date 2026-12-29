package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdpw implements zzbqs {
    private final WeakReference zza;
    private final WeakReference zzb;

    public /* synthetic */ zzdpw(zzdpy zzdpyVar, View view, byte[] bArr) {
        this.zza = new WeakReference(zzdpyVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoX)).booleanValue()) {
            this.zzb = new WeakReference(view);
        } else {
            this.zzb = new WeakReference(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final void zza(Object obj, Map map) {
        zzdpy zzdpyVar = (zzdpy) this.zza.get();
        if (zzdpyVar == null) {
            return;
        }
        zzdpyVar.zzC().zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoX)).booleanValue()) {
            zzdpyVar.zzB((View) this.zzb.get());
        }
    }
}
