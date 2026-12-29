package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzatr {
    private final Executor zza;

    public zzatr(Handler handler) {
        this.zza = new zzatp(this, handler);
    }

    public final void zza(zzaua zzauaVar, zzaug zzaugVar, Runnable runnable) {
        zzauaVar.zzp();
        zzauaVar.zzc("post-response");
        ((zzatp) this.zza).zza.post(new zzatq(zzauaVar, zzaugVar, runnable));
    }

    public final void zzb(zzaua zzauaVar, zzauj zzaujVar) {
        zzauaVar.zzc("post-error");
        ((zzatp) this.zza).zza.post(new zzatq(zzauaVar, zzaug.zzb(zzaujVar), null));
    }
}
