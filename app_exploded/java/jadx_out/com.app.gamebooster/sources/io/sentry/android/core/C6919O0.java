package io.sentry.android.core;

import androidx.media3.common.C1848C;
import io.sentry.AbstractC7120b2;
import io.sentry.C6793C2;
import io.sentry.C7224j1;
import io.sentry.C7234l1;
import io.sentry.InterfaceC7126c0;
import io.sentry.InterfaceC7262p0;
import io.sentry.android.core.internal.util.C6992p;
import io.sentry.android.core.internal.util.InterfaceC6991o;
import io.sentry.util.C7385a;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.android.core.O0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6919O0 implements InterfaceC7126c0, InterfaceC6991o {

    /* renamed from: h */
    public static final long f47770h = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: i */
    public static final C6793C2 f47771i = new C6793C2(0, 0);

    /* renamed from: a */
    public final boolean f47772a;

    /* renamed from: c */
    public final C6992p f47774c;

    /* renamed from: d */
    public volatile String f47775d;

    /* renamed from: b */
    public final C7385a f47773b = new C7385a();

    /* renamed from: e */
    public final TreeSet f47776e = new TreeSet(new C6915M0(0));

    /* renamed from: f */
    public final ConcurrentSkipListSet f47777f = new ConcurrentSkipListSet();

    /* renamed from: g */
    public long f47778g = 16666666;

    public C6919O0(SentryAndroidOptions sentryAndroidOptions, C6992p c6992p) {
        this.f47774c = c6992p;
        this.f47772a = sentryAndroidOptions.isEnablePerformanceV2() && sentryAndroidOptions.isEnableFramesTracking();
    }

    /* renamed from: g */
    public static long m30731g(AbstractC7120b2 abstractC7120b2) {
        if (abstractC7120b2 instanceof C6793C2) {
            return abstractC7120b2.mo30440b(f47771i);
        }
        return System.nanoTime() - ((System.currentTimeMillis() * C1848C.MICROS_PER_SECOND) - abstractC7120b2.mo30442d());
    }

    @Override // io.sentry.android.core.internal.util.InterfaceC6991o
    /* renamed from: c */
    public final void mo30732c(long j, long j2, long j3, long j4, boolean z, boolean z2, float f) {
        ConcurrentSkipListSet concurrentSkipListSet = this.f47777f;
        if (concurrentSkipListSet.size() > 3600) {
            return;
        }
        long j5 = (long) (f47770h / f);
        this.f47778g = j5;
        if (z || z2) {
            concurrentSkipListSet.add(new C6917N0(j, j2, j3, j4, z, z2, j5));
        }
    }

    /* renamed from: d */
    public final void m30733d() {
        C7385a c7385a = this.f47773b;
        c7385a.m31259c();
        try {
            if (this.f47775d != null) {
                this.f47774c.m30844c(this.f47775d);
                this.f47775d = null;
            }
            this.f47777f.clear();
            this.f47776e.clear();
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01da A[Catch: all -> 0x00bc, TRY_LEAVE, TryCatch #5 {all -> 0x00bc, blocks: (B:53:0x008a, B:60:0x00a6, B:62:0x00b0, B:63:0x00b2, B:67:0x00b7, B:68:0x00b9, B:75:0x00d0, B:78:0x00fa, B:81:0x0105, B:83:0x0109, B:85:0x010e, B:96:0x0132, B:98:0x013e, B:101:0x0142, B:103:0x014e, B:107:0x015b, B:111:0x016a, B:114:0x0175, B:116:0x0182, B:117:0x018f, B:119:0x0199, B:120:0x01a3, B:121:0x01a7, B:123:0x01da, B:126:0x0187), top: B:52:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x020a A[Catch: all -> 0x020e, TryCatch #6 {all -> 0x020e, blocks: (B:24:0x0204, B:26:0x020a, B:29:0x0211), top: B:23:0x0204 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0211 A[Catch: all -> 0x020e, TRY_LEAVE, TryCatch #6 {all -> 0x020e, blocks: (B:24:0x0204, B:26:0x020a, B:29:0x0211), top: B:23:0x0204 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m30734e(io.sentry.InterfaceC7262p0 r37) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C6919O0.m30734e(io.sentry.p0):void");
    }

    /* renamed from: f */
    public final void m30735f(InterfaceC7262p0 interfaceC7262p0) {
        if (!this.f47772a || (interfaceC7262p0 instanceof C7224j1) || (interfaceC7262p0 instanceof C7234l1)) {
            return;
        }
        C7385a c7385a = this.f47773b;
        c7385a.m31259c();
        try {
            this.f47776e.add(interfaceC7262p0);
            if (this.f47775d == null) {
                this.f47775d = this.f47774c.m30843b(this);
            }
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
