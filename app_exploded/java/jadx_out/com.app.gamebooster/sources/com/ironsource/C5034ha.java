package com.ironsource;

import android.content.Context;
import com.ironsource.C5115lf;
import com.ironsource.InterfaceC3681W;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC7626li;
import p000.C12979rv0;
import p000.InterfaceC12816qv0;
import p000.RunnableC12808qs1;
import p000.Zn2;

/* renamed from: com.ironsource.ha */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5034ha {

    /* renamed from: a */
    public static final C5034ha f35177a = new C5034ha();

    /* renamed from: b */
    private static final C3350D9 f35178b = new C3350D9();

    /* renamed from: com.ironsource.ha$a */
    public static final class a implements InterfaceC12816qv0 {
        @Override // p000.InterfaceC12816qv0
        public void onInitFailed(IronSourceError ironSourceError) {
            AbstractC10379bz0.m10865q(ironSourceError, "error");
        }

        @Override // p000.InterfaceC12816qv0
        public void onInitSuccess() {
        }
    }

    private C5034ha() {
    }

    /* renamed from: b */
    public final void m21925b(boolean z) {
        m21919a(z);
        new C3461Jc().m18716a(z);
    }

    /* renamed from: com.ironsource.ha$b */
    public static final class b implements InterfaceC3553Oe {

        /* renamed from: a */
        final /* synthetic */ Context f35179a;

        /* renamed from: b */
        final /* synthetic */ C5399w5 f35180b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC12816qv0 f35181c;

        public b(Context context, C5399w5 c5399w5, InterfaceC12816qv0 interfaceC12816qv0) {
            this.f35179a = context;
            this.f35180b = c5399w5;
            this.f35181c = interfaceC12816qv0;
        }

        @Override // com.ironsource.InterfaceC3553Oe
        /* renamed from: a */
        public void mo18645a(C3427He c3427He) {
            AbstractC10379bz0.m10865q(c3427He, "sdkConfig");
            C5034ha.f35177a.m21911a(this.f35179a, c3427He.m18539d(), this.f35180b, this.f35181c);
        }

        @Override // com.ironsource.InterfaceC3553Oe
        /* renamed from: a */
        public void mo18646a(C3463Je c3463Je) {
            AbstractC10379bz0.m10865q(c3463Je, "error");
            C5034ha.f35177a.m21917a(this.f35181c, this.f35180b, c3463Je);
        }
    }

    /* renamed from: a */
    public final void m21923a(Context context, C12979rv0 c12979rv0, InterfaceC12816qv0 interfaceC12816qv0) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c12979rv0, "initRequest");
        AbstractC10379bz0.m10865q(interfaceC12816qv0, "initializationListener");
        IronLog.API.info("IronSourceAds.init() appkey: " + c12979rv0.f56550a + ", legacyAdFormats: " + c12979rv0.f56551b + ", context: " + context.getClass().getSimpleName());
        f35178b.m18121a(new RunnableC12808qs1(c12979rv0, context, interfaceC12816qv0, 21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m21918a(C12979rv0 c12979rv0, Context context, InterfaceC12816qv0 interfaceC12816qv0) {
        C5399w5 c5399w5 = new C5399w5();
        C3714Xe.f30197a.m20213c(context, new C3589Qe(c12979rv0.f56550a, null, AbstractC7626li.m32279Q0(f35178b.m18122a(c12979rv0.f56551b)), 2, null), new b(context, c5399w5, interfaceC12816qv0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m21911a(Context context, C5115lf c5115lf, C5399w5 c5399w5, InterfaceC12816qv0 interfaceC12816qv0) {
        String m22935n = C5176p.m22887g().m22935n();
        C5273r9 m22337g = c5115lf.m22337g();
        AbstractC10379bz0.m10864p(m22337g, "getInitialConfiguration(...)");
        NetworkSettings m21543b = c5115lf.m22342l().m21543b("IronSource");
        AbstractC10379bz0.m10864p(m21543b, "getProviderSettings(...)");
        JSONObject interstitialSettings = m21543b.getInterstitialSettings();
        AbstractC10379bz0.m10864p(interstitialSettings, "getInterstitialSettings(...)");
        m22337g.m23556a(new InterfaceC3681W.a(interstitialSettings, C4957dc.f34873x.m21537d().mo20259h()));
        m22337g.m23557a(ConfigFile.getConfigFile().getPluginType());
        m22337g.m23560b(m22935n);
        new C3717Y(new C3497Lc()).mo20150a(context, m22337g, new a());
        m21915a(c5115lf, c5399w5, interfaceC12816qv0);
    }

    /* renamed from: a */
    private final void m21915a(C5115lf c5115lf, C5399w5 c5399w5, InterfaceC12816qv0 interfaceC12816qv0) {
        C4909b2 m19527e;
        C3611S1 m21362b = c5115lf.m22334c().m21362b();
        new C4976ec().m21601a((m21362b == null || (m19527e = m21362b.m19527e()) == null) ? null : m19527e.m21176b(), true);
        String m22935n = C5176p.m22887g().m22935n();
        C3371Ec m18227a = C3371Ec.f28340e.m18227a();
        m18227a.m18220a(c5115lf.m22342l());
        m18227a.m18219a(c5115lf.m22334c());
        AbstractC10379bz0.m10862n(m22935n);
        m18227a.m18221a(m22935n);
        m18227a.m18226g();
        long m24564a = C5399w5.m24564a(c5399w5);
        C3350D9 c3350d9 = f35178b;
        C5115lf.a m22339i = c5115lf.m22339i();
        AbstractC10379bz0.m10864p(m22339i, "getOrigin(...)");
        c3350d9.m18119a(m24564a, m22339i);
        c3350d9.m18124b(new Zn2(interfaceC12816qv0, 25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m21916a(InterfaceC12816qv0 interfaceC12816qv0) {
        IronLog.CALLBACK.info("InitListener.onInitSuccess()");
        if (interfaceC12816qv0 != null) {
            interfaceC12816qv0.onInitSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m21917a(InterfaceC12816qv0 interfaceC12816qv0, C5399w5 c5399w5, C3463Je c3463Je) {
        long m24564a = C5399w5.m24564a(c5399w5);
        C3350D9 c3350d9 = f35178b;
        C3463Je m18123b = c3350d9.m18123b(c3463Je);
        c3350d9.m18120a(m18123b, m24564a);
        c3350d9.m18124b(new RunnableC12808qs1(c3463Je, interfaceC12816qv0, m18123b, 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m21912a(C3463Je c3463Je, InterfaceC12816qv0 interfaceC12816qv0, C3463Je c3463Je2) {
        IronLog.CALLBACK.info("InitListener.onInitFailed() error " + c3463Je);
        if (interfaceC12816qv0 != null) {
            interfaceC12816qv0.onInitFailed(f35178b.m18117a(c3463Je2));
        }
    }

    /* renamed from: a */
    private final void m21919a(boolean z) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put(IronSourceConstants.EVENTS_EXT1, String.valueOf(z));
        C4957dc.f34873x.m21537d().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29327f, jsonObjectInit));
    }

    /* renamed from: a */
    public final void m21924a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(str2, "value");
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        C5176p.m22887g().m22913a(str, arrayList);
    }
}
