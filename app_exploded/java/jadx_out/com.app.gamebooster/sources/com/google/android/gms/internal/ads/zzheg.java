package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzhcz;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzheg extends zzhcz.zzf implements Runnable {
    private ListenableFuture zza;

    public zzheg(ListenableFuture listenableFuture) {
        this.zza = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.zza;
        if (listenableFuture != null) {
            zzk(listenableFuture);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcz
    public final void zzc() {
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhcz
    public final String zzd() {
        ListenableFuture listenableFuture = this.zza;
        if (listenableFuture == null) {
            return null;
        }
        String obj = listenableFuture.toString();
        return GD0.m2530l("delegate=[", obj, new StringBuilder(obj.length() + 11), C5126m4.j.f36039e);
    }
}
