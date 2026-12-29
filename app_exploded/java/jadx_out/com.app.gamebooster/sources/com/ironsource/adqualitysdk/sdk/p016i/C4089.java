package com.ironsource.adqualitysdk.sdk.p016i;

import com.google.android.gms.ads.MobileAds;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.У */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4089 extends AbstractC3992 {
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC3992
    /* renamed from: ﻐ */
    public final String mo20463() {
        if (AbstractC4429.m20770(new C4095())) {
            return null;
        }
        return StringFog.decrypt("Y6J6RTASmkFsqDkKORmHSWmpOQw6DttHZL45JjgfnEpljHMY\n", "AM0Xa1d99SY=\n");
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC3992
    /* renamed from: ﻛ */
    public final Class mo20464() {
        if (AbstractC4429.m20770(new C4095())) {
            throw new ClassNotFoundException();
        }
        return MobileAds.class;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC3992
    /* renamed from: ｋ */
    public final String mo20466() {
        return StringFog.decrypt("fs5O9kw=\n", "H6ojmS5QBfE=\n");
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC3992
    /* renamed from: ﾒ */
    public final AbstractC4076 mo20465() {
        try {
            if (Prode.class.getName().equals("com.ironsource.adqualitysdk.sdk.i.Prode")) {
                Class.forName(StringFog.decrypt("CMmIbS6Y12YHw8siJ5PKbgLCyyQkhJZgD9XLFSyFy2gEyKwtL5g=\n", "a6blQ0n3uAE=\n"));
            }
            return new C4206(StringFog.decrypt("fs5O9kw=\n", "H6ojmS5QBfE=\n"));
        } catch (Throwable unused) {
            return new C4170(StringFog.decrypt("fs5O9kw=\n", "H6ojmS5QBfE=\n"));
        }
    }
}
