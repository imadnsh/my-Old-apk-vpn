package p000;

import java.util.HashSet;
import java.util.UUID;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Wu2 {

    /* renamed from: a */
    public final UUID f17274a;

    /* renamed from: b */
    public final Vu2 f17275b;

    /* renamed from: c */
    public final HashSet f17276c;

    /* renamed from: d */
    public final C8093sJ f17277d;

    /* renamed from: e */
    public final C8093sJ f17278e;

    /* renamed from: f */
    public final int f17279f;

    /* renamed from: g */
    public final int f17280g;

    /* renamed from: h */
    public final C7876pE f17281h;

    /* renamed from: i */
    public final long f17282i;

    /* renamed from: j */
    public final Uu2 f17283j;

    /* renamed from: k */
    public final long f17284k;

    /* renamed from: l */
    public final int f17285l;

    public Wu2(UUID uuid, Vu2 vu2, HashSet hashSet, C8093sJ c8093sJ, C8093sJ c8093sJ2, int i, int i2, C7876pE c7876pE, long j, Uu2 uu2, long j2, int i3) {
        this.f17274a = uuid;
        this.f17275b = vu2;
        this.f17276c = hashSet;
        this.f17277d = c8093sJ;
        this.f17278e = c8093sJ2;
        this.f17279f = i;
        this.f17280g = i2;
        this.f17281h = c7876pE;
        this.f17282i = j;
        this.f17283j = uu2;
        this.f17284k = j2;
        this.f17285l = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Wu2.class.equals(obj.getClass())) {
            return false;
        }
        Wu2 wu2 = (Wu2) obj;
        if (this.f17279f == wu2.f17279f && this.f17280g == wu2.f17280g && this.f17274a.equals(wu2.f17274a) && this.f17275b == wu2.f17275b && this.f17277d.equals(wu2.f17277d) && this.f17281h.equals(wu2.f17281h) && this.f17282i == wu2.f17282i && AbstractC10379bz0.m10859k(this.f17283j, wu2.f17283j) && this.f17284k == wu2.f17284k && this.f17285l == wu2.f17285l && this.f17276c.equals(wu2.f17276c)) {
            return this.f17278e.equals(wu2.f17278e);
        }
        return false;
    }

    public final int hashCode() {
        int m4799f = AbstractC9327Mm1.m4799f((this.f17281h.hashCode() + ((((((this.f17278e.hashCode() + ((this.f17276c.hashCode() + ((this.f17277d.hashCode() + ((this.f17275b.hashCode() + (this.f17274a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f17279f) * 31) + this.f17280g) * 31)) * 31, 31, this.f17282i);
        Uu2 uu2 = this.f17283j;
        return Integer.hashCode(this.f17285l) + AbstractC9327Mm1.m4799f((m4799f + (uu2 != null ? uu2.hashCode() : 0)) * 31, 31, this.f17284k);
    }

    public final String toString() {
        return "WorkInfo{id='" + this.f17274a + "', state=" + this.f17275b + ", outputData=" + this.f17277d + ", tags=" + this.f17276c + ", progress=" + this.f17278e + ", runAttemptCount=" + this.f17279f + ", generation=" + this.f17280g + ", constraints=" + this.f17281h + ", initialDelayMillis=" + this.f17282i + ", periodicityInfo=" + this.f17283j + ", nextScheduleTimeMillis=" + this.f17284k + "}, stopReason=" + this.f17285l;
    }
}
