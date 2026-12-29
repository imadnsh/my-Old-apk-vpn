package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzvg extends Handler {
    final /* synthetic */ zzvi zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzvg(zzvi zzviVar, Looper looper) {
        super(looper);
        Objects.requireNonNull(zzviVar);
        this.zza = zzviVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.zza.zzh(message);
    }
}
