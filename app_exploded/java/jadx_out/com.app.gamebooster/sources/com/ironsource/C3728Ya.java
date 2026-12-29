package com.ironsource;

import android.graphics.Rect;
import com.ironsource.AbstractC5397w3;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3697Wf;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C1624YX;
import p000.C1691ZX;
import p000.EnumC6439dY;
import p000.RunnableC10508cn2;
import p000.Tv2;
import p000.Y51;

@InterfaceC3460Jb
/* renamed from: com.ironsource.Ya */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3728Ya implements InterfaceC4975eb {

    /* renamed from: a */
    private final C3674Va f30265a;

    /* renamed from: b */
    private final C4929c3 f30266b;

    /* renamed from: c */
    private final Long f30267c;

    /* renamed from: d */
    private InterfaceC3697Wf.a f30268d;

    /* renamed from: e */
    private final long f30269e;

    public C3728Ya(C3674Va c3674Va, C4929c3 c4929c3, Long l) {
        AbstractC10379bz0.m10865q(c3674Va, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c4929c3, "currentAdUnit");
        this.f30265a = c3674Va;
        this.f30266b = c4929c3;
        this.f30267c = l;
        this.f30269e = c3674Va.m19955o().mo18200a();
        c3674Va.m19957q();
        m20276e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m20271a(C3728Ya c3728Ya) {
        if (!C3698Wg.m20149a(c3728Ya.f30265a.m19950j(), new Rect())) {
            c3728Ya.f30265a.m19935a().m18872a(new Tv2(c3728Ya, 0));
            return;
        }
        long mo18200a = c3728Ya.f30265a.m19955o().mo18200a();
        long j = mo18200a - c3728Ya.f30269e;
        Long l = c3728Ya.f30267c;
        c3728Ya.f30265a.m19935a().m18872a(new RunnableC10508cn2(c3728Ya, new AbstractC5397w3.c(l != null ? mo18200a - l.longValue() : 0L, new AbstractC5397w3.d.f(j)), mo18200a, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m20273b(C3728Ya c3728Ya) {
        c3728Ya.m20276e();
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: f */
    public void mo20080f() {
    }

    /* renamed from: e */
    private final void m20276e() {
        long m19956p = this.f30265a.m19956p();
        InterfaceC3697Wf m19954n = this.f30265a.m19954n();
        Tv2 tv2 = new Tv2(this, 1);
        C1624YX c1624yx = C1691ZX.f19391b;
        this.f30268d = m19954n.mo19992a(tv2, Y51.m8414U(m19956p, EnumC6439dY.f43421d));
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: b */
    public void mo20077b() {
        this.f30265a.m19944a("Loading a loaded ad");
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: c */
    public void mo20078c() {
        InterfaceC3697Wf.a aVar = this.f30268d;
        if (aVar != null) {
            aVar.m20147a();
        }
        this.f30266b.m24711a(true);
        C3674Va c3674Va = this.f30265a;
        c3674Va.m19941a((InterfaceC4975eb) new C3710Xa(c3674Va));
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: d */
    public void mo20079d() {
        InterfaceC3697Wf.a aVar = this.f30268d;
        if (aVar != null) {
            aVar.m20147a();
        }
        C3674Va c3674Va = this.f30265a;
        c3674Va.m19941a((InterfaceC4975eb) new C3765ab(c3674Va, this.f30266b));
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: b */
    public void mo19654b(IronSourceError ironSourceError) {
        this.f30265a.m19944a("Received load success while paused not visible");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m20272a(C3728Ya c3728Ya, AbstractC5397w3.c cVar, long j) {
        c3728Ya.f30265a.m19939a(c3728Ya.f30266b, cVar, Long.valueOf(j));
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: a */
    public void mo19652a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        this.f30265a.m19944a("Received load success while paused not visible");
    }
}
