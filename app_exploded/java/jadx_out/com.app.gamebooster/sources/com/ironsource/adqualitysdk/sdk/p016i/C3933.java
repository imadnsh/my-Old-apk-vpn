package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.ogury.ad.OguryInterstitialAd;
import com.ogury.ad.OguryInterstitialAdListener;
import com.ogury.ad.OguryReward;
import com.ogury.ad.OguryRewardedAd;
import com.ogury.ad.OguryRewardedAdListener;
import com.ogury.ad.interstitial.ui.InterstitialActivity;
import com.ogury.sdk.Ogury;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ŗ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3933 extends AbstractC4076 {

    /* renamed from: סּ */
    public static final String f31274 = StringFog.decrypt("rGQOaimFF6OsdRNXLpAekLtNE1AzlBy0rQ==\n", "3wF6I0fxctE=\n");

    /* renamed from: טּ */
    public static final String f31273 = StringFog.decrypt("AYq6AQ9nWg4WiqoSDlxSDwaKoDYY\n", "cu/OU2oQO3w=\n");

    /* renamed from: ﬤ */
    public static final String f31272 = StringFog.decrypt("Xf3C1y5AqvZHvM6db06x8Fvg3I0oU7blUrzakG9usfBb4NyNKFO25VLTzI0oUbbwRw==\n", "PpKv+UEn34Q=\n");

    /* renamed from: 爫 */
    public static final String f31271 = StringFog.decrypt("XXR6zN3IWcVgc2/F7thZxWJzetA=\n", "FBoOqa+7Law=\n");

    /* renamed from: 乁 */
    public static final String f31270 = StringFog.decrypt("2NJSwIU=\n", "l7UnsvwnJIk=\n");

    /* renamed from: 丫 */
    public static final String f31269 = StringFog.decrypt("EjbGPMIOcBo4I8A60jN3DzEQ1w==\n", "XVGzTrtHHm4=\n");

    /* renamed from: ヶ */
    public static final String f31268 = StringFog.decrypt("xEIxKuFlwQjuVzcs8VjGHedkIBTxX9sZ5UA2\n", "iyVEWJgsr3w=\n");

    /* renamed from: ヮ */
    public static final String f31267 = StringFog.decrypt("Y/LFT/Um0LlN59RY6DXR\n", "LJWwPYx0tc4=\n");

    /* renamed from: リ */
    public static final String f31266 = StringFog.decrypt("rn6p1I5Na9CAa7jDk15q64hqqMOZenw=\n", "4RncpvcfDqc=\n");

    /* renamed from: ト */
    public static final String f31265 = StringFog.decrypt("ougz8QrHwMyM/SI=\n", "7Y9Gg3OVpbs=\n");

    public C3933(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        try {
            return Ogury.getSdkVersion();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(f31274, new C3947(this));
        hashMap.put(f31273, new C3942(this));
        return hashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -1704786309:
                if (str.equals(f31271)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -734879533:
                if (str.equals(f31265)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 76142724:
                if (str.equals(f31270)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 82913255:
                if (str.equals(f31268)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 186993737:
                if (str.equals(f31266)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 1169123445:
                if (str.equals(f31267)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1789379091:
                if (str.equals(f31269)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1866202823:
                if (str.equals(f31272)) {
                    c = 0;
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
            case 1:
                return InterstitialActivity.class;
            case 2:
                return Ogury.class;
            case 3:
                return OguryInterstitialAd.class;
            case 4:
                return OguryInterstitialAdListener.class;
            case 5:
                return OguryRewardedAd.class;
            case 6:
                return OguryRewardedAdListener.class;
            case 7:
                return OguryReward.class;
            default:
                return null;
        }
    }
}
