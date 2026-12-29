package com.ironsource;

import com.ironsource.lifecycle.C5120b;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.ironsource.Nb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3532Nb implements InterfaceC3333Ca {

    /* renamed from: b */
    private Timer f29025b;

    /* renamed from: e */
    private long f29028e;

    /* renamed from: f */
    private Runnable f29029f;

    /* renamed from: a */
    private String f29024a = "INTERNAL";

    /* renamed from: c */
    private boolean f29026c = false;

    /* renamed from: d */
    private Long f29027d = null;

    /* renamed from: com.ironsource.Nb$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C3532Nb.this.f29029f.run();
        }
    }

    public C3532Nb(long j, Runnable runnable, boolean z) {
        this.f29028e = j;
        this.f29029f = runnable;
        if (z) {
            m19187g();
        }
    }

    /* renamed from: f */
    private synchronized void m19184f() {
        Timer timer = this.f29025b;
        if (timer != null) {
            timer.cancel();
            this.f29025b = null;
        }
    }

    /* renamed from: h */
    private synchronized void m19185h() {
        if (this.f29025b == null) {
            Timer timer = new Timer();
            this.f29025b = timer;
            timer.schedule(new a(), this.f29028e);
            Calendar.getInstance().setTimeInMillis(this.f29027d.longValue());
        }
    }

    @Override // com.ironsource.InterfaceC3333Ca
    /* renamed from: b */
    public void mo17918b() {
        Long l;
        if (this.f29025b == null && (l = this.f29027d) != null) {
            long longValue = l.longValue() - System.currentTimeMillis();
            this.f29028e = longValue;
            if (longValue > 0) {
                m19185h();
            } else {
                m19186e();
                this.f29029f.run();
            }
        }
    }

    @Override // com.ironsource.InterfaceC3333Ca
    /* renamed from: c */
    public void mo17919c() {
    }

    @Override // com.ironsource.InterfaceC3333Ca
    /* renamed from: d */
    public void mo17920d() {
    }

    /* renamed from: e */
    public void m19186e() {
        m19184f();
        this.f29026c = false;
        this.f29027d = null;
        C5120b.m22366d().m22378b(this);
    }

    /* renamed from: g */
    public void m19187g() {
        if (this.f29026c) {
            return;
        }
        this.f29026c = true;
        C5120b.m22366d().m22376a(this);
        this.f29027d = Long.valueOf(System.currentTimeMillis() + this.f29028e);
        if (C5120b.m22366d().m22382e()) {
            return;
        }
        m19185h();
    }

    @Override // com.ironsource.InterfaceC3333Ca
    /* renamed from: a */
    public void mo17917a() {
        if (this.f29025b != null) {
            m19184f();
        }
    }
}
