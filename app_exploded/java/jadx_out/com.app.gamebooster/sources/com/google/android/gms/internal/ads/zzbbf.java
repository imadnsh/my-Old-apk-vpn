package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbbf implements Runnable {
    final /* synthetic */ zzbbg zza;

    public zzbbf(zzbbg zzbbgVar) {
        Objects.requireNonNull(zzbbgVar);
        this.zza = zzbbgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbbg zzbbgVar = this.zza;
        synchronized (zzbbgVar.zzp()) {
            if (zzbbgVar.zzq()) {
                return;
            }
            zzbbgVar.zzr(true);
            try {
                zzbbgVar.zzn();
            } catch (Exception e) {
                this.zza.zzo().zzc(2023, -1L, e);
            }
            zzbbg zzbbgVar2 = this.zza;
            synchronized (zzbbgVar2.zzp()) {
                zzbbgVar2.zzr(false);
            }
        }
    }
}
