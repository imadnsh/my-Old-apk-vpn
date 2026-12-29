package com.vungle.ads.internal.omsdk;

import android.webkit.WebView;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import com.vungle.ads.BuildConfig;
import java.util.concurrent.TimeUnit;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.omsdk.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6190e implements InterfaceC6191f {

    /* renamed from: d */
    public static final long f42355d = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: a */
    public final boolean f42356a;

    /* renamed from: b */
    public boolean f42357b;

    /* renamed from: c */
    public AdSession f42358c;

    public C6190e(boolean z) {
        this.f42356a = z;
    }

    /* renamed from: a */
    public final void m28181a() {
        if (this.f42356a && Omid.isActive()) {
            this.f42357b = true;
        }
    }

    /* renamed from: a */
    public final void m28182a(WebView webView) {
        AbstractC10379bz0.m10865q(webView, "webView");
        if (this.f42357b && this.f42358c == null) {
            CreativeType creativeType = CreativeType.DEFINED_BY_JAVASCRIPT;
            ImpressionType impressionType = ImpressionType.DEFINED_BY_JAVASCRIPT;
            Owner owner = Owner.JAVASCRIPT;
            AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false), AdSessionContext.createHtmlAdSessionContext(Partner.createPartner(BuildConfig.OMSDK_PARTNER_NAME, BuildConfig.VERSION_NAME), webView, null, null));
            this.f42358c = createAdSession;
            if (createAdSession != null) {
                createAdSession.registerAdView(webView);
            }
            AdSession adSession = this.f42358c;
            if (adSession != null) {
                adSession.start();
            }
        }
    }
}
