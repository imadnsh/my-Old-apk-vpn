package io.sentry.android.core;

import com.facebook.react.modules.appstate.AppStateModule;
import io.sentry.AbstractC6855S1;
import io.sentry.C6832M1;
import io.sentry.C7176g;
import io.sentry.EnumC7361t2;
import io.sentry.transport.C7365d;
import io.sentry.util.C7385a;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;
import p000.C10502cl2;

/* renamed from: io.sentry.android.core.h0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6957h0 implements InterfaceC6900F {

    /* renamed from: b */
    public final long f47944b;

    /* renamed from: c */
    public Future f47945c;

    /* renamed from: f */
    public final boolean f47948f;

    /* renamed from: g */
    public final boolean f47949g;

    /* renamed from: a */
    public final AtomicLong f47943a = new AtomicLong(0);

    /* renamed from: d */
    public final C7385a f47946d = new C7385a();

    /* renamed from: e */
    public final C6832M1 f47947e = C6832M1.f47488a;

    /* renamed from: h */
    public final C7365d f47950h = C7365d.f49364a;

    public C6957h0(long j, boolean z, boolean z2) {
        this.f47944b = j;
        this.f47948f = z;
        this.f47949g = z2;
    }

    /* renamed from: a */
    public final void m30808a(String str) {
        if (this.f47949g) {
            C7176g c7176g = new C7176g();
            c7176g.f48728e = "navigation";
            c7176g.m31122d(str, "state");
            c7176g.f48730g = "app.lifecycle";
            c7176g.f48732i = EnumC7361t2.INFO;
            this.f47947e.mo30555e(c7176g);
        }
    }

    /* renamed from: b */
    public final void m30809b() {
        C7385a c7385a = this.f47946d;
        c7385a.m31259c();
        try {
            Future future = this.f47945c;
            if (future != null) {
                future.cancel(false);
                this.f47945c = null;
            }
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: e */
    public final void mo30707e() {
        m30809b();
        this.f47950h.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C10502cl2 c10502cl2 = new C10502cl2(this, 18);
        C6832M1 c6832m1 = this.f47947e;
        c6832m1.getClass();
        AbstractC6855S1.m30600c(null, c10502cl2);
        AtomicLong atomicLong = this.f47943a;
        long j = atomicLong.get();
        boolean z = j == 0 || j + this.f47944b <= currentTimeMillis;
        if (z && this.f47948f) {
            c6832m1.mo30568s();
        }
        c6832m1.mo30560j().getReplayController().mo30433c(z);
        atomicLong.set(currentTimeMillis);
        m30808a("foreground");
    }

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: g */
    public final void mo30708g() {
        this.f47950h.getClass();
        this.f47943a.set(System.currentTimeMillis());
        C6832M1 c6832m1 = this.f47947e;
        c6832m1.mo30560j().getReplayController().mo30434g();
        C7385a c7385a = this.f47946d;
        c7385a.m31259c();
        try {
            m30809b();
            RunnableC7022t runnableC7022t = new RunnableC7022t(this, 3);
            try {
                this.f47945c = c6832m1.mo30560j().getTimerExecutorService().mo31123a(this.f47944b, runnableC7022t);
            } catch (Throwable th) {
                c6832m1.mo30560j().getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to schedule end of session. Ending it now.", th);
                runnableC7022t.run();
            }
            c7385a.close();
            m30808a(AppStateModule.APP_STATE_BACKGROUND);
        } catch (Throwable th2) {
            try {
                c7385a.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
