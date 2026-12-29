package com.safedk.android.internal.partials;

import android.text.TextUtils;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.C5653f;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes6.dex */
public class NetworkBridge {

    /* renamed from: a */
    public static final String f41088a = "javascript:";

    /* renamed from: b */
    public static ConcurrentHashMap<HttpURLConnection, C5653f> f41089b = new ConcurrentHashMap<>();

    /* renamed from: c */
    static final ExecutorService f41090c = Executors.newFixedThreadPool(3);

    /* renamed from: d */
    public static ConcurrentHashMap<Integer, RequestInfo> f41091d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private static final String f41092e = "SafeDKNetwork";

    /* renamed from: f */
    private static final String f41093f = "";

    public static class RequestInfo {

        /* renamed from: a */
        private String f41097a;

        /* renamed from: b */
        private String f41098b;

        /* renamed from: c */
        private String f41099c = null;

        /* renamed from: d */
        private ByteArrayOutputStream f41100d = new ByteArrayOutputStream();

        public RequestInfo(String sdkPackageName, String url) {
            this.f41097a = null;
            this.f41098b = null;
            this.f41097a = sdkPackageName;
            this.f41098b = url;
        }

        /* renamed from: a */
        public String m26774a() {
            return this.f41097a;
        }

        /* renamed from: b */
        public String m26777b() {
            return this.f41098b;
        }

        /* renamed from: c */
        public String m26778c() {
            if (this.f41099c == null) {
                this.f41099c = this.f41100d.toString();
            }
            return this.f41099c;
        }

        /* renamed from: d */
        public boolean m26779d() {
            return (TextUtils.isEmpty(this.f41097a) || TextUtils.isEmpty(this.f41098b)) ? false : true;
        }

        /* renamed from: a */
        public void m26776a(byte[] bArr, long j) {
            this.f41100d.write(bArr, 0, (int) j);
        }

        public String toString() {
            return "Info{" + this.f41097a + " " + this.f41098b + "}";
        }

        /* renamed from: a */
        public void m26775a(String str) {
            this.f41098b = str;
        }
    }

    public static void disposeOfConnectionToStreamMapping(HttpURLConnection connection) {
        try {
            f41089b.remove(connection);
        } catch (Throwable th) {
            Logger.m26790e(f41092e, "Caught exception", th);
            new CrashReporter().caughtException(th);
        }
    }

    public static void logWebviewLoadURLRequest(final String sdk, final WebView webview, final String url) {
        if (TextUtils.isEmpty(url) || url.startsWith("javascript:")) {
            Logger.m26788d(f41092e, "logWebviewLoadURLRequest loadUrl url is null or a javascript command : ", url);
            return;
        }
        Logger.m26788d("logWebviewLoadURLRequest webview", "loadUrl ", Integer.valueOf(webview.getId()), ", webview class name=", webview.getClass().getCanonicalName(), ", WebView address : ", webview.toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()), ", SDK_PACKAGE_NAME = ", "");
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
            if (C5672n.m26997c()) {
                f41090c.submit(new Runnable() { // from class: com.safedk.android.internal.partials.NetworkBridge.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NetworkBridge.m26773b(sdk, webview, url);
                    }
                });
            } else {
                m26773b(sdk, webview, url);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m26773b(String str, WebView webView, String str2) {
        try {
            Logger.m26788d("logWebviewLoadURLRequestImpl webview", "loadUrl ", Integer.valueOf(webView.getId()), ", webview class name=", webView.getClass().getCanonicalName(), ", WebView address : ", webView.toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()), ", SDK_PACKAGE_NAME = ", "");
            Logger.m26788d(f41092e, "logWebviewLoadURLRequest: ", str2);
            if (str2 != null) {
                BrandSafetyUtils.m25380a(str, str2, webView);
            }
        } catch (Throwable th) {
            Logger.m26790e(f41092e, "caught exception", th);
            new CrashReporter().caughtException(th);
        }
    }

    public static Object invokeMethod(String className, String methodName, Object targetInstance, Class[] parametersTypes, Object[] paramaterValues) throws IOException {
        try {
            Method declaredMethod = Class.forName(className).getDeclaredMethod(methodName, parametersTypes);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(targetInstance, paramaterValues);
        } catch (ClassNotFoundException e) {
            throw new IOException("Network access denied", e.getCause());
        } catch (IllegalAccessException e2) {
            throw new IOException("Network access denied", e2.getCause());
        } catch (NoSuchMethodException e3) {
            throw new IOException("Network access denied", e3.getCause());
        } catch (InvocationTargetException e4) {
            throw new IOException("Network access denied", e4.getCause());
        } catch (Throwable th) {
            new CrashReporter().caughtException(th);
            throw new IOException("error occurred while trying to access network");
        }
    }
}
