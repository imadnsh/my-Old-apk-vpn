package com.ironsource.adqualitysdk.sdk.p016i;

import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ڑ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4206 extends C4170 {

    /* renamed from: ﺟ */
    public static final String f32162 = StringFog.decrypt("64HDr7Gx9t7Tgt4=\n", "veSx3NjemJc=\n");

    public C4206(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.C4170, com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        return MobileAds.getVersion().toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.C4170, com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        return (str.hashCode() == -1938329210 && str.equals(f32162)) ? VersionInfo.class : super.mo20461(str);
    }
}
