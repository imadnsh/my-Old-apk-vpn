package com.ironsource;

import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.ironsource.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC4985f<T> {

    /* renamed from: a */
    private Object f35030a = new Object();

    /* renamed from: b */
    private Timer f35031b;

    /* renamed from: c */
    protected long f35032c;

    /* renamed from: d */
    protected T f35033d;

    /* renamed from: com.ironsource.f$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AbstractC4985f.this.mo17864b();
        }
    }

    public AbstractC4985f() {
    }

    /* renamed from: a */
    public boolean m21705a() {
        return this.f35032c <= 0;
    }

    /* renamed from: b */
    public abstract void mo17864b();

    /* renamed from: c */
    public void m21706c() {
        synchronized (this.f35030a) {
            try {
                Timer timer = this.f35031b;
                if (timer != null) {
                    timer.cancel();
                    this.f35031b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public void m21707d() {
        this.f35033d = null;
    }

    /* renamed from: a */
    public void m21704a(T t) {
        if (m21705a() || t == null) {
            return;
        }
        this.f35033d = t;
        m21706c();
        synchronized (this.f35030a) {
            Timer timer = new Timer();
            this.f35031b = timer;
            timer.schedule(new a(), this.f35032c);
        }
    }

    public AbstractC4985f(long j) {
        this.f35032c = j;
    }
}
