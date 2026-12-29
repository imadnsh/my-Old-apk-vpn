package p000;

import java.util.List;

/* renamed from: mF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7663mF implements AQ1 {

    /* renamed from: a */
    public final CQ1 f52285a;

    /* renamed from: b */
    public final XD0 f52286b;

    /* renamed from: c */
    public final String f52287c;

    public C7663mF(CQ1 cq1, XD0 xd0) {
        AbstractC10379bz0.m10865q(xd0, "kClass");
        this.f52285a = cq1;
        this.f52286b = xd0;
        this.f52287c = cq1.f1860a + '<' + xd0.mo8168i() + '>';
    }

    @Override // p000.AQ1
    /* renamed from: b */
    public final QF0 mo106b() {
        return this.f52285a.f1861b;
    }

    @Override // p000.AQ1
    /* renamed from: c */
    public final boolean mo107c() {
        return false;
    }

    @Override // p000.AQ1
    /* renamed from: d */
    public final int mo108d(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f52285a.mo108d(str);
    }

    @Override // p000.AQ1
    /* renamed from: e */
    public final int mo109e() {
        return this.f52285a.f1862c;
    }

    public final boolean equals(Object obj) {
        C7663mF c7663mF = obj instanceof C7663mF ? (C7663mF) obj : null;
        return c7663mF != null && this.f52285a.equals(c7663mF.f52285a) && AbstractC10379bz0.m10859k(c7663mF.f52286b, this.f52286b);
    }

    @Override // p000.AQ1
    /* renamed from: f */
    public final String mo110f(int i) {
        return this.f52285a.f1865f[i];
    }

    @Override // p000.AQ1
    /* renamed from: g */
    public final List mo111g(int i) {
        return this.f52285a.f1867h[i];
    }

    @Override // p000.AQ1
    public final List getAnnotations() {
        return this.f52285a.f1863d;
    }

    @Override // p000.AQ1
    /* renamed from: h */
    public final AQ1 mo112h(int i) {
        return this.f52285a.f1866g[i];
    }

    public final int hashCode() {
        return this.f52287c.hashCode() + (this.f52286b.hashCode() * 31);
    }

    @Override // p000.AQ1
    /* renamed from: i */
    public final String mo113i() {
        return this.f52287c;
    }

    @Override // p000.AQ1
    public final boolean isInline() {
        return false;
    }

    @Override // p000.AQ1
    /* renamed from: j */
    public final boolean mo114j(int i) {
        return this.f52285a.f1868i[i];
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.f52286b + ", original: " + this.f52285a + ')';
    }
}
