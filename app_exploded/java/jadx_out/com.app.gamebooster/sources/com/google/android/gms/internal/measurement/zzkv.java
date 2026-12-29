package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.C12083mS1;
import p000.InterfaceC0048Ai;
import p000.Xe2;
import p000.Ye2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzkv extends BroadcastReceiver {
    final /* synthetic */ AtomicBoolean zza;
    final /* synthetic */ Context zzb;
    final /* synthetic */ C12083mS1 zzc;
    final /* synthetic */ InterfaceC0048Ai zzd;
    final /* synthetic */ Executor zze;

    public zzkv(AtomicBoolean atomicBoolean, Context context, C12083mS1 c12083mS1, InterfaceC0048Ai interfaceC0048Ai, Executor executor) {
        this.zza = atomicBoolean;
        this.zzb = context;
        this.zzc = c12083mS1;
        this.zzd = interfaceC0048Ai;
        this.zze = executor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.zza.compareAndSet(false, true)) {
            zzky.zzh(this.zzb, this);
            C12083mS1 c12083mS1 = this.zzc;
            InterfaceC0048Ai interfaceC0048Ai = this.zzd;
            Executor executor = this.zze;
            Ye2 ye2 = new Ye2();
            ye2.f18740b = new Xe2(ye2, interfaceC0048Ai);
            executor.execute(ye2);
            c12083mS1.setFuture(ye2);
        }
    }
}
