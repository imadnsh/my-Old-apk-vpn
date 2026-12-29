package com.google.android.gms.internal.ads;

import android.media.AudioTrack$StreamEventCallback;
import android.os.Handler;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zztg {
    final /* synthetic */ zzth zza;
    private final Handler zzb;
    private final AudioTrack$StreamEventCallback zzc;

    public /* synthetic */ zztg(zzth zzthVar, byte[] bArr) {
        Objects.requireNonNull(zzthVar);
        this.zza = zzthVar;
        final Handler zzd = zzfq.zzd(null);
        this.zzb = zzd;
        zzte zzteVar = new zzte(this);
        this.zzc = zzteVar;
        Objects.requireNonNull(zzd);
        zzthVar.zzu().registerStreamEventCallback(new Executor() { // from class: com.google.android.gms.internal.ads.zztf
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                zzd.post(runnable);
            }
        }, zzteVar);
    }

    public final /* synthetic */ void zza() {
        this.zza.zzu().unregisterStreamEventCallback(this.zzc);
        this.zzb.removeCallbacksAndMessages(null);
    }
}
