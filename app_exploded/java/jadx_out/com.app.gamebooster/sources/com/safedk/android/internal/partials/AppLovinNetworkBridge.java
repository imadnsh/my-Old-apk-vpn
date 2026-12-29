package com.safedk.android.internal.partials;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.safedk.android.internal.C5653f;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* compiled from: AppLovinSourceFile */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes6.dex */
public class AppLovinNetworkBridge {
    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.m26786d("AppLovinNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AppLovinNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p() && targetInstance.getURL() != null) {
            try {
                String url = targetInstance.getURL().toString();
                Logger.m26788d("SafeDKNetwork", "urlConnectionGetInputStream : ", url, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()), ", SDK_PACKAGE_NAME =  ", C5666h.f41162a);
                Map<String, List<String>> headerFields = targetInstance.getHeaderFields();
                InputStream inputStream = null;
                try {
                    inputStream = targetInstance.getInputStream();
                } catch (Throwable th) {
                    Logger.m26788d("SafeDKNetwork", "Exception in urlConnectionGetInputStream : ", th.getMessage());
                }
                InputStream m25868a = CreativeInfoManager.m25868a(C5666h.f41162a, url, inputStream, headerFields);
                if ((targetInstance instanceof HttpURLConnection) && (m25868a instanceof C5653f)) {
                    Logger.m26788d("SafeDKNetwork", "following HttpURLConnection:", targetInstance, " and stream: ", m25868a);
                    C5653f c5653f = (C5653f) m25868a;
                    HttpURLConnection httpURLConnection = (HttpURLConnection) targetInstance;
                    NetworkBridge.f41089b.put(httpURLConnection, c5653f);
                    c5653f.m26746a(httpURLConnection);
                }
                return m25868a;
            } catch (Throwable th2) {
                Logger.m26790e("SafeDKNetwork", "urlConnectionGetInputStream exception", th2);
            }
        }
        return targetInstance.getInputStream();
    }

    public static OutputStream urlConnectionGetOutputStream(URLConnection targetInstance) throws IOException {
        Logger.m26786d("AppLovinNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AppLovinNetworkBridge;->urlConnectionGetOutputStream(Ljava/net/URLConnection;)Ljava/io/OutputStream;");
        OutputStream outputStream = targetInstance.getOutputStream();
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p() && targetInstance.getURL() != null) {
            try {
                String url = targetInstance.getURL().toString();
                Logger.m26788d("SafeDKNetwork", "urlConnectionGetOutputStream url=", url, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()), ", SDK_PACKAGE_NAME = ", C5666h.f41162a);
                return CreativeInfoManager.m25869a(C5666h.f41162a, url, outputStream);
            } catch (Throwable th) {
                Logger.m26790e("SafeDKNetwork", "urlConnectionGetOutputStream exception", th);
            }
        }
        return outputStream;
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        String str;
        Logger.m26786d("AppLovinNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AppLovinNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        int responseCode = targetInstance.getResponseCode();
        try {
            if (targetInstance.getURL() != null) {
                str = targetInstance.getURL().toString();
            } else {
                str = null;
            }
            Logger.m26788d("SafeDKNetwork", "httpUrlConnectionGetResponseCode - sdk=", C5666h.f41162a, ", response code= ", Integer.valueOf(responseCode), ", url= ", str);
            if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p() && responseCode >= 200 && responseCode < 300 && CreativeInfoManager.m25904a(C5666h.f41162a, AdNetworkConfiguration.USE_INPUT_STREAM_EVENT_AS_RESOURCE_LOADED_INDICATION, false)) {
                CreativeInfoManager.onResourceLoaded(C5666h.f41162a, null, str);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "httpUrlConnectionGetResponseCode exception", th);
        }
        return responseCode;
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.m26786d("AppLovinNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AppLovinNetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
            try {
                Logger.m26788d("SafeDKNetwork", "httpUrlConnectionDisconnect", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                C5653f remove = NetworkBridge.f41089b.remove(targetInstance);
                if (remove != null) {
                    remove.m26744a();
                }
            } catch (Throwable th) {
                Logger.m26790e("SafeDKNetwork", "httpUrlConnectionDisconnect exception", th);
            }
        }
        targetInstance.disconnect();
    }

    public static void webviewLoadUrl(WebView targetInstance, String url) {
        Logger.m26786d("AppLovinNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AppLovinNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        try {
            Logger.m26788d("SafeDKNetwork", "webviewLoadUrl2. url: ", url, ", WebView address : ", targetInstance.toString(), ", SDK_PACKAGE_NAME = ", C5666h.f41162a);
            if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
                if (!TextUtils.isEmpty(url) && !url.startsWith("javascript:")) {
                    NetworkBridge.logWebviewLoadURLRequest(C5666h.f41162a, targetInstance, url);
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(C5666h.f41162a);
                    if (m25939j != null && m25939j.mo25822d().m25998b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION)) {
                        CreativeInfoManager.m25889a(url, (String) null, targetInstance, C5666h.f41162a);
                    }
                    SafeDKWebAppInterface.m26665a(C5666h.f41162a, targetInstance, url, true);
                }
                Logger.m26788d("SafeDKNetwork", "webviewLoadUrl2 loadUrl url is null or a javascript command : ", url);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewLoadUrl2 exception", th);
        }
        targetInstance.loadUrl(url);
    }

    public static void webviewLoadDataWithBaseURL(WebView targetInstance, String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        Logger.m26786d("AppLovinNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AppLovinNetworkBridge;->webviewLoadDataWithBaseURL(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        String str = data;
        try {
            if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
                Logger.m26788d("SafeDKNetwork", "webviewLoadDataWithBaseURL: ", baseUrl, ", WebView address : ", targetInstance.toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()), ", SDK_PACKAGE_NAME = ", C5666h.f41162a);
                CreativeInfoManager.m25889a(baseUrl, str, targetInstance, C5666h.f41162a);
                SafeDKWebAppInterface.m26665a(C5666h.f41162a, targetInstance, str, true);
            }
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(C5666h.f41162a);
            if (m25939j != null) {
                str = m25939j.mo25772a(targetInstance, baseUrl, str);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewLoadDataWithBaseURL exception", th);
        }
        String data2 = str;
        targetInstance.loadDataWithBaseURL(baseUrl, data2, mimeType, encoding, historyUrl);
    }

    public static void webviewLoadData(WebView targetInstance, String data, String mimeType, String encoding) {
        Logger.m26786d("AppLovinNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AppLovinNetworkBridge;->webviewLoadData(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        try {
            boolean z = SafeDK.getInstance() != null && SafeDK.getInstance().m25143p();
            Logger.m26788d("SafeDKNetwork", "webviewLoadData invoked, WebView address : ", targetInstance, ", isSafeDKInitialized = ", Boolean.valueOf(z), ", SDK_PACKAGE_NAME = ", C5666h.f41162a);
            if (z) {
                CreativeInfoManager.m25889a((String) null, data, targetInstance, C5666h.f41162a);
                SafeDKWebAppInterface.m26665a(C5666h.f41162a, targetInstance, data, true);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewLoadData exception", th);
        }
        targetInstance.loadData(data, mimeType, encoding);
    }

    @SuppressLint({"AddJavascriptInterface", "JavascriptInterface"})
    public static void webviewAddJavascriptInterface(WebView targetInstance, Object object, String name) {
        Logger.m26786d("AppLovinNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AppLovinNetworkBridge;->webviewAddJavascriptInterface(Landroid/webkit/WebView;Ljava/lang/Object;Ljava/lang/String;)V");
        try {
            Logger.m26788d("SafeDKNetwork", "onAddedJavascriptInterface invoked, WebView address: ", targetInstance, ", SDK_PACKAGE_NAME: ", C5666h.f41162a, " object is: ", object, " and name: ", name);
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(C5666h.f41162a);
            if (m25939j != null) {
                m25939j.mo25785a(targetInstance, object);
            } else {
                Logger.m26788d("SafeDKNetwork", "onAddedJavascriptInterface invoked, discovery not found for sdk: ", C5666h.f41162a, ", add to pending list");
                AbstractC5606d.m26074b(targetInstance, object);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewAddJavascriptInterface exception", th);
        }
        targetInstance.addJavascriptInterface(object, name);
    }

    public static String stringInit(byte[] bytes, String charSet) throws UnsupportedEncodingException {
        Logger.m26786d("AppLovinNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/AppLovinNetworkBridge;->stringInit([BLjava/lang/String;)Ljava/lang/String;");
        String str = new String(bytes, charSet);
        try {
            if (SafeDK.m25067ad()) {
                CreativeInfoManager.m25923c(C5666h.f41162a, str);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "stringInit exception", th);
        }
        return str;
    }
}
