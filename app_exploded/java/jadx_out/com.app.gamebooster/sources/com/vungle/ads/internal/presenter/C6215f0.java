package com.vungle.ads.internal.presenter;

import android.webkit.WebView;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.p022ui.C6337x;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.presenter.f0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6215f0 {

    /* renamed from: a */
    public final WebView f42403a;

    /* renamed from: b */
    public final C6337x f42404b;

    public C6215f0(C6337x c6337x, WebView webView) {
        AbstractC10379bz0.m10865q(webView, "webView");
        AbstractC10379bz0.m10865q(c6337x, "webViewClient");
        this.f42403a = webView;
        this.f42404b = c6337x;
    }

    /* renamed from: a */
    public final WebView m28244a() {
        return this.f42403a;
    }

    /* renamed from: b */
    public final C6337x m28245b() {
        return this.f42404b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6215f0)) {
            return false;
        }
        C6215f0 c6215f0 = (C6215f0) obj;
        return AbstractC10379bz0.m10859k(this.f42403a, c6215f0.f42403a) && AbstractC10379bz0.m10859k(this.f42404b, c6215f0.f42404b);
    }

    public final int hashCode() {
        return this.f42404b.hashCode() + (this.f42403a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("WebViewEntry(webView=");
        m17298a.append(this.f42403a);
        m17298a.append(", webViewClient=");
        m17298a.append(this.f42404b);
        m17298a.append(')');
        return m17298a.toString();
    }
}
