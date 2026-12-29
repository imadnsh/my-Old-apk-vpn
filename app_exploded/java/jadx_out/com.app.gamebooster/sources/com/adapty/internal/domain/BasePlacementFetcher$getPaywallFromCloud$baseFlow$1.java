package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.models.Variation;
import com.adapty.internal.domain.PlacementSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C6556fK;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Ly90;", "Lkotlin/Pair;", "Lcom/adapty/internal/data/models/Variation;", "Lcom/adapty/internal/domain/PlacementSource;", "invoke", "()Ly90;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher$getPaywallFromCloud$baseFlow$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ String $locale;
    final /* synthetic */ String $placementId;
    final /* synthetic */ VariationType $variationType;
    final /* synthetic */ BasePlacementFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePlacementFetcher$getPaywallFromCloud$baseFlow$1(BasePlacementFetcher basePlacementFetcher, String str, String str2, VariationType variationType) {
        super(0);
        this.this$0 = basePlacementFetcher;
        this.$placementId = str;
        this.$locale = str2;
        this.$variationType = variationType;
    }

    @Override // p000.InterfaceC13254te0
    public final InterfaceC13999y90 invoke() {
        List localFallbackEntities;
        CacheRepository cacheRepository;
        Object m34972o;
        localFallbackEntities = this.this$0.getLocalFallbackEntities(this.$placementId);
        if (localFallbackEntities == null) {
            return null;
        }
        BasePlacementFetcher basePlacementFetcher = this.this$0;
        String str = this.$placementId;
        String str2 = this.$locale;
        VariationType variationType = this.$variationType;
        cacheRepository = basePlacementFetcher.cacheRepository;
        try {
            m34972o = basePlacementFetcher.extractSingleVariation(localFallbackEntities, cacheRepository.getProfileId(), str, str2, PlacementSource.Fallback.Local.INSTANCE, variationType);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        Variation variation = (Variation) m34972o;
        if (variation != null) {
            return new C6556fK(new Pair(variation, PlacementSource.Fallback.Local.INSTANCE), 1);
        }
        return null;
    }
}
