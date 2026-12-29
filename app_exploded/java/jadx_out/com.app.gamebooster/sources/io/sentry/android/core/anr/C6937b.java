package io.sentry.android.core.anr;

/* renamed from: io.sentry.android.core.anr.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6937b {

    /* renamed from: a */
    public final StackTraceElement[] f47894a;

    /* renamed from: b */
    public final int f47895b;

    /* renamed from: c */
    public final int f47896c;

    /* renamed from: d */
    public final int f47897d;

    public C6937b(StackTraceElement[] stackTraceElementArr, int i, int i2) {
        this.f47894a = stackTraceElementArr;
        this.f47895b = i;
        this.f47896c = i2;
        int i3 = 1;
        while (i <= this.f47896c) {
            i3 = (i3 * 31) + this.f47894a[i].hashCode();
            i++;
        }
        this.f47897d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6937b)) {
            return false;
        }
        C6937b c6937b = (C6937b) obj;
        int i = c6937b.f47897d;
        int i2 = c6937b.f47895b;
        if (this.f47897d != i) {
            return false;
        }
        int i3 = this.f47896c;
        int i4 = this.f47895b;
        int i5 = (i3 - i4) + 1;
        if (i5 != (c6937b.f47896c - i2) + 1) {
            return false;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            if (!this.f47894a[i4 + i6].equals(c6937b.f47894a[i2 + i6])) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f47897d;
    }
}
