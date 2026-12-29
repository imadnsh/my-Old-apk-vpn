package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import com.ironsource.InterfaceC3697Wf;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.environment.thread.IronSourceThreadManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C10319bf0;
import p000.C1691ZX;
import p000.InterfaceC13254te0;
import p000.QI1;
import p000.Ti2;

/* renamed from: com.ironsource.Vf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3679Vf implements InterfaceC3697Wf {

    /* renamed from: d */
    public static final a f30077d = new a(null);

    /* renamed from: e */
    private static InterfaceC3733Yf f30078e = new C4913b6(IronSourceThreadManager.INSTANCE.getLevelPlayThread());

    /* renamed from: a */
    private final InterfaceC3733Yf f30079a;

    /* renamed from: b */
    private final InterfaceC5410wg f30080b;

    /* renamed from: c */
    private final InterfaceC5410wg f30081c;

    /* renamed from: com.ironsource.Vf$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final InterfaceC3733Yf m19994a() {
            return C3679Vf.f30078e;
        }

        private a() {
        }

        /* renamed from: a */
        public final void m19995a(InterfaceC3733Yf interfaceC3733Yf) {
            AbstractC10379bz0.m10865q(interfaceC3733Yf, "<set-?>");
            C3679Vf.f30078e = interfaceC3733Yf;
        }
    }

    /* renamed from: com.ironsource.Vf$b */
    public /* synthetic */ class b extends C10319bf0 implements InterfaceC13254te0 {
        public b(Object obj) {
            super(0, 0, AbstractRunnableC4983a.class, obj, "run", "run()V");
        }

        /* renamed from: a */
        public final void m19996a() {
            ((AbstractRunnableC4983a) this.receiver).run();
        }

        @Override // p000.InterfaceC13254te0
        public /* bridge */ /* synthetic */ Object invoke() {
            m19996a();
            return Ti2.f14964a;
        }
    }

    public C3679Vf() {
        this(null, null, null, 7, null);
    }

    public C3679Vf(InterfaceC3733Yf interfaceC3733Yf, InterfaceC5410wg interfaceC5410wg, InterfaceC5410wg interfaceC5410wg2) {
        AbstractC10379bz0.m10865q(interfaceC3733Yf, "engine");
        AbstractC10379bz0.m10865q(interfaceC5410wg, "levelPlayDispatcher");
        AbstractC10379bz0.m10865q(interfaceC5410wg2, "mainDispatcher");
        this.f30079a = interfaceC3733Yf;
        this.f30080b = interfaceC5410wg;
        this.f30081c = interfaceC5410wg2;
    }

    @Override // com.ironsource.InterfaceC3697Wf
    /* renamed from: b */
    public InterfaceC3697Wf.a mo19993b(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "task");
        return m19987a(runnable, j, this.f30080b);
    }

    @Override // com.ironsource.InterfaceC3697Wf
    /* renamed from: a */
    public InterfaceC3697Wf.a mo19992a(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "task");
        return m19987a(runnable, j, this.f30081c);
    }

    /* renamed from: a */
    private final InterfaceC3697Wf.a m19987a(Runnable runnable, long j, InterfaceC5410wg interfaceC5410wg) {
        return new InterfaceC3697Wf.a(this.f30079a.mo20291a(C1691ZX.m9000f(j), new QI1(26, interfaceC5410wg, AbstractRunnableC4983a.f35023a.m21695a(runnable))));
    }

    public /* synthetic */ C3679Vf(InterfaceC3733Yf interfaceC3733Yf, InterfaceC5410wg interfaceC5410wg, InterfaceC5410wg interfaceC5410wg2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? f30078e : interfaceC3733Yf, (i & 2) != 0 ? C5429xg.m24693a(IronSourceThreadManager.INSTANCE.getLevelPlayThread()) : interfaceC5410wg, (i & 4) != 0 ? C5429xg.m24692a(new Handler(Looper.getMainLooper())) : interfaceC5410wg2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19990a(InterfaceC5410wg interfaceC5410wg, AbstractRunnableC4983a abstractRunnableC4983a) {
        interfaceC5410wg.mo24619a(new b(abstractRunnableC4983a));
    }
}
