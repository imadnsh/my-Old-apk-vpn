package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzbza implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbzb zza;

    public zzbza(zzbzb zzbzbVar) {
        Objects.requireNonNull(zzbzbVar);
        this.zza = zzbzbVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.zza.zzg("Operation denied by user.");
    }
}
