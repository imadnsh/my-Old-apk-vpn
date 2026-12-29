package com.ironsource;

import android.os.Bundle;
import com.ironsource.C5126m4;
import com.ironsource.C5376v1;
import com.ironsource.InterfaceC5284s1;
import com.ironsource.InterfaceC5465zg;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC8323vk;
import p000.C11574jI1;
import p000.C9188Jy0;
import p000.C9458Oy0;
import p000.RunnableC10383c01;

/* renamed from: com.ironsource.R9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3601R9 implements InterfaceC3657Ub, InterfaceC5270r6 {

    /* renamed from: a */
    private final C9458Oy0 f29725a;

    /* renamed from: b */
    private final C3675Vb f29726b;

    /* renamed from: c */
    private final InterfaceC3645U<C9188Jy0> f29727c;

    /* renamed from: d */
    private final InterfaceC3397G2 f29728d;

    /* renamed from: e */
    private final InterfaceC3569Pc f29729e;

    /* renamed from: f */
    private final InterfaceC5450z1 f29730f;

    /* renamed from: g */
    private final InterfaceC4945d0<C9188Jy0> f29731g;

    /* renamed from: h */
    private final InterfaceC5465zg.c f29732h;

    /* renamed from: i */
    private final Executor f29733i;

    /* renamed from: j */
    private C5399w5 f29734j;

    /* renamed from: k */
    private InterfaceC5465zg f29735k;

    /* renamed from: l */
    private C5209o2 f29736l;

    /* renamed from: m */
    private boolean f29737m;

    /* renamed from: com.ironsource.R9$a */
    public static final class a implements InterfaceC5465zg.a {
        public a() {
        }

        @Override // com.ironsource.InterfaceC5465zg.a
        /* renamed from: a */
        public void mo19487a() {
            C3601R9.this.m19485a(C3472K5.f28828a.m18827s());
        }
    }

    public C3601R9(C9458Oy0 c9458Oy0, C3675Vb c3675Vb, InterfaceC3645U<C9188Jy0> interfaceC3645U, InterfaceC3397G2 interfaceC3397G2, InterfaceC3569Pc interfaceC3569Pc, InterfaceC5450z1 interfaceC5450z1, InterfaceC4945d0<C9188Jy0> interfaceC4945d0, InterfaceC5465zg.c cVar, Executor executor) {
        AbstractC10379bz0.m10865q(c9458Oy0, "adRequest");
        AbstractC10379bz0.m10865q(c3675Vb, "loadTaskConfig");
        AbstractC10379bz0.m10865q(interfaceC3645U, "adLoadTaskListener");
        AbstractC10379bz0.m10865q(interfaceC3397G2, "auctionResponseFetcher");
        AbstractC10379bz0.m10865q(interfaceC3569Pc, "networkLoadApi");
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        AbstractC10379bz0.m10865q(interfaceC4945d0, "adObjectFactory");
        AbstractC10379bz0.m10865q(cVar, "timerFactory");
        AbstractC10379bz0.m10865q(executor, "taskFinishedExecutor");
        this.f29725a = c9458Oy0;
        this.f29726b = c3675Vb;
        this.f29727c = interfaceC3645U;
        this.f29728d = interfaceC3397G2;
        this.f29729e = interfaceC3569Pc;
        this.f29730f = interfaceC5450z1;
        this.f29731g = interfaceC4945d0;
        this.f29732h = cVar;
        this.f29733i = executor;
    }

    /* renamed from: a */
    private final void m19478a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Map<String, String> m21798a = C5011g6.f35103a.m21798a(bundle);
        for (String str : m21798a.keySet()) {
            InterfaceC5284s1.c.f37209a.m23632a(new C5376v1.l(AbstractC8323vk.m35212w(str, "=", String.valueOf(m21798a.get(str))))).mo23605a(this.f29730f);
        }
    }

    @Override // com.ironsource.InterfaceC3657Ub
    public void start() {
        this.f29734j = new C5399w5();
        this.f29730f.mo23530a(new C5376v1.s(this.f29726b.m19972f()), new C5376v1.n(this.f29726b.m19973g().m18706c()), new C5376v1.b(this.f29725a.f11286d));
        InterfaceC5284s1.c.f37209a.m23630a().mo23605a(this.f29730f);
        this.f29725a.getClass();
        m19478a((Bundle) null);
        long m19974h = this.f29726b.m19974h();
        InterfaceC5465zg.c cVar = this.f29732h;
        InterfaceC5465zg.b bVar = new InterfaceC5465zg.b();
        bVar.m24968b(m19974h);
        InterfaceC5465zg mo24969a = cVar.mo24969a(bVar);
        this.f29735k = mo24969a;
        if (mo24969a != null) {
            mo24969a.mo24964a(new a());
        }
        Object mo18289a = this.f29728d.mo18289a();
        Throwable m31478a = C11574jI1.m31478a(mo18289a);
        if (m31478a != null) {
            m19485a(((C5272r8) m31478a).m23551a());
            mo18289a = null;
        }
        C3343D2 c3343d2 = (C3343D2) mo18289a;
        if (c3343d2 == null) {
            return;
        }
        InterfaceC5450z1 interfaceC5450z1 = this.f29730f;
        String m17997b = c3343d2.m17997b();
        if (m17997b != null) {
            interfaceC5450z1.mo23530a(new C5376v1.d(m17997b));
        }
        JSONObject m18001f = c3343d2.m18001f();
        if (m18001f != null) {
            interfaceC5450z1.mo23530a(new C5376v1.m(m18001f));
        }
        String m17996a = c3343d2.m17996a();
        if (m17996a != null) {
            interfaceC5450z1.mo23530a(new C5376v1.g(m17996a));
        }
        EnumC3458J9 m19973g = this.f29726b.m19973g();
        C5251q6 c5251q6 = new C5251q6();
        c5251q6.m23452a(this);
        Map<String, String> m18647a = new C3443Ic().m18647a();
        C5011g6 c5011g6 = C5011g6.f35103a;
        this.f29725a.getClass();
        C4955da m21591a = new C4974ea(this.f29725a.f11285c.value(), c5251q6).m21595a(m19973g.m18705b(EnumC3458J9.f28765d)).m21597b(this.f29726b.m19975i()).m21593a(this.f29725a.f11286d).m21594a(AbstractC10949fW0.m29441n0(m18647a, c5011g6.m21798a(null))).m21591a();
        InterfaceC5450z1 interfaceC5450z12 = this.f29730f;
        String m21449e = m21591a.m21449e();
        AbstractC10379bz0.m10864p(m21449e, "getId(...)");
        interfaceC5450z12.mo23530a(new C5376v1.b(m21449e));
        C3604Rc c3604Rc = new C3604Rc(c3343d2, this.f29726b.m19976j());
        this.f29736l = new C5209o2(new C3440I9(this.f29725a.f11283a, m19973g.m18706c(), c3343d2.m17996a()), new C5142d(), c3343d2.m17998c());
        InterfaceC5284s1.d.f37218a.m23655c().mo23605a(this.f29730f);
        this.f29729e.mo19358a(m21591a, c3604Rc);
    }

    public /* synthetic */ C3601R9(C9458Oy0 c9458Oy0, C3675Vb c3675Vb, InterfaceC3645U interfaceC3645U, InterfaceC3397G2 interfaceC3397G2, InterfaceC3569Pc interfaceC3569Pc, InterfaceC5450z1 interfaceC5450z1, InterfaceC4945d0 interfaceC4945d0, InterfaceC5465zg.c cVar, Executor executor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c9458Oy0, c3675Vb, interfaceC3645U, interfaceC3397G2, interfaceC3569Pc, interfaceC5450z1, interfaceC4945d0, (i & 128) != 0 ? new InterfaceC5465zg.d() : cVar, (i & 256) != 0 ? C5032h8.f35160a.m21897e() : executor);
    }

    @Override // com.ironsource.InterfaceC5270r6
    /* renamed from: a */
    public void mo19484a(C4955da c4955da) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        try {
            this.f29733i.execute(new RunnableC10383c01(19, this, c4955da));
        } catch (Exception e) {
            m19481a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19479a(C3601R9 c3601r9, C4955da c4955da) {
        if (c3601r9.f29737m) {
            return;
        }
        c3601r9.f29737m = true;
        InterfaceC5465zg interfaceC5465zg = c3601r9.f29735k;
        if (interfaceC5465zg != null) {
            interfaceC5465zg.cancel();
        }
        C5399w5 c5399w5 = c3601r9.f29734j;
        if (c5399w5 != null) {
            InterfaceC5284s1.c.f37209a.m23633a(new C5376v1.f(C5399w5.m24564a(c5399w5))).mo23605a(c3601r9.f29730f);
            C5209o2 c5209o2 = c3601r9.f29736l;
            if (c5209o2 != null) {
                c5209o2.mo23200c("onAdInstanceDidLoad");
            }
            InterfaceC4945d0<C9188Jy0> interfaceC4945d0 = c3601r9.f29731g;
            C5209o2 c5209o22 = c3601r9.f29736l;
            AbstractC10379bz0.m10862n(c5209o22);
            c3601r9.f29727c.mo19726a((InterfaceC3645U<C9188Jy0>) interfaceC4945d0.mo19181a(c4955da, c5209o22));
            return;
        }
        AbstractC10379bz0.m10851d0("taskStartedTime");
        throw null;
    }

    @Override // com.ironsource.InterfaceC5270r6
    /* renamed from: a */
    public void mo19486a(String str) {
        AbstractC10379bz0.m10865q(str, "description");
        m19485a(C3472K5.f28828a.m18810c(str));
    }

    /* renamed from: a */
    public final void m19485a(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        try {
            this.f29733i.execute(new RunnableC10383c01(18, this, ironSourceError));
        } catch (Exception e) {
            m19481a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19480a(C3601R9 c3601r9, IronSourceError ironSourceError) {
        if (c3601r9.f29737m) {
            return;
        }
        c3601r9.f29737m = true;
        InterfaceC5465zg interfaceC5465zg = c3601r9.f29735k;
        if (interfaceC5465zg != null) {
            interfaceC5465zg.cancel();
        }
        InterfaceC5284s1.c.a aVar = InterfaceC5284s1.c.f37209a;
        C5376v1.j jVar = new C5376v1.j(ironSourceError.getErrorCode());
        C5376v1.k kVar = new C5376v1.k(ironSourceError.getErrorMessage());
        C5399w5 c5399w5 = c3601r9.f29734j;
        if (c5399w5 != null) {
            aVar.m23631a(jVar, kVar, new C5376v1.f(C5399w5.m24564a(c5399w5))).mo23605a(c3601r9.f29730f);
            C5209o2 c5209o2 = c3601r9.f29736l;
            if (c5209o2 != null) {
                c5209o2.mo23198a("onAdInstanceDidFailToLoad");
            }
            c3601r9.f29727c.mo19725a(ironSourceError);
            return;
        }
        AbstractC10379bz0.m10851d0("taskStartedTime");
        throw null;
    }

    /* renamed from: a */
    private final void m19481a(Exception exc) {
        IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError(exc.getMessage());
        InterfaceC5284s1.d.f37218a.m23650a(new C5376v1.k(buildLoadFailedError.getErrorMessage())).mo23605a(this.f29730f);
        IronLog.CALLBACK.error(buildLoadFailedError.getErrorMessage());
    }
}
