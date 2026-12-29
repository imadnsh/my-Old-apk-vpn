package com.ironsource;

import android.app.Activity;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.C12994s00;
import p000.C8058rl;
import p000.GV0;
import p000.KN1;
import p000.RunnableC10091aB2;
import p000.RunnableC11393iA2;
import p000.Ti2;
import p000.YE1;
import p000.ZA2;

/* renamed from: com.ironsource.x6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5419x6 extends AbstractC3286A implements InterstitialAdListener, RewardedVideoAdListener, AdapterAdRewardListener {

    /* renamed from: A */
    private C5399w5 f38204A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5419x6(C4908b1 c4908b1, C3304B c3304b, C3412H c3412h) {
        super(c4908b1, c3304b, c3412h, null, null, 24, null);
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(c3304b, "instanceData");
        AbstractC10379bz0.m10865q(c3412h, "adInstancePayload");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m24678d(C5419x6 c5419x6) {
        c5419x6.m24663R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m24679e(C5419x6 c5419x6) {
        c5419x6.m24661Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m24680f(C5419x6 c5419x6) {
        c5419x6.m24666S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final void m24681g(C5419x6 c5419x6) {
        c5419x6.m24667T();
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: D */
    public void mo17530D() {
        if (!(m17547g() instanceof AdapterAdFullScreenInterface)) {
            IronLog.INTERNAL.error(m17531a("adapter not instance of AdapterAdFullScreenInterface"));
            return;
        }
        Object m17547g = m17547g();
        AbstractC10379bz0.m10863o(m17547g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
        ((AdapterAdFullScreenInterface) m17547g).loadAd(m17554n().m17676h(), ContextProvider.getInstance().getActiveContext(), this);
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: a */
    public void mo17536a(InterfaceC3448J interfaceC3448J) {
        AbstractC10379bz0.m10865q(interfaceC3448J, "adInstancePresenter");
        interfaceC3448J.mo18657a(this);
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: b */
    public void mo17541b(int i, String str) {
        AbstractC10379bz0.m10865q(str, "errorMessage");
        IronSourceError ironSourceError = new IronSourceError(C3431I0.m18564h(m17554n().m17677i()), AbstractC8432xM.m35717c(i, "Ad failed while shown, adapter error ", ": ", str));
        InterfaceC5437y6 m24654M = m24654M();
        if (m24654M != null) {
            m24654M.mo18328a(this, ironSourceError);
        }
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: c */
    public void mo17543c() {
        if (m17547g() instanceof AdapterAdFullScreenInterface) {
            m17538a(new KN1(this, 17));
        } else {
            IronLog.INTERNAL.error(m17531a("adapter not instance of AdapterAdFullScreenInterface"));
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        m17546f().m18872a(new ZA2(this, 5));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdEnded() {
        m17546f().m18872a(new ZA2(this, 0));
    }

    @Override // com.ironsource.AbstractC3286A, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        onAdOpened(new LinkedHashMap());
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener
    public void onAdRewarded() {
        m17546f().m18872a(new ZA2(this, 2));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdStarted() {
        m17546f().m18872a(new ZA2(this, 1));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdVisible() {
        m17546f().m18872a(new ZA2(this, 3));
    }

    /* renamed from: L */
    private final List<String> m24651L() {
        JSONObject optJSONObject = new C4971e7().m21585a(new String[]{C4933c7.f34735u}).optJSONObject(C4933c7.f34735u);
        C12994s00 c12994s00 = C12994s00.f56619a;
        if (optJSONObject == null) {
            return c12994s00;
        }
        Object opt = optJSONObject.opt(C4933c7.f34607C);
        List list = opt instanceof List ? (List) opt : null;
        if (list == null) {
            return c12994s00;
        }
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next()));
        }
        return arrayList;
    }

    /* renamed from: M */
    private final InterfaceC5437y6 m24654M() {
        InterfaceC3358E m17558s = m17558s();
        if (m17558s instanceof InterfaceC5437y6) {
            return (InterfaceC5437y6) m17558s;
        }
        return null;
    }

    /* renamed from: N */
    private final Map<String, Object> m24655N() {
        GV0 gv0 = new GV0();
        for (String str : m24651L()) {
            List m35612X0 = AbstractC13814x12.m35612X0(str, new String[]{"="}, 2);
            if (m35612X0.size() < 2) {
                IronLog.INTERNAL.warning(m17531a("\"" + str + "\" is not a valid key=value format"));
            } else {
                String str2 = (String) m35612X0.get(0);
                gv0.put("custom_" + str2, (String) m35612X0.get(1));
            }
        }
        return gv0.m2639b();
    }

    @InterfaceC3460Jb
    /* renamed from: O */
    private final void m24657O() {
        if (m17562w()) {
            m17546f().m24638f().m19313h().m18482l("closed after failure");
            return;
        }
        if (!m17565z()) {
            m17532a(1000, "ad closed before ad opened");
            return;
        }
        this.f38204A = new C5399w5();
        IronLog.INTERNAL.verbose(AbstractC3286A.m17491a(this, (String) null, 1, (Object) null));
        m17546f().m24638f().m19304a().m19067a(m17551k(), "");
        InterfaceC5437y6 m24654M = m24654M();
        if (m24654M != null) {
            m24654M.mo18330b(this);
        }
        mo17543c();
    }

    /* renamed from: P */
    private final void m24659P() {
        IronLog.INTERNAL.verbose(AbstractC3286A.m17491a(this, (String) null, 1, (Object) null));
        m17546f().m24638f().m19304a().m19075d(m17551k());
    }

    @InterfaceC3460Jb
    /* renamed from: Q */
    private final void m24661Q() {
        if (m17562w()) {
            m17546f().m24638f().m19313h().m18482l("rewarded after failure");
            return;
        }
        Map<String, Object> m24655N = m24655N();
        long currentTimeMillis = System.currentTimeMillis();
        String m21164a = m17546f().m21164a(currentTimeMillis, m17555p());
        long m24564a = C5399w5.m24564a(this.f38204A);
        LevelPlayReward mo21587a = C4957dc.f34873x.m21537d().mo20251G().mo21587a(m17551k(), m17554n().m17678j().mo17624b().m21759c());
        m17546f().m24638f().m19304a().m19068a(m17551k(), mo21587a.getName(), mo21587a.getAmount(), currentTimeMillis, m21164a, m24564a, m24655N, m17546f().m21170j());
        InterfaceC5437y6 m24654M = m24654M();
        if (m24654M != null) {
            m24654M.mo18329a(this, mo21587a);
        }
    }

    @InterfaceC3460Jb
    /* renamed from: R */
    private final void m24663R() {
        IronLog.INTERNAL.verbose(AbstractC3286A.m17491a(this, (String) null, 1, (Object) null));
        InterfaceC5437y6 m24654M = m24654M();
        if (m24654M != null) {
            m24654M.mo18327a(this);
        }
    }

    /* renamed from: S */
    private final void m24666S() {
        IronLog.INTERNAL.verbose(AbstractC3286A.m17491a(this, (String) null, 1, (Object) null));
        m17546f().m24638f().m19304a().m19080i(m17551k());
    }

    /* renamed from: T */
    private final void m24667T() {
        IronLog.INTERNAL.verbose(AbstractC3286A.m17491a(this, (String) null, 1, (Object) null));
        m17546f().m24638f().m19304a().m19082k(m17551k());
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    public final void m24682a(Activity activity) {
        AbstractC10379bz0.m10865q(activity, "activity");
        IronLog.INTERNAL.verbose(m17531a("placementName = " + m17551k()));
        YE1 ye1 = new YE1();
        m17546f().m24638f().m19304a().m19064a(activity, m17551k());
        m17538a(new C8058rl(this, activity, ye1, 7));
    }

    @Override // com.ironsource.AbstractC3286A, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened(Map<String, Object> map) {
        AbstractC10379bz0.m10865q(map, "extraData");
        super.onAdOpened(map);
        m17546f().m18872a(new ZA2(this, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m24677c(C5419x6 c5419x6) {
        c5419x6.m24659P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final Ti2 m24672a(C5419x6 c5419x6, Activity activity, YE1 ye1) {
        try {
            if (c5419x6.m17547g() instanceof AdapterAdFullScreenInterface) {
                Object m17547g = c5419x6.m17547g();
                AbstractC10379bz0.m10863o(m17547g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
                ((AdapterAdFullScreenInterface) m17547g).showAd(c5419x6.m17549i(), activity, c5419x6);
            } else {
                ye1.f18428a = "showAd - adapter not instance of AdapterAdFullScreenInterface";
                IronLog.INTERNAL.error(c5419x6.m17531a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
                c5419x6.m17546f().m18872a(new RunnableC10091aB2(c5419x6, ye1));
            }
        } catch (Throwable th) {
            c5419x6.m17546f().m18872a(new RunnableC11393iA2(th, ye1, c5419x6, 17));
        }
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m24676b(C5419x6 c5419x6) {
        c5419x6.m24657O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24673a(C5419x6 c5419x6, YE1 ye1) {
        c5419x6.m17546f().m24638f().m19313h().m18477g((String) ye1.f18428a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24674a(Throwable th, YE1 ye1, C5419x6 c5419x6) {
        C3327C4.m17884d().m17887a(th);
        String m35202m = AbstractC8323vk.m35202m("showAd - exception = ", th.getMessage());
        ye1.f18428a = m35202m;
        IronLog.INTERNAL.error(c5419x6.m17531a(m35202m));
        c5419x6.m17546f().m24638f().m19313h().m18477g((String) ye1.f18428a);
        c5419x6.m17532a(C3431I0.m18564h(c5419x6.m17554n().m17677i()), (String) ye1.f18428a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final Ti2 m24671a(C5419x6 c5419x6) {
        try {
            Object m17547g = c5419x6.m17547g();
            AbstractC10379bz0.m10863o(m17547g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface<*>");
            ((AdapterAdFullScreenInterface) m17547g).destroyAd(c5419x6.m17554n().m17676h());
        } catch (Throwable th) {
            c5419x6.m17546f().m18872a(new RunnableC10091aB2(0, th, c5419x6));
        }
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24675a(Throwable th, C5419x6 c5419x6) {
        C3327C4.m17884d().m17887a(th);
        String m35202m = AbstractC8323vk.m35202m("destroyAd - exception = ", th.getLocalizedMessage());
        IronLog.INTERNAL.error(c5419x6.m17531a(m35202m));
        c5419x6.m17546f().m24638f().m19313h().m18477g(m35202m);
    }
}
