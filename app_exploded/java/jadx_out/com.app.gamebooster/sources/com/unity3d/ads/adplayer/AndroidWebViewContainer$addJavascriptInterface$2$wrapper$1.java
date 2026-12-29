package com.unity3d.ads.adplayer;

import android.webkit.JavascriptInterface;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.adplayer.model.WebViewBridgeInterface;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"com/unity3d/ads/adplayer/AndroidWebViewContainer$addJavascriptInterface$2$wrapper$1", "Lcom/unity3d/ads/adplayer/model/WebViewBridgeInterface;", "", "message", "LTi2;", "handleInvocation", "(Ljava/lang/String;)V", "callbackId", "callbackStatus", "rawParameters", "handleCallback", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidWebViewContainer$addJavascriptInterface$2$wrapper$1 implements WebViewBridgeInterface {
    final /* synthetic */ WebViewBridge $webViewBridgeInterface;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndroidWebViewContainer$addJavascriptInterface$2$wrapper$1(WebViewBridge webViewBridge) {
        this(webViewBridge, null);
        Logger.m26786d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adplayer/AndroidWebViewContainer$addJavascriptInterface$2$wrapper$1;-><init>(Lcom/unity3d/ads/adplayer/WebViewBridge;)V");
        CreativeInfoManager.onWebviewInterfaceConstruction("com.unity3d.ads", this);
    }

    private AndroidWebViewContainer$addJavascriptInterface$2$wrapper$1(WebViewBridge p1, StatsEvent p2) {
        Logger.m26786d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adplayer/AndroidWebViewContainer$addJavascriptInterface$2$wrapper$1;-><init>(Lcom/unity3d/ads/adplayer/WebViewBridge;)V");
        if ("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adplayer/AndroidWebViewContainer$addJavascriptInterface$2$wrapper$1;-><init>(Lcom/unity3d/ads/adplayer/WebViewBridge;)V" == 0) {
            this.$webViewBridgeInterface = p1;
        } else {
            this.$webViewBridgeInterface = p1;
        }
    }

    @Override // com.unity3d.ads.adplayer.model.WebViewBridgeInterface
    @JavascriptInterface
    public void handleCallback(String callbackId, String callbackStatus, String rawParameters) {
        AbstractC10379bz0.m10865q(callbackId, "callbackId");
        AbstractC10379bz0.m10865q(callbackStatus, "callbackStatus");
        AbstractC10379bz0.m10865q(rawParameters, "rawParameters");
        this.$webViewBridgeInterface.handleCallback(callbackId, callbackStatus, rawParameters);
    }

    @Override // com.unity3d.ads.adplayer.model.WebViewBridgeInterface
    @JavascriptInterface
    public void handleInvocation(String message) {
        Logger.m26786d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adplayer/AndroidWebViewContainer$addJavascriptInterface$2$wrapper$1;->handleInvocation(Ljava/lang/String;)V");
        CreativeInfoManager.onHandleInvocation("com.unity3d.ads", this, message);
        m27132x8320a7e6(message);
    }

    @JavascriptInterface
    /* renamed from: safedk_AndroidWebViewContainer$addJavascriptInterface$2$wrapper$1_handleInvocation_13f0ae608c73e26f83257d778e6067a1 */
    public void m27132x8320a7e6(String p0) {
        AbstractC10379bz0.m10865q(p0, "message");
        this.$webViewBridgeInterface.handleInvocation(p0);
    }
}
