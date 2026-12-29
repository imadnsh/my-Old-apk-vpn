package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.la */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HandlerThreadC5110la extends HandlerThread {

    /* renamed from: a */
    private Handler f35500a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC5110la(String str) {
        super(str);
        AbstractC10379bz0.m10865q(str, "name");
    }

    /* renamed from: a */
    public final void m22259a(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "task");
        m22257a(this, runnable, 0L, 2, null);
    }

    /* renamed from: b */
    public final void m22261b(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "task");
        Handler handler = this.f35500a;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m22257a(HandlerThreadC5110la handlerThreadC5110la, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        handlerThreadC5110la.m22260a(runnable, j);
    }

    /* renamed from: a */
    public final void m22260a(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "task");
        Handler handler = this.f35500a;
        if (handler != null) {
            handler.postDelayed(runnable, j);
        }
    }

    /* renamed from: a */
    public final void m22258a() {
        this.f35500a = new Handler(getLooper());
    }
}
