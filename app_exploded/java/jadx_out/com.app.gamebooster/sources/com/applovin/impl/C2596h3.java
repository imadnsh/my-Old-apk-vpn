package com.applovin.impl;

import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.sdk.C2782l;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.h3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2596h3 extends AbstractC2636l3 implements InterfaceC2821u1 {

    /* renamed from: A */
    private final AtomicBoolean f24361A;

    /* renamed from: B */
    private final AtomicBoolean f24362B;

    public C2596h3(C2566e3 c2566e3, JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
        super(c2566e3, jSONObject, jSONObject2, null, c2782l);
        this.f24361A = new AtomicBoolean();
        this.f24362B = new AtomicBoolean();
    }

    /* renamed from: u0 */
    private long m12486u0() {
        long m13556a = m13556a("ad_expiration_ms", -1L);
        return m13556a < 0 ? m13566b("ad_expiration_ms", ((Long) this.f25163a.m14652a(AbstractC2833v3.f26192e8)).longValue()) : m13556a;
    }

    /* renamed from: A0 */
    public boolean m12487A0() {
        return this.f23390o == null;
    }

    @Override // com.applovin.impl.AbstractC2546c3
    /* renamed from: a */
    public AbstractC2546c3 mo11941a(C2683h c2683h) {
        return new C2596h3(this, c2683h);
    }

    @Override // com.applovin.impl.InterfaceC2821u1
    public long getTimeToLiveMillis() {
        return m12486u0() - (SystemClock.elapsedRealtime() - m11927L());
    }

    @Override // com.applovin.impl.InterfaceC2821u1
    public void setExpired() {
        MaxNativeAd nativeAd = getNativeAd();
        if (nativeAd != null) {
            nativeAd.setExpired();
        }
    }

    /* renamed from: v0 */
    public MaxNativeAdView m12490v0() {
        return this.f23390o.m13443f();
    }

    /* renamed from: w0 */
    public ViewGroup m12491w0() {
        return this.f23390o.m13445h();
    }

    /* renamed from: x0 */
    public AtomicBoolean m12492x0() {
        return this.f24361A;
    }

    /* renamed from: y0 */
    public AtomicBoolean m12493y0() {
        return this.f24362B;
    }

    /* renamed from: z0 */
    public boolean m12494z0() {
        return m13557a("inacc", (Boolean) this.f25163a.m14652a(AbstractC2833v3.f26215z8)).booleanValue();
    }

    /* renamed from: a */
    public void m12489a(MaxNativeAdView maxNativeAdView) {
        this.f23390o.m13435a(maxNativeAdView);
    }

    /* renamed from: a */
    public void m12488a(ViewGroup viewGroup) {
        this.f23390o.m13431a(viewGroup);
    }

    private C2596h3(C2596h3 c2596h3, C2683h c2683h) {
        super(c2596h3.m11931Q(), c2596h3.m13561a(), c2596h3.m13583g(), c2683h, c2596h3.f25163a);
        this.f24361A = new AtomicBoolean();
        this.f24362B = new AtomicBoolean();
    }
}
