package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.unity3d.ads.UnityAds;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import com.unity3d.services.banners.BannerView;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.X */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3820X extends AbstractC4076 {

    /* renamed from: סּ */
    public static final String f30677 = StringFog.decrypt("10IQrPBYGr7iTzOr7VU=\n", "liZFwpksW90=\n");

    /* renamed from: טּ */
    public static final String f30676 = StringFog.decrypt("gdAeVQ4RThibjBdVCBpVGovcFghVHkMfzN4XDhUWU0Kj2yYVEgtmD5bWBRIPBg==\n", "4r9ze3t/J2w=\n");

    /* renamed from: ﬤ */
    public static final String f30675 = StringFog.decrypt("SaLfuuZNwJNutA==\n", "C8Ox1IM/lvo=\n");

    /* renamed from: 爫 */
    public static final String f30674 = StringFog.decrypt("FwaIw2pnViUNWoHDbGxNJx0KgJ4xa14/GgyXnjFLXj8aDJe7dmxI\n", "dGnl7R8JP1E=\n");

    public C3820X(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﻛ */
    public final String mo20460() {
        String version = UnityAds.getVersion();
        if (version != null) {
            return version.split(StringFog.decrypt("7w==\n", "wqMSSuoaA1U=\n"))[0];
        }
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾇ */
    public final HashMap mo20462() {
        return new HashMap();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4076
    /* renamed from: ﾒ */
    public final Class mo20461(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 252148886) {
            if (str.equals(f30677)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 961844241) {
            if (str.equals(f30675)) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 1067215379) {
            if (hashCode == 1531208100 && str.equals(f30676)) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals(f30674)) {
                c = 3;
            }
            c = 65535;
        }
        if (c == 0 || c == 1) {
            return AdUnitActivity.class;
        }
        if (c == 2 || c == 3) {
            return BannerView.class;
        }
        return null;
    }
}
