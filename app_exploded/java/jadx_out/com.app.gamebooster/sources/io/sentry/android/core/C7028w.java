package io.sentry.android.core;

import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import io.sentry.C7318r1;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7233l0;
import io.sentry.android.core.internal.util.C6992p;
import io.sentry.config.AbstractC7152a;
import io.sentry.profilemeasurements.C7266a;
import io.sentry.profilemeasurements.C7267b;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import io.sentry.util.InterfaceC7389e;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import p000.XU0;

/* renamed from: io.sentry.android.core.w */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7028w {

    /* renamed from: b */
    public final File f48249b;

    /* renamed from: c */
    public final int f48250c;

    /* renamed from: f */
    public String f48253f;

    /* renamed from: g */
    public final C6992p f48254g;

    /* renamed from: l */
    public final InterfaceC7389e f48259l;

    /* renamed from: m */
    public final ILogger f48260m;

    /* renamed from: a */
    public long f48248a = 0;

    /* renamed from: d */
    public Future f48251d = null;

    /* renamed from: e */
    public File f48252e = null;

    /* renamed from: h */
    public final ArrayDeque f48255h = new ArrayDeque();

    /* renamed from: i */
    public final ArrayDeque f48256i = new ArrayDeque();

    /* renamed from: j */
    public final ArrayDeque f48257j = new ArrayDeque();

    /* renamed from: k */
    public final HashMap f48258k = new HashMap();

    /* renamed from: n */
    public volatile boolean f48261n = false;

    /* renamed from: o */
    public final C7385a f48262o = new C7385a();

    public C7028w(String str, int i, C6992p c6992p, InterfaceC7389e interfaceC7389e, ILogger iLogger) {
        AbstractC7386b.m31279t(str, "TracesFilesDirPath is required");
        this.f48249b = new File(str);
        this.f48250c = i;
        AbstractC7386b.m31279t(iLogger, "Logger is required");
        this.f48260m = iLogger;
        this.f48259l = interfaceC7389e;
        AbstractC7386b.m31279t(c6992p, "SentryFrameMetricsCollector is required");
        this.f48254g = c6992p;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #2 {all -> 0x001a, blocks: (B:3:0x0005, B:5:0x000b, B:11:0x0021, B:12:0x002f, B:14:0x0042, B:17:0x0051, B:20:0x005b, B:21:0x0069, B:23:0x0071, B:24:0x007f, B:26:0x0087, B:27:0x0097, B:29:0x009e, B:30:0x00a4, B:40:0x00b4, B:41:0x00b6, B:36:0x0025, B:10:0x001e), top: B:2:0x0005, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[Catch: all -> 0x001a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x001a, blocks: (B:3:0x0005, B:5:0x000b, B:11:0x0021, B:12:0x002f, B:14:0x0042, B:17:0x0051, B:20:0x005b, B:21:0x0069, B:23:0x0071, B:24:0x007f, B:26:0x0087, B:27:0x0097, B:29:0x009e, B:30:0x00a4, B:40:0x00b4, B:41:0x00b6, B:36:0x0025, B:10:0x001e), top: B:2:0x0005, inners: #0, #1 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.android.core.C7026v m30885a(java.util.List r14, boolean r15) {
        /*
            r13 = this;
            io.sentry.util.a r1 = r13.f48262o
            r1.m31259c()
            boolean r0 = r13.f48261n     // Catch: java.lang.Throwable -> L1a
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L1e
            io.sentry.ILogger r14 = r13.f48260m     // Catch: java.lang.Throwable -> L1a
            io.sentry.t2 r15 = io.sentry.EnumC7361t2.WARNING     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = "Profiler not running"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L1a
            r14.mo30505i(r15, r0, r3)     // Catch: java.lang.Throwable -> L1a
            r1.close()
            return r2
        L1a:
            r0 = move-exception
            r14 = r0
            goto Lb7
        L1e:
            android.os.Debug.stopMethodTracing()     // Catch: java.lang.Throwable -> L24
        L21:
            r13.f48261n = r3     // Catch: java.lang.Throwable -> L1a
            goto L2f
        L24:
            r0 = move-exception
            io.sentry.ILogger r4 = r13.f48260m     // Catch: java.lang.Throwable -> Lb2
            io.sentry.t2 r5 = io.sentry.EnumC7361t2.ERROR     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r6 = "Error while stopping profiling: "
            r4.mo30504f(r5, r6, r0)     // Catch: java.lang.Throwable -> Lb2
            goto L21
        L2f:
            io.sentry.android.core.internal.util.p r0 = r13.f48254g     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = r13.f48253f     // Catch: java.lang.Throwable -> L1a
            r0.m30844c(r4)     // Catch: java.lang.Throwable -> L1a
            long r6 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch: java.lang.Throwable -> L1a
            long r8 = android.os.Process.getElapsedCpuTime()     // Catch: java.lang.Throwable -> L1a
            java.io.File r0 = r13.f48252e     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L51
            io.sentry.ILogger r14 = r13.f48260m     // Catch: java.lang.Throwable -> L1a
            io.sentry.t2 r15 = io.sentry.EnumC7361t2.ERROR     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = "Trace file does not exists"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L1a
            r14.mo30505i(r15, r0, r3)     // Catch: java.lang.Throwable -> L1a
            r1.close()
            return r2
        L51:
            java.util.ArrayDeque r0 = r13.f48256i     // Catch: java.lang.Throwable -> L1a
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "nanosecond"
            if (r0 != 0) goto L69
            java.util.HashMap r0 = r13.f48258k     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = "slow_frame_renders"
            io.sentry.profilemeasurements.a r5 = new io.sentry.profilemeasurements.a     // Catch: java.lang.Throwable -> L1a
            java.util.ArrayDeque r10 = r13.f48256i     // Catch: java.lang.Throwable -> L1a
            r5.<init>(r3, r10)     // Catch: java.lang.Throwable -> L1a
            r0.put(r4, r5)     // Catch: java.lang.Throwable -> L1a
        L69:
            java.util.ArrayDeque r0 = r13.f48257j     // Catch: java.lang.Throwable -> L1a
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L7f
            java.util.HashMap r0 = r13.f48258k     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = "frozen_frame_renders"
            io.sentry.profilemeasurements.a r5 = new io.sentry.profilemeasurements.a     // Catch: java.lang.Throwable -> L1a
            java.util.ArrayDeque r10 = r13.f48257j     // Catch: java.lang.Throwable -> L1a
            r5.<init>(r3, r10)     // Catch: java.lang.Throwable -> L1a
            r0.put(r4, r5)     // Catch: java.lang.Throwable -> L1a
        L7f:
            java.util.ArrayDeque r0 = r13.f48255h     // Catch: java.lang.Throwable -> L1a
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L97
            java.util.HashMap r0 = r13.f48258k     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "screen_frame_rates"
            io.sentry.profilemeasurements.a r4 = new io.sentry.profilemeasurements.a     // Catch: java.lang.Throwable -> L1a
            java.lang.String r5 = "hz"
            java.util.ArrayDeque r10 = r13.f48255h     // Catch: java.lang.Throwable -> L1a
            r4.<init>(r5, r10)     // Catch: java.lang.Throwable -> L1a
            r0.put(r3, r4)     // Catch: java.lang.Throwable -> L1a
        L97:
            r13.m30886b(r14)     // Catch: java.lang.Throwable -> L1a
            java.util.concurrent.Future r14 = r13.f48251d     // Catch: java.lang.Throwable -> L1a
            if (r14 == 0) goto La4
            r0 = 1
            r14.cancel(r0)     // Catch: java.lang.Throwable -> L1a
            r13.f48251d = r2     // Catch: java.lang.Throwable -> L1a
        La4:
            io.sentry.android.core.v r5 = new io.sentry.android.core.v     // Catch: java.lang.Throwable -> L1a
            java.io.File r11 = r13.f48252e     // Catch: java.lang.Throwable -> L1a
            java.util.HashMap r12 = r13.f48258k     // Catch: java.lang.Throwable -> L1a
            r10 = r15
            r5.<init>(r6, r8, r10, r11, r12)     // Catch: java.lang.Throwable -> L1a
            r1.close()
            return r5
        Lb2:
            r0 = move-exception
            r14 = r0
            r13.f48261n = r3     // Catch: java.lang.Throwable -> L1a
            throw r14     // Catch: java.lang.Throwable -> L1a
        Lb7:
            r1.close()     // Catch: java.lang.Throwable -> Lbb
            goto Lc0
        Lbb:
            r0 = move-exception
            r15 = r0
            r14.addSuppressed(r15)
        Lc0:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C7028w.m30885a(java.util.List, boolean):io.sentry.android.core.v");
    }

    /* renamed from: b */
    public final void m30886b(List list) {
        long elapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - this.f48248a) - TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        if (list != null) {
            ArrayDeque arrayDeque = new ArrayDeque(list.size());
            ArrayDeque arrayDeque2 = new ArrayDeque(list.size());
            ArrayDeque arrayDeque3 = new ArrayDeque(list.size());
            synchronized (list) {
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C7318r1 c7318r1 = (C7318r1) it.next();
                        long j = c7318r1.f49203g;
                        long j2 = j + elapsedRealtimeNanos;
                        if (c7318r1.f49198b) {
                            arrayDeque3.add(new C7267b(Long.valueOf(j2), Double.valueOf(c7318r1.f49197a), j));
                        }
                        if (c7318r1.f49200d) {
                            arrayDeque.add(new C7267b(Long.valueOf(j2), Long.valueOf(c7318r1.f49199c), j));
                        }
                        if (c7318r1.f49202f) {
                            arrayDeque2.add(new C7267b(Long.valueOf(j2), Long.valueOf(c7318r1.f49201e), j));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!arrayDeque3.isEmpty()) {
                this.f48258k.put("cpu_usage", new C7266a("percent", arrayDeque3));
            }
            if (!arrayDeque.isEmpty()) {
                this.f48258k.put("memory_footprint", new C7266a("byte", arrayDeque));
            }
            if (arrayDeque2.isEmpty()) {
                return;
            }
            this.f48258k.put("memory_native_footprint", new C7266a("byte", arrayDeque2));
        }
    }

    /* renamed from: c */
    public final XU0 m30887c() {
        C7385a c7385a = this.f48262o;
        c7385a.m31259c();
        try {
            int i = this.f48250c;
            if (i == 0) {
                this.f48260m.mo30505i(EnumC7361t2.WARNING, "Disabling profiling because intervaUs is set to %d", Integer.valueOf(i));
                c7385a.close();
                return null;
            }
            if (this.f48261n) {
                this.f48260m.mo30505i(EnumC7361t2.WARNING, "Profiling has already started...", new Object[0]);
                c7385a.close();
                return null;
            }
            this.f48252e = new File(this.f48249b, AbstractC7152a.m31052v().concat(".trace"));
            this.f48258k.clear();
            this.f48255h.clear();
            this.f48256i.clear();
            this.f48257j.clear();
            this.f48253f = this.f48254g.m30843b(new C7024u(this, 0));
            try {
                InterfaceC7389e interfaceC7389e = this.f48259l;
                if (interfaceC7389e != null) {
                    this.f48251d = ((InterfaceC7233l0) interfaceC7389e.mo11152e()).mo31123a(DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new RunnableC7022t(this, 0));
                }
            } catch (RejectedExecutionException e) {
                this.f48260m.mo30504f(EnumC7361t2.ERROR, "Failed to call the executor. Profiling will not be automatically finished. Did you call Sentry.close()?", e);
            }
            this.f48248a = SystemClock.elapsedRealtimeNanos();
            Date date = new Date();
            long elapsedCpuTime = Process.getElapsedCpuTime();
            try {
                Debug.startMethodTracingSampling(this.f48252e.getPath(), 3000000, this.f48250c);
                this.f48261n = true;
                XU0 xu0 = new XU0(this.f48248a, elapsedCpuTime, date);
                c7385a.close();
                return xu0;
            } catch (Throwable th) {
                m30885a(null, false);
                this.f48260m.mo30504f(EnumC7361t2.ERROR, "Unable to start a profile: ", th);
                this.f48261n = false;
                c7385a.close();
                return null;
            }
        } finally {
        }
    }
}
