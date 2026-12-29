package com.ironsource.adqualitysdk.sdk.p016i;

import com.google.android.libraries.ads.mobile.sdk.MobileAds;
import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAd;
import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.AdView;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdActivity;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.rewarded.OnUserEarnedRewardListener;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAd;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.libraries.ads.mobile.sdk.rewardedinterstitial.RewardedInterstitialAdEventCallback;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.п */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4097 extends AbstractC4076 {

    /* renamed from: ᖅ */
    public static final String f31771;

    /* renamed from: ᖩ */
    public static final String f31772;

    /* renamed from: ᖫ */
    public static final String f31773;

    /* renamed from: ᖭ */
    public static final String f31774;

    /* renamed from: ᖸ */
    public static final String f31775;

    /* renamed from: ᖺ */
    public static final String f31776;

    /* renamed from: ᗀ */
    public static final String f31777;

    /* renamed from: ᘥ */
    public static final String f31778;

    /* renamed from: ᵆ */
    public static final String f31779;

    /* renamed from: סּ */
    public static final String f31805 = StringFog.decrypt("7bG3K3EVrj79lqIEeya1Gu4=\n", "itTDahVDx1s=\n");

    /* renamed from: טּ */
    public static final String f31804 = StringFog.decrypt("Y04HmCoVaul2ahebLyht9mE=\n", "BCtz2kt7BIw=\n");

    /* renamed from: ﬤ */
    public static final String f31803 = StringFog.decrypt("vJejH1wqW9O/l7MMXRxe7L6GtilYKVs=\n", "2/LXTTldOqE=\n");

    /* renamed from: 爫 */
    public static final String f31802 = StringFog.decrypt("iW0NVt0Hv8WKbR1F3CK7wI96HU3MFbM=\n", "7gh5BLhw3rc=\n");

    /* renamed from: 乁 */
    public static final String f31801 = StringFog.decrypt("m2ML2CXg3qSYYxvDLuPapI9yFv4p9tOXmEcbxyXj3rKdch4=\n", "/AZ/ikCXv9Y=\n");

    /* renamed from: 丫 */
    public static final String f31800 = StringFog.decrypt("bNZtaVOW57Fv1n1yWJXjsXjHcE9fgOqCb+F8TFeT4op/1nQ=\n", "C7MZOzbhhsM=\n");

    /* renamed from: ヶ */
    public static final String f31799 = StringFog.decrypt("aZGdBs5zcqV9gIA7yWZ7hWuHmSDOdHKeYJKG\n", "DvTpT6AHF9c=\n");

    /* renamed from: ヮ */
    public static final String f31798 = StringFog.decrypt("YUiV015oD0ZiSIXAX00LR3ZCj/JeVgBSaQ==\n", "Bi3hgTsfbjQ=\n");

    /* renamed from: リ */
    public static final String f31797 = StringFog.decrypt("RSebQovOSLlGJ4tZgM1MuVE2hmSH2EWZRzGff4DKTIJMJIA=\n", "IkLvEO65Kcs=\n");

    /* renamed from: ト */
    public static final String f31796 = StringFog.decrypt("zJCwg5bEsi/FhqGYlw==\n", "q/XE0fO3wkA=\n");

    /* renamed from: ゥ */
    public static final String f31795 = StringFog.decrypt("ppaXzlcuPnClsofRVzoodqShhvFIIDRmpLqN5Fc=\n", "wfPjgjhPWhU=\n");

    /* renamed from: へ */
    public static final String f31794 = StringFog.decrypt("Yb6LBK720Tp0uJoLq8jb\n", "Btv/Rcqlvk8=\n");

    /* renamed from: っ */
    public static final String f31793 = StringFog.decrypt("L7ruGnhl2rQapw==\n", "bt6veQwMrN0=\n");

    /* renamed from: く */
    public static final String f31792 = StringFog.decrypt("HQb49UhAmb44\n", "XHaIujgl9/8=\n");

    /* renamed from: Ↄ */
    public static final String f31791 = StringFog.decrypt("OyY3ASwUh8YeEzErMgWq5hY6JS8/Gg==\n", "elZHTlxx6Yc=\n");

    /* renamed from: Ⅽ */
    public static final String f31790 = StringFog.decrypt("S45//XqUtdJEhDyyc5+o2kGFPL90majUWoh3oDOavsYGjH2xdJe/m1uFef1+lLfYR488knm6ucFB\nl3unZA==\n", "KOES0x372rU=\n");

    /* renamed from: K */
    public static final String f31789 = StringFog.decrypt("MSTqax3riMoP\n", "fEuIAnGOya4=\n");

    /* renamed from: Ύ */
    public static final String f31788 = StringFog.decrypt("huRpCZgW\n", "x4A6YOJzSnI=\n");

    /* renamed from: Ὺ */
    public static final String f31787 = StringFog.decrypt("O4TEc3Av\n", "euCSGhVYIHk=\n");

    /* renamed from: Ῡ */
    public static final String f31786 = StringFog.decrypt("Pg0zd1vrqskxB3A4UuC3wTQGcDVV5rfPLws7KhLlod1zDzE7VeiggC4GNXde5avAOBBwGFjSrMsq\n", "XWJeWTyExa4=\n");

    /* renamed from: Ῠ */
    public static final String f31785 = StringFog.decrypt("SgUL8Eb8Vbw=\n", "CGRlniOOFNg=\n");

    /* renamed from: Ὑ */
    public static final String f31784 = StringFog.decrypt("bf5lKVsy9Oxq6W4pSgPU5EP9aiRV\n", "L58LRz5AtYg=\n");

    /* renamed from: Ṿ */
    public static final String f31783 = StringFog.decrypt("5z9OyAN4VOX3O1HTA3lh\n", "pV4gpmYKFYE=\n");

    /* renamed from: Ḽ */
    public static final String f31782 = StringFog.decrypt("MAlbjXa74A8dAXWDdLQ=\n", "cW0X4hffo24=\n");

    /* renamed from: Ḹ */
    public static final String f31781 = StringFog.decrypt("xRVDxUsAcijw\n", "hHERoDp1F1s=\n");

    /* renamed from: Ḟ */
    public static final String f31780 = StringFog.decrypt("Gpf5mnuWHug5jNaZRoEJ4yin54RHhw==\n", "XOKV9ij1bI0=\n");

    static {
        StringFog.decrypt("aB2jf2RMdeBWHbA=\n", "JHLCGyUoMJI=\n");
        f31779 = StringFog.decrypt("9NoW1dQIqzzJ0QHJ1g6tHtLWCM4=\n", "pr9noLF7338=\n");
        f31778 = StringFog.decrypt("H9r3OcamCt0s1eokwKkl2zjS9yo=\n", "VrSeTa/HZrQ=\n");
        f31777 = StringFog.decrypt("f4CXqpxjne9Ch4Kjr3Q=\n", "Nu7jz+4Q6YY=\n");
        f31776 = StringFog.decrypt("m0iQxdfmOkemT4XM5PELWLdIkOPE+SJMs0WP\n", "0ibkoKWVTi4=\n");
        f31775 = StringFog.decrypt("p8RLJ+F6QQqaxHsw1m1zCprOUj33fGEFjdg=\n", "6KoeVIQIBGs=\n");
        f31774 = StringFog.decrypt("ar0uIkjqnr95vA==\n", "ONhZQzqO+9s=\n");
        f31773 = StringFog.decrypt("nKx0NSOqH8WPrUYiNKAO4q+lbzYwrRE=\n", "zskDVFHOeqE=\n");
        f31772 = StringFog.decrypt("PBBvI6+wYDMnG2wnr6dxPhoceS6csA==\n", "bnUYQt3UBVc=\n");
        f31771 = StringFog.decrypt("qQL8Gg38TbayCf8eDetcu48O6hc+/G2kngn/OB70RLCaBOA=\n", "+2eLe3+YKNI=\n");
    }

    public C4097(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        return MobileAds.getVersion().toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(f31805, new C4142(this));
        hashMap.put(f31804, new C4141(this));
        hashMap.put(f31803, new C4139(this));
        hashMap.put(f31802, new C4134(this));
        hashMap.put(f31801, new C4130(this));
        hashMap.put(f31800, new C4126(this));
        hashMap.put(f31799, new C4118(this));
        hashMap.put(f31798, new C4115(this));
        hashMap.put(f31797, new C4111(this));
        hashMap.put(f31796, new C4168(this));
        hashMap.put(f31795, new C4165(this));
        hashMap.put(f31794, new C4144(this));
        return hashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -2082809970:
                if (str.equals(f31773)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case -1959585521:
                if (str.equals(f31790)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1836618638:
                if (str.equals(f31793)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1791176561:
                if (str.equals(f31785)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -1666698098:
                if (str.equals(f31789)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1620193212:
                if (str.equals(f31786)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1394472790:
                if (str.equals(f31780)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -909742738:
                if (str.equals(f31792)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -796191954:
                if (str.equals(f31782)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -609786639:
                if (str.equals(f31774)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case -572702516:
                if (str.equals(f31781)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -561136464:
                if (str.equals(f31784)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -543102915:
                if (str.equals(f31772)) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case -289968976:
                if (str.equals(f31776)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case -284636416:
                if (str.equals(f31783)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -139181519:
                if (str.equals(f31791)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 143003586:
                if (str.equals(f31771)) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 320151695:
                if (str.equals(f31777)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 474883106:
                if (str.equals(f31778)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 761303268:
                if (str.equals(f31775)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 1334167239:
                if (str.equals(f31779)) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 1955824356:
                if (str.equals(f31788)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1955913096:
                if (str.equals(f31787)) {
                    c = 6;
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
                return AdActivity.class;
            case 2:
                return MobileAds.class;
            case 3:
                return AppOpenAd.class;
            case 4:
                return AppOpenAdEventCallback.class;
            case 5:
                return AdSize.class;
            case 6:
            case 7:
                return AdView.class;
            case '\b':
                return BannerAd.class;
            case '\t':
                return BannerAdEventCallback.class;
            case '\n':
                return BannerAdRequest.class;
            case 11:
                return AdLoadCallback.class;
            case '\f':
                return AdRequest.class;
            case '\r':
                return FullScreenContentError.class;
            case 14:
                return RequestConfiguration.class;
            case 15:
                return InitializationConfig.class;
            case 16:
                return InterstitialAd.class;
            case 17:
                return InterstitialAdEventCallback.class;
            case 18:
                return OnUserEarnedRewardListener.class;
            case 19:
                return RewardedAd.class;
            case 20:
                return RewardedAdEventCallback.class;
            case 21:
                return RewardedInterstitialAd.class;
            case 22:
                return RewardedInterstitialAdEventCallback.class;
            default:
                return null;
        }
    }
}
