package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Yd2 implements Xd2 {

    /* renamed from: a */
    public final Object f18703a;

    /* renamed from: b */
    public final Object f18704b;

    public Yd2(Object obj, Object obj2) {
        this.f18703a = obj;
        this.f18704b = obj2;
    }

    @Override // p000.Xd2
    /* renamed from: a */
    public final Object mo8230a() {
        return this.f18704b;
    }

    @Override // p000.Xd2
    /* renamed from: c */
    public final Object mo8232c() {
        return this.f18703a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Xd2)) {
            return false;
        }
        Xd2 xd2 = (Xd2) obj;
        return AbstractC10379bz0.m10859k(this.f18703a, xd2.mo8232c()) && AbstractC10379bz0.m10859k(this.f18704b, xd2.mo8230a());
    }

    public final int hashCode() {
        Object obj = this.f18703a;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f18704b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
