package com.applovin.impl;

import com.applovin.impl.C2595h2;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2572f extends AbstractC2605i2 {
    public C2572f(C2782l c2782l) {
        super(c2782l, C2595h2.b.AD);
    }

    /* renamed from: a */
    public void m12182a(C2595h2 c2595h2, AbstractC2770b abstractC2770b) {
        m12183a(c2595h2, abstractC2770b, new HashMap());
    }

    /* renamed from: a */
    public void m12183a(C2595h2 c2595h2, AbstractC2770b abstractC2770b, Map map) {
        m12181a(c2595h2, abstractC2770b != null ? abstractC2770b.getAdZone() : null, abstractC2770b, null, map);
    }

    /* renamed from: a */
    public void m12184a(C2595h2 c2595h2, C2819u c2819u, AppLovinError appLovinError) {
        m12181a(c2595h2, c2819u, null, appLovinError, new HashMap());
    }

    /* renamed from: a */
    private void m12181a(C2595h2 c2595h2, C2819u c2819u, AbstractC2770b abstractC2770b, AppLovinError appLovinError, Map map) {
        if (((Boolean) this.f24405a.m14652a(C2548c5.f23494J)).booleanValue() && this.f24405a.m14625I0()) {
            return;
        }
        if (abstractC2770b != null) {
            map.putAll(AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b));
        } else if (c2819u != null) {
            CollectionUtils.putStringIfValid("ad_zone_id", c2819u.m15266e(), map);
            MaxAdFormat m15265d = c2819u.m15265d();
            if (m15265d != null) {
                CollectionUtils.putStringIfValid("ad_format", m15265d.getLabel(), map);
            }
        }
        AppLovinAdSize m12180a = m12180a(c2819u, abstractC2770b);
        if (m12180a != null) {
            CollectionUtils.putStringIfValid("ad_size", m12180a.getLabel(), map);
        }
        if (appLovinError != null) {
            CollectionUtils.putStringIfValid("error_message", appLovinError.getMessage(), map);
            CollectionUtils.putStringIfValid("error_code", String.valueOf(appLovinError.getCode()), map);
        }
        m12568d(c2595h2, map);
    }

    /* renamed from: a */
    private AppLovinAdSize m12180a(C2819u c2819u, AbstractC2770b abstractC2770b) {
        AppLovinAdSize m15267f = c2819u != null ? c2819u.m15267f() : null;
        if (m15267f != null) {
            return m15267f;
        }
        if (abstractC2770b != null) {
            return abstractC2770b.getSize();
        }
        return null;
    }
}
