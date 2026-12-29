package p000;

import com.ironsource.C5266r2;

/* renamed from: Cb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8765Cb2 implements InterfaceC0540IA {

    /* renamed from: a */
    public final long f2083a;

    public /* synthetic */ C8765Cb2(long j) {
        this.f2083a = j;
    }

    /* renamed from: b */
    public static long m1258b(long j) {
        long m5486a = P11.m5486a();
        EnumC6439dY enumC6439dY = EnumC6439dY.f43419b;
        AbstractC10379bz0.m10865q(enumC6439dY, "unit");
        return (1 | (j - 1)) == Long.MAX_VALUE ? C1691ZX.m9007m(FB1.m2162l0(j)) : FB1.m2128C0(m5486a, j, enumC6439dY);
    }

    /* renamed from: c */
    public static final long m1259c(long j, long j2) {
        int i = P11.f11316b;
        EnumC6439dY enumC6439dY = EnumC6439dY.f43419b;
        AbstractC10379bz0.m10865q(enumC6439dY, "unit");
        if (((j2 - 1) | 1) != Long.MAX_VALUE) {
            return (1 | (j - 1)) == Long.MAX_VALUE ? FB1.m2162l0(j) : FB1.m2128C0(j, j2, enumC6439dY);
        }
        if (j != j2) {
            return C1691ZX.m9007m(FB1.m2162l0(j2));
        }
        C1624YX c1624yx = C1691ZX.f19391b;
        return 0L;
    }

    @Override // p000.InterfaceC9248La2
    /* renamed from: a */
    public final long mo1260a() {
        return m1258b(this.f2083a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        InterfaceC0540IA interfaceC0540IA = (InterfaceC0540IA) obj;
        AbstractC10379bz0.m10865q(interfaceC0540IA, C5266r2.f37146d);
        return C1691ZX.m8998d(m1261d(interfaceC0540IA), 0L);
    }

    /* renamed from: d */
    public final long m1261d(InterfaceC0540IA interfaceC0540IA) {
        AbstractC10379bz0.m10865q(interfaceC0540IA, C5266r2.f37146d);
        boolean z = interfaceC0540IA instanceof C8765Cb2;
        long j = this.f2083a;
        if (z) {
            return m1259c(j, ((C8765Cb2) interfaceC0540IA).f2083a);
        }
        throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) ("ValueTimeMark(reading=" + j + ')')) + " and " + interfaceC0540IA);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8765Cb2) {
            return this.f2083a == ((C8765Cb2) obj).f2083a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2083a);
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.f2083a + ')';
    }
}
