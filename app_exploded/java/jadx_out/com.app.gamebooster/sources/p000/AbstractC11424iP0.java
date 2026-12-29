package p000;

import java.util.List;

/* renamed from: iP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC11424iP0 implements AQ1 {

    /* renamed from: a */
    public final AQ1 f47100a;

    public AbstractC11424iP0(AQ1 aq1) {
        this.f47100a = aq1;
    }

    @Override // p000.AQ1
    /* renamed from: b */
    public final QF0 mo106b() {
        return H12.f5432g;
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
        Integer m1736w0 = E12.m1736w0(str);
        if (m1736w0 != null) {
            return m1736w0.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid list index"));
    }

    @Override // p000.AQ1
    /* renamed from: e */
    public final int mo109e() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC11424iP0)) {
            return false;
        }
        AbstractC11424iP0 abstractC11424iP0 = (AbstractC11424iP0) obj;
        return AbstractC10379bz0.m10859k(this.f47100a, abstractC11424iP0.f47100a) && AbstractC10379bz0.m10859k(mo113i(), abstractC11424iP0.mo113i());
    }

    @Override // p000.AQ1
    /* renamed from: f */
    public final String mo110f(int i) {
        return String.valueOf(i);
    }

    @Override // p000.AQ1
    /* renamed from: g */
    public final List mo111g(int i) {
        if (i >= 0) {
            return C12994s00.f56619a;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Illegal index ", ", ");
        m4814u.append(mo113i());
        m4814u.append(" expects only non-negative indices");
        throw new IllegalArgumentException(m4814u.toString().toString());
    }

    @Override // p000.AQ1
    public final List getAnnotations() {
        return C12994s00.f56619a;
    }

    @Override // p000.AQ1
    /* renamed from: h */
    public final AQ1 mo112h(int i) {
        if (i >= 0) {
            return this.f47100a;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Illegal index ", ", ");
        m4814u.append(mo113i());
        m4814u.append(" expects only non-negative indices");
        throw new IllegalArgumentException(m4814u.toString().toString());
    }

    public final int hashCode() {
        return mo113i().hashCode() + (this.f47100a.hashCode() * 31);
    }

    @Override // p000.AQ1
    public final boolean isInline() {
        return false;
    }

    @Override // p000.AQ1
    /* renamed from: j */
    public final boolean mo114j(int i) {
        if (i >= 0) {
            return false;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Illegal index ", ", ");
        m4814u.append(mo113i());
        m4814u.append(" expects only non-negative indices");
        throw new IllegalArgumentException(m4814u.toString().toString());
    }

    public final String toString() {
        return mo113i() + '(' + this.f47100a + ')';
    }
}
