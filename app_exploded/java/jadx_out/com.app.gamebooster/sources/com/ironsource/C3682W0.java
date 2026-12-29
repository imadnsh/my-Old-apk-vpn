package com.ironsource;

import com.ironsource.C3646U0;
import com.ironsource.lifecycle.C5120b;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.ironsource.W0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3682W0 {

    /* renamed from: a */
    private final C3646U0 f30089a;

    /* renamed from: b */
    private final InterfaceC3729Yb f30090b;

    /* renamed from: c */
    private final C3514Mb f30091c = m20003c();

    /* renamed from: d */
    private Timer f30092d;

    /* renamed from: com.ironsource.W0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3682W0.this.f30090b.mo20278b();
        }
    }

    /* renamed from: com.ironsource.W0$b */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C3682W0.this.f30090b.mo20278b();
        }
    }

    public C3682W0(C3646U0 c3646u0, InterfaceC3729Yb interfaceC3729Yb) {
        this.f30089a = c3646u0;
        this.f30090b = interfaceC3729Yb;
    }

    /* renamed from: b */
    private synchronized void m20002b(long j) {
        m20004j();
        Timer timer = new Timer();
        this.f30092d = timer;
        timer.schedule(new b(), j);
    }

    /* renamed from: c */
    private C3514Mb m20003c() {
        return new C3514Mb(new a(), C5120b.m22366d(), new C3303Ag());
    }

    /* renamed from: j */
    private synchronized void m20004j() {
        Timer timer = this.f30092d;
        if (timer != null) {
            timer.cancel();
            this.f30092d = null;
        }
    }

    /* renamed from: d */
    public boolean m20008d() {
        return this.f30089a.m19821c() > 0;
    }

    /* renamed from: e */
    public void m20009e() {
        if (this.f30089a.m19823e()) {
            IronLog.INTERNAL.verbose();
            m20002b(this.f30089a.m19821c());
        }
    }

    /* renamed from: f */
    public void m20010f() {
        if (this.f30089a.m19819a() == C3646U0.a.AUTOMATIC_LOAD_AFTER_CLOSE) {
            IronLog.INTERNAL.verbose();
            m20002b(this.f30089a.m19822d());
        }
    }

    /* renamed from: g */
    public void m20011g() {
        if (this.f30089a.m19823e()) {
            IronLog.INTERNAL.verbose();
            m20002b(0L);
        }
    }

    /* renamed from: h */
    public void m20012h() {
        if (this.f30089a.m19819a() != C3646U0.a.AUTOMATIC_LOAD_WHILE_SHOW || this.f30089a.m19822d() < 0) {
            return;
        }
        IronLog.INTERNAL.verbose();
        m20002b(this.f30089a.m19822d());
    }

    /* renamed from: i */
    public void m20013i() {
        C3514Mb c3514Mb = this.f30091c;
        if (c3514Mb != null) {
            c3514Mb.m19051b();
        }
    }

    /* renamed from: k */
    public void m20014k() {
        if (this.f30089a.m19819a() != C3646U0.a.MANUAL_WITH_AUTOMATIC_RELOAD || this.f30089a.m19820b() <= 0) {
            return;
        }
        IronLog.INTERNAL.verbose();
        m20006a(this.f30089a.m19820b());
    }

    /* renamed from: a */
    public void m20005a() {
        if (this.f30089a.m19819a() == C3646U0.a.MANUAL_WITH_AUTOMATIC_RELOAD) {
            IronLog.INTERNAL.verbose();
            m20013i();
        }
    }

    /* renamed from: b */
    public C3646U0 m20007b() {
        return this.f30089a;
    }

    /* renamed from: a */
    public void m20006a(long j) {
        C3514Mb c3514Mb = this.f30091c;
        if (c3514Mb != null) {
            c3514Mb.m19050a(j);
        }
    }
}
