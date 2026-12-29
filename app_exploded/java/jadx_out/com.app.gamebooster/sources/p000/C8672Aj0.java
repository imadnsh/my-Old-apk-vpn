package p000;

import java.util.List;

/* renamed from: Aj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8672Aj0 implements AQ1 {

    /* renamed from: a */
    public final String f471a;

    /* renamed from: b */
    public final AQ1 f472b;

    /* renamed from: c */
    public final AQ1 f473c;

    public C8672Aj0(String str, AQ1 aq1, AQ1 aq12) {
        this.f471a = str;
        this.f472b = aq1;
        this.f473c = aq12;
    }

    @Override // p000.AQ1
    /* renamed from: b */
    public final QF0 mo106b() {
        return H12.f5433h;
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
        throw new IllegalArgumentException(str.concat(" is not a valid map index"));
    }

    @Override // p000.AQ1
    /* renamed from: e */
    public final int mo109e() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8672Aj0)) {
            return false;
        }
        C8672Aj0 c8672Aj0 = (C8672Aj0) obj;
        return AbstractC10379bz0.m10859k(this.f471a, c8672Aj0.f471a) && AbstractC10379bz0.m10859k(this.f472b, c8672Aj0.f472b) && AbstractC10379bz0.m10859k(this.f473c, c8672Aj0.f473c);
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
        throw new IllegalArgumentException(AbstractC0804Lz.m4595l(this.f471a, " expects only non-negative indices", AbstractC9327Mm1.m4814u(i, "Illegal index ", ", ")).toString());
    }

    @Override // p000.AQ1
    public final List getAnnotations() {
        return C12994s00.f56619a;
    }

    @Override // p000.AQ1
    /* renamed from: h */
    public final AQ1 mo112h(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4595l(this.f471a, " expects only non-negative indices", AbstractC9327Mm1.m4814u(i, "Illegal index ", ", ")).toString());
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.f472b;
        }
        if (i2 == 1) {
            return this.f473c;
        }
        throw new IllegalStateException("Unreached");
    }

    public final int hashCode() {
        return this.f473c.hashCode() + ((this.f472b.hashCode() + (this.f471a.hashCode() * 31)) * 31);
    }

    @Override // p000.AQ1
    /* renamed from: i */
    public final String mo113i() {
        return this.f471a;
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
        throw new IllegalArgumentException(AbstractC0804Lz.m4595l(this.f471a, " expects only non-negative indices", AbstractC9327Mm1.m4814u(i, "Illegal index ", ", ")).toString());
    }

    public final String toString() {
        return this.f471a + '(' + this.f472b + ", " + this.f473c + ')';
    }
}
