package io.sentry.android.core.anr;

/* renamed from: io.sentry.android.core.anr.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6936a {

    /* renamed from: a */
    public final int f47886a;

    /* renamed from: b */
    public final float f47887b;

    /* renamed from: c */
    public final StackTraceElement[] f47888c;

    /* renamed from: d */
    public final int f47889d;

    /* renamed from: e */
    public final int f47890e;

    /* renamed from: f */
    public int f47891f = 1;

    /* renamed from: g */
    public long f47892g;

    /* renamed from: h */
    public long f47893h;

    public C6936a(StackTraceElement[] stackTraceElementArr, int i, int i2, long j, float f) {
        this.f47888c = stackTraceElementArr;
        this.f47889d = i;
        this.f47890e = i2;
        this.f47886a = (i2 - i) + 1;
        this.f47892g = j;
        this.f47893h = j;
        this.f47887b = f;
    }
}
