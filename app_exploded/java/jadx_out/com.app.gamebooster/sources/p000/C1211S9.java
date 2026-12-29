package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.ironsource.C3629T1;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: S9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1211S9 implements InterfaceC10670dn0 {

    /* renamed from: k */
    public static final /* synthetic */ int f13701k = 0;

    /* renamed from: a */
    public final InterfaceC10833en0 f13702a;

    /* renamed from: b */
    public final InterfaceC11811kn0 f13703b;

    /* renamed from: c */
    public final long f13704c;

    /* renamed from: d */
    public final InterfaceC13254te0 f13705d;

    /* renamed from: e */
    public final Handler f13706e;

    /* renamed from: f */
    public final AtomicBoolean f13707f;

    /* renamed from: g */
    public final C1698Zd f13708g;

    /* renamed from: h */
    public Thread f13709h;

    /* renamed from: i */
    public RunnableC1146R9 f13710i;

    /* renamed from: j */
    public RunnableC1146R9 f13711j;

    /* renamed from: S9$a */
    public static final class a extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final a f13712i = new a();

        public a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.TRUE;
        }
    }

    /* renamed from: S9$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    static {
        new b(null);
    }

    public C1211S9(InterfaceC10833en0 interfaceC10833en0, InterfaceC11811kn0 interfaceC11811kn0, long j, long j2, long j3, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC10833en0, C3629T1.f29870h);
        AbstractC10379bz0.m10865q(interfaceC11811kn0, "logger");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "isAppInForeground");
        this.f13702a = interfaceC10833en0;
        this.f13703b = interfaceC11811kn0;
        this.f13704c = j2;
        this.f13705d = interfaceC13254te0;
        this.f13706e = new Handler(Looper.getMainLooper());
        this.f13707f = new AtomicBoolean(false);
        this.f13708g = new C1698Zd(j, j2, j3, 2000L, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new C1058Ps(6));
    }

    /* renamed from: a */
    public final void m6664a() {
        boolean z;
        InterfaceC6642ge interfaceC6642ge;
        RunnableC1146R9 runnableC1146R9 = this.f13711j;
        if (runnableC1146R9 == null) {
            return;
        }
        this.f13706e.post(runnableC1146R9);
        long uptimeMillis = SystemClock.uptimeMillis();
        Thread.sleep(this.f13704c);
        long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
        InterfaceC11811kn0 interfaceC11811kn0 = this.f13703b;
        try {
            z = ((Boolean) this.f13705d.invoke()).booleanValue();
        } catch (Throwable th) {
            ((C1338U9) interfaceC11811kn0).m7279a("AndroidLogAnrDetector: could not resolve app state (" + th.getMessage() + "), assuming foreground");
            z = true;
        }
        C1698Zd c1698Zd = this.f13708g;
        long j = c1698Zd.f19438b;
        AtomicLong atomicLong = c1698Zd.f19444h;
        AtomicLong atomicLong2 = c1698Zd.f19445i;
        AtomicLong atomicLong3 = c1698Zd.f19443g;
        if (c1698Zd.f19446j.getAndSet(false)) {
            try {
                atomicLong3.set(SystemClock.uptimeMillis());
            } catch (Throwable unused) {
            }
            atomicLong.set(0L);
            atomicLong2.set(0L);
            interfaceC6642ge = C6577fe.f45086a;
        } else {
            long uptimeMillis3 = SystemClock.uptimeMillis() - atomicLong3.get();
            long j2 = c1698Zd.f19440d;
            long j3 = c1698Zd.f19437a;
            long j4 = c1698Zd.f19439c;
            if (!z) {
                j3 = j4;
            }
            int i = AbstractC1768ae.f20196a[(uptimeMillis2 - j > j2 ? EnumC1445Vo.FROZEN_PROCESS : uptimeMillis3 <= j3 ? EnumC1445Vo.RESPONSIVE : z ? EnumC1445Vo.FOREGROUND_ANR : EnumC1445Vo.BACKGROUND_WARNING).ordinal()];
            if (i == 1) {
                atomicLong3.set(SystemClock.uptimeMillis());
                interfaceC6642ge = new C6510ee(uptimeMillis2, j);
            } else if (i == 2) {
                atomicLong.set(0L);
                atomicLong2.set(0L);
                interfaceC6642ge = C6577fe.f45086a;
            } else if (i == 3) {
                interfaceC6642ge = c1698Zd.m9017a(uptimeMillis3, atomicLong, true);
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC6642ge = c1698Zd.m9017a(uptimeMillis3, atomicLong2, false);
            }
        }
        if (interfaceC6642ge instanceof C6577fe) {
            return;
        }
        if (interfaceC6642ge instanceof C6510ee) {
            StringBuilder sb = new StringBuilder("AndroidLogAnrDetector: watchdog overslept ");
            C6510ee c6510ee = (C6510ee) interfaceC6642ge;
            sb.append(c6510ee.f44274a);
            sb.append("ms (expected ");
            ((C1338U9) interfaceC11811kn0).m7279a(GD0.m2527i(c6510ee.f44275b, "ms); process was frozen, not blocked", sb));
            return;
        }
        if (interfaceC6642ge instanceof C2031ce) {
            StringBuilder sb2 = new StringBuilder("AndroidLogAnrDetector: block still ongoing (");
            C2031ce c2031ce = (C2031ce) interfaceC6642ge;
            sb2.append(c2031ce.f22654a);
            sb2.append("ms), already reported ");
            ((C1338U9) interfaceC11811kn0).m7279a(GD0.m2527i(c2031ce.f22655b, "ms ago", sb2));
            return;
        }
        boolean z2 = interfaceC6642ge instanceof C6446de;
        InterfaceC10833en0 interfaceC10833en0 = this.f13702a;
        if (!z2) {
            if (interfaceC6642ge instanceof C1965be) {
                C1965be c1965be = (C1965be) interfaceC6642ge;
                C1338U9 c1338u9 = (C1338U9) interfaceC11811kn0;
                c1338u9.m7281c(GD0.m2527i(c1965be.f21900a, "ms while backgrounded — warning, not ANR", new StringBuilder("AndroidLogAnrDetector: main thread blocked ")));
                long j5 = c1965be.f21900a;
                try {
                    Thread thread = Looper.getMainLooper().getThread();
                    AbstractC10379bz0.m10864p(thread, "getThread(...)");
                    StackTraceElement[] stackTrace = thread.getStackTrace();
                    AbstractC10379bz0.m10862n(stackTrace);
                    if (R81.m6212J(stackTrace)) {
                        String name = thread.getName();
                        AbstractC10379bz0.m10864p(name, "getName(...)");
                        C6553fH m1101n = C90.m1101n(name, stackTrace, j5);
                        LR0 lr0 = (LR0) interfaceC10833en0;
                        lr0.getClass();
                        lr0.m4342a(m1101n, EnumC11756kS0.WARN, false);
                        ((C1338U9) interfaceC11811kn0).m7281c("AndroidLogAnrDetector: background block warning recorded");
                    } else {
                        ((C1338U9) interfaceC11811kn0).m7279a("AndroidLogAnrDetector: background block not OneSignal-related, skipping");
                    }
                    return;
                } catch (Throwable th2) {
                    c1338u9.m7280b("AndroidLogAnrDetector: failed to record background block: " + th2.getMessage());
                    return;
                }
            }
            return;
        }
        C6446de c6446de = (C6446de) interfaceC6642ge;
        C1338U9 c1338u92 = (C1338U9) interfaceC11811kn0;
        c1338u92.m7281c(GD0.m2527i(c6446de.f43493a, "ms (foreground)", new StringBuilder("AndroidLogAnrDetector: ANR detected! Main thread unresponsive for ")));
        long j6 = c6446de.f43493a;
        try {
            Thread thread2 = Looper.getMainLooper().getThread();
            AbstractC10379bz0.m10864p(thread2, "getThread(...)");
            StackTraceElement[] stackTrace2 = thread2.getStackTrace();
            AbstractC10379bz0.m10862n(stackTrace2);
            if (R81.m6212J(stackTrace2)) {
                String name2 = thread2.getName();
                AbstractC10379bz0.m10864p(name2, "getName(...)");
                String str = "Application Not Responding: Main thread blocked for " + j6 + "ms";
                C6553fH c6553fH = new C6553fH(name2, "ApplicationNotRespondingException", str, C90.m1056H("ApplicationNotRespondingException", str, stackTrace2));
                LR0 lr02 = (LR0) interfaceC10833en0;
                lr02.getClass();
                lr02.m4342a(c6553fH, EnumC11756kS0.FATAL, true);
                ((C1338U9) interfaceC11811kn0).m7281c("AndroidLogAnrDetector: ANR report saved");
            } else {
                ((C1338U9) interfaceC11811kn0).m7279a("AndroidLogAnrDetector: ANR not OneSignal-related, skipping report");
            }
        } catch (Throwable th3) {
            c1338u92.m7280b("AndroidLogAnrDetector: failed to report ANR: " + th3.getMessage());
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [R9] */
    /* JADX WARN: Type inference failed for: r0v5, types: [R9] */
    /* renamed from: b */
    public final void m6665b() {
        boolean andSet = this.f13707f.getAndSet(true);
        InterfaceC11811kn0 interfaceC11811kn0 = this.f13703b;
        if (andSet) {
            ((C1338U9) interfaceC11811kn0).m7282d("AndroidLogAnrDetector: already monitoring, skipping start");
            return;
        }
        C1698Zd c1698Zd = this.f13708g;
        c1698Zd.f19446j.set(false);
        c1698Zd.f19443g.set(SystemClock.uptimeMillis());
        final int i = 0;
        this.f13711j = new Runnable(this) { // from class: R9

            /* renamed from: b */
            public final /* synthetic */ C1211S9 f12917b;

            {
                this.f12917b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                C1211S9 c1211s9 = this.f12917b;
                switch (i2) {
                    case 0:
                        int i3 = C1211S9.f13701k;
                        AbstractC10379bz0.m10865q(c1211s9, "this$0");
                        C1698Zd c1698Zd2 = c1211s9.f13708g;
                        c1698Zd2.f19446j.set(true);
                        try {
                            AtomicLong atomicLong = c1698Zd2.f19443g;
                            ((C1058Ps) c1698Zd2.f19442f).getClass();
                            atomicLong.set(SystemClock.uptimeMillis());
                            break;
                        } catch (Throwable unused) {
                            return;
                        }
                    default:
                        int i4 = C1211S9.f13701k;
                        while (c1211s9.f13707f.get()) {
                            try {
                                try {
                                    c1211s9.m6664a();
                                } catch (Throwable unused2) {
                                }
                            } catch (InterruptedException unused3) {
                            } catch (Throwable unused4) {
                                ((C1338U9) c1211s9.f13703b).m7280b("AndroidLogAnrDetector: error in watchdog");
                            }
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.f13710i = new Runnable(this) { // from class: R9

            /* renamed from: b */
            public final /* synthetic */ C1211S9 f12917b;

            {
                this.f12917b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i22 = i2;
                C1211S9 c1211s9 = this.f12917b;
                switch (i22) {
                    case 0:
                        int i3 = C1211S9.f13701k;
                        AbstractC10379bz0.m10865q(c1211s9, "this$0");
                        C1698Zd c1698Zd2 = c1211s9.f13708g;
                        c1698Zd2.f19446j.set(true);
                        try {
                            AtomicLong atomicLong = c1698Zd2.f19443g;
                            ((C1058Ps) c1698Zd2.f19442f).getClass();
                            atomicLong.set(SystemClock.uptimeMillis());
                            break;
                        } catch (Throwable unused) {
                            return;
                        }
                    default:
                        int i4 = C1211S9.f13701k;
                        while (c1211s9.f13707f.get()) {
                            try {
                                try {
                                    c1211s9.m6664a();
                                } catch (Throwable unused2) {
                                }
                            } catch (InterruptedException unused3) {
                            } catch (Throwable unused4) {
                                ((C1338U9) c1211s9.f13703b).m7280b("AndroidLogAnrDetector: error in watchdog");
                            }
                        }
                        break;
                }
            }
        };
        Thread thread = new Thread(this.f13710i, "OneSignal-Log-ANR-Watchdog");
        thread.setDaemon(true);
        thread.start();
        this.f13709h = thread;
        ((C1338U9) interfaceC11811kn0).m7281c("AndroidLogAnrDetector: ANR detection started");
    }

    /* renamed from: c */
    public final void m6666c() {
        boolean andSet = this.f13707f.getAndSet(false);
        InterfaceC11811kn0 interfaceC11811kn0 = this.f13703b;
        if (!andSet) {
            ((C1338U9) interfaceC11811kn0).m7282d("AndroidLogAnrDetector: not monitoring, skipping stop");
            return;
        }
        Thread thread = this.f13709h;
        if (thread != null) {
            thread.interrupt();
        }
        this.f13709h = null;
        this.f13710i = null;
        RunnableC1146R9 runnableC1146R9 = this.f13711j;
        if (runnableC1146R9 != null) {
            this.f13706e.removeCallbacks(runnableC1146R9);
        }
        this.f13711j = null;
        ((C1338U9) interfaceC11811kn0).m7281c("AndroidLogAnrDetector: ANR detection stopped");
    }

    public /* synthetic */ C1211S9(InterfaceC10833en0 interfaceC10833en0, InterfaceC11811kn0 interfaceC11811kn0, long j, long j2, long j3, InterfaceC13254te0 interfaceC13254te0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC10833en0, interfaceC11811kn0, (i & 4) != 0 ? 5000L : j, (i & 8) != 0 ? 2000L : j2, (i & 16) != 0 ? 10000L : j3, (i & 32) != 0 ? a.f13712i : interfaceC13254te0);
    }
}
