package com.safedk.android.internal.partials;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.webkit.ValueCallback;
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
import com.safedk.android.utils.SdksMapping;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: IronSourceSourceFile */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes6.dex */
public class IronSourceNetworkBridge {
    public static InputStream urlConnectionGetInputStream(URLConnection targetInstance) throws IOException {
        Logger.m26786d("IronSourceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->urlConnectionGetInputStream(Ljava/net/URLConnection;)Ljava/io/InputStream;");
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p() && targetInstance.getURL() != null) {
            try {
                String url = targetInstance.getURL().toString();
                Logger.m26788d("SafeDKNetwork", "urlConnectionGetInputStream : ", url, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()), ", SDK_PACKAGE_NAME =  ", C5666h.f41167f);
                Map<String, List<String>> headerFields = targetInstance.getHeaderFields();
                InputStream inputStream = null;
                try {
                    inputStream = targetInstance.getInputStream();
                } catch (Throwable th) {
                    Logger.m26788d("SafeDKNetwork", "Exception in urlConnectionGetInputStream : ", th.getMessage());
                }
                InputStream m25868a = CreativeInfoManager.m25868a(C5666h.f41167f, url, inputStream, headerFields);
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
        Logger.m26786d("IronSourceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->urlConnectionGetOutputStream(Ljava/net/URLConnection;)Ljava/io/OutputStream;");
        OutputStream outputStream = targetInstance.getOutputStream();
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p() && targetInstance.getURL() != null) {
            try {
                String url = targetInstance.getURL().toString();
                Logger.m26788d("SafeDKNetwork", "urlConnectionGetOutputStream url=", url, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()), ", SDK_PACKAGE_NAME = ", C5666h.f41167f);
                return CreativeInfoManager.m25869a(C5666h.f41167f, url, outputStream);
            } catch (Throwable th) {
                Logger.m26790e("SafeDKNetwork", "urlConnectionGetOutputStream exception", th);
            }
        }
        return outputStream;
    }

    public static int httpUrlConnectionGetResponseCode(HttpURLConnection targetInstance) throws IOException {
        String str;
        Logger.m26786d("IronSourceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->httpUrlConnectionGetResponseCode(Ljava/net/HttpURLConnection;)I");
        int responseCode = targetInstance.getResponseCode();
        try {
            if (targetInstance.getURL() != null) {
                str = targetInstance.getURL().toString();
            } else {
                str = null;
            }
            Logger.m26788d("SafeDKNetwork", "httpUrlConnectionGetResponseCode - sdk=", C5666h.f41167f, ", response code= ", Integer.valueOf(responseCode), ", url= ", str);
            if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p() && responseCode >= 200 && responseCode < 300 && CreativeInfoManager.m25904a(C5666h.f41167f, AdNetworkConfiguration.USE_INPUT_STREAM_EVENT_AS_RESOURCE_LOADED_INDICATION, false)) {
                CreativeInfoManager.onResourceLoaded(C5666h.f41167f, null, str);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "httpUrlConnectionGetResponseCode exception", th);
        }
        return responseCode;
    }

    public static void httpUrlConnectionDisconnect(HttpURLConnection targetInstance) {
        Logger.m26786d("IronSourceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->httpUrlConnectionDisconnect(Ljava/net/HttpURLConnection;)V");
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
        Logger.m26786d("IronSourceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        try {
            Logger.m26788d("SafeDKNetwork", "webviewLoadUrl2. url: ", url, ", WebView address : ", targetInstance.toString(), ", SDK_PACKAGE_NAME = ", C5666h.f41167f);
            if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
                if (!TextUtils.isEmpty(url) && !url.startsWith("javascript:")) {
                    NetworkBridge.logWebviewLoadURLRequest(C5666h.f41167f, targetInstance, url);
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(C5666h.f41167f);
                    if (m25939j != null && m25939j.mo25822d().m25998b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION)) {
                        CreativeInfoManager.m25889a(url, (String) null, targetInstance, C5666h.f41167f);
                    }
                    SafeDKWebAppInterface.m26665a(C5666h.f41167f, targetInstance, url, true);
                }
                Logger.m26788d("SafeDKNetwork", "webviewLoadUrl2 loadUrl url is null or a javascript command : ", url);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewLoadUrl2 exception", th);
        }
        targetInstance.loadUrl(url);
    }

    @SuppressLint({"AddJavascriptInterface", "JavascriptInterface"})
    public static void webviewAddJavascriptInterface(WebView targetInstance, Object object, String name) {
        Logger.m26786d("IronSourceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->webviewAddJavascriptInterface(Landroid/webkit/WebView;Ljava/lang/Object;Ljava/lang/String;)V");
        try {
            Logger.m26788d("SafeDKNetwork", "onAddedJavascriptInterface invoked, WebView address: ", targetInstance, ", SDK_PACKAGE_NAME: ", C5666h.f41167f, " object is: ", object, " and name: ", name);
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(C5666h.f41167f);
            if (m25939j != null) {
                m25939j.mo25785a(targetInstance, object);
            } else {
                Logger.m26788d("SafeDKNetwork", "onAddedJavascriptInterface invoked, discovery not found for sdk: ", C5666h.f41167f, ", add to pending list");
                AbstractC5606d.m26074b(targetInstance, object);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewAddJavascriptInterface exception", th);
        }
        targetInstance.addJavascriptInterface(object, name);
    }

    public static void webViewEvaluateJavaScript(WebView webView, String script, ValueCallback<String> resultCallback) {
        String mo25856w;
        Logger.m26786d("IronSourceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->webViewEvaluateJavaScript(Landroid/webkit/WebView;Ljava/lang/String;Landroid/webkit/ValueCallback;)V");
        webView.evaluateJavascript(script, resultCallback);
        try {
            String mainSdkPackage = SdksMapping.getMainSdkPackage(C5666h.f41167f);
            Logger.printFullVerboseLog("SafeDKNetwork", "on evaluate javascript with package name: ", mainSdkPackage, " view: ", webView, " and script: \n", script);
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(mainSdkPackage);
            if (m25939j != null && (mo25856w = m25939j.mo25856w(script)) != null) {
                Logger.m26788d("SafeDKNetwork", "evaluate JS - the ad id found is: ", mo25856w);
                m25939j.mo25778a(webView, mo25856w);
            }
        } catch (Throwable th) {
            Logger.m26788d("SafeDKNetwork", "exception in evaluate JS: ", th);
        }
    }

    public static JSONObject jsonObjectInit() {
        Logger.m26786d("IronSourceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;");
        return new JSONObject();
    }

    public static JSONObject jsonObjectInit(String message) throws JSONException {
        Logger.m26786d("IronSourceNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit(Ljava/lang/String;)Lorg/json/JSONObject;");
        try {
            String m25925d = CreativeInfoManager.m25925d(C5666h.f41167f, message);
            if (m25925d != null) {
                message = m25925d;
            }
            if (SafeDK.m25067ad()) {
                CreativeInfoManager.m25923c(C5666h.f41167f, message);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "jsonObjectInit exception", th);
        }
        return new JSONObject(message);
    }
}
