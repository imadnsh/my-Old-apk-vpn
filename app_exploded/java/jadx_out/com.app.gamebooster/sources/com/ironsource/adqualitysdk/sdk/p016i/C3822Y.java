package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.unity3d.ads.AdFormat;
import com.unity3d.ads.IUnityAdsListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsBaseOptions;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.mediation.IUnityAdsExtendedListener;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerHide;
import com.unity3d.services.banners.BannerShow;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.BannerViewCache;
import com.unity3d.services.banners.IUnityBannerListener;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.banners.UnityBanners;
import com.unity3d.services.banners.api.Banner;
import com.unity3d.services.banners.api.BannerListener;
import com.unity3d.services.banners.configuration.BannersModuleConfiguration;
import com.unity3d.services.banners.properties.BannerProperties;
import com.unity3d.services.banners.view.BannerEvent;
import com.unity3d.services.banners.view.BannerPosition;
import com.unity3d.services.banners.view.BannerWebPlayerContainer;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.request.WebRequest;
import com.unity3d.services.core.request.WebRequestEvent;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.monetization.UnityMonetization;
import com.unity3d.services.monetization.placementcontent.ads.ShowAdListenerAdapter;
import com.unity3d.services.monetization.placementcontent.core.CustomEvent;
import java.util.HashMap;
import p000.C7740nT;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3822Y extends AbstractC4076 {

    /* renamed from: סּ */
    public static final String f30744 = StringFog.decrypt("3p61gWtP8FLXj5anfGvrUs66sbI=\n", "ufvBwh49gjc=\n");

    /* renamed from: טּ */
    public static final String f30743 = StringFog.decrypt("Z9CCy894AopTx4X80nghiXTS\n", "BKLnqrsdVsg=\n");

    /* renamed from: ﬤ */
    public static final String f30742 = StringFog.decrypt("c9xo1FTZT3ZuzUvyQ/1Udnf4bOc=\n", "ALkclyGrPRM=\n");

    /* renamed from: 爫 */
    public static final String f30741 = StringFog.decrypt("3z76W3q11Rnc\n", "uFuOHBvYsFA=\n");

    /* renamed from: 乁 */
    public static final String f30740 = StringFog.decrypt("0JUOG8SklFr2lAkCw76URtmVCA==\n", "t/B6TqrN4CM=\n");

    /* renamed from: 丫 */
    public static final String f30739 = StringFog.decrypt("2OJbYziVs3jq41x6P4+zZMXiXQ==\n", "q4cvNlb8xwE=\n");

    /* renamed from: ヶ */
    public static final String f30738 = StringFog.decrypt("IeYbcIFYCZ469w9ek04QmSD3E3GSTw==\n", "U4N2H/c9XPA=\n");

    /* renamed from: ヮ */
    public static final String f30737 = StringFog.decrypt("jAGuVku5FNWsAblPTKMUyYMAuA==\n", "7WXKAyXQYKw=\n");

    /* renamed from: リ */
    public static final String f30736 = StringFog.decrypt("ICaPhpUJ6+4iNL6nlQXJxCY3nrafGcQ=\n", "R0P70fBrvYc=\n");

    /* renamed from: ト */
    public static final String f30735 = StringFog.decrypt("hEudd8nu1+iSW4xT2Mnz6I1a\n", "4y7pIKyMhY0=\n");

    /* renamed from: ゥ */
    public static final String f30734 = StringFog.decrypt("E0hVPWjzLvkZSE8ZTfY=\n", "dC0hbQSSTZw=\n");

    /* renamed from: へ */
    public static final String f30733 = StringFog.decrypt("NP96Jk3CmLch1mcXWMmYtyE=\n", "U5oOZCys9tI=\n");

    /* renamed from: っ */
    public static final String f30732 = StringFog.decrypt("Qt2nIKUpAVZD9LoRsCIBVkM=\n", "MbjTYsRHbzM=\n");

    /* renamed from: く */
    public static final String f30731 = StringFog.decrypt("w6WNOvHf/qzDpY068d/+rA==\n", "lsvkToiemt8=\n");

    /* renamed from: Ↄ */
    public static final String f30730 = StringFog.decrypt("BJAAPtpm9QwYqwcj117QGyKyADnXQv8aIw==\n", "Uf5pSqMnkX8=\n");

    /* renamed from: Ⅽ */
    public static final String f30729 = StringFog.decrypt("U2MZd4QpcE1PWB5qiRFVWnVICHeYBnBbYkEZcIkNelt0\n", "Bg1wA/1oFD4=\n");

    /* renamed from: K */
    public static final String f30728 = StringFog.decrypt("Ifnj44P/sVgj8ujBk9uiagTn\n", "dJeKl/q+1Ss=\n");

    /* renamed from: Ύ */
    public static final String f30727 = StringFog.decrypt("eWXRX5v3DDtaZvZK\n", "LSeGOvmhZV4=\n");

    /* renamed from: Ὺ */
    public static final String f30726 = StringFog.decrypt("SqQKges0F/1utS2l6ysW\n", "HcFo045FYpg=\n");

    /* renamed from: Ῡ */
    public static final String f30725 = StringFog.decrypt("wmBpHfhtfD3jYGU/0ml/HfJqeTI=\n", "lQULS5EIC3g=\n");

    /* renamed from: Ῠ */
    public static final String f30724 = StringFog.decrypt("p/U3dYPaEUCX7zd7m+MXQZw=\n", "8pteAfqXfi4=\n");

    /* renamed from: Ὑ */
    public static final String f30723 = StringFog.decrypt("dpXsSCFsTGxWieZRBXpBYUSN91oS\n", "Jf2DP2AIAAU=\n");

    /* renamed from: Ṿ */
    public static final String f30722 = StringFog.decrypt("WDawKtjhgNB+Lbc=\n", "G0PDXreMxaY=\n");

    /* renamed from: Ḽ */
    public static final String f30721 = StringFog.decrypt("Pt++V/cSyMQazg==\n", "abrcBZJjvaE=\n");

    /* renamed from: Ḹ */
    public static final String f30720 = StringFog.decrypt("BV7AMammz9AHVcsTuYLc\n", "UDCpRdDnq6M=\n");

    /* renamed from: Ḟ */
    public static final String f30719 = StringFog.decrypt("QHsJasoMI7F1dipt1wE=\n", "AR9cBKN4YtI=\n");

    /* renamed from: ᵆ */
    public static final String f30718 = StringFog.decrypt("R8aG+nys\n", "BafolBne6TA=\n");

    /* renamed from: ᘥ */
    public static final String f30717 = StringFog.decrypt("hAZU7Bm05yq/DU/r\n", "0Wg9mGD2hkQ=\n");

    /* renamed from: ᗀ */
    public static final String f30716 = StringFog.decrypt("98sXDYJaOgDMwAwqkmI+\n", "oqV+efsYW24=\n");

    /* renamed from: ᖺ */
    public static final String f30715 = StringFog.decrypt("aPcaJP5n1TtF4Q==\n", "KpZ0SpsVhlM=\n");

    /* renamed from: ᖸ */
    public static final String f30714 = StringFog.decrypt("l2yldqyHpSixaA==\n", "1Q3LGMn17UE=\n");

    /* renamed from: ᖭ */
    public static final String f30713 = StringFog.decrypt("XeVaQn1UDcR66kA=\n", "H4Q0LBgmSLI=\n");

    /* renamed from: ᖫ */
    public static final String f30712 = StringFog.decrypt("ei7GY8ewgl5LO81jx7A=\n", "OE+oDaLCzjc=\n");

    /* renamed from: ᖩ */
    public static final String f30711 = StringFog.decrypt("aAKWlnsf7B9FB42Uey7wPEwKn41sDOs7RQ0=\n", "KmP4+B5tn1I=\n");

    /* renamed from: ᖅ */
    public static final String f30710 = StringFog.decrypt("f46nATwXce9Sn6wdLQxE7g==\n", "Pe/Jb1llIZ0=\n");

    /* renamed from: ᕆ */
    public static final String f30709 = StringFog.decrypt("fWshoDeuBrBMYzunPbI=\n", "PwpPzlLcVt8=\n");

    /* renamed from: ᕄ */
    public static final String f30708 = StringFog.decrypt("hpXdhScOTsSmpN+KOxlr4quax4orEnzT\n", "xPSz60J8GaE=\n");

    /* renamed from: ᕃ */
    public static final String f30707 = StringFog.decrypt("5oq0fFOxSBvWhKhRWado\n", "pOvaEjbDDWk=\n");

    /* renamed from: ᕂ */
    public static final String f30706 = StringFog.decrypt("OiyuV4nMwKEKIrJwgtjq\n", "eE3AOey+hdM=\n");

    /* renamed from: ᔽ */
    public static final String f30705 = StringFog.decrypt("GEPBsfQKgPg/VQ==\n", "WiKv35F41pE=\n");

    /* renamed from: ᔺ */
    public static final String f30704 = StringFog.decrypt("aHfx3f2y4mdyK/jd+7n5ZWJ7+YCmvup9ZX3ugKae6n1lfe6l4bn8\n", "Cxic84jcixM=\n");

    /* renamed from: ᔹ */
    public static final String f30703 = StringFog.decrypt("3YnGCDkpJSz6n+cKOA==\n", "n+ioZlxbc0U=\n");

    /* renamed from: ᔲ */
    public static final String f30702 = StringFog.decrypt("NIDbjhgF014u3NKOHg7IXD6M09NDCdtEOYrE00Md008gwfTBAwXfWAGG09c=\n", "V++2oG1ruio=\n");

    /* renamed from: ᔱ */
    public static final String f30701 = StringFog.decrypt("ykotMW3UvCbtXAA+a86P\n", "iCtDXwim6k8=\n");

    /* renamed from: ᓮ */
    public static final String f30700 = StringFog.decrypt("k1ginwGY25u0YymEOYjqjr9jKYQ=\n", "2g1M9nXhmfo=\n");

    /* renamed from: ᐱ */
    public static final String f30699 = StringFog.decrypt("awFmp0NICQFMF0GFT0krDUcFeg==\n", "KWAIySY6X2g=\n");

    /* renamed from: Ꮭ */
    public static final String f30698 = StringFog.decrypt("5d40z/1EDqrCyBbI60I9rcLN\n", "p79aoZg2WMM=\n");

    /* renamed from: Ꮧ */
    public static final String f30697 = StringFog.decrypt("Q7+nhzI29xBgpJyOIwPsEHKOopgxOeQM\n", "BcrL60FVhXU=\n");

    /* renamed from: პ */
    public static final String f30696 = StringFog.decrypt("oyjW7toxY3S5dN/uzjt5LqEjy6zOJm9y7gHOrMMMaXKlItWXyj1caaUw/6ncL2ZhuQ==\n", "wEe7wK9fCgA=\n");

    /* renamed from: ე */
    public static final String f30695 = StringFog.decrypt("M+h25QWupXc=\n", "cow5h2/LxgM=\n");

    /* renamed from: ງ */
    public static final String f30694 = StringFog.decrypt("VYBi98rNh4dhgmr2xtaGpHq5Y+fzzYa2VYpW6cTdhrM=\n", "FO4GhaWk48E=\n");

    /* renamed from: อ */
    public static final String f30693 = StringFog.decrypt("+eB5WPnP/vvg4XFIz/7u4cPgYw==\n", "rI4QLICOmog=\n");

    /* renamed from: ม */
    public static final String f30692 = StringFog.decrypt("v9YYqKHEGNeo2QK5l/UIzYXWAg==\n", "6rhx3NiFfKQ=\n");

    /* renamed from: น */
    public static final String f30691 = StringFog.decrypt("jtJfgw91Lkw=\n", "z7YZ7H0YTzg=\n");

    /* renamed from: ต */
    public static final String f30690 = StringFog.decrypt("iI6YHqPx/WCkkpQJuezIYQ==\n", "y+Lxe82FrRI=\n");

    /* renamed from: ฑ */
    public static final String f30689 = StringFog.decrypt("qBpe64r2XbeFEHr6gfda\n", "7HM/jOSZLsM=\n");

    /* renamed from: ঢ় */
    public static final String f30688 = StringFog.decrypt("pIfTuW73hb+egdW/bcKtqJm307Vo\n", "7dK90BqOxNs=\n");

    /* renamed from: ষ */
    public static final String f30687 = StringFog.decrypt("Qy25D3ZDtdJQPaMpckqTxA==\n", "JEjNQAYz2qA=\n");

    /* renamed from: ঘ */
    public static final String f30686 = StringFog.decrypt("JgO0DoCVDIcsA64qpZApkC4LgTqjlgWHIhI=\n", "QWbAXuz0b+I=\n");

    /* renamed from: খ */
    public static final String f30685 = StringFog.decrypt("q0soTgRJYAq8WjVtBVs=\n", "zC5cAmsoBEU=\n");

    /* renamed from: এ */
    public static final String f30684 = StringFog.decrypt("8Yk8n2wMjA==\n", "luxI2w147TY=\n");

    /* renamed from: ऱ */
    public static final String f30683 = StringFog.decrypt("lwZ2stz5j+uUJXCa0NeGy5UNdqXP+5rHghdrkM4=\n", "8GMC9b2U6qI=\n");

    /* renamed from: ܟ */
    public static final String f30682 = StringFog.decrypt("F7P5kHKbSLQds+O0V55tox+7yal/nUW+A6Lko1uMTr8E\n", "cNaNwB76K9E=\n");

    /* renamed from: ܘ */
    public static final String f30681 = StringFog.decrypt("udWmsCgH9yi55LOELw==\n", "3rDS41x1nkY=\n");

    /* renamed from: ے */
    public static final String f30680 = StringFog.decrypt("VkHKJgh4w61YStkmFXLFqA==\n", "MSS+cnoZoMY=\n");

    public C3822Y(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        String version = UnityAds.getVersion();
        if (version != null) {
            return version.split(StringFog.decrypt("bw==\n", "QokX6OyA8A8=\n"))[0];
        }
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(f30744, new C3795K(this));
        hashMap.put(f30743, new C3801N(this));
        hashMap.put(f30742, new C3803O(this));
        hashMap.put(f30741, new C3805P(this));
        hashMap.put(f30740, new C3807Q(this));
        hashMap.put(f30739, new C3810S(this));
        hashMap.put(f30737, new C3812T(this));
        hashMap.put(f30738, new C3814U(this));
        hashMap.put(f30736, new C3816V(this));
        hashMap.put(f30735, new C3770A(this));
        hashMap.put(f30734, new C3773B(this));
        hashMap.put(f30733, new C3776C(this));
        hashMap.put(f30732, new C3779D(this));
        hashMap.put(f30687, new C3782E(this));
        hashMap.put(f30686, new C3785F(this));
        hashMap.put(f30685, new C3787G(this));
        hashMap.put(f30684, new C3789H(this));
        hashMap.put(f30683, new C3791I(this));
        hashMap.put(f30682, new C3793J(this));
        hashMap.put(f30681, new C3797L(this));
        hashMap.put(f30680, new C3799M(this));
        return hashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -2043984616:
                if (str.equals(f30708)) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case -2015334886:
                if (str.equals(f30691)) {
                    c = '(';
                    break;
                }
                c = 65535;
                break;
            case -1797664962:
                if (str.equals(f30724)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1769924254:
                if (str.equals(f30695)) {
                    c = '$';
                    break;
                }
                c = 65535;
                break;
            case -1719935914:
                if (str.equals(f30703)) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case -1673897431:
                if (str.equals(f30707)) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case -1673719574:
                if (str.equals(f30706)) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case -1627944928:
                if (str.equals(f30712)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case -1543737546:
                if (str.equals(f30731)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1347165098:
                if (str.equals(f30727)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1258512514:
                if (str.equals(f30690)) {
                    c = ')';
                    break;
                }
                c = 65535;
                break;
            case -1251710408:
                if (str.equals(f30702)) {
                    c = '!';
                    break;
                }
                c = 65535;
                break;
            case -858834302:
                if (str.equals(f30716)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case -800280637:
                if (str.equals(f30711)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case -618035586:
                if (str.equals(f30720)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -598903877:
                if (str.equals(f30723)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -553681069:
                if (str.equals(f30694)) {
                    c = '%';
                    break;
                }
                c = 65535;
                break;
            case -327500225:
                if (str.equals(f30725)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -324825325:
                if (str.equals(f30689)) {
                    c = '*';
                    break;
                }
                c = 65535;
                break;
            case -324012869:
                if (str.equals(f30721)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -262912338:
                if (str.equals(f30713)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case -249507173:
                if (str.equals(f30696)) {
                    c = '#';
                    break;
                }
                c = 65535;
                break;
            case -133620343:
                if (str.equals(f30722)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -30759555:
                if (str.equals(f30730)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 29694293:
                if (str.equals(f30688)) {
                    c = '+';
                    break;
                }
                c = 65535;
                break;
            case 67119908:
                if (str.equals(f30697)) {
                    c = '\"';
                    break;
                }
                c = 65535;
                break;
            case 252148886:
                if (str.equals(f30719)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 539301490:
                if (str.equals(f30692)) {
                    c = '\'';
                    break;
                }
                c = 65535;
                break;
            case 626721475:
                if (str.equals(f30728)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 692588017:
                if (str.equals(f30701)) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case 819533772:
                if (str.equals(f30700)) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case 961427118:
                if (str.equals(f30714)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 961754217:
                if (str.equals(f30715)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 961844241:
                if (str.equals(f30705)) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case 1067215379:
                if (str.equals(f30704)) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case 1246120607:
                if (str.equals(f30726)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1326268204:
                if (str.equals(f30699)) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case 1374920114:
                if (str.equals(f30717)) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 1407526303:
                if (str.equals(f30710)) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 1646468069:
                if (str.equals(f30698)) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case 1658279126:
                if (str.equals(f30729)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1982491468:
                if (str.equals(f30718)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 2020034237:
                if (str.equals(f30693)) {
                    c = '&';
                    break;
                }
                c = 65535;
                break;
            case 2068667541:
                if (str.equals(f30709)) {
                    c = 22;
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
                return UnityAds.class;
            case 1:
                return IUnityAdsListener.class;
            case 2:
                return IUnityAdsExtendedListener.class;
            case 3:
                return WebViewApp.class;
            case 4:
                return C3818W.class;
            case 5:
                return WebRequestEvent.class;
            case 6:
                return WebViewEventCategory.class;
            case 7:
                return UnityMonetization.class;
            case '\b':
                return ShowAdListenerAdapter.class;
            case '\t':
                return CustomEvent.class;
            case '\n':
                return WebView.class;
            case 11:
                return WebRequest.class;
            case '\f':
                return AdUnitActivity.class;
            case '\r':
                return Banner.class;
            case 14:
                return UnityBanners.class;
            case 15:
                return UnityBannerSize.class;
            case 16:
                return BannerShow.class;
            case 17:
                return BannerHide.class;
            case 18:
                return BannerEvent.class;
            case 19:
                return BannerListener.class;
            case 20:
                return BannersModuleConfiguration.class;
            case 21:
                return BannerProperties.class;
            case 22:
                return BannerPosition.class;
            case 23:
                return BannerWebPlayerContainer.class;
            case 24:
                return BannerErrorCode.class;
            case 25:
                return BannerErrorInfo.class;
            case 26:
            case 27:
                return BannerView.class;
            case 28:
                return BannerViewCache.class;
            case 29:
                return IUnityBannerListener.class;
            case 30:
                return BannerView.IListener.class;
            case 31:
                return BannerView.Listener.class;
            case ' ':
            case '!':
                return com.unity3d.services.banners.view.BannerView.class;
            case '\"':
            case '#':
                return FullScreenWebViewDisplay.class;
            case '$':
                return AdObject.class;
            case '%':
                return AndroidFullscreenWebViewAdPlayer.class;
            case '&':
                return UnityAdsLoadOptions.class;
            case '\'':
                return UnityAdsBaseOptions.class;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                return AdFormat.class;
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                return ClientProperties.class;
            case '*':
                return C7740nT.class;
            case '+':
                return IUnityAdsShowListener.class;
            default:
                return null;
        }
    }
}
