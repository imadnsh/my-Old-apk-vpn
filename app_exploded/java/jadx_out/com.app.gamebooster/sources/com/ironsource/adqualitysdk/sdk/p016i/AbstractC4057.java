package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.γ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC4057 extends AbstractC4631 {

    /* renamed from: ﾒ */
    public final Object f31608;

    public AbstractC4057(Object obj) {
        this.f31608 = obj;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        Object obj2 = this.f31608;
        Object obj3 = ((AbstractC4057) obj).f31608;
        return obj2 != null ? obj2.equals(obj3) : obj3 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        Object obj = this.f31608;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "" + this.f31608;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        return new C4574(this.f31608);
    }
}
