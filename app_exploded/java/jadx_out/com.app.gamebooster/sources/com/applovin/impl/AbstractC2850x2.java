package com.applovin.impl;

import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.C5242pg;
import com.safedk.android.internal.special.SpecialsBridge;
import java.util.Map;
import p000.FA2;
import p000.G20;
import p000.RunnableC10073a52;
import p000.RunnableC11393iA2;
import p000.RunnableC6677hB;
import p000.SA2;
import p000.TA2;
import p000.UA2;
import p000.WA2;
import p000.XA2;
import p000.YA2;
import p000.Yz2;

/* renamed from: com.applovin.impl.x2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2850x2 {

    /* renamed from: a */
    private static boolean f26283a = true;

    /* renamed from: b */
    private static boolean f26284b = true;

    /* renamed from: a */
    public static void m15570a(boolean z) {
        f26284b = z;
    }

    /* renamed from: b */
    public static void m15601b(boolean z) {
        f26283a = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static /* synthetic */ void m15628f(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        try {
            SpecialsBridge.appLovinAdViewEventListenerAdOpenedFullscreen(appLovinAdViewEventListener, m15535a(appLovinAd), appLovinAdView);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad event listener about fullscreen opened event", th);
        }
    }

    /* renamed from: a */
    public static void m15565a(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str) {
        if (appLovinBidTokenCollectionListener != null) {
            AppLovinSdkUtils.runOnUiThread(new YA2(appLovinBidTokenCollectionListener, str, 0));
        }
    }

    /* renamed from: b */
    public static void m15596b(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str) {
        if (appLovinBidTokenCollectionListener != null) {
            AppLovinSdkUtils.runOnUiThread(new YA2(appLovinBidTokenCollectionListener, str, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m15610c(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str) {
        try {
            appLovinBidTokenCollectionListener.onBidTokenCollected(str);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify bid token listener about successful bid token collection", th);
            m15611c("onBidTokenCollected", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m15619d(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str) {
        try {
            appLovinBidTokenCollectionListener.onBidTokenCollectionFailed(str);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify bid token listener about bid token collection failure", th);
            m15611c("onBidTokenCollectionFailed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ void m15622e(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        try {
            appLovinAdViewEventListener.adLeftApplication(m15535a(appLovinAd), appLovinAdView);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad event listener about application leave event", th);
        }
    }

    /* renamed from: a */
    public static void m15560a(AppLovinAdDisplayListener appLovinAdDisplayListener, String str) {
        if (appLovinAdDisplayListener instanceof InterfaceC2712p2) {
            AppLovinSdkUtils.runOnUiThread(new FA2(27, (InterfaceC2712p2) appLovinAdDisplayListener, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15591b(AppLovinAdDisplayListener appLovinAdDisplayListener, String str) {
        ((InterfaceC2712p2) appLovinAdDisplayListener).onAdDisplayFailed(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static /* synthetic */ void m15631f(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        try {
            appLovinAdRewardListener.userRewardVerified(m15535a(appLovinAd), map);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad reward listener about successful reward validation request", th);
        }
    }

    /* renamed from: b */
    public static void m15590b(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdDisplayListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new XA2(appLovinAdDisplayListener, appLovinAd, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ void m15626e(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        try {
            appLovinAdRewardListener.userOverQuota(m15535a(appLovinAd), map);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad reward listener about exceeding quota", th);
        }
    }

    /* renamed from: a */
    public static void m15559a(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdDisplayListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new XA2(appLovinAdDisplayListener, appLovinAd, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15589b(AppLovinAdClickListener appLovinAdClickListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdClickListener.adClicked(m15535a(appLovinAd));
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being clicked", th);
            m15611c("adClicked", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m15608c(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdDisplayListener.adDisplayed(m15535a(appLovinAd));
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being displayed", th);
            m15611c("adDisplayed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m15617d(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdDisplayListener.adHidden(m15535a(appLovinAd));
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being hidden", th);
            m15611c("adHidden", th);
        }
    }

    /* renamed from: f */
    public static void m15629f(MaxAdListener maxAdListener, MaxAd maxAd) {
        m15630f(maxAdListener, maxAd, false);
    }

    /* renamed from: a */
    public static void m15558a(AppLovinAdClickListener appLovinAdClickListener, AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdClickListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new FA2(23, appLovinAdClickListener, appLovinAd));
    }

    /* renamed from: e */
    public static void m15624e(MaxAdListener maxAdListener, MaxAd maxAd) {
        m15625e(maxAdListener, maxAd, false);
    }

    /* renamed from: f */
    public static void m15630f(MaxAdListener maxAdListener, MaxAd maxAd, boolean z) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new TA2(z, maxAdListener, maxAd, 1));
    }

    /* renamed from: a */
    public static void m15563a(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdVideoPlaybackListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new FA2(28, appLovinAdVideoPlaybackListener, appLovinAd));
    }

    /* renamed from: e */
    public static void m15625e(MaxAdListener maxAdListener, MaxAd maxAd, boolean z) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new TA2(z, maxAdListener, maxAd, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static /* synthetic */ void m15632f(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m15613c(z)) {
            try {
                maxAdListener.onAdLoaded(maxAd);
                return;
            } catch (Throwable th) {
                m15569a(C5242pg.f37035j, th, z);
                m15600b("maxAdLoaded", th, z);
                return;
            }
        }
        maxAdListener.onAdLoaded(maxAd);
    }

    /* renamed from: a */
    public static void m15564a(final AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, final AppLovinAd appLovinAd, final double d, final boolean z) {
        if (appLovinAd == null || appLovinAdVideoPlaybackListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: VA2
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2850x2.m15595b(AppLovinAdVideoPlaybackListener.this, appLovinAd, d, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15594b(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdVideoPlaybackListener.videoPlaybackBegan(m15535a(appLovinAd));
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad playback began", th);
        }
    }

    /* renamed from: c */
    public static void m15604c(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new UA2(appLovinAdViewEventListener, appLovinAd, appLovinAdView, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m15614d(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        try {
            appLovinAdViewEventListener.adClosedFullscreen(m15535a(appLovinAd), appLovinAdView);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad event listener about fullscreen closed event", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ void m15627e(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m15613c(z)) {
            try {
                maxAdListener.onAdHidden(maxAd);
                return;
            } catch (Throwable th) {
                m15569a("onAdHidden", th, z);
                m15600b("maxAdHidden", th, z);
                return;
            }
        }
        maxAdListener.onAdHidden(maxAd);
    }

    /* renamed from: a */
    public static void m15536a(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new UA2(appLovinAdViewEventListener, appLovinAd, appLovinAdView, 0));
    }

    /* renamed from: c */
    public static void m15609c(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new SA2(appLovinAdRewardListener, appLovinAd, map, 2));
    }

    /* renamed from: a */
    public static void m15537a(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Yz2(appLovinAdViewEventListener, appLovinAd, appLovinAdView, appLovinAdViewDisplayErrorCode, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15595b(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAd appLovinAd, double d, boolean z) {
        try {
            appLovinAdVideoPlaybackListener.videoPlaybackEnded(m15535a(appLovinAd), d, z);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad playback ended", th);
        }
    }

    /* renamed from: c */
    public static void m15605c(MaxAdListener maxAdListener, MaxAd maxAd) {
        m15606c(maxAdListener, maxAd, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m15618d(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        try {
            appLovinAdRewardListener.userRewardRejected(m15535a(appLovinAd), map);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad reward listener about reward validation request being rejected", th);
        }
    }

    /* renamed from: a */
    public static void m15562a(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new SA2(appLovinAdRewardListener, appLovinAd, map, 1));
    }

    /* renamed from: c */
    public static void m15606c(MaxAdListener maxAdListener, MaxAd maxAd, boolean z) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new TA2(z, maxAdListener, maxAd, 3));
    }

    /* renamed from: a */
    public static void m15561a(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, int i) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new RunnableC6677hB(appLovinAdRewardListener, appLovinAd, i, 14));
    }

    /* renamed from: b */
    public static void m15581b(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new UA2(appLovinAdViewEventListener, appLovinAd, appLovinAdView, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m15612c(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m15613c(z)) {
            try {
                maxAdListener.onAdDisplayed(maxAd);
                return;
            } catch (Throwable th) {
                m15569a("onAdDisplayed", th, z);
                m15600b("maxAdDisplayed", th, z);
                return;
            }
        }
        maxAdListener.onAdDisplayed(maxAd);
    }

    /* renamed from: d */
    public static void m15615d(MaxAdListener maxAdListener, MaxAd maxAd) {
        m15616d(maxAdListener, maxAd, false);
    }

    /* renamed from: a */
    public static void m15547a(MaxAdListener maxAdListener, String str, MaxError maxError) {
        m15548a(maxAdListener, str, maxError, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15582b(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        try {
            appLovinAdViewEventListener.adFailedToDisplay(m15535a(appLovinAd), appLovinAdView, appLovinAdViewDisplayErrorCode);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad event listener about display failed event", th);
        }
    }

    /* renamed from: d */
    public static void m15616d(MaxAdListener maxAdListener, MaxAd maxAd, boolean z) {
        if (maxAd == null || !(maxAdListener instanceof MaxAdViewAdListener)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new TA2(z, (MaxAdViewAdListener) maxAdListener, maxAd, 5));
    }

    /* renamed from: a */
    public static void m15548a(MaxAdListener maxAdListener, String str, MaxError maxError, boolean z) {
        if (str == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new G20(z, maxAdListener, str, maxError, 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15575a(boolean z, MaxAdListener maxAdListener, String str, MaxError maxError) {
        if (m15613c(z)) {
            try {
                maxAdListener.onAdLoadFailed(str, maxError);
                return;
            } catch (Throwable th) {
                m15569a(C5242pg.f37027b, th, z);
                m15600b("maxAdLoadFailed", th, z);
                return;
            }
        }
        maxAdListener.onAdLoadFailed(str, maxError);
    }

    /* renamed from: b */
    public static void m15593b(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new SA2(appLovinAdRewardListener, appLovinAd, map, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m15620d(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m15613c(z)) {
            try {
                SpecialsBridge.appLovinMaxAdViewAdListenerOnAdExpanded((MaxAdViewAdListener) maxAdListener, maxAd);
                return;
            } catch (Throwable th) {
                m15569a("onAdExpanded", th, z);
                m15600b("maxAdExpanded", th, z);
                return;
            }
        }
        SpecialsBridge.appLovinMaxAdViewAdListenerOnAdExpanded((MaxAdViewAdListener) maxAdListener, maxAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15592b(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, int i) {
        try {
            appLovinAdRewardListener.validationRequestFailed(m15535a(appLovinAd), i);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify ad reward listener about reward validation request failing", th);
        }
    }

    /* renamed from: c */
    private static boolean m15613c(boolean z) {
        return z ? f26283a : f26284b;
    }

    /* renamed from: b */
    public static void m15585b(MaxAdListener maxAdListener, MaxAd maxAd) {
        m15586b(maxAdListener, maxAd, false);
    }

    /* renamed from: c */
    private static void m15611c(String str, Throwable th) {
        C2782l c2782l = C2782l.f25691E0;
        if (c2782l != null) {
            c2782l.m14617E().m14049a("ListenerCallbackInvoker", str, th);
        }
    }

    /* renamed from: b */
    public static void m15586b(MaxAdListener maxAdListener, MaxAd maxAd, boolean z) {
        if (maxAd == null || !(maxAdListener instanceof MaxAdViewAdListener)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new TA2(z, (MaxAdViewAdListener) maxAdListener, maxAd, 4));
    }

    /* renamed from: a */
    public static void m15541a(MaxAdListener maxAdListener, MaxAd maxAd) {
        m15546a(maxAdListener, maxAd, false);
    }

    /* renamed from: a */
    public static void m15546a(MaxAdListener maxAdListener, MaxAd maxAd, boolean z) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new TA2(z, maxAdListener, maxAd, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15602b(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m15613c(z)) {
            try {
                ((MaxAdViewAdListener) maxAdListener).onAdCollapsed(maxAd);
                return;
            } catch (Throwable th) {
                m15569a("onAdCollapsed", th, z);
                m15600b("maxAdCollapsed", th, z);
                return;
            }
        }
        ((MaxAdViewAdListener) maxAdListener).onAdCollapsed(maxAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15572a(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m15613c(z)) {
            try {
                maxAdListener.onAdClicked(maxAd);
                return;
            } catch (Throwable th) {
                m15569a(C5242pg.f37031f, th, z);
                m15600b("maxAdClicked", th, z);
                return;
            }
        }
        maxAdListener.onAdClicked(maxAd);
    }

    /* renamed from: b */
    public static void m15588b(MaxNativeAdListener maxNativeAdListener, MaxAd maxAd, boolean z) {
        if (maxAd == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new WA2(z, maxNativeAdListener, maxAd, 1));
    }

    /* renamed from: a */
    public static void m15542a(MaxAdListener maxAdListener, MaxAd maxAd, MaxError maxError) {
        m15543a(maxAdListener, maxAd, maxError, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15603b(boolean z, MaxNativeAdListener maxNativeAdListener, MaxAd maxAd) {
        if (m15613c(z)) {
            try {
                maxNativeAdListener.onNativeAdExpired(maxAd);
                return;
            } catch (Throwable th) {
                m15569a("onNativeAdExpired", th, z);
                m15600b("maxNativeAdExpired", th, z);
                return;
            }
        }
        maxNativeAdListener.onNativeAdExpired(maxAd);
    }

    /* renamed from: a */
    public static void m15543a(MaxAdListener maxAdListener, MaxAd maxAd, MaxError maxError, boolean z) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new G20(z, maxAdListener, maxAd, maxError, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15573a(boolean z, MaxAdListener maxAdListener, MaxAd maxAd, MaxError maxError) {
        if (m15613c(z)) {
            try {
                maxAdListener.onAdDisplayFailed(maxAd, maxError);
                return;
            } catch (Throwable th) {
                m15569a("onAdDisplayFailed", th, z);
                m15600b("maxAdDisplayFailed", th, z);
                return;
            }
        }
        maxAdListener.onAdDisplayFailed(maxAd, maxError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15597b(AppLovinPostbackListener appLovinPostbackListener, String str) {
        try {
            appLovinPostbackListener.onPostbackSuccess(str);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify AppLovinPostbackListener about postback URL (" + str + ") executed", th);
        }
    }

    /* renamed from: a */
    public static void m15551a(MaxAdRevenueListener maxAdRevenueListener, MaxAd maxAd) {
        m15552a(maxAdRevenueListener, maxAd, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15598b(AppLovinPostbackListener appLovinPostbackListener, String str, int i) {
        try {
            appLovinPostbackListener.onPostbackFailure(str, i);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify AppLovinPostbackListener about postback URL (" + str + ") failing to execute with error code (" + i + "):", th);
        }
    }

    /* renamed from: a */
    public static void m15552a(MaxAdRevenueListener maxAdRevenueListener, MaxAd maxAd, boolean z) {
        if (maxAd == null || maxAdRevenueListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new RunnableC10073a52(z, maxAdRevenueListener, maxAd, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15577a(boolean z, MaxAdRevenueListener maxAdRevenueListener, MaxAd maxAd) {
        if (m15613c(z)) {
            try {
                maxAdRevenueListener.onAdRevenuePaid(maxAd);
                return;
            } catch (Throwable th) {
                m15569a("onAdRevenuePaid", th, z);
                m15600b("maxAdPaidRevenue", th, z);
                return;
            }
        }
        maxAdRevenueListener.onAdRevenuePaid(maxAd);
    }

    /* renamed from: b */
    public static void m15584b(AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, AppLovinError appLovinError) {
        if (appLovinNativeAdLoadListener != null) {
            AppLovinSdkUtils.runOnUiThread(new FA2(24, appLovinNativeAdLoadListener, appLovinError));
        }
    }

    /* renamed from: b */
    public static void m15583b(AppLovinNativeAdEventListener appLovinNativeAdEventListener, AppLovinNativeAd appLovinNativeAd) {
        if (appLovinNativeAdEventListener != null) {
            AppLovinSdkUtils.runOnUiThread(new FA2(26, appLovinNativeAdEventListener, appLovinNativeAd));
        }
    }

    /* renamed from: b */
    public static void m15587b(MaxAdReviewListener maxAdReviewListener, String str, MaxAd maxAd) {
        m15554a(maxAdReviewListener, str, maxAd, false);
    }

    /* renamed from: b */
    private static void m15599b(String str, Throwable th) {
        C2803p.m15043c("ListenerCallbackInvoker", "Error in publisher callback '" + str + "'", th);
    }

    /* renamed from: b */
    private static void m15600b(String str, Throwable th, boolean z) {
        if (C2782l.f25691E0 != null) {
            C2782l.f25691E0.m14617E().m14053a("ListenerCallbackInvoker", str, th, CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "isPublisherCallback=" + z));
        }
    }

    /* renamed from: a */
    public static void m15549a(MaxAdRequestListener maxAdRequestListener, String str) {
        m15550a(maxAdRequestListener, str, false);
    }

    /* renamed from: a */
    public static void m15550a(MaxAdRequestListener maxAdRequestListener, String str, boolean z) {
        if (str == null || maxAdRequestListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new RunnableC10073a52(z, maxAdRequestListener, str, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15576a(boolean z, MaxAdRequestListener maxAdRequestListener, String str) {
        if (m15613c(z)) {
            try {
                maxAdRequestListener.onAdRequestStarted(str);
                return;
            } catch (Throwable th) {
                m15569a("onAdRequestStarted", th, z);
                m15600b("maxAdRequestStarted", th, z);
                return;
            }
        }
        maxAdRequestListener.onAdRequestStarted(str);
    }

    /* renamed from: a */
    public static void m15540a(MaxAdExpirationListener maxAdExpirationListener, MaxAd maxAd, MaxAd maxAd2, boolean z) {
        if (maxAd == null || maxAd2 == null || maxAdExpirationListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new G20(z, maxAdExpirationListener, maxAd, maxAd2, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15571a(boolean z, MaxAdExpirationListener maxAdExpirationListener, MaxAd maxAd, MaxAd maxAd2) {
        if (m15613c(z)) {
            try {
                maxAdExpirationListener.onExpiredAdReloaded(maxAd, maxAd2);
                return;
            } catch (Throwable th) {
                m15569a("onExpiredAdReloaded", th, z);
                m15600b("maxExpiredAdReloaded", th, z);
                return;
            }
        }
        maxAdExpirationListener.onExpiredAdReloaded(maxAd, maxAd2);
    }

    /* renamed from: a */
    public static void m15544a(MaxAdListener maxAdListener, MaxAd maxAd, MaxReward maxReward) {
        m15545a(maxAdListener, maxAd, maxReward, false);
    }

    /* renamed from: a */
    public static void m15545a(MaxAdListener maxAdListener, MaxAd maxAd, MaxReward maxReward, boolean z) {
        if (maxAd == null || !(maxAdListener instanceof MaxRewardedAdListener)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new G20(z, (MaxRewardedAdListener) maxAdListener, maxAd, maxReward, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15574a(boolean z, MaxAdListener maxAdListener, MaxAd maxAd, MaxReward maxReward) {
        if (m15613c(z)) {
            try {
                ((MaxRewardedAdListener) maxAdListener).onUserRewarded(maxAd, maxReward);
                return;
            } catch (Throwable th) {
                m15569a("onUserRewarded", th, z);
                m15600b("maxRewardedUser", th, z);
                return;
            }
        }
        ((MaxRewardedAdListener) maxAdListener).onUserRewarded(maxAd, maxReward);
    }

    /* renamed from: a */
    public static void m15556a(MaxNativeAdListener maxNativeAdListener, MaxNativeAdView maxNativeAdView, MaxAd maxAd, boolean z) {
        if (maxAd == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new G20(z, maxNativeAdListener, maxNativeAdView, maxAd, 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15579a(boolean z, MaxNativeAdListener maxNativeAdListener, MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        if (m15613c(z)) {
            try {
                SpecialsBridge.maxNativeAdListenerOnNativeAdLoaded(maxNativeAdListener, maxNativeAdView, maxAd);
                return;
            } catch (Throwable th) {
                m15569a("onNativeAdLoaded", th, z);
                m15600b("maxNativeAdLoaded", th, z);
                return;
            }
        }
        SpecialsBridge.maxNativeAdListenerOnNativeAdLoaded(maxNativeAdListener, maxNativeAdView, maxAd);
    }

    /* renamed from: a */
    public static void m15557a(MaxNativeAdListener maxNativeAdListener, String str, MaxError maxError, boolean z) {
        if (str == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new G20(z, maxNativeAdListener, str, maxError, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15580a(boolean z, MaxNativeAdListener maxNativeAdListener, String str, MaxError maxError) {
        if (m15613c(z)) {
            try {
                maxNativeAdListener.onNativeAdLoadFailed(str, maxError);
                return;
            } catch (Throwable th) {
                m15569a("onNativeAdLoadFailed", th, z);
                m15600b("maxNativeAdLoadFailed", th, z);
                return;
            }
        }
        maxNativeAdListener.onNativeAdLoadFailed(str, maxError);
    }

    /* renamed from: a */
    public static void m15555a(MaxNativeAdListener maxNativeAdListener, MaxAd maxAd, boolean z) {
        if (maxAd == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z, new WA2(z, maxNativeAdListener, maxAd, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15578a(boolean z, MaxNativeAdListener maxNativeAdListener, MaxAd maxAd) {
        if (m15613c(z)) {
            try {
                maxNativeAdListener.onNativeAdClicked(maxAd);
                return;
            } catch (Throwable th) {
                m15569a("onNativeAdClicked", th, z);
                m15600b("maxNativeAdClicked", th, z);
                return;
            }
        }
        maxNativeAdListener.onNativeAdClicked(maxAd);
    }

    /* renamed from: a */
    public static void m15566a(AppLovinPostbackListener appLovinPostbackListener, String str) {
        if (appLovinPostbackListener != null) {
            AppLovinSdkUtils.runOnUiThread(new FA2(25, appLovinPostbackListener, str));
        }
    }

    /* renamed from: a */
    public static void m15567a(AppLovinPostbackListener appLovinPostbackListener, String str, int i) {
        if (appLovinPostbackListener != null) {
            AppLovinSdkUtils.runOnUiThread(new RunnableC6677hB(appLovinPostbackListener, str, i, 13));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15539a(AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, AppLovinError appLovinError) {
        try {
            appLovinNativeAdLoadListener.onNativeAdLoadFailed(appLovinError);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify native ad event listener about ad failing to load", th);
            m15611c("nativeAdLoadFailed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15538a(AppLovinNativeAdEventListener appLovinNativeAdEventListener, AppLovinNativeAd appLovinNativeAd) {
        try {
            appLovinNativeAdEventListener.onNativeAdClicked(appLovinNativeAd);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify native ad event listener about ad click", th);
            m15611c("nativeAdClicked", th);
        }
    }

    /* renamed from: a */
    public static void m15554a(MaxAdReviewListener maxAdReviewListener, String str, MaxAd maxAd, boolean z) {
        if (maxAdReviewListener != null) {
            AppLovinSdkUtils.runOnUiThread(z, new RunnableC11393iA2(maxAdReviewListener, str, maxAd, 15));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15553a(MaxAdReviewListener maxAdReviewListener, String str, MaxAd maxAd) {
        try {
            maxAdReviewListener.onCreativeIdGenerated(str, maxAd);
        } catch (Throwable th) {
            C2803p.m15043c("ListenerCallbackInvoker", "Unable to notify Ad Review creative id generated", th);
            m15611c("adReviewCreativeIdGenerated", th);
        }
    }

    /* renamed from: a */
    private static AppLovinAd m15535a(AppLovinAd appLovinAd) {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
        return appLovinAdImpl.getDummyAd() != null ? appLovinAdImpl.getDummyAd() : appLovinAd;
    }

    /* renamed from: a */
    private static void m15569a(String str, Throwable th, boolean z) {
        if (z) {
            m15599b(str, th);
        } else {
            m15568a(str, th);
        }
    }

    /* renamed from: a */
    private static void m15568a(String str, Throwable th) {
        C2803p.m15041b("ListenerCallbackInvoker", "Error in internal callback '" + str + "'", th);
    }
}
