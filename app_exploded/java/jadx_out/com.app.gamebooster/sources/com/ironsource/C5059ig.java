package com.ironsource;

import android.webkit.JavascriptInterface;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.ig */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5059ig {

    /* renamed from: a */
    private final C4942cg f35293a;

    /* renamed from: b */
    private final InterfaceC5078jg f35294b;

    /* renamed from: c */
    private final InterfaceC5052i9 f35295c;

    public C5059ig(C4942cg c4942cg, InterfaceC5052i9 interfaceC5052i9, InterfaceC5078jg interfaceC5078jg) {
        AbstractC10379bz0.m10865q(c4942cg, "adsManager");
        AbstractC10379bz0.m10865q(interfaceC5052i9, "uiLifeCycleListener");
        AbstractC10379bz0.m10865q(interfaceC5078jg, "javaScriptEvaluator");
        this.f35293a = c4942cg;
        this.f35294b = interfaceC5078jg;
        this.f35295c = interfaceC5052i9;
    }

    /* renamed from: a */
    private final void m22067a(String str, EnumC12072mN0 enumC12072mN0, List<? extends Object> list) {
        this.f35294b.mo22127a(str, enumC12072mN0, list);
    }

    @JavascriptInterface
    public final void addBannerAdToScreen(double d) {
        this.f35293a.m21339a(d);
    }

    @JavascriptInterface
    public final void closeTestSuite() {
        destroyBannerAd();
        this.f35295c.onClosed();
    }

    @JavascriptInterface
    public final void destroyBannerAd() {
        this.f35293a.m21338a();
    }

    @JavascriptInterface
    public final void isInterstitialReady() {
        m22067a("isInterstitialReady", EnumC12072mN0.f52441c, C5334sg.f37810a.m24190a(Boolean.valueOf(this.f35293a.m21343c())));
    }

    @JavascriptInterface
    public final void isRewardedVideoReady() {
        m22067a("isRewardedVideoReady", EnumC12072mN0.f52442d, C5334sg.f37810a.m24190a(Boolean.valueOf(this.f35293a.m21344d())));
    }

    @JavascriptInterface
    public final void loadBannerAd(String str, boolean z, boolean z2, String str2, int i, int i2) {
        AbstractC10379bz0.m10865q(str, C5216o9.f36914m);
        AbstractC10379bz0.m10865q(str2, "description");
        loadBannerAd(null, str, z, z2, str2, i, i2);
    }

    @JavascriptInterface
    public final void loadInterstitialAd(String str, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(str, C5216o9.f36914m);
        loadInterstitialAd(null, str, z, z2);
    }

    @JavascriptInterface
    public final void loadRewardedVideoAd(String str, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(str, C5216o9.f36914m);
        loadRewardedVideoAd(null, str, z, z2);
    }

    @JavascriptInterface
    public final void onDataLoaded() {
        this.f35295c.onUIReady();
    }

    @JavascriptInterface
    public final void showInterstitialAd() {
        this.f35293a.m21345e();
    }

    @JavascriptInterface
    public final void showRewardedVideoAd() {
        this.f35293a.m21346f();
    }

    @JavascriptInterface
    public final void loadBannerAd(String str, String str2, boolean z, boolean z2, String str3, int i, int i2) {
        AbstractC10379bz0.m10865q(str2, C5216o9.f36914m);
        AbstractC10379bz0.m10865q(str3, "description");
        this.f35293a.m21340a(new C5097kg(str2, z, Boolean.valueOf(z2), str), str3, i, i2);
    }

    @JavascriptInterface
    public final void loadInterstitialAd(String str, String str2, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(str2, C5216o9.f36914m);
        this.f35293a.m21341b(new C5097kg(str2, z, Boolean.valueOf(z2), str));
    }

    @JavascriptInterface
    public final void loadRewardedVideoAd(String str, String str2, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(str2, C5216o9.f36914m);
        this.f35293a.m21342c(new C5097kg(str2, z, Boolean.valueOf(z2), str));
    }
}
