package com.vungle.ads.internal.p022ui.view;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.vungle.ads.internal.presenter.AbstractC6225k0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.Zn2;

/* renamed from: com.vungle.ads.internal.ui.view.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC6327g implements Runnable {

    /* renamed from: a */
    public final C6330j f42695a;

    public RunnableC6327g(C6330j c6330j) {
        AbstractC10379bz0.m10865q(c6330j, "widget");
        this.f42695a = c6330j;
    }

    /* renamed from: a */
    public static final void m28444a(RunnableC6327g runnableC6327g) {
        AbstractC10379bz0.m10865q(runnableC6327g, "this$0");
        runnableC6327g.run();
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        webView = this.f42695a.f42697b;
        if (webView == null) {
            return;
        }
        if (!AbstractC10379bz0.m10859k(Looper.myLooper(), Looper.getMainLooper())) {
            new Handler(Looper.getMainLooper()).post(new Zn2(this, 21));
            return;
        }
        try {
            try {
                webView.onPause();
            } catch (Throwable th) {
                AbstractC13426uh0.m34972o(th);
            }
            try {
                webView.stopLoading();
            } catch (Throwable th2) {
                AbstractC13426uh0.m34972o(th2);
            }
            try {
                webView.setWebChromeClient(null);
            } catch (Throwable th3) {
                AbstractC13426uh0.m34972o(th3);
            }
            try {
                webView.setWebViewClient(new WebViewClient());
            } catch (Throwable th4) {
                AbstractC13426uh0.m34972o(th4);
            }
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    webView.setWebViewRenderProcessClient(null);
                } catch (Throwable th5) {
                    AbstractC13426uh0.m34972o(th5);
                }
            }
            try {
                LiftoffMonetizeNetworkBridge.webviewLoadUrl(webView, AndroidWebViewClient.BLANK_PAGE);
            } catch (Throwable th6) {
                AbstractC13426uh0.m34972o(th6);
            }
            try {
                webView.clearHistory();
            } catch (Throwable th7) {
                AbstractC13426uh0.m34972o(th7);
            }
            try {
                webView.removeAllViews();
            } catch (Throwable th8) {
                AbstractC13426uh0.m34972o(th8);
            }
            try {
                this.f42695a.removeAllViews();
            } catch (Throwable th9) {
                AbstractC13426uh0.m34972o(th9);
            }
            try {
                String eventId = this.f42695a.getEventId();
                if (eventId != null) {
                    AbstractC6225k0.m28252a(eventId);
                }
            } catch (Throwable th10) {
                AbstractC13426uh0.m34972o(th10);
            }
            try {
                webView.destroy();
            } catch (Throwable th11) {
                AbstractC13426uh0.m34972o(th11);
            }
            this.f42695a.f42697b = null;
        } catch (Throwable th12) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Destroy webview: ");
            m17298a.append(th12.getMessage());
            AbstractC6363v.m28588b("MRAIDAdWidget", m17298a.toString());
        }
    }
}
