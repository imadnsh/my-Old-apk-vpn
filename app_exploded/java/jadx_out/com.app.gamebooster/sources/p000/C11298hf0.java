package p000;

/* renamed from: hf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11298hf0 {

    /* renamed from: a */
    public final AbstractC11135gf0 f46428a;

    /* renamed from: b */
    public final int f46429b;

    public C11298hf0(AbstractC11135gf0 abstractC11135gf0, int i) {
        this.f46428a = abstractC11135gf0;
        this.f46429b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11298hf0)) {
            return false;
        }
        C11298hf0 c11298hf0 = (C11298hf0) obj;
        return AbstractC10379bz0.m10859k(this.f46428a, c11298hf0.f46428a) && this.f46429b == c11298hf0.f46429b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46429b) + (this.f46428a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KindWithArity(kind=");
        sb.append(this.f46428a);
        sb.append(", arity=");
        return AbstractC8323vk.m35204o(sb, this.f46429b, ')');
    }
}
