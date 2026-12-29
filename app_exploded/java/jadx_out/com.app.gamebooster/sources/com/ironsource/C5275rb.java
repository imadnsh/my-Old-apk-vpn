package com.ironsource;

import android.app.Activity;
import com.ironsource.C5218ob;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import p000.AbstractC10379bz0;
import p000.EnumC12072mN0;
import p000.InterfaceC13705wN0;

/* renamed from: com.ironsource.rb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5275rb {

    /* renamed from: a */
    private final InterfaceC3725Y7 f37179a;

    /* renamed from: b */
    private final C5218ob f37180b;

    /* renamed from: com.ironsource.rb$a */
    public static final class a implements InterfaceC3395G0 {
        public a() {
        }

        @Override // com.ironsource.InterfaceC3395G0
        /* renamed from: a */
        public AbstractC3377F0 mo18134a(boolean z, C5005g0 c5005g0) {
            AbstractC10379bz0.m10865q(c5005g0, "adProperties");
            return C3673V9.f30043A.m19926a(c5005g0, C5275rb.this.f37179a.mo20257f().mo18648a(), z);
        }
    }

    public C5275rb(String str, C5218ob.b bVar, C5413x0 c5413x0, C5362u6 c5362u6, InterfaceC3725Y7 interfaceC3725Y7, InterfaceC3363E4 interfaceC3363E4, C3492L7 c3492l7, C4987f1 c4987f1) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        AbstractC10379bz0.m10865q(bVar, "config");
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c5362u6, "adControllerFactory");
        AbstractC10379bz0.m10865q(interfaceC3725Y7, IronSourceConstants.EVENTS_PROVIDER);
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        AbstractC10379bz0.m10865q(c3492l7, "idFactory");
        AbstractC10379bz0.m10865q(c4987f1, "adUnitValidator");
        this.f37179a = interfaceC3725Y7;
        this.f37180b = new C5218ob(EnumC12072mN0.f52441c, str, bVar, c5413x0, c5362u6, c4987f1, m23569a(), interfaceC3725Y7, interfaceC3363E4, c3492l7);
    }

    /* renamed from: b */
    public final String m23574b() {
        String uuid = this.f37180b.m23293e().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        return uuid;
    }

    /* renamed from: c */
    public final boolean m23575c() {
        IronLog.API.info("LevelPlayInterstitialAd.isAdReady()");
        return this.f37180b.m23301m();
    }

    /* renamed from: d */
    public final void m23576d() {
        IronLog.API.info("LevelPlayInterstitialAd.loadAd()");
        this.f37180b.m23302n();
    }

    /* renamed from: a */
    public final void m23573a(InterfaceC13705wN0 interfaceC13705wN0) {
        IronLog.API.info("LevelPlayInterstitialAd.setListener()");
        this.f37180b.m23281a(interfaceC13705wN0 != null ? C5294sb.m23709b(interfaceC13705wN0) : null);
    }

    /* renamed from: a */
    public final void m23572a(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        IronLog.API.info("LevelPlayInterstitialAd.setImpressionDataListener()");
        this.f37180b.m23283a(levelPlayImpressionDataListener);
    }

    /* renamed from: a */
    public final void m23571a(Activity activity, String str) {
        AbstractC10379bz0.m10865q(activity, "activity");
        IronLog.API.info("LevelPlayInterstitialAd.showAd() placementName: " + str);
        this.f37180b.m23279a(activity, str);
    }

    /* renamed from: a */
    private final InterfaceC3395G0 m23569a() {
        return new a();
    }
}
