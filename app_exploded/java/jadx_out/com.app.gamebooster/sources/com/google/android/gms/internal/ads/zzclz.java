package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzclz implements View.OnAttachStateChangeListener {
    final /* synthetic */ zzcer zza;
    final /* synthetic */ zzcmj zzb;

    public zzclz(zzcmj zzcmjVar, zzcer zzcerVar) {
        this.zza = zzcerVar;
        Objects.requireNonNull(zzcmjVar);
        this.zzb = zzcmjVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.zzb.zzZ(view, this.zza, 10);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
