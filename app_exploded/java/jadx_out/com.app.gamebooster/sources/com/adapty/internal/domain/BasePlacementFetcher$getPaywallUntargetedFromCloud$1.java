package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.data.models.Variation;
import com.adapty.internal.data.models.Variations;
import com.adapty.internal.domain.PlacementSource;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$getPaywallUntargetedFromCloud$1", m28806f = "BasePlacementFetcher.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/models/Variation;", "it", ""}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher$getPaywallUntargetedFromCloud$1 extends P32 implements Function2 {
    final /* synthetic */ String $id;
    final /* synthetic */ String $locale;
    final /* synthetic */ VariationType $variationType;
    int label;
    final /* synthetic */ BasePlacementFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePlacementFetcher$getPaywallUntargetedFromCloud$1(BasePlacementFetcher basePlacementFetcher, String str, String str2, VariationType variationType, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = basePlacementFetcher;
        this.$id = str;
        this.$locale = str2;
        this.$variationType = variationType;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new BasePlacementFetcher$getPaywallUntargetedFromCloud$1(this.this$0, this.$id, this.$locale, this.$variationType, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (InterfaceC8489yF) obj2);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CloudRepository cloudRepository;
        CacheRepository cacheRepository;
        Variation extractSingleVariation;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        cloudRepository = this.this$0.cloudRepository;
        Variations data = cloudRepository.getVariationsUntargeted(this.$id, this.$locale, this.$variationType).getData();
        Variation entityFromCache$default = BasePlacementFetcher.getEntityFromCache$default(this.this$0, this.$id, this.$locale, this.$variationType, (Long) null, 8, (Object) null);
        if (entityFromCache$default != null && data.getSnapshotAt() < entityFromCache$default.getSnapshotAt()) {
            return entityFromCache$default;
        }
        cacheRepository = this.this$0.cacheRepository;
        extractSingleVariation = this.this$0.extractSingleVariation(data.getData(), cacheRepository.getProfileId(), this.$id, this.$locale, PlacementSource.Untargeted.INSTANCE, this.$variationType);
        this.this$0.saveEntityToCache(this.$id, extractSingleVariation);
        return extractSingleVariation;
    }

    public final Object invoke(boolean z, InterfaceC8489yF interfaceC8489yF) {
        return ((BasePlacementFetcher$getPaywallUntargetedFromCloud$1) create(Boolean.valueOf(z), interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }
}
