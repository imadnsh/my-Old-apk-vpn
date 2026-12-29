package com.vungle.ads.internal.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.util.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6358q {

    /* renamed from: a */
    public final Handler f42774a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public final void m28551a(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        this.f42774a.postAtTime(runnable, SystemClock.uptimeMillis() + j);
    }
}
