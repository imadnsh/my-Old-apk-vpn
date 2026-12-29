package com.ironsource.mediationsdk.demandOnly;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.C3310B5;
import com.ironsource.C3327C4;
import com.ironsource.C3415H2;
import com.ironsource.C3526N5;
import com.ironsource.C3745Z9;
import com.ironsource.C4957dc;
import com.ironsource.C5082k1;
import com.ironsource.C5399w5;
import com.ironsource.C5415x2;
import com.ironsource.InterfaceC4935c9;
import com.ironsource.InterfaceC5377v2;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.C5161e;
import com.ironsource.mediationsdk.C5164h;
import com.ironsource.mediationsdk.C5166j;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.C5156m;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5144a;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5145b;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.demandOnly.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5147d extends C5156m implements BannerSmashListener, InterfaceC5377v2 {

    /* renamed from: n */
    private C5399w5 f36266n;

    /* renamed from: o */
    private C5399w5 f36267o;

    /* renamed from: p */
    private String f36268p;

    /* renamed from: q */
    private String f36269q;

    /* renamed from: r */
    private C5415x2 f36270r;

    /* renamed from: s */
    private C5161e f36271s;

    /* renamed from: t */
    private ISDemandOnlyBannerLayout f36272t;

    /* renamed from: u */
    private final InterfaceC4935c9 f36273u;

    /* renamed from: v */
    private final InterfaceC4935c9.a f36274v;

    /* renamed from: com.ironsource.mediationsdk.demandOnly.d$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C5164h f36275a;

        public a(C5164h c5164h) {
            this.f36275a = c5164h;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5147d.this.m22605a(83500, (Object[][]) null);
            IronLog.INTERNAL.verbose("auction waterfallString = " + this.f36275a.m22771u());
            C5147d.this.m22605a(83510, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, this.f36275a.m22771u()}});
            Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            C5147d c5147d = C5147d.this;
            c5147d.f36271s.m22705a(applicationContext, this.f36275a, c5147d);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.d$b */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C5147d.this.m22693k());
            C5147d.this.m22606a(new IronSourceError(608, "load timed out"));
        }
    }

    public C5147d(String str, String str2, NetworkSettings networkSettings, long j, AbstractAdapter abstractAdapter, C5161e c5161e) {
        super(new C5082k1(networkSettings, networkSettings.getBannerSettings(), IronSource.EnumC5137a.BANNER), abstractAdapter);
        this.f36273u = C4957dc.m21521o0().mo20265s();
        this.f36274v = C4957dc.m21509f0().mo20166i();
        this.f36344f = j;
        this.f36268p = str;
        this.f36269q = str2;
        this.f36270r = new C5415x2();
        this.f36339a.initBannerForBidding(str, str2, this.f36341c, this);
        this.f36271s = c5161e;
    }

    /* renamed from: t */
    private boolean m22613t() {
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = this.f36272t;
        return iSDemandOnlyBannerLayout == null || iSDemandOnlyBannerLayout.isDestroyed();
    }

    /* renamed from: u */
    private void m22614u() {
        IronLog.INTERNAL.verbose();
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(m22621q()));
    }

    /* renamed from: v */
    private void m22615v() {
        this.f36345g = null;
        this.f36346h = null;
        this.f36270r = new C5415x2();
    }

    /* renamed from: w */
    private void m22616w() {
        IronLog.INTERNAL.verbose();
        m22682a(new b());
    }

    /* renamed from: a */
    public void m22619a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, InterfaceC5158o interfaceC5158o) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("state=" + m22693k());
        if (iSDemandOnlyBannerLayout == null) {
            m22605a(InterfaceC5145b.c.f36257e, new Object[][]{new Object[]{"reason", "bannerLayout is null | state: " + m22693k()}});
            return;
        }
        C5156m.a[] aVarArr = {C5156m.a.NOT_LOADED, C5156m.a.LOADED};
        C5156m.a aVar = C5156m.a.LOAD_IN_PROGRESS;
        C5156m.a m22679a = m22679a(aVarArr, aVar);
        if (m22679a == aVar || m22679a == C5156m.a.SHOW_IN_PROGRESS) {
            if (iSDemandOnlyBannerLayout.isDestroyed()) {
                m22605a(InterfaceC5145b.c.f36257e, new Object[][]{new Object[]{"reason", "bannerLayout is destroyed | state: " + m22693k()}});
                return;
            } else {
                String str = "banner layout in blocking state | state: " + m22693k();
                iSDemandOnlyBannerLayout.getListener().m19222a(m22694l(), new IronSourceError(619, str));
                m22605a(InterfaceC5145b.c.f36257e, new Object[][]{new Object[]{"reason", str}});
                return;
            }
        }
        m22615v();
        m22605a(3002, (Object[][]) null);
        if (iSDemandOnlyBannerLayout.isDestroyed()) {
            m22606a(new IronSourceError(610, "bannerLayout is destroyed"));
            return;
        }
        this.f36272t = iSDemandOnlyBannerLayout;
        if (!m22696n()) {
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadBannerForBidder in IAB flow must be called by bidder instances");
            m22605a(3300, (Object[][]) null);
            m22606a(buildLoadFailedError);
            return;
        }
        try {
            C5142d.a aVar2 = (C5142d.a) interfaceC5158o.mo22700a(new C3310B5());
            C3415H2 mo22599a = new InterfaceC5144a.a(aVar2.m22594h()).mo22599a(m22691h());
            if (mo22599a == null) {
                IronSourceError buildLoadFailedError2 = ErrorBuilder.buildLoadFailedError("loadBannerForBidder invalid enriched ADM");
                m22605a(3300, (Object[][]) null);
                m22606a(buildLoadFailedError2);
                return;
            }
            String m18516k = mo22599a.m18516k();
            if (m18516k == null) {
                ironLog.error("serverData is null");
                m22606a(new IronSourceError(618, "No available ad to load"));
                return;
            }
            m22688b(m18516k);
            m22680a(aVar2.m22587a());
            m22683a(aVar2.m22592f());
            m22605a(83302, (Object[][]) null);
            this.f36270r.m24643a(mo22599a.m18507b());
            this.f36266n = new C5399w5();
            m22616w();
            this.f36339a.initBannerForBidding(this.f36268p, this.f36269q, this.f36341c, this);
            this.f36339a.loadBannerForDemandOnlyForBidding(this.f36341c, m18516k, iSDemandOnlyBannerLayout, this);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            m22606a(ErrorBuilder.buildLoadFailedError("loadBannerForBidder: Exception= " + e.getMessage()));
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.C5156m
    /* renamed from: j */
    public Map<String, Object> mo22620j() {
        HashMap hashMap = new HashMap();
        try {
            if (m22613t()) {
                hashMap.put("reason", "banner is destroyed");
            } else {
                C5166j.m22794a(hashMap, this.f36272t.getSize());
            }
            AbstractAdapter abstractAdapter = this.f36339a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f36339a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            hashMap.put("spId", this.f36340b.m22146i());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f36340b.m22138a());
            hashMap.put(IronSourceConstants.EVENTS_DEMAND_ONLY, 1);
            if (m22697o()) {
                hashMap.put("isOneFlow", 1);
            }
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
            hashMap.put("instanceType", Integer.valueOf(this.f36340b.m22141d()));
            if (!TextUtils.isEmpty(this.f36345g)) {
                hashMap.put("auctionId", this.f36345g);
            }
            JSONObject jSONObject = this.f36346h;
            if (jSONObject != null && jSONObject.length() > 0) {
                hashMap.put("genericParams", this.f36346h);
            }
            if (!TextUtils.isEmpty(this.f36348j)) {
                hashMap.put("dynamicDemandSource", this.f36348j);
            }
            return hashMap;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("Instance: " + m22691h() + " " + e.getMessage());
            return hashMap;
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdClicked() {
        IronLog.INTERNAL.verbose("smash - " + m22623s());
        m22605a(3008, (Object[][]) null);
        if (m22613t()) {
            return;
        }
        this.f36272t.getListener().m19221a(m22694l());
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLeftApplication() {
        IronLog.INTERNAL.verbose("smash - " + m22623s());
        m22605a(InterfaceC5145b.b.f36250g, (Object[][]) null);
        if (m22613t()) {
            return;
        }
        this.f36272t.getListener().m19223b(m22694l());
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("smash - " + m22623s());
        m22605a(83300, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{"duration", Long.valueOf(C5399w5.m24564a(this.f36267o))}});
        m22606a(ironSourceError);
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        IronLog.INTERNAL.verbose("smash = " + m22623s());
        InterfaceC4935c9 interfaceC4935c9 = this.f36273u;
        IronSource.EnumC5137a enumC5137a = IronSource.EnumC5137a.BANNER;
        int mo21297a = interfaceC4935c9.mo21297a(enumC5137a);
        m22605a(InterfaceC5145b.c.f36256d, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(mo21297a)}, new Object[]{"duration", Long.valueOf(C5399w5.m24564a(this.f36267o))}});
        if (m22686a(C5156m.a.LOAD_IN_PROGRESS, C5156m.a.LOADED)) {
            m22698p();
            if (!m22613t()) {
                this.f36272t.m22598a(view, layoutParams);
            }
            m22605a(3005, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(mo21297a)}, new Object[]{"duration", Long.valueOf(C5399w5.m24564a(this.f36266n))}});
            this.f36274v.mo21299b(enumC5137a);
            m22608a(this.f36270r.m24646c(), IronSourceUtils.m23023a());
            if (m22613t()) {
                return;
            }
            this.f36272t.getListener().m19224c(m22694l());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenDismissed() {
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenPresented() {
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdShown() {
        if (m22686a(C5156m.a.LOADED, C5156m.a.SHOW_IN_PROGRESS)) {
            IronLog.INTERNAL.verbose("smash - " + m22623s());
            m22605a(3009, (Object[][]) null);
            m22608a(this.f36270r.m24642a(), IronSourceUtils.m23023a());
            if (m22613t()) {
                return;
            }
            this.f36272t.getListener().m19225d(m22694l());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitFailed(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("smash - " + m22623s() + " " + ironSourceError.toString());
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitSuccess() {
        IronLog.INTERNAL.verbose("smash - " + m22623s());
    }

    /* renamed from: q */
    public C5164h m22621q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m22691h());
        String str = "" + m22692i() + m22691h();
        C5164h c5164h = new C5164h(IronSource.EnumC5137a.BANNER);
        c5164h.m22742a(arrayList);
        c5164h.m22758f(str);
        c5164h.m22752d(m22694l());
        c5164h.m22747b(IronSourceUtils.m23071g());
        c5164h.m22744a(true);
        c5164h.m22750c(true);
        c5164h.m22735a(this.f36272t.getSize());
        return c5164h;
    }

    /* renamed from: r */
    public void m22622r() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        m22679a(new C5156m.a[]{C5156m.a.LOADED, C5156m.a.LOAD_IN_PROGRESS, C5156m.a.SHOW_IN_PROGRESS}, C5156m.a.NOT_LOADED);
        if (m22613t()) {
            ironLog.error("Banner is null or already destroyed and can't be used anymore");
            return;
        }
        m22698p();
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = this.f36272t;
        if (iSDemandOnlyBannerLayout != null) {
            iSDemandOnlyBannerLayout.m22597a();
        }
        this.f36272t = null;
        AbstractAdapter abstractAdapter = this.f36339a;
        if (abstractAdapter == null) {
            ironLog.error("can't destroy adapter. mAdapter == null");
        } else {
            abstractAdapter.destroyBanner(this.f36341c);
        }
        m22605a(3305, (Object[][]) null);
        ironLog.verbose("banner layout was destroyed. bannerId: " + m22694l());
    }

    /* renamed from: s */
    public String m22623s() {
        return this.f36340b.m22145h().isMultipleInstances() ? this.f36340b.m22145h().getProviderTypeForReflection() : this.f36340b.m22145h().getProviderName();
    }

    /* renamed from: c */
    private void m22610c(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (m22685a(C5156m.a.LOAD_IN_PROGRESS)) {
            if (str == null) {
                ironLog.verbose("serverData is null");
                m22606a(new IronSourceError(618, "No available ad to load"));
            } else {
                m22605a(83302, (Object[][]) null);
                this.f36267o = new C5399w5();
                this.f36339a.initBannerForBidding(this.f36268p, this.f36269q, this.f36341c, this);
                this.f36339a.loadBannerForDemandOnlyForBidding(this.f36341c, str, this.f36272t, this);
            }
        }
    }

    /* renamed from: a */
    public void m22618a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("state=" + m22693k());
        if (iSDemandOnlyBannerLayout == null) {
            m22605a(InterfaceC5145b.c.f36257e, new Object[][]{new Object[]{"reason", "bannerLayout is null | state: " + m22693k()}});
            return;
        }
        C5156m.a[] aVarArr = {C5156m.a.NOT_LOADED, C5156m.a.LOADED};
        C5156m.a aVar = C5156m.a.LOAD_IN_PROGRESS;
        C5156m.a m22679a = m22679a(aVarArr, aVar);
        if (m22679a != aVar && m22679a != C5156m.a.SHOW_IN_PROGRESS) {
            m22615v();
            m22605a(3002, (Object[][]) null);
            if (!m22697o()) {
                ironLog.verbose("can't load banner when isOneFlow = false");
                m22606a(new IronSourceError(1063, "Missing configuration settings"));
                return;
            }
            this.f36272t = iSDemandOnlyBannerLayout;
            this.f36266n = new C5399w5();
            m22616w();
            if (this.f36271s.m22712a()) {
                m22614u();
                return;
            } else {
                ironLog.verbose("can't load the banner the auction isn't enabled");
                m22606a(new IronSourceError(1063, "Missing server configuration"));
                return;
            }
        }
        if (iSDemandOnlyBannerLayout.isDestroyed()) {
            m22605a(InterfaceC5145b.c.f36257e, new Object[][]{new Object[]{"reason", "bannerLayout is destroyed | state: " + m22693k()}});
        } else {
            String str = "banner layout in blocking state | state: " + m22693k();
            iSDemandOnlyBannerLayout.getListener().m19222a(m22694l(), new IronSourceError(619, str));
            m22605a(InterfaceC5145b.c.f36257e, new Object[][]{new Object[]{"reason", str}});
        }
    }

    @Override // com.ironsource.InterfaceC5083k2
    /* renamed from: a */
    public void mo19014a(int i, String str, int i2, String str2, long j) {
        IronLog.INTERNAL.verbose("Auction failed. error " + i + " - " + str);
        this.f36345g = null;
        this.f36346h = null;
        m22605a(InterfaceC5145b.c.f36259g, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i)}, new Object[]{"reason", str}, new Object[]{"duration", Long.valueOf(j)}, new Object[]{IronSourceConstants.EVENTS_EXT1, m22693k()}});
        if (m22685a(C5156m.a.LOAD_IN_PROGRESS)) {
            m22606a(new IronSourceError(621, "No available ad to load"));
        }
    }

    @Override // com.ironsource.InterfaceC5083k2
    /* renamed from: a */
    public void mo19015a(List<C3415H2> list, String str, C3415H2 c3415h2, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2) {
        IronLog.INTERNAL.error("onAuctionSuccess - Deprecated: Please use onAuctionSuccess(AuctionDataUtils.AuctionData auctionData, int auctionTrial, long elapsedTime, int troubleshootingErrorCode, String troubleshootingErrorMessage)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22606a(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("error = " + ironSourceError.getErrorMessage() + " smash - " + m22623s());
        if (m22686a(C5156m.a.LOAD_IN_PROGRESS, C5156m.a.NOT_LOADED)) {
            m22698p();
            m22607a(ironSourceError, C5399w5.m24564a(this.f36266n));
            m22608a(this.f36270r.m24644b(), IronSourceUtils.m23023a());
            if (m22613t()) {
                return;
            }
            this.f36272t.getListener().m19222a(m22694l(), ironSourceError);
        }
    }

    /* renamed from: a */
    private void m22607a(IronSourceError ironSourceError, long j) {
        if (ironSourceError.getErrorCode() == 606) {
            m22605a(3306, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"duration", Long.valueOf(j)}});
        } else {
            m22605a(3300, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{"duration", Long.valueOf(j)}});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22605a(int i, Object[][] objArr) {
        Map<String, Object> mo22620j = mo22620j();
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    if (objArr2[1] != null) {
                        mo22620j.put(objArr2[0].toString(), objArr2[1]);
                    }
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
        C3745Z9.m20353i().mo17760a(new C3526N5(i, new JSONObject(mo22620j)));
    }

    /* renamed from: a */
    private void m22608a(List<String> list, String str) {
        m22681a(list, m22691h(), m22692i(), this.f36348j, str);
    }

    @Override // com.ironsource.InterfaceC5377v2
    /* renamed from: a */
    public void mo22617a(C5142d.a aVar, int i, long j, int i2, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        this.f36345g = aVar.m22587a();
        this.f36346h = aVar.m22592f();
        InterfaceC5144a.a aVar2 = new InterfaceC5144a.a(aVar.m22594h());
        if (!TextUtils.isEmpty(str)) {
            m22605a(88002, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i2)}, new Object[]{"reason", str}});
        }
        m22605a(InterfaceC5145b.c.f36260h, new Object[][]{new Object[]{"duration", Long.valueOf(j)}});
        m22605a(InterfaceC5145b.c.f36262j, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, aVar2.mo22601b()}});
        if (m22685a(C5156m.a.LOAD_IN_PROGRESS)) {
            if (aVar2.isEmpty()) {
                IronSourceError ironSourceError = new IronSourceError(3306, "There is no available ad to load");
                ironLog.error("loadBanner - empty waterfall");
                m22606a(ironSourceError);
                return;
            }
            C3415H2 c3415h2 = aVar2.get(0);
            this.f36270r.m24643a(c3415h2.m18507b());
            this.f36270r.m24647c(c3415h2.m18513h());
            this.f36270r.m24645b(c3415h2.m18512g());
            String m18516k = c3415h2.m18516k();
            m22688b(m18516k);
            m22610c(m18516k);
        }
    }
}
