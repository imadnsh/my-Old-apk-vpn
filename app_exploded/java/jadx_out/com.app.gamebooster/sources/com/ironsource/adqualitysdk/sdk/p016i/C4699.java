package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.丨 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4699 extends AbstractC4257 {
    public C4699(AbstractC4631 abstractC4631, AbstractC4631 abstractC46312) {
        super(abstractC4631, abstractC46312);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4257
    /* renamed from: ﾒ */
    public final Number mo20716(Number number, Number number2) {
        if ((number instanceof Double) || (number2 instanceof Double)) {
            return Double.valueOf(number2.doubleValue() * number.doubleValue());
        }
        if ((number instanceof Long) || (number2 instanceof Long)) {
            return Long.valueOf(number2.longValue() * number.longValue());
        }
        return Integer.valueOf(number2.intValue() * number.intValue());
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4749
    /* renamed from: ﾒ */
    public final String mo20764() {
        return StringFog.decrypt("Gw==\n", "MYZoq+Tox+0=\n");
    }
}
