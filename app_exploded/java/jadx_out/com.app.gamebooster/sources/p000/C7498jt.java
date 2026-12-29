package p000;

/* renamed from: jt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7498jt {

    /* renamed from: a */
    public final int f50446a;

    /* renamed from: b */
    public final int f50447b;

    /* renamed from: c */
    public final int f50448c;

    /* renamed from: d */
    public final int f50449d;

    /* renamed from: e */
    public final long f50450e;

    public C7498jt(int i, int i2, int i3, long j, int i4) {
        this.f50446a = i;
        this.f50447b = i2;
        this.f50448c = i3;
        this.f50449d = i4;
        this.f50450e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7498jt)) {
            return false;
        }
        C7498jt c7498jt = (C7498jt) obj;
        return this.f50446a == c7498jt.f50446a && this.f50447b == c7498jt.f50447b && this.f50448c == c7498jt.f50448c && this.f50449d == c7498jt.f50449d && this.f50450e == c7498jt.f50450e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f50450e) + GD0.m2519a(this.f50449d, GD0.m2519a(this.f50448c, GD0.m2519a(this.f50447b, Integer.hashCode(this.f50446a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CalendarMonth(year=");
        sb.append(this.f50446a);
        sb.append(", month=");
        sb.append(this.f50447b);
        sb.append(", numberOfDays=");
        sb.append(this.f50448c);
        sb.append(", daysFromStartOfWeekToFirstOfMonth=");
        sb.append(this.f50449d);
        sb.append(", startUtcTimeMillis=");
        return AbstractC8432xM.m35721g(sb, this.f50450e, ')');
    }
}
