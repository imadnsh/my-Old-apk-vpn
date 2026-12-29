package com.ironsource.adqualitysdk.sdk.p016i;

import com.hyprmx.android.BuildConfig;
import com.hyprmx.android.sdk.activity.HyprMXBaseViewController;
import com.hyprmx.android.sdk.activity.HyprMXMraidViewController;
import com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity;
import com.hyprmx.android.sdk.activity.HyprMXOfferViewerActivity;
import com.hyprmx.android.sdk.activity.HyprMXOfferWebViewController;
import com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity;
import com.hyprmx.android.sdk.activity.HyprMXVastViewController;
import com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController;
import com.hyprmx.android.sdk.activity.HyprMXWebView;
import com.hyprmx.android.sdk.activity.HyprMXWebViewClient;
import com.hyprmx.android.sdk.activity.OfferViewerHandler;
import com.hyprmx.android.sdk.api.data.Ad;
import com.hyprmx.android.sdk.api.data.OfferCacheEntity;
import com.hyprmx.android.sdk.api.data.WebTrafficObject;
import com.hyprmx.android.sdk.core.DependencyHolder;
import com.hyprmx.android.sdk.core.HyprMX;
import com.hyprmx.android.sdk.core.HyprMXController;
import com.hyprmx.android.sdk.graphics.HyprMXLearnMoreController;
import com.hyprmx.android.sdk.graphics.HyprMXSkipController;
import com.hyprmx.android.sdk.graphics.HyprMXWebViewWithClosableNavBar;
import com.hyprmx.android.sdk.model.PreloadedVastData;
import com.hyprmx.android.sdk.overlay.HyprMXBrowserActivity;
import com.hyprmx.android.sdk.placement.PlacementType;
import com.hyprmx.android.sdk.utility.HyprMXProperties;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ร */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4286 extends AbstractC4076 {

    /* renamed from: סּ */
    public static final String f32429 = StringFog.decrypt("6oDaOvyL1XDsg8gE+qbjaOiG2jjrhfI=\n", "jeWubZnpgQI=\n");

    /* renamed from: טּ */
    public static final String f32428 = StringFog.decrypt("AlsAvTXXutYmXxeaNvKzzQZVIJoh3qrDDWsGng==\n", "ZT508lOx36Q=\n");

    /* renamed from: ﬤ */
    public static final String f32427 = StringFog.decrypt("4i2SprK+\n", "qlTi1P/moUw=\n");

    /* renamed from: 爫 */
    public static final String f32426 = StringFog.decrypt("pDWwbqy7p8WCOLJzjY+B2A==\n", "7EzAHOHj5Ko=\n");

    /* renamed from: 乁 */
    public static final String f32425 = StringFog.decrypt("cLJMaxP0sHVUilR4Ew==\n", "IN4tCHaZ1Rs=\n");

    /* renamed from: 丫 */
    public static final String f32424 = StringFog.decrypt("nXM=\n", "3BfUJqqAVB0=\n");

    /* renamed from: ヶ */
    public static final String f32423 = StringFog.decrypt("cJwMMha0QtVXgDQ4FLRCyQ==\n", "NPl8V3jQJ7s=\n");

    /* renamed from: ヮ */
    public static final String f32422 = StringFog.decrypt("EHbtmalQ1wAkUumGsnXSESE=\n", "QASI9cYxs2U=\n");

    /* renamed from: リ */
    public static final String f32421 = StringFog.decrypt("2NyCbsbc+Yf/1Zdu/+3Mhg==\n", "kKXyHIuEqfU=\n");

    /* renamed from: ト */
    public static final String f32420 = StringFog.decrypt("vEq2EpcpH3uWZa8FrSYhapxwqg+pECpykX2nFpgQOg==\n", "9DPGYNpxSB4=\n");

    /* renamed from: ゥ */
    public static final String f32419 = StringFog.decrypt("xGNYnxjKIVfKdBvQHtcjSs5oG8IU2H9C1W1F2RnQIgvvdUXDPesGQMVaXNQH5DhRz09Z3gPSM0nC\nQlTHMtIj\n", "pww1sXCzUSU=\n");

    /* renamed from: へ */
    public static final String f32418 = StringFog.decrypt("VKqj55dK2ldTtbXwqGHVW2i6pfyuaw==\n", "HNPTldoSlDg=\n");

    /* renamed from: っ */
    public static final String f32417 = StringFog.decrypt("pqjU5UdeCEeov5eqQUMKWqyjl7hLTFZUprPQvUZTARuNvsm5Yn82Woqh365dVDlWsa7Polte\n", "xce5yy8neDU=\n");

    /* renamed from: く */
    public static final String f32416 = StringFog.decrypt("MzFiFRiUP48dLWAxPKkHjAkJcRM8uhmdAg==\n", "e0gSZ1XMcOk=\n");

    /* renamed from: Ↄ */
    public static final String f32415 = StringFog.decrypt("TUazo9PWr6JDUfDs1cutv0dN8P7fxPGxTV23+9Lbpv5mUK7/9veQtkhMrNvSyqi1XGi9+dLZtqRX\n", "Linejbuv39A=\n");

    /* renamed from: Ⅽ */
    public static final String f32414 = StringFog.decrypt("Jktf65tAG3AfR0brs3wAewhdXfS3bCB6AHNM7b9uIGEX\n", "bjIvmdYYSRU=\n");

    /* renamed from: K */
    public static final String f32413 = StringFog.decrypt("2LRRVK7RqpTWoxIbqMyoidK/Egmiw/SH2K9VDK/co8jzokwIi/CIg8quVQijzJOI3bROF6fcs4nV\nml8Or96zksI=\n", "u9s8esao2uY=\n");

    /* renamed from: Ύ */
    public static final String f32412 = StringFog.decrypt("C8KfIWeSIakw3rk6T70gpy3PnTxGpga6\n", "Q7vvUyrKY8g=\n");

    /* renamed from: Ὺ */
    public static final String f32411 = StringFog.decrypt("41K/ULqKx8nYX5lLkqXSx8VfvU2bvvTa\n", "qyvPIvfSkag=\n");

    /* renamed from: Ῡ */
    public static final String f32410 = StringFog.decrypt("MviWVbPaaHwY1ZRGmORWeizog1C97VFtCO6KS5vw\n", "eoHmJ/6CPxk=\n");

    /* renamed from: Ῠ */
    public static final String f32409 = StringFog.decrypt("PcB87itAC1gaw1/lLWoeQg==\n", "cqYai1kDajs=\n");

    /* renamed from: Ὑ */
    public static final String f32408 = StringFog.decrypt("RBmi+cdgvHt6H4/P32S5aQ==\n", "E3zArbUB2h0=\n");

    /* renamed from: Ṿ */
    public static final String f32407 = StringFog.decrypt("0m8if3RroSvsaRV5Sg==\n", "hQpAKwYKx00=\n");

    /* renamed from: Ḽ */
    public static final String f32406 = StringFog.decrypt("KM5CgAN3EJoBxVy/IV05vA/ZRoAhQzCaEg==\n", "YLcy8k4vXP8=\n");

    /* renamed from: Ḹ */
    public static final String f32405 = StringFog.decrypt("t0pi0tymihaeWnb2+JuwJ5BdZtL+kqsBjQ==\n", "/zMSoJH+x2Q=\n");

    /* renamed from: Ḟ */
    public static final String f32404 = StringFog.decrypt("TwAMq4lPJP1hHA6OoXU98mIOP7aqYxn0axUZqw==\n", "B3l82cQXa5s=\n");

    /* renamed from: ᵆ */
    public static final String f32403 = StringFog.decrypt("vRHH/eOgGTKXPt7q2Q==\n", "9Wi3j674Tlc=\n");

    /* renamed from: ᘥ */
    public static final String f32402 = StringFog.decrypt("+hmMqGyuXw7QNpW/VrVkAtcOiA==\n", "smD82iH2CGs=\n");

    /* renamed from: ᗀ */
    public static final String f32401 = StringFog.decrypt("yPr3Uv5jvKjm5vV22l6Eq/LL5k7XV5a8\n", "gIOHILM7884=\n");

    /* renamed from: ᖺ */
    public static final String f32400 = StringFog.decrypt("u9wzxYCC2YGD3yfok7rUiJHIGcmBoNWKkcg=\n", "9LpVoPLUsOQ=\n");

    /* renamed from: ᖸ */
    public static final String f32399 = StringFog.decrypt("CjZZONIasqsrP2ol8TaTry4jTDg=\n", "Qk8pSp9C4cA=\n");

    /* renamed from: ᖭ */
    public static final String f32398 = StringFog.decrypt("tt/LWPx/QLuX1vhF31Nhv5LK3lj9TmCkm8jeWA==\n", "/qa7KrEnE9A=\n");

    /* renamed from: ᖫ */
    public static final String f32397 = StringFog.decrypt("8f7fTigVyM7z\n", "lpurD0xBsb4=\n");

    /* renamed from: ᖩ */
    public static final String f32396 = StringFog.decrypt("O4Kn/9S+s6wxgr3b7KagrBmJpsI=\n", "XOfTr7jf0Mk=\n");

    /* renamed from: ᖅ */
    public static final String f32395 = StringFog.decrypt("sGEsdITL5fezYTZTmPPv9bNhKnmPyPT4uWc9\n", "1wRYMOG7gJk=\n");

    /* renamed from: ᕆ */
    public static final String f32394 = StringFog.decrypt("ZYhq8bcFpSBrj2vBsQSYNg==\n", "Au0etd520VI=\n");

    /* renamed from: ᕄ */
    public static final String f32393 = StringFog.decrypt("GV+DFee2DUYTX5kxyLgAVwxVmynupQ==\n", "fjr3RYvXbiM=\n");

    /* renamed from: ᕃ */
    public static final String f32392 = StringFog.decrypt("zspGg1cVmd/Iy1e3YRGB0Q==\n", "qa8y0yVw9bA=\n");

    /* renamed from: ᕂ */
    public static final String f32391 = StringFog.decrypt("nrbO+I8mS96cp9/anQ==\n", "+dO6qO5UKrM=\n");

    /* renamed from: ᔽ */
    public static final String f32390 = StringFog.decrypt("2lfHbK6oCNP9WcR7kbEp1ftY3mqa\n", "ki63HuPwSqE=\n");

    /* renamed from: ᔺ */
    public static final String f32389 = StringFog.decrypt("Wow4REUKxjJUm3sLQxfEL1CHexlJGJgvT4YnBkwKmAhAkycndTHEL06QMBhsEMIpT4ohEw==\n", "OeNVai1ztkA=\n");

    public C4286(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        try {
            try {
                return (String) BuildConfig.class.getDeclaredField(StringFog.decrypt("UFe47bOPvrlIU6f7\n", "BhLqvvrA8OY=\n")).get(null);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            C4220 c4220 = C4432.m20778().f32839;
            String decrypt = StringFog.decrypt("+A6FTnAEmACNDoUx\n", "plLhFSxgtl0=\n");
            c4220.getClass();
            return C4220.m20700((Object) null, BuildConfig.class, decrypt);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(f32429, new C4412(this));
        hashMap.put(f32428, new C4411(this));
        hashMap.put(f32397, new C4410(this));
        hashMap.put(f32396, new C4366(this));
        hashMap.put(f32395, new C4322(this));
        hashMap.put(f32394, new C4317(this));
        hashMap.put(f32393, new C4313(this));
        hashMap.put(f32392, new C4311(this));
        hashMap.put(f32391, new C4297(this));
        return hashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -2118473762:
                if (str.equals(f32427)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -2115661176:
                if (str.equals(f32410)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case -2082076211:
                if (str.equals(f32398)) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case -2060981001:
                if (str.equals(f32423)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1783324338:
                if (str.equals(f32417)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -1711062568:
                if (str.equals(f32420)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1632261541:
                if (str.equals(f32403)) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case -1625751435:
                if (str.equals(f32413)) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -1429076201:
                if (str.equals(f32404)) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case -1345825871:
                if (str.equals(f32421)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1289932600:
                if (str.equals(f32408)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case -1102538544:
                if (str.equals(f32400)) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case -1056910325:
                if (str.equals(f32419)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -793729563:
                if (str.equals(f32418)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -684201479:
                if (str.equals(f32399)) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case -411143178:
                if (str.equals(f32415)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -352824194:
                if (str.equals(f32422)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -58290677:
                if (str.equals(f32411)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case -52302939:
                if (str.equals(f32389)) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case -48720897:
                if (str.equals(f32416)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 2115:
                if (str.equals(f32424)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 5206681:
                if (str.equals(f32390)) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case 99044255:
                if (str.equals(f32425)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 217655834:
                if (str.equals(f32426)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 748493318:
                if (str.equals(f32402)) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case 902272186:
                if (str.equals(f32405)) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 1056638846:
                if (str.equals(f32414)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 1527993897:
                if (str.equals(f32409)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 1564846544:
                if (str.equals(f32412)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 1575934042:
                if (str.equals(f32401)) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case 1775126662:
                if (str.equals(f32407)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 1872662391:
                if (str.equals(f32406)) {
                    c = 21;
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
                return HyprMX.class;
            case 1:
                return HyprMXController.class;
            case 2:
                return PlacementType.class;
            case 3:
                return Ad.class;
            case 4:
                return DependencyHolder.class;
            case 5:
                return PreloadedVastData.class;
            case 6:
                return HyprMXProperties.class;
            case 7:
            case '\b':
                return HyprMXWebViewWithClosableNavBar.class;
            case '\t':
            case '\n':
                return HyprMXNoOffersActivity.class;
            case 11:
            case '\f':
                return HyprMXOfferViewerActivity.class;
            case '\r':
            case 14:
                return HyprMXRequiredInformationActivity.class;
            case 15:
                return HyprMXBaseViewController.class;
            case 16:
                return HyprMXVastViewController.class;
            case 17:
                return HyprMXWebTrafficViewController.class;
            case 18:
                return OfferCacheEntity.class;
            case 19:
                return WebTrafficObject.class;
            case 20:
                return WebTrafficObject.WebTrafficURL.class;
            case 21:
                return HyprMXLearnMoreController.class;
            case 22:
                return HyprMXMraidViewController.class;
            case 23:
                return HyprMXOfferWebViewController.class;
            case 24:
                return HyprMXWebView.class;
            case 25:
                return HyprMXWebViewClient.class;
            case 26:
                return OfferViewerHandler.class;
            case 27:
                return OfferViewerHandler.OfferViewerHandlerListener.class;
            case 28:
                return HyprMXSkipController.class;
            case 29:
                return HyprMXSkipController.Listener.class;
            case 30:
            case 31:
                return HyprMXBrowserActivity.class;
            default:
                return null;
        }
    }
}
