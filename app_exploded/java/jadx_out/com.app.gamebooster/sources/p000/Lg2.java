package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Lg2 implements InterfaceC14176zF0 {

    /* renamed from: a */
    public final InterfaceC11728kE0 f8808a;

    /* renamed from: b */
    public final List f8809b;

    /* renamed from: c */
    public final int f8810c;

    public Lg2(InterfaceC11728kE0 interfaceC11728kE0, List list, int i) {
        AbstractC10379bz0.m10865q(interfaceC11728kE0, "classifier");
        AbstractC10379bz0.m10865q(list, "arguments");
        this.f8808a = interfaceC11728kE0;
        this.f8809b = list;
        this.f8810c = i;
    }

    /* renamed from: a */
    public final String m4465a(boolean z) {
        String name;
        InterfaceC11728kE0 interfaceC11728kE0 = this.f8808a;
        XD0 xd0 = interfaceC11728kE0 instanceof XD0 ? (XD0) interfaceC11728kE0 : null;
        Class m34065H = xd0 != null ? AbstractC13019s81.m34065H(xd0) : null;
        if (m34065H == null) {
            name = interfaceC11728kE0.toString();
        } else if ((this.f8810c & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (m34065H.isArray()) {
            name = m34065H.equals(boolean[].class) ? "kotlin.BooleanArray" : m34065H.equals(char[].class) ? "kotlin.CharArray" : m34065H.equals(byte[].class) ? "kotlin.ByteArray" : m34065H.equals(short[].class) ? "kotlin.ShortArray" : m34065H.equals(int[].class) ? "kotlin.IntArray" : m34065H.equals(float[].class) ? "kotlin.FloatArray" : m34065H.equals(long[].class) ? "kotlin.LongArray" : m34065H.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        } else if (z && m34065H.isPrimitive()) {
            AbstractC10379bz0.m10863o(interfaceC11728kE0, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = AbstractC13019s81.m34066I((XD0) interfaceC11728kE0).getName();
        } else {
            name = m34065H.getName();
        }
        List list = this.f8809b;
        return AbstractC8323vk.m35212w(name, list.isEmpty() ? "" : AbstractC8207tz.m34802X0(list, ", ", "<", ">", new C11441iX1(this, 10), 24), mo491c() ? "?" : "");
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: c */
    public final boolean mo491c() {
        return (this.f8810c & 1) != 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Lg2)) {
            return false;
        }
        Lg2 lg2 = (Lg2) obj;
        return AbstractC10379bz0.m10859k(this.f8808a, lg2.f8808a) && AbstractC10379bz0.m10859k(this.f8809b, lg2.f8809b) && this.f8810c == lg2.f8810c;
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: f */
    public final InterfaceC11728kE0 mo492f() {
        return this.f8808a;
    }

    @Override // p000.RD0
    public final List getAnnotations() {
        return C12994s00.f56619a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8810c) + AbstractC13186t92.m34586d(this.f8808a.hashCode() * 31, 31, this.f8809b);
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: j */
    public final List mo493j() {
        return this.f8809b;
    }

    public final String toString() {
        return m4465a(false) + " (Kotlin reflection is not available)";
    }
}
