package com.applovin.impl;

import android.webkit.WebView;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;

/* renamed from: com.applovin.impl.l4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2637l4 extends AbstractC2627k4 {
    public C2637l4(C2769a c2769a) {
        super(c2769a);
    }

    @Override // com.applovin.impl.AbstractC2627k4
    /* renamed from: a */
    public AdSessionContext mo12812a(WebView webView) {
        try {
            return this.f24621a.getOpenMeasurementVerificationScriptResources().size() > 0 ? AdSessionContext.createNativeAdSessionContext(this.f24622b.m14684g0().m13603b(), this.f24622b.m14684g0().m13601a(), this.f24621a.getOpenMeasurementVerificationScriptResources(), this.f24621a.getOpenMeasurementContentUrl(), this.f24621a.getOpenMeasurementCustomReferenceData()) : AdSessionContext.createHtmlAdSessionContext(this.f24622b.m14684g0().m13603b(), webView, this.f24621a.getOpenMeasurementContentUrl(), this.f24621a.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th) {
            if (!C2803p.m15039a()) {
                return null;
            }
            this.f24623c.m15051a(this.f24624d, "Failed to create ad session context", th);
            return null;
        }
    }

    @Override // com.applovin.impl.AbstractC2627k4
    /* renamed from: a */
    public AdSessionConfiguration mo12811a() {
        try {
            return AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.LOADED, Owner.NATIVE, Owner.NONE, false);
        } catch (Throwable th) {
            if (!C2803p.m15039a()) {
                return null;
            }
            this.f24623c.m15051a(this.f24624d, "Failed to create ad session configuration", th);
            return null;
        }
    }
}
