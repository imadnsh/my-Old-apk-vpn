package com.safedk.android.internal.partials;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* compiled from: LiftoffMonetizeSourceFile */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes6.dex */
public class LiftoffMonetizeNetworkBridge {
    public static void webviewLoadUrl(WebView targetInstance, String url) {
        Logger.m26786d("LiftoffMonetizeNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/LiftoffMonetizeNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V");
        try {
            Logger.m26788d("SafeDKNetwork", "webviewLoadUrl2. url: ", url, ", WebView address : ", targetInstance.toString(), ", SDK_PACKAGE_NAME = ", C5666h.f41165d);
            if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
                if (!TextUtils.isEmpty(url) && !url.startsWith("javascript:")) {
                    NetworkBridge.logWebviewLoadURLRequest(C5666h.f41165d, targetInstance, url);
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(C5666h.f41165d);
                    if (m25939j != null && m25939j.mo25822d().m25998b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION)) {
                        CreativeInfoManager.m25889a(url, (String) null, targetInstance, C5666h.f41165d);
                    }
                    SafeDKWebAppInterface.m26665a(C5666h.f41165d, targetInstance, url, true);
                }
                Logger.m26788d("SafeDKNetwork", "webviewLoadUrl2 loadUrl url is null or a javascript command : ", url);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewLoadUrl2 exception", th);
        }
        targetInstance.loadUrl(url);
    }

    public static void webviewLoadData(WebView targetInstance, String data, String mimeType, String encoding) {
        Logger.m26786d("LiftoffMonetizeNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/LiftoffMonetizeNetworkBridge;->webviewLoadData(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        try {
            boolean z = SafeDK.getInstance() != null && SafeDK.getInstance().m25143p();
            Logger.m26788d("SafeDKNetwork", "webviewLoadData invoked, WebView address : ", targetInstance, ", isSafeDKInitialized = ", Boolean.valueOf(z), ", SDK_PACKAGE_NAME = ", C5666h.f41165d);
            if (z) {
                CreativeInfoManager.m25889a((String) null, data, targetInstance, C5666h.f41165d);
                SafeDKWebAppInterface.m26665a(C5666h.f41165d, targetInstance, data, true);
            }
        } catch (Throwable th) {
            Logger.m26790e("SafeDKNetwork", "webviewLoadData exception", th);
        }
        targetInstance.loadData(data, mimeType, encoding);
    }

    public static Response okhttp3CallExecute(Call targetInstance) throws IOException {
        Logger.m26786d("LiftoffMonetizeNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/LiftoffMonetizeNetworkBridge;->okhttp3CallExecute(Lokhttp3/Call;)Lokhttp3/Response;");
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
            try {
                Request request = targetInstance.request();
                int identityHashCode = System.identityHashCode(request);
                String url = request.url().getUrl();
                NetworkBridge.RequestInfo requestInfo = NetworkBridge.f41091d.get(Integer.valueOf(identityHashCode));
                if (requestInfo == null) {
                    requestInfo = new NetworkBridge.RequestInfo(C5666h.f41165d, url);
                } else {
                    requestInfo.m26775a(url);
                }
                NetworkBridge.f41091d.put(Integer.valueOf(identityHashCode), requestInfo);
                Logger.m26788d("SafeDKNetwork", "retrofitCall_execute request id:", Integer.valueOf(identityHashCode), ", RequestInfo:", requestInfo, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            } catch (Throwable th) {
                Logger.m26788d("SafeDKNetwork", "retrofit|okhttp3 okhttp3.Call execute error ", th.getMessage());
            }
        }
        return targetInstance.execute();
    }

    public static void okhttp3CallEnqueue(Call targetInstance, Callback responseCallback) {
        Logger.m26786d("LiftoffMonetizeNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/LiftoffMonetizeNetworkBridge;->okhttp3CallEnqueue(Lokhttp3/Call;Lokhttp3/Callback;)V");
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
            try {
                Request request = targetInstance.request();
                int identityHashCode = System.identityHashCode(request);
                String url = request.url().getUrl();
                NetworkBridge.RequestInfo requestInfo = NetworkBridge.f41091d.get(Integer.valueOf(identityHashCode));
                if (requestInfo == null) {
                    requestInfo = new NetworkBridge.RequestInfo(C5666h.f41165d, url);
                } else {
                    requestInfo.m26775a(url);
                }
                NetworkBridge.f41091d.put(Integer.valueOf(identityHashCode), requestInfo);
                Logger.m26788d("SafeDKNetwork", "retrofitokhttp3Call_enqueue request id:", Integer.valueOf(identityHashCode), ", RequestInfo:", requestInfo, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            } catch (Throwable th) {
                Logger.m26788d("SafeDKNetwork", "retrofit|okhttp3.Call enqueue error ", th.getMessage());
            }
        }
        targetInstance.enqueue(responseCallback);
    }

    public static ResponseBody okhttp3Response_body(Response targetInstance) {
        Logger.m26786d("LiftoffMonetizeNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/LiftoffMonetizeNetworkBridge;->okhttp3Response_body(Lokhttp3/Response;)Lokhttp3/ResponseBody;");
        ResponseBody body = targetInstance.body();
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
            try {
                int identityHashCode = System.identityHashCode(targetInstance);
                NetworkBridge.RequestInfo remove = NetworkBridge.f41091d.remove(Integer.valueOf(identityHashCode));
                Logger.m26788d("SafeDKNetwork", "retrofitokhttp3Response_body response id ", Integer.valueOf(identityHashCode), ", info ", remove, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                if (remove != null) {
                    int identityHashCode2 = System.identityHashCode(body);
                    NetworkBridge.f41091d.put(Integer.valueOf(identityHashCode2), remove);
                    Logger.m26788d("SafeDKNetwork", "retrofitokhttp3Response_body, removing response Id:", Integer.valueOf(identityHashCode), ", adding  responseBodyId:", Integer.valueOf(identityHashCode2), ", RequestInfo:", remove);
                } else {
                    Logger.m26788d("SafeDKNetwork", "retrofitokhttp3Response_body, skipping response Id:", Integer.valueOf(identityHashCode));
                }
            } catch (Throwable th) {
                Logger.m26788d("SafeDKNetwork", "retrofitokhttp3Response_body error ", th.getMessage());
            }
        }
        return body;
    }

    public static BufferedSource retrofitExceptionCatchingRequestBody_source(ResponseBody targetInstance) {
        Logger.m26786d("LiftoffMonetizeNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/LiftoffMonetizeNetworkBridge;->retrofitExceptionCatchingRequestBody_source(Lokhttp3/ResponseBody;)Lokio/BufferedSource;");
        BufferedSource source = targetInstance.getSource();
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
            try {
                int identityHashCode = System.identityHashCode(targetInstance);
                Logger.m26788d("SafeDKNetwork", "retrofit|retrofitExceptionCatchingRequestBody_source bodyId ", Integer.valueOf(identityHashCode), " retroReq ", NetworkBridge.f41091d, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                NetworkBridge.RequestInfo requestInfo = NetworkBridge.f41091d.get(Integer.valueOf(identityHashCode));
                if (requestInfo != null) {
                    BufferedSource m25872a = CreativeInfoManager.m25872a(requestInfo.m26774a(), requestInfo.m26777b(), source, identityHashCode);
                    try {
                        Logger.m26788d("SafeDKNetwork", "retrofit|retrofitExceptionCatchingRequestBody_source found responseBodyId:", Integer.valueOf(identityHashCode), ", RequestInfo:", requestInfo, ", returning Source: ", m25872a);
                        return m25872a;
                    } catch (Throwable th) {
                        th = th;
                        source = m25872a;
                        Logger.m26788d("SafeDKNetwork", "retrofit|retrofitExceptionCatchingRequestBody_source error ", th.getMessage());
                        return source;
                    }
                }
                return source;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            return source;
        }
    }

    public static void webViewEvaluateJavaScript(WebView webView, String script, ValueCallback<String> resultCallback) {
        String mo25856w;
        Logger.m26786d("LiftoffMonetizeNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/LiftoffMonetizeNetworkBridge;->webViewEvaluateJavaScript(Landroid/webkit/WebView;Ljava/lang/String;Landroid/webkit/ValueCallback;)V");
        webView.evaluateJavascript(script, resultCallback);
        try {
            String mainSdkPackage = SdksMapping.getMainSdkPackage(C5666h.f41165d);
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
}
