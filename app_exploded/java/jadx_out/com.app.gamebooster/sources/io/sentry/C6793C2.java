package io.sentry;

import androidx.media3.common.C1848C;

/* renamed from: io.sentry.C2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6793C2 extends AbstractC7120b2 {

    /* renamed from: a */
    public final long f47361a;

    /* renamed from: b */
    public final long f47362b;

    public C6793C2(long j, long j2) {
        this.f47361a = j;
        this.f47362b = j2;
    }

    @Override // io.sentry.AbstractC7120b2, java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(AbstractC7120b2 abstractC7120b2) {
        if (!(abstractC7120b2 instanceof C6793C2)) {
            return super.compareTo(abstractC7120b2);
        }
        C6793C2 c6793c2 = (C6793C2) abstractC7120b2;
        long j = c6793c2.f47361a;
        long j2 = this.f47361a;
        return j2 == j ? Long.compare(this.f47362b, c6793c2.f47362b) : Long.compare(j2, j);
    }

    @Override // io.sentry.AbstractC7120b2
    /* renamed from: b */
    public final long mo30440b(AbstractC7120b2 abstractC7120b2) {
        return abstractC7120b2 instanceof C6793C2 ? this.f47362b - ((C6793C2) abstractC7120b2).f47362b : super.mo30440b(abstractC7120b2);
    }

    @Override // io.sentry.AbstractC7120b2
    /* renamed from: c */
    public final long mo30441c(AbstractC7120b2 abstractC7120b2) {
        if (!(abstractC7120b2 instanceof C6793C2)) {
            return super.mo30441c(abstractC7120b2);
        }
        C6793C2 c6793c2 = (C6793C2) abstractC7120b2;
        int compareTo = compareTo(abstractC7120b2);
        long j = this.f47362b;
        if (compareTo < 0) {
            return mo30442d() + (c6793c2.f47362b - j);
        }
        return c6793c2.mo30442d() + (j - c6793c2.f47362b);
    }

    @Override // io.sentry.AbstractC7120b2
    /* renamed from: d */
    public final long mo30442d() {
        return this.f47361a * C1848C.MICROS_PER_SECOND;
    }

    public C6793C2() {
        this(System.currentTimeMillis(), System.nanoTime());
    }
}
