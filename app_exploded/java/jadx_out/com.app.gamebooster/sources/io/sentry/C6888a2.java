package io.sentry;

import io.sentry.util.C7385a;

/* renamed from: io.sentry.a2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6888a2 {

    /* renamed from: d */
    public static final C6888a2 f47627d = new C6888a2();

    /* renamed from: a */
    public boolean f47628a;

    /* renamed from: b */
    public Boolean f47629b;

    /* renamed from: c */
    public final C7385a f47630c = new C7385a();

    /* renamed from: a */
    public final void m30682a(boolean z) {
        C7385a c7385a = this.f47630c;
        c7385a.m31259c();
        try {
            if (!this.f47628a) {
                this.f47629b = Boolean.valueOf(z);
                this.f47628a = true;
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
}
