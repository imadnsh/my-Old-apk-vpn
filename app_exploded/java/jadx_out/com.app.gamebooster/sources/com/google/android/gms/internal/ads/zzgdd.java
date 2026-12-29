package com.google.android.gms.internal.ads;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzgdd implements ThreadFactory {
    private final ThreadFactory zza = Executors.defaultThreadFactory();

    private zzgdd() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.zza.newThread(runnable);
        if (newThread == null) {
            throw new NullPointerException("Default ThreadFactory returned null thread");
        }
        newThread.setName("punch".concat(String.valueOf(newThread.getName())));
        return newThread;
    }

    public /* synthetic */ zzgdd(byte[] bArr) {
    }
}
