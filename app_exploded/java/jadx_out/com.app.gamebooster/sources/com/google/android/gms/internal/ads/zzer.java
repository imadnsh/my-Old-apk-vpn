package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzer extends BroadcastReceiver {
    final /* synthetic */ zzes zza;

    public /* synthetic */ zzer(zzes zzesVar, byte[] bArr) {
        Objects.requireNonNull(zzesVar);
        this.zza = zzesVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, Intent intent) {
        this.zza.zzf().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzer.this.zza.zzd(context);
            }
        });
    }
}
