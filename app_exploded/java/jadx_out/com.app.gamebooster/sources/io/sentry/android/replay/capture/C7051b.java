package io.sentry.android.replay.capture;

import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.RunnableC6850R0;
import io.sentry.android.replay.util.RunnableC7098f;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC10379bz0;
import p000.InterfaceC11564jD1;
import p000.InterfaceC12711qF0;

/* renamed from: io.sentry.android.replay.capture.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7051b implements InterfaceC11564jD1 {

    /* renamed from: a */
    public final /* synthetic */ int f48363a;

    /* renamed from: b */
    public final AtomicReference f48364b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC7052c f48365c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC7052c f48366d;

    public C7051b(AbstractC7052c abstractC7052c, AbstractC7052c abstractC7052c2, int i) {
        this.f48363a = i;
        switch (i) {
            case 2:
                this.f48365c = abstractC7052c;
                this.f48366d = abstractC7052c2;
                this.f48364b = new AtomicReference(null);
                break;
            case 3:
                Boolean bool = Boolean.FALSE;
                this.f48365c = abstractC7052c;
                this.f48366d = abstractC7052c2;
                this.f48364b = new AtomicReference(bool);
                break;
            case 4:
                this.f48365c = abstractC7052c;
                this.f48366d = abstractC7052c2;
                this.f48364b = new AtomicReference(null);
                break;
            case 5:
                this.f48365c = abstractC7052c;
                this.f48366d = abstractC7052c2;
                this.f48364b = new AtomicReference(null);
                break;
            case 6:
                this.f48365c = abstractC7052c;
                this.f48366d = abstractC7052c2;
                this.f48364b = new AtomicReference(null);
                break;
            default:
                this.f48365c = abstractC7052c;
                this.f48366d = abstractC7052c2;
                this.f48364b = new AtomicReference(-1);
                break;
        }
    }

    @Override // p000.InterfaceC11238hD1
    public final Object getValue(Object obj, InterfaceC12711qF0 interfaceC12711qF0) {
        switch (this.f48363a) {
            case 0:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                break;
            case 1:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                break;
            case 2:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                break;
            case 3:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                break;
            case 4:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                break;
            case 5:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                break;
            default:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                break;
        }
        return this.f48364b.get();
    }

    @Override // p000.InterfaceC11564jD1
    public final void setValue(Object obj, InterfaceC12711qF0 interfaceC12711qF0, Object obj2) {
        switch (this.f48363a) {
            case 0:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                Object andSet = this.f48364b.getAndSet(obj2);
                if (!AbstractC10379bz0.m10859k(andSet, obj2)) {
                    C7050a c7050a = new C7050a(andSet, obj2, this.f48366d, 0);
                    AbstractC7052c abstractC7052c = this.f48365c;
                    C6864U2 c6864u2 = abstractC7052c.f48368a;
                    if (c6864u2.getThreadChecker().mo30837a()) {
                        abstractC7052c.f48372e.submit(new RunnableC7098f(new RunnableC6850R0(c7050a, 1), "CaptureStrategy.runInBackground"));
                        break;
                    } else {
                        try {
                            c7050a.invoke();
                            break;
                        } catch (Throwable th) {
                            c6864u2.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                            return;
                        }
                    }
                }
                break;
            case 1:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                Object andSet2 = this.f48364b.getAndSet(obj2);
                if (!AbstractC10379bz0.m10859k(andSet2, obj2)) {
                    C7050a c7050a2 = new C7050a(andSet2, obj2, this.f48366d, 1);
                    AbstractC7052c abstractC7052c2 = this.f48365c;
                    C6864U2 c6864u22 = abstractC7052c2.f48368a;
                    if (c6864u22.getThreadChecker().mo30837a()) {
                        abstractC7052c2.f48372e.submit(new RunnableC7098f(new RunnableC6850R0(c7050a2, 2), "CaptureStrategy.runInBackground"));
                        break;
                    } else {
                        try {
                            c7050a2.invoke();
                            break;
                        } catch (Throwable th2) {
                            c6864u22.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th2);
                            return;
                        }
                    }
                }
                break;
            case 2:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                Object andSet3 = this.f48364b.getAndSet(obj2);
                if (!AbstractC10379bz0.m10859k(andSet3, obj2)) {
                    C7050a c7050a3 = new C7050a(andSet3, obj2, this.f48366d, 2);
                    AbstractC7052c abstractC7052c3 = this.f48365c;
                    C6864U2 c6864u23 = abstractC7052c3.f48368a;
                    if (c6864u23.getThreadChecker().mo30837a()) {
                        abstractC7052c3.f48372e.submit(new RunnableC7098f(new RunnableC6850R0(c7050a3, 3), "CaptureStrategy.runInBackground"));
                        break;
                    } else {
                        try {
                            c7050a3.invoke();
                            break;
                        } catch (Throwable th3) {
                            c6864u23.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th3);
                            return;
                        }
                    }
                }
                break;
            case 3:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                Object andSet4 = this.f48364b.getAndSet(obj2);
                if (!AbstractC10379bz0.m10859k(andSet4, obj2)) {
                    C7050a c7050a4 = new C7050a(andSet4, obj2, this.f48366d, 3);
                    AbstractC7052c abstractC7052c4 = this.f48365c;
                    C6864U2 c6864u24 = abstractC7052c4.f48368a;
                    if (c6864u24.getThreadChecker().mo30837a()) {
                        abstractC7052c4.f48372e.submit(new RunnableC7098f(new RunnableC6850R0(c7050a4, 4), "CaptureStrategy.runInBackground"));
                        break;
                    } else {
                        try {
                            c7050a4.invoke();
                            break;
                        } catch (Throwable th4) {
                            c6864u24.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th4);
                            return;
                        }
                    }
                }
                break;
            case 4:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                Object andSet5 = this.f48364b.getAndSet(obj2);
                if (!AbstractC10379bz0.m10859k(andSet5, obj2)) {
                    C7050a c7050a5 = new C7050a(andSet5, obj2, this.f48366d, 4);
                    AbstractC7052c abstractC7052c5 = this.f48365c;
                    C6864U2 c6864u25 = abstractC7052c5.f48368a;
                    if (c6864u25.getThreadChecker().mo30837a()) {
                        abstractC7052c5.f48372e.submit(new RunnableC7098f(new RunnableC6850R0(c7050a5, 5), "CaptureStrategy.runInBackground"));
                        break;
                    } else {
                        try {
                            c7050a5.invoke();
                            break;
                        } catch (Throwable th5) {
                            c6864u25.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th5);
                            return;
                        }
                    }
                }
                break;
            case 5:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                Object andSet6 = this.f48364b.getAndSet(obj2);
                if (!AbstractC10379bz0.m10859k(andSet6, obj2)) {
                    C7050a c7050a6 = new C7050a(andSet6, obj2, this.f48366d, 5);
                    AbstractC7052c abstractC7052c6 = this.f48365c;
                    C6864U2 c6864u26 = abstractC7052c6.f48368a;
                    if (c6864u26.getThreadChecker().mo30837a()) {
                        abstractC7052c6.f48372e.submit(new RunnableC7098f(new RunnableC6850R0(c7050a6, 6), "CaptureStrategy.runInBackground"));
                        break;
                    } else {
                        try {
                            c7050a6.invoke();
                            break;
                        } catch (Throwable th6) {
                            c6864u26.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th6);
                            return;
                        }
                    }
                }
                break;
            default:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                Object andSet7 = this.f48364b.getAndSet(obj2);
                if (!AbstractC10379bz0.m10859k(andSet7, obj2)) {
                    C7050a c7050a7 = new C7050a(andSet7, obj2, this.f48366d, 6);
                    AbstractC7052c abstractC7052c7 = this.f48365c;
                    C6864U2 c6864u27 = abstractC7052c7.f48368a;
                    if (c6864u27.getThreadChecker().mo30837a()) {
                        abstractC7052c7.f48372e.submit(new RunnableC7098f(new RunnableC6850R0(c7050a7, 7), "CaptureStrategy.runInBackground"));
                        break;
                    } else {
                        try {
                            c7050a7.invoke();
                            break;
                        } catch (Throwable th7) {
                            c6864u27.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th7);
                        }
                    }
                }
                break;
        }
    }

    public C7051b(Object obj, AbstractC7052c abstractC7052c, AbstractC7052c abstractC7052c2) {
        this.f48363a = 0;
        this.f48365c = abstractC7052c;
        this.f48366d = abstractC7052c2;
        this.f48364b = new AtomicReference(obj);
    }
}
