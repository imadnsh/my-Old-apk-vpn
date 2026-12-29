package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzbyz implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbzb zza;

    public zzbyz(zzbzb zzbzbVar) {
        Objects.requireNonNull(zzbzbVar);
        this.zza = zzbzbVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        zzbzb zzbzbVar = this.zza;
        Intent zzb = zzbzbVar.zzb();
        com.google.android.gms.ads.internal.zzt.zzc();
        com.google.android.gms.ads.internal.util.zzs.zzY(zzbzbVar.zzc(), zzb);
    }
}
