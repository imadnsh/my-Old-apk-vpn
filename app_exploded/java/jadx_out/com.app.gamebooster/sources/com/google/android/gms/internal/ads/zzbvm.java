package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbvm {
    static final com.google.android.gms.ads.internal.util.zzbc zza = new zzbvk();
    static final com.google.android.gms.ads.internal.util.zzbc zzb = new zzbvl();
    private final zzbuy zzc;

    public zzbvm(Context context, VersionInfoParcel versionInfoParcel, String str, zzfrw zzfrwVar) {
        this.zzc = new zzbuy(context, versionInfoParcel, str, zza, zzb, zzfrwVar);
    }

    public final zzbvc zza(String str, zzbvf zzbvfVar, zzbve zzbveVar) {
        return new zzbvq(this.zzc, str, zzbvfVar, zzbveVar);
    }

    public final zzbvv zzb() {
        return new zzbvv(this.zzc);
    }

    public final void zzc() {
        this.zzc.zzc();
    }
}
