package com.ironsource;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C12400oN0;
import p000.RunnableC13277tl2;
import p000.RunnableC13440ul2;
import p000.RunnableC1397V5;
import p000.Ti2;

@InterfaceC3460Jb
/* renamed from: com.ironsource.Va */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3674Va implements InterfaceC3602Ra {

    /* renamed from: a */
    private final C5413x0 f30050a;

    /* renamed from: b */
    private final C5191n3 f30051b;

    /* renamed from: c */
    private final long f30052c;

    /* renamed from: d */
    private final long f30053d;

    /* renamed from: e */
    private InterfaceC3620Sa f30054e;

    /* renamed from: f */
    private final InterfaceC4967e3 f30055f;

    /* renamed from: g */
    private final InterfaceC3697Wf f30056g;

    /* renamed from: h */
    private final InterfaceC3363E4 f30057h;

    /* renamed from: i */
    private final boolean f30058i;

    /* renamed from: j */
    private InterfaceC3628T0 f30059j;

    /* renamed from: k */
    private InterfaceC3413H0 f30060k;

    /* renamed from: l */
    private InterfaceC4989f3 f30061l;

    /* renamed from: m */
    private InterfaceC4975eb f30062m;

    /* renamed from: com.ironsource.Va$a */
    public static final class a implements InterfaceC4989f3 {
        public a() {
        }

        /* renamed from: a */
        public void m19958a() {
            C3674Va.this.m19953m().onAdLeftApplication();
        }

        /* renamed from: b */
        public void m19959b() {
            C3674Va.this.m19953m().mo19397k();
        }

        /* renamed from: c */
        public void m19960c() {
            C3674Va.this.m19953m().mo19395i();
        }

        @Override // com.ironsource.InterfaceC3592R0
        /* renamed from: e */
        public void mo19316e() {
            C3674Va.this.m19953m().onAdClicked();
        }

        @Override // com.ironsource.InterfaceC4989f3
        /* renamed from: g */
        public /* bridge */ /* synthetic */ Ti2 mo19393g() {
            m19958a();
            return Ti2.f14964a;
        }

        @Override // com.ironsource.InterfaceC4989f3
        /* renamed from: h */
        public /* bridge */ /* synthetic */ Ti2 mo19394h() {
            m19960c();
            return Ti2.f14964a;
        }

        @Override // com.ironsource.InterfaceC4989f3
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Ti2 mo19396j() {
            m19959b();
            return Ti2.f14964a;
        }
    }

    /* renamed from: com.ironsource.Va$b */
    public static final class b implements InterfaceC3628T0 {
        public b() {
        }

        @Override // com.ironsource.InterfaceC3628T0
        /* renamed from: a */
        public void mo19652a(C3323C0 c3323c0) {
            AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
            C3674Va.this.m19952l().mo19652a(c3323c0);
        }

        @Override // com.ironsource.InterfaceC3628T0
        /* renamed from: b */
        public void mo19654b(IronSourceError ironSourceError) {
            C3674Va.this.m19952l().mo19654b(ironSourceError);
        }
    }

    /* renamed from: com.ironsource.Va$c */
    public static final class c implements InterfaceC3413H0 {
        public c() {
        }

        @Override // com.ironsource.InterfaceC3413H0
        /* renamed from: a */
        public void mo18500a(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            C3674Va.this.m19953m().onAdDisplayed(c12400oN0);
        }

        @Override // com.ironsource.InterfaceC3413H0
        /* renamed from: c */
        public void mo18501c(IronSourceError ironSourceError) {
            C3674Va.this.m19953m().mo19391e(ironSourceError);
        }
    }

    /* renamed from: com.ironsource.Va$d */
    public static final class d implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ C4929c3 f30067b;

        /* renamed from: c */
        final /* synthetic */ AbstractC5397w3 f30068c;

        /* renamed from: d */
        final /* synthetic */ Long f30069d;

        public d(C4929c3 c4929c3, AbstractC5397w3 abstractC5397w3, Long l) {
            this.f30067b = c4929c3;
            this.f30068c = abstractC5397w3;
            this.f30069d = l;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m19961a(C3674Va c3674Va, C4929c3 c4929c3, AbstractC5397w3 abstractC5397w3) {
            C3674Va.m19929a(c3674Va, c4929c3, abstractC5397w3, false, 4, (Object) null);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (C3674Va.this.m19950j().getViewTreeObserver().isAlive()) {
                C3674Va.this.m19950j().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            if (C3698Wg.m20149a(C3674Va.this.m19950j(), new Rect())) {
                C3674Va.this.m19935a().m18872a(new RunnableC13277tl2(C3674Va.this, this.f30067b, this.f30068c, 1));
            } else {
                C3674Va.this.m19935a().m18872a(new RunnableC13440ul2(C3674Va.this, this.f30067b, this.f30069d, 1));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m19962a(C3674Va c3674Va, C4929c3 c4929c3, Long l) {
            c3674Va.m19941a((InterfaceC4975eb) new C3728Ya(c3674Va, c4929c3, l));
        }
    }

    public C3674Va(C5413x0 c5413x0, C5191n3 c5191n3, long j, long j2, InterfaceC3620Sa interfaceC3620Sa, InterfaceC4967e3 interfaceC4967e3, InterfaceC3697Wf interfaceC3697Wf, InterfaceC3363E4 interfaceC3363E4, boolean z) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c5191n3, "bannerContainer");
        AbstractC10379bz0.m10865q(interfaceC3620Sa, "strategyListener");
        AbstractC10379bz0.m10865q(interfaceC4967e3, "bannerAdUnitFactory");
        AbstractC10379bz0.m10865q(interfaceC3697Wf, "taskScheduler");
        AbstractC10379bz0.m10865q(interfaceC3363E4, "timeProvider");
        this.f30050a = c5413x0;
        this.f30051b = c5191n3;
        this.f30052c = j;
        this.f30053d = j2;
        this.f30054e = interfaceC3620Sa;
        this.f30055f = interfaceC4967e3;
        this.f30056g = interfaceC3697Wf;
        this.f30057h = interfaceC3363E4;
        this.f30058i = z;
        this.f30059j = new b();
        this.f30060k = new c();
        this.f30061l = new a();
        this.f30062m = new C3692Wa(this, false, 2, null);
    }

    /* renamed from: a */
    public final C5413x0 m19935a() {
        return this.f30050a;
    }

    /* renamed from: e */
    public final InterfaceC4989f3 m19946e() {
        return this.f30061l;
    }

    @Override // com.ironsource.InterfaceC3602Ra
    /* renamed from: f */
    public void mo19492f() {
        this.f30062m.mo20080f();
    }

    /* renamed from: g */
    public final InterfaceC3628T0 m19947g() {
        return this.f30059j;
    }

    /* renamed from: h */
    public final InterfaceC3413H0 m19948h() {
        return this.f30060k;
    }

    /* renamed from: i */
    public final InterfaceC4967e3 m19949i() {
        return this.f30055f;
    }

    /* renamed from: j */
    public final C5191n3 m19950j() {
        return this.f30051b;
    }

    /* renamed from: k */
    public final long m19951k() {
        return this.f30052c;
    }

    /* renamed from: l */
    public final InterfaceC4975eb m19952l() {
        return this.f30062m;
    }

    /* renamed from: m */
    public final InterfaceC3620Sa m19953m() {
        return this.f30054e;
    }

    /* renamed from: n */
    public final InterfaceC3697Wf m19954n() {
        return this.f30056g;
    }

    /* renamed from: o */
    public final InterfaceC3363E4 m19955o() {
        return this.f30057h;
    }

    /* renamed from: p */
    public final long m19956p() {
        return this.f30053d;
    }

    /* renamed from: q */
    public final void m19957q() {
        this.f30050a.m24638f().m19313h().m18478h("Banner view is not visible");
    }

    /* renamed from: a */
    public final void m19938a(InterfaceC3628T0 interfaceC3628T0) {
        AbstractC10379bz0.m10865q(interfaceC3628T0, "<set-?>");
        this.f30059j = interfaceC3628T0;
    }

    /* renamed from: b */
    public final void m19945b(InterfaceC3620Sa interfaceC3620Sa) {
        AbstractC10379bz0.m10865q(interfaceC3620Sa, "<set-?>");
        this.f30054e = interfaceC3620Sa;
    }

    @Override // com.ironsource.InterfaceC3602Ra
    /* renamed from: c */
    public void mo19490c() {
        this.f30062m.mo20078c();
    }

    @Override // com.ironsource.InterfaceC3602Ra
    /* renamed from: d */
    public void mo19491d() {
        this.f30062m.mo20079d();
    }

    /* renamed from: a */
    public final void m19937a(InterfaceC3413H0 interfaceC3413H0) {
        AbstractC10379bz0.m10865q(interfaceC3413H0, "<set-?>");
        this.f30060k = interfaceC3413H0;
    }

    @Override // com.ironsource.InterfaceC3602Ra
    /* renamed from: b */
    public void mo19489b() {
        this.f30062m.mo20077b();
    }

    /* renamed from: a */
    public final void m19942a(InterfaceC4989f3 interfaceC4989f3) {
        AbstractC10379bz0.m10865q(interfaceC4989f3, "<set-?>");
        this.f30061l = interfaceC4989f3;
    }

    /* renamed from: a */
    public final void m19941a(InterfaceC4975eb interfaceC4975eb) {
        AbstractC10379bz0.m10865q(interfaceC4975eb, "<set-?>");
        this.f30062m = interfaceC4975eb;
    }

    /* renamed from: a */
    public final void m19944a(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f30050a.m24638f().m19313h().m18476f("Banner Reload Strategy - ".concat(str));
    }

    /* renamed from: a */
    public final void m19936a(C3323C0 c3323c0, C4929c3 c4929c3, C4929c3 c4929c32, AbstractC5397w3 abstractC5397w3, boolean z, Long l) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        AbstractC10379bz0.m10865q(c4929c3, "currentAdUnit");
        AbstractC10379bz0.m10865q(abstractC5397w3, "reloadReason");
        c4929c3.m21289a(this.f30051b.getViewBinder(), this.f30060k);
        C12400oN0 m17872c = c3323c0.m17872c();
        if (m17872c != null) {
            this.f30054e.onAdLoaded(m17872c);
        } else {
            IronLog.INTERNAL.error(C5413x0.m24624a(this.f30050a, "adInfo is null in handleLoadSuccess", (String) null, 2, (Object) null));
        }
        if (c4929c32 != null) {
            c4929c32.m24711a(false);
        }
        if (z) {
            this.f30062m = new C3765ab(this, c4929c3);
        } else {
            m19939a(c4929c3, abstractC5397w3, l);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C3674Va(com.ironsource.C5413x0 r15, com.ironsource.C5191n3 r16, long r17, long r19, com.ironsource.InterfaceC3620Sa r21, com.ironsource.InterfaceC4967e3 r22, com.ironsource.InterfaceC3697Wf r23, com.ironsource.InterfaceC3363E4 r24, boolean r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
        /*
            r14 = this;
            r0 = r26 & 64
            if (r0 == 0) goto L20
            com.ironsource.Vf r1 = new com.ironsource.Vf
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            r11 = r1
        Lf:
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r7 = r19
            r9 = r21
            r10 = r22
            r12 = r24
            r13 = r25
            goto L23
        L20:
            r11 = r23
            goto Lf
        L23:
            r2.<init>(r3, r4, r5, r7, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3674Va.<init>(com.ironsource.x0, com.ironsource.n3, long, long, com.ironsource.Sa, com.ironsource.e3, com.ironsource.Wf, com.ironsource.E4, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* renamed from: a */
    public final void m19943a(IronSourceError ironSourceError, C4929c3 c4929c3, AbstractC5397w3 abstractC5397w3, boolean z, boolean z2, Long l) {
        AbstractC10379bz0.m10865q(c4929c3, "currentAdUnit");
        AbstractC10379bz0.m10865q(abstractC5397w3, "reloadReason");
        this.f30054e.mo19387a(ironSourceError);
        if (z2) {
            this.f30062m = new C3765ab(this, c4929c3);
        } else if (z) {
            m19939a(c4929c3, abstractC5397w3, l);
        } else {
            m19940a(c4929c3, abstractC5397w3, this.f30058i);
        }
    }

    /* renamed from: a */
    public final void m19939a(C4929c3 c4929c3, AbstractC5397w3 abstractC5397w3, Long l) {
        AbstractC10379bz0.m10865q(c4929c3, "currentAdUnit");
        AbstractC10379bz0.m10865q(abstractC5397w3, "reloadReason");
        this.f30050a.m18883b(new RunnableC1397V5(this, c4929c3, abstractC5397w3, l, 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19928a(C3674Va c3674Va, C4929c3 c4929c3, AbstractC5397w3 abstractC5397w3, Long l) {
        if (C3698Wg.m20149a(c3674Va.f30051b, new Rect())) {
            c3674Va.f30050a.m18872a(new RunnableC13277tl2(c3674Va, c4929c3, abstractC5397w3, 0));
        } else if (!c3674Va.f30051b.getViewTreeObserver().isAlive()) {
            c3674Va.f30050a.m18872a(new RunnableC13440ul2(c3674Va, c4929c3, l, 0));
        } else {
            c3674Va.f30051b.getViewTreeObserver().addOnGlobalLayoutListener(c3674Va.new d(c4929c3, abstractC5397w3, l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19927a(C3674Va c3674Va, C4929c3 c4929c3, AbstractC5397w3 abstractC5397w3) {
        m19929a(c3674Va, c4929c3, abstractC5397w3, false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19930a(C3674Va c3674Va, C4929c3 c4929c3, Long l) {
        c3674Va.f30062m = new C3728Ya(c3674Va, c4929c3, l);
    }

    /* renamed from: a */
    public static /* synthetic */ void m19929a(C3674Va c3674Va, C4929c3 c4929c3, AbstractC5397w3 abstractC5397w3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        c3674Va.m19940a(c4929c3, abstractC5397w3, z);
    }

    /* renamed from: a */
    public final void m19940a(C4929c3 c4929c3, AbstractC5397w3 abstractC5397w3, boolean z) {
        AbstractC10379bz0.m10865q(c4929c3, "currentAdUnit");
        AbstractC10379bz0.m10865q(abstractC5397w3, "reloadReason");
        C4929c3 mo7957a = this.f30055f.mo7957a(false);
        C4918bb c4918bb = new C4918bb(this, c4929c3, mo7957a, this.f30057h.mo18200a(), z);
        m19931a(abstractC5397w3);
        this.f30062m = c4918bb;
        mo7957a.m24710a(this.f30059j);
    }

    /* renamed from: a */
    private final void m19931a(AbstractC5397w3 abstractC5397w3) {
        this.f30050a.m24638f().m19313h().m18453a(abstractC5397w3.m24546c(), abstractC5397w3.m24545b(), abstractC5397w3.mo17802a());
    }

    @Override // com.ironsource.InterfaceC3602Ra
    /* renamed from: a */
    public void mo19488a(InterfaceC3620Sa interfaceC3620Sa) {
        AbstractC10379bz0.m10865q(interfaceC3620Sa, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f30054e = interfaceC3620Sa;
    }
}
