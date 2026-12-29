package com.safedk.android.analytics.brandsafety;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.media3.common.C1848C;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.C5649b;
import com.safedk.android.internal.InterfaceC5648a;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.safedk.android.analytics.brandsafety.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5622i implements InterfaceC5648a {

    /* renamed from: a */
    private static final String f40357a = "ClickUrlsManager";

    /* renamed from: b */
    private static final int f40358b = 2;

    /* renamed from: c */
    private static final String f40359c = "https://play.google.com/store/apps/details?id=%s";

    /* renamed from: d */
    private static C5622i f40360d;

    /* renamed from: l */
    private static final Object f40361l = new Object();

    /* renamed from: m */
    private static AtomicBoolean f40362m = new AtomicBoolean();

    /* renamed from: n */
    private static final ScheduledExecutorService f40363n = Executors.newScheduledThreadPool(0);

    /* renamed from: e */
    private String f40364e = null;

    /* renamed from: f */
    private String f40365f = null;

    /* renamed from: g */
    private String f40366g = null;

    /* renamed from: h */
    private String f40367h = null;

    /* renamed from: j */
    private AtomicBoolean f40369j = new AtomicBoolean(false);

    /* renamed from: k */
    private AtomicInteger f40370k = new AtomicInteger(0);

    /* renamed from: i */
    private Set<String> f40368i = new HashSet();

    private C5622i() {
        C5649b.getInstance().registerBackgroundForegroundListener(this);
    }

    /* renamed from: a */
    public static C5622i m26487a() {
        C5622i c5622i;
        synchronized (f40361l) {
            if (f40360d == null) {
                f40360d = new C5622i();
            }
            c5622i = f40360d;
        }
        return c5622i;
    }

    /* renamed from: a */
    public static void m26493a(boolean z) {
        synchronized (f40361l) {
            Logger.m26788d(f40357a, "setActiveMode to ", Boolean.valueOf(z));
            f40360d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m26495b(String str, String str2, String str3, String str4) {
        if (this.f40364e == null && !this.f40368i.contains(str)) {
            Logger.m26788d(f40357a, "logging url: ", str, ", fingerprint: ", str2, ", sdkUuid: ", str3, ", impressionId: ", str4, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            this.f40364e = str;
            this.f40365f = str2;
            this.f40366g = str3;
            this.f40367h = str4;
            if (TextUtils.isEmpty(this.f40365f)) {
                this.f40365f = str;
            }
        }
    }

    /* renamed from: a */
    public static String m26488a(String str) {
        return String.format(Locale.ENGLISH, f40359c, str);
    }

    /* renamed from: b */
    public synchronized String m26500b() {
        return this.f40365f;
    }

    @Override // com.safedk.android.internal.InterfaceC5648a
    /* renamed from: g */
    public synchronized void mo25222g() {
        f40362m.set(true);
    }

    @Override // com.safedk.android.internal.InterfaceC5648a
    /* renamed from: h */
    public synchronized void mo25223h() {
        String str;
        String str2;
        String str3;
        String str4;
        Logger.m26788d(f40357a, "onForeground started");
        f40362m.set(false);
        if (this.f40369j.get()) {
            if (this.f40370k.getAndIncrement() <= 2) {
                synchronized (f40360d) {
                    str = null;
                    if (this.f40364e != null) {
                        str = this.f40364e;
                        str2 = this.f40365f;
                        str3 = this.f40366g;
                        str4 = this.f40367h;
                    } else {
                        str2 = null;
                        str3 = null;
                        str4 = null;
                    }
                }
                m26497c(str, str2, str3, str4);
            } else {
                Logger.m26788d(f40357a, "Exhausted", 2, " attempts to resolve URL. Clearing the slot.");
                m26498d();
            }
        }
    }

    /* renamed from: d */
    private void m26498d() {
        synchronized (f40360d) {
            if (this.f40364e != null) {
                String str = this.f40364e;
                this.f40364e = null;
                this.f40365f = null;
                this.f40368i.add(str);
                this.f40369j.set(false);
                this.f40370k.set(0);
            }
        }
    }

    /* renamed from: a */
    public void m26499a(final String str, final String str2, final String str3, final String str4) {
        Logger.m26788d(f40357a, "resolve Url started, url = ", str, ", fingerprint = ", str2, ", sdkUuid: ", str3, ", impressionId: ", str4, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        String sdkPackageByPackageUUID = SdksMapping.getSdkPackageByPackageUUID(str3);
        boolean m25904a = CreativeInfoManager.m25904a(sdkPackageByPackageUUID, AdNetworkConfiguration.SHOULD_DECODE_URLS_IN_CLICK_URL_RESOLUTION, true);
        Logger.m26788d(f40357a, "resolve Url setting shouldDecode is ", Boolean.valueOf(m25904a), " for sdkPackageName ", sdkPackageByPackageUUID);
        final String m27027z = m25904a ? C5672n.m27027z(str) : str;
        if (C5672n.m27017p(m27027z)) {
            m26492a(m27027z, C5672n.m27018q(m27027z), str2, str3, str4, false);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.i.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C5622i.f40362m.get()) {
                        C5622i.this.m26495b(m27027z, str2, str3, str4);
                        C5622i.this.f40369j.set(true);
                        Logger.m26788d(C5622i.f40357a, "server asked to resolve but currently in background.");
                        return;
                    }
                    C5622i.this.m26497c(str, str2, str3, str4);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m26497c(String str, String str2, String str3, String str4) {
        Logger.m26788d(f40357a, "resolveUrlInternal starting Url resolution. url = ", str, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final WebView webView = new WebView(SafeDK.getInstance().m25140m());
        Runnable runnable = new Runnable() { // from class: com.safedk.android.analytics.brandsafety.i.2
            @Override // java.lang.Runnable
            public void run() {
                if (atomicBoolean.get()) {
                    Logger.m26788d(C5622i.f40357a, "Url resolved. no timeout.");
                } else {
                    webView.post(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.i.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.m26788d(C5622i.f40357a, "Timeout resolving url");
                            webView.stopLoading();
                        }
                    });
                }
            }
        };
        AtomicLong atomicLong = new AtomicLong(0L);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new AnonymousClass3(str, atomicBoolean, str2, str3, str4));
        atomicLong.set(System.currentTimeMillis());
        webView.loadUrl(str);
        Logger.m26788d(f40357a, "Starting resolution, timeout = ", Integer.valueOf(SafeDK.getInstance().m25101M()));
        f40363n.schedule(runnable, SafeDK.getInstance().m25101M(), TimeUnit.MILLISECONDS);
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.i$3, reason: invalid class name */
    class AnonymousClass3 extends WebViewClient {

        /* renamed from: a */
        AtomicInteger f40381a = new AtomicInteger(0);

        /* renamed from: b */
        final /* synthetic */ String f40382b;

        /* renamed from: c */
        final /* synthetic */ AtomicBoolean f40383c;

        /* renamed from: d */
        final /* synthetic */ String f40384d;

        /* renamed from: e */
        final /* synthetic */ String f40385e;

        /* renamed from: f */
        final /* synthetic */ String f40386f;

        AnonymousClass3(String str, AtomicBoolean atomicBoolean, String str2, String str3, String str4) {
            this.f40382b = str;
            this.f40383c = atomicBoolean;
            this.f40384d = str2;
            this.f40385e = str3;
            this.f40386f = str4;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, final String url, Bitmap favicon) {
            final int incrementAndGet = this.f40381a.incrementAndGet();
            Logger.m26788d(C5622i.f40357a, "onPageStarted started. callbackCounter=", Integer.valueOf(incrementAndGet), ", url= ", url);
            if (!url.equals(this.f40382b)) {
                new Handler().postDelayed(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.i.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AnonymousClass3.this.f40381a.get() == incrementAndGet) {
                            Logger.m26788d(C5622i.f40357a, "onPageFinished never called, assuming last onPageStarted is the landing page.Landing page detected: ", url);
                            AnonymousClass3.this.f40383c.set(true);
                            C5622i.this.m26492a(AnonymousClass3.this.f40382b, url, AnonymousClass3.this.f40384d, AnonymousClass3.this.f40385e, AnonymousClass3.this.f40386f, true);
                            return;
                        }
                        Logger.m26788d(C5622i.f40357a, "onPageStarted resolveCounter.get() is not equal to callbackCounter. resolveCounter.get()=", Integer.valueOf(AnonymousClass3.this.f40381a.get()), ", callbackCounter=", Integer.valueOf(incrementAndGet));
                    }
                }, 60000L);
            }
            super.onPageStarted(view, url, favicon);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, final String url) {
            final int incrementAndGet = this.f40381a.incrementAndGet();
            new Handler().postDelayed(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.i.3.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass3.this.f40381a.get() == incrementAndGet) {
                        Logger.m26788d(C5622i.f40357a, "Landing page detected. is original url same as resolved ? ", Boolean.valueOf(AnonymousClass3.this.f40382b.equals(url)), " , url ", url);
                        AnonymousClass3.this.f40383c.set(true);
                        C5622i.this.m26492a(AnonymousClass3.this.f40382b, url, AnonymousClass3.this.f40384d, AnonymousClass3.this.f40385e, AnonymousClass3.this.f40386f, true);
                        return;
                    }
                    Logger.m26788d(C5622i.f40357a, "onPageFinished resolveCounter.get() is not equal to callbackCounter. resolveCounter.get()=", Integer.valueOf(AnonymousClass3.this.f40381a.get()), ", callbackCounter=", Integer.valueOf(incrementAndGet));
                }
            }, C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS);
            super.onPageFinished(view, url);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
            Logger.m26788d(C5622i.f40357a, "onRenderProcessGone for view = ", view.toString());
            this.f40383c.set(true);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26492a(String str, String str2, String str3, String str4, String str5, boolean z) {
        try {
            Logger.m26788d(f40357a, "reportResolvedUrlToServer started. originalUrl=", str, ", resolvedUrl=", str2, ", fingerprint=", str3, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            m26498d();
            if (z && C5672n.m27017p(str2)) {
                str2 = C5672n.m27018q(str2);
            }
            Bundle bundle = new Bundle();
            bundle.putString(FileUploadManager.f38890a, str);
            bundle.putString(FileUploadManager.f38891b, str2);
            bundle.putString(FileUploadManager.f38892c, str3);
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("sdk_uuid", str4);
            }
            if (!TextUtils.isEmpty(str5)) {
                bundle.putString("impression_id", str5);
            }
            bundle.putString("package", SafeDK.getInstance().m25140m().getPackageName());
            C5620g.m26484c(bundle);
        } catch (Throwable th) {
            Logger.m26788d(f40357a, "Failed to report url resolve to server");
            new CrashReporter().caughtException(th);
        }
    }
}
