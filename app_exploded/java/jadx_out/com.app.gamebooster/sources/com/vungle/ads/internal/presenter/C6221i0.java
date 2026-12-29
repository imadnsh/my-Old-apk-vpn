package com.vungle.ads.internal.presenter;

import android.content.Context;
import com.vungle.ads.internal.load.C5988f;
import com.vungle.ads.internal.model.C6056j0;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.presenter.i0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6221i0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Context f42414a;

    /* renamed from: b */
    public final /* synthetic */ C6071m0 f42415b;

    /* renamed from: c */
    public final /* synthetic */ C6124w3 f42416c;

    /* renamed from: d */
    public final /* synthetic */ C5988f f42417d;

    /* renamed from: e */
    public final /* synthetic */ Long f42418e;

    /* renamed from: f */
    public final /* synthetic */ String f42419f;

    /* renamed from: g */
    public final /* synthetic */ String f42420g;

    /* renamed from: h */
    public final /* synthetic */ C6056j0 f42421h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6221i0(Context context, C6071m0 c6071m0, C6124w3 c6124w3, C5988f c5988f, Long l, String str, String str2, C6056j0 c6056j0) {
        super(0);
        this.f42414a = context;
        this.f42415b = c6071m0;
        this.f42416c = c6124w3;
        this.f42417d = c5988f;
        this.f42418e = l;
        this.f42419f = str;
        this.f42420g = str2;
        this.f42421h = c6056j0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e3  */
    @Override // p000.InterfaceC13254te0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke() {
        /*
            r21 = this;
            r1 = r21
            java.lang.String r2 = "WebViewManager"
            java.lang.String r0 = "Preload complete. Cache size: "
            java.util.concurrent.locks.ReentrantLock r3 = com.vungle.ads.internal.presenter.AbstractC6225k0.f42425a
            android.content.Context r3 = r1.f42414a
            com.vungle.ads.internal.model.m0 r5 = r1.f42415b
            com.vungle.ads.internal.model.w3 r6 = r1.f42416c
            com.vungle.ads.internal.load.f r9 = r1.f42417d
            java.lang.Long r10 = r1.f42418e
            java.lang.String r11 = r1.f42419f
            java.lang.String r12 = r1.f42420g
            com.vungle.ads.internal.model.j0 r4 = r1.f42421h
            android.webkit.WebView r13 = new android.webkit.WebView     // Catch: java.lang.Throwable -> L6f
            android.content.Context r7 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L6f
            r13.<init>(r7)     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.platform.AbstractC6203g.m28225a(r13, r4)     // Catch: java.lang.Throwable -> L6f
            OM0 r4 = p000.OM0.f10861a     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.presenter.g0 r7 = new com.vungle.ads.internal.presenter.g0     // Catch: java.lang.Throwable -> L6f
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L6f
            kotlin.Lazy r7 = p000.AbstractC13019s81.m34079V(r4, r7)     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.presenter.h0 r8 = new com.vungle.ads.internal.presenter.h0     // Catch: java.lang.Throwable -> L6f
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L6f
            kotlin.Lazy r3 = p000.AbstractC13019s81.m34079V(r4, r8)     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r4 = r7.getValue()     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.executor.a r4 = (com.vungle.ads.internal.executor.InterfaceC5931a) r4     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.executor.d r4 = (com.vungle.ads.internal.executor.C5934d) r4     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.executor.j r7 = r4.m27776f()     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.ui.x r4 = new com.vungle.ads.internal.ui.x     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L6f
            r8 = r3
            com.vungle.ads.internal.platform.f r8 = (com.vungle.ads.internal.platform.InterfaceC6202f) r8     // Catch: java.lang.Throwable -> L6f
            r4.<init>(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.ConfigManager r3 = com.vungle.ads.internal.ConfigManager.INSTANCE     // Catch: java.lang.Throwable -> L6f
            r3.getClass()     // Catch: java.lang.Throwable -> L6f
            boolean r3 = com.vungle.ads.internal.ConfigManager.m27601m()     // Catch: java.lang.Throwable -> L6f
            if (r3 == 0) goto L71
            java.lang.String r3 = "unknown"
            com.vungle.ads.internal.privacy.PrivacyManager r6 = com.vungle.ads.internal.privacy.PrivacyManager.INSTANCE     // Catch: java.lang.Throwable -> L6f
            r6.getClass()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r6 = com.vungle.ads.internal.privacy.PrivacyManager.m28285b()     // Catch: java.lang.Throwable -> L6f
            boolean r3 = r3.equals(r6)     // Catch: java.lang.Throwable -> L6f
            if (r3 == 0) goto L71
            r3 = 1
        L6d:
            r15 = r3
            goto L73
        L6f:
            r0 = move-exception
            goto Ld7
        L71:
            r3 = 0
            goto L6d
        L73:
            java.lang.String r16 = com.vungle.ads.internal.ConfigManager.m27600l()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r17 = com.vungle.ads.internal.ConfigManager.m27599k()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r18 = com.vungle.ads.internal.ConfigManager.m27597i()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r19 = com.vungle.ads.internal.ConfigManager.m27598j()     // Catch: java.lang.Throwable -> L6f
            r14 = r4
            r14.m28483a(r15, r16, r17, r18, r19)     // Catch: java.lang.Throwable -> L6f
            r4 = r14
            r13.setWebViewClient(r4)     // Catch: java.lang.Throwable -> L6f
            com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge.webviewLoadUrl(r13, r11)     // Catch: java.lang.Throwable -> L6f
            java.util.LinkedHashMap r3 = com.vungle.ads.internal.presenter.AbstractC6225k0.m28253b()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r6 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.presenter.f0 r7 = new com.vungle.ads.internal.presenter.f0     // Catch: java.lang.Throwable -> L6f
            r7.<init>(r4, r13)     // Catch: java.lang.Throwable -> L6f
            r3.put(r6, r7)     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.AnalyticsClient r14 = com.vungle.ads.internal.AnalyticsClient.INSTANCE     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.protos.Sdk$SDKMetric$SDKMetricType r15 = com.vungle.ads.internal.protos.Sdk.SDKMetric.SDKMetricType.CONCURRENT_CACHED_WEBVIEW_COUNT     // Catch: java.lang.Throwable -> L6f
            java.util.LinkedHashMap r3 = com.vungle.ads.internal.presenter.AbstractC6225k0.m28253b()     // Catch: java.lang.Throwable -> L6f
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L6f
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L6f
            com.vungle.ads.internal.util.u r18 = r5.m27964q()     // Catch: java.lang.Throwable -> L6f
            r19 = 0
            r20 = 8
            r16 = r3
            com.vungle.ads.internal.AnalyticsClient.m27565a(r14, r15, r16, r18, r19, r20)     // Catch: java.lang.Throwable -> L6f
            boolean r3 = com.vungle.ads.internal.util.AbstractC6364w.f42790a     // Catch: java.lang.Throwable -> L6f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L6f
            java.util.LinkedHashMap r0 = com.vungle.ads.internal.presenter.AbstractC6225k0.m28253b()     // Catch: java.lang.Throwable -> L6f
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L6f
            r3.append(r0)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L6f
            int r0 = com.vungle.ads.internal.util.AbstractC6363v.m28583a(r2, r0)     // Catch: java.lang.Throwable -> L6f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L6f
            goto Ldb
        Ld7:
            iI1 r0 = p000.AbstractC13426uh0.m34972o(r0)
        Ldb:
            com.vungle.ads.internal.load.f r3 = r1.f42417d
            java.lang.Throwable r0 = p000.C11574jI1.m31478a(r0)
            if (r0 == 0) goto Led
            boolean r4 = com.vungle.ads.internal.util.AbstractC6364w.f42790a
            java.lang.String r4 = "Preload webview failed"
            com.vungle.ads.internal.util.AbstractC6363v.m28585a(r2, r4, r0)
            r3.m27832b()
        Led:
            Ti2 r0 = p000.Ti2.f14964a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.presenter.C6221i0.invoke():java.lang.Object");
    }
}
