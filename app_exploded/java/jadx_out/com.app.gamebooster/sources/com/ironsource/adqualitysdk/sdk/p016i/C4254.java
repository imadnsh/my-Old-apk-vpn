package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.দ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4254 extends AbstractC4631 {

    /* renamed from: ﾇ */
    public final AbstractC4631 f32244;

    /* renamed from: ﾒ */
    public final C3839e0 f32245;

    public C4254(C3839e0 c3839e0, AbstractC4631 abstractC4631) {
        this.f32245 = c3839e0;
        this.f32244 = abstractC4631;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C4254 c4254 = (C4254) obj;
        C3839e0 c3839e0 = this.f32245;
        if (c3839e0 == null ? c4254.f32245 != null : !c3839e0.equals(c4254.f32245)) {
            return false;
        }
        AbstractC4631 abstractC4631 = this.f32244;
        AbstractC4631 abstractC46312 = c4254.f32244;
        return abstractC4631 != null ? abstractC4631.equals(abstractC46312) : abstractC46312 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        C3839e0 c3839e0 = this.f32245;
        int hashCode = (c3839e0 != null ? c3839e0.hashCode() : 0) * 31;
        AbstractC4631 abstractC4631 = this.f32244;
        return hashCode + (abstractC4631 != null ? abstractC4631.hashCode() : 0);
    }

    public final String toString() {
        return this.f32245 + StringFog.decrypt("1i7q\n", "9hPKYm/cfOA=\n") + this.f32244;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        C4574 m20925 = this.f32244.m20925(c4431, c4740);
        c4431.m20776(this.f32245.f30769, m20925.f33461);
        return m20925;
    }
}
