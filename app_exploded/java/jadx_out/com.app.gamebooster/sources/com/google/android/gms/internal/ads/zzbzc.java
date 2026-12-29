package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzbzc implements View.OnClickListener {
    final /* synthetic */ zzbze zza;

    public zzbzc(zzbze zzbzeVar) {
        Objects.requireNonNull(zzbzeVar);
        this.zza = zzbzeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.zza.zzb(true);
    }
}
