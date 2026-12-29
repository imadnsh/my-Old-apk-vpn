package p000;

/* renamed from: pP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12569pP1 {

    /* renamed from: a */
    public final C12405oP1 f54799a;

    /* renamed from: b */
    public final C12405oP1 f54800b;

    /* renamed from: c */
    public final boolean f54801c;

    public C12569pP1(C12405oP1 c12405oP1, C12405oP1 c12405oP12, boolean z) {
        this.f54799a = c12405oP1;
        this.f54800b = c12405oP12;
        this.f54801c = z;
    }

    /* renamed from: a */
    public static C12569pP1 m33222a(C12569pP1 c12569pP1, C12405oP1 c12405oP1, C12405oP1 c12405oP12, boolean z, int i) {
        if ((i & 1) != 0) {
            c12405oP1 = c12569pP1.f54799a;
        }
        if ((i & 2) != 0) {
            c12405oP12 = c12569pP1.f54800b;
        }
        c12569pP1.getClass();
        return new C12569pP1(c12405oP1, c12405oP12, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12569pP1)) {
            return false;
        }
        C12569pP1 c12569pP1 = (C12569pP1) obj;
        return AbstractC10379bz0.m10859k(this.f54799a, c12569pP1.f54799a) && AbstractC10379bz0.m10859k(this.f54800b, c12569pP1.f54800b) && this.f54801c == c12569pP1.f54801c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f54801c) + ((this.f54800b.hashCode() + (this.f54799a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selection(start=");
        sb.append(this.f54799a);
        sb.append(", end=");
        sb.append(this.f54800b);
        sb.append(", handlesCrossed=");
        return GD0.m2532n(sb, this.f54801c, ')');
    }
}
