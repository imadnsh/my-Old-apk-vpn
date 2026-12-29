package p000;

import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Mr2 {

    /* renamed from: a */
    public static final boolean f9699a;

    /* renamed from: b */
    public static final WeakHashMap f9700b;

    static {
        Uri.parse("*");
        Uri.parse("");
        f9699a = true;
        f9700b = new WeakHashMap();
    }

    /* renamed from: a */
    public static void m4831a(WebView webView, String str, Set set, Lr2 lr2) {
        if (!Rr2.f13405h.mo2325b()) {
            throw Rr2.m6480a();
        }
        C11828ks2 m4832b = m4832b(webView);
        m4832b.f51195a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new C1513Wp(new C13132sr2(lr2, 0)));
    }

    /* renamed from: b */
    public static C11828ks2 m4832b(WebView webView) {
        if (!Rr2.f13410m.mo2325b() || !f9699a) {
            return new C11828ks2(Tr2.f15032a.createWebView(webView));
        }
        WeakHashMap weakHashMap = f9700b;
        C11828ks2 c11828ks2 = (C11828ks2) weakHashMap.get(webView);
        if (c11828ks2 != null) {
            return c11828ks2;
        }
        C11828ks2 c11828ks22 = new C11828ks2(Tr2.f15032a.createWebView(webView));
        weakHashMap.put(webView, c11828ks22);
        return c11828ks22;
    }

    /* renamed from: c */
    public static String m4833c() {
        if (Rr2.f13407j.mo2325b()) {
            return Tr2.f15032a.getStatics().getVariationsHeader();
        }
        throw Rr2.m6480a();
    }

    /* renamed from: d */
    public static void m4834d(WebView webView, String str) {
        if (!Rr2.f13405h.mo2325b()) {
            throw Rr2.m6480a();
        }
        m4832b(webView).f51195a.removeWebMessageListener(str);
    }
}
