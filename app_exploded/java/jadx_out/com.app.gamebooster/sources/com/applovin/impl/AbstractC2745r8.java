package com.applovin.impl;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.RunnableC11882lA2;

/* renamed from: com.applovin.impl.r8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2745r8 {

    /* renamed from: a */
    private static String f25398a;

    /* renamed from: d */
    private static int f25401d;

    /* renamed from: e */
    private static String f25402e;

    /* renamed from: f */
    private static String f25403f;

    /* renamed from: b */
    private static final Object f25399b = new Object();

    /* renamed from: c */
    private static final AtomicBoolean f25400c = new AtomicBoolean();

    /* renamed from: g */
    private static final AtomicBoolean f25404g = new AtomicBoolean();

    static {
        C2782l c2782l = C2782l.f25691E0;
        if (c2782l != null && ((Boolean) c2782l.m14652a(C2548c5.f23732l4)).booleanValue() && m14018e()) {
            f25398a = (String) C2578f5.m12269a(C2568e5.f23999M, "", C2782l.m14609p());
        } else {
            f25398a = "";
            C2578f5.m12275b(C2568e5.f23999M, (Object) null, C2782l.m14609p());
        }
    }

    /* renamed from: a */
    public static void m14009a(C2782l c2782l) {
        if (f25400c.getAndSet(true)) {
            return;
        }
        if (((Boolean) c2782l.m14652a(C2548c5.f23741m4)).booleanValue()) {
            c2782l.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(c2782l, true, "collectUAString", new RunnableC11882lA2(5, c2782l)), C2609i6.b.OTHER);
        } else {
            AppLovinSdkUtils.runOnUiThread(new RunnableC11882lA2(6, c2782l));
        }
    }

    /* renamed from: b */
    public static String m14011b() {
        return f25403f;
    }

    /* renamed from: c */
    public static String m14014c() {
        return f25402e;
    }

    /* renamed from: d */
    public static int m14015d() {
        return f25401d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ void m14017e(C2782l c2782l) {
        try {
            synchronized (f25399b) {
                m14010a(WebSettings.getDefaultUserAgent(C2782l.m14609p()), c2782l);
            }
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("WebViewDataCollector", "Failed to collect user agent", th);
            }
            c2782l.m14617E().m14049a("WebViewDataCollector", "collectUserAgent", th);
        }
    }

    /* renamed from: b */
    public static void m14012b(C2782l c2782l) {
        if (f25404g.getAndSet(true)) {
            return;
        }
        PackageInfo m14013c = m14013c(c2782l);
        if (m14013c != null) {
            f25401d = m14013c.versionCode;
            f25402e = m14013c.versionName;
            f25403f = m14013c.packageName;
        } else {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("WebViewDataCollector", "Failed to get WebView package info");
            }
        }
    }

    /* renamed from: c */
    private static PackageInfo m14013c(C2782l c2782l) {
        PackageManager packageManager = C2782l.m14609p().getPackageManager();
        if (AbstractC2710p0.m13662d()) {
            return WebView.getCurrentWebViewPackage();
        }
        Iterator it = c2782l.m14674c(C2548c5.f23840x4).iterator();
        while (it.hasNext()) {
            try {
                return packageManager.getPackageInfo((String) it.next(), 0);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m14016d(C2782l c2782l) {
        try {
            String defaultUserAgent = WebSettings.getDefaultUserAgent(C2782l.m14609p());
            synchronized (f25399b) {
                m14010a(defaultUserAgent, c2782l);
            }
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("WebViewDataCollector", "Failed to collect user agent on background thread", th);
            }
            c2782l.m14617E().m14049a("WebViewDataCollector", "collectUserAgentOnBackgroundThread", th);
        }
    }

    /* renamed from: a */
    private static void m14010a(String str, C2782l c2782l) {
        if (TextUtils.isEmpty(str)) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("WebViewDataCollector", "Collected invalid user agent");
            }
            c2782l.m14617E().m12563a(C2595h2.f24325n1, "collectedInvalidUserAgent");
            return;
        }
        f25398a = str;
        C2578f5.m12275b(C2568e5.f23999M, f25398a, C2782l.m14609p());
    }

    /* renamed from: e */
    private static boolean m14018e() {
        boolean isValidString;
        synchronized (f25399b) {
            isValidString = StringUtils.isValidString((String) C2578f5.m12269a(C2568e5.f23999M, "", C2782l.m14609p()));
        }
        return isValidString;
    }

    /* renamed from: a */
    public static String m14008a() {
        String str;
        synchronized (f25399b) {
            str = f25398a;
        }
        return str;
    }
}
