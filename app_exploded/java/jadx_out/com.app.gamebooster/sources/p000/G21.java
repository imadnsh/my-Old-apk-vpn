package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class G21 {

    /* renamed from: a */
    public Class f4744a;

    /* renamed from: b */
    public Class f4745b;

    /* renamed from: c */
    public Class f4746c;

    public G21(Class cls, Class cls2, Class cls3) {
        this.f4744a = cls;
        this.f4745b = cls2;
        this.f4746c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || G21.class != obj.getClass()) {
            return false;
        }
        G21 g21 = (G21) obj;
        return this.f4744a.equals(g21.f4744a) && this.f4745b.equals(g21.f4745b) && AbstractC10992fl2.m29624b(this.f4746c, g21.f4746c);
    }

    public final int hashCode() {
        int hashCode = (this.f4745b.hashCode() + (this.f4744a.hashCode() * 31)) * 31;
        Class cls = this.f4746c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f4744a + ", second=" + this.f4745b + '}';
    }
}
