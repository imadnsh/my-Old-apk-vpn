package p000;

import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XO1 {

    /* renamed from: c */
    public static final XO1 f17638c = new XO1(0, 0);

    /* renamed from: a */
    public final long f17639a;

    /* renamed from: b */
    public final long f17640b;

    public XO1(long j, long j2) {
        this.f17639a = j;
        this.f17640b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && XO1.class == obj.getClass()) {
            XO1 xo1 = (XO1) obj;
            if (this.f17639a == xo1.f17639a && this.f17640b == xo1.f17640b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f17639a) * 31) + ((int) this.f17640b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[timeUs=");
        sb.append(this.f17639a);
        sb.append(", position=");
        return GD0.m2527i(this.f17640b, C5126m4.j.f36039e, sb);
    }
}
