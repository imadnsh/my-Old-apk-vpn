package com.safedk.android.analytics.brandsafety.creatives.infos;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;

@AdNetworkIdentifier(packageName = C5666h.f41159D)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class MolocoCreativeInfo extends CreativeInfo {
    private static final long serialVersionUID = 0;

    public MolocoCreativeInfo() {
    }

    public MolocoCreativeInfo(BrandSafetyUtils.AdType adType, String sdk, String id, String creativeId, String downstreamStruct, String sdkVersion, String placementId, String packageName, String adDomain, String eventId) {
        super(adType, sdk, id, creativeId, null, null, downstreamStruct, sdkVersion);
        this.f40204K = placementId;
        this.f40223aX = adDomain;
        this.f40205M = packageName;
        m26387h(eventId);
    }
}
