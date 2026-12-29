package p000;

import java.util.List;

/* renamed from: Vr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9823Vr1 implements AQ1 {

    /* renamed from: a */
    public final String f16516a;

    /* renamed from: b */
    public final AbstractC9607Rr1 f16517b;

    public C9823Vr1(String str, AbstractC9607Rr1 abstractC9607Rr1) {
        AbstractC10379bz0.m10865q(abstractC9607Rr1, "kind");
        this.f16516a = str;
        this.f16517b = abstractC9607Rr1;
    }

    @Override // p000.AQ1
    /* renamed from: b */
    public final QF0 mo106b() {
        return this.f16517b;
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
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // p000.AQ1
    /* renamed from: e */
    public final int mo109e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9823Vr1)) {
            return false;
        }
        C9823Vr1 c9823Vr1 = (C9823Vr1) obj;
        return AbstractC10379bz0.m10859k(this.f16516a, c9823Vr1.f16516a) && AbstractC10379bz0.m10859k(this.f16517b, c9823Vr1.f16517b);
    }

    @Override // p000.AQ1
    /* renamed from: f */
    public final String mo110f(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // p000.AQ1
    /* renamed from: g */
    public final List mo111g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // p000.AQ1
    public final List getAnnotations() {
        return C12994s00.f56619a;
    }

    @Override // p000.AQ1
    /* renamed from: h */
    public final AQ1 mo112h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.f16517b.hashCode() * 31) + this.f16516a.hashCode();
    }

    @Override // p000.AQ1
    /* renamed from: i */
    public final String mo113i() {
        return this.f16516a;
    }

    @Override // p000.AQ1
    public final boolean isInline() {
        return false;
    }

    @Override // p000.AQ1
    /* renamed from: j */
    public final boolean mo114j(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("PrimitiveDescriptor("), this.f16516a, ')');
    }
}
