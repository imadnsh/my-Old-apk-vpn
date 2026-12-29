package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.vungle.warren.AdActivity;
import com.vungle.warren.AdvertisementPresentationFactory;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.Vungle;
import com.vungle.warren.VungleApiClient;
import com.vungle.warren.VungleBanner;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Placement;
import com.vungle.warren.model.Report;
import com.vungle.warren.persistence.Repository;
import com.vungle.warren.ui.VungleActivity;
import com.vungle.warren.ui.VungleWebViewActivity;
import com.vungle.warren.ui.contract.AdContract;
import com.vungle.warren.ui.contract.LocalAdContract;
import com.vungle.warren.ui.contract.WebAdContract;
import com.vungle.warren.ui.presenter.LocalAdPresenter;
import com.vungle.warren.ui.presenter.MRAIDAdPresenter;
import com.vungle.warren.ui.view.LocalAdView;
import com.vungle.warren.ui.view.MRAIDAdView;
import com.vungle.warren.ui.view.VungleBannerView;
import com.vungle.warren.ui.view.VungleNativeView;
import com.vungle.warren.ui.view.VungleWebClient;
import com.vungle.warren.ui.view.WebViewAPI;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.v0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3890v0 extends AbstractC4076 {

    /* renamed from: סּ */
    public String f30962;

    /* renamed from: טּ */
    public static final String f30961 = StringFog.decrypt("XgAxw5Xk/D1eBRHXk+U=\n", "N3N4rfaBkkk=\n");

    /* renamed from: ﬤ */
    public static final String f30960 = StringFog.decrypt("txwCmqMzGx+7HAKSow==\n", "0Hl228d+em0=\n");

    /* renamed from: 爫 */
    public static final String f30959 = StringFog.decrypt("YhZ+WSy+gWlsFGQ=\n", "BXMKGk3T8Qg=\n");

    /* renamed from: 乁 */
    public static final String f30958 = StringFog.decrypt("zpKsXqdr+ZXGlrx7qnDyrNubqw==\n", "qffYGsgcl/k=\n");

    /* renamed from: 丫 */
    public static final String f30957 = StringFog.decrypt("TCCfpbvAGulGIIWB\n", "K0Xr9deheYw=\n");

    /* renamed from: ヶ */
    public static final String f30956 = StringFog.decrypt("UTV0WQ5okxJx\n", "BlAWGGo++nc=\n");

    /* renamed from: ヮ */
    public static final String f30955 = StringFog.decrypt("jzsI5IHpS/OrOwTRgMs=\n", "2F5qpeW5OZY=\n");

    /* renamed from: リ */
    public static final String f30954 = StringFog.decrypt("n/KlTBYYz1eY3g==\n", "yJfHGn99uBY=\n");

    /* renamed from: ト */
    public static final String f30953 = StringFog.decrypt("fwPfmMdVcpdLNd2Wzl5R\n", "KXax/6swJfI=\n");

    /* renamed from: ゥ */
    public static final String f30952 = StringFog.decrypt("/qihpzKHjI3an5c=\n", "s/rg7nbG6Ns=\n");

    /* renamed from: へ */
    public static final String f30951 = StringFog.decrypt("Jn8fnvQP7X4OSj+j1Q==\n", "ay1e17BLiBI=\n");

    /* renamed from: っ */
    public static final String f30950 = StringFog.decrypt("Ai6Uv9m9GB8mJ4e035kDCTAvjK7Ouy4pNS+MruegAhgmJIeo\n", "Q0ri2qvJcWw=\n");

    /* renamed from: く */
    public static final String f30949 = StringFog.decrypt("SnNyJ1OjfI5/bg==\n", "CxczRCfKCuc=\n");

    /* renamed from: Ↄ */
    public static final String f30948 = StringFog.decrypt("x2w/xlnB\n", "kRlRoTWkdVc=\n");

    /* renamed from: Ⅽ */
    public static final String f30947 = StringFog.decrypt("iQQMbY32YASrGBRjleo=\n", "33FiCuGTIWc=\n");

    /* renamed from: K */
    public static final String f30946 = StringFog.decrypt("ymM3Hj2XW4/FaXRHKpBHjcciL1lltECGzmA/cSiWXJ7AeCM=\n", "qQxaMEviNeg=\n");

    /* renamed from: Ύ */
    public static final String f30945 = StringFog.decrypt("ZJ/27MDAjCRAluXnxg==\n", "JfuAibK05Vc=\n");

    /* renamed from: Ὺ */
    public static final String f30944 = StringFog.decrypt("/vH3YAChUgza\n", "rp2WA2XMN2I=\n");

    /* renamed from: Ῡ */
    public static final String f30943 = StringFog.decrypt("WXH6T5bWOTJtUv1NjfINI2Zy/VyD\n", "DwSUKPqzblc=\n");

    /* renamed from: Ῠ */
    public static final String f30942 = StringFog.decrypt("AkizM2dPLMcNQvBqcEgwxQ8Jq3Q/bDfOBku7SnRYFMkEUJ9+ZVM0yRVe\n", "YSfeHRE6QqA=\n");

    /* renamed from: Ὑ */
    public static final String f30941 = StringFog.decrypt("4bMfL71hGxDdsxw3n24=\n", "sd9+VvwFWHE=\n");

    /* renamed from: Ṿ */
    public static final String f30940 = StringFog.decrypt("Z//xpSeV\n", "NZqBylXhS+w=\n");

    /* renamed from: Ḽ */
    public static final String f30939 = StringFog.decrypt("GGUzZZZwVyg4eQ==\n", "SgBDCuUZI0c=\n");

    /* renamed from: Ḹ */
    public static final String f30938 = StringFog.decrypt("kZEXr3qH4gGzgQ==\n", "0PVUwBTzkGA=\n");

    /* renamed from: Ḟ */
    public static final String f30937 = StringFog.decrypt("Ff3AKOuJsWU2/Nc75quh\n", "WZKjSYfI1SY=\n");

    /* renamed from: ᵆ */
    public static final String f30936 = StringFog.decrypt("Kia36mGCb30PLKM=\n", "ZknUiw3DCys=\n");

    /* renamed from: ᘥ */
    public static final String f30935 = StringFog.decrypt("1qFYlcwsGW3t\n", "ms479KB6cAg=\n");

    /* renamed from: ᗀ */
    public static final String f30934 = StringFog.decrypt("iEHUpK8+Xo23S9mxphw=\n", "xC63xcNuLOg=\n");

    /* renamed from: ᖺ */
    public static final String f30933 = StringFog.decrypt("ljVSZRxWSXm0JU5LFlReaqM4Ym8fR1VshyN0eRdMT32l\n", "11ERCnIiOxg=\n");

    /* renamed from: ᖸ */
    public static final String f30932 = StringFog.decrypt("1vrGpg+RaITy89WtCbVzkuT73rcckWiY+djRoAmKc44=\n", "l56ww33lAfc=\n");

    /* renamed from: ᖭ */
    public static final String f30931 = StringFog.decrypt("DAyJYUIYv4oyBpllQC2+qA==\n", "QGPqAC5Z29o=\n");

    /* renamed from: ᖫ */
    public static final String f30930 = StringFog.decrypt("g1jDUWm2fPi8b/F9Q4N92g==\n", "zgqCGC33GKg=\n");

    /* renamed from: ᖩ */
    public static final String f30929 = StringFog.decrypt("OT4LOs+JdRoBJQAv\n", "b0tlXaPsN3s=\n");

    /* renamed from: ᖅ */
    public static final String f30928 = StringFog.decrypt("QFWea8CD/25PX90y14TjbE0UpTDYkf1sYVudK9OE\n", "IzrzRbb2kQk=\n");

    /* renamed from: ᕆ */
    public static final String f30927 = StringFog.decrypt("rz0WAQ3TNAyNIQ4DN98fGg==\n", "+Uh4ZmG2em0=\n");

    /* renamed from: ᕄ */
    public static final String f30926 = StringFog.decrypt("EwVogGUcSD4cDyvZchtUPB5EcMc9H088B0RT230OSjw+C3HHZQxwMBUd\n", "cGoFrhNpJlk=\n");

    /* renamed from: ᕃ */
    public static final String f30925 = StringFog.decrypt("6vpzNDWfPy7S4XghD5MYOA==\n", "vI8dU1n6fU8=\n");

    /* renamed from: ᕂ */
    public static final String f30924 = StringFog.decrypt("bi5SPRwvyz9hJBFkCyjXPWNvSnpELMw9em9pZgQ9yT1PIFF9DyjzMWg2\n", "DUE/E2papVg=\n");

    public C3890v0(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        String mo20467 = mo20467();
        if (mo20467 != null) {
            return mo20467.split(StringFog.decrypt("ag==\n", "Rbeg1O1rkZE=\n"))[1];
        }
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(f30957, new C3875q0(this));
        hashMap.put(f30961, new C3878r0(this));
        hashMap.put(f30960, new C3881s0(this));
        hashMap.put(f30959, new C3884t0(this));
        hashMap.put(f30958, new C3887u0(this));
        return hashMap;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final String mo20467() {
        if (this.f30962 == null) {
            C4285 c4285 = C4432.m20778().f32840;
            C4302 c4302 = new C4339().f32546;
            c4302.f32460 = String.class;
            c4302.f34463 |= 8;
            c4302.f34462 |= 16;
            C4285 c42852 = C4432.m20778().f32840;
            ArrayList arrayList = new ArrayList();
            c42852.m20727(VungleApiClient.class, c4302, arrayList);
            String str = null;
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) ((Field) it.next()).get(null);
                    if (str2.startsWith(StringFog.decrypt("7gtE8KwKv2/ZBEX5\n", "uH4ql8Bv/gI=\n")) || str2.startsWith(StringFog.decrypt("5+jQqLRKVVre9No=\n", "sZ2+z9gvESg=\n"))) {
                        str = str2.split(StringFog.decrypt("bA==\n", "V8JXZYKGkfI=\n"))[0];
                        break;
                    }
                }
            } catch (Exception unused) {
            }
            this.f30962 = str;
            this.f31745 = str;
        }
        return this.f30962;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -2075872274:
                if (str.equals(f30930)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case -2012803321:
                if (str.equals(f30926)) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case -1853707364:
                if (str.equals(f30924)) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case -1850654380:
                if (str.equals(f30940)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -1836618638:
                if (str.equals(f30949)) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case -1740904301:
                if (str.equals(f30936)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -1721428911:
                if (str.equals(f30948)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1057659822:
                if (str.equals(f30950)) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case -965507231:
                if (str.equals(f30954)) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case -899612152:
                if (str.equals(f30942)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -828205665:
                if (str.equals(f30952)) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case -747599243:
                if (str.equals(f30938)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -498060603:
                if (str.equals(f30944)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -350701718:
                if (str.equals(f30939)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -92732536:
                if (str.equals(f30928)) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case 156342925:
                if (str.equals(f30927)) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case 315438882:
                if (str.equals(f30925)) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case 332396988:
                if (str.equals(f30956)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 505165239:
                if (str.equals(f30943)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 670892517:
                if (str.equals(f30945)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 746354589:
                if (str.equals(f30934)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 798818448:
                if (str.equals(f30935)) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 1033471823:
                if (str.equals(f30946)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1110462460:
                if (str.equals(f30951)) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 1205766784:
                if (str.equals(f30947)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1208038126:
                if (str.equals(f30953)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1230133745:
                if (str.equals(f30955)) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 1461477995:
                if (str.equals(f30932)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 1611471226:
                if (str.equals(f30931)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 1731532800:
                if (str.equals(f30937)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 1766407901:
                if (str.equals(f30929)) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case 1777696764:
                if (str.equals(f30941)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1861686093:
                if (str.equals(f30933)) {
                    c = 18;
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
                return Vungle.class;
            case 1:
            case 2:
                return VungleActivity.class;
            case 3:
            case 4:
                return VungleWebViewActivity.class;
            case 5:
                return Advertisement.class;
            case 6:
                return Placement.class;
            case 7:
                return VungleWebClient.class;
            case '\b':
                return Report.class;
            case '\t':
                return PlayAdCallback.class;
            case '\n':
                return Repository.class;
            case 11:
                return AdContract.class;
            case '\f':
                return LocalAdContract.class;
            case '\r':
                return LocalAdView.class;
            case 14:
                return LocalAdContract.LocalView.class;
            case 15:
                return LocalAdContract.LocalPresenter.class;
            case 16:
                return LocalAdPresenter.class;
            case 17:
                return MRAIDAdPresenter.class;
            case 18:
                return AdContract.AdvertisementPresenter.class;
            case 19:
                return AdvertisementPresentationFactory.class;
            case 20:
                return WebAdContract.WebAdView.class;
            case 21:
                return WebAdContract.WebAdPresenter.class;
            case 22:
                return WebViewAPI.class;
            case 23:
                return MRAIDAdView.class;
            case 24:
                return WebViewAPI.MRAIDDelegate.class;
            case 25:
                return AdContract.AdvertisementPresenter.EventListener.class;
            case 26:
                return AdActivity.class;
            case 27:
            case 28:
                return VungleBanner.class;
            case 29:
            case 30:
                return VungleBannerView.class;
            case 31:
            case ' ':
                return VungleNativeView.class;
            default:
                return null;
        }
    }
}
