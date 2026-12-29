package p000;

import android.net.Uri;
import android.util.Log;
import android.webkit.JavascriptInterface;
import com.app.gamebooster.turbomodule.webview.NativeWebViewModule;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Ir2 {

    /* renamed from: a */
    public final String f6655a;

    /* renamed from: b */
    public volatile String f6656b;

    /* renamed from: c */
    public final Set f6657c;

    public Ir2(String str, String str2, List list) {
        String m3685a;
        this.f6655a = str;
        this.f6656b = str2;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            String m3685a2 = m3685a(str3);
            if (m3685a2 == null) {
                str3 = AbstractC13814x12.m35631y0(str3, "://", false) ? str3 : null;
                if (str3 != null) {
                    String lowerCase = str3.toLowerCase(Locale.ROOT);
                    AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
                    m3685a2 = AbstractC13814x12.m35630p1(lowerCase, IOUtils.DIR_SEPARATOR_UNIX);
                } else {
                    m3685a2 = null;
                }
            }
            if (m3685a2 != null) {
                arrayList.add(m3685a2);
            }
        }
        Set m34828x1 = AbstractC8207tz.m34828x1(arrayList);
        if (m34828x1.isEmpty() && (m3685a = m3685a(str2)) != null) {
            m34828x1.add(m3685a);
        }
        this.f6657c = m34828x1;
    }

    /* renamed from: a */
    public static String m3685a(String str) {
        Object m34972o;
        String scheme;
        if (str.length() != 0) {
            try {
                m34972o = Uri.parse(str);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            Uri uri = (Uri) m34972o;
            if (uri != null && (scheme = uri.getScheme()) != null) {
                Locale locale = Locale.ROOT;
                String lowerCase = scheme.toLowerCase(locale);
                AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
                String host = uri.getHost();
                if (host != null) {
                    String lowerCase2 = host.toLowerCase(locale);
                    AbstractC10379bz0.m10864p(lowerCase2, "toLowerCase(...)");
                    int port = uri.getPort();
                    if (port == -1) {
                        return AbstractC8323vk.m35212w(lowerCase, "://", lowerCase2);
                    }
                    return lowerCase + "://" + lowerCase2 + ":" + port;
                }
            }
        }
        return null;
    }

    @JavascriptInterface
    public final void postMessage(String str) {
        AbstractC10379bz0.m10865q(str, "body");
        String m3685a = m3685a(this.f6656b);
        if (m3685a == null || !this.f6657c.contains(m3685a)) {
            AbstractC6925S.m30769z("NativeWebView", "Dropped a bridge message from a disallowed origin: " + m3685a);
            return;
        }
        String str2 = this.f6655a;
        WeakReference weakReference = Nr2.f10493a;
        NativeWebViewModule nativeWebViewModule = weakReference != null ? (NativeWebViewModule) weakReference.get() : null;
        if (nativeWebViewModule == null) {
            Log.d("NativeWebView", "emit message: module is gone, event dropped");
        } else {
            nativeWebViewModule.dispatchMessage$app_productionRelease(str2, str);
        }
    }
}
