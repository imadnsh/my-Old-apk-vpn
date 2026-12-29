package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbgn implements Runnable {
    final /* synthetic */ View zza;
    final /* synthetic */ zzbgr zzb;

    public zzbgn(zzbgr zzbgrVar, View view) {
        this.zza = view;
        Objects.requireNonNull(zzbgrVar);
        this.zzb = zzbgrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb(this.zza);
    }
}
