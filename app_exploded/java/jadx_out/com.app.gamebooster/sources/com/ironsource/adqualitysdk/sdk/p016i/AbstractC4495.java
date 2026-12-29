package com.ironsource.adqualitysdk.sdk.p016i;

import java.math.BigDecimal;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᚆ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC4495 extends AbstractC4749 {
    public AbstractC4495(AbstractC4631 abstractC4631, AbstractC4631 abstractC46312) {
        super(abstractC4631, abstractC46312);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        Object obj = this.f34094.m20925(c4431, c4740).f33461;
        Object obj2 = this.f34093.m20925(c4431, c4740).f33461;
        try {
            return new C4574(Boolean.valueOf(mo20765(new BigDecimal(obj.toString()).compareTo(new BigDecimal(obj2.toString())))));
        } catch (Exception unused) {
            return ((obj instanceof String) && (obj2 instanceof String)) ? new C4574(Boolean.valueOf(mo20719((String) obj, (String) obj2))) : new C4574(Boolean.valueOf(mo20718(obj, obj2)));
        }
    }

    /* renamed from: ﾒ */
    public abstract boolean mo20765(int i);

    /* renamed from: ﾒ */
    public abstract boolean mo20718(Object obj, Object obj2);

    /* renamed from: ﾒ */
    public abstract boolean mo20719(String str, String str2);
}
