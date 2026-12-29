package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ị */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4613 extends AbstractC4749 {
    public C4613(AbstractC4631 abstractC4631, AbstractC4631 abstractC46312) {
        super(abstractC4631, abstractC46312);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        C4574 m20925 = this.f34094.m20925(c4431, c4740);
        C4574 m209252 = this.f34093.m20925(c4431, c4740);
        if ((m20925.f33461 instanceof String) || (m209252.f33461 instanceof String)) {
            return new C4574("" + m20925.f33461 + m209252.f33461);
        }
        Number m20884 = m20925.m20884();
        Number m208842 = m209252.m20884();
        if ((m20884 instanceof Double) || (m208842 instanceof Double)) {
            return new C4574(Double.valueOf(m208842.doubleValue() + m20884.doubleValue()));
        }
        if ((m20884 instanceof Long) || (m208842 instanceof Long)) {
            return new C4574(Long.valueOf(m208842.longValue() + m20884.longValue()));
        }
        return new C4574(Integer.valueOf(m208842.intValue() + m20884.intValue()));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4749
    /* renamed from: ﾒ */
    public final String mo20764() {
        return StringFog.decrypt("8Q==\n", "2gbxT+w7Ghc=\n");
    }
}
