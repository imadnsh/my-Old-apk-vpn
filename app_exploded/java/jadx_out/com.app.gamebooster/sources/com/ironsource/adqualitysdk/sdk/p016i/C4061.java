package com.ironsource.adqualitysdk.sdk.p016i;

import com.explorestack.iab.mraid.MraidActivity;
import com.explorestack.iab.mraid.MraidAdView;
import com.explorestack.iab.mraid.MraidDialogActivity;
import com.explorestack.iab.mraid.MraidInterstitial;
import com.explorestack.iab.mraid.MraidInterstitialListener;
import com.explorestack.iab.mraid.MraidView;
import com.explorestack.iab.mraid.MraidViewListener;
import com.explorestack.iab.vast.VastViewListener;
import com.explorestack.iab.vast.activity.VastActivity;
import com.explorestack.iab.vast.activity.VastView;
import com.explorestack.protobuf.adcom.Ad;
import com.ironsource.C3597R5;
import com.ironsource.adqualitysdk.sdk.StringFog;
import io.bidmachine.AdContentType;
import io.bidmachine.AdFullScreenListener;
import io.bidmachine.AdListener;
import io.bidmachine.AdRequest;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.AdView;
import io.bidmachine.AdsType;
import io.bidmachine.BidMachine;
import io.bidmachine.BidMachineAd;
import io.bidmachine.CreativeFormat;
import io.bidmachine.FullScreenAd;
import io.bidmachine.ImageData;
import io.bidmachine.MediaAssetType;
import io.bidmachine.banner.BannerListener;
import io.bidmachine.banner.BannerView;
import io.bidmachine.interstitial.InterstitialAd;
import io.bidmachine.interstitial.InterstitialListener;
import io.bidmachine.nativead.NativeAd;
import io.bidmachine.nativead.NativeListener;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.NativeMediaView;
import io.bidmachine.nativead.view.VideoPlayerActivity;
import io.bidmachine.protobuf.RequestExtension;
import io.bidmachine.rendering.measurer.BaseCompositeMeasurer;
import io.bidmachine.rendering.measurer.CompositeHtmlMeasurer;
import io.bidmachine.rendering.measurer.CompositeVideoMeasurer;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.measurer.Measurer;
import io.bidmachine.rendering.measurer.MeasurerFactory;
import io.bidmachine.rendering.measurer.VideoMeasurer;
import io.bidmachine.rewarded.RewardedAd;
import io.bidmachine.rewarded.RewardedListener;
import io.bidmachine.richmedia.RichMediaListener;
import io.bidmachine.richmedia.RichMediaView;
import java.util.HashMap;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.λ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4061 extends AbstractC4076 {

    /* renamed from: סּ */
    public static final String f31705 = StringFog.decrypt("xpJa4+X4TyrAjm/D4Q==\n", "ofcup4yLP0Y=\n");

    /* renamed from: טּ */
    public static final String f31704 = StringFog.decrypt("999hp3wNYdvR3ng=\n", "kLoV8RVpBLQ=\n");

    /* renamed from: ﬤ */
    public static final String f31703 = StringFog.decrypt("a5wJDqJtWD9llw==\n", "DPl9T8YCNV4=\n");

    /* renamed from: 爫 */
    public static final String f31702 = StringFog.decrypt("WsXxXjbsBltU1uBUIA==\n", "PaCFHUSJZy8=\n");

    /* renamed from: 乁 */
    public static final String f31701 = StringFog.decrypt("HsfYaUdt4Jwc\n", "eaKsKzIDhPA=\n");

    /* renamed from: 丫 */
    public static final String f31700 = StringFog.decrypt("c9rGrBWWtSZ1xg==\n", "FL+y6HzlxUo=\n");

    /* renamed from: ヶ */
    public static final String f31699 = StringFog.decrypt("EdZO8dQkgEoXynjU0zmVVA==\n", "drM6tb1X8CY=\n");

    /* renamed from: ヮ */
    public static final String f31698 = StringFog.decrypt("IleYqhfWH3Q3d5ScJsoeZSp+hZsC\n", "RTLs6Ha4cRE=\n");

    /* renamed from: リ */
    public static final String f31697 = StringFog.decrypt("9WhihX2JMUU=\n", "kg0W0xTtVCo=\n");

    /* renamed from: ト */
    public static final String f31696 = StringFog.decrypt("uTkdl4xM2X2xKAaenUv9\n", "3lxp0vQ4iQ8=\n");

    /* renamed from: ゥ */
    public static final String f31695 = StringFog.decrypt("53OQo+1vfMP0ZI2P8w==\n", "gBbk4ZQbGZA=\n");

    /* renamed from: へ */
    public static final String f31694 = StringFog.decrypt("A4dtFDYXZJsPmU0eNhdkmw+Z\n", "Yf4ZcWVjFvI=\n");

    /* renamed from: っ */
    public static final String f31693 = StringFog.decrypt("EXeMLIGnTrobd5YIpKI=\n", "dhL4fO3GLd8=\n");

    /* renamed from: く */
    public static final String f31692 = StringFog.decrypt("GeOW65n/H9cb\n", "fobiqv2rZqc=\n");

    /* renamed from: Ↄ */
    public static final String f31691 = StringFog.decrypt("A9HC02Ry9s0W/dI=\n", "ZLS2gAEemqg=\n");

    /* renamed from: Ⅽ */
    public static final String f31690 = StringFog.decrypt("Pw7vKOgWZs8/H/IV7wNv8SUY7wToB3E=\n", "TGubYYZiA70=\n");

    /* renamed from: K */
    public static final String f31689 = StringFog.decrypt("zgST954TfTPZBIPpkhdoJNMElQ==\n", "vWHnpftkHEE=\n");

    /* renamed from: Ύ */
    public static final String f31688 = StringFog.decrypt("O1G8N69dDcw6eKEGulYNzDo=\n", "SDTIdc4zY6k=\n");

    /* renamed from: Ὺ */
    public static final String f31687 = StringFog.decrypt("etrT30LAe1ZP6unASQ==\n", "O76QsCy0Hjg=\n");

    /* renamed from: Ῡ */
    public static final String f31686 = StringFog.decrypt("J3oBbCX5ecYf\n", "Zh5FBVaJFac=\n");

    /* renamed from: Ῠ */
    public static final String f31685 = StringFog.decrypt("7gwKfitkSw==\n", "r2hcF08BJCs=\n");

    /* renamed from: Ὑ */
    public static final String f31684 = StringFog.decrypt("5EydsDHauezXTb6rEd+Z+8BGvrc=\n", "pSjbxV226o8=\n");

    /* renamed from: Ṿ */
    public static final String f31683 = StringFog.decrypt("jakvar14Taapvw==\n", "zM1jA84MKMg=\n");

    /* renamed from: Ḽ */
    public static final String f31682 = StringFog.decrypt("evMAY4kjad9P\n", "O5dSBvhWDKw=\n");

    /* renamed from: Ḹ */
    public static final String f31681 = StringFog.decrypt("fFVIntcjpI9JYXuJxzukiFhDaQ==\n", "PTEa+6ZWwfw=\n");

    /* renamed from: Ḟ */
    public static final String f31680 = StringFog.decrypt("gUx0Xrvemg==\n", "wCgHCsKu/1Q=\n");

    /* renamed from: ᵆ */
    public static final String f31679 = StringFog.decrypt("R/65QinL\n", "BprvK0y85Ww=\n");

    /* renamed from: ᘥ */
    public static final String f31678 = StringFog.decrypt("d1ksxSYyfupGTCfFJjI=\n", "NThCq0NAMoM=\n");

    /* renamed from: ᗀ */
    public static final String f31677 = StringFog.decrypt("7rBf9UJ9P2XJpg==\n", "rNExmycPaQw=\n");

    /* renamed from: ᖺ */
    public static final String f31676 = StringFog.decrypt("1l4VIfg/+ArcWVIt9HX3CtFfXjG/GfQF0VRJFfg+4g==\n", "vzE7Q5FblWs=\n");

    /* renamed from: ᖸ */
    public static final String f31675 = StringFog.decrypt("2DJ5SNRd7ZL0Pg==\n", "mlsdBbU+hfs=\n");

    /* renamed from: ᖭ */
    public static final String f31674 = StringFog.decrypt("tU71KayFrHCZQtAA\n", "9yeRZM3mxBk=\n");

    /* renamed from: ᖫ */
    public static final String f31673 = StringFog.decrypt("VB+e8cZK9G5RAon901c=\n", "F237kLIjggs=\n");

    /* renamed from: ᖩ */
    public static final String f31672 = StringFog.decrypt("9FPwQ72gdTrc\n", "vT6RJNjkFE4=\n");

    /* renamed from: ᖅ */
    public static final String f31671 = StringFog.decrypt("eKu9olLan2xFrKirYc0=\n", "McXJxyCp6wU=\n");

    /* renamed from: ᕆ */
    public static final String f31670 = StringFog.decrypt("i4qrqH40itK2jb6hQC6Nz6eKur8=\n", "wuTfzQxH/rs=\n");

    /* renamed from: ᕄ */
    public static final String f31669 = StringFog.decrypt("32tz7fm4IA38cF7l\n", "mR4fgarbUmg=\n");

    /* renamed from: ᕃ */
    public static final String f31668 = StringFog.decrypt("uYRZea+OJbKRlWlpvqo=\n", "9OE9EM7PVsE=\n");

    /* renamed from: ᕂ */
    public static final String f31667 = StringFog.decrypt("+HhKRAgAB/LC\n", "tR0uLWlWbpc=\n");

    /* renamed from: ᔽ */
    public static final String f31666 = StringFog.decrypt("1UbZRBsIKjLfQZ5IF0IpMshAgUMTCGkl1UyACD8JIzrdf55DBQ==\n", "vCn3JnJsR1M=\n");

    /* renamed from: ᔺ */
    public static final String f31665 = StringFog.decrypt("rlZWEpndyG0=\n", "4Dcie++4iQk=\n");

    /* renamed from: ᔹ */
    public static final String f31664 = StringFog.decrypt("qxJLSAGJSueWB1pPEp4=\n", "5XM/IXfsBo4=\n");

    /* renamed from: ᔲ */
    public static final String f31663 = StringFog.decrypt("EUbuwiN6OiY7Tvv9PHoA\n", "Xyeaq1Ufd0M=\n");

    /* renamed from: ᔱ */
    public static final String f31662 = StringFog.decrypt("CR31iyUV9zkaHA==\n", "W3iC6ldxkl0=\n");

    /* renamed from: ᓮ */
    public static final String f31661 = StringFog.decrypt("sCMC/+c3fzOuLwbq8D1/JQ==\n", "4kZ1npVTGlc=\n");

    /* renamed from: ᐱ */
    public static final String f31660 = StringFog.decrypt("JtOPwzG8l9AV9oXYCLyd3AY=\n", "dLrsq3zZ87k=\n");

    /* renamed from: Ꮭ */
    public static final String f31659 = StringFog.decrypt("x/nT1zvfYEf0xtnaAQ==\n", "lZCwv3a6BC4=\n");

    /* renamed from: Ꮧ */
    public static final String f31658 = StringFog.decrypt("6CCcbgIu37XiJ9tiDmTAveIn32kPI9P60ybRZCYv1r3gGdtpHA==\n", "gU+yDGtKstQ=\n");

    /* renamed from: პ */
    public static final String f31657 = StringFog.decrypt("x/Shef+oSwvo+Ldd84xOHPjpvA==\n", "kZ3FHJD4J2o=\n");

    /* renamed from: ე */
    public static final String f31656 = StringFog.decrypt("c2lDBVQV3e15bgQJWF/e7W5vGwJcFZ76c2MaSWsY1Ol1VgEGRBTCzXlyBBFUBck=\n", "GgZtZz1xsIw=\n");

    /* renamed from: ງ */
    public static final String f31655 = StringFog.decrypt("xUuMZv5IRQrvWph96FJeIQ==\n", "ly79E5s7MU8=\n");

    /* renamed from: อ */
    public static final String f31654 = StringFog.decrypt("h0s=\n", "xi8GtAOQQzc=\n");

    /* renamed from: ม */
    public static final String f31653 = StringFog.decrypt("CoMnHXTb9Fouhy8AaQ==\n", "R/FGdBCaly4=\n");

    /* renamed from: น */
    public static final String f31652 = StringFog.decrypt("gs3IWE40sUeO0MAFXy2iQM/LxBQFIbNKiMaLO1ktqE+gwdEfXSW1Ug==\n", "4aKlditMwSs=\n");

    /* renamed from: ต */
    public static final String f31651 = StringFog.decrypt("F9BQKcIoBl02zVYBxRgGSjPWSA==\n", "WqIxQKZsbzw=\n");

    /* renamed from: ฑ */
    public static final String f31650 = StringFog.decrypt("Ky5RjhN5mpEnM1nTAmCJlmYoXcJYbJicISUS7QRgg5kMKF3MGWarnjwoSskCeA==\n", "SEE8oHYB6v0=\n");

    /* renamed from: ঢ় */
    public static final String f31649 = StringFog.decrypt("kdFzjWCX3Wy50WGQbaraebA=\n", "3KMS5ATesxg=\n");

    /* renamed from: ষ */
    public static final String f31648 = StringFog.decrypt("nyG150g9sZy3Iaf6RQC2ib4fvf1YEbGNoA==\n", "0lPUjix03+g=\n");

    /* renamed from: ঘ */
    public static final String f31647 = StringFog.decrypt("/MadiXWITCvG\n", "sbT84BHeJU4=\n");

    /* renamed from: খ */
    public static final String f31646 = StringFog.decrypt("gsk56CX3FvaO1DG1NO4F8c/PNaRu4hT7iMJ6izLuD/63zzGx\n", "4aZUxkCPZpo=\n");

    /* renamed from: এ */
    public static final String f31645 = StringFog.decrypt("4A9zVOs8oynaMXtO+w+kKd8=\n", "rX0SPY9qykw=\n");

    /* renamed from: ऱ */
    public static final String f31644 = StringFog.decrypt("RCnEODVKvp9kIcM1\n", "Eki3THQpyvY=\n");

    /* renamed from: ܟ */
    public static final String f31643 = StringFog.decrypt("8o/Qj3iTUUH+ktjSaYpCRr+J3MMznUBe5c7cwmmCV0TlmZP3fJhVbPKU1Nd0n1g=\n", "keC9oR3rIS0=\n");

    /* renamed from: ܘ */
    public static final String f31642 = StringFog.decrypt("D+Jri5KK+Vk=\n", "WYMY/8TjnC4=\n");

    /* renamed from: ے */
    public static final String f31641 = StringFog.decrypt("cS4ywbQP2qp9MzqcpRbJrTwoPo3/Acu1Zm8+jKUe3K9mOHG5sATekHskKA==\n", "EkFf79F3qsY=\n");

    /* renamed from: ۉ */
    public static final String f31640 = StringFog.decrypt("Ypnww2TqgCtGjuY=\n", "L+uRqgCr5H0=\n");

    /* renamed from: ۅ */
    public static final String f31639 = StringFog.decrypt("c3yfmUr8eMp/YZfEW+VrzT56k9UB6XrHeXfc+l3lYcJRd6TeSvM=\n", "EBPyty+ECKY=\n");

    /* renamed from: ڑ */
    public static final String f31638 = StringFog.decrypt("CSLYBux1wwETKtgG33LDBA==\n", "X0OrcrocpnY=\n");

    /* renamed from: پ */
    public static final String f31637 = StringFog.decrypt("7jtyXYv6HK/bE25Yh+w0osg3alCa8Q==\n", "vF4cOe6IdcE=\n");

    /* renamed from: ٽ */
    public static final String f31636 = StringFog.decrypt("hL0IIbS48/qOuk8tuPL3+o/8SzG8tfq1oKBHKrmd/e+EpE83pA==\n", "7dImQ93cnps=\n");

    /* renamed from: ث */
    public static final String f31635 = StringFog.decrypt("ucQWz6d0DWaM9xnYtkcHfILXEd+7\n", "66F4q8IGZAg=\n");

    /* renamed from: ת */
    public static final String f31634 = StringFog.decrypt("jhtGJX2SmBqEHAEpcdicGoVaHiZngtsahAABMX2CjFWxFRszVZWBEpEdHD4=\n", "53RoRxT29Xs=\n");

    /* renamed from: ק */
    public static final String f31633 = StringFog.decrypt("8aiA29qONf7Ei5vT068/4saogP7b\n", "o83uv7/8XJA=\n");

    /* renamed from: פ */
    public static final String f31632 = StringFog.decrypt("IiFd4J8lr80oJhrsk2+wySUqFvCfL6WCKipd5IMtrt8oPBbnmG+E2SciIOGEJKfCCio=\n", "S05zgvZBwqw=\n");

    /* renamed from: ս */
    public static final String f31631 = StringFog.decrypt("YiejZ5C2WYZXA6lVnKFH\n", "MELNA/XEMOg=\n");

    /* renamed from: ո */
    public static final String f31630 = StringFog.decrypt("/dTJLb5klxj3044hsi6IHPrfgj2+bp1X9d/JOb5ljVfV37Emsnc=\n", "lLvnT9cA+nk=\n");

    /* renamed from: յ */
    public static final String f31629 = StringFog.decrypt("3PZGgzo/38jx5FySHB3X2e3iR4ML\n", "npc15nlQsrg=\n");

    /* renamed from: Ն */
    public static final String f31628 = StringFog.decrypt("tu3vhrVvXLG86qiKuSVDtbHmpJa1ZVb+suegl6l5VKLxwKCXuUheva/tso2obny1vvG0lrl5\n", "34LB5NwLMdA=\n");

    /* renamed from: Ԇ */
    public static final String f31627 = StringFog.decrypt("QWuOH8wlyFVnTJcCzxvEQHFxkQrR\n", "AgTjb6NWoSE=\n");

    /* renamed from: Ӵ */
    public static final String f31626 = StringFog.decrypt("P8XVgjpY6G41wpKONhL3ajjOnpI6UuIhO8+akyZO4H146ZSNI1P2ZiLPs5Q+UMhqN9mOkjZO\n", "Vqr74FM8hQ8=\n");

    /* renamed from: ӟ */
    public static final String f31625 = StringFog.decrypt("tweKe7xBrIeRPo5vtl2IlpUbknm2QA==\n", "9GjnC9MyxfM=\n");

    /* renamed from: Ҭ */
    public static final String f31624 = StringFog.decrypt("iR6vHHwiVPSDGegQcGhL8I4V5Ax8KF67jRTgDWA0XOfOMu4TZSlK/JQU1xdxI1bYhRDyC2cjSw==\n", "4HGBfhVGOZU=\n");

    /* renamed from: Ғ */
    public static final String f31623 = StringFog.decrypt("rjAKXJquoA6TNgJC\n", "5kRnMNfLwX0=\n");

    /* renamed from: ѵ */
    public static final String f31622 = StringFog.decrypt("ngDlHqnHMgWUB6ISpY0tAZkLrg6pzThKmgqqD7XROhbZJ78RrO46BYQauRmy\n", "92/LfMCjX2Q=\n");

    /* renamed from: п */
    public static final String f31621 = StringFog.decrypt("Y1MmuSgbmbk=\n", "LjZHyl1p/Ms=\n");

    /* renamed from: н */
    public static final String f31620 = StringFog.decrypt("Cq4KIW6bO8wAqU0tYtEkyA2lQTFukTGDDqRFMHKNM99NjEEidIokyBE=\n", "Y8EkQwf/Vq0=\n");

    /* renamed from: У */
    public static final String f31619 = StringFog.decrypt("FWK8CfwbL9QeZr4O5hsz\n", "WAfdeolpSqY=\n");

    /* renamed from: С */
    public static final String f31618 = StringFog.decrypt("2fpI/GIZK/nT/Q/wblM0/d7xA+xiEyG23fAH7X4PI+qe2AP/eAg0/cLTB/1/EjTh\n", "sJVmngt9Rpg=\n");

    /* renamed from: Ϲ */
    public static final String f31617 = StringFog.decrypt("ygpvF2LUhUzvFnkXfw==\n", "nGMLcg2Z4C0=\n");

    /* renamed from: ϵ */
    public static final String f31616 = StringFog.decrypt("MkMUMO1n9Mo4RFM84S3rzjVIXyDtbf6FNklbIfFx/Nl1elM24WzUzjpfTyDhcQ==\n", "Wyw6UoQDmas=\n");

    public C4061(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        try {
            C4220 c4220 = C4432.m20778().f32839;
            String decrypt = StringFog.decrypt("+uF4UfBqcMyP4Xgu\n", "pL0cCqwOXpE=\n");
            c4220.getClass();
            return C4220.m20700((Object) null, BidMachine.class, decrypt);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(f31705, new C4137(this));
        hashMap.put(f31704, new C4129(this));
        hashMap.put(f31701, new C4128(this));
        hashMap.put(f31700, new C4127(this));
        hashMap.put(f31699, new C4107(this));
        hashMap.put(f31698, new C4093(this));
        hashMap.put(f31697, new C4073(this));
        hashMap.put(f31703, new C4069(this));
        hashMap.put(f31702, new C4068(this));
        hashMap.put(f31693, new C4208(this));
        hashMap.put(f31692, new C4194(this));
        hashMap.put(f31691, new C4193(this));
        hashMap.put(f31690, new C4177(this));
        hashMap.put(f31689, new C4164(this));
        hashMap.put(f31688, new C4162(this));
        hashMap.put(f31696, new C4155(this));
        hashMap.put(f31695, new C4143(this));
        hashMap.put(f31694, new C4138(this));
        return hashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -2127904484:
                if (str.equals(f31660)) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case -2032115546:
                if (str.equals(f31673)) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -1921270373:
                if (str.equals(f31644)) {
                    c = '*';
                    break;
                }
                c = 65535;
                break;
            case -1798479256:
                if (str.equals(f31643)) {
                    c = '+';
                    break;
                }
                c = 65535;
                break;
            case -1683121555:
                if (str.equals(f31674)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -1677429126:
                if (str.equals(f31618)) {
                    c = 'E';
                    break;
                }
                c = 65535;
                break;
            case -1628534628:
                if (str.equals(f31647)) {
                    c = '\'';
                    break;
                }
                c = 65535;
                break;
            case -1627944928:
                if (str.equals(f31678)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -1518365947:
                if (str.equals(f31638)) {
                    c = '0';
                    break;
                }
                c = 65535;
                break;
            case -1507727624:
                if (str.equals(f31666)) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case -1371195010:
                if (str.equals(f31669)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case -1332354186:
                if (str.equals(f31619)) {
                    c = 'D';
                    break;
                }
                c = 65535;
                break;
            case -1250552156:
                if (str.equals(f31632)) {
                    c = '7';
                    break;
                }
                c = 65535;
                break;
            case -1246480821:
                if (str.equals(f31657)) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case -1157679462:
                if (str.equals(f31637)) {
                    c = '2';
                    break;
                }
                c = 65535;
                break;
            case -1146475727:
                if (str.equals(f31642)) {
                    c = ',';
                    break;
                }
                c = 65535;
                break;
            case -1087582685:
                if (str.equals(f31649)) {
                    c = '%';
                    break;
                }
                c = 65535;
                break;
            case -1011229113:
                if (str.equals(f31650)) {
                    c = '$';
                    break;
                }
                c = 65535;
                break;
            case -912168204:
                if (str.equals(f31621)) {
                    c = 'B';
                    break;
                }
                c = 65535;
                break;
            case -838844802:
                if (str.equals(f31641)) {
                    c = '-';
                    break;
                }
                c = 65535;
                break;
            case -676339900:
                if (str.equals(f31630)) {
                    c = '9';
                    break;
                }
                c = 65535;
                break;
            case -642689680:
                if (str.equals(f31645)) {
                    c = ')';
                    break;
                }
                c = 65535;
                break;
            case -609786639:
                if (str.equals(f31662)) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case -589219056:
                if (str.equals(f31687)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -572702516:
                if (str.equals(f31682)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -564835446:
                if (str.equals(f31629)) {
                    c = ':';
                    break;
                }
                c = 65535;
                break;
            case -481485914:
                if (str.equals(f31627)) {
                    c = '<';
                    break;
                }
                c = 65535;
                break;
            case -475472046:
                if (str.equals(f31684)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -458321468:
                if (str.equals(f31624)) {
                    c = '?';
                    break;
                }
                c = 65535;
                break;
            case -444726193:
                if (str.equals(f31617)) {
                    c = 'F';
                    break;
                }
                c = 65535;
                break;
            case -401031121:
                if (str.equals(f31636)) {
                    c = '3';
                    break;
                }
                c = 65535;
                break;
            case -211807062:
                if (str.equals(f31675)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -150492023:
                if (str.equals(f31667)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case -77796417:
                if (str.equals(f31623)) {
                    c = '@';
                    break;
                }
                c = 65535;
                break;
            case -74198712:
                if (str.equals(f31625)) {
                    c = '>';
                    break;
                }
                c = 65535;
                break;
            case 2115:
                if (str.equals(f31654)) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case 1282165:
                if (str.equals(f31646)) {
                    c = '(';
                    break;
                }
                c = 65535;
                break;
            case 3368703:
                if (str.equals(f31686)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 115510158:
                if (str.equals(f31628)) {
                    c = ';';
                    break;
                }
                c = 65535;
                break;
            case 141091039:
                if (str.equals(f31652)) {
                    c = '\"';
                    break;
                }
                c = 65535;
                break;
            case 198859690:
                if (str.equals(f31626)) {
                    c = C3597R5.f29677U;
                    break;
                }
                c = 65535;
                break;
            case 232445755:
                if (str.equals(f31622)) {
                    c = 'A';
                    break;
                }
                c = 65535;
                break;
            case 320151695:
                if (str.equals(f31671)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 426926836:
                if (str.equals(f31631)) {
                    c = '8';
                    break;
                }
                c = 65535;
                break;
            case 503762424:
                if (str.equals(f31685)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 515025176:
                if (str.equals(f31634)) {
                    c = '5';
                    break;
                }
                c = 65535;
                break;
            case 529939434:
                if (str.equals(f31680)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 582846547:
                if (str.equals(f31616)) {
                    c = 'G';
                    break;
                }
                c = 65535;
                break;
            case 625873720:
                if (str.equals(f31639)) {
                    c = IOUtils.DIR_SEPARATOR_UNIX;
                    break;
                }
                c = 65535;
                break;
            case 713768498:
                if (str.equals(f31663)) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 737636858:
                if (str.equals(f31656)) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case 742497451:
                if (str.equals(f31658)) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case 745946635:
                if (str.equals(f31664)) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 961844241:
                if (str.equals(f31677)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 1125320581:
                if (str.equals(f31672)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 1165508119:
                if (str.equals(f31683)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1182958087:
                if (str.equals(f31635)) {
                    c = '4';
                    break;
                }
                c = 65535;
                break;
            case 1212533506:
                if (str.equals(f31661)) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case 1297340448:
                if (str.equals(f31670)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 1387614166:
                if (str.equals(f31681)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 1395486086:
                if (str.equals(f31653)) {
                    c = '!';
                    break;
                }
                c = 65535;
                break;
            case 1444286894:
                if (str.equals(f31651)) {
                    c = '#';
                    break;
                }
                c = 65535;
                break;
            case 1461955341:
                if (str.equals(f31659)) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case 1494941328:
                if (str.equals(f31655)) {
                    c = '1';
                    break;
                }
                c = 65535;
                break;
            case 1509454960:
                if (str.equals(f31620)) {
                    c = 'C';
                    break;
                }
                c = 65535;
                break;
            case 1733033450:
                if (str.equals(f31633)) {
                    c = '6';
                    break;
                }
                c = 65535;
                break;
            case 1917129446:
                if (str.equals(f31668)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 1955913096:
                if (str.equals(f31679)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 2034998687:
                if (str.equals(f31640)) {
                    c = FilenameUtils.EXTENSION_SEPARATOR;
                    break;
                }
                c = 65535;
                break;
            case 2110329530:
                if (str.equals(f31665)) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 2112955383:
                if (str.equals(f31648)) {
                    c = '&';
                    break;
                }
                c = 65535;
                break;
            case 2136410007:
                if (str.equals(f31676)) {
                    c = 11;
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
                return AdContentType.class;
            case 1:
                return Ad.Display.class;
            case 2:
                return Ad.Video.class;
            case 3:
                return AdFullScreenListener.class;
            case 4:
                return AdListener.class;
            case 5:
                return AdRequest.class;
            case 6:
                return AdRequestParameters.class;
            case 7:
                return AdsType.class;
            case '\b':
                return AdView.class;
            case '\t':
                return BannerListener.class;
            case '\n':
            case 11:
                return BannerView.class;
            case '\f':
                return BidMachine.class;
            case '\r':
                return BidMachineAd.class;
            case 14:
                return CreativeFormat.class;
            case 15:
                return ImageData.class;
            case 16:
                return InterstitialAd.class;
            case 17:
                return InterstitialListener.class;
            case 18:
                return FullScreenAd.class;
            case 19:
                return MediaAssetType.class;
            case 20:
            case 21:
                return MediaView.class;
            case 22:
                return NativeAd.class;
            case 23:
                return NativeListener.class;
            case 24:
                return NativeMediaView.class;
            case 25:
                return RewardedAd.class;
            case 26:
                return RewardedListener.class;
            case 27:
                return RichMediaListener.class;
            case 28:
            case 29:
                return RichMediaView.class;
            case 30:
            case 31:
                return VideoPlayerActivity.class;
            case ' ':
                return Ad.class;
            case '!':
            case '\"':
                return MraidActivity.class;
            case '#':
            case '$':
                return MraidDialogActivity.class;
            case '%':
                return MraidInterstitial.class;
            case '&':
                return MraidInterstitialListener.class;
            case '\'':
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                return MraidView.class;
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                return MraidViewListener.class;
            case '*':
            case '+':
                return VastActivity.class;
            case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
            case SDK_INIT_API_VALUE:
                return VastView.class;
            case AD_START_EVENT_VALUE:
            case AD_CLICK_EVENT_VALUE:
                return MraidAdView.class;
            case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                return VastViewListener.class;
            case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                return RequestExtension.class;
            case '2':
            case AD_REWARD_USER_VALUE:
                return io.bidmachine.iab.mraid.MraidActivity.class;
            case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
            case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                return io.bidmachine.iab.vast.activity.VastActivity.class;
            case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
            case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                return io.bidmachine.rendering.ad.fullscreen.FullScreenAd.class;
            case AD_VISIBILITY_VALUE:
            case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                return io.bidmachine.rendering.ad.view.AdView.class;
            case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
            case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                return BaseCompositeMeasurer.class;
            case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
            case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                return CompositeHtmlMeasurer.class;
            case '>':
            case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                return CompositeVideoMeasurer.class;
            case '@':
            case 'A':
                return HtmlMeasurer.class;
            case BLACK_SCREEN_IS_DETECTED_VALUE:
            case NATIVE_PLAY_ASSET_TYPE_VALUE:
                return Measurer.class;
            case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
            case 'E':
                return MeasurerFactory.class;
            case ASSET_DOWNLOAD_RETRY_STATUS_VALUE:
            case AD_VISIBLE_DURATION_MS_VALUE:
                return VideoMeasurer.class;
            default:
                return null;
        }
    }
}
