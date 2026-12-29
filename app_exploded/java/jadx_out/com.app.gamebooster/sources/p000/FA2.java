package p000;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebView;
import com.applovin.impl.AbstractActivityC2730q3;
import com.applovin.impl.AbstractC2732q5;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.C2703o3;
import com.applovin.impl.C2715p5;
import com.applovin.impl.C2735q8;
import com.applovin.impl.C2739r2;
import com.applovin.impl.C2830v0;
import com.applovin.impl.C2852x4;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.ironsource.C4955da;
import com.ironsource.C5235p9;
import com.ironsource.C5259qe;
import com.ironsource.C5267r3;
import com.ironsource.C5276rc;
import com.ironsource.C5332se;
import com.ironsource.C5340t3;
import com.ironsource.C5353tg;
import com.ironsource.C5370ue;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.controller.C5328v;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.unity3d.ironsourceads.banner.BannerAdView;
import com.vungle.ads.internal.p022ui.C6337x;
import com.vungle.ads.internal.p022ui.view.InterfaceC6334n;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class FA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f4068a;

    /* renamed from: b */
    public final /* synthetic */ Object f4069b;

    /* renamed from: c */
    public final /* synthetic */ Object f4070c;

    public /* synthetic */ FA2(int i, Object obj, Object obj2) {
        this.f4068a = i;
        this.f4069b = obj;
        this.f4070c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4068a) {
            case 0:
                ((C2715p5) this.f4069b).m13701a((C2703o3) this.f4070c);
                break;
            case 1:
                C5235p9.m23399a((C5235p9) this.f4069b, (C12890rN0) this.f4070c);
                break;
            case 2:
                ((AbstractActivityC2730q3) this.f4069b).m13779a((Context) this.f4070c);
                break;
            case 3:
                ((AbstractC2732q5) this.f4069b).m13835a((AppLovinAdLoadListener) this.f4070c);
                break;
            case 4:
                ((C2735q8) this.f4069b).m13891c((String) this.f4070c);
                break;
            case 5:
                ((C2735q8) this.f4069b).m13887b((WebView) this.f4070c);
                break;
            case 6:
                C5259qe.m23471a((C5259qe) this.f4069b, (IronSourceError) this.f4070c);
                break;
            case 7:
                ((C2739r2) this.f4069b).m13942a((Context) this.f4070c);
                break;
            case 8:
                ((C2739r2) this.f4069b).m13951a((AppLovinAd) this.f4070c);
                break;
            case 9:
                ((C2739r2) this.f4069b).m13959b((AbstractC2770b) this.f4070c);
                break;
            case 10:
                C5267r3.m23537a((C5267r3) this.f4069b, (IronSourceError) this.f4070c);
                break;
            case 11:
                C5276rc.m23580a((Throwable) this.f4069b, (C5276rc) this.f4070c);
                break;
            case 12:
                AppLovinNetworkBridge.webviewLoadUrl((WebView) this.f4069b, (String) this.f4070c);
                break;
            case 13:
                C5332se.m24177a((C5332se) this.f4069b, (C4955da) this.f4070c);
                break;
            case 14:
                C5332se.m24178a((C5332se) this.f4069b, (IronSourceError) this.f4070c);
                break;
            case 15:
                C5340t3.m24230a((IronSourceError) this.f4069b, (C5340t3) this.f4070c);
                break;
            case 16:
                C5340t3.m24231a((BannerAdView) this.f4069b, (C5340t3) this.f4070c);
                break;
            case 17:
                C5353tg.m24295a((C5353tg) this.f4069b, (String) this.f4070c);
                break;
            case 18:
                C5370ue.m24413a((C5370ue) this.f4069b, (IronSourceError) this.f4070c);
                break;
            case 19:
                C5370ue.m24412a((KI1) this.f4069b, (C5370ue) this.f4070c);
                break;
            case 20:
                ((C5328v) this.f4069b).m24014k((String) this.f4070c);
                break;
            case 21:
                ((C2830v0) this.f4069b).m15396a((Activity) this.f4070c);
                break;
            case 22:
                C6337x.m28468a((InterfaceC6334n) this.f4069b, (String) this.f4070c);
                break;
            case 23:
                AbstractC2850x2.m15589b((AppLovinAdClickListener) this.f4069b, (AppLovinAd) this.f4070c);
                break;
            case 24:
                AbstractC2850x2.m15539a((AppLovinNativeAdLoadListener) this.f4069b, (AppLovinError) this.f4070c);
                break;
            case 25:
                AbstractC2850x2.m15597b((AppLovinPostbackListener) this.f4069b, (String) this.f4070c);
                break;
            case 26:
                AbstractC2850x2.m15538a((AppLovinNativeAdEventListener) this.f4069b, (AppLovinNativeAd) this.f4070c);
                break;
            case 27:
                AbstractC2850x2.m15591b((AppLovinAdDisplayListener) this.f4069b, (String) this.f4070c);
                break;
            case 28:
                AbstractC2850x2.m15594b((AppLovinAdVideoPlaybackListener) this.f4069b, (AppLovinAd) this.f4070c);
                break;
            default:
                ((C2852x4) this.f4069b).m15661a((C2852x4.b) this.f4070c);
                break;
        }
    }
}
