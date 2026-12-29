package com.applovin.impl.mediation.ads;

import android.view.ViewGroup;
import com.applovin.impl.C2596h3;
import com.applovin.impl.C2631k8;
import com.applovin.impl.C2641l8;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;

/* renamed from: com.applovin.impl.mediation.ads.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2672b implements C2641l8.a {

    /* renamed from: a */
    private final C2782l f24930a;

    /* renamed from: b */
    private final C2596h3 f24931b;

    /* renamed from: c */
    private final C2641l8 f24932c;

    /* renamed from: d */
    private final C2631k8 f24933d;

    /* renamed from: e */
    private final AbstractC2671a.a f24934e;

    public C2672b(C2596h3 c2596h3, ViewGroup viewGroup, AbstractC2671a.a aVar, C2782l c2782l) {
        this.f24930a = c2782l;
        this.f24931b = c2596h3;
        this.f24934e = aVar;
        this.f24933d = new C2631k8(viewGroup, c2782l);
        C2641l8 c2641l8 = new C2641l8(viewGroup, c2782l, this);
        this.f24932c = c2641l8;
        c2641l8.m12953a(c2596h3);
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15050a("MaxNativeAdView", "Created new MaxNativeAdView (" + this + ")");
        }
    }

    /* renamed from: a */
    public void m13257a() {
        this.f24932c.m12954b();
    }

    /* renamed from: b */
    public C2596h3 m13258b() {
        return this.f24931b;
    }

    /* renamed from: c */
    public void m13259c() {
        this.f24930a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24930a.m14635Q().m15050a("MaxNativeAdView", "Handling view attached to window");
        }
        if (this.f24931b.m12492x0().compareAndSet(false, true)) {
            this.f24930a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24930a.m14635Q().m15050a("MaxNativeAdView", "Scheduling impression for ad manually...");
            }
            if (this.f24931b.getNativeAd().isExpired()) {
                C2803p.m15046h("MaxNativeAdView", "Attempting to display an expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            } else {
                this.f24930a.m14681f().m14228a(this.f24931b);
            }
            this.f24930a.m14650Z().processRawAdImpression(this.f24931b, this.f24934e);
        }
    }

    @Override // com.applovin.impl.C2641l8.a
    public void onLogVisibilityImpression() {
        m13256a(this.f24933d.m12860a(this.f24931b));
    }

    /* renamed from: a */
    private void m13256a(long j) {
        if (this.f24931b.m12493y0().compareAndSet(false, true)) {
            this.f24930a.m14635Q();
            if (C2803p.m15039a()) {
                this.f24930a.m14635Q().m15050a("MaxNativeAdView", "Scheduling viewability impression for ad...");
            }
            this.f24930a.m14650Z().processViewabilityAdImpressionPostback(this.f24931b, j, this.f24934e);
        }
    }
}
