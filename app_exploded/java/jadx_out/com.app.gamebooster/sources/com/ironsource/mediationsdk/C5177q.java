package com.ironsource.mediationsdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.os.Handler;
import androidx.media3.common.C1848C;
import com.ironsource.C3327C4;
import com.ironsource.C3526N5;
import com.ironsource.C3611S1;
import com.ironsource.C3750Ze;
import com.ironsource.C4928c2;
import com.ironsource.C4957dc;
import com.ironsource.C5115lf;
import com.ironsource.C5198na;
import com.ironsource.C5241pf;
import com.ironsource.EnumC3544O5;
import com.ironsource.EnumC3732Ye;
import com.ironsource.InterfaceC3294A7;
import com.ironsource.InterfaceC3730Yc;
import com.ironsource.InterfaceC5037hd;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.ironsource.mediationsdk.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
class C5177q implements InterfaceC3730Yc {

    /* renamed from: z */
    private static C5177q f36562z;

    /* renamed from: a */
    private C5241pf f36563a;

    /* renamed from: p */
    private NetworkStateReceiver f36578p;

    /* renamed from: q */
    private CountDownTimer f36579q;

    /* renamed from: t */
    private String f36582t;

    /* renamed from: u */
    private C5115lf f36583u;

    /* renamed from: w */
    private long f36585w;

    /* renamed from: b */
    private int f36564b = e.f36602f;

    /* renamed from: c */
    private InterfaceC3294A7 f36565c = C4957dc.m21521o0().mo20260k();

    /* renamed from: d */
    private final String f36566d = "appKey";

    /* renamed from: e */
    private final String f36567e = getClass().getSimpleName();

    /* renamed from: l */
    private boolean f36574l = false;

    /* renamed from: n */
    private boolean f36576n = false;

    /* renamed from: r */
    private List<InterfaceC5037hd> f36580r = new ArrayList();

    /* renamed from: s */
    private String f36581s = "";

    /* renamed from: y */
    private f f36587y = new a();

    /* renamed from: m */
    private Handler f36575m = IronSourceThreadManager.INSTANCE.getInitHandler();

    /* renamed from: f */
    private int f36568f = 1;

    /* renamed from: g */
    private int f36569g = 0;

    /* renamed from: h */
    private int f36570h = 62;

    /* renamed from: i */
    private int f36571i = 12;

    /* renamed from: j */
    private int f36572j = 5;

    /* renamed from: o */
    private AtomicBoolean f36577o = new AtomicBoolean(true);

    /* renamed from: k */
    private boolean f36573k = false;

    /* renamed from: v */
    private boolean f36584v = false;

    /* renamed from: x */
    private C5198na f36586x = new C5198na();

    /* renamed from: com.ironsource.mediationsdk.q$a */
    public class a extends f {
        public a() {
            super();
        }

        /* JADX WARN: Code restructure failed: missing block: B:65:0x02bc, code lost:
        
            if (r0.f36569g == r0.f36572j) goto L62;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 799
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C5177q.a.run():void");
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$b */
    public class b implements Runnable {

        /* renamed from: com.ironsource.mediationsdk.q$b$a */
        public class a extends CountDownTimer {
            public a(long j, long j2) {
                super(j, j2);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                C5177q c5177q = C5177q.this;
                if (c5177q.f36574l) {
                    return;
                }
                c5177q.f36574l = true;
                Iterator it = c5177q.f36580r.iterator();
                while (it.hasNext()) {
                    ((InterfaceC5037hd) it.next()).mo21576g("noInternetConnection");
                }
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No internet connection", 1);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                if (j <= 45000) {
                    C5177q c5177q = C5177q.this;
                    c5177q.f36584v = true;
                    Iterator it = c5177q.f36580r.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC5037hd) it.next()).mo21573a();
                    }
                }
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5177q.this.f36579q = new a(60000L, C1848C.DEFAULT_SEEK_FORWARD_INCREMENT_MS).start();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        static final /* synthetic */ int[] f36591a;

        static {
            int[] iArr = new int[d.values().length];
            f36591a = iArr;
            try {
                iArr[d.INIT_IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36591a[d.INIT_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36591a[d.INITIATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$d */
    public enum d {
        NOT_INIT,
        INIT_IN_PROGRESS,
        INIT_FAILED,
        INITIATED
    }

    /* renamed from: com.ironsource.mediationsdk.q$e */
    public static class e {

        /* renamed from: a */
        public static int f36597a = 0;

        /* renamed from: b */
        public static int f36598b = 1;

        /* renamed from: c */
        public static int f36599c = 2;

        /* renamed from: d */
        public static int f36600d = 3;

        /* renamed from: e */
        public static int f36601e = 4;

        /* renamed from: f */
        public static int f36602f = 5;
    }

    /* renamed from: com.ironsource.mediationsdk.q$f */
    public abstract class f implements Runnable {

        /* renamed from: b */
        String f36604b;

        /* renamed from: a */
        boolean f36603a = true;

        /* renamed from: c */
        protected C5176p.c f36605c = new a();

        /* renamed from: com.ironsource.mediationsdk.q$f$a */
        public class a implements C5176p.c {
            public a() {
            }

            @Override // com.ironsource.mediationsdk.C5176p.c
            /* renamed from: a */
            public void mo22937a(String str) {
                f fVar = f.this;
                fVar.f36603a = false;
                fVar.f36604b = str;
            }
        }

        public f() {
        }
    }

    private C5177q() {
    }

    /* renamed from: c */
    public static synchronized C5177q m22942c() {
        C5177q c5177q;
        synchronized (C5177q.class) {
            try {
                if (f36562z == null) {
                    f36562z = new C5177q();
                }
                c5177q = f36562z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5177q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m22947g() {
        return this.f36573k;
    }

    /* renamed from: a */
    public void m22967a(Context context, C5115lf c5115lf) {
        this.f36586x.m23145i(c5115lf.m22337g().m23566h());
        this.f36586x.m23139c(c5115lf.m22337g().m23562d());
        C3611S1 m21362b = c5115lf.m22334c().m21362b();
        this.f36586x.m23129a(m21362b.m19523a());
        this.f36586x.m23140d(m21362b.m19525c().m19375b());
        this.f36586x.m23137b(m21362b.m19533k().m18382b());
        this.f36586x.m23128a(Boolean.valueOf(IronSourceUtils.m23053c(context)));
        C4928c2 m19528f = c5115lf.m22334c().m21362b().m19528f();
        this.f36586x.m23134b(m19528f.m21270b());
        C4957dc.m21509f0().mo20170o().mo18079a(m19528f.m21271c());
    }

    /* renamed from: b */
    public int m22969b() {
        return this.f36564b;
    }

    /* renamed from: d */
    public synchronized boolean m22971d() {
        return this.f36584v;
    }

    /* renamed from: e */
    public void m22972e() {
        m22970b(d.INIT_FAILED);
    }

    /* renamed from: f */
    public synchronized void m22973f() {
        int m22938a = m22938a(m22966a());
        this.f36564b = m22938a;
        this.f36586x.m23138c(m22938a);
    }

    /* renamed from: b */
    public synchronized void m22970b(d dVar) {
        IronLog.INTERNAL.verbose("old status: " + m22966a() + ", new status: " + dVar + ")");
        C3750Ze.f30345a.m20359a(EnumC3732Ye.values()[dVar.ordinal()]);
    }

    /* renamed from: a */
    private static int m22938a(d dVar) {
        int i = c.f36591a[dVar.ordinal()];
        if (i == 1) {
            return e.f36600d;
        }
        if (i == 2) {
            return e.f36601e;
        }
        if (i != 3) {
            return e.f36597a;
        }
        return e.f36598b;
    }

    /* renamed from: a */
    public synchronized void m22968a(Context context, String str, String str2, IronSource.EnumC5137a... enumC5137aArr) {
        try {
            try {
                AtomicBoolean atomicBoolean = this.f36577o;
                if (atomicBoolean != null && atomicBoolean.compareAndSet(true, false)) {
                    m22970b(d.INIT_IN_PROGRESS);
                    this.f36581s = str2;
                    this.f36582t = str;
                    if (IronSourceUtils.m23069f(context)) {
                        this.f36575m.post(this.f36587y);
                    } else {
                        this.f36576n = true;
                        if (this.f36578p == null) {
                            this.f36578p = new NetworkStateReceiver(context, this);
                        }
                        context.registerReceiver(this.f36578p, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b());
                    }
                } else {
                    IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, this.f36567e + ": Multiple calls to init are not allowed", 2);
                }
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ironsource.InterfaceC3730Yc
    /* renamed from: a */
    public void mo20279a(boolean z) {
        if (this.f36576n && z) {
            CountDownTimer countDownTimer = this.f36579q;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f36576n = false;
            this.f36573k = true;
            C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29171M, IronSourceUtils.m23043b(false)));
            this.f36575m.post(this.f36587y);
        }
    }

    /* renamed from: a */
    public synchronized d m22966a() {
        return d.values()[C3750Ze.f30345a.m20358a().ordinal()];
    }
}
