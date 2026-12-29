package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.os.Handler;
import android.webkit.WebView;
import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.load.C5988f;
import com.vungle.ads.internal.model.C6056j0;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.p022ui.C6337x;
import com.vungle.ads.internal.platform.InterfaceC6202f;
import com.vungle.ads.internal.util.AbstractC6340a0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.presenter.k0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC6225k0 {

    /* renamed from: a */
    public static final ReentrantLock f42425a = new ReentrantLock();

    /* renamed from: b */
    public static final LinkedHashMap f42426b = new LinkedHashMap();

    /* renamed from: c */
    public static final AtomicBoolean f42427c = new AtomicBoolean(false);

    /* renamed from: c */
    public static void m28254c() {
        f42427c.set(false);
    }

    /* renamed from: a */
    public static void m28251a(Context context, C6071m0 c6071m0, C6124w3 c6124w3, String str, C6056j0 c6056j0, C5988f c5988f, Long l) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c6071m0, "adv");
        AbstractC10379bz0.m10865q(c6124w3, "placement");
        AbstractC10379bz0.m10865q(str, "templatePath");
        AbstractC10379bz0.m10865q(c5988f, "delegate");
        ReentrantLock reentrantLock = f42425a;
        reentrantLock.lock();
        try {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder sb = new StringBuilder("Preload webview start. Cache size: ");
            LinkedHashMap linkedHashMap = f42426b;
            sb.append(linkedHashMap.size());
            AbstractC6363v.m28583a("WebViewManager", sb.toString());
            String m27955h = c6071m0.m27955h();
            if (!linkedHashMap.containsKey(m27955h)) {
                Handler handler = AbstractC6340a0.f42746a;
                AbstractC6340a0.m28500a(new C6221i0(context, c6071m0, c6124w3, c5988f, l, str, m27955h, c6056j0));
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* renamed from: a */
    public static WebView m28247a(Context context, String str) {
        WebView webView;
        AbstractC10379bz0.m10865q(context, "context");
        ReentrantLock reentrantLock = f42425a;
        reentrantLock.lock();
        try {
            LinkedHashMap linkedHashMap = f42426b;
            C6215f0 c6215f0 = (C6215f0) linkedHashMap.get(str);
            if (c6215f0 != null) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("WebViewManager", "Reusing cached webview. Cache size: " + linkedHashMap.size());
                webView = c6215f0.m28244a();
            } else {
                boolean z2 = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("WebViewManager", "Creating new webview. Cache size: " + linkedHashMap.size());
                webView = new WebView(context);
            }
            reentrantLock.unlock();
            return webView;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* renamed from: a */
    public static void m28250a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        if (!f42427c.compareAndSet(false, true)) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("WebViewManager", "Prewarm already done, skip");
        } else {
            Context applicationContext = context.getApplicationContext();
            Handler handler = AbstractC6340a0.f42746a;
            AbstractC6340a0.m28500a(new C6223j0(applicationContext));
        }
    }

    /* renamed from: a */
    public static C6337x m28248a(C6071m0 c6071m0, C6124w3 c6124w3, C5940j c5940j, InterfaceC6202f interfaceC6202f) {
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
        AbstractC10379bz0.m10865q(c6124w3, "placement");
        AbstractC10379bz0.m10865q(c5940j, "offloadExecutor");
        AbstractC10379bz0.m10865q(interfaceC6202f, "platform");
        ReentrantLock reentrantLock = f42425a;
        reentrantLock.lock();
        try {
            C6215f0 c6215f0 = (C6215f0) f42426b.get(c6071m0.m27955h());
            C6337x m28245b = c6215f0 != null ? c6215f0.m28245b() : null;
            if (m28245b == null) {
                m28245b = new C6337x(c6071m0, c6124w3, c5940j, interfaceC6202f);
            }
            reentrantLock.unlock();
            return m28245b;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* renamed from: a */
    public static void m28252a(String str) {
        AbstractC10379bz0.m10865q(str, "key");
        ReentrantLock reentrantLock = f42425a;
        reentrantLock.lock();
        try {
            f42426b.remove(str);
        } finally {
            reentrantLock.unlock();
        }
    }
}
