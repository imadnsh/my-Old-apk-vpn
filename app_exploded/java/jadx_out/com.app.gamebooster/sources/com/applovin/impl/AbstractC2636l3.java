package com.applovin.impl;

import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.sdk.C2782l;
import com.applovin.mediation.MaxAdFormat;
import com.unity3d.services.UnityAdsConstants;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.l3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2636l3 extends AbstractC2546c3 {
    public AbstractC2636l3(C2566e3 c2566e3, JSONObject jSONObject, JSONObject jSONObject2, C2683h c2683h, C2782l c2782l) {
        super(c2566e3, jSONObject, jSONObject2, c2683h, c2782l);
    }

    /* renamed from: m0 */
    public float m12881m0() {
        return m13564b("viewability_min_alpha", ((Float) this.f25163a.m14652a(C2548c5.f23432B1)).floatValue() / 100.0f);
    }

    /* renamed from: n0 */
    public int m12882n0() {
        return m13555a("viewability_min_pixels", -1);
    }

    /* renamed from: o0 */
    public int m12883o0() {
        MaxAdFormat format = getFormat();
        C2548c5 c2548c5 = format == MaxAdFormat.BANNER ? C2548c5.f23810u1 : format == MaxAdFormat.MREC ? C2548c5.f23828w1 : format == MaxAdFormat.LEADER ? C2548c5.f23846y1 : format == MaxAdFormat.NATIVE ? C2548c5.f23424A1 : null;
        if (c2548c5 != null) {
            return m13555a("viewability_min_height", ((Integer) this.f25163a.m14652a(c2548c5)).intValue());
        }
        return 0;
    }

    /* renamed from: p0 */
    public float m12884p0() {
        return m13564b("viewability_min_percentage_dp", -1.0f);
    }

    /* renamed from: q0 */
    public float m12885q0() {
        return m13564b("viewability_min_percentage_pixels", -1.0f);
    }

    /* renamed from: r0 */
    public long m12886r0() {
        return m13556a("viewability_timer_min_visible_ms", ((Long) this.f25163a.m14652a(C2548c5.f23440C1)).longValue());
    }

    /* renamed from: s0 */
    public int m12887s0() {
        MaxAdFormat format = getFormat();
        C2548c5 c2548c5 = format == MaxAdFormat.BANNER ? C2548c5.f23801t1 : format == MaxAdFormat.MREC ? C2548c5.f23819v1 : format == MaxAdFormat.LEADER ? C2548c5.f23837x1 : format == MaxAdFormat.NATIVE ? C2548c5.f23854z1 : null;
        if (c2548c5 != null) {
            return m13555a("viewability_min_width", ((Integer) this.f25163a.m14652a(c2548c5)).intValue());
        }
        return 0;
    }

    /* renamed from: t0 */
    public boolean m12888t0() {
        return m12882n0() >= 0 || m12884p0() >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || m12885q0() >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }
}
