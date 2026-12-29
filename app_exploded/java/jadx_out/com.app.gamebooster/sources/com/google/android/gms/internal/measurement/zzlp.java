package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p000.HP0;
import p000.InterfaceC11861l32;
import p000.V11;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final /* synthetic */ class zzlp implements InterfaceC11861l32 {
    static final /* synthetic */ zzlp zza = new zzlp();

    private /* synthetic */ zzlp() {
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        int i = zzlk.zza;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(zzlo.zza);
        return newSingleThreadScheduledExecutor instanceof HP0 ? (HP0) newSingleThreadScheduledExecutor : new V11(newSingleThreadScheduledExecutor);
    }
}
