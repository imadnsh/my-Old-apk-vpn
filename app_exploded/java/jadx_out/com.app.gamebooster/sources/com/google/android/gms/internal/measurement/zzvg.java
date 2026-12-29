package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executor;
import p000.InterfaceC0048Ai;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzvg implements Runnable {
    private InterfaceC0048Ai zza;
    private Executor zzb;

    public zzvg(InterfaceC0048Ai interfaceC0048Ai, Executor executor) {
        interfaceC0048Ai.getClass();
        this.zza = interfaceC0048Ai;
        executor.getClass();
        this.zzb = executor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza = null;
        this.zzb = null;
    }

    public final /* synthetic */ InterfaceC0048Ai zza() {
        return this.zza;
    }

    public final /* synthetic */ Executor zzb() {
        return this.zzb;
    }
}
