package p000;

/* renamed from: oP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12405oP1 {

    /* renamed from: a */
    public final IH1 f53971a;

    /* renamed from: b */
    public final int f53972b;

    /* renamed from: c */
    public final long f53973c;

    public C12405oP1(IH1 ih1, int i, long j) {
        this.f53971a = ih1;
        this.f53972b = i;
        this.f53973c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12405oP1)) {
            return false;
        }
        C12405oP1 c12405oP1 = (C12405oP1) obj;
        return this.f53971a == c12405oP1.f53971a && this.f53972b == c12405oP1.f53972b && this.f53973c == c12405oP1.f53973c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f53973c) + GD0.m2519a(this.f53972b, this.f53971a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo(direction=");
        sb.append(this.f53971a);
        sb.append(", offset=");
        sb.append(this.f53972b);
        sb.append(", selectableId=");
        return AbstractC8432xM.m35721g(sb, this.f53973c, ')');
    }
}
