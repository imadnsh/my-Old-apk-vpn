package io.sentry.android.ndk;

import io.sentry.AbstractC6820J1;
import io.sentry.C6808G1;
import io.sentry.C6864U2;
import io.sentry.C7176g;
import io.sentry.C7185h3;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.RunnableC6909J0;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.ndk.NativeScope;
import io.sentry.protocol.C7279I;
import io.sentry.util.AbstractC7386b;

/* renamed from: io.sentry.android.ndk.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7039d extends AbstractC6820J1 {

    /* renamed from: a */
    public final C6864U2 f48299a;

    /* renamed from: b */
    public final NativeScope f48300b;

    public C7039d(SentryAndroidOptions sentryAndroidOptions) {
        NativeScope nativeScope = new NativeScope();
        AbstractC7386b.m31279t(sentryAndroidOptions, "The SentryOptions object is required.");
        this.f48299a = sentryAndroidOptions;
        this.f48300b = nativeScope;
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: b */
    public final void mo30512b(String str) {
        C6864U2 c6864u2 = this.f48299a;
        try {
            c6864u2.getExecutorService().submit(new RunnableC7037b(this, str, 1));
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Scope sync removeExtra(%s) has an error.", str);
        }
    }

    @Override // io.sentry.InterfaceC7177g0
    /* renamed from: c */
    public final void mo30896c(C7185h3 c7185h3, C6808G1 c6808g1) {
        C6864U2 c6864u2 = this.f48299a;
        if (c7185h3 == null) {
            return;
        }
        try {
            c6864u2.getExecutorService().submit(new RunnableC6909J0(5, this, c7185h3));
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Scope sync setTrace failed.", new Object[0]);
        }
    }

    @Override // io.sentry.InterfaceC7177g0
    /* renamed from: e */
    public final void mo30897e(C7176g c7176g) {
        C6864U2 c6864u2 = this.f48299a;
        try {
            c6864u2.getExecutorService().submit(new RunnableC6909J0(4, this, c7176g));
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Scope sync addBreadcrumb has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: g */
    public final void mo30515g(String str) {
        C6864U2 c6864u2 = this.f48299a;
        try {
            c6864u2.getExecutorService().submit(new RunnableC7037b(this, str, 0));
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Scope sync removeTag(%s) has an error.", str);
        }
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: h */
    public final void mo30516h() {
        C6864U2 c6864u2 = this.f48299a;
        try {
            c6864u2.getExecutorService().submit(new RunnableC7022t(this, 10));
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Scope sync clearAttachments has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.InterfaceC7177g0
    /* renamed from: k */
    public final void mo30898k(C7279I c7279i) {
        C6864U2 c6864u2 = this.f48299a;
        try {
            c6864u2.getExecutorService().submit(new RunnableC6909J0(3, this, c7279i));
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Scope sync setUser has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: m */
    public final void mo30520m(String str, String str2) {
        C6864U2 c6864u2 = this.f48299a;
        try {
            c6864u2.getExecutorService().submit(new RunnableC7038c(this, str, str2, 0));
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Scope sync setTag(%s) has an error.", str);
        }
    }

    @Override // io.sentry.AbstractC6820J1, io.sentry.InterfaceC7177g0
    /* renamed from: q */
    public final void mo30521q(String str, String str2) {
        C6864U2 c6864u2 = this.f48299a;
        try {
            c6864u2.getExecutorService().submit(new RunnableC7038c(this, str, str2, 1));
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Scope sync setExtra(%s) has an error.", str);
        }
    }
}
