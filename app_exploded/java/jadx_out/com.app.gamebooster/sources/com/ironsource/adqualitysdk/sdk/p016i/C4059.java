package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ι */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C4059 extends AbstractC4140 {

    /* renamed from: ﾒ */
    public final AbstractC4631 f31614;

    public C4059(AbstractC4631 abstractC4631) {
        this.f31614 = abstractC4631;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC4631 abstractC4631 = this.f31614;
        AbstractC4631 abstractC46312 = ((C4059) obj).f31614;
        return abstractC4631 != null ? abstractC4631.equals(abstractC46312) : abstractC46312 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final int hashCode() {
        AbstractC4631 abstractC4631 = this.f31614;
        if (abstractC4631 != null) {
            return abstractC4631.hashCode();
        }
        return 0;
    }

    public String toString() {
        if (this.f31614 == null) {
            return StringFog.decrypt("RA==\n", "f2j7W9wiKgE=\n");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f31614);
        return AbstractC4697.m20998("4Q==\n", "2hiqD7a/DWA=\n", sb);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public C4574 mo20496(C4431 c4431, C4740 c4740) {
        AbstractC4631 abstractC4631 = this.f31614;
        return abstractC4631 != null ? abstractC4631.m20925(c4431, c4740) : new C4574(null);
    }
}
