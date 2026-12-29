package p000;

/* renamed from: et */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6525et implements Comparable {

    /* renamed from: a */
    public final int f44444a;

    /* renamed from: b */
    public final int f44445b;

    /* renamed from: c */
    public final int f44446c;

    /* renamed from: d */
    public final long f44447d;

    public C6525et(int i, int i2, int i3, long j) {
        this.f44444a = i;
        this.f44445b = i2;
        this.f44446c = i3;
        this.f44447d = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return AbstractC10379bz0.m10870v(this.f44447d, ((C6525et) obj).f44447d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6525et)) {
            return false;
        }
        C6525et c6525et = (C6525et) obj;
        return this.f44444a == c6525et.f44444a && this.f44445b == c6525et.f44445b && this.f44446c == c6525et.f44446c && this.f44447d == c6525et.f44447d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f44447d) + GD0.m2519a(this.f44446c, GD0.m2519a(this.f44445b, Integer.hashCode(this.f44444a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CalendarDate(year=");
        sb.append(this.f44444a);
        sb.append(", month=");
        sb.append(this.f44445b);
        sb.append(", dayOfMonth=");
        sb.append(this.f44446c);
        sb.append(", utcTimeMillis=");
        return AbstractC8432xM.m35721g(sb, this.f44447d, ')');
    }
}
