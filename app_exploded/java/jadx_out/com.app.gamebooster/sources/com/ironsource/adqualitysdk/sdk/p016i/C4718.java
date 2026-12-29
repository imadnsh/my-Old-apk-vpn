package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import jp.maio.sdk.android.AdFullscreenActivity;
import jp.maio.sdk.android.HtmlBasedAdActivity;
import jp.maio.sdk.android.MaioAds;
import jp.maio.sdk.android.MaioAdsInstance;
import jp.maio.sdk.android.MaioAdsListener;
import jp.maio.sdk.android.MaioAdsListenerInterface;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﬧ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4718 extends AbstractC4076 {

    /* renamed from: סּ */
    public static final String f33932 = StringFog.decrypt("iRfwZdRwggaeAchBxm2IKZ8A\n", "+nKEKLUZ7Uc=\n");

    /* renamed from: טּ */
    public static final String f33931 = StringFog.decrypt("o/p1G448tA==\n", "7pscdM9Yx9Q=\n");

    /* renamed from: ﬤ */
    public static final String f33930 = StringFog.decrypt("RPuyP9U1SL1n6a8x+jJe\n", "CZrbUJRRO/Q=\n");

    /* renamed from: 爫 */
    public static final String f33929 = StringFog.decrypt("trpvlbAkGfqSqHKfnyUY\n", "+9sG+vFAarY=\n");

    /* renamed from: 乁 */
    public static final String f33928 = StringFog.decrypt("rpvUzbrMxZGKicnHlc3ElI2O2NCdydW4\n", "4/q9ovuott0=\n");

    /* renamed from: 丫 */
    public static final String f33927 = StringFog.decrypt("IrHfbyYF2JsRsPx0CwrfkRW87WM=\n", "Y9WZGkppq/g=\n");

    /* renamed from: ヶ */
    public static final String f33926 = StringFog.decrypt("PkMgv2iJ0o4nV2X8aI7Z0jtaavxIhPvVOF99sXuF2M4VUHq7f4nJ2Q==\n", "VDMO0gngvaA=\n");

    /* renamed from: ヮ */
    public static final String f33925 = StringFog.decrypt("o6YIn1EFxzSPkwGycBDdJ4KmHA==\n", "69Jl8xNktFE=\n");

    /* renamed from: リ */
    public static final String f33924 = StringFog.decrypt("6EGGLLUCngbxVcNvtQWVWu1YzG+cH5xEwFDbJLAqlWnhRcE3vR+I\n", "gjGoQdRr8Sg=\n");

    public C4718(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        return MaioAds.getSdkVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(f33932, new C4722(this));
        return hashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -1799290762:
                if (str.equals(f33931)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1455130644:
                if (str.equals(f33926)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1303622385:
                if (str.equals(f33928)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1069735125:
                if (str.equals(f33930)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -278703286:
                if (str.equals(f33929)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 357386522:
                if (str.equals(f33925)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1819361677:
                if (str.equals(f33927)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1914325723:
                if (str.equals(f33924)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return MaioAds.class;
            case 1:
            case 2:
                return AdFullscreenActivity.class;
            case 3:
            case 4:
                return HtmlBasedAdActivity.class;
            case 5:
                return MaioAdsInstance.class;
            case 6:
                return MaioAdsListener.class;
            case 7:
                return MaioAdsListenerInterface.class;
            default:
                return null;
        }
    }
}
