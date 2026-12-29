package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﱢ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4780 extends AbstractC4631 {

    /* renamed from: ﾒ */
    public final C3839e0 f34202;

    public C4780(C3839e0 c3839e0) {
        this.f34202 = c3839e0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C3839e0 c3839e0 = this.f34202;
        C3839e0 c3839e02 = ((C4780) obj).f34202;
        return c3839e0 != null ? c3839e0.equals(c3839e02) : c3839e02 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        int hashCode = C4780.class.hashCode() * 31;
        C3839e0 c3839e0 = this.f34202;
        return hashCode + (c3839e0 != null ? c3839e0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f34202.f30769);
        return AbstractC4697.m20998("tB0=\n", "nzaclctvWQE=\n", sb);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        C4574 m20925 = this.f34202.m20925(c4431, c4740);
        c4431.m20776(this.f34202.f30769, Integer.valueOf(m20925.m20884().intValue() + 1));
        return m20925;
    }
}
