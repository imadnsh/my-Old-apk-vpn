package p000;

/* renamed from: fJ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10923fJ0 {

    /* renamed from: a */
    public final int f44884a;

    /* renamed from: b */
    public final int f44885b;

    /* renamed from: c */
    public final boolean f44886c;

    public C10923fJ0(int i, int i2, boolean z) {
        this.f44884a = i;
        this.f44885b = i2;
        this.f44886c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10923fJ0)) {
            return false;
        }
        C10923fJ0 c10923fJ0 = (C10923fJ0) obj;
        return this.f44884a == c10923fJ0.f44884a && this.f44885b == c10923fJ0.f44885b && this.f44886c == c10923fJ0.f44886c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f44886c) + GD0.m2519a(this.f44885b, Integer.hashCode(this.f44884a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BidiRun(start=");
        sb.append(this.f44884a);
        sb.append(", end=");
        sb.append(this.f44885b);
        sb.append(", isRtl=");
        return GD0.m2532n(sb, this.f44886c, ')');
    }
}
