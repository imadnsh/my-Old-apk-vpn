package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ǰ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3958 extends AbstractC4778 {

    /* renamed from: ﻛ */
    public final AbstractC4140 f31313;

    /* renamed from: ｋ */
    public final AbstractC4140 f31314;

    /* renamed from: ﾇ */
    public final AbstractC4631 f31315;

    public C3958(AbstractC4631 abstractC4631, AbstractC4140 abstractC4140, AbstractC4140 abstractC41402, byte b) {
        super(b);
        this.f31315 = abstractC4631;
        this.f31314 = abstractC4140;
        this.f31313 = abstractC41402;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C3958 c3958 = (C3958) obj;
        AbstractC4631 abstractC4631 = this.f31315;
        if (abstractC4631 == null ? c3958.f31315 != null : !abstractC4631.equals(c3958.f31315)) {
            return false;
        }
        AbstractC4140 abstractC4140 = this.f31314;
        if (abstractC4140 == null ? c3958.f31314 != null : !abstractC4140.equals(c3958.f31314)) {
            return false;
        }
        AbstractC4140 abstractC41402 = this.f31313;
        AbstractC4140 abstractC41403 = c3958.f31313;
        return abstractC41402 != null ? abstractC41402.equals(abstractC41403) : abstractC41403 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final int hashCode() {
        AbstractC4631 abstractC4631 = this.f31315;
        int hashCode = (abstractC4631 != null ? abstractC4631.hashCode() : 0) * 31;
        AbstractC4140 abstractC4140 = this.f31314;
        int hashCode2 = (hashCode + (abstractC4140 != null ? abstractC4140.hashCode() : 0)) * 31;
        AbstractC4140 abstractC41402 = this.f31313;
        return hashCode2 + (abstractC41402 != null ? abstractC41402.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("LuL2hg==\n", "R4TWrudQ0bQ=\n"));
        sb.append(this.f31315);
        sb.append(StringFog.decrypt("DiI=\n", "JwL31lJHTWo=\n"));
        sb.append(this.f31314);
        if (this.f31313 != null) {
            if (this.f31314 instanceof C4494) {
                sb.append(" ");
            } else {
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                byte b = this.f34199;
                for (int i = 0; i < b; i++) {
                    sb.append("  ");
                }
            }
            sb.append(StringFog.decrypt("zn5NizE=\n", "qxI+7hFcdCo=\n"));
            sb.append(this.f31313);
        }
        return sb.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final C4574 mo20496(C4431 c4431, C4740 c4740) {
        if (this.f31315.m20925(c4431, c4740).m20885()) {
            return this.f31314.m20663(c4431, c4740);
        }
        if (this.f31313 == null) {
            return new C4574(Boolean.FALSE);
        }
        c4431.f32830.add(this);
        return this.f31313.m20663(c4431, c4740);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final int mo20521() {
        int mo20521 = this.f31314.mo20521();
        AbstractC4140 abstractC4140 = this.f31313;
        if (abstractC4140 == null) {
            return mo20521;
        }
        int mo205212 = abstractC4140.mo20521() + mo20521;
        return this.f31314 instanceof C4494 ? mo205212 - 1 : mo205212;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final int mo20522(C4431 c4431) {
        if (!c4431.f32830.contains(this)) {
            return 0;
        }
        int mo20521 = this.f31314.mo20521();
        return this.f31314 instanceof C4494 ? mo20521 - 1 : mo20521;
    }
}
