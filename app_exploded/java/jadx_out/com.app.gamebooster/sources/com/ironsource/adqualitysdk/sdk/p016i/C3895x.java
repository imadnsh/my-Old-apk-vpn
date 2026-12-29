package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3895x extends AbstractC4140 {

    /* renamed from: ｋ */
    public final C3839e0 f30969;

    /* renamed from: ﾇ */
    public final C4494 f30970;

    /* renamed from: ﾒ */
    public final C4494 f30971;

    public C3895x(C4494 c4494, C4494 c44942, C3839e0 c3839e0) {
        this.f30971 = c4494;
        this.f30970 = c44942;
        this.f30969 = c3839e0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C3895x c3895x = (C3895x) obj;
        C4494 c4494 = this.f30971;
        if (c4494 == null ? c3895x.f30971 != null : !c4494.equals(c3895x.f30971)) {
            return false;
        }
        C4494 c44942 = this.f30970;
        if (c44942 == null ? c3895x.f30970 != null : !c44942.equals(c3895x.f30970)) {
            return false;
        }
        C3839e0 c3839e0 = this.f30969;
        C3839e0 c3839e02 = c3895x.f30969;
        return c3839e0 != null ? c3839e0.equals(c3839e02) : c3839e02 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final int hashCode() {
        C4494 c4494 = this.f30971;
        int hashCode = (c4494 != null ? Arrays.hashCode(c4494.f33023) : 0) * 31;
        C4494 c44942 = this.f30970;
        int hashCode2 = (hashCode + (c44942 != null ? Arrays.hashCode(c44942.f33023) : 0)) * 31;
        C3839e0 c3839e0 = this.f30969;
        return hashCode2 + (c3839e0 != null ? c3839e0.hashCode() : 0);
    }

    public final String toString() {
        return StringFog.decrypt("E35UqA==\n", "ZwwtiPQeNP8=\n") + this.f30971 + StringFog.decrypt("VdxHhKmlT4Q=\n", "db8m8MrNb6w=\n") + this.f30969 + StringFog.decrypt("Wic=\n", "cwdb1oOuRls=\n") + this.f30970;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final C4574 mo20496(C4431 c4431, C4740 c4740) {
        try {
            C4494 c4494 = this.f30971;
            if (c4494 != null) {
                return c4494.m20663(new C4431(new HashMap(), c4431, false), c4740);
            }
        } catch (Throwable th) {
            if (this.f30970 != null) {
                c4431.f32830.add(this);
                HashMap hashMap = new HashMap();
                C3839e0 c3839e0 = this.f30969;
                if (c3839e0 != null) {
                    hashMap.put(AbstractC4016.m20615(c3839e0.f30769), th);
                }
                return this.f30970.m20663(new C4431(hashMap, c4431, false), c4740);
            }
        }
        return new C4574(null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final int mo20521() {
        return (this.f30970.mo20521() + this.f30971.mo20521()) - 1;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final int mo20522(C4431 c4431) {
        if (c4431.f32830.contains(this)) {
            return this.f30971.mo20521() - 1;
        }
        return 0;
    }
}
