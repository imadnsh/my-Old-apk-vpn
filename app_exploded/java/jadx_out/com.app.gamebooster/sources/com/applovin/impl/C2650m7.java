package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import java.util.Timer;
import java.util.TimerTask;
import p000.AbstractC9327Mm1;

/* renamed from: com.applovin.impl.m7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2650m7 {

    /* renamed from: a */
    private final C2782l f24773a;

    /* renamed from: b */
    private Timer f24774b;

    /* renamed from: c */
    private long f24775c;

    /* renamed from: d */
    private long f24776d;

    /* renamed from: e */
    private long f24777e;

    /* renamed from: f */
    private boolean f24778f;

    /* renamed from: g */
    private final Runnable f24779g;

    /* renamed from: h */
    private long f24780h;

    /* renamed from: i */
    private final Object f24781i = new Object();

    /* renamed from: com.applovin.impl.m7$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                C2650m7.this.f24779g.run();
                synchronized (C2650m7.this.f24781i) {
                    try {
                        if (C2650m7.this.f24778f) {
                            C2650m7.this.f24775c = System.currentTimeMillis();
                            C2650m7 c2650m7 = C2650m7.this;
                            c2650m7.f24776d = c2650m7.f24777e;
                        } else {
                            C2650m7.this.f24774b = null;
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    if (C2650m7.this.f24773a != null) {
                        C2650m7.this.f24773a.m14635Q();
                        if (C2803p.m15039a()) {
                            C2650m7.this.f24773a.m14635Q().m15051a("Timer", "Encountered error while executing timed task", th);
                        }
                        C2650m7.this.f24773a.m14617E().m14049a("Timer", "executingTimedTask", th);
                    }
                    synchronized (C2650m7.this.f24781i) {
                        try {
                            if (C2650m7.this.f24778f) {
                                C2650m7.this.f24775c = System.currentTimeMillis();
                                C2650m7 c2650m72 = C2650m7.this;
                                c2650m72.f24776d = c2650m72.f24777e;
                            } else {
                                C2650m7.this.f24774b = null;
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th2) {
                    synchronized (C2650m7.this.f24781i) {
                        try {
                            if (C2650m7.this.f24778f) {
                                C2650m7.this.f24775c = System.currentTimeMillis();
                                C2650m7 c2650m73 = C2650m7.this;
                                c2650m73.f24776d = c2650m73.f24777e;
                            } else {
                                C2650m7.this.f24774b = null;
                            }
                            throw th2;
                        } finally {
                        }
                    }
                }
            }
        }
    }

    private C2650m7(C2782l c2782l, Runnable runnable) {
        this.f24773a = c2782l;
        this.f24779g = runnable;
    }

    /* renamed from: c */
    public long m13047c() {
        if (this.f24774b == null) {
            return this.f24776d - this.f24780h;
        }
        return this.f24776d - (System.currentTimeMillis() - this.f24775c);
    }

    /* renamed from: d */
    public void m13048d() {
        synchronized (this.f24781i) {
            Timer timer = this.f24774b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.f24780h = Math.max(1L, System.currentTimeMillis() - this.f24775c);
                } catch (Throwable th) {
                    try {
                        C2782l c2782l = this.f24773a;
                        if (c2782l != null) {
                            c2782l.m14635Q();
                            if (C2803p.m15039a()) {
                                this.f24773a.m14635Q();
                                if (C2803p.m15039a()) {
                                    this.f24773a.m14635Q().m15051a("Timer", "Encountered error while pausing timer", th);
                                }
                            }
                        }
                        this.f24774b = null;
                    } finally {
                        this.f24774b = null;
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public void m13049e() {
        C2650m7 c2650m7;
        synchronized (this.f24781i) {
            try {
                try {
                    long j = this.f24780h;
                    if (j > 0) {
                        try {
                            long j2 = this.f24776d - j;
                            this.f24776d = j2;
                            if (j2 < 0) {
                                this.f24776d = 0L;
                            }
                            this.f24774b = new Timer();
                            c2650m7 = this;
                        } catch (Throwable th) {
                            th = th;
                            c2650m7 = this;
                        }
                        try {
                            c2650m7.m13039a(m13042b(), this.f24776d, this.f24778f, this.f24777e);
                            c2650m7.f24775c = System.currentTimeMillis();
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                C2782l c2782l = c2650m7.f24773a;
                                if (c2782l != null) {
                                    c2782l.m14635Q();
                                    if (C2803p.m15039a()) {
                                        c2650m7.f24773a.m14635Q();
                                        if (C2803p.m15039a()) {
                                            c2650m7.f24773a.m14635Q().m15051a("Timer", "Encountered error while resuming timer", th);
                                        }
                                    }
                                }
                                c2650m7.f24780h = 0L;
                            } finally {
                                c2650m7.f24780h = 0L;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        }
    }

    /* renamed from: b */
    private TimerTask m13042b() {
        return new a();
    }

    /* renamed from: a */
    public static C2650m7 m13035a(long j, C2782l c2782l, Runnable runnable) {
        return m13036a(j, false, c2782l, runnable);
    }

    /* renamed from: a */
    public static C2650m7 m13036a(long j, boolean z, C2782l c2782l, Runnable runnable) {
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4806m(j, "Cannot create a scheduled timer. Invalid fire time passed in: ", "."));
        }
        if (runnable != null) {
            C2650m7 c2650m7 = new C2650m7(c2782l, runnable);
            c2650m7.f24775c = System.currentTimeMillis();
            c2650m7.f24776d = j;
            c2650m7.f24778f = z;
            c2650m7.f24777e = j;
            try {
                c2650m7.f24774b = new Timer();
                c2650m7.m13039a(c2650m7.m13042b(), j, z, c2650m7.f24777e);
                return c2650m7;
            } catch (OutOfMemoryError e) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15051a("Timer", "Failed to create timer due to OOM error", e);
                }
                return c2650m7;
            }
        }
        throw new IllegalArgumentException("Cannot create a scheduled timer. Runnable is null.");
    }

    /* renamed from: a */
    public void m13046a() {
        synchronized (this.f24781i) {
            Timer timer = this.f24774b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.f24774b = null;
                } catch (Throwable th) {
                    try {
                        C2782l c2782l = this.f24773a;
                        if (c2782l != null) {
                            c2782l.m14635Q();
                            if (C2803p.m15039a()) {
                                this.f24773a.m14635Q();
                                if (C2803p.m15039a()) {
                                    this.f24773a.m14635Q().m15051a("Timer", "Encountered error while cancelling timer", th);
                                }
                            }
                        }
                        this.f24774b = null;
                    } catch (Throwable th2) {
                        this.f24774b = null;
                        this.f24780h = 0L;
                        throw th2;
                    }
                }
                this.f24780h = 0L;
            }
        }
    }

    /* renamed from: a */
    private void m13039a(TimerTask timerTask, long j, boolean z, long j2) {
        if (z) {
            this.f24774b.schedule(timerTask, j, j2);
        } else {
            this.f24774b.schedule(timerTask, j);
        }
    }
}
