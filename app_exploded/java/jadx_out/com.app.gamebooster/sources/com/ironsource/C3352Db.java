package com.ironsource;

import android.app.Activity;
import com.ironsource.C5218ob;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import p000.AN0;
import p000.AbstractC10379bz0;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.Db */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3352Db {

    /* renamed from: a */
    private final C5218ob f28291a;

    /* renamed from: com.ironsource.Db$a */
    public static final class a implements InterfaceC3395G0 {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3725Y7 f28292a;

        public a(InterfaceC3725Y7 interfaceC3725Y7) {
            this.f28292a = interfaceC3725Y7;
        }

        @Override // com.ironsource.InterfaceC3395G0
        /* renamed from: a */
        public AbstractC3377F0 mo18134a(boolean z, C5005g0 c5005g0) {
            AbstractC10379bz0.m10865q(c5005g0, "adProperties");
            return C5408we.f38174A.m24616a(c5005g0, this.f28292a.mo20257f().mo18648a(), z);
        }
    }

    public C3352Db(String str, C5218ob.b bVar, C5413x0 c5413x0, C5362u6 c5362u6, InterfaceC3725Y7 interfaceC3725Y7, InterfaceC3363E4 interfaceC3363E4, C3492L7 c3492l7, C4987f1 c4987f1) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        AbstractC10379bz0.m10865q(bVar, "config");
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c5362u6, "adControllerFactory");
        AbstractC10379bz0.m10865q(interfaceC3725Y7, IronSourceConstants.EVENTS_PROVIDER);
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        AbstractC10379bz0.m10865q(c3492l7, "idFactory");
        AbstractC10379bz0.m10865q(c4987f1, "adUnitValidator");
        this.f28291a = new C5218ob(EnumC12072mN0.f52442d, str, bVar, c5413x0, c5362u6, c4987f1, m18126a(interfaceC3725Y7), interfaceC3725Y7, interfaceC3363E4, c3492l7);
    }

    /* renamed from: a */
    public final String m18128a() {
        String uuid = this.f28291a.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        return uuid;
    }

    /* renamed from: b */
    public final boolean m18132b() {
        IronLog.API.info("LevelPlayRewardedAd.isAdReady()");
        return this.f28291a.m23301m();
    }

    /* renamed from: c */
    public final void m18133c() {
        IronLog.API.info("LevelPlayRewardedAd.loadAd()");
        this.f28291a.m23302n();
    }

    /* renamed from: a */
    public final void m18130a(Activity activity, String str) {
        AbstractC10379bz0.m10865q(activity, "activity");
        IronLog.API.info("LevelPlayRewardedAd.showAd() placementName: " + str);
        this.f28291a.m23279a(activity, str);
    }

    /* renamed from: a */
    public final void m18129a(AN0 an0) {
        IronLog.API.info("LevelPlayRewardedAd.setListener()");
        this.f28291a.m23281a(an0 != null ? C3370Eb.m18215b(an0) : null);
    }

    /* renamed from: a */
    public final void m18131a(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        IronLog.API.info("LevelPlayRewardedAd.setImpressionDataListener()");
        this.f28291a.m23283a(levelPlayImpressionDataListener);
    }

    /* renamed from: a */
    public final LevelPlayReward m18127a(String str) {
        IronLog.API.info("LevelPlayRewardedAd.getReward()");
        return this.f28291a.m23277a(str);
    }

    /* renamed from: a */
    private final a m18126a(InterfaceC3725Y7 interfaceC3725Y7) {
        return new a(interfaceC3725Y7);
    }
}
