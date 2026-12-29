package com.ironsource.adqualitysdk.sdk.p016i;

import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.Tap;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRenderer;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveAdViewVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveMediationName;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.fyber.inneractive.sdk.external.VideoContentListenerAdapter;
import com.fyber.inneractive.sdk.mraid.IAMraidKit;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.ui.IArichMediaVideoView;
import com.fyber.inneractive.sdk.video.IAVideoKit;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᖟ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4462 extends AbstractC4076 {

    /* renamed from: סּ */
    public static final String f32928 = StringFog.decrypt("uJY3yst+VxmxhxP70W9AD6yWJ9vbfVAZrIc=\n", "3/NDib4MJXw=\n");

    /* renamed from: טּ */
    public static final String f32927 = StringFog.decrypt("CpWWfTjWtmAJ\n", "bfDiLki5wik=\n");

    /* renamed from: ﬤ */
    public static final String f32926 = StringFog.decrypt("WYiDf/hHwFBKiJlK\n", "Pu33PpwErz4=\n");

    /* renamed from: 爫 */
    public static final String f32925 = StringFog.decrypt("qb18MQKsuqCyq18qL6Q=\n", "wM46RG7AycM=\n");

    /* renamed from: 乁 */
    public static final String f32924 = StringFog.decrypt("bHy9AZawO49h\n", "BQ/raPLVVM4=\n");

    /* renamed from: 丫 */
    public static final String f32923 = StringFog.decrypt("3L3rUuE8BhbvsO1++DINKMm0\n", "u9ifEY1VZX0=\n");

    /* renamed from: ヶ */
    public static final String f32922 = StringFog.decrypt("I/niwe8ASIsw\n", "RJyWjY55J/4=\n");

    /* renamed from: ヮ */
    public static final String f32921 = StringFog.decrypt("ydQscuqZL0fa1Dx04Zw+Z8HfLFPgmSZB3A==\n", "rrFYIY/1SiQ=\n");

    /* renamed from: リ */
    public static final String f32920 = StringFog.decrypt("3B7jKjLjz4DPHvM6OOHehtUP1BY5+9iM1xfyCw==\n", "u3uXeVePquM=\n");

    /* renamed from: ト */
    public static final String f32919 = StringFog.decrypt("lg2MbOn65rmCJJFa6/rmqIM=\n", "8Wj4KZ+fiM0=\n");

    /* renamed from: ゥ */
    public static final String f32918 = StringFog.decrypt("0LRIRac+KY7QnVVzpT4pn9E=\n", "o9E8ANFbR/o=\n");

    /* renamed from: へ */
    public static final String f32917 = StringFog.decrypt("ZT0JDRcRw2F2\n", "Alh9THNCsw4=\n");

    /* renamed from: っ */
    public static final String f32916 = StringFog.decrypt("LEMVWva/2b0iVRFj+a/5gDtDJGHtuw==\n", "SyZhD5jWrfk=\n");

    /* renamed from: く */
    public static final String f32915 = StringFog.decrypt("l5INd0jvKj6ylhdUX/wVM5WAMF4=\n", "8Pd5OjqOQ1o=\n");

    /* renamed from: Ↄ */
    public static final String f32914 = StringFog.decrypt("BVvFLQHtT4gRTdgLAtlcmQN63gkN9FM=\n", "Yj6xZGydPe0=\n");

    /* renamed from: Ⅽ */
    public static final String f32913 = StringFog.decrypt("r4ZyH7e+Z6qPnnkzq6thrIiJcDi3sHOtg5pdGbG2creSkQ==\n", "5ugcesXfBN4=\n");

    /* renamed from: K */
    public static final String f32912 = StringFog.decrypt("vW7D/luMhWysL8e+U5CVaL11x6ZY25RttS/Ps0mckWCqaMujE7yJZ7tzz7NJnJFsl2/atU+bhmWc\nc8GnTpCVSL11x6ZUgZ4=\n", "3gGu0D315wk=\n");

    /* renamed from: Ύ */
    public static final String f32911 = StringFog.decrypt("KT/6eW3K/r8JJ/FaasfxuAMj8Xlx6vmKAyX9anbf5A==\n", "YFGUHB+rncs=\n");

    /* renamed from: Ὺ */
    public static final String f32910 = StringFog.decrypt("y9cM5pNMHBDalgimm1AMFMvMCL6QGw0Rw5YAq4FcCBzc0QS723wQG83KAKuBXAgQ7s0NpIZWDBDN\n1iCstFYKHN7RFbE=\n", "qLhhyPU1fnU=\n");

    /* renamed from: Ῡ */
    public static final String f32909 = StringFog.decrypt("vNGZjeMp8s2cyZK6+Cv59JDbnonHIfXcmu+biegt4/iWy56e+Dzo+prNkg==\n", "9b/36JFIkbk=\n");

    /* renamed from: Ῠ */
    public static final String f32908 = StringFog.decrypt("/p4wi4vXxrXv3zTLg8vWsf6FNNOIgNe09t88xpnH0rnpmDjWw+fKvviDPMaZx9K1z5g+zaDLwLn8\npzTBiMH0vPyIONeszdC565gp3K7B1rU=\n", "nfFdpe2upNA=\n");

    /* renamed from: Ὑ */
    public static final String f32907 = StringFog.decrypt("m/AHfzQVuam76AxbIieqsqY=\n", "0p5pGkZ02t0=\n");

    /* renamed from: Ṿ */
    public static final String f32906 = StringFog.decrypt("qXokfDJj8iaJYi9YJFD0I5VxOW0=\n", "4BRKGUACkVI=\n");

    /* renamed from: Ḽ */
    public static final String f32905 = StringFog.decrypt("BuBt9DhDs6Um+GbQLnC1vyvrcfQ4\n", "T44DkUoi0NE=\n");

    /* renamed from: Ḹ */
    public static final String f32904 = StringFog.decrypt("9kJFoBBhP4vWWk6IB2Q1nstFRKssYTGa\n", "vywrxWIAXP8=\n");

    /* renamed from: Ḟ */
    public static final String f32903 = StringFog.decrypt("6wnxxqyQ79vvKdzIpZP0\n", "okiyqcL2hrw=\n");

    /* renamed from: ᵆ */
    public static final String f32902 = StringFog.decrypt("YEHPEMoosV1AWcQ21yemTEdb4hrWPaBGRUPEBw==\n", "KS+hdbhJ0ik=\n");

    /* renamed from: ᘥ */
    public static final String f32901 = StringFog.decrypt("5DhnIbDff0LEIGwRrNdodcI4fTat0nBT3w==\n", "rVYJRMK+HDY=\n");

    /* renamed from: ᗀ */
    public static final String f32900 = StringFog.decrypt("2cDWlz6AhNb52N2zKLeOx+f71ps4oojM5NzXniCElQ==\n", "kK648kzh56I=\n");

    /* renamed from: ᖺ */
    public static final String f32899 = StringFog.decrypt("R9cYpKWGVhl+2AiEmJ9A\n", "Erlx0OHvJWk=\n");

    /* renamed from: ᖸ */
    public static final String f32898 = StringFog.decrypt("TSIIOQTmLCx7IAg5Fec=\n", "CFRtV3CVYEU=\n");

    /* renamed from: ᖭ */
    public static final String f32897 = StringFog.decrypt("+g==\n", "qI5jr54d31o=\n");

    /* renamed from: ᖫ */
    public static final String f32896 = StringFog.decrypt("2S0XpxeUQWH5NRyEEJlOZvMxHKcLo0tx9Sw6rQuBR3vkABasEYdNefwmCw==\n", "kEN5wmX1IhU=\n");

    /* renamed from: ᖩ */
    public static final String f32895 = StringFog.decrypt("RaoPqExwZiJlsgSLS31pJW+2BKhQUGETeqEPuU1dbCV4oQ+oTA==\n", "DMRhzT4RBVY=\n");

    /* renamed from: ᖅ */
    public static final String f32894 = StringFog.decrypt("iVTM961bP2CrWMbmjnEjerpTzeA=\n", "3z2oksIYUA4=\n");

    /* renamed from: ᕆ */
    public static final String f32893 = StringFog.decrypt("Dly2TxEwP/sFQK1dEDss2y5Btk8NOyw=\n", "RzLCKmNeXpc=\n");

    /* renamed from: ᕄ */
    public static final String f32892 = StringFog.decrypt("fMbuQY56L69R8fRBr18iuUrC80Gq\n", "PqedJNgTS8o=\n");

    /* renamed from: ᕃ */
    public static final String f32891 = StringFog.decrypt("9Rii\n", "oXnSATW6joU=\n");

    /* renamed from: ᕂ */
    public static final String f32890 = StringFog.decrypt("DXD0fBKDTJEtaP9fFY5Dlids/3wOo0ugMnv0bROuRpYwe/R8EqNLhDRq/2s=\n", "RB6aGWDiL+U=\n");

    /* renamed from: ᔽ */
    public static final String f32889 = StringFog.decrypt("cmCuhb7kACRSeKWmuekPI1h8pYWi0A05T02vjrj3DDxXa7I=\n", "Ow7A4MyFY1A=\n");

    /* renamed from: ᔺ */
    public static final String f32888 = StringFog.decrypt("ZNncXjKvuvVEwdd6JJiw5Frh218loZruQ8PXVTSNtu9Zxd1XLKur\n", "LbeyO0DO2YE=\n");

    /* renamed from: ᔹ */
    public static final String f32887 = StringFog.decrypt("c1hfyPuwSFZFWl/I6rFFW1deTsP9\n", "Ni46po/DBD8=\n");

    /* renamed from: ᔲ */
    public static final String f32886 = StringFog.decrypt("yAqlA6p8u6/qBq8SiVantfsNpBSEW7Wx6gaz\n", "nmPBZsU/1ME=\n");

    /* renamed from: ᔱ */
    public static final String f32885 = StringFog.decrypt("fDHu6+8cCCtcBA==\n", "NXCjmY51bGA=\n");

    /* renamed from: ᓮ */
    public static final String f32884 = StringFog.decrypt("+0yXJ7fA6NDXb6w8s97P6Nx5iDq6xen1\n", "sg36VdapjIc=\n");

    /* renamed from: ᐱ */
    public static final String f32883 = StringFog.decrypt("ylmj72VuiwXqbA==\n", "gxj1hgEL5E4=\n");

    /* renamed from: Ꮭ */
    public static final String f32882 = StringFog.decrypt("vKw1/9tF9QGarwHsylc=\n", "9cFFjb42hmg=\n");

    /* renamed from: Ꮧ */
    public static final String f32881 = StringFog.decrypt("5Hker9zwoyDJUQ2Q1vyLKvtRCbE=\n", "rThsxr+Y7kU=\n");

    /* renamed from: პ */
    public static final String f32880 = StringFog.decrypt("C6KOkmOOVUAruoWxZINaRyG+hZJ/rlJxNKmOg2KjX0c2qY6SY7hfQCqFjYdjikVHK6OOs3CbVw==\n", "Qszg9xHvNjQ=\n");

    /* renamed from: ე */
    public static final String f32879 = StringFog.decrypt("xwWFWrppEVznHY5+rF4bTfkunVqmfAFk5xifWqZtAH/nH4N2pXgATf0YglCmTBNc7w==\n", "jmvrP8gIcig=\n");

    public C4462(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        return InneractiveAdManager.getVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        HashMap hashMap = new HashMap();
        hashMap.put(f32928, new C4562(this));
        hashMap.put(f32927, new C4552(this));
        hashMap.put(f32926, new C4549(this));
        hashMap.put(f32925, new C4532(this));
        hashMap.put(f32924, new C4523(this));
        hashMap.put(f32923, new C4519(this));
        hashMap.put(f32922, new C4514(this));
        hashMap.put(f32921, new C4493(this));
        hashMap.put(f32920, new C4485(this));
        hashMap.put(f32919, new C4678(this));
        hashMap.put(f32918, new C4677(this));
        hashMap.put(f32917, new C4604(this));
        hashMap.put(f32916, new C4603(this));
        hashMap.put(f32915, new C4573(this));
        hashMap.put(f32914, new C4564(this));
        return hashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        switch (str.hashCode()) {
            case -1764994669:
                if (str.equals(f32883)) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case -1757761411:
                if (str.equals(f32886)) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case -1751837367:
                if (str.equals(f32911)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1661930846:
                if (str.equals(f32908)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1611796569:
                if (str.equals(f32895)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case -1452673136:
                if (str.equals(f32906)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1264220508:
                if (str.equals(f32900)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -1205203919:
                if (str.equals(f32896)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case -1190251081:
                if (str.equals(f32889)) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case -1115843213:
                if (str.equals(f32882)) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case -955341033:
                if (str.equals(f32885)) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case -758374370:
                if (str.equals(f32888)) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case -587023626:
                if (str.equals(f32884)) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case -312786562:
                if (str.equals(f32913)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -233888832:
                if (str.equals(f32880)) {
                    c = '!';
                    break;
                }
                c = 65535;
                break;
            case -50587944:
                if (str.equals(f32899)) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case EMBEDDED_BROWSER_STORE_PRESENTED_VALUE:
                if (str.equals(f32897)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 83843:
                if (str.equals(f32891)) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 114221977:
                if (str.equals(f32902)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 218220615:
                if (str.equals(f32904)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 294386593:
                if (str.equals(f32907)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 305774826:
                if (str.equals(f32879)) {
                    c = '\"';
                    break;
                }
                c = 65535;
                break;
            case 334157136:
                if (str.equals(f32881)) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case 598324252:
                if (str.equals(f32901)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 652259752:
                if (str.equals(f32890)) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 778319234:
                if (str.equals(f32887)) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case 809010015:
                if (str.equals(f32893)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 986039922:
                if (str.equals(f32894)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 996606931:
                if (str.equals(f32903)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 1840053850:
                if (str.equals(f32912)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1945237502:
                if (str.equals(f32909)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1956883725:
                if (str.equals(f32898)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 2019288557:
                if (str.equals(f32910)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 2082429859:
                if (str.equals(f32892)) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case 2110184418:
                if (str.equals(f32905)) {
                    c = '\b';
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
                return InneractiveInternalBrowserActivity.class;
            case 2:
            case 3:
                return InneractiveFullscreenAdActivity.class;
            case 4:
            case 5:
                return InneractiveRichMediaVideoPlayerActivityCore.class;
            case 6:
                return InneractiveAdSpot.class;
            case 7:
                return InneractiveAdRequest.class;
            case '\b':
                return InneractiveAdRenderer.class;
            case '\t':
                return InneractiveMediationName.class;
            case '\n':
                return IAConfigManager.class;
            case 11:
                return InneractiveContentController.class;
            case '\f':
                return InneractiveUnitController.class;
            case '\r':
                return InneractiveAdViewUnitController.class;
            case 14:
                return UnitDisplayType.class;
            case 15:
                return InneractiveUnitController.EventsListener.class;
            case 16:
                return R.class;
            case 17:
                return InneractiveFullscreenVideoContentController.class;
            case 18:
                return InneractiveFullscreenAdEventsListener.class;
            case 19:
                return VideoContentListener.class;
            case 20:
                return InneractiveInternalBrowserActivity.InternalBrowserListener.class;
            case 21:
                return Tap.class;
            case 22:
                return InneractiveFullscreenAdEventsListenerAdapter.class;
            case 23:
                return InneractiveFullscreenUnitController.class;
            case 24:
                return InneractiveAdViewVideoContentController.class;
            case 25:
                return InneractiveUnitController.EventsListenerAdapter.class;
            case 26:
                return VideoContentListenerAdapter.class;
            case 27:
                return IAMraidKit.class;
            case 28:
                return IAmraidWebViewController.class;
            case 29:
                return IAVideoKit.class;
            case 30:
                return ImpressionData.class;
            case 31:
                return IArichMediaVideoView.class;
            case ' ':
                return IArichMediaVideoView.BaseVideoViewListener.class;
            case '!':
                return InneractiveFullscreenAdEventsListenerWithImpressionData.class;
            case '\"':
                return InneractiveAdViewEventsListenerWithImpressionData.class;
            default:
                return null;
        }
    }
}
