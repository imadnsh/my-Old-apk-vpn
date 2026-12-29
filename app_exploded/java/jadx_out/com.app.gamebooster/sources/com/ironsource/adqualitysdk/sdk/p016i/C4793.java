package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﹽ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4793 extends AbstractC4257 {
    public C4793(AbstractC4631 abstractC4631, AbstractC4631 abstractC46312) {
        super(abstractC4631, abstractC46312);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4257
    /* renamed from: ﾒ */
    public final Number mo20716(Number number, Number number2) {
        return ((number instanceof Double) || (number2 instanceof Double)) ? Double.valueOf(number.doubleValue() % number2.doubleValue()) : ((number instanceof Long) || (number2 instanceof Long)) ? Long.valueOf(number.longValue() % number2.longValue()) : Integer.valueOf(number.intValue() % number2.intValue());
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4749
    /* renamed from: ﾒ */
    public final String mo20764() {
        return StringFog.decrypt("bA==\n", "SWOUP1QTkvc=\n");
    }
}
