package com.ironsource.adqualitysdk.sdk.p016i;

import com.fyber.FairBid;
import com.fyber.fairbid.ads.ImpressionData;
import com.fyber.fairbid.ads.Interstitial;
import com.fyber.fairbid.ads.PlacementType;
import com.fyber.fairbid.ads.Rewarded;
import com.fyber.fairbid.ads.ShowOptions;
import com.fyber.fairbid.ads.interstitial.InterstitialListener;
import com.fyber.fairbid.ads.rewarded.RewardedListener;
import com.fyber.fairbid.common.lifecycle.EventStream;
import com.fyber.fairbid.internal.Constants;
import com.fyber.fairbid.mediation.MediationManager;
import com.fyber.fairbid.mediation.abstr.CachedAd;
import com.fyber.fairbid.mediation.abstr.NetworkAdapter;
import com.fyber.fairbid.mediation.adapter.AdapterConfiguration;
import com.fyber.fairbid.mediation.adapter.AdapterPool;
import com.fyber.fairbid.mediation.config.MediationConfig;
import com.fyber.fairbid.sdk.placements.Placement;
import com.fyber.fairbid.sdk.placements.PlacementsHandler;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᒉ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4351 extends AbstractC4076 {

    /* renamed from: סּ */
    public static final String f32610 = StringFog.decrypt("+zZt2w5CjJXoOnb4JkeLlfs2a98FVZGV8jB8\n", "nFMZlmsm5fQ=\n");

    /* renamed from: טּ */
    public static final String f32609 = StringFog.decrypt("lRN2R3e3rP2XJm5ncIa46JwCVn9jhg==\n", "8nYCBhPj1Y0=\n");

    /* renamed from: ﬤ */
    public static final String f32608 = StringFog.decrypt("MZ8MZGhRDAQliRFCa2UfFTeqFExmRBMEOI4sVHVE\n", "Vvp4LQUhfmE=\n");

    /* renamed from: 爫 */
    public static final String f32607 = StringFog.decrypt("MdRYmuvWdVklwkW86OJmSDfjSb3iw3VVONZ/t+0=\n", "VrEs04amBzw=\n");

    /* renamed from: 乁 */
    public static final String f32606 = StringFog.decrypt("T0BpQog48itbVnRkiwzhOkl3eGWBLfInRkJOb44e5TxbTHJl\n", "KCUdC+VIgE4=\n");

    /* renamed from: 丫 */
    public static final String f32605 = StringFog.decrypt("JGsp1Rt6pW4wfTTzGE62fyJKOPEXZLNYLHsv/xM=\n", "Qw5dnHYK1ws=\n");

    /* renamed from: ヶ */
    public static final String f32604 = StringFog.decrypt("Am3pUsUNV5MWe/R0xjlEggRe/GnBHEuCLGw=\n", "ZQidG6h9JfY=\n");

    /* renamed from: ヮ */
    public static final String f32603 = StringFog.decrypt("S5Fh3nK+b+Rfh3z4cYp89U26cONPr2TuWYA=\n", "LPQVlx/OHYE=\n");

    /* renamed from: リ */
    public static final String f32602 = StringFog.decrypt("VPc3SKrmPPtA4SpuqdIv6lLRMWSm4ifoVtsn\n", "M5JDAceWTp4=\n");

    /* renamed from: ト */
    public static final String f32601 = StringFog.decrypt("DmpUoVvZxBYafEmHWO3XBwhORJ5T28IaGmpSrFnE1xoH\n", "aQ8g6DaptnM=\n");

    /* renamed from: ゥ */
    public static final String f32600 = StringFog.decrypt("VprtvBVDkrlCjPCaFneBqFC8+JgIUom7X7b9\n", "Mf+Z9Xgz4Nw=\n");

    /* renamed from: へ */
    public static final String f32599 = StringFog.decrypt("adKDSMbuFfM=\n", "Drf3CbaeXJc=\n");

    /* renamed from: っ */
    public static final String f32598 = StringFog.decrypt("JIHluRUInjI=\n", "Q+SR6mFn7Fc=\n");

    /* renamed from: く */
    public static final String f32597 = StringFog.decrypt("tzPhzm/xHtW1JNbgZfYHxqUk9Pti/wDS\n", "0FaVjwuQbqE=\n");

    /* renamed from: Ↄ */
    public static final String f32596 = StringFog.decrypt("DzMoErcMqMMFMzI2mgmf3xgz\n", "aFZcQttty6Y=\n");

    /* renamed from: Ⅽ */
    public static final String f32595 = StringFog.decrypt("e7Fsj/oUYCxxsXar2BRuLA==\n", "HNQY35Z1A0k=\n");

    /* renamed from: K */
    public static final String f32594 = StringFog.decrypt("QYH30BWUDMZLge30Cr0OzUKI5vI=\n", "JuSDgHn1b6M=\n");

    /* renamed from: Ύ */
    public static final String f32593 = StringFog.decrypt("LeFdhuRoFS8vwUey7Q==\n", "SoQpx4A8bF8=\n");

    /* renamed from: Ὺ */
    public static final String f32592 = StringFog.decrypt("cP9/p1IpiEVw7mKaVTyBe2rpf4tSOJ8=\n", "A5oL7jxd7Tc=\n");

    /* renamed from: Ῡ */
    public static final String f32591 = StringFog.decrypt("T9rfi5cLfyFY2s+Vmw9qNlLa2Q==\n", "PL+r2fJ8HlM=\n");

    /* renamed from: Ῠ */
    public static final String f32590 = StringFog.decrypt("d4Vi3Z1h38Z3hGXdiw==\n", "FvYRuO8VjLI=\n");

    /* renamed from: Ὑ */
    public static final String f32589 = StringFog.decrypt("fUouqWvNzw==\n", "OytH2ymkq8I=\n");

    /* renamed from: Ṿ */
    public static final String f32588 = StringFog.decrypt("BtGLzB8oV78l+Y7LHztbog==\n", "S7TvpX5cPtA=\n");

    /* renamed from: Ḽ */
    public static final String f32587 = StringFog.decrypt("nZZZzOTB\n", "3PINtZSkDx8=\n");

    /* renamed from: Ḹ */
    public static final String f32586 = StringFog.decrypt("wlqFgMTKqJrk\n", "gz72w6ukzvM=\n");

    /* renamed from: Ḟ */
    public static final String f32585 = StringFog.decrypt("UUWgML/k4QFyY6s3uPnv\n", "HCDEWd6QiG4=\n");

    /* renamed from: ᵆ */
    public static final String f32584 = StringFog.decrypt("uy18JSiogqyfMlUnI6GLp5k=\n", "60EdRk3F58I=\n");

    /* renamed from: ᘥ */
    public static final String f32583 = StringFog.decrypt("wwJLi6FhgeDn\n", "k24q6MQM5I4=\n");

    /* renamed from: ᗀ */
    public static final String f32582 = StringFog.decrypt("sSi7tCTzBv2ML669GukB4J0oqqM=\n", "+EbP0VaAcpQ=\n");

    /* renamed from: ᖺ */
    public static final String f32581 = StringFog.decrypt("gV1JW/KHmTKfUU1O5Y2ZJA==\n", "0zg+OoDj/FY=\n");

    /* renamed from: ᖸ */
    public static final String f32580 = StringFog.decrypt("esEdV855jwZcwilE32s=\n", "M6xtJasK/G8=\n");

    /* renamed from: ᖭ */
    public static final String f32579 = StringFog.decrypt("bX1zouIOjNVQemar\n", "JBMHx5B9+Lw=\n");

    /* renamed from: ᖫ */
    public static final String f32578 = StringFog.decrypt("gblPmZuFrhKlgVeKmw==\n", "0dUu+v7oy3w=\n");

    /* renamed from: ᖩ */
    public static final String f32577 = StringFog.decrypt("LeyOu8oFQNk=\n", "f4n52rhhJb0=\n");

    /* renamed from: ᖅ */
    public static final String f32576 = StringFog.decrypt("O7s42PvuPgQHvSQ=\n", "aNNXr7SeSm0=\n");

    /* renamed from: ᕆ */
    public static final String f32575 = StringFog.decrypt("o2BCxYAXgi8=\n", "4AEhreVzw0s=\n");

    /* renamed from: ᕄ */
    public static final String f32574 = StringFog.decrypt("dcbumg5DLsVfwuqZBEM=\n", "O6Oa7WExRYQ=\n");

    /* renamed from: ᕃ */
    public static final String f32573 = StringFog.decrypt("BI42z2fZhAcqhTs=\n", "RepXvxO89lc=\n");

    /* renamed from: ᕂ */
    public static final String f32572 = StringFog.decrypt("kGnoj2ApoyG+Y++WczmjA6Vk5pE=\n", "0Q2J/xRM0WI=\n");

    /* renamed from: ᔽ */
    public static final String f32571 = StringFog.decrypt("V5kx9HFQSP53jjk=\n", "Eu9UmgUDPIw=\n");

    public C4351(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        try {
            try {
                return (String) FairBid.class.getDeclaredField(StringFog.decrypt("VFYJ2CJC7pNOXQw=\n", "BxJCh3QHvMA=\n")).get(null);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            C4220 c4220 = C4432.m20778().f32839;
            String decrypt = StringFog.decrypt("Xjxyf7f9HXFdPHJ/t/0dcV08cn+3/WI=\n", "AGcuG+rWRl8=\n");
            c4220.getClass();
            return C4220.m20700((Object) null, FairBid.class, decrypt);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(f32610, new C4419(this));
        hashMap.put(f32609, new C4414(this));
        hashMap.put(f32608, new C4397(this));
        hashMap.put(f32607, new C4394(this));
        hashMap.put(f32606, new C4392(this));
        hashMap.put(f32605, new C4391(this));
        hashMap.put(f32604, new C4357(this));
        hashMap.put(f32603, new C4354(this));
        hashMap.put(f32602, new C4352(this));
        hashMap.put(f32601, new C4502(this));
        hashMap.put(f32600, new C4498(this));
        hashMap.put(f32599, new C4496(this));
        hashMap.put(f32598, new C4488(this));
        hashMap.put(f32597, new C4440(this));
        hashMap.put(f32596, new C4436(this));
        hashMap.put(f32595, new C4435(this));
        hashMap.put(f32594, new C4433(this));
        hashMap.put(f32593, new C4423(this));
        hashMap.put(f32592, new C4422(this));
        hashMap.put(f32591, new C4418(this));
        hashMap.put(f32590, new C4415(this));
        return hashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -2041833493:
                if (str.equals(f32573)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case -1598046662:
                if (str.equals(f32585)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1115843213:
                if (str.equals(f32580)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -847426041:
                if (str.equals(f32572)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case -498060603:
                if (str.equals(f32583)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -368841467:
                if (str.equals(f32575)) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -174936018:
                if (str.equals(f32577)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 99044255:
                if (str.equals(f32578)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 438795617:
                if (str.equals(f32574)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 578208537:
                if (str.equals(f32589)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 769047372:
                if (str.equals(f32579)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 806552769:
                if (str.equals(f32576)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 1062384924:
                if (str.equals(f32584)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1212533506:
                if (str.equals(f32581)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1297340448:
                if (str.equals(f32582)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1775008410:
                if (str.equals(f32571)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 1884304309:
                if (str.equals(f32588)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1955869213:
                if (str.equals(f32587)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1969669106:
                if (str.equals(f32586)) {
                    c = 3;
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
                return FairBid.class;
            case 1:
                return MediationManager.class;
            case 2:
                return Constants.AdType.class;
            case 3:
                return FairBid.AdsConfig.class;
            case 4:
                return MediationConfig.class;
            case 5:
                return PlacementsHandler.class;
            case 6:
                return Placement.class;
            case 7:
                return InterstitialListener.class;
            case '\b':
                return RewardedListener.class;
            case '\t':
                return ImpressionData.class;
            case '\n':
                return Interstitial.class;
            case 11:
                return PlacementType.class;
            case '\f':
                return Rewarded.class;
            case '\r':
                return ShowOptions.class;
            case 14:
                return CachedAd.class;
            case 15:
                return NetworkAdapter.class;
            case 16:
                return AdapterPool.class;
            case 17:
                return AdapterConfiguration.class;
            case 18:
                return EventStream.class;
            default:
                return null;
        }
    }
}
