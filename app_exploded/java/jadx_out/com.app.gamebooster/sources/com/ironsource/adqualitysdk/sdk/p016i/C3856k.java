package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3856k extends AbstractC4631 {

    /* renamed from: ｋ */
    public final AbstractC4631 f30823;

    /* renamed from: ﾇ */
    public final AbstractC4631 f30824;

    /* renamed from: ﾒ */
    public final AbstractC4631 f30825;

    public C3856k(AbstractC4631 abstractC4631, AbstractC4631 abstractC46312, AbstractC4631 abstractC46313) {
        this.f30825 = abstractC4631;
        this.f30824 = abstractC46312;
        this.f30823 = abstractC46313;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C3856k c3856k = (C3856k) obj;
        AbstractC4631 abstractC4631 = this.f30825;
        if (abstractC4631 == null ? c3856k.f30825 != null : !abstractC4631.equals(c3856k.f30825)) {
            return false;
        }
        AbstractC4631 abstractC46312 = this.f30824;
        if (abstractC46312 == null ? c3856k.f30824 != null : !abstractC46312.equals(c3856k.f30824)) {
            return false;
        }
        AbstractC4631 abstractC46313 = this.f30823;
        AbstractC4631 abstractC46314 = c3856k.f30823;
        return abstractC46313 != null ? abstractC46313.equals(abstractC46314) : abstractC46314 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        AbstractC4631 abstractC4631 = this.f30825;
        int hashCode = (abstractC4631 != null ? abstractC4631.hashCode() : 0) * 31;
        AbstractC4631 abstractC46312 = this.f30824;
        int hashCode2 = (hashCode + (abstractC46312 != null ? abstractC46312.hashCode() : 0)) * 31;
        AbstractC4631 abstractC46313 = this.f30823;
        return hashCode2 + (abstractC46313 != null ? abstractC46313.hashCode() : 0);
    }

    public final String toString() {
        return this.f30825 + StringFog.decrypt("iZc5\n", "qagZszQJRlg=\n") + this.f30824 + StringFog.decrypt("d3L9\n", "V0jdDSKPBBg=\n") + this.f30823;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        return this.f30825.m20925(c4431, c4740).m20885() ? this.f30824.m20925(c4431, c4740) : this.f30823.m20925(c4431, c4740);
    }
}
