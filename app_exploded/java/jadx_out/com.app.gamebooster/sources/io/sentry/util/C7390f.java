package io.sentry.util;

/* renamed from: io.sentry.util.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7390f {

    /* renamed from: b */
    public final InterfaceC7389e f49418b;

    /* renamed from: a */
    public volatile Object f49417a = null;

    /* renamed from: c */
    public final C7385a f49419c = new C7385a();

    public C7390f(InterfaceC7389e interfaceC7389e) {
        this.f49418b = interfaceC7389e;
    }

    /* renamed from: a */
    public final Object m31291a() {
        if (this.f49417a == null) {
            C7385a c7385a = this.f49419c;
            c7385a.m31259c();
            try {
                if (this.f49417a == null) {
                    this.f49417a = this.f49418b.mo11152e();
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
        return this.f49417a;
    }

    /* renamed from: b */
    public final void m31292b(Object obj) {
        C7385a c7385a = this.f49419c;
        c7385a.m31259c();
        try {
            this.f49417a = obj;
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
}
