package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MK1 {

    /* renamed from: a */
    public final LK1 f9289a;

    /* renamed from: b */
    public final LK1 f9290b;

    /* renamed from: c */
    public final LK1 f9291c;

    /* renamed from: d */
    public final LK1 f9292d;

    public MK1(LK1 lk1, LK1 lk12, LK1 lk13, LK1 lk14) {
        this.f9289a = lk1;
        this.f9290b = lk12;
        this.f9291c = lk13;
        this.f9292d = lk14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MK1)) {
            return false;
        }
        MK1 mk1 = (MK1) obj;
        return this.f9289a == mk1.f9289a && this.f9290b == mk1.f9290b && this.f9291c == mk1.f9291c && this.f9292d == mk1.f9292d;
    }

    public final int hashCode() {
        return this.f9292d.hashCode() + ((this.f9291c.hashCode() + ((this.f9290b.hashCode() + (this.f9289a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewEdges(top=" + this.f9289a + ", right=" + this.f9290b + ", bottom=" + this.f9291c + ", left=" + this.f9292d + ")";
    }
}
