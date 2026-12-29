package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.רּ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4735 extends AbstractC4631 {

    /* renamed from: ﾒ */
    public final AbstractC4631 f34047;

    public C4735(AbstractC4631 abstractC4631) {
        this.f34047 = abstractC4631;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC4631 abstractC4631 = this.f34047;
        AbstractC4631 abstractC46312 = ((C4735) obj).f34047;
        return abstractC4631 != null ? abstractC4631.equals(abstractC46312) : abstractC46312 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        AbstractC4631 abstractC4631 = this.f34047;
        if (abstractC4631 != null) {
            return abstractC4631.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("Lw==\n", "B2Leu2BZOms=\n"));
        sb.append(this.f34047);
        return AbstractC4697.m20998("vw==\n", "lilNJGve0N4=\n", sb);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        return this.f34047.m20925(c4431, c4740);
    }
}
