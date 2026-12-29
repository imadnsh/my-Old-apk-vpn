package com.adapty.internal.domain;

import com.adapty.internal.data.models.Variation;
import com.adapty.internal.domain.PlacementSource;
import com.adapty.internal.utils.UtilsKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C6556fK;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$2", m28806f = "BasePlacementFetcher.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"Lkotlin/Pair;", "Lcom/adapty/internal/data/models/Variation;", "Lcom/adapty/internal/domain/PlacementSource;", "<name for destructuring parameter 0>", "Ly90;", "<anonymous>", "(Lkotlin/Pair;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher$getPaywallFromCloud$2 extends P32 implements Function2 {
    final /* synthetic */ String $locale;
    final /* synthetic */ String $placementId;
    final /* synthetic */ VariationType $variationType;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BasePlacementFetcher this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$2$1", m28806f = "BasePlacementFetcher.kt", m28807l = {176}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/adapty/internal/data/models/Variation;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$2$1 */
    public static final class C21381 extends P32 implements Function2 {
        final /* synthetic */ String $locale;
        final /* synthetic */ String $placementId;
        final /* synthetic */ VariationType $variationType;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BasePlacementFetcher this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21381(BasePlacementFetcher basePlacementFetcher, String str, String str2, VariationType variationType, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = basePlacementFetcher;
            this.$placementId = str;
            this.$locale = str2;
            this.$variationType = variationType;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C21381 c21381 = new C21381(this.this$0, this.$placementId, this.$locale, this.$variationType, interfaceC8489yF);
            c21381.L$0 = obj;
            return c21381;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
            return ((C21381) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            Variation paywallOrVariationsFallbackFromCloud;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                A90 a90 = (A90) this.L$0;
                paywallOrVariationsFallbackFromCloud = this.this$0.getPaywallOrVariationsFallbackFromCloud(this.$placementId, this.$locale, this.$variationType);
                this.label = 1;
                if (a90.emit(paywallOrVariationsFallbackFromCloud, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/models/Variation;", "it", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$2$2 */
    public static final class C21392 extends EI0 implements Function1 {
        final /* synthetic */ Variation $variation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21392(Variation variation) {
            super(1);
            this.$variation = variation;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Variation invoke(Throwable th) {
            AbstractC10379bz0.m10865q(th, "it");
            return this.$variation;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePlacementFetcher$getPaywallFromCloud$2(BasePlacementFetcher basePlacementFetcher, String str, String str2, VariationType variationType, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = basePlacementFetcher;
        this.$placementId = str;
        this.$locale = str2;
        this.$variationType = variationType;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        BasePlacementFetcher$getPaywallFromCloud$2 basePlacementFetcher$getPaywallFromCloud$2 = new BasePlacementFetcher$getPaywallFromCloud$2(this.this$0, this.$placementId, this.$locale, this.$variationType, interfaceC8489yF);
        basePlacementFetcher$getPaywallFromCloud$2.L$0 = obj;
        return basePlacementFetcher$getPaywallFromCloud$2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        Pair pair = (Pair) this.L$0;
        Variation variation = (Variation) pair.f51157a;
        return ((PlacementSource) pair.f51158b) instanceof PlacementSource.Fallback.Local ? UtilsKt.recoverOnReachabilityError(new C6556fK(new C21381(this.this$0, this.$placementId, this.$locale, this.$variationType, null)), new C21392(variation)) : new C6556fK(variation, 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Pair<? extends Variation, ? extends PlacementSource> pair, InterfaceC8489yF interfaceC8489yF) {
        return ((BasePlacementFetcher$getPaywallFromCloud$2) create(pair, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }
}
