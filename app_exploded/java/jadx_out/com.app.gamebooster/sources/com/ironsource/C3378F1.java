package com.ironsource;

import android.os.Build;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.analytics.events.CrashEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0492HP;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.AbstractC9327Mm1;
import p000.C10319bf0;
import p000.InterfaceC13254te0;
import p000.RunnableC1614YN;
import p000.Ti2;

/* renamed from: com.ironsource.F1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3378F1 implements InterfaceC5456z7 {

    /* renamed from: k */
    private static final e f28372k = new e(null);

    /* renamed from: l */
    @Deprecated
    public static final long f28373l = -1;

    /* renamed from: m */
    @Deprecated
    public static final long f28374m = 3600000;

    /* renamed from: n */
    @Deprecated
    public static final long f28375n = 3600000;

    /* renamed from: o */
    @Deprecated
    public static final String f28376o = "self";

    /* renamed from: p */
    @Deprecated
    public static final String f28377p = "unknown";

    /* renamed from: a */
    private final InterfaceC3564P7 f28378a;

    /* renamed from: b */
    private final Function1 f28379b;

    /* renamed from: c */
    private final Function1 f28380c;

    /* renamed from: d */
    private final InterfaceC3414H1 f28381d;

    /* renamed from: e */
    private final InterfaceC3522N1 f28382e;

    /* renamed from: f */
    private final InterfaceC13254te0 f28383f;

    /* renamed from: g */
    private final InterfaceC13254te0 f28384g;

    /* renamed from: h */
    private final InterfaceC13254te0 f28385h;

    /* renamed from: i */
    private final Function1 f28386i;

    /* renamed from: j */
    private final AtomicBoolean f28387j;

    /* renamed from: com.ironsource.F1$a */
    public /* synthetic */ class a extends C10319bf0 implements Function1 {
        public a(Object obj) {
            super(1, 0, C3396G1.class, obj, CrashEvent.f40716e, "report(Lcom/ironsource/services/anr/AnrReport;)V");
        }

        /* renamed from: a */
        public final void m18285a(C3468K1 c3468k1) {
            AbstractC10379bz0.m10865q(c3468k1, "p0");
            ((C3396G1) this.receiver).m18410a(c3468k1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m18285a((C3468K1) obj);
            return Ti2.f14964a;
        }
    }

    /* renamed from: com.ironsource.F1$b */
    public /* synthetic */ class b extends C10319bf0 implements Function1 {
        public b(Object obj) {
            super(1, 0, C3396G1.class, obj, "reportScan", "reportScan(Lcom/ironsource/services/anr/AnrScanSummary;)V");
        }

        /* renamed from: a */
        public final void m18286a(C3486L1 c3486l1) {
            AbstractC10379bz0.m10865q(c3486l1, "p0");
            ((C3396G1) this.receiver).m18411a(c3486l1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m18286a((C3486L1) obj);
            return Ti2.f14964a;
        }
    }

    /* renamed from: com.ironsource.F1$c */
    public /* synthetic */ class c extends C10319bf0 implements InterfaceC13254te0 {

        /* renamed from: a */
        public static final c f28388a = new c();

        public c() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* renamed from: com.ironsource.F1$d */
    public /* synthetic */ class d extends C10319bf0 implements InterfaceC13254te0 {
        public d(Object obj) {
            super(0, 0, C3516Md.class, obj, "read", "read()Lcom/ironsource/services/anr/AnrProcessIdentity;");
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3450J1 invoke() {
            return ((C3516Md) this.receiver).m19058b();
        }
    }

    /* renamed from: com.ironsource.F1$e */
    public static final class e {
        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private e() {
        }
    }

    /* renamed from: com.ironsource.F1$f */
    public static final class f<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return AbstractC0492HP.m3133q(Long.valueOf(((C3432I1) t).m18579m()), Long.valueOf(((C3432I1) t2).m18579m()));
        }
    }

    public C3378F1() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final boolean m18279a() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @Override // com.ironsource.InterfaceC5456z7
    public void start() {
        if (this.f28378a.mo18072N() && ((Boolean) this.f28384g.invoke()).booleanValue()) {
            C3450J1 c3450j1 = (C3450J1) this.f28385h.invoke();
            if (c3450j1.m18664d()) {
                if (this.f28387j.compareAndSet(false, true)) {
                    this.f28386i.invoke(new RunnableC1614YN(6, this, c3450j1));
                }
            } else {
                IronLog.INTERNAL.verbose("anr reporter: skipping process " + c3450j1.m18663c());
            }
        }
    }

    public C3378F1(InterfaceC3564P7 interfaceC3564P7, Function1 function1, Function1 function12, InterfaceC3414H1 interfaceC3414H1, InterfaceC3522N1 interfaceC3522N1, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02, InterfaceC13254te0 interfaceC13254te03, Function1 function13) {
        AbstractC10379bz0.m10865q(interfaceC3564P7, "epService");
        AbstractC10379bz0.m10865q(function1, "reportAnr");
        AbstractC10379bz0.m10865q(function12, "reportScan");
        AbstractC10379bz0.m10865q(interfaceC3414H1, "exitInfoSource");
        AbstractC10379bz0.m10865q(interfaceC3522N1, "watermarkStore");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "currentTimeMillis");
        AbstractC10379bz0.m10865q(interfaceC13254te02, "isExitInfoSupported");
        AbstractC10379bz0.m10865q(interfaceC13254te03, "processIdentity");
        AbstractC10379bz0.m10865q(function13, "runInBackground");
        this.f28378a = interfaceC3564P7;
        this.f28379b = function1;
        this.f28380c = function12;
        this.f28381d = interfaceC3414H1;
        this.f28382e = interfaceC3522N1;
        this.f28383f = interfaceC13254te0;
        this.f28384g = interfaceC13254te02;
        this.f28385h = interfaceC13254te03;
        this.f28386i = function13;
        this.f28387j = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final Ti2 m18276a(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "it");
        IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m18278a(C3378F1 c3378f1, C3450J1 c3450j1) {
        c3378f1.m18284a(c3450j1.m18663c());
    }

    /* renamed from: a */
    public final void m18284a(String str) {
        C3432I1 c3432i1;
        AbstractC10379bz0.m10865q(str, "ownProcessName");
        long longValue = ((Number) this.f28383f.invoke()).longValue();
        long mo18653a = this.f28382e.mo18653a();
        if (mo18653a == -1) {
            this.f28382e.mo18654a(longValue);
            IronLog.INTERNAL.verbose("anr reporter: watermark initialised, skipping backfill");
            return;
        }
        if (mo18653a > longValue + 3600000) {
            this.f28382e.mo18654a(longValue);
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder m4815v = AbstractC9327Mm1.m4815v(mo18653a, "anr reporter: watermark ", " ahead of ");
            m4815v.append(longValue);
            m4815v.append(", reset");
            ironLog.verbose(m4815v.toString());
            return;
        }
        List<C3432I1> mo18502a = this.f28381d.mo18502a();
        if (mo18502a.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : mo18502a) {
            if (((C3432I1) obj).m18579m() > mo18653a) {
                arrayList.add(obj);
            }
        }
        List<C3432I1> m34819o1 = AbstractC8207tz.m34819o1(new f(), arrayList);
        if (m34819o1.isEmpty()) {
            return;
        }
        this.f28382e.mo18654a(((C3432I1) AbstractC8207tz.m34804Z0(m34819o1)).m18579m());
        int mo18095q = this.f28378a.mo18095q();
        long mo18085g = this.f28378a.mo18085g() * 3600000;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (C3432I1 c3432i12 : m34819o1) {
            if (m18280a(c3432i12, longValue, mo18085g)) {
                if (c3432i12.m18580n()) {
                    i2++;
                    i5++;
                } else {
                    i6++;
                }
            } else {
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) c3432i12.m18577k().invoke();
                if (c3432i12.m18580n()) {
                    c3432i1 = c3432i12;
                } else {
                    c3432i1 = c3432i12;
                    if (stackTraceElementArr.length == 0) {
                    }
                }
                i2++;
                if (stackTraceElementArr.length == 0) {
                    i3++;
                } else {
                    C3499Le c3499Le = C3499Le.f28895a;
                    long j = longValue;
                    int m18970b = c3499Le.m18970b(stackTraceElementArr);
                    if (m18970b == -1) {
                        i4++;
                    } else if (i < mo18095q) {
                        int i7 = i + 1;
                        this.f28379b.invoke(new C3468K1(c3499Le.m18969a(stackTraceElementArr, m18970b), c3499Le.m18968a(stackTraceElementArr), stackTraceElementArr.length, m18970b, c3499Le.m18967a(stackTraceElementArr[m18970b]), c3432i1.m18575i(), c3432i1.m18579m(), j - c3432i1.m18579m(), c3432i1.m18574h(), c3432i1.m18578l(), m18277a(c3432i1.m18576j(), str), i7));
                        i = i7;
                    }
                    longValue = j;
                }
            }
        }
        if (i2 == 0) {
            return;
        }
        this.f28380c.invoke(new C3486L1(i2, i3, i4, i5, i6, i));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C3378F1(com.ironsource.InterfaceC3564P7 r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5, com.ironsource.InterfaceC3414H1 r6, com.ironsource.InterfaceC3522N1 r7, p000.InterfaceC13254te0 r8, p000.InterfaceC13254te0 r9, p000.InterfaceC13254te0 r10, kotlin.jvm.functions.Function1 r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r2 = this;
            r13 = r12 & 1
            if (r13 == 0) goto Le
            com.ironsource.dc$a r3 = com.ironsource.C4957dc.f34873x
            com.ironsource.Y7 r3 = r3.m21537d()
            com.ironsource.P7 r3 = r3.mo20259h()
        Le:
            r13 = r12 & 2
            r0 = 0
            r1 = 1
            if (r13 == 0) goto L1e
            com.ironsource.F1$a r4 = new com.ironsource.F1$a
            com.ironsource.G1 r13 = new com.ironsource.G1
            r13.<init>(r0, r1, r0)
            r4.<init>(r13)
        L1e:
            r13 = r12 & 4
            if (r13 == 0) goto L2c
            com.ironsource.F1$b r5 = new com.ironsource.F1$b
            com.ironsource.G1 r13 = new com.ironsource.G1
            r13.<init>(r0, r1, r0)
            r5.<init>(r13)
        L2c:
            r13 = r12 & 8
            if (r13 == 0) goto L32
            com.ironsource.Ld r6 = com.ironsource.C3498Ld.f28892a
        L32:
            r13 = r12 & 16
            if (r13 == 0) goto L38
            com.ironsource.If r7 = com.ironsource.C3446If.f28623a
        L38:
            r13 = r12 & 32
            if (r13 == 0) goto L3e
            com.ironsource.F1$c r8 = com.ironsource.C3378F1.c.f28388a
        L3e:
            r13 = r12 & 64
            if (r13 == 0) goto L49
            y2 r9 = new y2
            r13 = 26
            r9.<init>(r13)
        L49:
            r13 = r12 & 128(0x80, float:1.794E-43)
            if (r13 == 0) goto L54
            com.ironsource.F1$d r10 = new com.ironsource.F1$d
            com.ironsource.Md r13 = com.ironsource.C3516Md.f28990a
            r10.<init>(r13)
        L54:
            r12 = r12 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L5f
            Eb r11 = new Eb
            r12 = 24
            r11.<init>(r12)
        L5f:
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3378F1.<init>(com.ironsource.P7, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.ironsource.H1, com.ironsource.N1, te0, te0, te0, kotlin.jvm.functions.Function1, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* renamed from: a */
    private final boolean m18280a(C3432I1 c3432i1, long j, long j2) {
        return j - c3432i1.m18579m() > j2;
    }

    /* renamed from: a */
    private final String m18277a(String str, String str2) {
        if (str.length() == 0) {
            return "unknown";
        }
        if (str.equals(str2)) {
            return f28376o;
        }
        return AbstractC13814x12.m35632z0(str, ':') ? AbstractC13814x12.m35618d1(':', str, str) : str;
    }
}
