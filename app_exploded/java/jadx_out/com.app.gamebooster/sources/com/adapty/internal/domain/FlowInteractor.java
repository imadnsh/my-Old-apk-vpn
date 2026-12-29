package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.utils.FlowMapper;
import com.adapty.models.AdaptyPlacementFetchPolicy;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C3415H2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.EnumC1281TG;
import p000.GV0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000 +2\u00020\u0001:\u0001+B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b!\u0010\"J9\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00110\u001d2\u0006\u0010#\u001a\u00020\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*¨\u0006,"}, m32050d2 = {"Lcom/adapty/internal/domain/FlowInteractor;", "", "Lcom/adapty/internal/domain/BasePlacementFetcher;", "flowFetcher", "Lcom/adapty/internal/utils/FlowMapper;", "flowMapper", "Lcom/adapty/internal/domain/AuthInteractor;", "authInteractor", "Lcom/adapty/internal/data/cloud/CloudRepository;", "cloudRepository", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "<init>", "(Lcom/adapty/internal/domain/BasePlacementFetcher;Lcom/adapty/internal/utils/FlowMapper;Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;)V", "", "flowId", "viewConfigurationId", "", "getLocalViewConfig", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "rawConfig", "locale", "wrapViewConfigIfNeeded", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "placementId", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "fetchPolicy", "", C3415H2.f28559t, "Ly90;", "Lcom/adapty/models/AdaptyFlow;", "getFlow", "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;", "getFlowUntargeted", "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;", "flow", "getViewConfiguration", "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;I)Ly90;", "Lcom/adapty/internal/domain/BasePlacementFetcher;", "Lcom/adapty/internal/utils/FlowMapper;", "Lcom/adapty/internal/domain/AuthInteractor;", "Lcom/adapty/internal/data/cloud/CloudRepository;", "Lcom/adapty/internal/data/cache/CacheRepository;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowInteractor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String DATA_KEY = "data";

    @Deprecated
    public static final String LANG_KEY = "lang";

    @Deprecated
    public static final String PAYWALL_BUILDER_CONFIG_KEY = "paywall_builder_config";

    @Deprecated
    public static final String PAYWALL_BUILDER_ID_KEY = "paywall_builder_id";
    private final AuthInteractor authInteractor;
    private final CacheRepository cacheRepository;
    private final CloudRepository cloudRepository;
    private final BasePlacementFetcher flowFetcher;
    private final FlowMapper flowMapper;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/domain/FlowInteractor$Companion;", "", "()V", "DATA_KEY", "", "LANG_KEY", "PAYWALL_BUILDER_CONFIG_KEY", "PAYWALL_BUILDER_ID_KEY", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public FlowInteractor(BasePlacementFetcher basePlacementFetcher, FlowMapper flowMapper, AuthInteractor authInteractor, CloudRepository cloudRepository, CacheRepository cacheRepository) {
        AbstractC10379bz0.m10865q(basePlacementFetcher, "flowFetcher");
        AbstractC10379bz0.m10865q(flowMapper, "flowMapper");
        AbstractC10379bz0.m10865q(authInteractor, "authInteractor");
        AbstractC10379bz0.m10865q(cloudRepository, "cloudRepository");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        this.flowFetcher = basePlacementFetcher;
        this.flowMapper = flowMapper;
        this.authInteractor = authInteractor;
        this.cloudRepository = cloudRepository;
        this.cacheRepository = cacheRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> getLocalViewConfig(String flowId, String viewConfigurationId) {
        Map<String, Object> flowViewConfig = this.cacheRepository.getFlowViewConfig(flowId, viewConfigurationId);
        return flowViewConfig == null ? this.cacheRepository.getFlowViewConfigFallback(viewConfigurationId) : flowViewConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> wrapViewConfigIfNeeded(Map<String, ? extends Object> rawConfig, String viewConfigurationId, String locale) {
        if (rawConfig.containsKey("paywall_builder_config")) {
            return rawConfig;
        }
        Object obj = rawConfig.get("data");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null && map.containsKey("paywall_builder_config")) {
            return rawConfig;
        }
        GV0 gv0 = new GV0();
        gv0.put("paywall_builder_id", viewConfigurationId);
        gv0.put("paywall_builder_config", rawConfig);
        if (locale != null) {
            gv0.put("lang", locale);
        }
        return gv0.m2639b();
    }

    public final InterfaceC13999y90 getFlow(String placementId, AdaptyPlacementFetchPolicy fetchPolicy, int loadTimeout) {
        AbstractC10379bz0.m10865q(placementId, "placementId");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        final InterfaceC13999y90 fetchFlow = this.flowFetcher.fetchFlow(placementId, fetchPolicy, loadTimeout);
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.FlowInteractor$getFlow$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.FlowInteractor$getFlow$$inlined$map$1$2 */
            public static final class C21402<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ FlowInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.FlowInteractor$getFlow$$inlined$map$1$2", m28806f = "FlowInteractor.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.FlowInteractor$getFlow$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C21402.this.emit(null, this);
                    }
                }

                public C21402(A90 a90, FlowInteractor flowInteractor) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = flowInteractor;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.adapty.internal.domain.FlowInteractor$getFlow$$inlined$map$1.C21402.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.internal.domain.FlowInteractor$getFlow$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.FlowInteractor$getFlow$$inlined$map$1.C21402.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.FlowInteractor$getFlow$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.FlowInteractor$getFlow$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L49
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        com.adapty.internal.data.models.FlowDto r5 = (com.adapty.internal.data.models.FlowDto) r5
                        com.adapty.internal.domain.FlowInteractor r2 = r4.this$0
                        com.adapty.internal.utils.FlowMapper r2 = com.adapty.internal.domain.FlowInteractor.access$getFlowMapper$p(r2)
                        com.adapty.models.AdaptyFlow r5 = r2.map(r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L49
                        return r1
                    L49:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.FlowInteractor$getFlow$$inlined$map$1.C21402.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21402(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final InterfaceC13999y90 getFlowUntargeted(String placementId, AdaptyPlacementFetchPolicy fetchPolicy) {
        AbstractC10379bz0.m10865q(placementId, "placementId");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        final InterfaceC13999y90 fetchFlowUntargeted = this.flowFetcher.fetchFlowUntargeted(placementId, fetchPolicy);
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.FlowInteractor$getFlowUntargeted$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.FlowInteractor$getFlowUntargeted$$inlined$map$1$2 */
            public static final class C21412<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ FlowInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.FlowInteractor$getFlowUntargeted$$inlined$map$1$2", m28806f = "FlowInteractor.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.FlowInteractor$getFlowUntargeted$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C21412.this.emit(null, this);
                    }
                }

                public C21412(A90 a90, FlowInteractor flowInteractor) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = flowInteractor;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.adapty.internal.domain.FlowInteractor$getFlowUntargeted$$inlined$map$1.C21412.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.internal.domain.FlowInteractor$getFlowUntargeted$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.FlowInteractor$getFlowUntargeted$$inlined$map$1.C21412.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.FlowInteractor$getFlowUntargeted$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.FlowInteractor$getFlowUntargeted$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L49
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        com.adapty.internal.data.models.FlowDto r5 = (com.adapty.internal.data.models.FlowDto) r5
                        com.adapty.internal.domain.FlowInteractor r2 = r4.this$0
                        com.adapty.internal.utils.FlowMapper r2 = com.adapty.internal.domain.FlowInteractor.access$getFlowMapper$p(r2)
                        com.adapty.models.AdaptyFlow r5 = r2.map(r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L49
                        return r1
                    L49:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.FlowInteractor$getFlowUntargeted$$inlined$map$1.C21412.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21412(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r4 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.InterfaceC13999y90 getViewConfiguration(final com.adapty.models.AdaptyFlow r15, java.lang.String r16, int r17) {
        /*
            r14 = this;
            r0 = r17
            java.lang.String r1 = "flow"
            p000.AbstractC10379bz0.m10865q(r15, r1)
            r1 = 0
            if (r16 == 0) goto L21
            java.lang.CharSequence r4 = p000.AbstractC13814x12.m35628n1(r16)
            java.lang.String r4 = r4.toString()
            if (r4 == 0) goto L21
            int r5 = r4.length()
            if (r5 <= 0) goto L1b
            goto L1c
        L1b:
            r4 = r1
        L1c:
            if (r4 != 0) goto L1f
            goto L21
        L1f:
            r6 = r4
            goto L24
        L21:
            java.lang.String r4 = "en"
            goto L1f
        L24:
            java.lang.String r4 = r15.getViewConfigurationId()
            if (r4 != 0) goto L35
            com.adapty.internal.domain.FlowInteractor$getViewConfiguration$viewConfigurationId$1 r0 = new com.adapty.internal.domain.FlowInteractor$getViewConfiguration$viewConfigurationId$1
            r0.<init>(r1)
            fK r1 = new fK
            r1.<init>(r0)
            return r1
        L35:
            java.util.Map r5 = r15.getViewConfig()
            if (r5 == 0) goto L46
            java.util.Map r0 = r14.wrapViewConfigIfNeeded(r5, r4, r6)
            fK r1 = new fK
            r3 = 1
            r1.<init>(r0, r3)
            return r1
        L46:
            com.adapty.internal.data.cache.CacheRepository r5 = r14.cacheRepository
            com.adapty.internal.data.models.ProfileDto r5 = r5.getProfile()
            if (r5 == 0) goto L59
            java.lang.Boolean r5 = r5.getIsTestUser()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r5 = p000.AbstractC10379bz0.m10859k(r5, r7)
            goto L5a
        L59:
            r5 = 0
        L5a:
            if (r5 != 0) goto L71
            java.lang.String r7 = r15.getId()
            java.util.Map r7 = r14.getLocalViewConfig(r7, r4)
            if (r7 == 0) goto L71
            java.util.Map r0 = r14.wrapViewConfigIfNeeded(r7, r4, r6)
            fK r1 = new fK
            r3 = 1
            r1.<init>(r0, r3)
            return r1
        L71:
            com.adapty.internal.domain.AuthInteractor r7 = r14.authInteractor
            com.adapty.internal.domain.FlowInteractor$getViewConfiguration$baseFlow$1 r11 = new com.adapty.internal.domain.FlowInteractor$getViewConfiguration$baseFlow$1
            r11.<init>(r14, r15, r4, r1)
            r12 = 3
            r13 = 0
            r8 = 0
            r10 = 0
            y90 r7 = com.adapty.internal.domain.AuthInteractor.runWhenAuthDataSynced$default(r7, r8, r10, r11, r12, r13)
            r8 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r8) goto L87
            goto L8d
        L87:
            int r0 = r0 + (-500)
            y90 r7 = com.adapty.internal.utils.UtilsKt.timeout(r7, r0)
        L8d:
            com.adapty.internal.domain.FlowInteractor$getViewConfiguration$3 r0 = new com.adapty.internal.domain.FlowInteractor$getViewConfiguration$3
            r0.<init>(r14, r15, r4, r1)
            J90 r8 = new J90
            r8.<init>(r7, r0)
            com.adapty.internal.domain.FlowInteractor$getViewConfiguration$4 r0 = new com.adapty.internal.domain.FlowInteractor$getViewConfiguration$4
            r1 = r5
            r5 = 0
            r2 = r14
            r3 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            J90 r1 = new J90
            r1.<init>(r8, r0)
            com.adapty.internal.domain.FlowInteractor$getViewConfiguration$$inlined$map$1 r0 = new com.adapty.internal.domain.FlowInteractor$getViewConfiguration$$inlined$map$1
            r5 = r6
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.FlowInteractor.getViewConfiguration(com.adapty.models.AdaptyFlow, java.lang.String, int):y90");
    }
}
