package p000;

import java.util.ArrayList;

/* renamed from: Wp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9873Wp1 {

    /* renamed from: a */
    public final long f17200a;

    /* renamed from: b */
    public final long f17201b;

    /* renamed from: c */
    public final long f17202c;

    /* renamed from: d */
    public final long f17203d;

    /* renamed from: e */
    public final boolean f17204e;

    /* renamed from: f */
    public final float f17205f;

    /* renamed from: g */
    public final int f17206g;

    /* renamed from: h */
    public final boolean f17207h;

    /* renamed from: i */
    public final ArrayList f17208i;

    /* renamed from: j */
    public final long f17209j;

    /* renamed from: k */
    public final long f17210k;

    public C9873Wp1(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, long j6) {
        this.f17200a = j;
        this.f17201b = j2;
        this.f17202c = j3;
        this.f17203d = j4;
        this.f17204e = z;
        this.f17205f = f;
        this.f17206g = i;
        this.f17207h = z2;
        this.f17208i = arrayList;
        this.f17209j = j5;
        this.f17210k = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9873Wp1)) {
            return false;
        }
        C9873Wp1 c9873Wp1 = (C9873Wp1) obj;
        return Y51.m8438w(this.f17200a, c9873Wp1.f17200a) && this.f17201b == c9873Wp1.f17201b && C13089sd1.m34277b(this.f17202c, c9873Wp1.f17202c) && C13089sd1.m34277b(this.f17203d, c9873Wp1.f17203d) && this.f17204e == c9873Wp1.f17204e && Float.compare(this.f17205f, c9873Wp1.f17205f) == 0 && this.f17206g == c9873Wp1.f17206g && this.f17207h == c9873Wp1.f17207h && this.f17208i.equals(c9873Wp1.f17208i) && C13089sd1.m34277b(this.f17209j, c9873Wp1.f17209j) && C13089sd1.m34277b(this.f17210k, c9873Wp1.f17210k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f17210k) + AbstractC9327Mm1.m4799f((this.f17208i.hashCode() + AbstractC13186t92.m34587e(GD0.m2519a(this.f17206g, AbstractC8432xM.m35716b(this.f17205f, AbstractC13186t92.m34587e(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(Long.hashCode(this.f17200a) * 31, 31, this.f17201b), 31, this.f17202c), 31, this.f17203d), 31, this.f17204e), 31), 31), 31, this.f17207h)) * 31, 31, this.f17209j);
    }

    public final String toString() {
        return "PointerInputEventData(id=" + ((Object) Y51.m8416W(this.f17200a)) + ", uptime=" + this.f17201b + ", positionOnScreen=" + ((Object) C13089sd1.m34284i(this.f17202c)) + ", position=" + ((Object) C13089sd1.m34284i(this.f17203d)) + ", down=" + this.f17204e + ", pressure=" + this.f17205f + ", type=" + ((Object) C10680dq1.m28922a(this.f17206g)) + ", activeHover=" + this.f17207h + ", historical=" + this.f17208i + ", scrollDelta=" + ((Object) C13089sd1.m34284i(this.f17209j)) + ", originalEventPosition=" + ((Object) C13089sd1.m34284i(this.f17210k)) + ')';
    }
}
