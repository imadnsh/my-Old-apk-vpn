package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.e0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3839e0 extends AbstractC4631 {

    /* renamed from: ﾒ */
    public final String f30769;

    public C3839e0(String str) {
        this.f30769 = AbstractC4016.m20615(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj)) {
            return this.f30769.equals(((C3839e0) obj).f30769);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        String str = this.f30769;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return this.f30769;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        C4671 c4671;
        try {
            return new C4574(c4431.m20774(this.f30769));
        } catch (Exception e) {
            String str = this.f30769;
            if (str != null) {
                c4671 = c4740.f34079.m20749(str);
            } else {
                c4740.getClass();
                c4671 = null;
            }
            if (c4671 != null) {
                return new C4574(c4671);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(StringFog.decrypt("ekfnVYBhGnheWeBbhigRaR9Q7UqAJAx9Vlr7GtU=\n", "PzWVOvJBfw4=\n"));
            sb.append(this);
            throw new C4833(c4740, c4431, AbstractC4697.m20998("wQ==\n", "5idUfU86wy0=\n", sb), e);
        }
    }
}
