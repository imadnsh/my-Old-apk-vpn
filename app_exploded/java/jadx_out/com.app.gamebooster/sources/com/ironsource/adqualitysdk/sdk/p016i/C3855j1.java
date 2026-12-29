package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.j1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3855j1 extends AbstractC4140 {

    /* renamed from: ﾇ */
    public final AbstractC4140 f30821;

    /* renamed from: ﾒ */
    public final AbstractC4631 f30822;

    public C3855j1(AbstractC4631 abstractC4631, AbstractC4140 abstractC4140) {
        this.f30822 = abstractC4631;
        this.f30821 = abstractC4140;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C3855j1 c3855j1 = (C3855j1) obj;
        AbstractC4631 abstractC4631 = this.f30822;
        if (abstractC4631 == null ? c3855j1.f30822 != null : !abstractC4631.equals(c3855j1.f30822)) {
            return false;
        }
        AbstractC4140 abstractC4140 = this.f30821;
        AbstractC4140 abstractC41402 = c3855j1.f30821;
        return abstractC4140 != null ? abstractC4140.equals(abstractC41402) : abstractC41402 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final int hashCode() {
        AbstractC4631 abstractC4631 = this.f30822;
        int hashCode = (abstractC4631 != null ? abstractC4631.hashCode() : 0) * 31;
        AbstractC4140 abstractC4140 = this.f30821;
        return hashCode + (abstractC4140 != null ? abstractC4140.hashCode() : 0);
    }

    public final String toString() {
        return StringFog.decrypt("fH2KMa2pGg==\n", "CxXjXciJMuA=\n") + this.f30822 + StringFog.decrypt("j/k=\n", "ptl1+rpgmfQ=\n") + this.f30821;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final int mo20522(C4431 c4431) {
        return 0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final C4574 mo20496(C4431 c4431, C4740 c4740) {
        while (this.f30822.m20925(c4431, c4740).m20885()) {
            C4574 m20663 = this.f30821.m20663(c4431, c4740);
            if (m20663.f33459) {
                break;
            }
            if (m20663.f33460) {
                return m20663;
            }
        }
        return new C4574(null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final int mo20521() {
        return this.f30821.mo20521();
    }
}
