package com.safedk.android.analytics.brandsafety.creatives.infos;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;

@AdNetworkIdentifier(packageName = C5666h.f41169h)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AdMobCreativeInfo extends CreativeInfo {

    /* renamed from: Y */
    private static String[] f40131Y = {"googleusercontent.com", "/simgad/", "mts0.google.com", "gstatic.com", "pageadimg/imgad"};

    /* renamed from: a */
    private static final String f40132a = "AdMobCreativeInfo";
    private static final long serialVersionUID = 0;

    public AdMobCreativeInfo() {
    }

    public AdMobCreativeInfo(String id, BrandSafetyUtils.AdType adType, String creativeId, String clickUrl, String placementId, String videoUrl, String sdkVersion, String downstreamStruct, String appPackageName) {
        super(adType, C5666h.f41169h, id, creativeId, clickUrl, videoUrl, downstreamStruct, sdkVersion);
        this.f40204K = placementId;
        if (m26402p() == null && appPackageName != null) {
            m26405q(appPackageName);
        }
    }

    /* renamed from: a */
    public static boolean m26287a(String str) {
        for (String str2 : f40131Y) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: b */
    protected boolean mo26288b(String str) {
        return m26287a(str) || super.mo26288b(str);
    }
}
