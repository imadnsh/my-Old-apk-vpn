package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcoy implements zzipf {
    private final zzcoq zza;

    private zzcoy(zzcoq zzcoqVar) {
        this.zza = zzcoqVar;
    }

    public static zzcoy zzc(zzcoq zzcoqVar) {
        return new zzcoy(zzcoqVar);
    }

    public static WeakReference zzd(zzcoq zzcoqVar) {
        WeakReference zzc = zzcoqVar.zzc();
        zzipn.zzb(zzc);
        return zzc;
    }

    public final WeakReference zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
