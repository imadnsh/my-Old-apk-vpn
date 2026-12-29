package com.unity3d.coherence;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import p000.RunnableC1311Tj;
import p000.T41;

/* renamed from: com.unity3d.coherence.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5800c {

    /* renamed from: d */
    public static volatile C5800c f41378d;

    /* renamed from: a */
    public final C5801d f41379a;

    /* renamed from: b */
    public final T41 f41380b;

    /* renamed from: c */
    public final long f41381c;

    public C5800c(Context context) {
        long init = CoherenceBridge.init(new Coherence(context, context.getSharedPreferences("com.unity3d.coherence.prefs", 0)), context, "0.3.0", 2);
        if (init == 0) {
            throw new IllegalStateException("native initialization returned null (source=2)");
        }
        this.f41381c = init;
        this.f41379a = new C5801d(this);
        this.f41380b = new T41(this, 0);
        try {
            RunnableC1311Tj runnableC1311Tj = new RunnableC1311Tj(init, (Application) context.getApplicationContext());
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnableC1311Tj.run();
            } else {
                new Handler(Looper.getMainLooper()).post(runnableC1311Tj);
            }
        } catch (RuntimeException unused) {
        }
        try {
            Thread thread = new Thread(new RunnableC5799b(init), "udl-warm");
            thread.setDaemon(true);
            thread.start();
        } catch (Throwable unused2) {
        }
    }
}
