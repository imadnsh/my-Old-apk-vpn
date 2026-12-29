package p000;

import java.util.List;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BQ1 implements AQ1, InterfaceC1516Ws {

    /* renamed from: a */
    public final AQ1 f1055a;

    /* renamed from: b */
    public final String f1056b;

    /* renamed from: c */
    public final Set f1057c;

    public BQ1(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "original");
        this.f1055a = aq1;
        this.f1056b = aq1.mo113i() + '?';
        this.f1057c = Uv2.m7520o(aq1);
    }

    @Override // p000.InterfaceC1516Ws
    /* renamed from: a */
    public final Set mo538a() {
        return this.f1057c;
    }

    @Override // p000.AQ1
    /* renamed from: b */
    public final QF0 mo106b() {
        return this.f1055a.mo106b();
    }

    @Override // p000.AQ1
    /* renamed from: c */
    public final boolean mo107c() {
        return true;
    }

    @Override // p000.AQ1
    /* renamed from: d */
    public final int mo108d(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f1055a.mo108d(str);
    }

    @Override // p000.AQ1
    /* renamed from: e */
    public final int mo109e() {
        return this.f1055a.mo109e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BQ1) {
            return AbstractC10379bz0.m10859k(this.f1055a, ((BQ1) obj).f1055a);
        }
        return false;
    }

    @Override // p000.AQ1
    /* renamed from: f */
    public final String mo110f(int i) {
        return this.f1055a.mo110f(i);
    }

    @Override // p000.AQ1
    /* renamed from: g */
    public final List mo111g(int i) {
        return this.f1055a.mo111g(i);
    }

    @Override // p000.AQ1
    public final List getAnnotations() {
        return this.f1055a.getAnnotations();
    }

    @Override // p000.AQ1
    /* renamed from: h */
    public final AQ1 mo112h(int i) {
        return this.f1055a.mo112h(i);
    }

    public final int hashCode() {
        return this.f1055a.hashCode() * 31;
    }

    @Override // p000.AQ1
    /* renamed from: i */
    public final String mo113i() {
        return this.f1056b;
    }

    @Override // p000.AQ1
    public final boolean isInline() {
        return this.f1055a.isInline();
    }

    @Override // p000.AQ1
    /* renamed from: j */
    public final boolean mo114j(int i) {
        return this.f1055a.mo114j(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1055a);
        sb.append('?');
        return sb.toString();
    }
}
