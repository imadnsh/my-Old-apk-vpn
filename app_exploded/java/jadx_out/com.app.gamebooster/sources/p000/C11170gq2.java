package p000;

/* renamed from: gq2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11170gq2 {

    /* renamed from: a */
    public final int f45867a;

    /* renamed from: b */
    public final int f45868b;

    /* renamed from: c */
    public final int f45869c;

    /* renamed from: d */
    public final boolean f45870d;

    public C11170gq2(int i, int i2, int i3, boolean z) {
        this.f45867a = i;
        this.f45868b = i2;
        this.f45869c = i3;
        this.f45870d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11170gq2)) {
            return false;
        }
        C11170gq2 c11170gq2 = (C11170gq2) obj;
        return this.f45867a == c11170gq2.f45867a && this.f45868b == c11170gq2.f45868b && this.f45869c == c11170gq2.f45869c && this.f45870d == c11170gq2.f45870d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f45870d) + GD0.m2519a(this.f45869c, GD0.m2519a(this.f45868b, Integer.hashCode(this.f45867a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder m2533o = GD0.m2533o(this.f45867a, "VpnAnalysisProgressSnapshot(progress=", this.f45868b, ", totalBridges=", ", pingedBridges=");
        m2533o.append(this.f45869c);
        m2533o.append(", isFinished=");
        m2533o.append(this.f45870d);
        m2533o.append(")");
        return m2533o.toString();
    }
}
