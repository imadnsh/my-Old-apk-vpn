package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzqt extends BroadcastReceiver {
    final /* synthetic */ zzqv zza;

    public /* synthetic */ zzqt(zzqv zzqvVar, byte[] bArr) {
        Objects.requireNonNull(zzqvVar);
        this.zza = zzqvVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (isInitialStickyBroadcast()) {
            return;
        }
        zzqv zzqvVar = this.zza;
        zzqvVar.zzh(zzqp.zzb(context, intent, zzqvVar.zzl(), zzqvVar.zzj(), zzqvVar.zzg()));
    }
}
