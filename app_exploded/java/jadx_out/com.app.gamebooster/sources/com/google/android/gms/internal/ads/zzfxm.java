package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfxm implements Runnable {
    final /* synthetic */ zzfxn zza;

    public zzfxm(zzfxn zzfxnVar) {
        Objects.requireNonNull(zzfxnVar);
        this.zza = zzfxnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfxn zzfxnVar = this.zza;
        AtomicBoolean zzf = zzfxnVar.zzf();
        float zzc = zzfxnVar.zzc();
        zzf.set(false);
        if (((Float) zzfxnVar.zze().getAndSet(Float.valueOf(zzc))).floatValue() != zzc) {
            zzfxnVar.zzd().post(new zzfxl(this, zzc));
        }
    }
}
