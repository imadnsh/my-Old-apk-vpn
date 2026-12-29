package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfk implements zzdz {
    private Message zza;

    private zzfk() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zza() {
        Message message = this.zza;
        message.getClass();
        message.sendToTarget();
        this.zza = null;
        zzfl.zzo(this);
    }

    public final zzfk zzb(Message message, zzfl zzflVar) {
        this.zza = message;
        return this;
    }

    public final boolean zzc(Handler handler) {
        Message message = this.zza;
        message.getClass();
        boolean sendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue(message);
        this.zza = null;
        zzfl.zzo(this);
        return sendMessageAtFrontOfQueue;
    }

    public /* synthetic */ zzfk(byte[] bArr) {
    }
}
