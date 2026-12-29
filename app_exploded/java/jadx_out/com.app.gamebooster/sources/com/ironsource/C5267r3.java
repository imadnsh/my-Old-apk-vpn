package com.ironsource;

import android.content.Context;
import android.os.Bundle;
import com.ironsource.C5126m4;
import com.ironsource.C5376v1;
import com.ironsource.InterfaceC5284s1;
import com.ironsource.InterfaceC5465zg;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.unity3d.ironsourceads.banner.BannerAdView;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC8323vk;
import p000.C0599J5;
import p000.C11574jI1;
import p000.C1706Zl;
import p000.FA2;
import p000.RunnableC11393iA2;

/* renamed from: com.ironsource.r3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5267r3 implements InterfaceC3657Ub, InterfaceC3666V2 {

    /* renamed from: a */
    private final C1706Zl f37149a;

    /* renamed from: b */
    private final C0599J5 f37150b;

    /* renamed from: c */
    private final InterfaceC3397G2 f37151c;

    /* renamed from: d */
    private final C3675Vb f37152d;

    /* renamed from: e */
    private final InterfaceC3569Pc f37153e;

    /* renamed from: f */
    private final InterfaceC5450z1 f37154f;

    /* renamed from: g */
    private final InterfaceC3645U<BannerAdView> f37155g;

    /* renamed from: h */
    private final InterfaceC3720Y2 f37156h;

    /* renamed from: i */
    private final InterfaceC5465zg.c f37157i;

    /* renamed from: j */
    private final Executor f37158j;

    /* renamed from: k */
    private C5399w5 f37159k;

    /* renamed from: l */
    private InterfaceC5465zg f37160l;

    /* renamed from: m */
    private C5209o2 f37161m;

    /* renamed from: n */
    private boolean f37162n;

    /* renamed from: com.ironsource.r3$a */
    public static final class a implements InterfaceC5465zg.a {
        public a() {
        }

        @Override // com.ironsource.InterfaceC5465zg.a
        /* renamed from: a */
        public void mo19487a() {
            C5267r3.this.m23541a(C3472K5.f28828a.m18827s());
        }
    }

    public C5267r3(C1706Zl c1706Zl, C0599J5 c0599j5, InterfaceC3397G2 interfaceC3397G2, C3675Vb c3675Vb, InterfaceC3569Pc interfaceC3569Pc, InterfaceC5450z1 interfaceC5450z1, InterfaceC3645U<BannerAdView> interfaceC3645U, InterfaceC3720Y2 interfaceC3720Y2, InterfaceC5465zg.c cVar, Executor executor) {
        AbstractC10379bz0.m10865q(c1706Zl, "adRequest");
        AbstractC10379bz0.m10865q(c0599j5, "size");
        AbstractC10379bz0.m10865q(interfaceC3397G2, "auctionResponseFetcher");
        AbstractC10379bz0.m10865q(c3675Vb, "loadTaskConfig");
        AbstractC10379bz0.m10865q(interfaceC3569Pc, "networkLoadApi");
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        AbstractC10379bz0.m10865q(interfaceC3645U, "adLoadTaskListener");
        AbstractC10379bz0.m10865q(interfaceC3720Y2, "adLayoutFactory");
        AbstractC10379bz0.m10865q(cVar, "timerFactory");
        AbstractC10379bz0.m10865q(executor, "taskFinishedExecutor");
        this.f37149a = c1706Zl;
        this.f37150b = c0599j5;
        this.f37151c = interfaceC3397G2;
        this.f37152d = c3675Vb;
        this.f37153e = interfaceC3569Pc;
        this.f37154f = interfaceC5450z1;
        this.f37155g = interfaceC3645U;
        this.f37156h = interfaceC3720Y2;
        this.f37157i = cVar;
        this.f37158j = executor;
    }

    /* renamed from: a */
    private final void m23535a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Map<String, String> m21798a = C5011g6.f35103a.m21798a(bundle);
        for (String str : m21798a.keySet()) {
            InterfaceC5284s1.c.f37209a.m23632a(new C5376v1.l(AbstractC8323vk.m35212w(str, "=", String.valueOf(m21798a.get(str))))).mo23605a(this.f37154f);
        }
    }

    @Override // com.ironsource.InterfaceC3666V2
    public void onBannerLoadFail(String str) {
        AbstractC10379bz0.m10865q(str, "description");
        m23541a(C3472K5.f28828a.m18810c(str));
    }

    @Override // com.ironsource.InterfaceC3666V2
    public void onBannerLoadSuccess(C4955da c4955da, C5402w8 c5402w8) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        AbstractC10379bz0.m10865q(c5402w8, "adContainer");
        try {
            this.f37158j.execute(new RunnableC11393iA2(this, c4955da, c5402w8, 10));
        } catch (Exception e) {
            m23538a(e);
        }
    }

    @Override // com.ironsource.InterfaceC3657Ub
    public void start() {
        this.f37159k = new C5399w5();
        this.f37154f.mo23530a(new C5376v1.s(this.f37152d.m19972f()), new C5376v1.n(this.f37152d.m19973g().m18706c()), new C5376v1.c(this.f37150b), new C5376v1.b(this.f37149a.f19563e));
        InterfaceC5284s1.c.f37209a.m23630a().mo23605a(this.f37154f);
        this.f37149a.getClass();
        m23535a((Bundle) null);
        long m19974h = this.f37152d.m19974h();
        InterfaceC5465zg.c cVar = this.f37157i;
        InterfaceC5465zg.b bVar = new InterfaceC5465zg.b();
        bVar.m24968b(m19974h);
        InterfaceC5465zg mo24969a = cVar.mo24969a(bVar);
        this.f37160l = mo24969a;
        if (mo24969a != null) {
            mo24969a.mo24964a(new a());
        }
        Object mo18289a = this.f37151c.mo18289a();
        Throwable m31478a = C11574jI1.m31478a(mo18289a);
        if (m31478a != null) {
            m23541a(((C5272r8) m31478a).m23551a());
            mo18289a = null;
        }
        C3343D2 c3343d2 = (C3343D2) mo18289a;
        if (c3343d2 == null) {
            return;
        }
        InterfaceC5450z1 interfaceC5450z1 = this.f37154f;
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
        EnumC3458J9 m19973g = this.f37152d.m19973g();
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        C5364u8 c5364u8 = new C5364u8(AdapterUtils.dpToPixels(applicationContext, this.f37150b.f6831a), AdapterUtils.dpToPixels(applicationContext, this.f37150b.f6832b), this.f37150b.f6833c);
        C4999fd c4999fd = new C4999fd();
        c4999fd.m21743a(this);
        Map<String, String> m18647a = new C3443Ic().m18647a();
        C5011g6 c5011g6 = C5011g6.f35103a;
        this.f37149a.getClass();
        C4955da m21591a = new C4974ea(this.f37149a.f19562d.value(), c4999fd).m21595a(m19973g.m18705b(EnumC3458J9.f28765d)).m21592a(c5364u8).m21597b(this.f37152d.m19975i()).m21593a(this.f37149a.f19563e).m21594a(AbstractC10949fW0.m29441n0(m18647a, c5011g6.m21798a(null))).m21591a();
        C3604Rc c3604Rc = new C3604Rc(c3343d2, this.f37152d.m19976j());
        this.f37161m = new C5209o2(new C3440I9(this.f37149a.f19559a, m19973g.m18706c(), c3343d2.m17996a()), new C5142d(), c3343d2.m17998c());
        InterfaceC5284s1.d.f37218a.m23655c().mo23605a(this.f37154f);
        InterfaceC3569Pc interfaceC3569Pc = this.f37153e;
        AbstractC10379bz0.m10862n(m21591a);
        interfaceC3569Pc.mo19358a(m21591a, c3604Rc);
    }

    public /* synthetic */ C5267r3(C1706Zl c1706Zl, C0599J5 c0599j5, InterfaceC3397G2 interfaceC3397G2, C3675Vb c3675Vb, InterfaceC3569Pc interfaceC3569Pc, InterfaceC5450z1 interfaceC5450z1, InterfaceC3645U interfaceC3645U, InterfaceC3720Y2 interfaceC3720Y2, InterfaceC5465zg.c cVar, Executor executor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c1706Zl, c0599j5, interfaceC3397G2, c3675Vb, interfaceC3569Pc, interfaceC5450z1, interfaceC3645U, interfaceC3720Y2, (i & 256) != 0 ? new InterfaceC5465zg.d() : cVar, (i & 512) != 0 ? C5032h8.f35160a.m21897e() : executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23536a(C5267r3 c5267r3, C4955da c4955da, C5402w8 c5402w8) {
        if (c5267r3.f37162n) {
            return;
        }
        c5267r3.f37162n = true;
        InterfaceC5465zg interfaceC5465zg = c5267r3.f37160l;
        if (interfaceC5465zg != null) {
            interfaceC5465zg.cancel();
        }
        C5399w5 c5399w5 = c5267r3.f37159k;
        if (c5399w5 != null) {
            InterfaceC5284s1.c.f37209a.m23633a(new C5376v1.f(C5399w5.m24564a(c5399w5))).mo23605a(c5267r3.f37154f);
            C5209o2 c5209o2 = c5267r3.f37161m;
            if (c5209o2 != null) {
                c5209o2.mo23200c("onBannerLoadSuccess");
            }
            InterfaceC3720Y2 interfaceC3720Y2 = c5267r3.f37156h;
            C5209o2 c5209o22 = c5267r3.f37161m;
            AbstractC10379bz0.m10862n(c5209o22);
            c5267r3.f37155g.mo19726a((InterfaceC3645U<BannerAdView>) interfaceC3720Y2.mo20241a(c4955da, c5402w8, c5209o22));
            return;
        }
        AbstractC10379bz0.m10851d0("taskStartedTime");
        throw null;
    }

    /* renamed from: a */
    public final void m23541a(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        try {
            this.f37158j.execute(new FA2(10, this, ironSourceError));
        } catch (Exception e) {
            m23538a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23537a(C5267r3 c5267r3, IronSourceError ironSourceError) {
        if (c5267r3.f37162n) {
            return;
        }
        c5267r3.f37162n = true;
        InterfaceC5465zg interfaceC5465zg = c5267r3.f37160l;
        if (interfaceC5465zg != null) {
            interfaceC5465zg.cancel();
        }
        InterfaceC5284s1.c.a aVar = InterfaceC5284s1.c.f37209a;
        C5376v1.j jVar = new C5376v1.j(ironSourceError.getErrorCode());
        C5376v1.k kVar = new C5376v1.k(ironSourceError.getErrorMessage());
        C5399w5 c5399w5 = c5267r3.f37159k;
        if (c5399w5 != null) {
            aVar.m23631a(jVar, kVar, new C5376v1.f(C5399w5.m24564a(c5399w5))).mo23605a(c5267r3.f37154f);
            C5209o2 c5209o2 = c5267r3.f37161m;
            if (c5209o2 != null) {
                c5209o2.mo23198a("onBannerLoadFail");
            }
            c5267r3.f37155g.mo19725a(ironSourceError);
            return;
        }
        AbstractC10379bz0.m10851d0("taskStartedTime");
        throw null;
    }

    /* renamed from: a */
    private final void m23538a(Exception exc) {
        IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError(exc.getMessage());
        InterfaceC5284s1.d.f37218a.m23650a(new C5376v1.k(buildLoadFailedError.getErrorMessage())).mo23605a(this.f37154f);
        IronLog.CALLBACK.error(buildLoadFailedError.getErrorMessage());
    }
}
