package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﾘ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4896 extends AbstractC4631 {

    /* renamed from: ﾒ */
    public final C3839e0 f34500;

    public C4896(C3839e0 c3839e0) {
        this.f34500 = c3839e0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C3839e0 c3839e0 = this.f34500;
        C3839e0 c3839e02 = ((C4896) obj).f34500;
        return c3839e0 != null ? c3839e0.equals(c3839e02) : c3839e02 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        int hashCode = C4896.class.hashCode() * 31;
        C3839e0 c3839e0 = this.f34500;
        return hashCode + (c3839e0 != null ? c3839e0.hashCode() : 0);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        C4574 m20925 = this.f34500.m20925(c4431, c4740);
        c4431.m20776(this.f34500.f30769, Integer.valueOf(m20925.m20884().intValue() - 1));
        return m20925;
    }
}
