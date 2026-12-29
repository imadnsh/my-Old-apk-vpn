package com.safedk.android.analytics.brandsafety.creatives.infos;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;

@AdNetworkIdentifier(packageName = C5666h.f41159D)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class MobileFuseCreativeInfo extends CreativeInfo {
    private static final long serialVersionUID = 0;

    public MobileFuseCreativeInfo() {
    }

    public MobileFuseCreativeInfo(BrandSafetyUtils.AdType adType, String sdk, String id, String creativeId, String sdkVersion, String placementId, String eventId) {
        super(adType, sdk, id, creativeId, null, null, null, sdkVersion);
        this.f40204K = placementId;
        m26387h(eventId);
    }
}
