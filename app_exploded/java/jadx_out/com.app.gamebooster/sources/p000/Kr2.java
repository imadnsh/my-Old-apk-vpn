package p000;

import android.app.UiModeManager;
import android.util.Log;
import com.app.gamebooster.turbomodule.webview.WebViewActivity;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Kr2 {

    /* renamed from: a */
    public static WeakReference f8238a;

    /* renamed from: b */
    public static UiModeManager f8239b;

    /* renamed from: a */
    public static void m4202a(String str, String str2, Function1 function1) {
        WeakReference weakReference = f8238a;
        WebViewActivity webViewActivity = weakReference != null ? (WebViewActivity) weakReference.get() : null;
        if (webViewActivity == null || webViewActivity.isFinishing()) {
            Log.d("NativeWebView", str2.concat(": no presented web view, command ignored"));
        } else if (webViewActivity.m16088h().equals(str)) {
            webViewActivity.runOnUiThread(new RunnableC11336hr2(4, function1, webViewActivity));
        } else {
            Log.d("NativeWebView", str2.concat(": instance id mismatch, command ignored"));
        }
    }
}
