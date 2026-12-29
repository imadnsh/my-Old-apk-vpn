package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.models.AttributionData;
import com.adapty.internal.utils.AttributionHelper;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/models/AttributionData;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ProfileInteractor$updateAttribution$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Map<String, Object> $attribution;
    final /* synthetic */ String $source;
    final /* synthetic */ ProfileInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileInteractor$updateAttribution$1(ProfileInteractor profileInteractor, Map<String, ? extends Object> map, String str) {
        super(0);
        this.this$0 = profileInteractor;
        this.$attribution = map;
        this.$source = str;
    }

    @Override // p000.InterfaceC13254te0
    public final AttributionData invoke() {
        AttributionHelper attributionHelper;
        CacheRepository cacheRepository;
        attributionHelper = this.this$0.attributionHelper;
        Map<String, ? extends Object> map = this.$attribution;
        String str = this.$source;
        cacheRepository = this.this$0.cacheRepository;
        return attributionHelper.createAttributionData(map, str, cacheRepository.getProfileId());
    }
}
