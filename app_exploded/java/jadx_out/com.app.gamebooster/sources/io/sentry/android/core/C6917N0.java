package io.sentry.android.core;

/* renamed from: io.sentry.android.core.N0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6917N0 implements Comparable {

    /* renamed from: a */
    public final long f47751a;

    /* renamed from: b */
    public final long f47752b;

    /* renamed from: c */
    public final long f47753c;

    /* renamed from: d */
    public final long f47754d;

    /* renamed from: e */
    public final boolean f47755e;

    /* renamed from: f */
    public final boolean f47756f;

    /* renamed from: g */
    public final long f47757g;

    public C6917N0(long j) {
        this(j, j, 0L, 0L, false, false, 0L);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f47752b, ((C6917N0) obj).f47752b);
    }

    public C6917N0(long j, long j2, long j3, long j4, boolean z, boolean z2, long j5) {
        this.f47751a = j;
        this.f47752b = j2;
        this.f47753c = j3;
        this.f47754d = j4;
        this.f47755e = z;
        this.f47756f = z2;
        this.f47757g = j5;
    }
}
