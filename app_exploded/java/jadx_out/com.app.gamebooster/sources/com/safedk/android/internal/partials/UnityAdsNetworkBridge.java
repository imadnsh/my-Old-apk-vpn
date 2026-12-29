package com.safedk.android.internal.partials;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.Logger;

/* compiled from: UnityAdsSourceFile */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes6.dex */
public class UnityAdsNetworkBridge {
    public static void webviewLoadUrl(WebView targetInstance, String url) {
        Logger.m26786d("UnityAdsNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/UnityAdsNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        try {
            Logger.m26788d("SafeDKNetwork", "webviewLoadUrl2. url: ", url, ", WebView address : ", targetInstance.toString(), ", SDK_PACKAGE_NAME = ", "com.unity3d.ads");
            if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
                if (!TextUtils.isEmpty(url) && !url.startsWith("javascript:")) {
                    NetworkBridge.logWebviewLoadURLRequest("com.unity3d.ads", targetInstance, url);
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j("com.unity3d.ads");
                    if (m25939j != null && m25939j.mo25822d().m25998b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION)) {
                        CreativeInfoManager.m25889a(url, (String) null, targetInstance, "com.unity3d.ads");
                    }
                    SafeDKWebAppInterface.m26665a("com.unity3d.ads", targetInstance, url, true);
                }
                Logger.m26788d("SafeDKNetwork", "webviewLoadUrl2 loadUrl url is null or a javascript command : ", url);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewLoadUrl2 exception", th);
        }
        targetInstance.loadUrl(url);
    }

    public static void webviewLoadData(WebView targetInstance, String data, String mimeType, String encoding) {
        Logger.m26786d("UnityAdsNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/UnityAdsNetworkBridge;->webviewLoadData(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        try {
            boolean z = SafeDK.getInstance() != null && SafeDK.getInstance().m25143p();
            Logger.m26788d("SafeDKNetwork", "webviewLoadData invoked, WebView address : ", targetInstance, ", isSafeDKInitialized = ", Boolean.valueOf(z), ", SDK_PACKAGE_NAME = ", "com.unity3d.ads");
            if (z) {
                CreativeInfoManager.m25889a((String) null, data, targetInstance, "com.unity3d.ads");
                SafeDKWebAppInterface.m26665a("com.unity3d.ads", targetInstance, data, true);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewLoadData exception", th);
        }
        targetInstance.loadData(data, mimeType, encoding);
    }

    @SuppressLint({"AddJavascriptInterface", "JavascriptInterface"})
    public static void webviewAddJavascriptInterface(WebView targetInstance, Object object, String name) {
        Logger.m26786d("UnityAdsNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/UnityAdsNetworkBridge;->webviewAddJavascriptInterface(Landroid/webkit/WebView;Ljava/lang/Object;Ljava/lang/String;)V");
        try {
            Logger.m26788d("SafeDKNetwork", "onAddedJavascriptInterface invoked, WebView address: ", targetInstance, ", SDK_PACKAGE_NAME: ", "com.unity3d.ads", " object is: ", object, " and name: ", name);
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j("com.unity3d.ads");
            if (m25939j != null) {
                m25939j.mo25785a(targetInstance, object);
            } else {
                Logger.m26788d("SafeDKNetwork", "onAddedJavascriptInterface invoked, discovery not found for sdk: ", "com.unity3d.ads", ", add to pending list");
                AbstractC5606d.m26074b(targetInstance, object);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewAddJavascriptInterface exception", th);
        }
        targetInstance.addJavascriptInterface(object, name);
    }
}
