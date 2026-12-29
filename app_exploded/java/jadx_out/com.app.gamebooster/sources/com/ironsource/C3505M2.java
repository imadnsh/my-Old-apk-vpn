package com.ironsource;

import com.ironsource.C5045i2;
import com.ironsource.InterfaceC5438y7;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.C5161e;
import com.ironsource.mediationsdk.C5162f;
import com.ironsource.mediationsdk.C5164h;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.EnumC12072mN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.M2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3505M2 {

    /* renamed from: a */
    private final C4908b1 f28940a;

    /* renamed from: b */
    private final AbstractC3377F0 f28941b;

    /* renamed from: c */
    private final C5161e f28942c;

    /* renamed from: d */
    private final C5433y2 f28943d;

    /* renamed from: com.ironsource.M2$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f28944a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f28945b;

        static {
            int[] iArr = new int[EnumC12072mN0.values().length];
            try {
                EnumC12072mN0 enumC12072mN0 = EnumC12072mN0.f52440b;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EnumC12072mN0 enumC12072mN02 = EnumC12072mN0.f52440b;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f28944a = iArr;
            int[] iArr2 = new int[IronSource.EnumC5137a.values().length];
            try {
                iArr2[IronSource.EnumC5137a.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[IronSource.EnumC5137a.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f28945b = iArr2;
        }
    }

    /* renamed from: com.ironsource.M2$b */
    public static final class b implements C5045i2.d {

        /* renamed from: b */
        final /* synthetic */ InterfaceC3523N2 f28947b;

        public b(InterfaceC3523N2 interfaceC3523N2) {
            this.f28947b = interfaceC3523N2;
        }

        @Override // com.ironsource.C5045i2.d
        /* renamed from: a */
        public void mo19012a(C5045i2 c5045i2) {
            AbstractC10379bz0.m10865q(c5045i2, C3629T1.f29868f);
            C3505M2.this.m19005b(c5045i2, this.f28947b);
        }

        @Override // com.ironsource.C5045i2.d
        /* renamed from: a */
        public void mo19013a(C5045i2 c5045i2, String str) {
            AbstractC10379bz0.m10865q(c5045i2, C3629T1.f29868f);
            AbstractC10379bz0.m10865q(str, "error");
            C3505M2.this.m19005b(c5045i2, this.f28947b);
        }
    }

    public C3505M2(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0) {
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        this.f28940a = c4908b1;
        this.f28941b = abstractC3377F0;
        C3451J2 m18257e = abstractC3377F0.m18257e();
        String m23056d = IronSourceUtils.m23056d();
        AbstractC10379bz0.m10864p(m23056d, "getSessionId(...)");
        C5161e c5161e = new C5161e(new C5162f(m18257e, m23056d));
        this.f28942c = c5161e;
        this.f28943d = new C5433y2(c4908b1, c5161e);
    }

    /* renamed from: c */
    private final InterfaceC3641Td m19006c() {
        int i = a.f28944a[this.f28941b.mo17624b().m21761e().ordinal()];
        if (i == 1) {
            return C4957dc.f34873x.m21537d().mo20249E();
        }
        if (i != 2) {
            return null;
        }
        return C4957dc.f34873x.m21537d().mo20252J();
    }

    /* renamed from: d */
    private final C5419x6 m19007d() {
        InterfaceC3641Td m19006c = m19006c();
        if (m19006c != null) {
            return m19006c.mo19628a(this.f28941b.mo17624b().m21759c());
        }
        return null;
    }

    /* renamed from: e */
    private final EnumC5207o0 m19008e() {
        C5005g0 mo17624b = this.f28941b.mo17624b();
        return EnumC5207o0.f36795b.m23192a(this.f28941b.mo18273v(), this.f28940a.m24631b(mo17624b.m21761e(), mo17624b.m21759c()).m18833b());
    }

    /* renamed from: f */
    private final C5264r0 m19009f() {
        C5264r0 mo23429b;
        C5264r0 m23501a;
        int i = a.f28945b[this.f28941b.mo17624b().m21756a().ordinal()];
        if (i == 1 || i == 2) {
            InterfaceC5438y7 mo20247B = C4957dc.f34873x.m21537d().mo20247B();
            if (mo20247B == null || (mo23429b = mo20247B.mo23429b()) == null) {
                return null;
            }
            m23501a = mo23429b.m23501a((r32 & 1) != 0 ? mo23429b.f37126a : 0L, (r32 & 2) != 0 ? mo23429b.f37127b : null, (r32 & 4) != 0 ? mo23429b.f37128c : 0L, (r32 & 8) != 0 ? mo23429b.f37129d : 0L, (r32 & 16) != 0 ? mo23429b.f37130e : false, (r32 & 32) != 0 ? mo23429b.f37131f : null, (r32 & 64) != 0 ? mo23429b.f37132g : null, (r32 & 128) != 0 ? mo23429b.f37133h : null, (r32 & 256) != 0 ? mo23429b.f37134i : null, (r32 & 512) != 0 ? mo23429b.f37135j : null, (r32 & 1024) != 0 ? mo23429b.f37136k : null, (r32 & 2048) != 0 ? mo23429b.f37137l : m19008e());
            return m23501a;
        }
        IronLog.INTERNAL.verbose(m19001a("ad signals not sent for " + this.f28941b.mo17624b().m21756a()));
        return null;
    }

    /* renamed from: b */
    public final C5433y2 m19011b() {
        return this.f28943d;
    }

    /* renamed from: a */
    public static /* synthetic */ void m19002a(C3505M2 c3505m2, InterfaceC3523N2 interfaceC3523N2, String str, C5419x6 c5419x6, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAuction");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            c5419x6 = null;
        }
        c3505m2.m19010a(interfaceC3523N2, str, c5419x6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m19005b(C5045i2 c5045i2, InterfaceC3523N2 interfaceC3523N2) {
        InterfaceC5438y7.a mo20172y;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m19001a("auction waterfallString = " + ((Object) c5045i2.m21982d().m24872d())));
        if (!c5045i2.m21986h()) {
            ironLog.verbose(m19001a("auction failed - no candidates"));
            this.f28940a.m24638f().m19307b().m22071a(1005, "No candidates available for auctioning");
            interfaceC3523N2.mo18932a(C3431I0.m18561e(this.f28941b.mo17624b().m21756a()), "no available ad to load");
            return;
        }
        this.f28940a.m24638f().m19307b().m22077b(c5045i2.m21982d().m24872d().toString());
        int m24639g = this.f28940a.m24639g();
        c cVar = new c(interfaceC3523N2, c5045i2, c5045i2.m21982d().m24871c());
        C5264r0 m19009f = m19009f();
        this.f28942c.m22705a(ContextProvider.getInstance().getApplicationContext(), m18999a(c5045i2, m24639g, m19009f), cVar);
        if (m19009f == null || (mo20172y = C4957dc.f34873x.m21535a().mo20172y()) == null) {
            return;
        }
        mo20172y.mo23428a(m19009f);
    }

    /* renamed from: a */
    public void m19010a(InterfaceC3523N2 interfaceC3523N2, String str, C5419x6 c5419x6) {
        AbstractC10379bz0.m10865q(interfaceC3523N2, "completionListener");
        IronLog.INTERNAL.verbose(m19000a());
        this.f28940a.m24638f().m19307b().m22075a(this.f28941b.mo17624b().m21760d());
        C4908b1 c4908b1 = this.f28940a;
        AbstractC3377F0 abstractC3377F0 = this.f28941b;
        if (c5419x6 == null) {
            c5419x6 = m19007d();
        }
        m19004a(new C5045i2(c4908b1, abstractC3377F0, c5419x6, str), interfaceC3523N2);
    }

    /* renamed from: com.ironsource.M2$c */
    public static final class c implements InterfaceC5083k2 {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3523N2 f28948a;

        /* renamed from: b */
        final /* synthetic */ C5045i2 f28949b;

        /* renamed from: c */
        final /* synthetic */ C5419x6 f28950c;

        public c(InterfaceC3523N2 interfaceC3523N2, C5045i2 c5045i2, C5419x6 c5419x6) {
            this.f28948a = interfaceC3523N2;
            this.f28949b = c5045i2;
            this.f28950c = c5419x6;
        }

        @Override // com.ironsource.InterfaceC5083k2
        /* renamed from: a */
        public void mo19015a(List<C3415H2> list, String str, C3415H2 c3415h2, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2) {
            AbstractC10379bz0.m10865q(list, "newWaterfall");
            AbstractC10379bz0.m10865q(str, "auctionId");
            this.f28948a.mo18933a(new C3469K2(list, this.f28949b.m21981c(), str, c3415h2, jSONObject, jSONObject2, i, j, i2, str2, this.f28950c));
        }

        @Override // com.ironsource.InterfaceC5083k2
        /* renamed from: a */
        public void mo19014a(int i, String str, int i2, String str2, long j) {
            AbstractC10379bz0.m10865q(str2, IronSourceConstants.AUCTION_FALLBACK);
            this.f28948a.mo18934a(new C5247q2(i, str, i2, str2, j, this.f28950c));
        }
    }

    /* renamed from: a */
    private final void m19004a(C5045i2 c5045i2, InterfaceC3523N2 interfaceC3523N2) {
        if (!c5045i2.m21985g()) {
            m19005b(c5045i2, interfaceC3523N2);
        } else {
            c5045i2.m21980a(new b(interfaceC3523N2));
        }
    }

    /* renamed from: a */
    private final C5164h m18999a(C5045i2 c5045i2, int i, C5264r0 c5264r0) {
        C5164h c5164h = new C5164h(this.f28941b.mo17624b().m21756a());
        c5164h.m22747b(IronSourceUtils.m23071g());
        c5164h.m22743a(c5045i2.m21982d().m24865a());
        c5164h.m22742a(c5045i2.m21982d().m24870b());
        c5164h.m22737a(this.f28940a.m21168h());
        c5164h.m22733a(i);
        c5164h.m22738a(this.f28940a.m21171k());
        C5097kg m21763g = this.f28941b.mo17624b().m21763g();
        c5164h.m22756e(m21763g != null ? m21763g.m22215c() : false);
        c5164h.m22740a(this.f28941b.mo17624b().m21760d());
        C5419x6 m24871c = c5045i2.m21982d().m24871c();
        c5164h.m22755e(m24871c != null ? m24871c.m17555p() : null);
        c5164h.m22749c(c5045i2.m21984f());
        c5164h.m22736a(c5264r0);
        InterfaceC3307B2 m21169i = this.f28940a.m21169i();
        if (m21169i != null) {
            m21169i.mo17566a(c5164h);
        }
        return c5164h;
    }

    /* renamed from: a */
    private final String m19001a(String str) {
        return C5413x0.m24624a(this.f28940a, str, (String) null, 2, (Object) null);
    }

    /* renamed from: a */
    private final String m19000a() {
        return C5413x0.m24624a(this.f28940a, (String) null, (String) null, 2, (Object) null);
    }
}
