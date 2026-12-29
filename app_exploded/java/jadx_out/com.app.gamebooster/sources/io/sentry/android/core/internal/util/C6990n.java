package io.sentry.android.core.internal.util;

/* renamed from: io.sentry.android.core.internal.util.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6990n implements Comparable {

    /* renamed from: a */
    public final long f48100a;

    /* renamed from: b */
    public final long f48101b;

    /* renamed from: c */
    public final long f48102c;

    public C6990n(long j) {
        this(j, j, 0L);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C6990n c6990n = (C6990n) obj;
        int compare = Long.compare(this.f48101b, c6990n.f48101b);
        return compare != 0 ? compare : Long.compare(this.f48100a, c6990n.f48100a);
    }

    public C6990n(long j, long j2, long j3) {
        this.f48100a = j;
        this.f48101b = j2;
        this.f48102c = j3;
    }
}
