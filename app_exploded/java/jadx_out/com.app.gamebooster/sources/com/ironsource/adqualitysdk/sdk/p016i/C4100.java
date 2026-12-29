package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.у */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4100 extends AbstractC4140 {

    /* renamed from: ﻛ */
    public final AbstractC4140 f31808;

    /* renamed from: ｋ */
    public final AbstractC4631 f31809;

    /* renamed from: ﾇ */
    public final AbstractC4631 f31810;

    /* renamed from: ﾒ */
    public final AbstractC4631 f31811;

    public C4100(AbstractC4631 abstractC4631, AbstractC4631 abstractC46312, AbstractC4631 abstractC46313, AbstractC4140 abstractC4140) {
        this.f31811 = abstractC4631;
        this.f31810 = abstractC46312;
        this.f31809 = abstractC46313;
        this.f31808 = abstractC4140;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C4100 c4100 = (C4100) obj;
        AbstractC4631 abstractC4631 = this.f31811;
        if (abstractC4631 == null ? c4100.f31811 != null : !abstractC4631.equals(c4100.f31811)) {
            return false;
        }
        AbstractC4631 abstractC46312 = this.f31810;
        if (abstractC46312 == null ? c4100.f31810 != null : !abstractC46312.equals(c4100.f31810)) {
            return false;
        }
        AbstractC4631 abstractC46313 = this.f31809;
        if (abstractC46313 == null ? c4100.f31809 != null : !abstractC46313.equals(c4100.f31809)) {
            return false;
        }
        AbstractC4140 abstractC4140 = this.f31808;
        AbstractC4140 abstractC41402 = c4100.f31808;
        return abstractC4140 != null ? abstractC4140.equals(abstractC41402) : abstractC41402 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final int hashCode() {
        AbstractC4631 abstractC4631 = this.f31811;
        int hashCode = (abstractC4631 != null ? abstractC4631.hashCode() : 0) * 31;
        AbstractC4631 abstractC46312 = this.f31810;
        int hashCode2 = (hashCode + (abstractC46312 != null ? abstractC46312.hashCode() : 0)) * 31;
        AbstractC4631 abstractC46313 = this.f31809;
        int hashCode3 = (hashCode2 + (abstractC46313 != null ? abstractC46313.hashCode() : 0)) * 31;
        AbstractC4140 abstractC4140 = this.f31808;
        return hashCode3 + (abstractC4140 != null ? abstractC4140.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("0pXZB50=\n", "tPqrJ7WrP6o=\n"));
        AbstractC4631 abstractC4631 = this.f31811;
        if (abstractC4631 != null) {
            sb.append(abstractC4631);
        }
        sb.append(StringFog.decrypt("EA8=\n", "Ky8xXyZgp4M=\n"));
        sb.append(this.f31810);
        sb.append(StringFog.decrypt("Ep0=\n", "Kb2/9RN3Hd8=\n"));
        AbstractC4631 abstractC46312 = this.f31809;
        if (abstractC46312 != null) {
            sb.append(abstractC46312);
        }
        sb.append(StringFog.decrypt("xZY=\n", "7LZV7gDHJtQ=\n"));
        sb.append(this.f31808);
        return sb.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final int mo20522(C4431 c4431) {
        return 0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final C4574 mo20496(C4431 c4431, C4740 c4740) {
        AbstractC4631 abstractC4631 = this.f31811;
        if (abstractC4631 != null) {
            abstractC4631.m20925(c4431, c4740);
        }
        while (this.f31810.m20925(c4431, c4740).m20885()) {
            C4574 m20663 = this.f31808.m20663(c4431, c4740);
            if (m20663.f33459) {
                break;
            }
            if (m20663.f33460) {
                return m20663;
            }
            AbstractC4631 abstractC46312 = this.f31809;
            if (abstractC46312 != null) {
                abstractC46312.m20925(c4431, c4740);
            }
        }
        return new C4574(null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final int mo20521() {
        return this.f31808.mo20521();
    }
}
