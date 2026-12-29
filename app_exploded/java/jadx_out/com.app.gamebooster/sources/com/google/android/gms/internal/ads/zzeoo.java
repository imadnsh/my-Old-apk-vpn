package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzeoo implements zzdoz {
    final /* synthetic */ zzcha zza;
    final /* synthetic */ zzflq zzb;
    final /* synthetic */ zzeoq zzc;

    public zzeoo(zzeoq zzeoqVar, zzcha zzchaVar, zzflq zzflqVar) {
        this.zza = zzchaVar;
        this.zzb = zzflqVar;
        Objects.requireNonNull(zzeoqVar);
        this.zzc = zzeoqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final void zza(boolean z, Context context, zzdep zzdepVar) {
        try {
            com.google.android.gms.ads.internal.zzt.zzb();
            com.google.android.gms.ads.internal.overlay.zzn.zza(context, (AdOverlayInfoParcel) this.zza.get(), true, this.zzc.zzd());
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final zzflq zzb() {
        return this.zzb;
    }
}
