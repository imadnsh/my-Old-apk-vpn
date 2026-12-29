package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ـ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC4183 extends AbstractC4631 {

    /* renamed from: ﾇ */
    public final AbstractC4631 f32124;

    /* renamed from: ﾒ */
    public final AbstractC4631 f32125;

    public AbstractC4183(AbstractC4631 abstractC4631, AbstractC4631 abstractC46312) {
        this.f32125 = abstractC4631;
        this.f32124 = abstractC46312;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC4183 abstractC4183 = (AbstractC4183) obj;
        AbstractC4631 abstractC4631 = this.f32125;
        if (abstractC4631 == null ? abstractC4183.f32125 != null : !abstractC4631.equals(abstractC4183.f32125)) {
            return false;
        }
        AbstractC4631 abstractC46312 = this.f32124;
        AbstractC4631 abstractC46313 = abstractC4183.f32124;
        return abstractC46312 != null ? abstractC46312.equals(abstractC46313) : abstractC46313 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public int hashCode() {
        AbstractC4631 abstractC4631 = this.f32125;
        int hashCode = (abstractC4631 != null ? abstractC4631.hashCode() : 0) * 31;
        AbstractC4631 abstractC46312 = this.f32124;
        return hashCode + (abstractC46312 != null ? abstractC46312.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f32125.toString());
        sb.append(StringFog.decrypt("pw==\n", "/I2tFuTXllE=\n"));
        sb.append(this.f32124.toString());
        return AbstractC4697.m20998("rA==\n", "8bdGvWB/56M=\n", sb);
    }
}
