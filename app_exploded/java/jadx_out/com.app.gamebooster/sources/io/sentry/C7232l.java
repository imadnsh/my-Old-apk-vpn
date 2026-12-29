package io.sentry;

import io.sentry.protocol.C7277G;
import io.sentry.protocol.C7282a;
import io.sentry.protocol.C7285d;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7289h;
import io.sentry.protocol.C7291j;
import io.sentry.protocol.C7294m;
import io.sentry.protocol.C7301q;
import io.sentry.protocol.C7303s;
import io.sentry.protocol.C7309y;
import java.util.Enumeration;
import java.util.Set;

/* renamed from: io.sentry.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7232l extends C7286e {

    /* renamed from: c */
    public final C7286e f48858c;

    /* renamed from: d */
    public final C7286e f48859d;

    /* renamed from: e */
    public final C7286e f48860e;

    /* renamed from: f */
    public final EnumC6824K1 f48861f;

    public C7232l(C7286e c7286e, C7286e c7286e2, C7286e c7286e3, EnumC6824K1 enumC6824K1) {
        this.f48858c = c7286e;
        this.f48859d = c7286e2;
        this.f48860e = c7286e3;
        this.f48861f = enumC6824K1;
    }

    /* renamed from: A */
    public final C7286e m31155A() {
        C7286e c7286e = new C7286e();
        c7286e.mo31168m(this.f48858c);
        c7286e.mo31168m(this.f48859d);
        c7286e.mo31168m(this.f48860e);
        return c7286e;
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: a */
    public final void mo31156a() {
        m31180z().mo31156a();
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: b */
    public final boolean mo31157b(Object obj) {
        throw null;
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: c */
    public final Set mo31158c() {
        return m31155A().f49020a.entrySet();
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: d */
    public final Object mo31159d(Object obj) {
        Object mo31159d = this.f48860e.mo31159d(obj);
        if (mo31159d != null) {
            return mo31159d;
        }
        Object mo31159d2 = this.f48859d.mo31159d(obj);
        return mo31159d2 != null ? mo31159d2 : this.f48858c.mo31159d(obj);
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: e */
    public final C7282a mo31160e() {
        C7282a mo31160e = this.f48860e.mo31160e();
        if (mo31160e != null) {
            return mo31160e;
        }
        C7282a mo31160e2 = this.f48859d.mo31160e();
        return mo31160e2 != null ? mo31160e2 : this.f48858c.mo31160e();
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: f */
    public final C7289h mo31161f() {
        C7289h mo31161f = this.f48860e.mo31161f();
        if (mo31161f != null) {
            return mo31161f;
        }
        C7289h mo31161f2 = this.f48859d.mo31161f();
        return mo31161f2 != null ? mo31161f2 : this.f48858c.mo31161f();
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: g */
    public final C7291j mo31162g() {
        C7291j mo31162g = this.f48860e.mo31162g();
        if (mo31162g != null) {
            return mo31162g;
        }
        C7291j mo31162g2 = this.f48859d.mo31162g();
        return mo31162g2 != null ? mo31162g2 : this.f48858c.mo31162g();
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: h */
    public final C7301q mo31163h() {
        C7301q mo31163h = this.f48860e.mo31163h();
        if (mo31163h != null) {
            return mo31163h;
        }
        C7301q mo31163h2 = this.f48859d.mo31163h();
        return mo31163h2 != null ? mo31163h2 : this.f48858c.mo31163h();
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: i */
    public final C7309y mo31164i() {
        C7309y mo31164i = this.f48860e.mo31164i();
        if (mo31164i != null) {
            return mo31164i;
        }
        C7309y mo31164i2 = this.f48859d.mo31164i();
        return mo31164i2 != null ? mo31164i2 : this.f48858c.mo31164i();
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: j */
    public final C7185h3 mo31165j() {
        C7185h3 mo31165j = this.f48860e.mo31165j();
        if (mo31165j != null) {
            return mo31165j;
        }
        C7185h3 mo31165j2 = this.f48859d.mo31165j();
        return mo31165j2 != null ? mo31165j2 : this.f48858c.mo31165j();
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: k */
    public final Enumeration mo31166k() {
        return m31155A().f49020a.keys();
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: l */
    public final Object mo31167l(Object obj, String str) {
        return m31180z().mo31167l(obj, str);
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: m */
    public final void mo31168m(C7286e c7286e) {
        throw null;
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: n */
    public final Object mo31169n(String str) {
        return m31180z().mo31169n(str);
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: o */
    public final void mo31170o(C7282a c7282a) {
        m31180z().mo31170o(c7282a);
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: p */
    public final void mo31171p(C7285d c7285d) {
        m31180z().mo31171p(c7285d);
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: q */
    public final void mo31172q(C7289h c7289h) {
        m31180z().mo31172q(c7289h);
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: r */
    public final void mo31173r(C7291j c7291j) {
        throw null;
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: s */
    public final void mo31174s(C7294m c7294m) {
        m31180z().mo31174s(c7294m);
    }

    @Override // io.sentry.protocol.C7286e, io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        m31155A().serialize(interfaceC7263p1, iLogger);
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: t */
    public final void mo31175t(C7301q c7301q) {
        m31180z().mo31175t(c7301q);
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: u */
    public final void mo31176u(C7303s c7303s) {
        m31180z().mo31176u(c7303s);
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: v */
    public final void mo31177v(C7309y c7309y) {
        m31180z().mo31177v(c7309y);
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: w */
    public final void mo31178w(C7277G c7277g) {
        m31180z().mo31178w(c7277g);
    }

    @Override // io.sentry.protocol.C7286e
    /* renamed from: x */
    public final void mo31179x(C7185h3 c7185h3) {
        m31180z().mo31179x(c7185h3);
    }

    /* renamed from: z */
    public final C7286e m31180z() {
        int i = AbstractC7227k.f48841a[this.f48861f.ordinal()];
        C7286e c7286e = this.f48860e;
        return i != 1 ? i != 2 ? i != 3 ? c7286e : this.f48858c : this.f48859d : c7286e;
    }
}
