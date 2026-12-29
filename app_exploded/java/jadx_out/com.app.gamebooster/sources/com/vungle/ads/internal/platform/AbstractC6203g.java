package com.vungle.ads.internal.platform;

import android.content.Context;
import android.webkit.WebSettings;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.InterfaceC0082BE;

/* renamed from: com.vungle.ads.internal.platform.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC6203g {
    /* renamed from: a */
    public static void m28224a(Context context, InterfaceC0082BE interfaceC0082BE) {
        Object m34972o;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(interfaceC0082BE, "consumer");
        try {
            m34972o = WebSettings.getDefaultUserAgent(context);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (!(m34972o instanceof C11411iI1)) {
            interfaceC0082BE.accept((String) m34972o);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("WebViewUtil", "Failed to get user agent", m31478a);
            interfaceC0082BE.accept(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r5.intValue() == 2) goto L22;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m28225a(android.webkit.WebView r4, com.vungle.ads.internal.model.C6056j0 r5) {
        /*
            java.lang.String r0 = "webView"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            android.webkit.WebSettings r0 = r4.getSettings()
            java.lang.String r1 = "webView.settings"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            r1 = 0
            r0.setBuiltInZoomControls(r1)
            r2 = 1
            r0.setJavaScriptEnabled(r2)
            r0.setLoadWithOverviewMode(r2)
            r0.setSaveFormData(r2)
            r0.setUseWideViewPort(r1)
            r0.setAllowFileAccess(r2)
            if (r5 == 0) goto L2f
            java.lang.Boolean r3 = r5.m27918a()
            if (r3 == 0) goto L2f
            boolean r3 = r3.booleanValue()
            goto L30
        L2f:
            r3 = r1
        L30:
            r0.setAllowFileAccessFromFileURLs(r3)
            if (r5 == 0) goto L40
            java.lang.Boolean r3 = r5.m27919b()
            if (r3 == 0) goto L40
            boolean r3 = r3.booleanValue()
            goto L41
        L40:
            r3 = r1
        L41:
            r0.setAllowUniversalAccessFromFileURLs(r3)
            r3 = 4
            r4.setVisibility(r3)
            r0.setMediaPlaybackRequiresUserGesture(r1)
            r0 = 0
            if (r5 == 0) goto L53
            java.lang.Integer r5 = r5.m27920c()
            goto L54
        L53:
            r5 = r0
        L54:
            if (r5 != 0) goto L57
            goto L5f
        L57:
            int r3 = r5.intValue()
            if (r3 != r2) goto L5f
        L5d:
            r1 = r2
            goto L6a
        L5f:
            if (r5 != 0) goto L62
            goto L6a
        L62:
            int r5 = r5.intValue()
            r2 = 2
            if (r5 != r2) goto L6a
            goto L5d
        L6a:
            r4.setLayerType(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.platform.AbstractC6203g.m28225a(android.webkit.WebView, com.vungle.ads.internal.model.j0):void");
    }
}
