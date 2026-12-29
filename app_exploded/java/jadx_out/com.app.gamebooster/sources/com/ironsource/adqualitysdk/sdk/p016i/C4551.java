package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.C3597R5;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import net.pubnative.lite.sdk.AdCache;
import net.pubnative.lite.sdk.HyBid;
import net.pubnative.lite.sdk.UserDataManager;
import net.pubnative.lite.sdk.api.RequestManager;
import net.pubnative.lite.sdk.auction.AdSourceConfig;
import net.pubnative.lite.sdk.auction.Auction;
import net.pubnative.lite.sdk.auction.HyBidAdSource;
import net.pubnative.lite.sdk.auction.VastTagAdSource;
import net.pubnative.lite.sdk.banner.presenter.BannerPresenterFactory;
import net.pubnative.lite.sdk.banner.presenter.MraidAdPresenter;
import net.pubnative.lite.sdk.banner.presenter.VastAdPresenter;
import net.pubnative.lite.sdk.browser.BrowserManager;
import net.pubnative.lite.sdk.interstitial.HyBidInterstitialAd;
import net.pubnative.lite.sdk.interstitial.HyBidInterstitialBroadcastReceiver;
import net.pubnative.lite.sdk.interstitial.HyBidInterstitialBroadcastSender;
import net.pubnative.lite.sdk.interstitial.PNInterstitialAd;
import net.pubnative.lite.sdk.interstitial.activity.HyBidInterstitialActivity;
import net.pubnative.lite.sdk.interstitial.activity.MraidInterstitialActivity;
import net.pubnative.lite.sdk.interstitial.activity.VastInterstitialActivity;
import net.pubnative.lite.sdk.interstitial.presenter.InterstitialPresenterDecorator;
import net.pubnative.lite.sdk.interstitial.presenter.InterstitialPresenterFactory;
import net.pubnative.lite.sdk.interstitial.presenter.MraidInterstitialPresenter;
import net.pubnative.lite.sdk.interstitial.presenter.VastInterstitialPresenter;
import net.pubnative.lite.sdk.models.Ad;
import net.pubnative.lite.sdk.models.AdData;
import net.pubnative.lite.sdk.models.AdExt;
import net.pubnative.lite.sdk.models.AdResponse;
import net.pubnative.lite.sdk.models.AdvertisingInfo;
import net.pubnative.lite.sdk.models.RemoteConfigAppInfo;
import net.pubnative.lite.sdk.models.VASTtag;
import net.pubnative.lite.sdk.mraid.MRAIDBanner;
import net.pubnative.lite.sdk.mraid.MRAIDInterstitial;
import net.pubnative.lite.sdk.mraid.MRAIDView;
import net.pubnative.lite.sdk.presenter.AdPresenterDecorator;
import net.pubnative.lite.sdk.presenter.PresenterFactory;
import net.pubnative.lite.sdk.rewarded.HyBidRewardedAd;
import net.pubnative.lite.sdk.rewarded.HyBidRewardedBroadcastReceiver;
import net.pubnative.lite.sdk.rewarded.HyBidRewardedBroadcastSender;
import net.pubnative.lite.sdk.rewarded.activity.HyBidRewardedActivity;
import net.pubnative.lite.sdk.rewarded.activity.VastRewardedActivity;
import net.pubnative.lite.sdk.rewarded.presenter.RewardedPresenterDecorator;
import net.pubnative.lite.sdk.rewarded.presenter.RewardedPresenterFactory;
import net.pubnative.lite.sdk.rewarded.presenter.VastRewardedPresenter;
import net.pubnative.lite.sdk.views.HyBidAdView;
import net.pubnative.lite.sdk.views.HyBidBannerAdView;
import net.pubnative.lite.sdk.views.HyBidLeaderboardAdView;
import net.pubnative.lite.sdk.views.HyBidMRectAdView;
import net.pubnative.lite.sdk.views.PNAPIContentInfoView;
import net.pubnative.lite.sdk.views.PNAdView;
import net.pubnative.lite.sdk.views.PNBannerAdView;
import net.pubnative.lite.sdk.views.PNMRectAdView;
import net.pubnative.lite.sdk.views.PNWebView;
import net.pubnative.lite.sdk.visibility.ImpressionManager;
import net.pubnative.lite.sdk.vpaid.PlayerInfo;
import net.pubnative.lite.sdk.vpaid.VideoAd;
import net.pubnative.lite.sdk.vpaid.VideoAdController;
import net.pubnative.lite.sdk.vpaid.VideoAdListener;
import net.pubnative.lite.sdk.vpaid.VideoAdView;
import net.pubnative.lite.sdk.vpaid.models.vast.ClickThrough;
import net.pubnative.lite.sdk.vpaid.models.vast.ClickTracking;
import net.pubnative.lite.sdk.vpaid.models.vast.Companion;
import net.pubnative.lite.sdk.vpaid.models.vast.CompanionAds;
import net.pubnative.lite.sdk.vpaid.models.vast.CompanionClickThrough;
import net.pubnative.lite.sdk.vpaid.models.vast.CompanionClickTracking;
import net.pubnative.lite.sdk.vpaid.models.vast.Creative;
import net.pubnative.lite.sdk.vpaid.models.vast.Creatives;
import net.pubnative.lite.sdk.vpaid.models.vast.InLine;
import net.pubnative.lite.sdk.vpaid.models.vast.MediaFile;
import net.pubnative.lite.sdk.vpaid.models.vast.MediaFiles;
import net.pubnative.lite.sdk.vpaid.models.vast.StaticResource;
import net.pubnative.lite.sdk.vpaid.models.vast.VASTAdTagURI;
import net.pubnative.lite.sdk.vpaid.models.vast.Vast;
import net.pubnative.lite.sdk.vpaid.models.vast.VastAdSource;
import net.pubnative.lite.sdk.vpaid.models.vast.VideoClicks;
import net.pubnative.lite.sdk.vpaid.models.vast.Wrapper;
import net.pubnative.lite.sdk.vpaid.models.vpaid.CreativeParams;
import net.pubnative.lite.sdk.vpaid.response.AdParams;
import net.pubnative.lite.sdk.vpaid.response.VastProcessor;
import net.pubnative.lite.sdk.vpaid.vast.ViewControllerVast;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᵏ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4551 extends AbstractC4076 {

    /* renamed from: סּ */
    public static final String f33411 = StringFog.decrypt("ljAY0CfRGP6aMAI=\n", "8VVskVehTJE=\n");

    /* renamed from: טּ */
    public static final String f33410 = StringFog.decrypt("PyWaJarnSBszMp4pueNVPjI=\n", "VlbIQN2GOn8=\n");

    /* renamed from: ﬤ */
    public static final String f33409 = StringFog.decrypt("bFwSC1vbxb9eXSo0QcvFvnpL\n", "HzlmXTK/oNA=\n");

    /* renamed from: 爫 */
    public static final String f33408 = StringFog.decrypt("fpdN/A37hD13\n", "GfI5vWmx91I=\n");

    /* renamed from: 乁 */
    public static final String f33407 = StringFog.decrypt("j1rXWsAJGeqJS8ptwQMP\n", "6D+jG6RKa48=\n");

    /* renamed from: 丫 */
    public static final String f33406 = StringFog.decrypt("pGPr0GDuoSW3\n", "wwafkQS4wFY=\n");

    /* renamed from: ヶ */
    public static final String f33405 = StringFog.decrypt("IoVOnUkk7IEgqV4=\n", "ReA63C1+g+8=\n");

    /* renamed from: ヮ */
    public static final String f33404 = StringFog.decrypt("we6CQgfCgy/H\n", "pov2A2OP5ls=\n");

    /* renamed from: リ */
    public static final String f33403 = StringFog.decrypt("WkJwrkMMGFtYUw==\n", "PScE7ydNayg=\n");

    /* renamed from: ト */
    public static final String f33402 = StringFog.decrypt("ChusDFQw+GUOEbY+\n", "bX7YTTBynQQ=\n");

    /* renamed from: ゥ */
    public static final String f33401 = StringFog.decrypt("HKUvMHPIcUsetA4Dew==\n", "e8BbcReJAjg=\n");

    /* renamed from: へ */
    public static final String f33400 = StringFog.decrypt("YsiyDUqGvjJk5bIhQg==\n", "Ba3GTC7C30Y=\n");

    /* renamed from: っ */
    public static final String f33399 = StringFog.decrypt("UPZVIuHJPT9W2VI=\n", "N5MhY4WNXEs=\n");

    /* renamed from: く */
    public static final String f33398 = StringFog.decrypt("LauO+z3k2lUrm4jW\n", "Ss76ulmguyE=\n");

    /* renamed from: Ↄ */
    public static final String f33397 = StringFog.decrypt("CM75psHLGLQO+PmVzOEehgbO4YM=\n", "b6uN56WPecA=\n");

    /* renamed from: Ⅽ */
    public static final String f33396 = StringFog.decrypt("DRb/xpuX3U04Df7CgLPtQwcX7sKBl/s=\n", "bmSap+/yiQ8=\n");

    /* renamed from: K */
    public static final String f33395 = StringFog.decrypt("FzIU0S1LHc4ROhPDPWkV0hc=\n", "cFdgkEkbfLw=\n");

    /* renamed from: Ύ */
    public static final String f33394 = StringFog.decrypt("OY959UjNWxA/h379SA==\n", "XuoNtCydOmI=\n");

    /* renamed from: Ὺ */
    public static final String f33393 = StringFog.decrypt("n4LE8CWFijWZisPnKLGOKKqC1NgzsIgzrZXc\n", "+OewsUHV60c=\n");

    /* renamed from: Ῡ */
    public static final String f33392 = StringFog.decrypt("8kOn/bF4lBb0S6D5u0y2BedCgdmxQYcB9lKGzrk=\n", "lSbTvNUo9WQ=\n");

    /* renamed from: Ῠ */
    public static final String f33391 = StringFog.decrypt("SuOYS30/tIZM659ccAuwm27qhWlyHA==\n", "LYbsChlv1fQ=\n");

    /* renamed from: Ὑ */
    public static final String f33390 = StringFog.decrypt("bA5ZLpzcFAdqBl4qlug2FHkPbgOR7x4G\n", "C2stb/iMdXU=\n");

    /* renamed from: Ṿ */
    public static final String f33389 = StringFog.decrypt("ENkeat+YX/QW0Rl90qxb6THVBk7uulL1O9UZXw==\n", "d7xqK7vIPoY=\n");

    /* renamed from: Ḽ */
    public static final String f33388 = StringFog.decrypt("CVGNxV+Ctc8PWYrBVbaX3BxQrPZXnr3OGg==\n", "bjT5hDvS1L0=\n");

    /* renamed from: Ḹ */
    public static final String f33387 = StringFog.decrypt("FvhYw9iTGGoQ8F8=\n", "cZ0sgrzDeRg=\n");

    /* renamed from: Ḟ */
    public static final String f33386 = StringFog.decrypt("2JMxT1caOq78mix6VQ0crdaVLk1WDDC02J4=\n", "v/ZFGT5+X8E=\n");

    /* renamed from: ᵆ */
    public static final String f33385 = StringFog.decrypt("ywdtOjxBIg3vDnAPPlYEDsUBcjgnRCQJxQx+IDxWMw==\n", "rGIZbFUlR2I=\n");

    /* renamed from: ᘥ */
    public static final String f33384 = StringFog.decrypt("zEb0dvKsFavFSu9b3q0MqcB36EfytAKi\n", "qyOANZ3BZco=\n");

    /* renamed from: ᗀ */
    public static final String f33383 = StringFog.decrypt("zDlQOmCtZhfCKkE6faV3AsU1SxdTrHQ=\n", "q1wkeRLIB2M=\n");

    /* renamed from: ᖺ */
    public static final String f33382 = StringFog.decrypt("ktuBWznK9QeQ/Yd3NtL1H5DN\n", "9b71ElemnGk=\n");

    /* renamed from: ᖸ */
    public static final String f33381 = StringFog.decrypt("81x6e2KbieTwamFYcYuY5uZcb1lqnpjW\n", "lDkOLQPo/aU=\n");

    /* renamed from: ᖭ */
    public static final String f33380 = StringFog.decrypt("Uv2tGQqgNANz8bUxO6ElFg==\n", "NZjZVG/EXWI=\n");

    /* renamed from: ᖫ */
    public static final String f33379 = StringFog.decrypt("FR0ngcyDnnoRKjah15eYcBcsNqrM\n", "cnhT0rji6hM=\n");

    /* renamed from: ᖩ */
    public static final String f33378 = StringFog.decrypt("Ab3IjIjZQ7EFitmsk81FuwObzrqdzF6uA4zFr5k=\n", "Zti83/y4N9g=\n");

    /* renamed from: ᖅ */
    public static final String f33377 = StringFog.decrypt("XKwgfDZfdcZeuxdZIV9x302sJw==\n", "O8lUK0Q+BbY=\n");

    /* renamed from: ᕆ */
    public static final String f33376 = StringFog.decrypt("urGqKJzHMiS4pog+vfIDMIm1uSq87w==\n", "3dTef+6mQlQ=\n");

    /* renamed from: ᕄ */
    public static final String f33375 = StringFog.decrypt("kz5p3JjGTTKdLXjPi9FNK4cYb/qL10UwkR9864s=\n", "9Fsdn+qjLEY=\n");

    /* renamed from: ᕃ */
    public static final String f33374 = StringFog.decrypt("5SGiTOoo09TrMrNf+T/TzfEBuHnxP93O7yG4e84swNM=\n", "gkTWD5hNsqA=\n");

    /* renamed from: ᕂ */
    public static final String f33373 = StringFog.decrypt("xEkfLA4=\n", "jDBdRWroJSI=\n");

    /* renamed from: ᔽ */
    public static final String f33372 = StringFog.decrypt("Pa8do0DtFQ==\n", "fMtewiOFcGo=\n");

    /* renamed from: ᔺ */
    public static final String f33371 = StringFog.decrypt("hCPTxLIHjnCcMdjXkQOI\n", "0VC2tvZm+hE=\n");

    /* renamed from: ᔹ */
    public static final String f33370 = StringFog.decrypt("g1LPOU4Syi+lUfIqRQDeI7g=\n", "yj+/SythuUY=\n");

    /* renamed from: ᔲ */
    public static final String f33369 = StringFog.decrypt("QDwpGnkpD4JzNzkIeSg=\n", "EllYbxxae88=\n");

    /* renamed from: ᔱ */
    public static final String f33368 = StringFog.decrypt("2QViC/13l7zbDl8C4WI=\n", "mGExZIgF9Nk=\n");

    /* renamed from: ᓮ */
    public static final String f33367 = StringFog.decrypt("SduKIw+T54xu17opDg==\n", "AaLISmvSg98=\n");

    /* renamed from: ᐱ */
    public static final String f33366 = StringFog.decrypt("eV+k8eRJ72JLbbjwwkvt\n", "Lz7XhbAoiCM=\n");

    /* renamed from: Ꮭ */
    public static final String f33365 = StringFog.decrypt("tWAdP96zXw==\n", "9BV+S7fcMTE=\n");

    /* renamed from: Ꮧ */
    public static final String f33364 = StringFog.decrypt("uQ6LeqbPahieHIB6t9hILJoMkXuxxA==\n", "+2/lFMO9Omo=\n");

    /* renamed from: პ */
    public static final String f33363 = StringFog.decrypt("LjVA3Jg8ZVMRIlLQkglkcQ==\n", "Y0chtfx9AQM=\n");

    /* renamed from: ე */
    public static final String f33362 = StringFog.decrypt("cT60pfGnL9pCLKK/xKYN\n", "J1/H0bDDf6g=\n");

    /* renamed from: ງ */
    public static final String f33361 = StringFog.decrypt("iFBu+1X/ZYmrTGDrQ+g=\n", "yiIBjCaaF8Q=\n");

    /* renamed from: อ */
    public static final String f33360 = StringFog.decrypt("BqJKTRYI/zMrqXtQGzX4JiKabA==\n", "TtsIJHJBkUc=\n");

    /* renamed from: ม */
    public static final String f33359 = StringFog.decrypt("LPVTw8Gngv8B/mLezJqF6gjOY8XEio/qF/hDz8aLhf0B/g==\n", "ZIwRqqXu7Is=\n");

    /* renamed from: น */
    public static final String f33358 = StringFog.decrypt("TyGCShEGGdFiKrNXHDsexGsaskwUKxTEdCyTRhsrEtc=\n", "B1jAI3VPd6U=\n");

    /* renamed from: ต */
    public static final String f33357 = StringFog.decrypt("c4dpgBAD4sdXoFSHBQrR0A==\n", "I8kg7mRmkLQ=\n");

    /* renamed from: ฑ */
    public static final String f33356 = StringFog.decrypt("QfMQ0J7Fe1R89AXZvMRqTm3zENCe8mpeZ+8FwYPE\n", "CJ1ktey2Dz0=\n");

    /* renamed from: ঢ় */
    public static final String f33355 = StringFog.decrypt("ApyoyycVMuo/m73CBRQj8C6cqMsnICfgP52u1w==\n", "S/LcrlVmRoM=\n");

    /* renamed from: ষ */
    public static final String f33354 = StringFog.decrypt("XXK+YR+V1N51cqx8EqjTy3xQrW0IudTedXI=\n", "EADfCHvcuqo=\n");

    /* renamed from: ঘ */
    public static final String f33353 = StringFog.decrypt("v9Ds7BXIW9GbwuvxKM9O2LnD+us5yFvRmw==\n", "6bGfmFymL7Q=\n");

    /* renamed from: খ */
    public static final String f33352 = StringFog.decrypt("/6dxbhhtU6zwtmw2DTZdq+WnKzMMcx+r/7ZgMhtsWLb4o2luCXtFq+ercTlGUEiA+KZMLhx9Q7Hl\nq3EpCXRwoeWrcykcYQ==\n", "kcIFQGgYMcI=\n");

    /* renamed from: এ */
    public static final String f33351 = StringFog.decrypt("WfiKu/Z6hEd087um+0eDUn3Aq6b7RYNHaA==\n", "EYHI0pIz6jM=\n");

    /* renamed from: ऱ */
    public static final String f33350 = StringFog.decrypt("nB230cobo2STDKqJ30CtY4Yd7YzeBe9jnAymjckaqH6bGa/R2w21Y4QRt4aUI7NrmxyKkc4Ls3mG\nEbeW2wKAaYYRtZbOFw==\n", "8njD/7puwQo=\n");

    /* renamed from: ܟ */
    public static final String f33349 = StringFog.decrypt("708VVWzsn7jHTwdIYdGYrc58F0hh05i42w==\n", "oj10PAil8cw=\n");

    /* renamed from: ܘ */
    public static final String f33348 = StringFog.decrypt("UuHiK+SfueRd8P9z8cS340jhuHbwgfXjUvDzd+eesv5V5for9Ymv40rt4ny6vLr5SM34cfGYqP5V\n8P9k+Ku4/lXy/3Ht\n", "PISWBZTq24o=\n");

    /* renamed from: ے */
    public static final String f33347 = StringFog.decrypt("6bdXFTI2oiLNpVAIDzG3K/61UAgNMaI+\n", "v9YkYXtY1kc=\n");

    /* renamed from: ۉ */
    public static final String f33346 = StringFog.decrypt("9Es=\n", "tS/IIpWdqZs=\n");

    /* renamed from: ۅ */
    public static final String f33345 = StringFog.decrypt("Ud7i2qsj\n", "ELqmu99CaMM=\n");

    /* renamed from: ڑ */
    public static final String f33344 = StringFog.decrypt("jPHACG4=\n", "zZWFcBoXr4E=\n");

    /* renamed from: پ */
    public static final String f33343 = StringFog.decrypt("KfVX7MPQ7g8b9A==\n", "aJEFibCggWE=\n");

    /* renamed from: ٽ */
    public static final String f33342 = StringFog.decrypt("ka6jhd7e96y5pLKpwszx\n", "0MrV4Kyqnt8=\n");

    /* renamed from: ث */
    public static final String f33341 = StringFog.decrypt("g1etpq5oY2i/VKmum31QTr9Urw==\n", "0TLAydoNIAc=\n");

    /* renamed from: ת */
    public static final String f33340 = StringFog.decrypt("+hERgaWplw==\n", "rFBC1dHI8NQ=\n");

    /* renamed from: ק */
    public static final String f33339 = StringFog.decrypt("EXYQALMZzz8r\n", "XCRRSfdPplo=\n");

    /* renamed from: פ */
    public static final String f33338 = StringFog.decrypt("h/AVB2D6jIyv0Cc6TceLmaY=\n", "yqJUTiSz4vg=\n");

    /* renamed from: ս */
    public static final String f33337 = StringFog.decrypt("5caxjzr+BHDG8YI=\n", "qJTwxn68ZR4=\n");

    /* renamed from: ո */
    public static final String f33336 = StringFog.decrypt("IfcUHc3/xL8U9jYrze/OowHnKx0=\n", "YJNEb6iModE=\n");

    /* renamed from: յ */
    public static final String f33335 = StringFog.decrypt("WoB0fCQHAvl4tHBsNQYE5Q==\n", "CvIRD0Fpdpw=\n");

    /* renamed from: Ն */
    public static final String f33334 = StringFog.decrypt("HHjdCHO2u6s1c/sEc6W6\n", "VAGfYRfk3tw=\n");

    /* renamed from: Ԇ */
    public static final String f33333 = StringFog.decrypt("xV8Tn6gqx0zsVDWTqDrQVOxCMpe/DPBe7kM4gKkK\n", "jSZR9sx4ojs=\n");

    /* renamed from: Ӵ */
    public static final String f33332 = StringFog.decrypt("Gt4qax24FvAz1QxnHagB6DPDC2MKniDiPMMNcA==\n", "UqdoAnnqc4c=\n");

    /* renamed from: ӟ */
    public static final String f33331 = StringFog.decrypt("LywZxl1MTxYtOwvUSkZeFw8NC8RAWksGEjs=\n", "fUlupy8oKnI=\n");

    /* renamed from: Ҭ */
    public static final String f33330 = StringFog.decrypt("1M4WzlY0FXLW2QTcQT4Ec/TtAMxQPwJv\n", "hqthryRQcBY=\n");

    /* renamed from: Ғ */
    public static final String f33329 = StringFog.decrypt("Wk61hKNb4zF+S6OUoUzxI2lBspWD\n", "DC/G8PE+lFA=\n");

    /* renamed from: ѵ */
    public static final String f33328 = StringFog.decrypt("ATrC9akk23cOK9+tvH/VcBs6mKi9OpdrCijXqb003TcOPMKyrzjNYEEXz5mwNet8GD7Ev7w1+Hob\nNsCyrSg=\n", "b1+229lRuRk=\n");

    /* renamed from: п */
    public static final String f33327 = StringFog.decrypt("CWwaedIDi/kgZzx10hCN+ihjMWTP\n", "QRVYELZR7o4=\n");

    /* renamed from: н */
    public static final String f33326 = StringFog.decrypt("LLYiw1R0Ldcjpz+bQS8j0Da2eJ5AamHLJ6Q3n0BkK5cjsCKEUmg7wGyFN55QUyrOI6EyiEBALM0r\npT+ZXQ==\n", "QtNW7SQBT7k=\n");

    /* renamed from: У */
    public static final String f33325 = StringFog.decrypt("lf88EpBz4Jmx+ioCg3XjkbX3Ox8=\n", "w55PZsIWl/g=\n");

    /* renamed from: С */
    public static final String f33324 = StringFog.decrypt("otuIbpPF/jE=\n", "8pXJCsWsm0Y=\n");

    /* renamed from: Ϲ */
    public static final String f33323 = StringFog.decrypt("ilcXDBF4O22rSyI=\n", "wi5VZXU5Xzs=\n");

    /* renamed from: ϵ */
    public static final String f33322 = StringFog.decrypt("xVkG3zxoL0zjRTb3PHwnR/o=\n", "jSBEtlgqTiI=\n");

    /* renamed from: ϯ */
    public static final String f33321 = StringFog.decrypt("1Pwe4GoGDUP44C7rYSsaRt3hCuBrPQ==\n", "nIVciQ5KaCI=\n");

    /* renamed from: Ϯ */
    public static final String f33320 = StringFog.decrypt("Q1mGNhw68khoVIU7Lh7FWg==\n", "CyDEX3h3oC0=\n");

    /* renamed from: ϝ */
    public static final String f33319 = StringFog.decrypt("ogy9bQZe6wyGJ5JJBnPiDaQrmUo=\n", "8kL8PU8dhGI=\n");

    /* renamed from: ϙ */
    public static final String f33318 = StringFog.decrypt("smRGS13qqzqjTlJDVvM=\n", "4ioEKjOEzkg=\n");

    /* renamed from: Λ */
    public static final String f33317 = StringFog.decrypt("Yy1/tCXae4pXNVuDNw==\n", "M2My5kC5D8s=\n");

    /* renamed from: Κ */
    public static final String f33316 = StringFog.decrypt("V7p5UimGLFRw\n", "B/QuN0vQRTE=\n");

    /* renamed from: Ύ */
    public static final String f33315 = StringFog.decrypt("CbgGI/qu7Q==\n", "X9FiRpXviTQ=\n");

    /* renamed from: ʜ */
    public static final String f33314 = StringFog.decrypt("MyTa3Z3QZ08MPsrdnPRx\n", "ZU2+uPKRAwM=\n");

    /* renamed from: Ȳ */
    public static final String f33313 = StringFog.decrypt("tb7jTMd3uRSKsvA=\n", "49eHKag23UI=\n");

    /* renamed from: ȝ */
    public static final String f33312 = StringFog.decrypt("zY5Ct15/0hD+nEKsfA==\n", "m+8xww4NvXM=\n");

    /* renamed from: ƈ */
    public static final String f33311 = StringFog.decrypt("CrsxkkQuFis8uA==\n", "WtdQ6yFcX0U=\n");

    /* renamed from: Ɔ */
    public static final String f33310 = StringFog.decrypt("LzUrG5Ve+EQCPhoGmGP/UQsNDT6YZOJVCSkb\n", "Z0xpcvEXljA=\n");

    /* renamed from: Ť */
    public static final String f33309 = StringFog.decrypt("NI3X2MYr4tAdhvHUxjjj6xWH4dTMHPU=\n", "fPSVsaJ5h6c=\n");

    /* renamed from: ţ */
    public static final String f33308 = StringFog.decrypt("vFFGFlyB3sedTXMzUbPO9JpNdg==\n", "9CgEfzjAupE=\n");

    /* renamed from: ō */
    public static final String f33307 = StringFog.decrypt("4fxydLNPV0HR8k1uo09WZcc=\n", "tb4kHdcqOAA=\n");

    /* renamed from: Ł */
    public static final String f33306 = StringFog.decrypt("GFP5jonHVEM=\n", "WTep7/umOTA=\n");

    /* renamed from: Ĵ */
    public static final String f33305 = StringFog.decrypt("O8WJklqXRs8fw4CJfIp+2h7Y\n", "bazs5Rn4KLs=\n");

    /* renamed from: ﾓ */
    public static final String f33430 = StringFog.decrypt("93YKVfwf6sHOcRpC/DLi59M=\n", "oR9uMJNejoI=\n");

    /* renamed from: ﾊ */
    public static final String f33429 = StringFog.decrypt("+6ecfwBWpCzOpYs=\n", "rc74Gm8VyEU=\n");

    /* renamed from: ﾁ */
    public static final String f33428 = StringFog.decrypt("yXE34XN9nlHlaDnq\n", "ih1eghgp9iM=\n");

    /* renamed from: ｽ */
    public static final String f33427 = StringFog.decrypt("VUo94R+EjRJ1TT3sEw==\n", "FiZUgnTQ/3M=\n");

    /* renamed from: ｹ */
    public static final String f33426 = StringFog.decrypt("JEOJqSh6ha8J\n", "Zyzk2UkU7MA=\n");

    /* renamed from: ｸ */
    public static final String f33425 = StringFog.decrypt("V7rsRHcGx6d6lOVH\n", "FNWBNBZorsg=\n");

    /* renamed from: ｷ */
    public static final String f33424 = StringFog.decrypt("Yyj6Wov4WRBOBPtDif1kF1Io4k2C\n", "IEeXKuqWMH8=\n");

    /* renamed from: ｳ */
    public static final String f33423 = StringFog.decrypt("caXCSyrz/ZVcicNSKPbAiFOpxFIl+g==\n", "MsqvO0udlPo=\n");

    /* renamed from: ｦ */
    public static final String f33422 = StringFog.decrypt("LvEhTYjVaqA=\n", "bYNELPy8HMU=\n");

    /* renamed from: ｓ */
    public static final String f33421 = StringFog.decrypt("wmCbSzd4Hdvy\n", "gRL+KkMRa74=\n");

    /* renamed from: ｒ */
    public static final String f33420 = StringFog.decrypt("SS4DicJ0\n", "AEBP4KwR440=\n");

    /* renamed from: ｎ */
    public static final String f33419 = StringFog.decrypt("DemYNtSHTzMu+ogn\n", "W4jrQpXjHFw=\n");

    /* renamed from: ｌ */
    public static final String f33418 = StringFog.decrypt("8sJe6s984G/a\n", "v6c6g646iQM=\n");

    /* renamed from: Ｉ */
    public static final String f33417 = StringFog.decrypt("budIcBDvJc1G8Q==\n", "I4IsGXGpTKE=\n");

    /* renamed from: Ｆ */
    public static final String f33416 = StringFog.decrypt("7UfoWlt7SAjNXPxcUX0=\n", "vjOJLjIYGm0=\n");

    /* renamed from: ﻢ */
    public static final String f33415 = StringFog.decrypt("CAa0OA==\n", "XmfHTPPUEXA=\n");

    /* renamed from: ﻌ */
    public static final String f33414 = StringFog.decrypt("j3tdP8zUOg==\n", "2Ak8T7yxSNQ=\n");

    /* renamed from: ﻋ */
    public static final String f33413 = StringFog.decrypt("yDHYcSze9Xz5Jdls\n", "nnCLJW26oR0=\n");

    /* renamed from: ﺧ */
    public static final String f33412 = StringFog.decrypt("aU/jNBZhSud6XPQ0D3s=\n", "Kj2GVWIIPII=\n");

    public C4551(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        return HyBid.getHyBidVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(f33411, new C4505(this));
        hashMap.put(f33410, new C4091(this));
        hashMap.put(f33409, new C3959(this));
        hashMap.put(f33408, new C4859(this));
        hashMap.put(f33407, new C4834(this));
        hashMap.put(f33406, new C4813(this));
        hashMap.put(f33405, new C4808(this));
        hashMap.put(f33404, new C4801(this));
        hashMap.put(f33403, new C4743(this));
        hashMap.put(f33402, new C4568(this));
        hashMap.put(f33401, new C4546(this));
        hashMap.put(f33400, new C4545(this));
        hashMap.put(f33399, new C4541(this));
        hashMap.put(f33398, new C4539(this));
        hashMap.put(f33397, new C4537(this));
        hashMap.put(f33396, new C4534(this));
        hashMap.put(f33395, new C4522(this));
        hashMap.put(f33394, new C4521(this));
        hashMap.put(f33393, new C4517(this));
        hashMap.put(f33392, new C4426(this));
        hashMap.put(f33391, new C4389(this));
        hashMap.put(f33390, new C4385(this));
        hashMap.put(f33389, new C4350(this));
        hashMap.put(f33388, new C4332(this));
        hashMap.put(f33387, new C4288(this));
        hashMap.put(f33386, new C4273(this));
        hashMap.put(f33385, new C4232(this));
        hashMap.put(f33384, new C4199(this));
        hashMap.put(f33383, new C4180(this));
        hashMap.put(f33382, new C4084(this));
        hashMap.put(f33381, new C4054(this));
        hashMap.put(f33380, new C4007(this));
        hashMap.put(f33379, new C4003(this));
        hashMap.put(f33378, new C3988(this));
        hashMap.put(f33377, new C3987(this));
        hashMap.put(f33376, new C3978(this));
        hashMap.put(f33375, new C3976(this));
        hashMap.put(f33374, new C3962(this));
        return hashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -2115104349:
                if (str.equals(f33313)) {
                    c = '<';
                    break;
                }
                c = 65535;
                break;
            case -2101083431:
                if (str.equals(f33420)) {
                    c = 'O';
                    break;
                }
                c = 65535;
                break;
            case -2095699225:
                if (str.equals(f33347)) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case -2049897434:
                if (str.equals(f33429)) {
                    c = 'F';
                    break;
                }
                c = 65535;
                break;
            case -2030915791:
                if (str.equals(f33326)) {
                    c = IOUtils.DIR_SEPARATOR_UNIX;
                    break;
                }
                c = 65535;
                break;
            case -2022878658:
                if (str.equals(f33369)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1973009238:
                if (str.equals(f33419)) {
                    c = 'P';
                    break;
                }
                c = 65535;
                break;
            case -1867123455:
                if (str.equals(f33328)) {
                    c = '-';
                    break;
                }
                c = 65535;
                break;
            case -1758764491:
                if (str.equals(f33412)) {
                    c = 'W';
                    break;
                }
                c = 65535;
                break;
            case -1741983831:
                if (str.equals(f33306)) {
                    c = 'C';
                    break;
                }
                c = 65535;
                break;
            case -1692490108:
                if (str.equals(f33421)) {
                    c = 'N';
                    break;
                }
                c = 65535;
                break;
            case -1668741680:
                if (str.equals(f33353)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case -1474059205:
                if (str.equals(f33316)) {
                    c = '9';
                    break;
                }
                c = 65535;
                break;
            case -1454339106:
                if (str.equals(f33358)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case -1305745411:
                if (str.equals(f33334)) {
                    c = '\'';
                    break;
                }
                c = 65535;
                break;
            case -1042733280:
                if (str.equals(f33368)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1040143378:
                if (str.equals(f33363)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -1034806157:
                if (str.equals(f33414)) {
                    c = 'U';
                    break;
                }
                c = 65535;
                break;
            case -1007287447:
                if (str.equals(f33327)) {
                    c = FilenameUtils.EXTENSION_SEPARATOR;
                    break;
                }
                c = 65535;
                break;
            case -917597044:
                if (str.equals(f33350)) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case -889171374:
                if (str.equals(f33349)) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case -844922724:
                if (str.equals(f33339)) {
                    c = '\"';
                    break;
                }
                c = 65535;
                break;
            case -801627293:
                if (str.equals(f33337)) {
                    c = '$';
                    break;
                }
                c = 65535;
                break;
            case -747024196:
                if (str.equals(f33332)) {
                    c = ')';
                    break;
                }
                c = 65535;
                break;
            case -729230458:
                if (str.equals(f33312)) {
                    c = C3597R5.f29677U;
                    break;
                }
                c = 65535;
                break;
            case -709708726:
                if (str.equals(f33367)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -617879491:
                if (str.equals(f33428)) {
                    c = 'G';
                    break;
                }
                c = 65535;
                break;
            case -594285390:
                if (str.equals(f33314)) {
                    c = ';';
                    break;
                }
                c = 65535;
                break;
            case -589715152:
                if (str.equals(f33319)) {
                    c = '6';
                    break;
                }
                c = 65535;
                break;
            case -587420703:
                if (str.equals(f33413)) {
                    c = 'V';
                    break;
                }
                c = 65535;
                break;
            case -567645543:
                if (str.equals(f33321)) {
                    c = '4';
                    break;
                }
                c = 65535;
                break;
            case -520974940:
                if (str.equals(f33343)) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case -514201671:
                if (str.equals(f33362)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -385055469:
                if (str.equals(f33417)) {
                    c = 'R';
                    break;
                }
                c = 65535;
                break;
            case -348198615:
                if (str.equals(f33424)) {
                    c = 'K';
                    break;
                }
                c = 65535;
                break;
            case -242952691:
                if (str.equals(f33357)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case -232966702:
                if (str.equals(f33342)) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case -217201711:
                if (str.equals(f33309)) {
                    c = '@';
                    break;
                }
                c = 65535;
                break;
            case -205981873:
                if (str.equals(f33311)) {
                    c = '>';
                    break;
                }
                c = 65535;
                break;
            case -150968480:
                if (str.equals(f33418)) {
                    c = 'Q';
                    break;
                }
                c = 65535;
                break;
            case -133293208:
                if (str.equals(f33308)) {
                    c = 'A';
                    break;
                }
                c = 65535;
                break;
            case -114588646:
                if (str.equals(f33430)) {
                    c = 'E';
                    break;
                }
                c = 65535;
                break;
            case 2115:
                if (str.equals(f33346)) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case 2658924:
                if (str.equals(f33415)) {
                    c = 'T';
                    break;
                }
                c = 65535;
                break;
            case 22955995:
                if (str.equals(f33317)) {
                    c = '8';
                    break;
                }
                c = 65535;
                break;
            case 63078110:
                if (str.equals(f33344)) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case 70165004:
                if (str.equals(f33373)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 152629510:
                if (str.equals(f33324)) {
                    c = '1';
                    break;
                }
                c = 65535;
                break;
            case 254077974:
                if (str.equals(f33336)) {
                    c = '%';
                    break;
                }
                c = 65535;
                break;
            case 271735736:
                if (str.equals(f33371)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 282218207:
                if (str.equals(f33356)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 287435653:
                if (str.equals(f33361)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 353872196:
                if (str.equals(f33370)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 378666444:
                if (str.equals(f33366)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 424904237:
                if (str.equals(f33305)) {
                    c = 'D';
                    break;
                }
                c = 65535;
                break;
            case 441957133:
                if (str.equals(f33320)) {
                    c = '5';
                    break;
                }
                c = 65535;
                break;
            case 476474561:
                if (str.equals(f33352)) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 482776408:
                if (str.equals(f33359)) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 485976319:
                if (str.equals(f33372)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 504900231:
                if (str.equals(f33351)) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 591135468:
                if (str.equals(f33426)) {
                    c = 'I';
                    break;
                }
                c = 65535;
                break;
            case 606183598:
                if (str.equals(f33355)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 676623548:
                if (str.equals(f33416)) {
                    c = 'S';
                    break;
                }
                c = 65535;
                break;
            case 767767497:
                if (str.equals(f33325)) {
                    c = '0';
                    break;
                }
                c = 65535;
                break;
            case 789926062:
                if (str.equals(f33364)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 862687632:
                if (str.equals(f33330)) {
                    c = '+';
                    break;
                }
                c = 65535;
                break;
            case 956069326:
                if (str.equals(f33340)) {
                    c = '!';
                    break;
                }
                c = 65535;
                break;
            case 1002796579:
                if (str.equals(f33365)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1044987291:
                if (str.equals(f33360)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 1150879268:
                if (str.equals(f33425)) {
                    c = 'J';
                    break;
                }
                c = 65535;
                break;
            case 1164559907:
                if (str.equals(f33338)) {
                    c = '#';
                    break;
                }
                c = 65535;
                break;
            case 1199380782:
                if (str.equals(f33329)) {
                    c = ',';
                    break;
                }
                c = 65535;
                break;
            case 1228519789:
                if (str.equals(f33348)) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case 1241891335:
                if (str.equals(f33341)) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case 1250739860:
                if (str.equals(f33323)) {
                    c = '2';
                    break;
                }
                c = 65535;
                break;
            case 1296210799:
                if (str.equals(f33310)) {
                    c = '?';
                    break;
                }
                c = 65535;
                break;
            case 1373883333:
                if (str.equals(f33354)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 1402445010:
                if (str.equals(f33318)) {
                    c = '7';
                    break;
                }
                c = 65535;
                break;
            case 1506578400:
                if (str.equals(f33322)) {
                    c = '3';
                    break;
                }
                c = 65535;
                break;
            case 1521679714:
                if (str.equals(f33335)) {
                    c = '&';
                    break;
                }
                c = 65535;
                break;
            case 1607572150:
                if (str.equals(f33333)) {
                    c = '(';
                    break;
                }
                c = 65535;
                break;
            case 1877773523:
                if (str.equals(f33423)) {
                    c = 'L';
                    break;
                }
                c = 65535;
                break;
            case 1885066191:
                if (str.equals(f33422)) {
                    c = 'M';
                    break;
                }
                c = 65535;
                break;
            case 1955369613:
                if (str.equals(f33345)) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case 1969459009:
                if (str.equals(f33331)) {
                    c = '*';
                    break;
                }
                c = 65535;
                break;
            case 2079062148:
                if (str.equals(f33307)) {
                    c = 'B';
                    break;
                }
                c = 65535;
                break;
            case 2107600959:
                if (str.equals(f33427)) {
                    c = 'H';
                    break;
                }
                c = 65535;
                break;
            case 2117435870:
                if (str.equals(f33315)) {
                    c = ':';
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
                return HyBid.class;
            case 1:
                return AdCache.class;
            case 2:
                return UserDataManager.class;
            case 3:
                return ImpressionManager.class;
            case 4:
                return RequestManager.class;
            case 5:
                return AdSourceConfig.class;
            case 6:
                return HyBidAdSource.class;
            case 7:
                return VastTagAdSource.class;
            case '\b':
                return Auction.class;
            case '\t':
                return BannerPresenterFactory.class;
            case '\n':
                return MraidAdPresenter.class;
            case 11:
                return VastAdPresenter.class;
            case '\f':
                return BrowserManager.class;
            case '\r':
                return HyBidInterstitialAd.class;
            case 14:
                return HyBidInterstitialBroadcastReceiver.class;
            case 15:
                return HyBidInterstitialBroadcastSender.class;
            case 16:
                return PNInterstitialAd.class;
            case 17:
                return InterstitialPresenterDecorator.class;
            case 18:
                return InterstitialPresenterFactory.class;
            case 19:
                return MraidInterstitialPresenter.class;
            case 20:
                return VastInterstitialPresenter.class;
            case 21:
            case 22:
                return HyBidInterstitialActivity.class;
            case 23:
            case 24:
                return MraidInterstitialActivity.class;
            case 25:
            case 26:
                return VastInterstitialActivity.class;
            case 27:
                return Ad.class;
            case 28:
                return AdData.class;
            case 29:
                return AdExt.class;
            case 30:
                return AdResponse.class;
            case 31:
                return AdvertisingInfo.class;
            case ' ':
                return RemoteConfigAppInfo.class;
            case '!':
                return VASTtag.class;
            case '\"':
                return MRAIDView.class;
            case '#':
                return MRAIDInterstitial.class;
            case '$':
                return MRAIDBanner.class;
            case '%':
                return AdPresenterDecorator.class;
            case '&':
                return PresenterFactory.class;
            case '\'':
                return HyBidRewardedAd.class;
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                return HyBidRewardedBroadcastReceiver.class;
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                return HyBidRewardedBroadcastSender.class;
            case '*':
                return RewardedPresenterDecorator.class;
            case '+':
                return RewardedPresenterFactory.class;
            case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                return VastRewardedPresenter.class;
            case SDK_INIT_API_VALUE:
            case AD_START_EVENT_VALUE:
                return HyBidRewardedActivity.class;
            case AD_CLICK_EVENT_VALUE:
            case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                return VastRewardedActivity.class;
            case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                return PNAdView.class;
            case '2':
                return HyBidAdView.class;
            case AD_REWARD_USER_VALUE:
                return HyBidBannerAdView.class;
            case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                return HyBidLeaderboardAdView.class;
            case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                return HyBidMRectAdView.class;
            case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                return PNAPIContentInfoView.class;
            case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                return PNBannerAdView.class;
            case AD_VISIBILITY_VALUE:
                return PNMRectAdView.class;
            case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                return PNWebView.class;
            case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                return VideoAd.class;
            case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                return VideoAdListener.class;
            case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                return VideoAdView.class;
            case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                return VastProcessor.class;
            case '>':
                return PlayerInfo.class;
            case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                return HyBidInterstitialAd.Listener.class;
            case '@':
                return HyBidRewardedAd.Listener.class;
            case 'A':
                return HyBidAdView.Listener.class;
            case BLACK_SCREEN_IS_DETECTED_VALUE:
                return C4672.class;
            case NATIVE_PLAY_ASSET_TYPE_VALUE:
                return AdParams.class;
            case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                return ViewControllerVast.class;
            case 'E':
                return VideoAdController.class;
            case ASSET_DOWNLOAD_RETRY_STATUS_VALUE:
                return VideoClicks.class;
            case AD_VISIBLE_DURATION_MS_VALUE:
                return ClickThrough.class;
            case VM_TEMPLATE_CACHE_HIT_VALUE:
                return ClickTracking.class;
            case VM_TEMPLATE_PRE_DOWNLOAD_STATUS_VALUE:
                return Companion.class;
            case CREATIVE_TRIGGERED_REDIRECT_VALUE:
                return CompanionAds.class;
            case BANNER_SIZE_NEGOTIATED_VALUE:
                return CompanionClickThrough.class;
            case DNS_OVER_HTTP_FLOW_VALUE:
                return CompanionClickTracking.class;
            case TEMP_PLACEMENT_BID_LOAD_VALUE:
                return Creative.class;
            case NATIVE_IMAGE_DOWNSAMPLED_VALUE:
                return Creatives.class;
            case 'O':
                return InLine.class;
            case 'P':
                return VastAdSource.class;
            case 'Q':
                return MediaFile.class;
            case EMBEDDED_BROWSER_STORE_PRESENTED_VALUE:
                return MediaFiles.class;
            case EMBEDDED_BROWSER_FALLBACK_VALUE:
                return StaticResource.class;
            case EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE:
                return Vast.class;
            case EMBEDDED_BROWSER_APP_OPENED_VALUE:
                return Wrapper.class;
            case DEEPLINK_OPEN_ATTEMPTED_VALUE:
                return VASTAdTagURI.class;
            case ILRD_SUBSCRIPTION_RESULT_VALUE:
                return CreativeParams.class;
            default:
                return null;
        }
    }
}
