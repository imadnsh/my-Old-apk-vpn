package com.applovin.impl;

import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.sdk.C2782l;
import com.applovin.mediation.MaxAdFormat;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.f3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2576f3 extends AbstractC2636l3 {
    public C2576f3(C2566e3 c2566e3, JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
        super(c2566e3, jSONObject, jSONObject2, null, c2782l);
    }

    /* renamed from: A0 */
    public boolean m12259A0() {
        return m13557a("proe", (Boolean) this.f25163a.m14652a(AbstractC2833v3.f26200m8)).booleanValue();
    }

    @Override // com.applovin.impl.AbstractC2546c3
    /* renamed from: a */
    public AbstractC2546c3 mo11941a(C2683h c2683h) {
        return new C2576f3(this, c2683h);
    }

    /* renamed from: u0 */
    public long m12260u0() {
        long m13556a = m13556a("ad_refresh_ms", -1L);
        return m13556a >= 0 ? m13556a : m13566b("ad_refresh_ms", ((Long) this.f25163a.m14652a(AbstractC2833v3.f26165K7)).longValue());
    }

    /* renamed from: v0 */
    public long m12261v0() {
        return AbstractC2817t7.m15222e(m13559a("bg_color", (String) null));
    }

    /* renamed from: w0 */
    public int m12262w0() {
        int m13555a = m13555a("ad_view_height", -2);
        if (m13555a != -2) {
            return m13555a;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getHeight();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    /* renamed from: x0 */
    public long m12263x0() {
        return m13556a("viewability_imp_delay_ms", ((Long) this.f25163a.m14652a(C2548c5.f23792s1)).longValue());
    }

    /* renamed from: y0 */
    public int m12264y0() {
        int m13555a = m13555a("ad_view_width", -2);
        if (m13555a != -2) {
            return m13555a;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getWidth();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    /* renamed from: z0 */
    public boolean m12265z0() {
        return m12260u0() >= 0;
    }

    private C2576f3(C2576f3 c2576f3, C2683h c2683h) {
        super(c2576f3.m11931Q(), c2576f3.m13561a(), c2576f3.m13583g(), c2683h, c2576f3.f25163a);
    }
}
