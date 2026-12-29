package com.vungle.ads.internal.ilrd.provider;

import com.ironsource.C3442Ib;
import com.ironsource.C5211o4;
import com.ironsource.C5216o9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.ilrd.C5958b;
import com.vungle.ads.internal.protos.Ilrd;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC11920lS1;
import p000.AbstractC13386uQ1;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC7626li;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.C12890rN0;
import p000.C7755ni;
import p000.Ti2;

@Metadata(m32048bv = {}, m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;", "Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;", "<init>", "()V", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class LevelPlayImpressionSubscriber implements LevelPlayImpressionDataListener {

    /* renamed from: a */
    public static final LevelPlayImpressionSubscriber f41853a = new LevelPlayImpressionSubscriber();

    /* renamed from: b */
    public static final Set f41854b = AbstractC7626li.m32280R0(new String[]{"auctionId", "mediationAdUnitId", C5216o9.f36907f, C5216o9.f36914m, "instanceId", C5216o9.f36920s, "instanceName", "revenue", "precision", "lifetimeRevenue"});

    /* renamed from: c */
    public static final Set f41855c = AbstractC7626li.m32280R0(new String[]{C5216o9.f36910i, C5216o9.f36911j, C5211o4.f36833D});

    /* renamed from: d */
    public static volatile String f41856d = "insights";

    /* renamed from: e */
    public static volatile String f41857e = "";

    private LevelPlayImpressionSubscriber() {
    }

    /* renamed from: a */
    public static final Ilrd.IlrdEvent.Builder m27816a(LevelPlayImpressionSubscriber levelPlayImpressionSubscriber, C12890rN0 c12890rN0) {
        levelPlayImpressionSubscriber.getClass();
        JSONObject jSONObject = c12890rN0.f56099a;
        AbstractC10379bz0.m10864p(jSONObject, "data.allData");
        C5958b c5958b = C5958b.f41835a;
        Ilrd.IlrdEvent.Builder m27804a = C5958b.m27804a("levelplay", f41857e);
        String m33807a = c12890rN0.m33807a();
        if (m33807a == null) {
            m33807a = "";
        }
        Ilrd.IlrdEvent.Builder sourceEventId = m27804a.setSourceEventId(m33807a);
        String optString = c12890rN0.f56099a.optString("mediationAdUnitId", "");
        AbstractC10379bz0.m10862n(optString);
        if (optString.length() <= 0) {
            optString = null;
        }
        if (optString == null) {
            optString = "";
        }
        Ilrd.IlrdEvent.Builder sourceAdUnitId = sourceEventId.setSourceAdUnitId(optString);
        String optString2 = c12890rN0.f56099a.optString(C5216o9.f36907f, "");
        AbstractC10379bz0.m10862n(optString2);
        if (optString2.length() <= 0) {
            optString2 = null;
        }
        if (optString2 == null) {
            optString2 = "";
        }
        Ilrd.IlrdEvent.Builder sourceAdFormat = sourceAdUnitId.setSourceAdFormat(optString2);
        Iterator<String> keys = jSONObject.keys();
        AbstractC10379bz0.m10864p(keys, "allData.keys()");
        Ilrd.IlrdEvent.Builder sourceExtraJson = sourceAdFormat.setSourceExtraJson(AbstractC5966a.m27823a(new C7755ni(AbstractC13386uQ1.m34889f0(keys), 3), AbstractC11920lS1.m32220t0(f41854b, f41855c), new C5967b(jSONObject)));
        String optString3 = c12890rN0.f56099a.optString(C5216o9.f36914m, "");
        AbstractC10379bz0.m10862n(optString3);
        if (optString3.length() <= 0) {
            optString3 = null;
        }
        if (optString3 == null) {
            optString3 = "";
        }
        Ilrd.IlrdEvent.Builder network = sourceExtraJson.setNetwork(optString3);
        String optString4 = c12890rN0.f56099a.optString("instanceId", "");
        AbstractC10379bz0.m10862n(optString4);
        if (optString4.length() <= 0) {
            optString4 = null;
        }
        if (optString4 == null) {
            optString4 = "";
        }
        Ilrd.IlrdEvent.Builder networkPlacement = network.setNetworkPlacement(optString4);
        String optString5 = c12890rN0.f56099a.optString(C5216o9.f36920s, "");
        AbstractC10379bz0.m10862n(optString5);
        if (optString5.length() <= 0) {
            optString5 = null;
        }
        if (optString5 == null) {
            optString5 = "";
        }
        Ilrd.IlrdEvent.Builder networkCreativeId = networkPlacement.setNetworkCreativeId(optString5);
        String optString6 = c12890rN0.f56099a.optString("instanceName", "");
        AbstractC10379bz0.m10862n(optString6);
        if (optString6.length() <= 0) {
            optString6 = null;
        }
        if (optString6 == null) {
            optString6 = "";
        }
        Ilrd.IlrdEvent.Builder networkInstanceName = networkCreativeId.setNetworkInstanceName(optString6);
        Double m33808b = c12890rN0.m33808b();
        if (m33808b == null) {
            m33808b = Double.valueOf(-1.0d);
        }
        Ilrd.IlrdEvent.Builder revenueUsd = networkInstanceName.setRevenueUsd(m33808b.doubleValue());
        String optString7 = c12890rN0.f56099a.optString("precision", "");
        AbstractC10379bz0.m10862n(optString7);
        String str = optString7.length() > 0 ? optString7 : null;
        Ilrd.IlrdEvent.Builder lifetimeRevenue = revenueUsd.setRevenuePrecision(str != null ? str : "").setLifetimeRevenue(jSONObject.optDouble("lifetimeRevenue", -1.0d));
        AbstractC10379bz0.m10864p(lifetimeRevenue, "IlrdClient.newEvent(SOUR…_LIFETIME_REVENUE, -1.0))");
        return lifetimeRevenue;
    }

    /* renamed from: b */
    public final void m27818b() {
        Object m34972o;
        try {
            IronLog.API.info("removing listener: ".concat("LevelPlayImpressionSubscriber"));
            C3442Ib.f28611a.m18639b(this);
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (C11574jI1.m31478a(m34972o) != null) {
            IronLog.API.info("removing subscriber listener: ".concat("LevelPlayImpressionSubscriber"));
            C3442Ib.f28611a.m18640c(this);
        }
    }

    @Override // com.unity3d.mediation.impression.LevelPlayImpressionDataListener
    public final void onImpressionSuccess(C12890rN0 c12890rN0) {
        AbstractC10379bz0.m10865q(c12890rN0, "impressionData");
        try {
            ConfigManager.INSTANCE.getClass();
            if (ConfigManager.m27590c("levelplay")) {
                C5958b c5958b = C5958b.f41835a;
                C5958b.m27807a("levelplay", new C5968c(this, c12890rN0));
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
    }

    /* renamed from: a */
    public final void m27817a() {
        Object m34972o;
        Object m34972o2;
        try {
            LevelPlay.m27288a();
            m34972o = "9.8.0";
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = "";
        }
        f41857e = (String) m34972o;
        ConfigManager.INSTANCE.getClass();
        String m27579a = ConfigManager.m27579a("levelplay");
        if (m27579a != null) {
            if (AbstractC13814x12.m35599K0(m27579a)) {
                m27579a = null;
            }
            if (m27579a != null) {
                f41856d = m27579a;
            }
        }
        try {
            IronLog.API.info("adding listener: ".concat("LevelPlayImpressionSubscriber"));
            C3442Ib.f28611a.m18634a(this);
            m34972o2 = Ti2.f14964a;
        } catch (Throwable th2) {
            m34972o2 = AbstractC13426uh0.m34972o(th2);
        }
        if (C11574jI1.m31478a(m34972o2) != null) {
            String str = f41856d;
            AbstractC10379bz0.m10865q(str, "subscriberId");
            IronLog.API.info("adding listener: ".concat("LevelPlayImpressionSubscriber"));
            C3442Ib.f28611a.m18635a(this, str);
        }
    }
}
