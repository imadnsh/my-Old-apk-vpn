package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﭡ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC4749 extends AbstractC4631 {

    /* renamed from: ﾇ */
    public final AbstractC4631 f34093;

    /* renamed from: ﾒ */
    public final AbstractC4631 f34094;

    public AbstractC4749(AbstractC4631 abstractC4631, AbstractC4631 abstractC46312) {
        this.f34094 = abstractC4631;
        this.f34093 = abstractC46312;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC4749 abstractC4749 = (AbstractC4749) obj;
        AbstractC4631 abstractC4631 = this.f34094;
        if (abstractC4631 == null ? abstractC4749.f34094 != null : !abstractC4631.equals(abstractC4749.f34094)) {
            return false;
        }
        AbstractC4631 abstractC46312 = this.f34093;
        AbstractC4631 abstractC46313 = abstractC4749.f34093;
        return abstractC46312 != null ? abstractC46312.equals(abstractC46313) : abstractC46313 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        AbstractC4631 abstractC4631 = this.f34094;
        int hashCode = (abstractC4631 != null ? abstractC4631.hashCode() : 0) * 31;
        AbstractC4631 abstractC46312 = this.f34093;
        return hashCode + (abstractC46312 != null ? abstractC46312.hashCode() : 0);
    }

    public final String toString() {
        return this.f34094 + " " + mo20764() + " " + this.f34093;
    }

    /* renamed from: ﾒ */
    public abstract String mo20764();
}
