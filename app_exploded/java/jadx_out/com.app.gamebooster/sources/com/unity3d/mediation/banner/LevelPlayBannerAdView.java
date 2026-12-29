package com.unity3d.mediation.banner;

import android.content.Context;
import android.widget.FrameLayout;
import com.ironsource.C3492L7;
import com.ironsource.C3638Ta;
import com.ironsource.C5191n3;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import p000.AbstractC10379bz0;
import p000.C12564pN0;
import p000.InterfaceC12727qN0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class LevelPlayBannerAdView extends FrameLayout {

    /* renamed from: a */
    public final C3638Ta f41401a;

    public LevelPlayBannerAdView(TestSuiteActivity testSuiteActivity, String str, C12564pN0 c12564pN0) {
        super(testSuiteActivity);
        IronLog.API.info("adUnitId: " + str + ", config: " + c12564pN0 + ", context: TestSuiteActivity");
        Context context = getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        C5191n3 c5191n3 = new C5191n3(context);
        c5191n3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(c5191n3);
        this.f41401a = new C3638Ta(C3492L7.f28882a.m18945a(), str, c5191n3, c12564pN0, null, null, 48, null);
    }

    public final String getAdId() {
        String uuid = this.f41401a.m19764c().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        return uuid;
    }

    public final LevelPlayAdSize getAdSize() {
        return this.f41401a.m19765d();
    }

    public final String getAdUnitId() {
        return this.f41401a.m19766e();
    }

    public final InterfaceC12727qN0 getBannerListener() {
        return this.f41401a.m19767f();
    }

    public final String getPlacementName() {
        return this.f41401a.m19768g();
    }

    public final void setBannerListener(InterfaceC12727qN0 interfaceC12727qN0) {
        this.f41401a.m19762a(interfaceC12727qN0);
    }

    public final void setImpressionDataListener(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        this.f41401a.m19761a(levelPlayImpressionDataListener);
    }
}
