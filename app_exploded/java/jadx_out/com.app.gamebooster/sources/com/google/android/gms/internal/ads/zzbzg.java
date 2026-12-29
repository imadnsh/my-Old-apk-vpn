package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzbzg implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbzh zza;

    public zzbzg(zzbzh zzbzhVar) {
        Objects.requireNonNull(zzbzhVar);
        this.zza = zzbzhVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.zza.zzg("User canceled the download.");
    }
}
