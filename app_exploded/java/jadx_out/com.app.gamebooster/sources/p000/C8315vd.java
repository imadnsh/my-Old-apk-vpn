package p000;

/* renamed from: vd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8315vd {

    /* renamed from: a */
    public final Object f59219a;

    /* renamed from: b */
    public final int f59220b;

    /* renamed from: c */
    public final int f59221c;

    /* renamed from: d */
    public final String f59222d;

    public C8315vd(String str, int i, int i2, Object obj) {
        this.f59219a = obj;
        this.f59220b = i;
        this.f59221c = i2;
        this.f59222d = str;
        if (i <= i2) {
            return;
        }
        AbstractC13308tw0.m34767a("Reversed range is not supported");
    }

    /* renamed from: a */
    public static C8315vd m35176a(C8315vd c8315vd, C12787ql1 c12787ql1, int i, int i2) {
        Object obj = c12787ql1;
        if ((i2 & 1) != 0) {
            obj = c8315vd.f59219a;
        }
        int i3 = c8315vd.f59220b;
        if ((i2 & 4) != 0) {
            i = c8315vd.f59221c;
        }
        return new C8315vd(c8315vd.f59222d, i3, i, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8315vd)) {
            return false;
        }
        C8315vd c8315vd = (C8315vd) obj;
        return AbstractC10379bz0.m10859k(this.f59219a, c8315vd.f59219a) && this.f59220b == c8315vd.f59220b && this.f59221c == c8315vd.f59221c && AbstractC10379bz0.m10859k(this.f59222d, c8315vd.f59222d);
    }

    public final int hashCode() {
        Object obj = this.f59219a;
        return this.f59222d.hashCode() + GD0.m2519a(this.f59221c, GD0.m2519a(this.f59220b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.f59219a);
        sb.append(", start=");
        sb.append(this.f59220b);
        sb.append(", end=");
        sb.append(this.f59221c);
        sb.append(", tag=");
        return GD0.m2531m(sb, this.f59222d, ')');
    }

    public C8315vd(Object obj, int i, int i2) {
        this("", i, i2, obj);
    }
}
