package com.google.android.gms.internal.measurement;

import com.ironsource.C5126m4;
import p000.AbstractC10379bz0;
import p000.YE1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzwz implements Runnable {
    final /* synthetic */ YE1 zza;
    final /* synthetic */ zzws zzb;
    final /* synthetic */ Runnable zzc;

    public zzwz(YE1 ye1, zzws zzwsVar, Runnable runnable) {
        this.zza = ye1;
        this.zzb = zzwsVar;
        this.zzc = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((zzxe) this.zza.f18428a) != null) {
            throw null;
        }
        zzws zzwsVar = this.zzb;
        AbstractC10379bz0.m10863o(zzwsVar, "null cannot be cast to non-null type com.google.apps.tiktok.tracing.Trace");
        Runnable runnable = this.zzc;
        zzws zzc = zzvy.zzc(zzvy.zzd(), zzwsVar);
        try {
            runnable.run();
        } finally {
        }
    }

    public final String toString() {
        Runnable runnable = this.zzc;
        StringBuilder sb = new StringBuilder(runnable.toString().length() + 14);
        sb.append("propagating=[");
        sb.append(runnable);
        sb.append(C5126m4.j.f36039e);
        return sb.toString();
    }
}
