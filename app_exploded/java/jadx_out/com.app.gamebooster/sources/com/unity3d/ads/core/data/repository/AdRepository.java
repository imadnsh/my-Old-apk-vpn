package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.model.AdObject;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC8264us;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/AdRepository;", "", "Lus;", "opportunityId", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "LTi2;", "addAd", "(Lus;Lcom/unity3d/ads/core/data/model/AdObject;)V", "getAd", "(Lus;)Lcom/unity3d/ads/core/data/model/AdObject;", "", "placementId", "pollOpportunityIdForPlacement", "(Ljava/lang/String;)Lus;", "enqueueOpportunityForPlacement", "(Ljava/lang/String;Lus;)V", "removeAd", "(Lus;)V", "", "hasOpportunityId", "(Lus;)Z", "", "getAllAds", "()Ljava/util/Map;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface AdRepository {
    void addAd(AbstractC8264us opportunityId, AdObject adObject);

    void enqueueOpportunityForPlacement(String placementId, AbstractC8264us opportunityId);

    AdObject getAd(AbstractC8264us opportunityId);

    Map<AbstractC8264us, AdObject> getAllAds();

    boolean hasOpportunityId(AbstractC8264us opportunityId);

    AbstractC8264us pollOpportunityIdForPlacement(String placementId);

    void removeAd(AbstractC8264us opportunityId);
}
