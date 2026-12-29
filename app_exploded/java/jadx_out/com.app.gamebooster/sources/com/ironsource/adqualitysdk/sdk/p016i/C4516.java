package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᴫ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4516 extends AbstractC4631 {

    /* renamed from: ﾒ */
    public final String f33079;

    public C4516(String str) {
        this.f33079 = AbstractC4016.m20615(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        String str = this.f33079;
        String str2 = ((C4516) obj).f33079;
        return str != null ? str.equals(str2) : str2 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        String str = this.f33079;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return this.f33079;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        AbstractC4076 abstractC4076 = c4740.f34076;
        String str = this.f33079;
        return new C4574(abstractC4076.m20648(str.substring(0, str.length() - StringFog.decrypt("bku/l7Pn\n", "QCjT9sCU6SU=\n").length()), true));
    }
}
