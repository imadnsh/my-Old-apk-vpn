package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.C3289A2;
import com.ironsource.C3310B5;
import com.ironsource.C3327C4;
import com.ironsource.C3415H2;
import com.ironsource.C3526N5;
import com.ironsource.C3745Z9;
import com.ironsource.C4957dc;
import com.ironsource.C5082k1;
import com.ironsource.C5399w5;
import com.ironsource.C5415x2;
import com.ironsource.EnumC3544O5;
import com.ironsource.InterfaceC4935c9;
import com.ironsource.InterfaceC5377v2;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.C5161e;
import com.ironsource.mediationsdk.C5164h;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.C5156m;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5144a;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5148e;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5157n;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5159p;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.demandOnly.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5150g extends C5156m implements InterfaceC5157n.a, InterstitialSmashListener, InterfaceC5377v2 {

    /* renamed from: n */
    private C5399w5 f36292n;

    /* renamed from: o */
    private C5399w5 f36293o;

    /* renamed from: p */
    private ISDemandOnlyInterstitialListener f36294p;

    /* renamed from: q */
    private C5415x2 f36295q;

    /* renamed from: r */
    private C5161e f36296r;

    /* renamed from: s */
    private InterfaceC5159p f36297s;

    /* renamed from: t */
    private final InterfaceC4935c9 f36298t;

    /* renamed from: u */
    private final InterfaceC4935c9.a f36299u;

    /* renamed from: com.ironsource.mediationsdk.demandOnly.g$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C5150g.this.m22693k());
            C5150g.this.m22639a(new IronSourceError(1052, "load timed out"));
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.g$b */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C5150g.this.m22693k());
            C5150g.this.m22639a(new IronSourceError(1052, "load timed out"));
        }
    }

    public C5150g(String str, String str2, NetworkSettings networkSettings, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener, long j, AbstractAdapter abstractAdapter, C5161e c5161e) {
        super(new C5082k1(networkSettings, networkSettings.getInterstitialSettings(), IronSource.EnumC5137a.INTERSTITIAL), abstractAdapter);
        this.f36297s = new InterfaceC5159p.b();
        this.f36298t = C4957dc.m21521o0().mo20265s();
        this.f36299u = C4957dc.m21509f0().mo20166i();
        this.f36294p = iSDemandOnlyInterstitialListener;
        this.f36344f = j;
        this.f36296r = c5161e;
        this.f36339a.initInterstitial(str, str2, this.f36341c, this);
    }

    /* renamed from: c */
    private void m22631c(InterfaceC5158o interfaceC5158o) {
        this.f36292n = new C5399w5();
        m22682a(new a());
        if (!m22696n()) {
            m22639a(new IronSourceError(InterfaceC5148e.a.f36288k, "loadInterstitialWithAdm: must be called by bidder instance"));
            return;
        }
        try {
            C5142d.a aVar = (C5142d.a) interfaceC5158o.mo22700a(new C3310B5());
            C3415H2 mo22599a = new InterfaceC5144a.a(aVar.m22594h()).mo22599a(m22691h());
            if (mo22599a == null) {
                IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadInterstitialWithAdm invalid enriched adm");
                m22628a(EnumC3544O5.f29085B1, (Object[][]) null);
                m22639a(buildLoadFailedError);
                return;
            }
            String m18516k = mo22599a.m18516k();
            if (m18516k == null) {
                IronLog.INTERNAL.error("serverData is null");
                m22639a(new IronSourceError(InterfaceC5148e.a.f36286i, "No available ad to load"));
                return;
            }
            m22688b(m18516k);
            m22680a(aVar.m22587a());
            m22683a(aVar.m22592f());
            m22628a(EnumC3544O5.f29272Y4, (Object[][]) null);
            this.f36295q.m24643a(mo22599a.m18507b());
            this.f36293o = new C5399w5();
            this.f36339a.loadInterstitialForBidding(this.f36341c, null, m18516k, this);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            m22639a(ErrorBuilder.buildLoadFailedError("loadInterstitialWithAdm: Exception= " + e.getMessage()));
        }
    }

    /* renamed from: q */
    private C5164h m22633q() {
        String str = m22692i() + m22691h();
        C5164h c5164h = new C5164h(this.f36351m);
        c5164h.m22747b(IronSourceUtils.m23071g());
        c5164h.m22744a(true);
        c5164h.m22750c(true);
        c5164h.m22758f(str);
        c5164h.m22752d(m22694l());
        c5164h.m22733a(this.f36298t.mo21297a(this.f36351m));
        C3289A2 c3289a2 = new C3289A2(m22691h(), false);
        c3289a2.m17571a(this.f36297s.value());
        Map<String, Object> interstitialBiddingData = this.f36339a.getInterstitialBiddingData(this.f36341c, IronSourceNetworkBridge.jsonObjectInit());
        if (interstitialBiddingData != null) {
            c3289a2.m17574b(interstitialBiddingData);
        }
        c5164h.m22734a(c3289a2);
        return c5164h;
    }

    /* renamed from: r */
    private void m22634r() {
        this.f36293o = new C5399w5();
        this.f36339a.loadInterstitial(this.f36341c, null, this);
    }

    /* renamed from: s */
    private void m22635s() {
        if (!this.f36296r.m22712a()) {
            IronLog.INTERNAL.verbose("can't load the interstitial the auction isn't enabled");
            m22639a(new IronSourceError(1063, "Missing server configuration"));
            return;
        }
        m22628a(EnumC3544O5.f29169L5, (Object[][]) null);
        C5164h m22633q = m22633q();
        IronLog.INTERNAL.verbose("auction waterfallString = " + m22633q.m22771u());
        m22628a(EnumC3544O5.f29177M5, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, m22633q.m22771u()}});
        this.f36296r.m22705a(ContextProvider.getInstance().getApplicationContext(), m22633q, this);
    }

    /* renamed from: t */
    private void m22636t() {
        this.f36345g = null;
        this.f36346h = null;
        this.f36348j = null;
        this.f36295q = new C5415x2();
    }

    /* renamed from: u */
    private void m22637u() {
        this.f36292n = new C5399w5();
        m22682a(new b());
        if (m22696n()) {
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadInterstitial must be called by non bidder instances");
            m22628a(EnumC3544O5.f29085B1, (Object[][]) null);
            m22639a(buildLoadFailedError);
        } else if (m22697o()) {
            m22635s();
        } else {
            m22634r();
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5157n.a
    /* renamed from: a */
    public void mo22638a(InterfaceC5158o interfaceC5158o) {
        IronLog.INTERNAL.verbose("state=" + m22693k());
        C5156m.a aVar = C5156m.a.NOT_LOADED;
        C5156m.a aVar2 = C5156m.a.LOADED;
        C5156m.a aVar3 = C5156m.a.LOAD_IN_PROGRESS;
        C5156m.a m22679a = m22679a(new C5156m.a[]{aVar, aVar2}, aVar3);
        if (m22679a != aVar && m22679a != aVar2) {
            m22639a(new IronSourceError(1050, m22679a == aVar3 ? "load already in progress" : "cannot load because show is in progress"));
            return;
        }
        m22636t();
        m22628a(EnumC3544O5.f29347h1, (Object[][]) null);
        m22631c(interfaceC5158o);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5157n.a
    /* renamed from: b */
    public void mo22641b() {
        IronLog.INTERNAL.verbose("state=" + m22693k());
        C5156m.a aVar = C5156m.a.NOT_LOADED;
        C5156m.a aVar2 = C5156m.a.LOADED;
        C5156m.a aVar3 = C5156m.a.LOAD_IN_PROGRESS;
        C5156m.a m22679a = m22679a(new C5156m.a[]{aVar, aVar2}, aVar3);
        if (m22679a != aVar && m22679a != aVar2) {
            this.f36294p.onInterstitialAdLoadFailed(m22694l(), new IronSourceError(1050, m22679a == aVar3 ? "load already in progress" : "cannot load because show is in progress"));
            return;
        }
        m22636t();
        m22628a(EnumC3544O5.f29347h1, (Object[][]) null);
        m22637u();
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5157n.a
    /* renamed from: e */
    public void mo22642e() {
        IronLog.INTERNAL.verbose("instanceName = " + m22691h() + ", state=" + m22693k());
        m22628a(EnumC3544O5.f29093C1, (Object[][]) null);
        C5156m.a aVar = C5156m.a.LOADED;
        C5156m.a aVar2 = C5156m.a.SHOW_IN_PROGRESS;
        if (m22686a(aVar, aVar2)) {
            this.f36339a.showInterstitial(this.f36341c, this);
        } else {
            onInterstitialAdShowFailed(m22685a(aVar2) ? new IronSourceError(1064, "showInterstitial error: can't show ad while an ad is already showing") : m22685a(C5156m.a.LOAD_IN_PROGRESS) ? new IronSourceError(1065, "showInterstitial error: can't show ad while an ad is loading") : new IronSourceError(1066, "showInterstitial error: no available ads to show"));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m22691h());
        m22628a(EnumC3544O5.f29383l1, new Object[0][]);
        this.f36294p.onInterstitialAdClicked(m22694l());
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdClosed() {
        m22687b(C5156m.a.NOT_LOADED);
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m22691h());
        m22628a(EnumC3544O5.f29109E1, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(this.f36298t.mo21297a(this.f36351m))}});
        this.f36299u.mo21299b(this.f36351m);
        this.f36294p.onInterstitialAdClosed(m22694l());
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.getErrorMessage() + " instance name= " + m22691h() + " state=" + m22693k());
        m22628a(EnumC3544O5.f29464u5, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{"duration", Long.valueOf(C5399w5.m24564a(this.f36293o))}});
        m22639a(ironSourceError);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdOpened() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m22691h());
        m22628a(EnumC3544O5.f29374k1, new Object[0][]);
        m22630a(this.f36295q.m24642a(), IronSourceUtils.m23023a());
        this.f36294p.onInterstitialAdOpened(m22694l());
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdReady() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m22691h() + " state=" + m22693k());
        m22698p();
        m22628a(EnumC3544O5.f29280Z4, new Object[][]{new Object[]{"duration", Long.valueOf(C5399w5.m24564a(this.f36293o))}});
        if (m22686a(C5156m.a.LOAD_IN_PROGRESS, C5156m.a.LOADED)) {
            m22628a(EnumC3544O5.f29356i1, new Object[][]{new Object[]{"duration", Long.valueOf(C5399w5.m24564a(this.f36292n))}});
            m22630a(this.f36295q.m24646c(), IronSourceUtils.m23023a());
            this.f36294p.onInterstitialAdReady(m22694l());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.toString() + " instance name= " + m22691h() + " state=" + m22693k());
        m22687b(C5156m.a.NOT_LOADED);
        m22628a(EnumC3544O5.f29101D1, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        this.f36294p.onInterstitialAdShowFailed(m22694l(), ironSourceError);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdShowSucceeded() {
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdVisible() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m22691h());
        m22628a(EnumC3544O5.f29133H1, new Object[0][]);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialInitSuccess() {
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5157n.a
    /* renamed from: a */
    public boolean mo22640a() {
        EnumC3544O5 enumC3544O5;
        boolean z = false;
        if (!m22685a(C5156m.a.LOADED)) {
            m22628a(EnumC3544O5.f29149J1, (Object[][]) null);
            return false;
        }
        try {
            z = this.f36339a.isInterstitialReady(this.f36341c);
            if (z) {
                enumC3544O5 = EnumC3544O5.f29141I1;
            } else {
                enumC3544O5 = EnumC3544O5.f29149J1;
            }
            m22628a(enumC3544O5, (Object[][]) null);
            return z;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("exception=" + e.getMessage());
            return z;
        }
    }

    /* renamed from: a */
    public void m22639a(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("instanceName = " + m22691h() + ", error = " + ironSourceError.getErrorMessage());
        m22698p();
        if (m22686a(C5156m.a.LOAD_IN_PROGRESS, C5156m.a.NOT_LOADED)) {
            m22629a(ironSourceError, C5399w5.m24564a(this.f36292n));
            m22630a(this.f36295q.m24644b(), IronSourceUtils.m23023a());
            this.f36294p.onInterstitialAdLoadFailed(m22694l(), ironSourceError);
        }
    }

    /* renamed from: a */
    private void m22628a(EnumC3544O5 enumC3544O5, Object[][] objArr) {
        Map<String, Object> mo22620j = mo22620j();
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    mo22620j.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error("Exception: " + Log.getStackTraceString(e));
            }
        }
        C3745Z9.m20353i().mo17760a(new C3526N5(enumC3544O5, new JSONObject(mo22620j)));
    }

    /* renamed from: c */
    private void m22632c(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (m22685a(C5156m.a.LOAD_IN_PROGRESS)) {
            if (str == null) {
                ironLog.verbose("serverData is null");
                m22639a(new IronSourceError(InterfaceC5148e.a.f36286i, "No available ad to load"));
            } else {
                m22628a(EnumC3544O5.f29272Y4, (Object[][]) null);
                this.f36339a.loadInterstitialForBidding(this.f36341c, null, str, this);
            }
        }
    }

    /* renamed from: a */
    private void m22629a(IronSourceError ironSourceError, long j) {
        if (ironSourceError.getErrorCode() == 1158) {
            m22628a(EnumC3544O5.f29157K1, new Object[][]{new Object[]{"duration", Long.valueOf(j)}, new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}});
        } else {
            m22628a(EnumC3544O5.f29085B1, new Object[][]{new Object[]{"duration", Long.valueOf(j)}, new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        }
    }

    /* renamed from: a */
    private void m22630a(List<String> list, String str) {
        m22681a(list, m22691h(), m22692i(), this.f36348j, str);
    }

    @Override // com.ironsource.InterfaceC5377v2
    /* renamed from: a */
    public void mo22617a(C5142d.a aVar, int i, long j, int i2, String str) {
        String str2;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        this.f36345g = aVar.m22587a();
        this.f36346h = aVar.m22592f();
        this.f36297s = aVar.m22586a(m22694l());
        InterfaceC5144a.a aVar2 = new InterfaceC5144a.a(aVar.m22594h());
        if (!aVar2.isEmpty()) {
            C3415H2 c3415h2 = aVar2.get(0);
            this.f36295q.m24643a(c3415h2.m18507b());
            this.f36295q.m24647c(c3415h2.m18513h());
            this.f36295q.m24645b(c3415h2.m18512g());
            str2 = c3415h2.m18516k();
            m22688b(str2);
        } else {
            str2 = "";
        }
        if (!TextUtils.isEmpty(str)) {
            m22628a(EnumC3544O5.f29258W6, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i2)}, new Object[]{"reason", str}});
        }
        m22628a(EnumC3544O5.f29097C5, new Object[][]{new Object[]{"duration", Long.valueOf(j)}});
        m22628a(EnumC3544O5.f29105D5, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, aVar2.mo22601b()}});
        if (m22685a(C5156m.a.LOAD_IN_PROGRESS)) {
            if (aVar2.isEmpty()) {
                IronSourceError ironSourceError = new IronSourceError(1158, "There is no available ad to load");
                ironLog.error("interstitial - empty waterfall");
                m22639a(ironSourceError);
                return;
            }
            m22632c(str2);
        }
    }

    @Override // com.ironsource.InterfaceC5083k2
    /* renamed from: a */
    public void mo19015a(List<C3415H2> list, String str, C3415H2 c3415h2, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2) {
        IronLog.INTERNAL.error("Deprecated: Please use onAuctionSuccess(AuctionDataUtils.AuctionData auctionData, int auctionTrial, long elapsedTime, int troubleshootingErrorCode, String troubleshootingErrorMessage)");
    }

    @Override // com.ironsource.InterfaceC5083k2
    /* renamed from: a */
    public void mo19014a(int i, String str, int i2, String str2, long j) {
        IronLog.INTERNAL.verbose("error " + i + " - " + str);
        this.f36345g = null;
        this.f36346h = null;
        m22628a(EnumC3544O5.f29089B5, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i)}, new Object[]{"reason", str}, new Object[]{"duration", Long.valueOf(j)}, new Object[]{IronSourceConstants.EVENTS_EXT1, m22693k()}});
        if (m22685a(C5156m.a.LOAD_IN_PROGRESS)) {
            m22639a(new IronSourceError(InterfaceC5148e.a.f36287j, "No available ad to load"));
        }
    }
}
