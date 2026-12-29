package p000;

/* renamed from: Wm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9867Wm1 {

    /* renamed from: a */
    public final double f17180a;

    /* renamed from: b */
    public final double f17181b;

    /* renamed from: c */
    public final int f17182c;

    /* renamed from: d */
    public final int f17183d;

    public C9867Wm1(double d, double d2, int i, int i2) {
        this.f17180a = d;
        this.f17181b = d2;
        this.f17182c = i;
        this.f17183d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9867Wm1)) {
            return false;
        }
        C9867Wm1 c9867Wm1 = (C9867Wm1) obj;
        return Double.compare(this.f17180a, c9867Wm1.f17180a) == 0 && Double.compare(this.f17181b, c9867Wm1.f17181b) == 0 && this.f17182c == c9867Wm1.f17182c && this.f17183d == c9867Wm1.f17183d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f17183d) + GD0.m2519a(this.f17182c, AbstractC13186t92.m34584b(Double.hashCode(this.f17180a) * 31, 31, this.f17181b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingKeyboardStartEvent(keyboardHeight=");
        sb.append(this.f17180a);
        sb.append(", progress=");
        sb.append(this.f17181b);
        sb.append(", duration=");
        sb.append(this.f17182c);
        return AbstractC9327Mm1.m4813t(sb, ", target=", this.f17183d, ")");
    }
}
