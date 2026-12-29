package p000;

import java.util.ArrayList;

/* renamed from: ov2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12492ov2 {

    /* renamed from: a */
    public final String f54413a;

    /* renamed from: b */
    public final Vu2 f54414b;

    /* renamed from: c */
    public final C8093sJ f54415c;

    /* renamed from: d */
    public final long f54416d;

    /* renamed from: e */
    public final long f54417e;

    /* renamed from: f */
    public final long f54418f;

    /* renamed from: g */
    public final C7876pE f54419g;

    /* renamed from: h */
    public final int f54420h;

    /* renamed from: i */
    public final int f54421i;

    /* renamed from: j */
    public final long f54422j;

    /* renamed from: k */
    public final long f54423k;

    /* renamed from: l */
    public final int f54424l;

    /* renamed from: m */
    public final int f54425m;

    /* renamed from: n */
    public final long f54426n;

    /* renamed from: o */
    public final int f54427o;

    /* renamed from: p */
    public final ArrayList f54428p;

    /* renamed from: q */
    public final ArrayList f54429q;

    public C12492ov2(String str, Vu2 vu2, C8093sJ c8093sJ, long j, long j2, long j3, C7876pE c7876pE, int i, int i2, long j4, long j5, int i3, int i4, long j6, int i5, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC8432xM.m35732r(i2, "backoffPolicy");
        this.f54413a = str;
        this.f54414b = vu2;
        this.f54415c = c8093sJ;
        this.f54416d = j;
        this.f54417e = j2;
        this.f54418f = j3;
        this.f54419g = c7876pE;
        this.f54420h = i;
        this.f54421i = i2;
        this.f54422j = j4;
        this.f54423k = j5;
        this.f54424l = i3;
        this.f54425m = i4;
        this.f54426n = j6;
        this.f54427o = i5;
        this.f54428p = arrayList;
        this.f54429q = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12492ov2)) {
            return false;
        }
        C12492ov2 c12492ov2 = (C12492ov2) obj;
        return AbstractC10379bz0.m10859k(this.f54413a, c12492ov2.f54413a) && this.f54414b == c12492ov2.f54414b && this.f54415c.equals(c12492ov2.f54415c) && this.f54416d == c12492ov2.f54416d && this.f54417e == c12492ov2.f54417e && this.f54418f == c12492ov2.f54418f && this.f54419g.equals(c12492ov2.f54419g) && this.f54420h == c12492ov2.f54420h && this.f54421i == c12492ov2.f54421i && this.f54422j == c12492ov2.f54422j && this.f54423k == c12492ov2.f54423k && this.f54424l == c12492ov2.f54424l && this.f54425m == c12492ov2.f54425m && this.f54426n == c12492ov2.f54426n && this.f54427o == c12492ov2.f54427o && this.f54428p.equals(c12492ov2.f54428p) && this.f54429q.equals(c12492ov2.f54429q);
    }

    public final int hashCode() {
        return this.f54429q.hashCode() + ((this.f54428p.hashCode() + GD0.m2519a(this.f54427o, AbstractC9327Mm1.m4799f(GD0.m2519a(this.f54425m, GD0.m2519a(this.f54424l, AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f((AbstractC0804Lz.m4582A(this.f54421i) + GD0.m2519a(this.f54420h, (this.f54419g.hashCode() + AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f((this.f54415c.hashCode() + ((this.f54414b.hashCode() + (this.f54413a.hashCode() * 31)) * 31)) * 31, 31, this.f54416d), 31, this.f54417e), 31, this.f54418f)) * 31, 31)) * 31, 31, this.f54422j), 31, this.f54423k), 31), 31), 31, this.f54426n), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkInfoPojo(id=");
        sb.append(this.f54413a);
        sb.append(", state=");
        sb.append(this.f54414b);
        sb.append(", output=");
        sb.append(this.f54415c);
        sb.append(", initialDelay=");
        sb.append(this.f54416d);
        sb.append(", intervalDuration=");
        sb.append(this.f54417e);
        sb.append(", flexDuration=");
        sb.append(this.f54418f);
        sb.append(", constraints=");
        sb.append(this.f54419g);
        sb.append(", runAttemptCount=");
        sb.append(this.f54420h);
        sb.append(", backoffPolicy=");
        int i = this.f54421i;
        sb.append(i != 1 ? i != 2 ? "null" : "LINEAR" : "EXPONENTIAL");
        sb.append(", backoffDelayDuration=");
        sb.append(this.f54422j);
        sb.append(", lastEnqueueTime=");
        sb.append(this.f54423k);
        sb.append(", periodCount=");
        sb.append(this.f54424l);
        sb.append(", generation=");
        sb.append(this.f54425m);
        sb.append(", nextScheduleTimeOverride=");
        sb.append(this.f54426n);
        sb.append(", stopReason=");
        sb.append(this.f54427o);
        sb.append(", tags=");
        sb.append(this.f54428p);
        sb.append(", progress=");
        sb.append(this.f54429q);
        sb.append(')');
        return sb.toString();
    }
}
