package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.yandex.mobile.ads.common.YandexAds;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.B1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C3775B1 extends C3778C1 {

    /* renamed from: ᕆ */
    public static final String f30524 = StringFog.decrypt("hgg22DQanGCs\n", "32lYvFFi3QQ=\n");

    public C3775B1(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.C3778C1, com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        return YandexAds.getLibraryVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.C3778C1, com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        return (str.hashCode() == 1400209119 && str.equals(f30524)) ? YandexAds.class : super.mo20461(str);
    }
}
