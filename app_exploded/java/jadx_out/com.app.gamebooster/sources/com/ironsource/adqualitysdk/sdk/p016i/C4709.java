package com.ironsource.adqualitysdk.sdk.p016i;

import com.amazon.aps.ads.Aps;
import com.amazon.aps.ads.ApsAd;
import com.amazon.aps.ads.ApsAdController;
import com.amazon.aps.ads.ApsAdRequest;
import com.amazon.aps.ads.ApsAdView;
import com.amazon.aps.ads.activity.ApsAdActivity;
import com.amazon.aps.ads.activity.ApsInterstitialActivity;
import com.amazon.aps.ads.listeners.ApsAdListener;
import com.amazon.aps.ads.listeners.ApsAdRequestListener;
import com.amazon.aps.ads.model.ApsAdFormat;
import com.amazon.aps.ads.model.ApsAdType;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.DTBActivity;
import com.amazon.device.ads.DTBAdActivity;
import com.amazon.device.ads.DTBAdBannerListener;
import com.amazon.device.ads.DTBAdBaseBannerListener;
import com.amazon.device.ads.DTBAdBaseInterstitialListener;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdExpandedListener;
import com.amazon.device.ads.DTBAdInterstitial;
import com.amazon.device.ads.DTBAdInterstitialListener;
import com.amazon.device.ads.DTBAdListener;
import com.amazon.device.ads.DTBAdLoader;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.amazon.device.ads.DTBAdView;
import com.amazon.device.ads.DTBAdViewSupportClient;
import com.amazon.device.ads.DTBFetchFactory;
import com.amazon.device.ads.DTBFetchManager;
import com.amazon.device.ads.DTBInterstitialActivity;
import com.amazon.device.ads.DTBRenderer;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.宀 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4709 extends AbstractC4076 {

    /* renamed from: סּ */
    public static final String f33890 = StringFog.decrypt("Jy3RaOI8ljI5\n", "QEilKZJM3Vc=\n");

    /* renamed from: טּ */
    public static final String f33889 = StringFog.decrypt("icem3tXbWamow7Hs391DiIDRpvnezF8=\n", "7qLSmLCvOsE=\n");

    /* renamed from: ﬤ */
    public static final String f33888 = StringFog.decrypt("ZJbp1ErX5TxznPPmS8fpK0qX\n", "A/OdlS6FgE8=\n");

    /* renamed from: 爫 */
    public static final String f33887 = StringFog.decrypt("beEo7Q3w1nd66zLfDOvedHjhL98Azd1ReOg=\n", "CoRcrGmiswQ=\n");

    /* renamed from: 乁 */
    public static final String f33886 = StringFog.decrypt("8/0KppdWGXLk9xCUllYZb/D9DI6dYzFg5A==\n", "lJh+5/MEfAE=\n");

    /* renamed from: 丫 */
    public static final String f33885 = StringFog.decrypt("1loIj/ekEfbBUBK99qQR69VaDqf9kTbw31sQqw==\n", "sT98zpP2dIU=\n");

    /* renamed from: ヶ */
    public static final String f33884 = StringFog.decrypt("/apW7gorYxn2u3TDCyhtLf68cM8eOGcf7oxX2Rsibzz7vUPHHA==\n", "ms8iqm9NAmw=\n");

    /* renamed from: ヮ */
    public static final String f33883 = StringFog.decrypt("BdujJ4God3US0bkVgLt2dQ==\n", "Yr7XZuX6EgY=\n");

    /* renamed from: リ */
    public static final String f33882 = StringFog.decrypt("t1ZvuWJPYb+gXHWLY012pbNWS5dvc3A=\n", "0DMb+AYdBMw=\n");

    /* renamed from: ト */
    public static final String f33881 = StringFog.decrypt("XlSXZcMSsR9cYo9L0xSNLH0=\n", "OTHjJKdB2GU=\n");

    /* renamed from: ゥ */
    public static final String f33880 = StringFog.decrypt("cZoz5rEXeBFzviPzrDR0\n", "Fv9Hp9VEEWs=\n");

    /* renamed from: へ */
    public static final String f33879 = StringFog.decrypt("J2/A3sTwVUwlWsH988ZIQilk0+w=\n", "QAq0n6CjPDY=\n");

    /* renamed from: っ */
    public static final String f33878 = StringFog.decrypt("CuLvj+xuo+kq/9qOzXSt5Rf4z4f+Yw==\n", "Y5Gu678H2Yw=\n");

    /* renamed from: く */
    public static final String f33877 = StringFog.decrypt("YTUnoWvAxWhEIjajd+PwSXYoMLlSxP9LZSIwjX7V\n", "AkdCwB+lkSo=\n");

    /* renamed from: Ↄ */
    public static final String f33876 = StringFog.decrypt("K1JKw3LKkY0NWErBc9uqvRtFXdRvzKA=\n", "SCAvogavxc8=\n");

    /* renamed from: Ⅽ */
    public static final String f33875 = StringFog.decrypt("YktDviftdU91QVmMJvxiWWRaXokm9nQ=\n", "BS43/0O/EDw=\n");

    /* renamed from: K */
    public static final String f33874 = StringFog.decrypt("rU5boxXmstSeS32vHeE=\n", "7CoJxnKPwaA=\n");

    /* renamed from: Ύ */
    public static final String f33873 = StringFog.decrypt("qz5JKnljD16GHnI=\n", "72oLaxoXZig=\n");

    /* renamed from: Ὺ */
    public static final String f33872 = StringFog.decrypt("l3k/8zSP2MCbeHy5MJTQ2ZE4M7kmzP3utlcxqTyU0M6N\n", "9BZS3VXiubo=\n");

    /* renamed from: Ῡ */
    public static final String f33871 = StringFog.decrypt("v/B0y2PfdMuI0F/2ZMp9+JjQX/Rk32g=\n", "+6Q2gg2rEbk=\n");

    /* renamed from: Ῠ */
    public static final String f33870 = StringFog.decrypt("LPGKi7DPlLwg8MnBtNScpSqwhsGijLGSDdeJ0bTQhrIm6o7EveOWsibojtGo\n", "T57npdGi9cY=\n");

    /* renamed from: Ὑ */
    public static final String f33869 = StringFog.decrypt("KCvkYY1ZGnUFCc9UkA==\n", "bH+mIOkYeQE=\n");

    /* renamed from: Ṿ */
    public static final String f33868 = StringFog.decrypt("EfA/QORwP3Ud8XwK4Gs3bBexMwr2MxpbMN42L+ZpN3kb6ys=\n", "cp9SboUdXg8=\n");

    /* renamed from: Ḽ */
    public static final String f33867 = StringFog.decrypt("/jTJpaIKBgnfEviQrzcBHNY=\n", "umCL5MZDaH0=\n");

    /* renamed from: Ḹ */
    public static final String f33866 = StringFog.decrypt("5PyX/ugGDUjEzac=\n", "oKjVv4xKYik=\n");

    /* renamed from: Ḟ */
    public static final String f33865 = StringFog.decrypt("Y4kZjMZahpJSuCi5\n", "J91bzaII4+M=\n");

    /* renamed from: ᵆ */
    public static final String f33864 = StringFog.decrypt("N5+4ZYEhR7ADpJRXgA==\n", "c8v6JOVzIsM=\n");

    /* renamed from: ᘥ */
    public static final String f33863 = StringFog.decrypt("pVB7aRSzfyOW\n", "4QQ5KHDlFkY=\n");

    /* renamed from: ᗀ */
    public static final String f33862 = StringFog.decrypt("UxerJtExfaJy\n", "F0PpZ7ViFNg=\n");

    /* renamed from: ᖺ */
    public static final String f33861 = StringFog.decrypt("10KhGmfV13HbQ+JQY87faNEDrVB1lvJf9myoYm/dwQ==\n", "tC3MNAa4tgs=\n");

    /* renamed from: ᖸ */
    public static final String f33860 = StringFog.decrypt("YE/aJ9Kbuc9TSO0WxqKi3md38QPYuQ==\n", "JBuYZrbN0Ko=\n");

    /* renamed from: ᖭ */
    public static final String f33859 = StringFog.decrypt("X98bXlfxn7Rd6jpsXfeF\n", "G4tZGDKF/Nw=\n");

    /* renamed from: ᖫ */
    public static final String f33858 = StringFog.decrypt("ec6Qi7/vciVw+7ysvf5j\n", "PZrSzdqbEU0=\n");

    /* renamed from: ᖩ */
    public static final String f33857 = StringFog.decrypt("2P4miwx6D37uzxY=\n", "nKpk2WkUaxs=\n");

    /* renamed from: ᖅ */
    public static final String f33856 = StringFog.decrypt("FUuv6kBnzV4/ep/nTVbYVT96nw==\n", "UR/tqyQlrDA=\n");

    /* renamed from: ᕆ */
    public static final String f33855 = StringFog.decrypt("XVV3vDiw4qV8Q1STMpfxmnByQZgyl/E=\n", "GQE1/Vzyg9Y=\n");

    /* renamed from: ᕄ */
    public static final String f33854 = StringFog.decrypt("3fg7J+1BwcT85RcS7HHTw/DYEAflT8nE7ckXA/s=\n", "max5ZokDoLc=\n");

    /* renamed from: ᕃ */
    public static final String f33853 = StringFog.decrypt("bwXNKRmQR3BHM+4LFg==\n", "K1GPaH3TJhw=\n");

    /* renamed from: ᕂ */
    public static final String f33852 = StringFog.decrypt("/S0qzDx9X+fYFwzoPHRO5M0cBugq\n", "uXlojVg4J5c=\n");

    /* renamed from: ᔽ */
    public static final String f33851 = StringFog.decrypt("kzvlvZkJxSWyHdSIlDTCMLsjzo+JJcU0pQ==\n", "12+n/P1Aq1E=\n");

    /* renamed from: ᔺ */
    public static final String f33850 = StringFog.decrypt("H9N+ctBTdSkv4lJWxg==\n", "W4c8M7QfHFo=\n");

    /* renamed from: ᔹ */
    public static final String f33849 = StringFog.decrypt("IfL+57bPj6QH+NL1sOOJsQ==\n", "dbCzhtiu6ME=\n");

    /* renamed from: ᔲ */
    public static final String f33848 = StringFog.decrypt("RXsO9RvZoZx+SxjoDMy9i3Q=\n", "ETlLjX661Og=\n");

    /* renamed from: ᔱ */
    public static final String f33847 = StringFog.decrypt("g4kIBEjmgKixjRI5T/OJm6GNEjtP5pw=\n", "wvl7TSaS5do=\n");

    /* renamed from: ᓮ */
    public static final String f33846 = StringFog.decrypt("YwbK7utEHI5vB4mh+lpTlWQaiaHpXRSCaR3e7stZDr1uHcKy+V0UgGkIy4HpXRSCaR3e\n", "AGmnwIopffQ=\n");

    /* renamed from: ᐱ */
    public static final String f33845 = StringFog.decrypt("fGMpjfr1ToRUZTO45w==\n", "PRNazJ60LfA=\n");

    /* renamed from: Ꮭ */
    public static final String f33844 = StringFog.decrypt("l0KsUsUBVfqbQ+8d1B8a4ZBe7x3HGF32nVm4UuUcR8GQbKIIzRpd9I0=\n", "9C3BfKRsNIA=\n");

    /* renamed from: Ꮧ */
    public static final String f33843 = StringFog.decrypt("84eTUyCrDyXF\n", "svfgEkT9ZkA=\n");

    /* renamed from: პ */
    public static final String f33842 = StringFog.decrypt("g2eX\n", "whfkF/aeTps=\n");

    /* renamed from: ე */
    public static final String f33841 = StringFog.decrypt("b3qi4S8=\n", "LgrRoEuOVww=\n");

    /* renamed from: ງ */
    public static final String f33840 = StringFog.decrypt("NjFvFSAq82QDM3M4KAzu\n", "d0EcVERpnAo=\n");

    /* renamed from: อ */
    public static final String f33839 = StringFog.decrypt("ZCmXQvzbN7xRPIpm6g==\n", "JVnkA5iXXs8=\n");

    /* renamed from: ม */
    public static final String f33838 = StringFog.decrypt("UBCHdQzfVKZkBYdAJORCo3QOkUY=\n", "EWD0NGiNMdc=\n");

    /* renamed from: น */
    public static final String f33837 = StringFog.decrypt("CNFCFk0mGa0kwEU=\n", "SaExVylgdt8=\n");

    /* renamed from: ต */
    public static final String f33836 = StringFog.decrypt("nt8IWOm/uC66\n", "3697GY3rwV4=\n");

    /* renamed from: ฑ */
    public static final String f33835 = StringFog.decrypt("y+jr4TumZr3//evU\n", "ipiYoF/0A8w=\n");

    /* renamed from: ঢ় */
    public static final String f33834 = StringFog.decrypt("MTE5oktj/6wEMTyWXmPK\n", "VlRN4zsQvsg=\n");

    /* renamed from: ষ */
    public static final String f33833 = StringFog.decrypt("iWnXjk+WqB6IYw==\n", "7gyjzCby4XA=\n");

    /* renamed from: ঘ */
    public static final String f33832 = StringFog.decrypt("OA7BbtH49gAPBNxQ1w==\n", "X2u1PqORlWU=\n");

    /* renamed from: খ */
    public static final String f33831 = StringFog.decrypt("NQzEFmD0DpcnANQ=\n", "UmmwRQybesI=\n");

    /* renamed from: এ */
    public static final String f33830 = StringFog.decrypt("jM2LeQJXjv2tx41VE1A=\n", "66j/OHIkz5k=\n");

    /* renamed from: ऱ */
    public static final String f33829 = StringFog.decrypt("/+efmll5J57855k=\n", "mILr2z01SP8=\n");

    /* renamed from: ܟ */
    public static final String f33828 = StringFog.decrypt("8Miqjj93FPfg\n", "l63ez1shfZI=\n");

    public C4709(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        Matcher matcher = Pattern.compile(StringFog.decrypt("2tbLA8XfuHSp188FtA==\n", "9PzmK56D3Fo=\n")).matcher(AdRegistration.getVersion());
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(f33890, new C4850(this));
        hashMap.put(f33889, new C4822(this));
        hashMap.put(f33888, new C4821(this));
        hashMap.put(f33875, new C4812(this));
        hashMap.put(f33887, new C4810(this));
        hashMap.put(f33886, new C4804(this));
        hashMap.put(f33885, new C4747(this));
        hashMap.put(f33884, new C4739(this));
        hashMap.put(f33883, new C4737(this));
        hashMap.put(f33882, new C4886(this));
        hashMap.put(f33881, new C4879(this));
        hashMap.put(f33880, new C4877(this));
        hashMap.put(f33879, new C4874(this));
        hashMap.put(f33878, new C4873(this));
        hashMap.put(f33877, new C4872(this));
        hashMap.put(f33876, new C4870(this));
        hashMap.put(f33834, new C4857(this));
        hashMap.put(f33833, new C4852(this));
        hashMap.put(f33832, new C4851(this));
        hashMap.put(f33831, new C4849(this));
        hashMap.put(f33830, new C4840(this));
        hashMap.put(f33829, new C4839(this));
        hashMap.put(f33828, new C4829(this));
        return hashMap;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final String mo20467() {
        return AdRegistration.getVersion();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -2137858584:
                if (str.equals(f33866)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -2133119933:
                if (str.equals(f33840)) {
                    c = '\"';
                    break;
                }
                c = 65535;
                break;
            case -1987686071:
                if (str.equals(f33850)) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case -1885106463:
                if (str.equals(f33873)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1879113962:
                if (str.equals(f33862)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -1879025222:
                if (str.equals(f33863)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -1554728876:
                if (str.equals(f33870)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1464660218:
                if (str.equals(f33854)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case -1358954558:
                if (str.equals(f33859)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case -1293925587:
                if (str.equals(f33871)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1291566264:
                if (str.equals(f33835)) {
                    c = '\'';
                    break;
                }
                c = 65535;
                break;
            case -1092884085:
                if (str.equals(f33868)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1090060454:
                if (str.equals(f33865)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -832298225:
                if (str.equals(f33849)) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case -791598050:
                if (str.equals(f33837)) {
                    c = '%';
                    break;
                }
                c = 65535;
                break;
            case -723985259:
                if (str.equals(f33857)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case -696695160:
                if (str.equals(f33872)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -694845532:
                if (str.equals(f33869)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -466918522:
                if (str.equals(f33855)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case -341719851:
                if (str.equals(f33856)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case -300800492:
                if (str.equals(f33848)) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case -197992833:
                if (str.equals(f33847)) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case -27446238:
                if (str.equals(f33852)) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 66052:
                if (str.equals(f33842)) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case 63478087:
                if (str.equals(f33841)) {
                    c = '!';
                    break;
                }
                c = 65535;
                break;
            case 355568411:
                if (str.equals(f33839)) {
                    c = '#';
                    break;
                }
                c = 65535;
                break;
            case 568188517:
                if (str.equals(f33858)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 620798166:
                if (str.equals(f33864)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 788901082:
                if (str.equals(f33853)) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 1036908700:
                if (str.equals(f33874)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1251356764:
                if (str.equals(f33844)) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case 1306698049:
                if (str.equals(f33867)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1328085269:
                if (str.equals(f33851)) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 1340383521:
                if (str.equals(f33836)) {
                    c = '&';
                    break;
                }
                c = 65535;
                break;
            case 1340427404:
                if (str.equals(f33843)) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case 1600627740:
                if (str.equals(f33838)) {
                    c = '$';
                    break;
                }
                c = 65535;
                break;
            case 1648408950:
                if (str.equals(f33845)) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case 1713728997:
                if (str.equals(f33846)) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case 2019413793:
                if (str.equals(f33861)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 2144664800:
                if (str.equals(f33860)) {
                    c = 14;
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
                return AdRegistration.class;
            case 1:
            case 2:
                return DTBActivity.class;
            case 3:
            case 4:
                return DTBInterstitialActivity.class;
            case 5:
            case 6:
                return DTBAdActivity.class;
            case 7:
                return DTBAdInterstitial.class;
            case '\b':
                return DTBAdLoader.class;
            case '\t':
                return DTBAdRequest.class;
            case '\n':
                return DTBAdResponse.class;
            case 11:
            case '\f':
                return DTBAdView.class;
            case '\r':
                return DTBAdSize.class;
            case 14:
                return DTBAdViewSupportClient.class;
            case 15:
                return DTBFetchFactory.class;
            case 16:
                return DTBFetchManager.class;
            case 17:
                return DTBRenderer.class;
            case 18:
                return DTBAdBannerListener.class;
            case 19:
                return DTBAdBaseBannerListener.class;
            case 20:
                return DTBAdBaseInterstitialListener.class;
            case 21:
                return DTBAdCallback.class;
            case 22:
                return DTBAdExpandedListener.class;
            case 23:
                return DTBAdInterstitialListener.class;
            case 24:
                return DTBAdListener.class;
            case 25:
                return C4717.class;
            case 26:
                return C4734.class;
            case 27:
            case 28:
                return ApsInterstitialActivity.class;
            case 29:
            case 30:
                return ApsAdActivity.class;
            case 31:
                return ApsAdView.class;
            case ' ':
                return Aps.class;
            case '!':
                return ApsAd.class;
            case '\"':
                return ApsAdController.class;
            case '#':
                return ApsAdListener.class;
            case '$':
                return ApsAdRequestListener.class;
            case '%':
                return ApsAdFormat.class;
            case '&':
                return ApsAdType.class;
            case '\'':
                return ApsAdRequest.class;
            default:
                return null;
        }
    }
}
