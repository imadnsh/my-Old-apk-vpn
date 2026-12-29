package p000;

/* renamed from: Aq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8687Aq1 {

    /* renamed from: a */
    public final int f533a;

    /* renamed from: b */
    public final boolean f534b;

    /* renamed from: c */
    public final boolean f535c;

    /* renamed from: d */
    public final boolean f536d;

    /* renamed from: e */
    public final boolean f537e;

    public C8687Aq1(boolean z, KO1 ko1, boolean z2) {
        C1602YC c1602yc = AbstractC8514ya.f61241a;
        int i = !z ? 262152 : 262144;
        i = ko1 == KO1.f7892b ? i | 8192 : i;
        i = z2 ? i : i | 512;
        boolean z3 = ko1 == KO1.f7891a;
        this.f533a = i;
        this.f534b = z3;
        this.f535c = true;
        this.f536d = true;
        this.f537e = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8687Aq1)) {
            return false;
        }
        C8687Aq1 c8687Aq1 = (C8687Aq1) obj;
        return this.f533a == c8687Aq1.f533a && this.f534b == c8687Aq1.f534b && this.f535c == c8687Aq1.f535c && this.f536d == c8687Aq1.f536d && this.f537e == c8687Aq1.f537e;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(this.f533a * 31, 31, this.f534b), 31, this.f535c), 31, this.f536d), 31, this.f537e);
    }
}
