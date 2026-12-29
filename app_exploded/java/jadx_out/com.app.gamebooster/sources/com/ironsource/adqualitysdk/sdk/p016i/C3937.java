package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.ironsource.adqualitysdk.sdk.ISAdQualityMediationNetwork;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ť */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3937 {

    /* renamed from: ｋ */
    public static final String f31276 = StringFog.decrypt("2Akz1WI9BofyHh/OQiYcmNweONJQJhqa/yk5zVQ8BpA=\n", "kXtcuzFSc/U=\n");

    /* renamed from: ﾇ */
    public final C4145 f31277;

    /* renamed from: ﾒ */
    public boolean f31278;

    static {
        StringFog.decrypt("uAq+oS3QJai7QbWmD9E/s7oCiK06\n", "1W/ayEykTMc=\n");
        StringFog.decrypt("z9/6CDmHQJDMlPEPFJZfms7q8gAhoUyJ\n", "orqeYVjzKf8=\n");
        StringFog.decrypt("RgsIZ6Rkk0hFQA9ioHGUZF4dGGGoQp9R\n", "K25sDsUQ+ic=\n");
    }

    public C3937(C4145 c4145) {
        this.f31277 = c4145;
        C3952 c3952 = new C3952(this);
        AbstractC4768 m21015 = AbstractC4768.m21015();
        synchronized (m21015) {
            m21015.f34179.add(c3952);
        }
    }

    /* renamed from: ﾒ */
    public static JSONObject m20591(C3937 c3937, ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        c3937.getClass();
        C4673 c4673 = new C4673();
        c4673.f33758 = true;
        c4673.f33761 = iSAdQualityCustomMediationRevenue.getRevenue();
        c4673.f33763 = m20590(iSAdQualityCustomMediationRevenue.getMediationNetwork());
        c4673.f33759 = iSAdQualityCustomMediationRevenue.getPlacement();
        c4673.f33757 = iSAdQualityCustomMediationRevenue.getCustomData();
        return c4673.m20970();
    }

    /* renamed from: ﾒ */
    public static String m20590(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.ADMOB) {
            return StringFog.decrypt("fHjd0DY=\n", "HRywv1QKRH0=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.DT_FAIR_BID) {
            return StringFog.decrypt("1qyetFDJgA==\n", "sM33xjKg5Fc=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.HELIUM) {
            return StringFog.decrypt("HEgxY+Su\n", "dC1dCpHDKig=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.LEVEL_PLAY) {
            return StringFog.decrypt("ovuCzZTrx6S47Q==\n", "0Y7yqOaYqMo=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.MAX) {
            return StringFog.decrypt("32Kt2FQ3qQ8=\n", "vhLdtDtBwGE=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.UNITY) {
            return StringFog.decrypt("9Ujv9/FSBXA=\n", "gCaGg4gzYQM=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.SELF_MEDIATED) {
            return StringFog.decrypt("X3/i3jJoitdNbuvc\n", "LBqOuF8N7r4=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.OTHER) {
            return StringFog.decrypt("S/ndNdQ=\n", "JI21UKbs1DU=\n");
        }
        return "";
    }
}
