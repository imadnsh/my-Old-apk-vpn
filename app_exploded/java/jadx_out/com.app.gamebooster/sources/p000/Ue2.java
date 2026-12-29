package p000;

import java.io.Serializable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Ue2 implements Serializable {

    /* renamed from: a */
    public final Object f15615a;

    /* renamed from: b */
    public final Object f15616b;

    /* renamed from: c */
    public final Object f15617c;

    public Ue2(Object obj, Object obj2, Object obj3) {
        this.f15615a = obj;
        this.f15616b = obj2;
        this.f15617c = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ue2)) {
            return false;
        }
        Ue2 ue2 = (Ue2) obj;
        return AbstractC10379bz0.m10859k(this.f15615a, ue2.f15615a) && AbstractC10379bz0.m10859k(this.f15616b, ue2.f15616b) && AbstractC10379bz0.m10859k(this.f15617c, ue2.f15617c);
    }

    public final int hashCode() {
        Object obj = this.f15615a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f15616b;
        int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f15617c;
        return hashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f15615a + ", " + this.f15616b + ", " + this.f15617c + ')';
    }
}
