package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.RunnableC1397V5;

@InterfaceC3460Jb
/* renamed from: com.ironsource.L2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3487L2 extends AbstractC4924bh {

    /* renamed from: e */
    private final C4908b1 f28861e;

    /* renamed from: f */
    private final AbstractC3377F0 f28862f;

    /* renamed from: g */
    private final C3505M2 f28863g;

    /* renamed from: h */
    private final InterfaceC5277rd f28864h;

    /* renamed from: i */
    private InterfaceC3523N2 f28865i;

    /* renamed from: com.ironsource.L2$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f28866a;

        static {
            int[] iArr = new int[IronSource.EnumC5137a.values().length];
            try {
                iArr[IronSource.EnumC5137a.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.EnumC5137a.REWARDED_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f28866a = iArr;
        }
    }

    /* renamed from: com.ironsource.L2$b */
    public static final class b implements InterfaceC3523N2 {

        /* renamed from: b */
        final /* synthetic */ InterfaceC3340D f28868b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC4943ch f28869c;

        public b(InterfaceC3340D interfaceC3340D, InterfaceC4943ch interfaceC4943ch) {
            this.f28868b = interfaceC3340D;
            this.f28869c = interfaceC4943ch;
        }

        @Override // com.ironsource.InterfaceC3523N2
        /* renamed from: a */
        public void mo18933a(C3469K2 c3469k2) {
            AbstractC10379bz0.m10865q(c3469k2, "result");
            C3487L2.this.f28861e.m18872a(new RunnableC1397V5(C3487L2.this, this.f28868b, this.f28869c, c3469k2, 9));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m18928a(C3487L2 c3487l2, InterfaceC3340D interfaceC3340D, InterfaceC4943ch interfaceC4943ch, C3469K2 c3469k2) {
            c3487l2.f28865i = null;
            c3487l2.m18916a(interfaceC3340D, interfaceC4943ch, c3469k2);
        }

        @Override // com.ironsource.InterfaceC3523N2
        /* renamed from: a */
        public void mo18934a(C5247q2 c5247q2) {
            AbstractC10379bz0.m10865q(c5247q2, "result");
            C3487L2.this.f28861e.m18872a(new RunnableC1397V5(C3487L2.this, this.f28868b, this.f28869c, c5247q2, 10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m18929a(C3487L2 c3487l2, InterfaceC3340D interfaceC3340D, InterfaceC4943ch interfaceC4943ch, C5247q2 c5247q2) {
            c3487l2.f28865i = null;
            c3487l2.m18917a(interfaceC3340D, interfaceC4943ch, c5247q2);
        }

        @Override // com.ironsource.InterfaceC3523N2
        /* renamed from: a */
        public void mo18932a(int i, String str) {
            AbstractC10379bz0.m10865q(str, "errorReason");
            this.f28869c.mo20318a(i, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3487L2(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0) {
        super(c4908b1, abstractC3377F0);
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        this.f28861e = c4908b1;
        this.f28862f = abstractC3377F0;
        C3505M2 c3505m2 = new C3505M2(c4908b1, abstractC3377F0);
        this.f28863g = c3505m2;
        this.f28864h = c3505m2.m19011b();
    }

    /* renamed from: b */
    private final void m18924b(JSONObject jSONObject) {
        int i;
        this.f28862f.m18253a(m18913a(jSONObject));
        try {
            if (jSONObject == null) {
                this.f28862f.m18255b(false);
                IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28861e, AbstractC8323vk.m35202m("loading configuration from auction response is null, using the following: ", this.f28862f.m18274w()), (String) null, 2, (Object) null));
                return;
            }
            try {
                if (jSONObject.has(C5142d.f36206x) && (i = jSONObject.getInt(C5142d.f36206x)) > 0) {
                    this.f28862f.m18252a(i);
                }
                if (jSONObject.has(C5142d.f36207y)) {
                    this.f28862f.m18254a(jSONObject.getBoolean(C5142d.f36207y));
                } else if (this.f28862f.mo17624b().m21764h() && C4957dc.f34873x.m21537d().mo20259h().mo18092n()) {
                    AbstractC3377F0 abstractC3377F0 = this.f28862f;
                    abstractC3377F0.m18252a(Math.max(2, abstractC3377F0.m18263l()));
                }
                this.f28862f.m18255b(jSONObject.optBoolean(C5142d.f36208z, false));
                IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28861e, this.f28862f.m18274w(), (String) null, 2, (Object) null));
            } catch (JSONException e) {
                C3327C4.m17884d().m17887a(e);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("failed to update loading configuration for" + this.f28862f.mo17624b().m21756a() + " Error: " + e.getMessage());
                ironLog.verbose(C5413x0.m24624a(this.f28861e, this.f28862f.m18274w(), (String) null, 2, (Object) null));
            }
        } catch (Throwable th) {
            IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28861e, this.f28862f.m18274w(), (String) null, 2, (Object) null));
            throw th;
        }
    }

    /* renamed from: d */
    private final long m18925d() {
        InterfaceC3564P7 mo20259h = C4957dc.f34873x.m21537d().mo20259h();
        int i = a.f28866a[this.f28862f.mo17624b().m21756a().ordinal()];
        if (i == 1) {
            return mo20259h.mo18063E();
        }
        if (i != 2) {
            return 0L;
        }
        return mo20259h.mo18103y();
    }

    @Override // com.ironsource.AbstractC4924bh
    /* renamed from: a */
    public InterfaceC5277rd mo18926a() {
        return this.f28864h;
    }

    @Override // com.ironsource.AbstractC4924bh
    /* renamed from: a */
    public void mo18927a(InterfaceC3340D interfaceC3340D, InterfaceC4943ch interfaceC4943ch) {
        AbstractC10379bz0.m10865q(interfaceC3340D, "adInstanceFactory");
        AbstractC10379bz0.m10865q(interfaceC4943ch, "waterfallFetcherListener");
        b bVar = new b(interfaceC3340D, interfaceC4943ch);
        m18921a(bVar);
        this.f28865i = bVar;
    }

    /* renamed from: a */
    private final void m18921a(InterfaceC3523N2 interfaceC3523N2) {
        if (this.f28862f.m18257e().m18683q()) {
            new C5074jc(this.f28861e, this.f28863g).m22118a(interfaceC3523N2);
        } else {
            C3505M2.m19002a(this.f28863g, interfaceC3523N2, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m18916a(InterfaceC3340D interfaceC3340D, InterfaceC4943ch interfaceC4943ch, C3469K2 c3469k2) {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28861e, (String) null, (String) null, 3, (Object) null));
        C3361E2 c3361e2 = new C3361E2(c3469k2.m18776m(), c3469k2.m18781r(), c3469k2.m18780q(), c3469k2.m18777n(), "");
        if (!TextUtils.isEmpty(c3469k2.m18784u())) {
            this.f28861e.m24638f().m19313h().m18449a(c3469k2.m18783t(), c3469k2.m18784u());
        }
        m18924b(c3469k2.m18778o());
        C4962dh m21254a = m21254a(c3469k2.m18785v(), c3469k2.m18775l(), c3361e2, interfaceC3340D, c3469k2.m18782s());
        this.f28861e.m24638f().m19305a(new C5124m2(c3361e2));
        this.f28861e.m24638f().m19307b().m22073a(c3469k2.m18779p(), this.f28862f.m18274w() + ";wtf=" + m21254a.m21552c());
        this.f28861e.m24638f().m19307b().m22078c(m21254a.m21553d());
        m18923a(m21254a, interfaceC4943ch);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m18917a(InterfaceC3340D interfaceC3340D, InterfaceC4943ch interfaceC4943ch, C5247q2 c5247q2) {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28861e, "Auction failed (error " + c5247q2.m23448j() + " - " + c5247q2.m23449k() + ")", (String) null, 2, (Object) null));
        if (c5247q2.m23450l() != null) {
            m21255c();
        }
        boolean m18680n = this.f28862f.m18257e().m18680n();
        String m23533a = C5266r2.f37143a.m23533a(m18680n);
        C3361E2 c3361e2 = new C3361E2(m23533a, null, null, c5247q2.m23446h(), c5247q2.m23445g());
        C3562P5 m24638f = this.f28861e.m24638f();
        m24638f.m19305a(new C5124m2(c3361e2));
        m24638f.m19307b().m22072a(c5247q2.m23447i(), c5247q2.m23448j(), c5247q2.m23449k());
        if (m18680n) {
            m18915a(interfaceC3340D, interfaceC4943ch, c5247q2.m23446h(), c5247q2.m23445g(), m23533a);
        } else {
            m18922a(interfaceC4943ch);
        }
    }

    /* renamed from: a */
    private final void m18923a(C4962dh c4962dh, InterfaceC4943ch interfaceC4943ch) {
        this.f28861e.m21168h().m20225a(c4962dh);
        interfaceC4943ch.mo20319a(c4962dh);
    }

    /* renamed from: a */
    private final C3603Rb m18913a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has(C5142d.f36180B)) {
            return C3603Rb.f29739b.m19498a(jSONObject.optJSONObject(C5142d.f36180B));
        }
        return C3603Rb.f29739b.m19497a(m18925d());
    }

    /* renamed from: a */
    private final void m18915a(InterfaceC3340D interfaceC3340D, InterfaceC4943ch interfaceC4943ch, int i, String str, String str2) {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28861e, "Moving to fallback waterfall", (String) null, 2, (Object) null));
        new C3767ad(this.f28861e, this.f28862f).m20455a(interfaceC4943ch, i, str, str2, interfaceC3340D);
    }

    /* renamed from: a */
    private final void m18922a(InterfaceC4943ch interfaceC4943ch) {
        interfaceC4943ch.mo20318a(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill");
    }
}
