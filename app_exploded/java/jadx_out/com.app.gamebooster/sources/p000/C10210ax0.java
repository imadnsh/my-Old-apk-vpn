package p000;

/* renamed from: ax0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10210ax0 {

    /* renamed from: a */
    public final int f21583a;

    /* renamed from: b */
    public final int f21584b;

    /* renamed from: c */
    public final int f21585c;

    /* renamed from: d */
    public final int f21586d;

    public C10210ax0(int i, int i2, int i3, int i4) {
        this.f21583a = i;
        this.f21584b = i2;
        this.f21585c = i3;
        this.f21586d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10210ax0)) {
            return false;
        }
        C10210ax0 c10210ax0 = (C10210ax0) obj;
        return this.f21583a == c10210ax0.f21583a && this.f21584b == c10210ax0.f21584b && this.f21585c == c10210ax0.f21585c && this.f21586d == c10210ax0.f21586d;
    }

    public final int hashCode() {
        return (((((this.f21583a * 31) + this.f21584b) * 31) + this.f21585c) * 31) + this.f21586d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.f21583a);
        sb.append(", top=");
        sb.append(this.f21584b);
        sb.append(", right=");
        sb.append(this.f21585c);
        sb.append(", bottom=");
        return AbstractC8323vk.m35204o(sb, this.f21586d, ')');
    }
}
