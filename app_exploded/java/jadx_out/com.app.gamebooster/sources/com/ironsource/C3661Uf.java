package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;
import com.ironsource.mediationsdk.logger.C5171c;

/* renamed from: com.ironsource.Uf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3661Uf extends Thread {

    /* renamed from: b */
    private static C3661Uf f29990b;

    /* renamed from: a */
    private a f29991a;

    /* renamed from: com.ironsource.Uf$a */
    public class a extends HandlerThread {

        /* renamed from: a */
        private Handler f29992a;

        public a(String str) {
            super(str);
            setUncaughtExceptionHandler(new C5171c());
        }

        /* renamed from: a */
        public Handler m19863a() {
            return this.f29992a;
        }

        /* renamed from: b */
        public void m19864b() {
            this.f29992a = new Handler(getLooper());
        }
    }

    private C3661Uf() {
        a aVar = new a(getClass().getSimpleName());
        this.f29991a = aVar;
        aVar.start();
        this.f29991a.m19864b();
    }

    /* renamed from: a */
    public static synchronized C3661Uf m19861a() {
        C3661Uf c3661Uf;
        synchronized (C3661Uf.class) {
            try {
                if (f29990b == null) {
                    f29990b = new C3661Uf();
                }
                c3661Uf = f29990b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3661Uf;
    }

    /* renamed from: a */
    public synchronized void m19862a(Runnable runnable) {
        a aVar = this.f29991a;
        if (aVar == null) {
            return;
        }
        Handler m19863a = aVar.m19863a();
        if (m19863a != null) {
            m19863a.post(runnable);
        }
    }
}
