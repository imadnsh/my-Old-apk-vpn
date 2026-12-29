package io.sentry.android.core;

import android.os.Handler;
import androidx.lifecycle.ProcessLifecycleOwner;
import io.sentry.C6878Y0;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.internal.util.C6981e;
import io.sentry.util.C7385a;
import java.io.Closeable;
import p000.RunnableC11336hr2;

/* renamed from: io.sentry.android.core.I */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6906I implements Closeable {

    /* renamed from: e */
    public static final C6906I f47714e = new C6906I();

    /* renamed from: b */
    public volatile C6904H f47716b;

    /* renamed from: a */
    public final C7385a f47715a = new C7385a();

    /* renamed from: c */
    public final C6926T f47717c = new C6926T(3);

    /* renamed from: d */
    public volatile Boolean f47718d = null;

    /* renamed from: c */
    public final void m30716c(InterfaceC6900F interfaceC6900F) {
        C7385a c7385a = this.f47715a;
        c7385a.m31259c();
        try {
            m30718g(C6878Y0.f47582a);
            if (this.f47716b != null) {
                this.f47716b.f47709a.add(interfaceC6900F);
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m30720i();
    }

    /* renamed from: e */
    public final void m30717e(ILogger iLogger) {
        C6904H c6904h = this.f47716b;
        if (c6904h != null) {
            try {
                ProcessLifecycleOwner.f21152i.f21158f.mo3078a(c6904h);
            } catch (Throwable th) {
                this.f47716b = null;
                iLogger.mo30504f(EnumC7361t2.ERROR, "AppState failed to get Lifecycle and could not install lifecycle observer.", th);
            }
        }
    }

    /* renamed from: g */
    public final void m30718g(ILogger iLogger) {
        if (this.f47716b != null) {
            return;
        }
        try {
            ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f21152i;
            this.f47716b = new C6904H(this);
            if (C6981e.f48074a.mo30837a()) {
                m30717e(iLogger);
                return;
            }
            C6926T c6926t = this.f47717c;
            ((Handler) c6926t.f47826a).post(new RunnableC11336hr2(27, this, iLogger));
        } catch (ClassNotFoundException unused) {
            iLogger.mo30505i(EnumC7361t2.WARNING, "androidx.lifecycle is not available, some features might not be properly working,e.g. Session Tracking, Network and System Events breadcrumbs, etc.", new Object[0]);
        } catch (Throwable th) {
            iLogger.mo30504f(EnumC7361t2.ERROR, "AppState could not register lifecycle observer", th);
        }
    }

    /* renamed from: h */
    public final void m30719h(InterfaceC6900F interfaceC6900F) {
        C7385a c7385a = this.f47715a;
        c7385a.m31259c();
        try {
            if (this.f47716b != null) {
                this.f47716b.f47709a.remove(interfaceC6900F);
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

    /* renamed from: i */
    public final void m30720i() {
        if (this.f47716b == null) {
            return;
        }
        C7385a c7385a = this.f47715a;
        c7385a.m31259c();
        try {
            C6904H c6904h = this.f47716b;
            this.f47716b.f47709a.clear();
            this.f47716b = null;
            c7385a.close();
            if (C6981e.f48074a.mo30837a()) {
                if (c6904h != null) {
                    ProcessLifecycleOwner.f21152i.f21158f.mo3079b(c6904h);
                }
            } else {
                C6926T c6926t = this.f47717c;
                ((Handler) c6926t.f47826a).post(new RunnableC7022t(this, c6904h));
            }
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
