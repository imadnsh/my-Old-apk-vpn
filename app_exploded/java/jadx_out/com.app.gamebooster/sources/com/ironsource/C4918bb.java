package com.ironsource;

import com.ironsource.AbstractC5397w3;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3334Cb;
import com.ironsource.InterfaceC3697Wf;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C12400oN0;
import p000.C1624YX;
import p000.C1691ZX;
import p000.EnumC6439dY;
import p000.Ti2;
import p000.Y51;
import p000.Yt2;

@InterfaceC3460Jb
/* renamed from: com.ironsource.bb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4918bb implements InterfaceC4975eb {

    /* renamed from: a */
    private final C3674Va f34542a;

    /* renamed from: b */
    private final C4929c3 f34543b;

    /* renamed from: c */
    private final C4929c3 f34544c;

    /* renamed from: d */
    private final long f34545d;

    /* renamed from: e */
    private final boolean f34546e;

    /* renamed from: f */
    private InterfaceC3334Cb<C12400oN0> f34547f;

    /* renamed from: g */
    private InterfaceC3697Wf.a f34548g;

    public C4918bb(C3674Va c3674Va, C4929c3 c4929c3, C4929c3 c4929c32, long j, boolean z) {
        AbstractC10379bz0.m10865q(c3674Va, C5126m4.f.f35843e);
        AbstractC10379bz0.m10865q(c4929c3, "currentAdUnit");
        AbstractC10379bz0.m10865q(c4929c32, "reloadingAdUnit");
        this.f34542a = c3674Va;
        this.f34543b = c4929c3;
        this.f34544c = c4929c32;
        this.f34545d = j;
        this.f34546e = z;
        m21210g();
    }

    /* renamed from: e */
    private final void m21209e() {
        InterfaceC3334Cb<C12400oN0> interfaceC3334Cb = this.f34547f;
        if (interfaceC3334Cb == null) {
            C3674Va c3674Va = this.f34542a;
            c3674Va.m19941a((InterfaceC4975eb) new C4956db(c3674Va, this.f34543b, this.f34544c, this.f34545d, this.f34546e));
        } else if (interfaceC3334Cb instanceof InterfaceC3334Cb.b) {
            m21207a((C12400oN0) ((InterfaceC3334Cb.b) interfaceC3334Cb).m17928b());
        } else {
            if (!(interfaceC3334Cb instanceof InterfaceC3334Cb.a)) {
                throw new NoWhenBranchMatchedException();
            }
            m21206a(((InterfaceC3334Cb.a) interfaceC3334Cb).m17924b());
        }
    }

    /* renamed from: g */
    private final void m21210g() {
        InterfaceC3697Wf m19954n = this.f34542a.m19954n();
        C1624YX c1624yx = C1691ZX.f19391b;
        this.f34548g = m19954n.m20146a(this, Y51.m8414U(this.f34542a.m19951k(), EnumC6439dY.f43421d), new Yt2(2));
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: a */
    public void mo19652a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        C12400oN0 m17872c = c3323c0.m17872c();
        if (m17872c != null) {
            m21205a(new InterfaceC3334Cb.b(m17872c));
        } else {
            m21205a(new InterfaceC3334Cb.a(new IronSourceError(0, "Missing ad info")));
        }
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: c */
    public void mo20078c() {
        InterfaceC3697Wf.a aVar = this.f34548g;
        if (aVar != null) {
            aVar.m20147a();
        }
        this.f34543b.m24711a(true);
        this.f34544c.m24711a(true);
        C3674Va c3674Va = this.f34542a;
        c3674Va.m19941a((InterfaceC4975eb) new C3710Xa(c3674Va));
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: d */
    public void mo20079d() {
        InterfaceC3697Wf.a aVar = this.f34548g;
        if (aVar != null) {
            aVar.m20147a();
        }
        C3674Va c3674Va = this.f34542a;
        c3674Va.m19941a((InterfaceC4975eb) new C3765ab(c3674Va, this.f34543b));
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: f */
    public void mo20080f() {
        C3674Va c3674Va = this.f34542a;
        c3674Va.m19941a((InterfaceC4975eb) new C4918bb(c3674Va, this.f34543b, this.f34544c, c3674Va.m19955o().mo18200a(), false, 16, null));
    }

    @Override // com.ironsource.InterfaceC4975eb
    /* renamed from: b */
    public void mo20077b() {
        this.f34542a.m19944a("Loading an ad while reloading");
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: b */
    public void mo19654b(IronSourceError ironSourceError) {
        if (ironSourceError == null) {
            ironSourceError = new IronSourceError(0, "Unknown error");
        }
        m21205a(new InterfaceC3334Cb.a(ironSourceError));
    }

    /* renamed from: a */
    private final void m21207a(C12400oN0 c12400oN0) {
        long mo18200a = this.f34542a.m19955o().mo18200a() - this.f34545d;
        this.f34542a.m19936a(new C3323C0(this.f34544c, c12400oN0), this.f34544c, this.f34543b, (AbstractC5397w3) new AbstractC5397w3.c(mo18200a, AbstractC5397w3.d.h.f38134a), false, Long.valueOf(this.f34545d));
    }

    public /* synthetic */ C4918bb(C3674Va c3674Va, C4929c3 c4929c3, C4929c3 c4929c32, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3674Va, c4929c3, c4929c32, j, (i & 16) != 0 ? true : z);
    }

    /* renamed from: a */
    private final void m21206a(IronSourceError ironSourceError) {
        this.f34542a.m19943a(ironSourceError, this.f34543b, (AbstractC5397w3) new AbstractC5397w3.c(this.f34542a.m19955o().mo18200a() - this.f34545d, AbstractC5397w3.d.g.f38133a), this.f34546e, false, Long.valueOf(this.f34545d));
    }

    /* renamed from: a */
    private final void m21205a(InterfaceC3334Cb<C12400oN0> interfaceC3334Cb) {
        String m21311b;
        if (this.f34547f != null) {
            C3674Va c3674Va = this.f34542a;
            m21311b = C4937cb.m21311b(interfaceC3334Cb);
            c3674Va.m19944a("Received excessive load " + m21311b + " while reloading");
            return;
        }
        this.f34547f = interfaceC3334Cb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final Ti2 m21204a(C4918bb c4918bb) {
        AbstractC10379bz0.m10865q(c4918bb, "$this$weakScheduleOnLevelPlay");
        c4918bb.m21209e();
        return Ti2.f14964a;
    }
}
