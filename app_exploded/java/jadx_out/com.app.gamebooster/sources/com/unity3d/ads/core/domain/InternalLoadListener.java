package com.unity3d.ads.core.domain;

import com.ironsource.C5242pg;
import com.unity3d.ads.UnityAdsError;
import com.unity3d.ads.core.data.model.AdObject;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/InternalLoadListener;", "", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "LTi2;", C5242pg.f37035j, "(Lcom/unity3d/ads/core/data/model/AdObject;)V", "Lcom/unity3d/ads/UnityAdsError;", "error", "onAdLoadFail", "(Lcom/unity3d/ads/UnityAdsError;)V", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface InternalLoadListener {
    void onAdLoadFail(UnityAdsError error);

    void onAdLoaded(AdObject adObject);
}
