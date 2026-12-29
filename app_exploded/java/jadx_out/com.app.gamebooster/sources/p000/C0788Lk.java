package p000;

/* renamed from: Lk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0788Lk {

    /* renamed from: a */
    public final Object f8866a;

    /* renamed from: b */
    public final C1375Uk f8867b;

    public C0788Lk(Object obj, C1375Uk c1375Uk) {
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f8866a = obj;
        this.f8867b = c1375Uk;
    }

    public final boolean equals(Object obj) {
        C1375Uk c1375Uk;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0788Lk) {
            C0788Lk c0788Lk = (C0788Lk) obj;
            c0788Lk.getClass();
            Object obj2 = c0788Lk.f8866a;
            C1375Uk c1375Uk2 = c0788Lk.f8867b;
            if (this.f8866a.equals(obj2)) {
                Object obj3 = EnumC10196as1.f21551a;
                if (obj3.equals(obj3) && ((c1375Uk = this.f8867b) != null ? c1375Uk.equals(c1375Uk2) : c1375Uk2 == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((1000003 * 1000003) ^ this.f8866a.hashCode()) * 1000003) ^ EnumC10196as1.f21551a.hashCode()) * 1000003;
        C1375Uk c1375Uk = this.f8867b;
        return (c1375Uk == null ? 0 : c1375Uk.hashCode()) ^ hashCode;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f8866a + ", priority=" + EnumC10196as1.f21551a + ", productData=" + this.f8867b + "}";
    }
}
