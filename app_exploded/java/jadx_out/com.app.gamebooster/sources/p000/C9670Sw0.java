package p000;

import android.graphics.Insets;

/* renamed from: Sw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9670Sw0 {

    /* renamed from: e */
    public static final C9670Sw0 f14251e = new C9670Sw0(0, 0, 0, 0);

    /* renamed from: a */
    public final int f14252a;

    /* renamed from: b */
    public final int f14253b;

    /* renamed from: c */
    public final int f14254c;

    /* renamed from: d */
    public final int f14255d;

    public C9670Sw0(int i, int i2, int i3, int i4) {
        this.f14252a = i;
        this.f14253b = i2;
        this.f14254c = i3;
        this.f14255d = i4;
    }

    /* renamed from: a */
    public static C9670Sw0 m6811a(C9670Sw0 c9670Sw0, C9670Sw0 c9670Sw02) {
        return m6813c(Math.max(c9670Sw0.f14252a, c9670Sw02.f14252a), Math.max(c9670Sw0.f14253b, c9670Sw02.f14253b), Math.max(c9670Sw0.f14254c, c9670Sw02.f14254c), Math.max(c9670Sw0.f14255d, c9670Sw02.f14255d));
    }

    /* renamed from: b */
    public static C9670Sw0 m6812b(C9670Sw0 c9670Sw0, C9670Sw0 c9670Sw02) {
        return m6813c(Math.min(c9670Sw0.f14252a, c9670Sw02.f14252a), Math.min(c9670Sw0.f14253b, c9670Sw02.f14253b), Math.min(c9670Sw0.f14254c, c9670Sw02.f14254c), Math.min(c9670Sw0.f14255d, c9670Sw02.f14255d));
    }

    /* renamed from: c */
    public static C9670Sw0 m6813c(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f14251e : new C9670Sw0(i, i2, i3, i4);
    }

    /* renamed from: d */
    public static C9670Sw0 m6814d(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return m6813c(i, i2, i3, i4);
    }

    /* renamed from: e */
    public final Insets m6815e() {
        return AbstractC0572Ig.m3641s(this.f14252a, this.f14253b, this.f14254c, this.f14255d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9670Sw0.class != obj.getClass()) {
            return false;
        }
        C9670Sw0 c9670Sw0 = (C9670Sw0) obj;
        return this.f14255d == c9670Sw0.f14255d && this.f14252a == c9670Sw0.f14252a && this.f14254c == c9670Sw0.f14254c && this.f14253b == c9670Sw0.f14253b;
    }

    public final int hashCode() {
        return (((((this.f14252a * 31) + this.f14253b) * 31) + this.f14254c) * 31) + this.f14255d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f14252a);
        sb.append(", top=");
        sb.append(this.f14253b);
        sb.append(", right=");
        sb.append(this.f14254c);
        sb.append(", bottom=");
        return AbstractC8323vk.m35204o(sb, this.f14255d, '}');
    }
}
