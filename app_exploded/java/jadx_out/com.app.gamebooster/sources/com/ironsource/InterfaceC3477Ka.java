package com.ironsource;

import android.annotation.SuppressLint;
import android.os.Build;
import android.webkit.WebView;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Ka */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC3477Ka {

    /* renamed from: com.ironsource.Ka$a */
    public static final class a implements InterfaceC3477Ka {

        /* renamed from: a */
        private WebView f28845a;

        /* renamed from: b */
        private boolean f28846b;

        public a() {
            this(0, 1, null);
        }

        @SuppressLint({"NewApi"})
        /* renamed from: b */
        private final void m18859b(String str) {
            WebView webView = this.f28845a;
            if (webView != null) {
                IronSourceNetworkBridge.webViewEvaluateJavaScript(webView, str, null);
            }
        }

        /* renamed from: c */
        private final void m18860c(String str) {
            WebView webView = this.f28845a;
            if (webView != null) {
                IronSourceNetworkBridge.webviewLoadUrl(webView, "javascript:" + str);
            }
        }

        @Override // com.ironsource.InterfaceC3477Ka
        /* renamed from: a */
        public boolean mo18858a() {
            return this.f28845a != null;
        }

        public a(int i) {
            this.f28846b = i >= 19;
        }

        @Override // com.ironsource.InterfaceC3477Ka
        /* renamed from: a */
        public void mo18857a(String str) {
            AbstractC10379bz0.m10865q(str, "script");
            try {
                if (this.f28846b) {
                    m18859b(str);
                } else {
                    m18860c(str);
                }
            } catch (Throwable th) {
                C3327C4.m17884d().m17887a(th);
                this.f28846b = false;
                m18860c(str);
            }
        }

        public /* synthetic */ a(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? Build.VERSION.SDK_INT : i);
        }

        @Override // com.ironsource.InterfaceC3477Ka
        /* renamed from: a */
        public void mo18856a(WebView webView) {
            AbstractC10379bz0.m10865q(webView, "webView");
            this.f28845a = webView;
        }
    }

    /* renamed from: a */
    void mo18856a(WebView webView);

    /* renamed from: a */
    void mo18857a(String str);

    /* renamed from: a */
    boolean mo18858a();
}
