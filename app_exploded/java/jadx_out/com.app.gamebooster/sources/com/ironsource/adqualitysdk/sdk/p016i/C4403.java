package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᓯ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4403 extends AbstractC4631 {

    /* renamed from: ﾇ */
    public final String f32736;

    /* renamed from: ﾒ */
    public final AbstractC4631 f32737;

    public C4403(AbstractC4631 abstractC4631, String str) {
        this.f32737 = abstractC4631;
        this.f32736 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C4403 c4403 = (C4403) obj;
        AbstractC4631 abstractC4631 = this.f32737;
        if (abstractC4631 == null ? c4403.f32737 != null : !abstractC4631.equals(c4403.f32737)) {
            return false;
        }
        String str = this.f32736;
        String str2 = c4403.f32736;
        return str != null ? str.equals(str2) : str2 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        AbstractC4631 abstractC4631 = this.f32737;
        int hashCode = (abstractC4631 != null ? abstractC4631.hashCode() : 0) * 31;
        String str = this.f32736;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return this.f32737.toString() + StringFog.decrypt("zA==\n", "4iX8u5PO46I=\n") + this.f32736;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        C4671 c4671;
        Object obj = this.f32737.m20925(c4431, c4740).f33461;
        if (!(obj instanceof C4740)) {
            try {
                return new C4574(obj.getClass().getDeclaredField(this.f32736).get(obj));
            } catch (IllegalAccessException | NoSuchFieldException e) {
                StringBuilder sb = new StringBuilder();
                sb.append(StringFog.decrypt("/b7sqktgdNTZoOukTSl/xZiq96BVJDHD26/7tkpgNg==\n", "uMyexTlAEaI=\n"));
                sb.append(this);
                throw new C4833(c4740, c4431, AbstractC4697.m20998("og==\n", "hS3MoDKxqWo=\n", sb), e);
            }
        }
        C4740 c47402 = (C4740) obj;
        String str = this.f32736;
        if (str != null) {
            c4671 = c47402.f34079.m20749(str);
        } else {
            c47402.getClass();
            c4671 = null;
        }
        return new C4574(c4671);
    }
}
