package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Dl2 {

    /* renamed from: a */
    public final String f2883a;

    /* renamed from: b */
    public final Object f2884b;

    public Dl2(String str, Object obj) {
        this.f2883a = str;
        this.f2884b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Dl2)) {
            return false;
        }
        Dl2 dl2 = (Dl2) obj;
        return AbstractC10379bz0.m10859k(this.f2883a, dl2.f2883a) && AbstractC10379bz0.m10859k(this.f2884b, dl2.f2884b);
    }

    public final int hashCode() {
        int hashCode = this.f2883a.hashCode() * 31;
        Object obj = this.f2884b;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "ValueElement(name=" + this.f2883a + ", value=" + this.f2884b + ')';
    }
}
