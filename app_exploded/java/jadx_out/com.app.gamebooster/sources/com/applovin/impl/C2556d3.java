package com.applovin.impl;

import com.applovin.impl.C2595h2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.d3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2556d3 extends AbstractC2605i2 {
    public C2556d3(C2782l c2782l) {
        super(c2782l, C2595h2.b.MEDIATED_AD);
    }

    /* renamed from: a */
    public void m12092a(C2595h2 c2595h2, AbstractC2546c3 abstractC2546c3) {
        m12095a(c2595h2, abstractC2546c3, new HashMap());
    }

    /* renamed from: a */
    public void m12095a(C2595h2 c2595h2, AbstractC2546c3 abstractC2546c3, Map map) {
        m12091a(c2595h2, abstractC2546c3.getFormat(), abstractC2546c3.getAdUnitId(), abstractC2546c3, null, map);
    }

    /* renamed from: a */
    public void m12093a(C2595h2 c2595h2, AbstractC2546c3 abstractC2546c3, MaxError maxError) {
        m12094a(c2595h2, abstractC2546c3, maxError, new HashMap());
    }

    /* renamed from: a */
    public void m12094a(C2595h2 c2595h2, AbstractC2546c3 abstractC2546c3, MaxError maxError, Map map) {
        m12091a(c2595h2, abstractC2546c3.getFormat(), abstractC2546c3.getAdUnitId(), abstractC2546c3, maxError, map);
    }

    /* renamed from: a */
    public void m12096a(C2595h2 c2595h2, MaxAdFormat maxAdFormat, String str, MaxError maxError) {
        m12091a(c2595h2, maxAdFormat, str, null, maxError, new HashMap());
    }

    /* renamed from: a */
    private void m12091a(C2595h2 c2595h2, MaxAdFormat maxAdFormat, String str, AbstractC2546c3 abstractC2546c3, MaxError maxError, Map map) {
        if (abstractC2546c3 != null) {
            map.putAll(AbstractC2615j2.m12717a(abstractC2546c3));
        } else {
            CollectionUtils.putStringIfValid("ad_unit_id", str, map);
            CollectionUtils.putStringIfValid("ad_format", maxAdFormat.getLabel(), map);
        }
        if (maxError != null) {
            map.putAll(AbstractC2615j2.m12722a(maxError));
        }
        m12568d(c2595h2, map);
    }
}
