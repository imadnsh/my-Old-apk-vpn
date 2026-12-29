package com.google.android.gms.internal.ads;

import com.ironsource.C5383v8;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzcib implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzcif zzb;

    public zzcib(zzcif zzcifVar, boolean z) {
        this.zza = z;
        Objects.requireNonNull(zzcifVar);
        this.zzb = zzcifVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzI("windowVisibilityChanged", new String[]{C5383v8.f38077k, String.valueOf(this.zza)});
    }
}
