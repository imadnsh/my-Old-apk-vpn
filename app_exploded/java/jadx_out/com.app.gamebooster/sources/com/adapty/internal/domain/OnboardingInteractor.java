package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.utils.OnboardingMapper;
import com.adapty.models.AdaptyOnboarding;
import com.adapty.models.AdaptyPlacementFetchPolicy;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C3415H2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$¨\u0006%"}, m32050d2 = {"Lcom/adapty/internal/domain/OnboardingInteractor;", "", "Lcom/adapty/internal/domain/BasePlacementFetcher;", "onboardingFetcher", "Lcom/adapty/internal/utils/OnboardingMapper;", "onboardingMapper", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "analyticsTracker", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "<init>", "(Lcom/adapty/internal/domain/BasePlacementFetcher;Lcom/adapty/internal/utils/OnboardingMapper;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/cache/CacheRepository;)V", "", "placementId", "locale", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "fetchPolicy", "", C3415H2.f28559t, "Ly90;", "Lcom/adapty/models/AdaptyOnboarding;", "getOnboarding", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;", "getOnboardingUntargeted", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;", "onboarding", "screenName", "screenOrder", "", "isLastScreen", "LTi2;", "logShowOnboardingInternal", "(Lcom/adapty/models/AdaptyOnboarding;Ljava/lang/String;IZ)V", "Lcom/adapty/internal/domain/BasePlacementFetcher;", "Lcom/adapty/internal/utils/OnboardingMapper;", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "Lcom/adapty/internal/data/cache/CacheRepository;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OnboardingInteractor {
    private final AnalyticsTracker analyticsTracker;
    private final CacheRepository cacheRepository;
    private final BasePlacementFetcher onboardingFetcher;
    private final OnboardingMapper onboardingMapper;

    public OnboardingInteractor(BasePlacementFetcher basePlacementFetcher, OnboardingMapper onboardingMapper, AnalyticsTracker analyticsTracker, CacheRepository cacheRepository) {
        AbstractC10379bz0.m10865q(basePlacementFetcher, "onboardingFetcher");
        AbstractC10379bz0.m10865q(onboardingMapper, "onboardingMapper");
        AbstractC10379bz0.m10865q(analyticsTracker, "analyticsTracker");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        this.onboardingFetcher = basePlacementFetcher;
        this.onboardingMapper = onboardingMapper;
        this.analyticsTracker = analyticsTracker;
        this.cacheRepository = cacheRepository;
    }

    public final InterfaceC13999y90 getOnboarding(String placementId, final String locale, AdaptyPlacementFetchPolicy fetchPolicy, int loadTimeout) {
        AbstractC10379bz0.m10865q(placementId, "placementId");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        final InterfaceC13999y90 fetchOnboarding = this.onboardingFetcher.fetchOnboarding(placementId, locale, fetchPolicy, loadTimeout);
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.OnboardingInteractor$getOnboarding$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.OnboardingInteractor$getOnboarding$$inlined$map$1$2 */
            public static final class C21432<T> implements A90 {
                final /* synthetic */ String $locale$inlined;
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ OnboardingInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.OnboardingInteractor$getOnboarding$$inlined$map$1$2", m28806f = "OnboardingInteractor.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.OnboardingInteractor$getOnboarding$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C21432.this.emit(null, this);
                    }
                }

                public C21432(A90 a90, OnboardingInteractor onboardingInteractor, String str) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = onboardingInteractor;
                    this.$locale$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, p000.InterfaceC8489yF r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.adapty.internal.domain.OnboardingInteractor$getOnboarding$$inlined$map$1.C21432.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.adapty.internal.domain.OnboardingInteractor$getOnboarding$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.OnboardingInteractor$getOnboarding$$inlined$map$1.C21432.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.OnboardingInteractor$getOnboarding$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.OnboardingInteractor$getOnboarding$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r7)
                        goto L4b
                    L27:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r7)
                        A90 r7 = r5.$this_unsafeFlow
                        com.adapty.internal.data.models.Onboarding r6 = (com.adapty.internal.data.models.Onboarding) r6
                        com.adapty.internal.domain.OnboardingInteractor r2 = r5.this$0
                        com.adapty.internal.utils.OnboardingMapper r2 = com.adapty.internal.domain.OnboardingInteractor.access$getOnboardingMapper$p(r2)
                        java.lang.String r4 = r5.$locale$inlined
                        com.adapty.models.AdaptyOnboarding r6 = r2.map(r6, r4)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L4b
                        return r1
                    L4b:
                        Ti2 r6 = p000.Ti2.f14964a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.OnboardingInteractor$getOnboarding$$inlined$map$1.C21432.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21432(a90, this, locale), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final InterfaceC13999y90 getOnboardingUntargeted(String placementId, final String locale, AdaptyPlacementFetchPolicy fetchPolicy) {
        AbstractC10379bz0.m10865q(placementId, "placementId");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        final InterfaceC13999y90 fetchOnboardingUntargeted = this.onboardingFetcher.fetchOnboardingUntargeted(placementId, locale, fetchPolicy);
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1$2 */
            public static final class C21442<T> implements A90 {
                final /* synthetic */ String $locale$inlined;
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ OnboardingInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1$2", m28806f = "OnboardingInteractor.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C21442.this.emit(null, this);
                    }
                }

                public C21442(A90 a90, OnboardingInteractor onboardingInteractor, String str) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = onboardingInteractor;
                    this.$locale$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, p000.InterfaceC8489yF r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.adapty.internal.domain.OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1.C21442.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.adapty.internal.domain.OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1.C21442.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r7)
                        goto L4b
                    L27:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r7)
                        A90 r7 = r5.$this_unsafeFlow
                        com.adapty.internal.data.models.Onboarding r6 = (com.adapty.internal.data.models.Onboarding) r6
                        com.adapty.internal.domain.OnboardingInteractor r2 = r5.this$0
                        com.adapty.internal.utils.OnboardingMapper r2 = com.adapty.internal.domain.OnboardingInteractor.access$getOnboardingMapper$p(r2)
                        java.lang.String r4 = r5.$locale$inlined
                        com.adapty.models.AdaptyOnboarding r6 = r2.map(r6, r4)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L4b
                        return r1
                    L4b:
                        Ti2 r6 = p000.Ti2.f14964a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1.C21442.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21442(a90, this, locale), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final void logShowOnboardingInternal(AdaptyOnboarding onboarding, String screenName, int screenOrder, boolean isLastScreen) {
        AbstractC10379bz0.m10865q(onboarding, "onboarding");
        AnalyticsTracker analyticsTracker = this.analyticsTracker;
        HashMap m29436i0 = AbstractC10949fW0.m29436i0(new Pair("variation_id", onboarding.getVariationId()), new Pair("onboarding_screen_order", Integer.valueOf(screenOrder)), new Pair("onboarding_latest_screen", Boolean.valueOf(isLastScreen)));
        if (screenName != null) {
            m29436i0.put("onboarding_screen_name", screenName);
        }
        AnalyticsTracker.DefaultImpls.trackEvent$default(analyticsTracker, "new_onboarding_screen_showed", m29436i0, null, null, 12, null);
        if (screenOrder == 0 && onboarding.getPlacement().getIsTrackingPurchases()) {
            this.cacheRepository.saveOnboardingVariationId(onboarding.getVariationId());
        }
    }
}
