package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᴗ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4506 extends AbstractC4631 {

    /* renamed from: ﾒ */
    public final AbstractC4631 f33036;

    public C4506(AbstractC4631 abstractC4631) {
        this.f33036 = abstractC4631;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC4631 abstractC4631 = this.f33036;
        AbstractC4631 abstractC46312 = ((C4506) obj).f33036;
        return abstractC4631 != null ? abstractC4631.equals(abstractC46312) : abstractC46312 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        int hashCode = C4506.class.hashCode() * 31;
        AbstractC4631 abstractC4631 = this.f33036;
        return hashCode + (abstractC4631 != null ? abstractC4631.hashCode() : 0);
    }

    public final String toString() {
        return StringFog.decrypt("qg==\n", "i0Z62JRDuL0=\n") + this.f33036;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        return new C4574(Boolean.valueOf(!this.f33036.m20925(c4431, c4740).m20885()));
    }
}
