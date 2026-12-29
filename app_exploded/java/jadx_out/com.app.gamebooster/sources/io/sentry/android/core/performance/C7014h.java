package io.sentry.android.core.performance;

import android.os.SystemClock;
import androidx.media3.common.C1848C;
import io.sentry.C7425y2;

/* renamed from: io.sentry.android.core.performance.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7014h implements Comparable {

    /* renamed from: a */
    public String f48194a;

    /* renamed from: b */
    public long f48195b;

    /* renamed from: c */
    public long f48196c;

    /* renamed from: d */
    public long f48197d;

    /* renamed from: a */
    public final long m30860a() {
        if (m30864e()) {
            return this.f48197d - this.f48196c;
        }
        return 0L;
    }

    /* renamed from: b */
    public final C7425y2 m30861b() {
        if (m30863d()) {
            return new C7425y2(this.f48195b * C1848C.MICROS_PER_SECOND);
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m30862c() {
        return this.f48197d == 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f48195b, ((C7014h) obj).f48195b);
    }

    /* renamed from: d */
    public final boolean m30863d() {
        return this.f48196c != 0;
    }

    /* renamed from: e */
    public final boolean m30864e() {
        return this.f48197d != 0;
    }

    /* renamed from: f */
    public final void m30865f(long j) {
        this.f48196c = j;
        this.f48195b = System.currentTimeMillis() - (SystemClock.uptimeMillis() - this.f48196c);
    }
}
