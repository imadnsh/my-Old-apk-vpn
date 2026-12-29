package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.C3289A2;
import com.ironsource.C3301Ae;
import com.ironsource.C3310B5;
import com.ironsource.C3327C4;
import com.ironsource.C3336Cd;
import com.ironsource.C3415H2;
import com.ironsource.C3526N5;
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
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.C5156m;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5144a;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5153j;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5157n;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5159p;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.json.JSONObject;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.mediationsdk.demandOnly.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5155l extends C5156m implements InterfaceC5157n.b, RewardedVideoSmashListener, InterfaceC5377v2 {

    /* renamed from: n */
    private C5399w5 f36330n;

    /* renamed from: o */
    private C5399w5 f36331o;

    /* renamed from: p */
    private ISDemandOnlyRewardedVideoListener f36332p;

    /* renamed from: q */
    private C5415x2 f36333q;

    /* renamed from: r */
    private C5161e f36334r;

    /* renamed from: s */
    private InterfaceC5159p f36335s;

    /* renamed from: t */
    private final InterfaceC4935c9 f36336t;

    /* renamed from: u */
    private final InterfaceC4935c9.a f36337u;

    /* renamed from: com.ironsource.mediationsdk.demandOnly.l$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C5155l.this.m22693k());
            C5155l.this.m22674a(new IronSourceError(1055, "load timed out"));
        }
    }

    public C5155l(String str, String str2, NetworkSettings networkSettings, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener, long j, AbstractAdapter abstractAdapter, C5161e c5161e) {
        super(new C5082k1(networkSettings, networkSettings.getRewardedVideoSettings(), IronSource.EnumC5137a.REWARDED_VIDEO), abstractAdapter);
        this.f36335s = new InterfaceC5159p.b();
        this.f36336t = C4957dc.m21521o0().mo20265s();
        this.f36337u = C4957dc.m21509f0().mo20166i();
        this.f36332p = iSDemandOnlyRewardedVideoListener;
        this.f36344f = j;
        this.f36334r = c5161e;
        this.f36339a.initRewardedVideoForDemandOnly(str, str2, this.f36341c, this);
    }

    /* renamed from: c */
    private void m22665c(InterfaceC5158o interfaceC5158o) {
        this.f36330n = new C5399w5();
        m22682a(m22669s());
        if (!m22696n()) {
            m22674a(new IronSourceError(InterfaceC5153j.a.f36326k, "loadRewardedVideoWithAdm: must be called by bidder instance"));
            return;
        }
        try {
            C5142d.a aVar = (C5142d.a) interfaceC5158o.mo22700a(new C3310B5());
            C3415H2 mo22599a = new InterfaceC5144a.a(aVar.m22594h()).mo22599a(m22691h());
            if (mo22599a == null) {
                IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadRewardedVideoWithAdm invalid enriched adm");
                m22662a(EnumC3544O5.f29467v0, (Object[][]) null);
                m22674a(buildLoadFailedError);
                return;
            }
            String m18516k = mo22599a.m18516k();
            if (m18516k == null) {
                IronLog.INTERNAL.error("serverData is null");
                m22674a(new IronSourceError(1062, "No available ad to load"));
                return;
            }
            m22688b(m18516k);
            m22680a(aVar.m22587a());
            m22683a(aVar.m22592f());
            m22662a(EnumC3544O5.f29287a4, (Object[][]) null);
            this.f36333q.m24643a(mo22599a.m18507b());
            this.f36331o = new C5399w5();
            this.f36339a.loadRewardedVideoForBidding(this.f36341c, null, m18516k, this);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            m22674a(ErrorBuilder.buildLoadFailedError("loadRewardedVideoWithAdm: Exception= " + e.getMessage()));
        }
    }

    /* renamed from: q */
    private IronSourceError m22667q() {
        return m22685a(C5156m.a.SHOW_IN_PROGRESS) ? new IronSourceError(1067, "showRewardedVideo error: can't show ad while an ad is already showing") : m22685a(C5156m.a.LOAD_IN_PROGRESS) ? new IronSourceError(1068, "showRewardedVideo error: can't show ad while an ad is loading") : new IronSourceError(1069, "showRewardedVideo error: no available ads to show");
    }

    /* renamed from: r */
    private C5164h m22668r() {
        String str = m22692i() + m22691h();
        C5164h c5164h = new C5164h(this.f36351m);
        c5164h.m22747b(IronSourceUtils.m23071g());
        c5164h.m22744a(true);
        c5164h.m22750c(true);
        c5164h.m22758f(str);
        c5164h.m22752d(m22694l());
        c5164h.m22733a(this.f36336t.mo21297a(this.f36351m));
        C3289A2 c3289a2 = new C3289A2(m22691h(), false);
        c3289a2.m17571a(this.f36335s.value());
        Map<String, Object> rewardedVideoBiddingData = this.f36339a.getRewardedVideoBiddingData(this.f36341c, IronSourceNetworkBridge.jsonObjectInit());
        if (rewardedVideoBiddingData != null) {
            c3289a2.m17574b(rewardedVideoBiddingData);
        }
        c5164h.m22734a(c3289a2);
        return c5164h;
    }

    /* renamed from: s */
    private TimerTask m22669s() {
        return new a();
    }

    /* renamed from: t */
    private void m22670t() {
        this.f36331o = new C5399w5();
        this.f36339a.loadRewardedVideo(this.f36341c, null, this);
    }

    /* renamed from: u */
    private void m22671u() {
        if (!this.f36334r.m22712a()) {
            IronLog.INTERNAL.verbose("can't load the rewarded video the auction isn't enabled");
            m22674a(new IronSourceError(1063, "Missing server configuration"));
            return;
        }
        m22662a(EnumC3544O5.f29232T4, (Object[][]) null);
        C5164h m22668r = m22668r();
        IronLog.INTERNAL.verbose("auction waterfallString = " + m22668r.m22771u());
        m22662a(EnumC3544O5.f29240U4, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, m22668r.m22771u()}});
        this.f36334r.m22705a(ContextProvider.getInstance().getApplicationContext(), m22668r, this);
    }

    /* renamed from: v */
    private void m22672v() {
        this.f36345g = null;
        this.f36346h = null;
        this.f36348j = null;
        this.f36333q = new C5415x2();
    }

    /* renamed from: w */
    private void m22673w() {
        this.f36330n = new C5399w5();
        m22682a(m22669s());
        if (m22696n()) {
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadRewardedVideo must be called by non bidder instances");
            m22662a(EnumC3544O5.f29467v0, (Object[][]) null);
            m22674a(buildLoadFailedError);
        } else if (m22697o()) {
            m22671u();
        } else {
            m22670t();
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5157n.b
    /* renamed from: a */
    public boolean mo22675a() {
        boolean z = false;
        if (!m22685a(C5156m.a.LOADED)) {
            m22662a(EnumC3544O5.f29124G0, (Object[][]) null);
            return false;
        }
        try {
            z = this.f36339a.isRewardedVideoAvailable(this.f36341c);
            m22662a(z ? EnumC3544O5.f29116F0 : EnumC3544O5.f29124G0, (Object[][]) null);
            return z;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("exception=" + e.getMessage());
            return z;
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5157n.b
    /* renamed from: b */
    public void mo22676b(InterfaceC5158o interfaceC5158o) {
        IronLog.INTERNAL.verbose("state=" + m22693k());
        C5156m.a aVar = C5156m.a.NOT_LOADED;
        C5156m.a aVar2 = C5156m.a.LOADED;
        C5156m.a aVar3 = C5156m.a.LOAD_IN_PROGRESS;
        C5156m.a m22679a = m22679a(new C5156m.a[]{aVar, aVar2}, aVar3);
        if (m22679a != aVar && m22679a != aVar2) {
            m22674a(new IronSourceError(1053, m22679a == aVar3 ? "load already in progress" : "cannot load because show is in progress"));
            return;
        }
        m22672v();
        m22662a(EnumC3544O5.f29267Y, (Object[][]) null);
        m22665c(interfaceC5158o);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5157n.b
    /* renamed from: d */
    public void mo22678d() {
        IronLog.INTERNAL.verbose("instanceName = " + m22691h() + ", state=" + m22693k());
        m22662a(EnumC3544O5.f29475w0, (Object[][]) null);
        if (m22686a(C5156m.a.LOADED, C5156m.a.SHOW_IN_PROGRESS)) {
            this.f36339a.showRewardedVideo(this.f36341c, this);
        } else {
            onRewardedVideoAdShowFailed(m22667q());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m22691h());
        m22662a(EnumC3544O5.f29301c0, new Object[0][]);
        this.f36332p.onRewardedVideoAdClicked(m22694l());
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClosed() {
        m22687b(C5156m.a.NOT_LOADED);
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m22691h());
        m22662a(EnumC3544O5.f29491y0, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(this.f36336t.mo21297a(this.f36351m))}});
        this.f36337u.mo21299b(this.f36351m);
        this.f36332p.onRewardedVideoAdClosed(m22694l());
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdEnded() {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdOpened() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m22691h());
        m22662a(EnumC3544O5.f29292b0, new Object[0][]);
        m22664a(this.f36333q.m24642a(), IronSourceUtils.m23023a());
        this.f36332p.onRewardedVideoAdOpened(m22694l());
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdRewarded() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m22691h());
        Map<String, Object> mo22620j = mo22620j();
        if (!TextUtils.isEmpty(C5176p.m22887g().m22927f())) {
            mo22620j.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, C5176p.m22887g().m22927f());
        }
        if (C5176p.m22887g().m22933l() != null) {
            for (String str : C5176p.m22887g().m22933l().keySet()) {
                mo22620j.put(AbstractC8323vk.m35202m("custom_", str), C5176p.m22887g().m22933l().get(str));
            }
        }
        C3336Cd m24843a = C5176p.m22887g().m22926d().m22334c().m21366f().m24843a();
        if (m24843a != null) {
            mo22620j.put("placement", m24843a.m18020c());
            mo22620j.put(IronSourceConstants.EVENTS_REWARD_NAME, m24843a.m17930f());
            mo22620j.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(m24843a.m17929e()));
        } else {
            IronLog.INTERNAL.error("defaultPlacement is null");
        }
        C3526N5 c3526n5 = new C3526N5(EnumC3544O5.f29310d0, new JSONObject(mo22620j));
        c3526n5.m19106a(IronSourceConstants.EVENTS_TRANS_ID, IronSourceUtils.m23024a(c3526n5.m19109d(), m22691h()));
        C3301Ae.m17652i().mo17760a(c3526n5);
        this.f36332p.onRewardedVideoAdRewarded(m22694l());
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.toString() + " instance name= " + m22691h() + " state=" + m22693k());
        m22687b(C5156m.a.NOT_LOADED);
        m22662a(EnumC3544O5.f29483x0, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        this.f36332p.onRewardedVideoAdShowFailed(m22694l(), ironSourceError);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdStarted() {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdVisible() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m22691h());
        m22662a(EnumC3544O5.f29084B0, new Object[0][]);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAvailabilityChanged(boolean z) {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitSuccess() {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.getErrorMessage() + "instance name= " + m22691h() + " state=" + m22693k());
        m22662a(EnumC3544O5.f29487x4, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{"duration", Long.valueOf(C5399w5.m24564a(this.f36331o))}});
        m22674a(ironSourceError);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m22691h() + " state=" + m22693k());
        m22698p();
        m22662a(EnumC3544O5.f29296b4, new Object[][]{new Object[]{"duration", Long.valueOf(C5399w5.m24564a(this.f36331o))}});
        if (m22686a(C5156m.a.LOAD_IN_PROGRESS, C5156m.a.LOADED)) {
            m22662a(EnumC3544O5.f29275Z, new Object[][]{new Object[]{"duration", Long.valueOf(C5399w5.m24564a(this.f36330n))}});
            m22664a(this.f36333q.m24646c(), IronSourceUtils.m23023a());
            this.f36332p.onRewardedVideoAdLoadSuccess(m22694l());
        }
    }

    /* renamed from: a */
    public void m22674a(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("instanceName = " + m22691h() + ", error = " + ironSourceError.getErrorMessage());
        m22698p();
        if (m22686a(C5156m.a.LOAD_IN_PROGRESS, C5156m.a.NOT_LOADED)) {
            m22663a(ironSourceError, C5399w5.m24564a(this.f36330n));
            m22664a(this.f36333q.m24644b(), IronSourceUtils.m23023a());
            this.f36332p.onRewardedVideoAdLoadFailed(m22694l(), ironSourceError);
        }
    }

    /* renamed from: a */
    private void m22662a(EnumC3544O5 enumC3544O5, Object[][] objArr) {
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
        C3301Ae.m17652i().mo17760a(new C3526N5(enumC3544O5, new JSONObject(mo22620j)));
    }

    /* renamed from: a */
    private void m22663a(IronSourceError ironSourceError, long j) {
        if (ironSourceError.getErrorCode() == 1058) {
            m22662a(EnumC3544O5.f29140I0, new Object[][]{new Object[]{"duration", Long.valueOf(j)}, new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}});
        } else {
            m22662a(EnumC3544O5.f29467v0, new Object[][]{new Object[]{"duration", Long.valueOf(j)}, new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5157n.b
    /* renamed from: c */
    public void mo22677c() {
        String str;
        IronLog.INTERNAL.verbose("state=" + m22693k());
        C5156m.a aVar = C5156m.a.NOT_LOADED;
        C5156m.a aVar2 = C5156m.a.LOADED;
        C5156m.a aVar3 = C5156m.a.LOAD_IN_PROGRESS;
        C5156m.a m22679a = m22679a(new C5156m.a[]{aVar, aVar2}, aVar3);
        if (m22679a != aVar && m22679a != aVar2) {
            if (m22679a == aVar3) {
                str = "load already in progress";
            } else {
                str = "cannot load because show is in progress";
            }
            this.f36332p.onRewardedVideoAdLoadFailed(m22694l(), new IronSourceError(1053, str));
            return;
        }
        m22672v();
        m22662a(EnumC3544O5.f29267Y, (Object[][]) null);
        m22673w();
    }

    /* renamed from: a */
    private void m22664a(List<String> list, String str) {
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
        this.f36335s = aVar.m22586a(m22694l());
        InterfaceC5144a.a aVar2 = new InterfaceC5144a.a(aVar.m22594h());
        if (!aVar2.isEmpty()) {
            C3415H2 c3415h2 = aVar2.get(0);
            this.f36333q.m24643a(c3415h2.m18507b());
            this.f36333q.m24647c(c3415h2.m18513h());
            this.f36333q.m24645b(c3415h2.m18512g());
            str2 = c3415h2.m18516k();
            m22688b(str2);
        } else {
            str2 = "";
        }
        if (!TextUtils.isEmpty(str)) {
            m22662a(EnumC3544O5.f29258W6, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i2)}, new Object[]{"reason", str}});
        }
        m22662a(EnumC3544O5.f29104D4, new Object[][]{new Object[]{"duration", Long.valueOf(j)}});
        m22662a(EnumC3544O5.f29112E4, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, aVar2.mo22601b()}});
        if (m22685a(C5156m.a.LOAD_IN_PROGRESS)) {
            if (aVar2.isEmpty()) {
                IronSourceError ironSourceError = new IronSourceError(1058, "There is no available ad to load");
                ironLog.error("rewardedVideo - empty waterfall");
                m22674a(ironSourceError);
                return;
            }
            m22666c(str2);
        }
    }

    /* renamed from: c */
    private void m22666c(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (m22685a(C5156m.a.LOAD_IN_PROGRESS)) {
            if (str == null) {
                ironLog.verbose("serverData is null");
                m22674a(new IronSourceError(1062, "No available ad to load"));
            } else {
                m22662a(EnumC3544O5.f29287a4, (Object[][]) null);
                this.f36339a.loadRewardedVideoForBidding(this.f36341c, null, str, this);
            }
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
        IronLog.INTERNAL.verbose("Auction failed. error " + i + " - " + str);
        this.f36345g = null;
        this.f36346h = null;
        m22662a(EnumC3544O5.f29096C4, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i)}, new Object[]{"reason", str}, new Object[]{"duration", Long.valueOf(j)}, new Object[]{IronSourceConstants.EVENTS_EXT1, m22693k()}});
        if (m22685a(C5156m.a.LOAD_IN_PROGRESS)) {
            m22674a(new IronSourceError(InterfaceC5153j.a.f36325j, "No available ad to load"));
        }
    }
}
