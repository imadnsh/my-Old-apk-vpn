package com.ironsource;

import android.util.Log;
import com.ironsource.lifecycle.C5120b;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.ironsource.Mb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3514Mb {

    /* renamed from: g */
    private static final String f28977g = "Mb";

    /* renamed from: a */
    private final C5120b f28978a;

    /* renamed from: b */
    private final Runnable f28979b;

    /* renamed from: c */
    private final C3303Ag f28980c;

    /* renamed from: e */
    private Timer f28982e;

    /* renamed from: d */
    private final Object f28981d = new Object();

    /* renamed from: f */
    private final InterfaceC3333Ca f28983f = new a();

    /* renamed from: com.ironsource.Mb$a */
    public class a implements InterfaceC3333Ca {
        public a() {
        }

        @Override // com.ironsource.InterfaceC3333Ca
        /* renamed from: a */
        public void mo17917a() {
            C3514Mb.this.f28980c.m17664c(System.currentTimeMillis());
            C3514Mb.this.m19045c();
        }

        @Override // com.ironsource.InterfaceC3333Ca
        /* renamed from: b */
        public void mo17918b() {
            C3514Mb.this.f28980c.m17663b(System.currentTimeMillis());
            C3514Mb c3514Mb = C3514Mb.this;
            c3514Mb.m19043b(c3514Mb.f28980c.m17660a());
        }

        @Override // com.ironsource.InterfaceC3333Ca
        /* renamed from: c */
        public void mo17919c() {
        }

        @Override // com.ironsource.InterfaceC3333Ca
        /* renamed from: d */
        public void mo17920d() {
        }
    }

    /* renamed from: com.ironsource.Mb$b */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C3514Mb c3514Mb = C3514Mb.this;
            c3514Mb.f28978a.m22378b(c3514Mb.f28983f);
            C3514Mb.this.f28980c.m17662b();
            C3514Mb.this.f28979b.run();
        }
    }

    public C3514Mb(Runnable runnable, C5120b c5120b, C3303Ag c3303Ag) {
        this.f28979b = runnable;
        this.f28978a = c5120b;
        this.f28980c = c3303Ag;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m19045c() {
        synchronized (this.f28981d) {
            try {
                Timer timer = this.f28982e;
                if (timer != null) {
                    timer.cancel();
                    this.f28982e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m19049a() {
        m19050a(0L);
    }

    /* renamed from: b */
    public void m19051b() {
        m19045c();
        this.f28978a.m22378b(this.f28983f);
        this.f28980c.m17662b();
    }

    /* renamed from: a */
    public void m19050a(long j) {
        if (j < 0) {
            Log.d(f28977g, "cannot start timer with delay < 0");
            return;
        }
        this.f28978a.m22376a(this.f28983f);
        this.f28980c.m17661a(j);
        if (this.f28978a.m22382e()) {
            this.f28980c.m17664c(System.currentTimeMillis());
        } else {
            m19043b(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m19043b(long j) {
        synchronized (this.f28981d) {
            m19045c();
            Timer timer = new Timer();
            this.f28982e = timer;
            timer.schedule(new b(), j);
        }
    }
}
