package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.C3597R5;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.mbridge.msdk.newreward.player.BaseActivity;
import com.mbridge.msdk.newreward.player.MBRewardVideoActivity;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.MIntegralSDK;
import com.mintegral.msdk.activity.DomainMTGCommonActivity;
import com.mintegral.msdk.activity.MTGCommonActivity;
import com.mintegral.msdk.appwall.BottomRefreshListView;
import com.mintegral.msdk.appwall.MintegralAdActivity;
import com.mintegral.msdk.appwall.ShuffleFragment;
import com.mintegral.msdk.appwall.TabListFragment;
import com.mintegral.msdk.appwall.WallFragment;
import com.mintegral.msdk.appwall.report.eventcache.ImpressionCampaignExModel;
import com.mintegral.msdk.appwall.service.WallService;
import com.mintegral.msdk.appwall.view.WallViewPager;
import com.mintegral.msdk.appwall.viewpager.indicater.TabPageIndicator;
import com.mintegral.msdk.appwallex.TabListView;
import com.mintegral.msdk.appwallex.WallView;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mintegral.msdk.base.fragment.BaseFragment;
import com.mintegral.msdk.base.webview.BrowserView;
import com.mintegral.msdk.base.webview.WebViewFragment;
import com.mintegral.msdk.click.AppReceiver;
import com.mintegral.msdk.click.CommonJumpLoader;
import com.mintegral.msdk.interstitial.jscommon.interstitial;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.mintegral.msdk.interstitialvideo.out.InterstitialVideoListener;
import com.mintegral.msdk.interstitialvideo.out.MTGBidInterstitialVideoHandler;
import com.mintegral.msdk.interstitialvideo.out.MTGInterstitialVideoHandler;
import com.mintegral.msdk.mtgbanner.view.MTGBannerWebView;
import com.mintegral.msdk.mtgbid.out.BidManager;
import com.mintegral.msdk.mtgbid.out.BidResponsed;
import com.mintegral.msdk.mtgjscommon.authority.activity.MTGAuthorityActivity;
import com.mintegral.msdk.mtgjscommon.base.BaseWebView;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.out.AppWallTrackingListener;
import com.mintegral.msdk.out.BannerAdListener;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.IDownloadListener;
import com.mintegral.msdk.out.InterstitialListener;
import com.mintegral.msdk.out.LoadingActivity;
import com.mintegral.msdk.out.MIntegralSDKFactory;
import com.mintegral.msdk.out.MTGBannerView;
import com.mintegral.msdk.out.MTGBidRewardVideoHandler;
import com.mintegral.msdk.out.MTGConfiguration;
import com.mintegral.msdk.out.MTGInterstitialHandler;
import com.mintegral.msdk.out.MTGOfferWallHandler;
import com.mintegral.msdk.out.MTGRewardVideoHandler;
import com.mintegral.msdk.out.MtgBidCommonHandler;
import com.mintegral.msdk.out.MtgWallHandler;
import com.mintegral.msdk.out.NativeListener;
import com.mintegral.msdk.out.OnMTGMediaViewListener;
import com.mintegral.msdk.out.RewardVideoListener;
import com.mintegral.msdk.reward.player.MTGRewardVideoActivity;
import com.mintegral.msdk.rover.RoverCampaignUnit;
import com.mintegral.msdk.shell.MTGActivity;
import com.mintegral.msdk.video.js.activity.AbstractActivity;
import com.mintegral.msdk.video.js.activity.AbstractJSActivity;
import com.mintegral.msdk.video.js.activity.VideoWebViewActivity;
import com.mintegral.msdk.video.module.MintegralBaseView;
import com.mintegral.msdk.video.module.MintegralClickCTAView;
import com.mintegral.msdk.video.module.MintegralClickMiniCardView;
import com.mintegral.msdk.video.module.MintegralContainerView;
import com.mintegral.msdk.video.module.MintegralH5EndCardView;
import com.mintegral.msdk.video.module.MintegralLandingPageView;
import com.mintegral.msdk.video.module.MintegralNativeEndCardView;
import com.mintegral.msdk.video.module.MintegralPlayableView;
import com.mintegral.msdk.video.module.MintegralVastEndCardView;
import com.mintegral.msdk.video.module.MintegralVideoView;
import com.mintegral.msdk.videocommon.dialog.MTGAlertDialog;
import com.mintegral.msdk.videocommon.listener.InterVideoOutListener;
import com.mintegral.msdk.widget.MTGImageView;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5609l;
import java.util.HashMap;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᓵ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4409 extends AbstractC4885 {

    /* renamed from: סּ */
    public static final String f32799 = StringFog.decrypt("04NY6VzM/uLdgULvRQ==\n", "tOYsqj2hjoM=\n");

    /* renamed from: טּ */
    public static final String f32798 = StringFog.decrypt("uzVlpUxULEA=\n", "3FAR5CgiZSQ=\n");

    /* renamed from: ﬤ */
    public static final String f32797 = StringFog.decrypt("Bz7cSyeRwNgtH+lpPJbJ3w==\n", "SmqbCEj/prE=\n");

    /* renamed from: 爫 */
    public static final String f32796 = StringFog.decrypt("E2aKaJD3ZNY6ZKRekO9Exypbu1OB+Q==\n", "XjLNOvWABaQ=\n");

    /* renamed from: 乁 */
    public static final String f32795 = StringFog.decrypt("glEmkht6L/CmcRg=\n", "zwVh03gORoY=\n");

    /* renamed from: 丫 */
    public static final String f32794 = StringFog.decrypt("S/tH0DmnYpFo7mPnP7xmin8=\n", "Bq8Ak1bKD/4=\n");

    /* renamed from: ヶ */
    public static final String f32793 = StringFog.decrypt("JDNiFetwI48bDlEt32c/iR8OUS0=\n", "aWclVJ4ES+A=\n");

    /* renamed from: ヮ */
    public static final String f32792 = StringFog.decrypt("3m87MbYeWaXgTxUMsQtQn/JVGBS9GA==\n", "kzt8eNhqPNc=\n");

    /* renamed from: リ */
    public static final String f32791 = StringFog.decrypt("q0VD689Zw/eVZW3WyEzK0491Yc3pTMjhinR2\n", "5hEEoqEtpoU=\n");

    /* renamed from: ト */
    public static final String f32790 = StringFog.decrypt("HHum5ltwvQA1eYjQW2iUEz9LjdFM\n", "US/htD4H3HI=\n");

    /* renamed from: ゥ */
    public static final String f32789 = StringFog.decrypt("atO8yhFDlO9T4on7DE6p6EbrreEcQrLJRumf5B1V\n", "J4f7iHgn3YE=\n");

    /* renamed from: へ */
    public static final String f32788 = StringFog.decrypt("UoX5qdsWfC1osMyP5BtKLXCZ34XWHks6\n", "H9G+67JyLkg=\n");

    /* renamed from: っ */
    public static final String f32787 = StringFog.decrypt("saeJLo1yuiKOpacJmw==\n", "/PPObOwc1Ec=\n");

    /* renamed from: く */
    public static final String f32786 = StringFog.decrypt("irSsQ/Z3qruMvLMM9zCpvI2w7wLuauqCvZyDDPVwob2/sqQa\n", "6dvBbZsexM8=\n");

    /* renamed from: Ↄ */
    public static final String f32785 = StringFog.decrypt("XwUW9H7s3a9gBjTUSevWvQ==\n", "ElFRth+Cs8o=\n");

    /* renamed from: Ⅽ */
    public static final String f32784 = StringFog.decrypt("H8rHZqC16o4ZwtgpofLpiRjOhCW5u+abEsvPOuOq7Z8Li+ccip7llBLA2B+ovtKTGdI=\n", "fKWqSM3chPo=\n");

    /* renamed from: K */
    public static final String f32783 = StringFog.decrypt("qbWSEzhD8wKTsZAL\n", "/tT+f34xkmU=\n");

    /* renamed from: Ύ */
    public static final String f32782 = StringFog.decrypt("kl5xVh/361eUVm4ZHrDoUJVaMhkC7vJCnV0yLxPy6WWDUHsVF/Dx\n", "8TEceHKehSM=\n");

    /* renamed from: Ὺ */
    public static final String f32781 = StringFog.decrypt("mLYbU2XJ4qmrpwhvbcvpsbC1H2FqwPw=\n", "2cZrBASljv0=\n");

    /* renamed from: Ῡ */
    public static final String f32780 = StringFog.decrypt("2lYE6KR5nCf8VgHJqGSc\n", "jjdmpM0K6GE=\n");

    /* renamed from: Ῠ */
    public static final String f32779 = StringFog.decrypt("Kq1nUjE5MVwLpHVZMjsg\n", "ecUSNFdVVBo=\n");

    /* renamed from: Ὑ */
    public static final String f32778 = StringFog.decrypt("K72qgeSvcgYPoLuG445JEB2Et5D8\n", "adLe9YvCIGM=\n");

    /* renamed from: Ṿ */
    public static final String f32777 = StringFog.decrypt("XYz1ykEbUCpnif75QQhaEQ==\n", "Ce2XmiB8NWM=\n");

    /* renamed from: Ḽ */
    public static final String f32776 = StringFog.decrypt("wZtLIMSWi0HGm0Ap4A==\n", "lvonTJL/7jY=\n");

    /* renamed from: Ḹ */
    public static final String f32775 = StringFog.decrypt("cVCoehTwAv93WLc1FbcB+HZU6zUJ6RvqflPrIhD8G6VFXqk4L/AJ/EJeojEL\n", "Ej/FVHmZbIs=\n");

    /* renamed from: Ḟ */
    public static final String f32774 = StringFog.decrypt("AdSF3TiYj34/1ow=\n", "VrXpsWv9/Qg=\n");

    /* renamed from: ᵆ */
    public static final String f32773 = StringFog.decrypt("YjZkKoyaxlZENVc5hJnUVkw1USCkhtFaRw==\n", "K1sUWOnptT8=\n");

    /* renamed from: ᘥ */
    public static final String f32772 = StringFog.decrypt("mAzUlELUTjilCME=\n", "zG222CunOm4=\n");

    /* renamed from: ᗀ */
    public static final String f32771 = StringFog.decrypt("BBTzhLKMR24=\n", "U3Wf6OTlIhk=\n");

    /* renamed from: ᖺ */
    public static final String f32770 = StringFog.decrypt("7jaNODfFzsLoPpJ3NoLNxekyzncq3NfX4TWFbnT7wdrhD4lzLQ==\n", "jVngFlqsoLY=\n");

    /* renamed from: ᖸ */
    public static final String f32769 = StringFog.decrypt("PZd5/RrmYnw7n2ayG6FhezqTOrEW/GkmKZ12pR7qeyYcinukBOp+XjedYw==\n", "XvgU03ePDAg=\n");

    /* renamed from: ᖭ */
    public static final String f32768 = StringFog.decrypt("hFqIPTuqiM+fZ6oD\n", "yQ7PdFbL76o=\n");

    /* renamed from: ᖫ */
    public static final String f32767 = StringFog.decrypt("8FVIi/D1Q132XVfE8bJAWvdRC9L0+EpM5xRo8drVQEj0X3PM+Os=\n", "kzolpZ2cLSk=\n");

    /* renamed from: ᖩ */
    public static final String f32766 = StringFog.decrypt("lIBw6INUrQq2jm/qn0KiDrI=\n", "xu8GjfEXzGc=\n");

    /* renamed from: ᖅ */
    public static final String f32765 = StringFog.decrypt("P0g9aJ+vz3QTUj5Tm7E=\n", "cjxaP/7Dozw=\n");

    /* renamed from: ᕆ */
    public static final String f32764 = StringFog.decrypt("d9VqXy/+QSNt4EF8AflKNVbkXw==\n", "OoEtEEmYJFE=\n");

    /* renamed from: ᕄ */
    public static final String f32763 = StringFog.decrypt("L3k7APd0v54PYDMs1nGSlQ5oLg==\n", "Yg1cQp4Q/PE=\n");

    /* renamed from: ᕃ */
    public static final String f32762 = StringFog.decrypt("+EHg0uQXEMffWg==\n", "uiiEn4V5caA=\n");

    /* renamed from: ᕂ */
    public static final String f32761 = StringFog.decrypt("ZtDP3e85AcNKys7r\n", "JLmrj4pKcaw=\n");

    /* renamed from: ᔽ */
    public static final String f32760 = StringFog.decrypt("YUwG1dowgvhnRBma23eB/2ZIRZbDPob/YUwGltg3wu5jUA7V9Tif6VVGCa3ePJs=\n", "AiNr+7dZ7Iw=\n");

    /* renamed from: ᔺ */
    public static final String f32759 = StringFog.decrypt("hlDP5LFEvGuAWNCrsAO/bIFUjKeoSrhshlDPp7ND/GiMUca8vUO3MbJWzK6KTLx6slrAnLVIpQ==\n", "5T+iytwt0h8=\n");

    /* renamed from: ᔹ */
    public static final String f32758 = StringFog.decrypt("LrPqYRRenUknjsxMF1w=\n", "Y+etIHg77z0=\n");

    /* renamed from: ᔲ */
    public static final String f32757 = StringFog.decrypt("qpjFqUMqCZ6skNrmQm0Kma2chvFHJwKFqpjF6kEtSY6glsToSW0qvo62xOJcNyODqJvH4A==\n", "yfeohy5DZ+o=\n");

    /* renamed from: ᔱ */
    public static final String f32756 = StringFog.decrypt("AreYrp26hfkEv4fhnP2G/gWz2/aZt47iT7Wa5IW/jqMssZv0lbSZ7A2OnOSVvL3kBK8=\n", "Ydj1gPDT640=\n");

    /* renamed from: ᓮ */
    public static final String f32755 = StringFog.decrypt("jlhWKNHFgniIUEln0IKBf4lcFXDVyIljw1pUYsnAiSKgXlVy2cuebYFhWnXI6YJorlZJYurFiXs=\n", "7Tc7Brys7Aw=\n");

    /* renamed from: ᐱ */
    public static final String f32754 = StringFog.decrypt("jzOLkDji7h6JO5TfOaXtGYg3yMg87+UFwjGJ2iDn5UShNYjKMOzyC4ASh8o8/eUvgjil3yfv1gOJ\nKw==\n", "7FzmvlWLgGo=\n");

    /* renamed from: Ꮭ */
    public static final String f32753 = StringFog.decrypt("18Bn5Z3mD1HRyHiqnKEMVtDEJL2Z6wRKmsJlr4XjBAv5xmS/legTRNjsZqKT5CJx9fljroc=\n", "tK8Ky/CPYSU=\n");

    /* renamed from: Ꮧ */
    public static final String f32752 = StringFog.decrypt("Dt/46mis/3oI1+elaev8fQnbu7JsofRhQ936oHCp9CAg2fuwYKLjbwHy9Ldgk/hrGg==\n", "bbCVxAXFkQ4=\n");

    /* renamed from: პ */
    public static final String f32751 = StringFog.decrypt("341IwMdOe/LZhVePxgl49diJC5jDQ3Dpko9Kit9LcKjxi0uaz0Bn59ChSYfJTFjv0otmj9hDQ+/Z\nlQ==\n", "vOIl7qonFYY=\n");

    /* renamed from: ე */
    public static final String f32750 = StringFog.decrypt("Tr2m+sj+1VNItbm1ybnWVEm55aLM895IA7+ksND73glgu6WgwPDJRkGRpLrR9tJJSKCdvcDg\n", "LdLL1KWXuyc=\n");

    /* renamed from: ງ */
    public static final String f32749 = StringFog.decrypt("y4BIqd83FB/NiFfm3nAXGMyEC/HbOh8EhoJK48cyH0Xlhkvz1zkICsSnEMLcOjkK2otz7tcp\n", "qO8lh7Jeems=\n");

    /* renamed from: อ */
    public static final String f32748 = StringFog.decrypt("SUl3JUKPtpdPQWhqQ8i1kE5NNH1Ggr2MBEt1b1qKvc1nT3R/SoGqgkZqe2VLj7aEekd9bnmPvZQ=\n", "KiYaCy/m2OM=\n");

    /* renamed from: ม */
    public static final String f32747 = StringFog.decrypt("ad2TLUbHZMhv1YxiR4Bnz27Z0HVCym/TJN+RZ17Cb5JH25B3Tsl43WbikmJSz2jQb+SXZlw=\n", "CrL+AyuuCrw=\n");

    /* renamed from: น */
    public static final String f32746 = StringFog.decrypt("RLr7hQlZIhliteC4K2MLFHig078rZg==\n", "C9S20U4UR30=\n");

    /* renamed from: ต */
    public static final String f32745 = StringFog.decrypt("JK5cXgLzhTUngl5SBvKmIAO1WEkC6bE=\n", "YMExP2udyGE=\n");

    /* renamed from: ฑ */
    public static final String f32744 = StringFog.decrypt("YZE9gbUZL7dnmSLOtF4ssGaVfs67BCi1a4opgZwfLKJrkB37nzMurm+RPu67BCi1a4op\n", "Av5Qr9hwQcM=\n");

    /* renamed from: ঢ় */
    public static final String f32743 = StringFog.decrypt("2jupOAGp7wvBEJ84GYn+G/4PkikP\n", "l3n7XXbInW8=\n");

    /* renamed from: ষ */
    public static final String f32742 = StringFog.decrypt("2VfSeEEtVGDeX9p4QTxCYpRW2iFeKlFoyFyRJkAuX2zIFvIUfipRaMhc6T9IKklI2UzWIEU7Xw==\n", "uji/VixPJgk=\n");

    /* renamed from: ঘ */
    public static final String f32741 = StringFog.decrypt("nSvKtrrrvRSpI82q\n", "30q50/uIyX0=\n");

    /* renamed from: খ */
    public static final String f32740 = StringFog.decrypt("8lUbX3Hksw31XRNfcfWlD79UEwZu47YF415YAXDnuAHjFDQQb+OAB+VTABho/w==\n", "kTp2cRyGwWQ=\n");

    public C4409(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(StringFog.decrypt("5O451tu3PaPk+Sz34Z0C\n", "g4tNm7LZScY=\n"), new C4575(this));
        hashMap.put(f32799, new C4553(this));
        hashMap.put(StringFog.decrypt("uTnzgC4IzXS5OcmxIg4=\n", "3lyH0E9rphU=\n"), new C4544(this));
        hashMap.put(StringFog.decrypt("YZSlQLCGLldTg70=\n", "BvHRA9zvTTw=\n"), new C4530(this));
        hashMap.put(StringFog.decrypt("+QXl/yVS1djnEPQ=\n", "nmCRs0w8vow=\n"), new C4508(this));
        hashMap.put(StringFog.decrypt("A2bLdjwY5y0xcdM=\n", "ZAO/P1F5gEg=\n"), new C4503(this));
        hashMap.put(StringFog.decrypt("KujaOLNkBRM/4Q==\n", "TY2ucdALa0Y=\n"), new C4497(this));
        hashMap.put(StringFog.decrypt("eCcYqP7Ntw==\n", "H0Js6ZqE0+g=\n"), new C4458(this));
        hashMap.put(f32798, new C4447(this));
        hashMap.put(StringFog.decrypt("u7ffZ98GQ4a5hMJN2x1+gr2xwEDQFXmErrvFTg==\n", "3NKrKb5yKvA=\n"), new C4627(this));
        hashMap.put(StringFog.decrypt("5s7ztdN+hTXn/e6SxVGPHPzY85LcdZk=\n", "lauH97IQ61A=\n"), new C4626(this));
        hashMap.put(StringFog.decrypt("ZX9xALL17EJn\n", "AhoFQdahlTI=\n"), new C4582(this));
        return hashMap;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final String mo20467() {
        C4220 c4220 = C4432.m20778().f32839;
        String decrypt = StringFog.decrypt("CmR1qnWoZjRAZXXgYagsQgpk\n", "JE4pzl70SGg=\n");
        c4220.getClass();
        return C4220.m20700((Object) null, MTGConfiguration.class, decrypt);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -2128525576:
                if (str.equals(f32772)) {
                    c = '(';
                    break;
                }
                c = 65535;
                break;
            case -2127096804:
                if (str.equals(f32782)) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case -2107186802:
                if (str.equals(StringFog.decrypt("RTv9TCQ7g6FHM/pRNzCntw==\n", "C1qJJVJewsU=\n"))) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case -2088438133:
                if (str.equals(f32751)) {
                    c = 'P';
                    break;
                }
                c = 65535;
                break;
            case -2083223016:
                if (str.equals(f32789)) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case -2030516682:
                if (str.equals(f32753)) {
                    c = 'L';
                    break;
                }
                c = 65535;
                break;
            case -1980005015:
                if (str.equals(StringFog.decrypt("s6mSkK/BnAeWrZero8qf\n", "5Mzwxsak60E=\n"))) {
                    c = IOUtils.DIR_SEPARATOR_UNIX;
                    break;
                }
                c = 65535;
                break;
            case -1978654101:
                if (str.equals(f32767)) {
                    c = '3';
                    break;
                }
                c = 65535;
                break;
            case -1969670564:
                if (str.equals(f32747)) {
                    c = 'X';
                    break;
                }
                c = 65535;
                break;
            case -1940754118:
                if (str.equals(StringFog.decrypt("j3atnhxkUA6ER5+JGmxFE7pt\n", "zhTe6m4FM3o=\n"))) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1919192581:
                if (str.equals(StringFog.decrypt("Ql3LK23hw5R8feUWavTKp2x95RRq4d8=\n", "DwmMYgOVpuY=\n"))) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -1876403509:
                if (str.equals(f32777)) {
                    c = '#';
                    break;
                }
                c = 65535;
                break;
            case -1874906197:
                if (str.equals(StringFog.decrypt("NqcV9ouIJegXmBrxmqo57TivCea4hjL+\n", "e857gu7vV4k=\n"))) {
                    c = 'G';
                    break;
                }
                c = 65535;
                break;
            case -1812546352:
                if (str.equals(f32754)) {
                    c = 'J';
                    break;
                }
                c = 65535;
                break;
            case -1766796574:
                if (str.equals(StringFog.decrypt("MV2UcMgpAOkeX4tw0CsY8gxIhXfbPg==\n", "fzzgGb5MVJs=\n"))) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case -1702626105:
                if (str.equals(StringFog.decrypt("cR1UB8l8dFhQIlMXyXRQUFkD\n", "PHQ6c6wbBjk=\n"))) {
                    c = 'E';
                    break;
                }
                c = 65535;
                break;
            case -1674303146:
                if (str.equals(f32797)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1656370481:
                if (str.equals(StringFog.decrypt("kqNEn0DI9eWSr0itf8zs\n", "xcoq+xapm4A=\n"))) {
                    c = 'A';
                    break;
                }
                c = 65535;
                break;
            case -1537112313:
                if (str.equals(StringFog.decrypt("xZrM5hzQsJP4l/3pE9mwn/Slwu0K\n", "lvOriH285/o=\n"))) {
                    c = '^';
                    break;
                }
                c = 65535;
                break;
            case -1522474666:
                if (str.equals(f32745)) {
                    c = '`';
                    break;
                }
                c = 65535;
                break;
            case -1507367077:
                if (str.equals(f32788)) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case -1458291270:
                if (str.equals(f32794)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1325137233:
                if (str.equals(f32795)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1265212384:
                if (str.equals(StringFog.decrypt("tArWbxypJruUBuZkH5MNv5A=\n", "52OxAX3FZNo=\n"))) {
                    c = IOUtils.DIR_SEPARATOR_WINDOWS;
                    break;
                }
                c = 65535;
                break;
            case -1077685820:
                if (str.equals(f32764)) {
                    c = '8';
                    break;
                }
                c = 65535;
                break;
            case -1061727315:
                if (str.equals(f32785)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case -1058625022:
                if (str.equals(StringFog.decrypt("F+6xehOks4o386R1Eby4uwXkon0EoYaR\n", "RIfWFHLI8ug=\n"))) {
                    c = '[';
                    break;
                }
                c = 65535;
                break;
            case -931831919:
                if (str.equals(f32787)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case -920590771:
                if (str.equals(StringFog.decrypt("INJito2tXZkB+GOsnKtGlgjJWquNvQ==\n", "bbsMwujKL/g=\n"))) {
                    c = 'Q';
                    break;
                }
                c = 65535;
                break;
            case -894298414:
                if (str.equals(StringFog.decrypt("lQBIFFZqgcS0JUcOV2SdwogIQQVlZJbS\n", "2GkmYDMN86U=\n"))) {
                    c = 'U';
                    break;
                }
                c = 65535;
                break;
            case -811615267:
                if (str.equals(f32750)) {
                    c = 'R';
                    break;
                }
                c = 65535;
                break;
            case -667901878:
                if (str.equals(StringFog.decrypt("1bQJHiI0Aa30lVIvKTcwreq5MQMiJA==\n", "mN1nakdTc8w=\n"))) {
                    c = 'S';
                    break;
                }
                c = 65535;
                break;
            case -558926374:
                if (str.equals(f32749)) {
                    c = 'T';
                    break;
                }
                c = 65535;
                break;
            case -495785498:
                if (str.equals(f32743)) {
                    c = 'b';
                    break;
                }
                c = 65535;
                break;
            case -464794090:
                if (str.equals(f32781)) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case -461263347:
                if (str.equals(f32775)) {
                    c = '%';
                    break;
                }
                c = 65535;
                break;
            case -396369642:
                if (str.equals(f32744)) {
                    c = 'a';
                    break;
                }
                c = 65535;
                break;
            case -249445036:
                if (str.equals(f32776)) {
                    c = '$';
                    break;
                }
                c = 65535;
                break;
            case -228661957:
                if (str.equals(f32755)) {
                    c = 'H';
                    break;
                }
                c = 65535;
                break;
            case -201859056:
                if (str.equals(f32762)) {
                    c = C3597R5.f29677U;
                    break;
                }
                c = 65535;
                break;
            case -156796625:
                if (str.equals(StringFog.decrypt("J+fzCcfy+pYGzPwOx8Phkh0=\n", "ao6dfaKViPc=\n"))) {
                    c = 'M';
                    break;
                }
                c = 65535;
                break;
            case -126256187:
                if (str.equals(StringFog.decrypt("3obYzUvxo8nzjt7JUfiizeU=\n", "l8K3uiWdzKg=\n"))) {
                    c = ';';
                    break;
                }
                c = 65535;
                break;
            case -121577375:
                if (str.equals(StringFog.decrypt("liYIt4YgD9y3PCKI\n", "229mw+NHfb0=\n"))) {
                    c = '4';
                    break;
                }
                c = 65535;
                break;
            case -75274960:
                if (str.equals(StringFog.decrypt("hpw5Gx5Sjbo=\n", "xf1Ua3876tQ=\n"))) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -33766813:
                if (str.equals(StringFog.decrypt("sXqHRpW8056MfZJPsabDkpdYmlCTqsmSig==\n", "+BTzI+fPp/c=\n"))) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 148631506:
                if (str.equals(f32793)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 154057692:
                if (str.equals(StringFog.decrypt("ZCs98LxWyshFITzqqkXZx1o=\n", "KWJThNkxuKk=\n"))) {
                    c = '5';
                    break;
                }
                c = 65535;
                break;
            case 329817920:
                if (str.equals(StringFog.decrypt("4XaLRQDi79/XdpNoG/XN0912jg==\n", "sxP8JHKGubY=\n"))) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 336960212:
                if (str.equals(StringFog.decrypt("yo5x7jR4OlPcgXXq\n", "ie8cnlURXT0=\n"))) {
                    c = '+';
                    break;
                }
                c = 65535;
                break;
            case 388542383:
                if (str.equals(f32771)) {
                    c = ')';
                    break;
                }
                c = 65535;
                break;
            case 522506349:
                if (str.equals(StringFog.decrypt("FAP1hWoxsHkUA/SXRAWhcjQD5Zk=\n", "QmqR4AVm1Rs=\n"))) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 604727084:
                if (str.equals(StringFog.decrypt("IhRvVv+PKjQ/E3pf\n", "S3obM438Xl0=\n"))) {
                    c = '<';
                    break;
                }
                c = 65535;
                break;
            case 675209731:
                if (str.equals(StringFog.decrypt("ONrXGd39kaI+ww==\n", "e7u6abyU9sw=\n"))) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 713779451:
                if (str.equals(StringFog.decrypt("r1GNnlPvEHmOe4+DVeMvcYxRoItE7DRxh08=\n", "4jjj6jaIYhg=\n"))) {
                    c = 'O';
                    break;
                }
                c = 65535;
                break;
            case 745946635:
                if (str.equals(StringFog.decrypt("unIVMlYhz8yHZwQ1RTY=\n", "9BNhWyBEg6U=\n"))) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case 751945826:
                if (str.equals(f32748)) {
                    c = 'V';
                    break;
                }
                c = 65535;
                break;
            case 787683072:
                if (str.equals(f32768)) {
                    c = '2';
                    break;
                }
                c = 65535;
                break;
            case 824636291:
                if (str.equals(StringFog.decrypt("nwKhHPnUpEWzA5oM/86kUqIJuxz5\n", "1mzVeYuCzSE=\n"))) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 830238336:
                if (str.equals(f32765)) {
                    c = '7';
                    break;
                }
                c = 65535;
                break;
            case 849576491:
                if (str.equals(StringFog.decrypt("YcTvQsWumjBA7OV3w72BJ0XZ+A==\n", "LK2BNqDJ6FE=\n"))) {
                    c = '!';
                    break;
                }
                c = 65535;
                break;
            case 879499863:
                if (str.equals(f32756)) {
                    c = 'F';
                    break;
                }
                c = 65535;
                break;
            case 888727913:
                if (str.equals(StringFog.decrypt("vApHjK2/KI+dEG2zjrk5mp4xUA==\n", "8UMp+MjYWu4=\n"))) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 892841421:
                if (str.equals(StringFog.decrypt("Ix25FHbCtvUICqE=\n", "YW/WYwWnxKM=\n"))) {
                    c = '-';
                    break;
                }
                c = 65535;
                break;
            case 897829864:
                if (str.equals(StringFog.decrypt("VWu3nzllDWN+b7M=\n", "FwrE+m4AbzU=\n"))) {
                    c = '?';
                    break;
                }
                c = 65535;
                break;
            case 923005467:
                if (str.equals(f32796)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 963675317:
                if (str.equals(f32784)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 985183301:
                if (str.equals(StringFog.decrypt("YhetfVEvAYxkH7IyUGgCi2UT7j5IIRyRZhahP18pApVuFu4xXTUK1kMZszZrIw2uaB23\n", "AXjAUzxGb/g=\n"))) {
                    c = ']';
                    break;
                }
                c = 65535;
                break;
            case 989671232:
                if (str.equals(StringFog.decrypt("aZyn68JCwJtIu6jrzlPXv0qRiv7VQeSTQYI=\n", "JPXJn6clsvo=\n"))) {
                    c = 'I';
                    break;
                }
                c = 65535;
                break;
            case 1014009286:
                if (str.equals(StringFog.decrypt("z9w++sh2Y1bu9jznznpSY8PjOeva\n", "grVQjq0RETc=\n"))) {
                    c = 'K';
                    break;
                }
                c = 65535;
                break;
            case 1027072306:
                if (str.equals(f32786)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 1031717908:
                if (str.equals(f32742)) {
                    c = 'c';
                    break;
                }
                c = 65535;
                break;
            case 1074855404:
                if (str.equals(StringFog.decrypt("cF9iBSokYiFRZmAQNiJyLFhgZRQ4\n", "PTYMcU9DEEA=\n"))) {
                    c = 'W';
                    break;
                }
                c = 65535;
                break;
            case 1079743836:
                if (str.equals(f32746)) {
                    c = 'Y';
                    break;
                }
                c = 65535;
                break;
            case 1090486275:
                if (str.equals(f32757)) {
                    c = 'D';
                    break;
                }
                c = 65535;
                break;
            case 1134055712:
                if (str.equals(f32741)) {
                    c = 'd';
                    break;
                }
                c = 65535;
                break;
            case 1138147458:
                if (str.equals(f32763)) {
                    c = '9';
                    break;
                }
                c = 65535;
                break;
            case 1139753057:
                if (str.equals(StringFog.decrypt("28WN1sZPAyf0wZDH\n", "maT+s4A9YkA=\n"))) {
                    c = ',';
                    break;
                }
                c = 65535;
                break;
            case 1163838042:
                if (str.equals(f32783)) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case 1164173445:
                if (str.equals(StringFog.decrypt("ZRJ81beS/8NjGmOattX8xGIWP5aunOLeYRNwl7mU/NppEz+Ms5X1wWcTdNWNkv/TUBx/no2e8+Fv\nGGY=\n", "Bn0R+9r7kbc=\n"))) {
                    c = '_';
                    break;
                }
                c = 65535;
                break;
            case 1194888483:
                if (str.equals(f32780)) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case 1253985693:
                if (str.equals(f32773)) {
                    c = '\'';
                    break;
                }
                c = 65535;
                break;
            case 1297340448:
                if (str.equals(StringFog.decrypt("2OOp0zGjMM/l5LzaD7k30vTjuMQ=\n", "kY3dtkPQRKY=\n"))) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 1306792763:
                if (str.equals(f32791)) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 1331885131:
                if (str.equals(StringFog.decrypt("ya7hzuq62Crmtenc6qDG\n", "hcGAqoPUv2s=\n"))) {
                    c = ':';
                    break;
                }
                c = 65535;
                break;
            case 1355875652:
                if (str.equals(f32759)) {
                    c = 'B';
                    break;
                }
                c = 65535;
                break;
            case 1357502028:
                if (str.equals(StringFog.decrypt("LQn0bA2p/MEDFtVuA6PTxg==\n", "bmaZAWLHtrQ=\n"))) {
                    c = '1';
                    break;
                }
                c = 65535;
                break;
            case 1448823153:
                if (str.equals(StringFog.decrypt("f4JyqeRUQGh/g3W04FxXZQ==\n", "PuAB3ZY1Ixw=\n"))) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1491724830:
                if (str.equals(f32770)) {
                    c = '*';
                    break;
                }
                c = 65535;
                break;
            case 1505622627:
                if (str.equals(StringFog.decrypt("M7y35IwoRBE9tKr+jDRgBw==\n", "cd3ZiulaBXU=\n"))) {
                    c = 'Z';
                    break;
                }
                c = 65535;
                break;
            case 1541095059:
                if (str.equals(f32778)) {
                    c = '\"';
                    break;
                }
                c = 65535;
                break;
            case 1607057168:
                if (str.equals(StringFog.decrypt("DAPnJg9UxcY7FuU=\n", "TXOXdGo3oK8=\n"))) {
                    c = '0';
                    break;
                }
                c = 65535;
                break;
            case 1658563378:
                if (str.equals(f32740)) {
                    c = 'e';
                    break;
                }
                c = 65535;
                break;
            case 1659288939:
                if (str.equals(f32774)) {
                    c = '&';
                    break;
                }
                c = 65535;
                break;
            case 1704806948:
                if (str.equals(f32758)) {
                    c = 'C';
                    break;
                }
                c = 65535;
                break;
            case 1746536452:
                if (str.equals(f32760)) {
                    c = '@';
                    break;
                }
                c = 65535;
                break;
            case 1792690910:
                if (str.equals(f32792)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 1884374718:
                if (str.equals(f32790)) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 1991923194:
                if (str.equals(f32766)) {
                    c = '6';
                    break;
                }
                c = 65535;
                break;
            case 2004707743:
                if (str.equals(f32752)) {
                    c = 'N';
                    break;
                }
                c = 65535;
                break;
            case 2038381641:
                if (str.equals(f32779)) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case 2095560678:
                if (str.equals(f32761)) {
                    c = '>';
                    break;
                }
                c = 65535;
                break;
            case 2118015322:
                if (str.equals(f32769)) {
                    c = FilenameUtils.EXTENSION_SEPARATOR;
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
                return MTGConfiguration.class;
            case 1:
                return MIntegralSDKFactory.class;
            case 2:
                return MTGRewardVideoActivity.class;
            case 3:
                return VideoWebViewActivity.class;
            case 4:
                return AbstractActivity.class;
            case 5:
                return AbstractJSActivity.class;
            case 6:
                return MTGActivity.class;
            case 7:
                return MTGCommonActivity.class;
            case '\b':
                return MTGAuthorityActivity.class;
            case '\t':
                return Campaign.class;
            case '\n':
                return CampaignEx.class;
            case 11:
                return InterVideoOutListener.class;
            case '\f':
                return InterstitialVideoListener.class;
            case '\r':
                return RewardVideoListener.class;
            case 14:
                return MTGInterstitialActivity.class;
            case 15:
                return InterstitialListener.class;
            case 16:
            case 17:
                return MTGBannerView.class;
            case 18:
            case 19:
                return MTGBannerWebView.class;
            case 20:
                return MTGInterstitialHandler.class;
            case 21:
                return MTGInterstitialVideoHandler.class;
            case 22:
                return MTGRewardVideoHandler.class;
            case 23:
                return MTGBidInterstitialVideoHandler.class;
            case 24:
                return MTGBidRewardVideoHandler.class;
            case 25:
            case 26:
                return WallFragment.class;
            case 27:
                return NativeListener.class;
            case 28:
                return NativeListener.NativeTrackingListener.class;
            case 29:
                return NativeListener.NativeAdListener.class;
            case 30:
                return AppWallTrackingListener.class;
            case 31:
                return TabListFragment.class;
            case ' ':
                return ShuffleFragment.class;
            case '!':
                return MintegralAdActivity.class;
            case '\"':
                return BottomRefreshListView.class;
            case '#':
                return TabPageIndicator.class;
            case '$':
            case '%':
                return WallViewPager.class;
            case '&':
                return WallService.class;
            case '\'':
                return ImpressionCampaignExModel.class;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                return TabListView.class;
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
            case '*':
                return WallView.class;
            case '+':
                return CampaignUnit.class;
            case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                return BaseFragment.class;
            case SDK_INIT_API_VALUE:
            case AD_START_EVENT_VALUE:
                return BrowserView.class;
            case AD_CLICK_EVENT_VALUE:
                return WebViewFragment.class;
            case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                return AppReceiver.class;
            case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                return CommonJumpLoader.class;
            case '2':
            case AD_REWARD_USER_VALUE:
                return MTGImageView.class;
            case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                return MIntegralSDK.class;
            case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                return MIntegralConstans.class;
            case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                return RoverCampaignUnit.class;
            case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                return MtgWallHandler.class;
            case AD_VISIBILITY_VALUE:
                return MTGOfferWallHandler.class;
            case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                return MtgBidCommonHandler.class;
            case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                return LoadingActivity.class;
            case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                return IDownloadListener.class;
            case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                return interstitial.class;
            case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                return BidManager.class;
            case '>':
                return BidResponsed.class;
            case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
            case '@':
                return BaseWebView.class;
            case 'A':
            case BLACK_SCREEN_IS_DETECTED_VALUE:
                return WindVaneWebView.class;
            case NATIVE_PLAY_ASSET_TYPE_VALUE:
            case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                return MTGAlertDialog.class;
            case 'E':
            case ASSET_DOWNLOAD_RETRY_STATUS_VALUE:
                return MintegralVideoView.class;
            case AD_VISIBLE_DURATION_MS_VALUE:
            case VM_TEMPLATE_CACHE_HIT_VALUE:
                return MintegralVastEndCardView.class;
            case VM_TEMPLATE_PRE_DOWNLOAD_STATUS_VALUE:
            case CREATIVE_TRIGGERED_REDIRECT_VALUE:
                return MintegralNativeEndCardView.class;
            case BANNER_SIZE_NEGOTIATED_VALUE:
            case DNS_OVER_HTTP_FLOW_VALUE:
                return MintegralClickCTAView.class;
            case TEMP_PLACEMENT_BID_LOAD_VALUE:
            case NATIVE_IMAGE_DOWNSAMPLED_VALUE:
                return MintegralBaseView.class;
            case 'O':
            case 'P':
                return MintegralClickMiniCardView.class;
            case 'Q':
            case EMBEDDED_BROWSER_STORE_PRESENTED_VALUE:
                return MintegralContainerView.class;
            case EMBEDDED_BROWSER_FALLBACK_VALUE:
            case EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE:
                return MintegralH5EndCardView.class;
            case EMBEDDED_BROWSER_APP_OPENED_VALUE:
            case DEEPLINK_OPEN_ATTEMPTED_VALUE:
                return MintegralLandingPageView.class;
            case ILRD_SUBSCRIPTION_RESULT_VALUE:
            case ILRD_CALLBACK_RESULT_VALUE:
                return MintegralPlayableView.class;
            case ILRD_DELIVERY_RESULT_VALUE:
                return OnMTGMediaViewListener.class;
            case AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE:
                return BannerAdListener.class;
            case AD_UNPLAYED_AT_CLEANUP_VALUE:
                return com.mintegral.msdk.video.signal.activity.AbstractJSActivity.class;
            case NATIVE_AD_CREATIVE_SIZE_VALUE:
            case ']':
                return com.mintegral.msdk.mtgsignalcommon.base.BaseWebView.class;
            case C5609l.f39863f /* 94 */:
            case '_':
                return com.mintegral.msdk.mtgsignalcommon.windvane.WindVaneWebView.class;
            case '`':
            case 'a':
                return DomainMTGCommonActivity.class;
            case 'b':
            case 'c':
                return MBRewardVideoActivity.class;
            case 'd':
            case 'e':
                return BaseActivity.class;
            default:
                return null;
        }
    }
}
