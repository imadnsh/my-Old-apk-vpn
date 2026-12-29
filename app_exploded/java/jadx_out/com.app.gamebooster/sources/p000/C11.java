package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11 {

    /* renamed from: a */
    public final A20 f1538a;

    /* renamed from: b */
    public final Object f1539b;

    /* renamed from: c */
    public final Object f1540c;

    public C11(A20 a20, Object obj, Object obj2) {
        this.f1538a = a20;
        this.f1539b = obj;
        this.f1540c = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11)) {
            return false;
        }
        C11 c11 = (C11) obj;
        return this.f1538a == c11.f1538a && AbstractC10379bz0.m10859k(this.f1539b, c11.f1539b) && AbstractC10379bz0.m10859k(this.f1540c, c11.f1540c);
    }

    public final int hashCode() {
        int hashCode = this.f1538a.hashCode() * 31;
        Object obj = this.f1539b;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f1540c;
        return hashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "PostponedEvent(eventName=" + this.f1538a + ", sender=" + this.f1539b + ", payload=" + this.f1540c + ")";
    }
}
