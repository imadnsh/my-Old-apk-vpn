package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfwl implements View.OnAttachStateChangeListener {
    final /* synthetic */ zzfwn zza;

    public zzfwl(zzfwn zzfwnVar) {
        Objects.requireNonNull(zzfwnVar);
        this.zza = zzfwnVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.zza.zzc(view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.zza.zzd(view);
    }
}
