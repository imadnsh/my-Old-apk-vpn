package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import java.util.Date;

/* renamed from: com.ironsource.Ob */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3550Ob {

    /* renamed from: a */
    private final a f29515a;

    /* renamed from: b */
    protected long f29516b;

    /* renamed from: com.ironsource.Ob$a */
    public class a extends Thread {

        /* renamed from: a */
        private Handler f29517a;

        public /* synthetic */ a(C3550Ob c3550Ob, int i) {
            this();
        }

        /* renamed from: a */
        public Handler m19250a() {
            return this.f29517a;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f29517a = new Handler();
            Looper.loop();
        }

        private a() {
        }
    }

    public C3550Ob() {
        a aVar = new a(this, 0);
        this.f29515a = aVar;
        aVar.start();
        this.f29516b = new Date().getTime();
    }

    /* renamed from: a */
    public boolean m19249a(Object obj) {
        return (obj == null || this.f29515a == null) ? false : true;
    }

    /* renamed from: a */
    public void m19248a(Runnable runnable) {
        Handler m19250a;
        a aVar = this.f29515a;
        if (aVar == null || (m19250a = aVar.m19250a()) == null) {
            return;
        }
        m19250a.post(runnable);
    }
}
