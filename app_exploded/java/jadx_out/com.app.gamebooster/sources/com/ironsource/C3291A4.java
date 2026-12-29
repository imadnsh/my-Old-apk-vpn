package com.ironsource;

import java.lang.Thread;

/* renamed from: com.ironsource.A4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3291A4 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private Thread.UncaughtExceptionHandler f27975a;

    public C3291A4(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f27975a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C3309B4 c3309b4 = new C3309B4(th);
        if (c3309b4.m17800d()) {
            new C3760a6(c3309b4.m17798b(), "" + System.currentTimeMillis(), "Crash").m20415a();
        }
        this.f27975a.uncaughtException(thread, th);
    }
}
