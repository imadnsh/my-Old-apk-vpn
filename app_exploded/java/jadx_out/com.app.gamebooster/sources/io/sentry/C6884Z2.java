package io.sentry;

import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7309y;

/* renamed from: io.sentry.Z2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6884Z2 implements InterfaceC6802F {

    /* renamed from: a */
    public final String f47618a;

    /* renamed from: b */
    public final String f47619b;

    public C6884Z2() {
        String property = System.getProperty("java.version");
        String property2 = System.getProperty("java.vendor");
        this.f47618a = property;
        this.f47619b = property2;
    }

    /* renamed from: a */
    public final void m30673a(AbstractC6879Y1 abstractC6879Y1) {
        C7286e c7286e = abstractC6879Y1.f47584b;
        if (c7286e.mo31164i() == null) {
            c7286e.mo31177v(new C7309y());
        }
        C7309y mo31164i = c7286e.mo31164i();
        if (mo31164i != null && mo31164i.f49164a == null && mo31164i.f49165b == null) {
            mo31164i.f49164a = this.f47619b;
            mo31164i.f49165b = this.f47618a;
        }
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: g */
    public final C7230k2 mo30450g(C7230k2 c7230k2, C6826L c6826l) {
        m30673a(c7230k2);
        return c7230k2;
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: h */
    public final C7276F mo30451h(C7276F c7276f, C6826L c6826l) {
        m30673a(c7276f);
        return c7276f;
    }
}
