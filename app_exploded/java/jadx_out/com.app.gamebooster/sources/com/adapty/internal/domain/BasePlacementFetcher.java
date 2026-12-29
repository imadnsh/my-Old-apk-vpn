package com.adapty.internal.domain;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.WebPurchaseArgsTypeAdapterFactory;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.data.cloud.Request;
import com.adapty.internal.data.cloud.Response;
import com.adapty.internal.data.models.BackendError;
import com.adapty.internal.data.models.CrossPlacementInfo;
import com.adapty.internal.data.models.FallbackVariations;
import com.adapty.internal.data.models.FlowDto;
import com.adapty.internal.data.models.ProfileDto;
import com.adapty.internal.data.models.Variation;
import com.adapty.internal.data.models.Variations;
import com.adapty.internal.data.serialization.extractors.SingleVariationExtractor;
import com.adapty.internal.domain.CheckPoint;
import com.adapty.internal.domain.PlacementSource;
import com.adapty.internal.utils.LifecycleManager;
import com.adapty.internal.utils.Logger;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.internal.utils.VariationPicker;
import com.adapty.models.AdaptyPlacementFetchPolicy;
import com.adapty.utils.AdaptyLogLevel;
import com.applovin.sdk.AppLovinErrorCodes;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C3415H2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10794ea0;
import p000.AbstractC10949fW0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.C11411iI1;
import p000.C6556fK;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.J90;
import p000.O90;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\"\u0010#J+\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b$\u0010%J<\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\"\n\b\u0000\u0010'\u0018\u0001*\u00020&*\b\u0012\u0004\u0012\u00020&0\u001b2\u000e\b\u0004\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140(H\u0082\b¢\u0006\u0004\b*\u0010+JG\u0010.\u001a\b\u0012\u0004\u0012\u00020&0\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u001b0(2\u0014\u0010-\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u001b0(H\u0002¢\u0006\u0004\b.\u0010/J=\u00104\u001a\b\u0012\u0004\u0012\u00020&0\u001b2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J=\u0010:\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u000209\u0018\u0001082\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00103\u001a\u0002022\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b:\u0010;J/\u0010<\u001a\u00020&2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00107\u001a\u0002062\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b<\u0010=J'\u0010>\u001a\u00020&2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b>\u0010?J/\u0010A\u001a\u00020&2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bA\u0010BJ/\u0010C\u001a\u00020&2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bC\u0010BJ'\u0010G\u001a\u0004\u0018\u00010&2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020&0D2\u0006\u0010F\u001a\u00020\u0014H\u0002¢\u0006\u0004\bG\u0010HJE\u0010J\u001a\u00020&2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020&0D2\u0006\u0010F\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00107\u001a\u0002092\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010N\u001a\u00020M2\u0006\u0010L\u001a\u00020&2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bN\u0010OJ?\u0010P\u001a\b\u0012\u0004\u0012\u00020&0\u001b*\b\u0012\u0004\u0012\u00020&0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00107\u001a\u0002092\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bP\u0010QJ\u001f\u0010S\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010R2\u0006\u00100\u001a\u00020\u0014H\u0002¢\u0006\u0004\bS\u0010TJ-\u0010U\u001a\b\u0012\u0004\u0012\u00020&0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bU\u0010VJ9\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u001b2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00103\u001a\u0002022\b\u0010X\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\bY\u0010ZJ\u001f\u0010\\\u001a\u00020M2\u0006\u00100\u001a\u00020\u00142\u0006\u0010[\u001a\u00020&H\u0002¢\u0006\u0004\b\\\u0010]J;\u0010`\u001a\u0004\u0018\u00010&2\u0006\u00100\u001a\u00020\u00142\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00140^2\u0006\u00103\u001a\u0002022\n\b\u0002\u0010X\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\b`\u0010aJ5\u0010`\u001a\u0004\u0018\u00010&2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00103\u001a\u0002022\n\b\u0002\u0010X\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\b`\u0010bJ\u0019\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u001bH\u0082@ø\u0001\u0000¢\u0006\u0004\bd\u0010eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010gR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010hR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010iR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010jR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010kR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010lR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010mR\u0014\u0010o\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010p\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006q"}, m32050d2 = {"Lcom/adapty/internal/domain/BasePlacementFetcher;", "", "Lcom/adapty/internal/domain/AuthInteractor;", "authInteractor", "Lcom/adapty/internal/domain/PurchasesInteractor;", "purchasesInteractor", "Lcom/adapty/internal/data/cloud/CloudRepository;", "cloudRepository", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/utils/LifecycleManager;", "lifecycleManager", "Lcom/adapty/internal/utils/VariationPicker;", "variationPicker", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "analyticsTracker", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "crossPlacementInfoLock", "<init>", "(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/utils/VariationPicker;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Ljava/util/concurrent/locks/ReentrantReadWriteLock;)V", "", "id", "locale", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "fetchPolicy", "", C3415H2.f28559t, "Ly90;", "Lcom/adapty/internal/data/models/Onboarding;", "fetchOnboarding", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;", "Lcom/adapty/internal/data/models/FlowDto;", "fetchFlow", "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;", "fetchFlowUntargeted", "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;", "fetchOnboardingUntargeted", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;", "Lcom/adapty/internal/data/models/Variation;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function0;", "errorMessage", "filterVariationByTypeOrError", "(Ly90;Lte0;)Ly90;", "fetchFromCloud", "fetchFromCache", "getPaywallInternal", "(Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lte0;Lte0;)Ly90;", "placementId", "placementRequestId", "Lcom/adapty/internal/domain/VariationType;", "variationType", "getPaywallFromCloud", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/adapty/internal/domain/VariationType;)Ly90;", "Lcom/adapty/internal/domain/PlacementSource$Regular;", "placementSource", "Lkotlin/Pair;", "Lcom/adapty/internal/domain/PlacementSource;", "pickVariationWithSourceFromDeviceOrNull", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Lcom/adapty/internal/domain/PlacementSource$Regular;)Lkotlin/Pair;", "getPaywallOrVariationsFromCloud", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource$Regular;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;", "getPaywallOrVariationsFallbackFromCloud", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;", "variationId", "getPaywallByVariationId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;", "getRemoteFallbackEntityByVariationId", "", SingleVariationExtractor.flowPaywallsKey, "profileId", "pickVariation", "(Ljava/util/Collection;Ljava/lang/String;)Lcom/adapty/internal/data/models/Variation;", "paywalls", "extractSingleVariation", "(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;", WebPurchaseArgsTypeAdapterFactory.PAYWALL, "LTi2;", "sendVariationAssignedEvent", "(Lcom/adapty/internal/data/models/Variation;Lcom/adapty/internal/domain/VariationType;)V", "handleFetchPaywallError", "(Ly90;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Ly90;", "", "getLocalFallbackEntities", "(Ljava/lang/String;)Ljava/util/List;", "getPaywallUntargetedFromCloud", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Ly90;", "", "maxAgeMillis", "getPaywallFromCache", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Ly90;", "entity", "saveEntityToCache", "(Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V", "", "locales", "getEntityFromCache", "(Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;", "", "syncPurchasesIfNeeded", "(LyF;)Ljava/lang/Object;", "Lcom/adapty/internal/domain/AuthInteractor;", "Lcom/adapty/internal/domain/PurchasesInteractor;", "Lcom/adapty/internal/data/cloud/CloudRepository;", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/utils/LifecycleManager;", "Lcom/adapty/internal/utils/VariationPicker;", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;", "checkpointHolder", "Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher {
    private final AnalyticsTracker analyticsTracker;
    private final AuthInteractor authInteractor;
    private final CacheRepository cacheRepository;
    private final FetchPaywallCheckpointHolder checkpointHolder;
    private final CloudRepository cloudRepository;
    private final ReentrantReadWriteLock crossPlacementInfoLock;
    private final LifecycleManager lifecycleManager;
    private final PurchasesInteractor purchasesInteractor;
    private final VariationPicker variationPicker;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VariationType.values().length];
            try {
                iArr[VariationType.Onboarding.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VariationType.Flow.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BasePlacementFetcher(AuthInteractor authInteractor, PurchasesInteractor purchasesInteractor, CloudRepository cloudRepository, CacheRepository cacheRepository, LifecycleManager lifecycleManager, VariationPicker variationPicker, AnalyticsTracker analyticsTracker, ReentrantReadWriteLock reentrantReadWriteLock) {
        AbstractC10379bz0.m10865q(authInteractor, "authInteractor");
        AbstractC10379bz0.m10865q(purchasesInteractor, "purchasesInteractor");
        AbstractC10379bz0.m10865q(cloudRepository, "cloudRepository");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(lifecycleManager, "lifecycleManager");
        AbstractC10379bz0.m10865q(variationPicker, "variationPicker");
        AbstractC10379bz0.m10865q(analyticsTracker, "analyticsTracker");
        AbstractC10379bz0.m10865q(reentrantReadWriteLock, "crossPlacementInfoLock");
        this.authInteractor = authInteractor;
        this.purchasesInteractor = purchasesInteractor;
        this.cloudRepository = cloudRepository;
        this.cacheRepository = cacheRepository;
        this.lifecycleManager = lifecycleManager;
        this.variationPicker = variationPicker;
        this.analyticsTracker = analyticsTracker;
        this.crossPlacementInfoLock = reentrantReadWriteLock;
        this.checkpointHolder = new FetchPaywallCheckpointHolder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Variation extractSingleVariation(Collection<? extends Variation> paywalls, String profileId, String placementId, String locale, PlacementSource placementSource, VariationType variationType) {
        Map<String, String> placementWithVariationMap;
        Map<String, String> placementWithVariationMap2;
        if (paywalls.isEmpty()) {
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, "Paywall couldn't be found: empty list", logger.getLogExecutor());
            }
            throw new AdaptyError(null, "Paywall couldn't be found: empty list", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Collection<? extends Variation> collection = paywalls;
        if (!(collection instanceof Collection) || !collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                CrossPlacementInfo crossPlacementInfo = ((Variation) it.next()).getCrossPlacementInfo();
                Object obj = null;
                Object obj2 = null;
                Map<String, String> placementWithVariationMap3 = crossPlacementInfo != null ? crossPlacementInfo.getPlacementWithVariationMap() : null;
                if (!(placementWithVariationMap3 == null || placementWithVariationMap3.isEmpty())) {
                    CrossPlacementInfo crossPlacementInfo2 = this.cacheRepository.getCrossPlacementInfo();
                    String str = (crossPlacementInfo2 == null || (placementWithVariationMap2 = crossPlacementInfo2.getPlacementWithVariationMap()) == null) ? null : placementWithVariationMap2.get(placementId);
                    if (str != null) {
                        boolean z = placementSource instanceof PlacementSource.Regular;
                        if (z) {
                            this.checkpointHolder.getAndUpdate(((PlacementSource.Regular) placementSource).getPlacementRequestId(), new CheckPoint.VariationAssigned(str));
                        }
                        Iterator<T> it2 = collection.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            if (AbstractC10379bz0.m10859k(((Variation) next).getVariationId(), str)) {
                                obj = next;
                                break;
                            }
                        }
                        Variation variation = (Variation) obj;
                        if (variation == null) {
                            variation = z ? getPaywallByVariationId(placementId, locale, str, variationType) : getRemoteFallbackEntityByVariationId(placementId, locale, str, variationType);
                        }
                        sendVariationAssignedEvent(variation, variationType);
                        return variation;
                    }
                    this.crossPlacementInfoLock.writeLock().lock();
                    CrossPlacementInfo crossPlacementInfo3 = this.cacheRepository.getCrossPlacementInfo();
                    Map<String, String> placementWithVariationMap4 = crossPlacementInfo3 != null ? crossPlacementInfo3.getPlacementWithVariationMap() : null;
                    String str2 = placementWithVariationMap4 != null ? placementWithVariationMap4.get(placementId) : null;
                    if (str2 != null) {
                        ReentrantReadWriteLock.WriteLock writeLock = this.crossPlacementInfoLock.writeLock();
                        AbstractC10379bz0.m10864p(writeLock, "crossPlacementInfoLock.writeLock()");
                        UtilsKt.unlockQuietly(writeLock);
                        boolean z2 = placementSource instanceof PlacementSource.Regular;
                        if (z2) {
                            this.checkpointHolder.getAndUpdate(((PlacementSource.Regular) placementSource).getPlacementRequestId(), new CheckPoint.VariationAssigned(str2));
                        }
                        Iterator<T> it3 = collection.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            Object next2 = it3.next();
                            if (AbstractC10379bz0.m10859k(((Variation) next2).getVariationId(), str2)) {
                                obj2 = next2;
                                break;
                            }
                        }
                        Variation variation2 = (Variation) obj2;
                        if (variation2 == null) {
                            variation2 = z2 ? getPaywallByVariationId(placementId, locale, str2, variationType) : getRemoteFallbackEntityByVariationId(placementId, locale, str2, variationType);
                        }
                        sendVariationAssignedEvent(variation2, variationType);
                        return variation2;
                    }
                    Variation pickVariation = paywalls.size() == 1 ? (Variation) AbstractC8207tz.m34794P0(collection) : pickVariation(paywalls, profileId);
                    if (pickVariation == null) {
                        ReentrantReadWriteLock.WriteLock writeLock2 = this.crossPlacementInfoLock.writeLock();
                        AbstractC10379bz0.m10864p(writeLock2, "crossPlacementInfoLock.writeLock()");
                        UtilsKt.unlockQuietly(writeLock2);
                        Logger logger2 = Logger.INSTANCE;
                        AdaptyLogLevel adaptyLogLevel2 = AdaptyLogLevel.ERROR;
                        if (logger2.canLog(adaptyLogLevel2.value)) {
                            AbstractC0804Lz.m4603t(adaptyLogLevel2, "Paywall couldn't be found", logger2.getLogExecutor());
                        }
                        throw new AdaptyError(null, "Paywall couldn't be found", AdaptyErrorCode.DECODING_FAILED, 1, null);
                    }
                    CrossPlacementInfo crossPlacementInfo4 = pickVariation.getCrossPlacementInfo();
                    if (crossPlacementInfo4 != null && (placementWithVariationMap = crossPlacementInfo4.getPlacementWithVariationMap()) != null) {
                        if (placementWithVariationMap.isEmpty()) {
                            placementWithVariationMap = null;
                        }
                        if (placementWithVariationMap != null && crossPlacementInfo3 != null && crossPlacementInfo3.getPlacementWithVariationMap().isEmpty()) {
                            this.cacheRepository.saveCrossPlacementInfoFromPaywall(CrossPlacementInfo.copy$default(crossPlacementInfo4, null, crossPlacementInfo3.getVersion(), 1, null));
                        }
                    }
                    PlacementSource.Regular regular = placementSource instanceof PlacementSource.Regular ? (PlacementSource.Regular) placementSource : null;
                    String placementRequestId = regular != null ? regular.getPlacementRequestId() : null;
                    if (placementRequestId != null) {
                        this.checkpointHolder.getAndUpdate(placementRequestId, new CheckPoint.VariationAssigned(pickVariation.getVariationId()));
                    }
                    ReentrantReadWriteLock.WriteLock writeLock3 = this.crossPlacementInfoLock.writeLock();
                    AbstractC10379bz0.m10864p(writeLock3, "crossPlacementInfoLock.writeLock()");
                    UtilsKt.unlockQuietly(writeLock3);
                    sendVariationAssignedEvent(pickVariation, variationType);
                    return pickVariation;
                }
            }
        }
        if (paywalls.size() == 1) {
            Variation variation3 = (Variation) AbstractC8207tz.m34794P0(collection);
            sendVariationAssignedEvent(variation3, variationType);
            return variation3;
        }
        Variation pickVariation2 = pickVariation(paywalls, profileId);
        if (pickVariation2 != null) {
            sendVariationAssignedEvent(pickVariation2, variationType);
            return pickVariation2;
        }
        Logger logger3 = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel3 = AdaptyLogLevel.ERROR;
        if (logger3.canLog(adaptyLogLevel3.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel3, "Paywall couldn't be found", logger3.getLogExecutor());
        }
        throw new AdaptyError(null, "Paywall couldn't be found", AdaptyErrorCode.DECODING_FAILED, 1, null);
    }

    private final <T extends Variation> InterfaceC13999y90 filterVariationByTypeOrError(InterfaceC13999y90 interfaceC13999y90, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Variation getEntityFromCache(String placementId, Set<String> locales, VariationType variationType, Long maxAgeMillis) {
        return this.cacheRepository.getVariation(placementId, locales, variationType, maxAgeMillis);
    }

    public static /* synthetic */ Variation getEntityFromCache$default(BasePlacementFetcher basePlacementFetcher, String str, Set set, VariationType variationType, Long l, int i, Object obj) {
        if ((i & 8) != 0) {
            l = null;
        }
        return basePlacementFetcher.getEntityFromCache(str, (Set<String>) set, variationType, l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Variation> getLocalFallbackEntities(String placementId) {
        FallbackVariations paywallVariationsFallback = this.cacheRepository.getPaywallVariationsFallback(placementId);
        if (paywallVariationsFallback != null) {
            return paywallVariationsFallback.getData();
        }
        return null;
    }

    private final Variation getPaywallByVariationId(String placementId, String locale, String variationId, VariationType variationType) {
        String str;
        String str2;
        String str3;
        VariationType variationType2;
        ProfileDto profile = this.cacheRepository.getProfile();
        if (profile == null) {
            profile = this.cloudRepository.getProfile().getData();
        }
        String segmentId = profile.getSegmentId();
        try {
            str = placementId;
            str2 = locale;
            str3 = variationId;
            variationType2 = variationType;
            try {
                return this.cloudRepository.getVariationById(str, str2, segmentId, str3, variationType2).getData();
            } catch (Throwable th) {
                th = th;
                Response.Error error = th;
                if (!(error instanceof Response.Error)) {
                    throw error;
                }
                Response.Error error2 = error;
                if (error2.getBackendError() == null) {
                    throw error;
                }
                if (!error2.getBackendError().containsErrorCode(BackendError.INCORRECT_SEGMENT_HASH_ERROR)) {
                    throw error;
                }
                ProfileDto profile2 = this.cacheRepository.getProfile();
                if ((profile2 == null || AbstractC10379bz0.m10859k(segmentId, profile2.getSegmentId())) && AbstractC10379bz0.m10859k(segmentId, this.cloudRepository.getProfile().getData().getSegmentId())) {
                    throw error;
                }
                return getPaywallByVariationId(str, str2, str3, variationType2);
            }
        } catch (Throwable th2) {
            th = th2;
            str = placementId;
            str2 = locale;
            str3 = variationId;
            variationType2 = variationType;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC13999y90 getPaywallFromCache(String placementId, String locale, VariationType variationType, Long maxAgeMillis) {
        return new C6556fK(new BasePlacementFetcher$getPaywallFromCache$1(this, placementId, locale, variationType, maxAgeMillis, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC13999y90 getPaywallFromCloud(String placementId, String locale, int loadTimeout, String placementRequestId, VariationType variationType) {
        PlacementSource.Regular regular = new PlacementSource.Regular(placementRequestId);
        InterfaceC13999y90 runWhenAuthDataSynced$default = AuthInteractor.runWhenAuthDataSynced$default(this.authInteractor, 0L, new BasePlacementFetcher$getPaywallFromCloud$baseFlow$1(this, placementId, locale, variationType), new BasePlacementFetcher$getPaywallFromCloud$baseFlow$2(this, placementId, locale, regular, variationType, null), 1, null);
        int i = AbstractC10794ea0.f44237a;
        InterfaceC13999y90 o90 = new O90(runWhenAuthDataSynced$default, 2);
        if (loadTimeout != Integer.MAX_VALUE) {
            o90 = UtilsKt.timeout(o90, loadTimeout + AppLovinErrorCodes.INCENTIVIZED_SERVER_TIMEOUT);
        }
        return C90.m1054F(UtilsKt.recoverOnReachabilityError(o90, new BasePlacementFetcher$getPaywallFromCloud$1(this, regular, placementId, locale, variationType)), new BasePlacementFetcher$getPaywallFromCloud$2(this, placementId, locale, variationType, null));
    }

    private final InterfaceC13999y90 getPaywallInternal(AdaptyPlacementFetchPolicy fetchPolicy, InterfaceC13254te0 fetchFromCloud, InterfaceC13254te0 fetchFromCache) {
        return fetchPolicy instanceof AdaptyPlacementFetchPolicy.ReloadRevalidatingCacheData ? (InterfaceC13999y90) fetchFromCloud.invoke() : C90.m1054F((InterfaceC13999y90) fetchFromCache.invoke(), new BasePlacementFetcher$getPaywallInternal$1(fetchFromCloud, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Variation getPaywallOrVariationsFallbackFromCloud(String placementId, String locale, VariationType variationType) {
        Variations data = this.cloudRepository.getVariationsFallback(placementId, locale, variationType).getData();
        Variation extractSingleVariation = extractSingleVariation(data.getData(), this.cacheRepository.getProfileId(), placementId, locale, PlacementSource.Fallback.Remote.INSTANCE, variationType);
        saveEntityToCache(placementId, extractSingleVariation);
        return extractSingleVariation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Variation getPaywallOrVariationsFromCloud(String placementId, String locale, PlacementSource.Regular placementSource, VariationType variationType) {
        Map<String, String> placementWithVariationMap;
        CrossPlacementInfo crossPlacementInfo = this.cacheRepository.getCrossPlacementInfo();
        String str = (crossPlacementInfo == null || (placementWithVariationMap = crossPlacementInfo.getPlacementWithVariationMap()) == null) ? null : placementWithVariationMap.get(placementId);
        if (str != null) {
            this.checkpointHolder.getAndUpdate(placementSource.getPlacementRequestId(), new CheckPoint.VariationAssigned(str));
            Variation paywallByVariationId = getPaywallByVariationId(placementId, locale, str, variationType);
            saveEntityToCache(placementId, paywallByVariationId);
            sendVariationAssignedEvent(paywallByVariationId, variationType);
            return paywallByVariationId;
        }
        ProfileDto profile = this.cacheRepository.getProfile();
        if (profile == null) {
            profile = this.cloudRepository.getProfile().getData();
        }
        String segmentId = profile.getSegmentId();
        try {
            Response<Variations> variations = this.cloudRepository.getVariations(placementId, locale, segmentId, variationType);
            Variations component1 = variations.component1();
            Request.CurrentDataWhenSent currentDataWhenSent = variations.getRequest().getCurrentDataWhenSent();
            if (!AbstractC10379bz0.m10859k(currentDataWhenSent != null ? currentDataWhenSent.getProfileId() : null, this.cacheRepository.getProfileId())) {
                throw new AdaptyError(null, "Profile was changed!", AdaptyErrorCode.PROFILE_WAS_CHANGED, 1, null);
            }
            Variation entityFromCache$default = getEntityFromCache$default(this, placementId, locale, variationType, (Long) null, 8, (Object) null);
            if (entityFromCache$default != null && component1.getSnapshotAt() < entityFromCache$default.getSnapshotAt()) {
                return entityFromCache$default;
            }
            Variation extractSingleVariation = extractSingleVariation(component1.getData(), profile.getProfileId(), placementId, locale, placementSource, variationType);
            saveEntityToCache(placementId, extractSingleVariation);
            return extractSingleVariation;
        } catch (Throwable th) {
            if (!(th instanceof Response.Error)) {
                throw th;
            }
            Response.Error error = th;
            if (error.getBackendError() == null) {
                throw th;
            }
            if (!error.getBackendError().containsErrorCode(BackendError.INCORRECT_SEGMENT_HASH_ERROR)) {
                throw th;
            }
            ProfileDto profile2 = this.cacheRepository.getProfile();
            if ((profile2 == null || AbstractC10379bz0.m10859k(segmentId, profile2.getSegmentId())) && AbstractC10379bz0.m10859k(segmentId, this.cloudRepository.getProfile().getData().getSegmentId())) {
                throw th;
            }
            return getPaywallOrVariationsFromCloud(placementId, locale, placementSource, variationType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC13999y90 getPaywallUntargetedFromCloud(String id, String locale, VariationType variationType) {
        return handleFetchPaywallError(UtilsKt.retryIfNecessary$default(C90.m1068T(this.lifecycleManager.onActivateAllowed(), new BasePlacementFetcher$getPaywallUntargetedFromCloud$1(this, id, locale, variationType, null)), 3L, null, 2, null), id, locale, PlacementSource.Untargeted.INSTANCE, variationType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Variation getRemoteFallbackEntityByVariationId(String placementId, String locale, String variationId, VariationType variationType) {
        return this.cloudRepository.getVariationByIdFallback(placementId, locale, variationId, variationType).getData();
    }

    private final InterfaceC13999y90 handleFetchPaywallError(InterfaceC13999y90 interfaceC13999y90, String str, String str2, PlacementSource placementSource, VariationType variationType) {
        return new J90(interfaceC13999y90, new BasePlacementFetcher$handleFetchPaywallError$1(this, str, str2, variationType, placementSource, null));
    }

    private final Variation pickVariation(Collection<? extends Variation> variations, String profileId) {
        return this.variationPicker.pick(variations, profileId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Variation, PlacementSource> pickVariationWithSourceFromDeviceOrNull(String placementId, String locale, VariationType variationType, PlacementSource.Regular placementSource) {
        List<Variation> localFallbackEntities;
        Object obj;
        Object m34972o;
        Object m34972o2;
        Object m34972o3;
        Variation entityFromCache$default = getEntityFromCache$default(this, placementId, AbstractC7626li.m32280R0(new String[]{locale, UtilsKt.DEFAULT_PLACEMENT_LOCALE}), variationType, (Long) null, 8, (Object) null);
        if (entityFromCache$default == null) {
            List<Variation> localFallbackEntities2 = getLocalFallbackEntities(placementId);
            if (localFallbackEntities2 != null) {
                try {
                    m34972o3 = extractSingleVariation(localFallbackEntities2, this.cacheRepository.getProfileId(), placementId, locale, placementSource, variationType);
                } catch (Throwable th) {
                    m34972o3 = AbstractC13426uh0.m34972o(th);
                }
                if (m34972o3 instanceof C11411iI1) {
                    m34972o3 = null;
                }
                Variation variation = (Variation) m34972o3;
                if (variation != null) {
                    return new Pair<>(variation, PlacementSource.Fallback.Local.INSTANCE);
                }
            }
            return null;
        }
        CheckPoint checkPoint = this.checkpointHolder.get(placementSource.getPlacementRequestId());
        CheckPoint.VariationAssigned variationAssigned = checkPoint instanceof CheckPoint.VariationAssigned ? (CheckPoint.VariationAssigned) checkPoint : null;
        String variationId = variationAssigned != null ? variationAssigned.getVariationId() : null;
        boolean equals = variationId != null ? variationId.equals(entityFromCache$default.getVariationId()) : true;
        boolean z = entityFromCache$default.getSnapshotAt() >= UtilsKt.orDefault$default(this.cacheRepository.getFallbackPaywallsSnapshotAt(), 0L, 1, null);
        if ((!equals || !z) && (localFallbackEntities = getLocalFallbackEntities(placementId)) != null) {
            if (variationId == null) {
                try {
                    m34972o2 = extractSingleVariation(localFallbackEntities, this.cacheRepository.getProfileId(), placementId, locale, placementSource, variationType);
                } catch (Throwable th2) {
                    m34972o2 = AbstractC13426uh0.m34972o(th2);
                }
                Variation variation2 = (Variation) (m34972o2 instanceof C11411iI1 ? null : m34972o2);
                return variation2 == null ? new Pair<>(entityFromCache$default, PlacementSource.Cache.INSTANCE) : new Pair<>(variation2, PlacementSource.Fallback.Local.INSTANCE);
            }
            Iterator<T> it = localFallbackEntities.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC10379bz0.m10859k(((Variation) obj).getVariationId(), variationId)) {
                    break;
                }
            }
            Variation variation3 = (Variation) obj;
            if (variation3 != null) {
                return new Pair<>(variation3, PlacementSource.Fallback.Local.INSTANCE);
            }
            try {
                m34972o = extractSingleVariation(localFallbackEntities, this.cacheRepository.getProfileId(), placementId, locale, placementSource, variationType);
            } catch (Throwable th3) {
                m34972o = AbstractC13426uh0.m34972o(th3);
            }
            Variation variation4 = (Variation) (m34972o instanceof C11411iI1 ? null : m34972o);
            if (variation4 != null && AbstractC10379bz0.m10859k(variation4.getVariationId(), variationId)) {
                return new Pair<>(variation4, PlacementSource.Fallback.Local.INSTANCE);
            }
            return new Pair<>(entityFromCache$default, PlacementSource.Cache.INSTANCE);
        }
        return new Pair<>(entityFromCache$default, PlacementSource.Cache.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveEntityToCache(String placementId, Variation entity) {
        this.cacheRepository.saveVariation(placementId, entity);
    }

    private final void sendVariationAssignedEvent(Variation paywall, VariationType variationType) {
        String str;
        String viewConfigurationId;
        AnalyticsTracker analyticsTracker = this.analyticsTracker;
        int i = WhenMappings.$EnumSwitchMapping$0[variationType.ordinal()];
        if (i == 1) {
            str = "onboarding_variation_assigned";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "flow_variation_assigned";
        }
        String str2 = str;
        LinkedHashMap m29439l0 = AbstractC10949fW0.m29439l0(new Pair("placement_audience_version_id", paywall.getPlacement().getPlacementAudienceVersionId()), new Pair("variation_id", paywall.getVariationId()));
        FlowDto flowDto = paywall instanceof FlowDto ? (FlowDto) paywall : null;
        if (flowDto != null && (viewConfigurationId = flowDto.getViewConfigurationId()) != null) {
            m29439l0.put("flow_version_id", viewConfigurationId);
        }
        AnalyticsTracker.DefaultImpls.trackEvent$default(analyticsTracker, str2, m29439l0, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object syncPurchasesIfNeeded(p000.InterfaceC8489yF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.adapty.internal.domain.BasePlacementFetcher$syncPurchasesIfNeeded$1
            if (r0 == 0) goto L13
            r0 = r5
            com.adapty.internal.domain.BasePlacementFetcher$syncPurchasesIfNeeded$1 r0 = (com.adapty.internal.domain.BasePlacementFetcher$syncPurchasesIfNeeded$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.domain.BasePlacementFetcher$syncPurchasesIfNeeded$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$syncPurchasesIfNeeded$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            com.adapty.internal.domain.PurchasesInteractor r5 = r4.purchasesInteractor
            r0.label = r3
            java.lang.Object r5 = r5.syncPurchasesIfNeeded(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            y90 r5 = (p000.InterfaceC13999y90) r5
            com.adapty.internal.domain.BasePlacementFetcher$syncPurchasesIfNeeded$$inlined$map$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$syncPurchasesIfNeeded$$inlined$map$1
            r0.<init>()
            com.adapty.internal.domain.BasePlacementFetcher$syncPurchasesIfNeeded$3 r5 = new com.adapty.internal.domain.BasePlacementFetcher$syncPurchasesIfNeeded$3
            r1 = 0
            r5.<init>(r1)
            J90 r1 = new J90
            r1.<init>(r0, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.BasePlacementFetcher.syncPurchasesIfNeeded(yF):java.lang.Object");
    }

    public final InterfaceC13999y90 fetchFlow(String id, AdaptyPlacementFetchPolicy fetchPolicy, int loadTimeout) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        VariationType variationType = VariationType.Flow;
        final InterfaceC13999y90 paywallInternal = getPaywallInternal(fetchPolicy, new BasePlacementFetcher$fetchFlow$1(this, id, loadTimeout, variationType), new BasePlacementFetcher$fetchFlow$2(fetchPolicy, this, id, variationType));
        final InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "com/adapty/internal/domain/BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1$2", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$1$2", m28806f = "BasePlacementFetcher.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$1$2$1, reason: invalid class name */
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
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, p000.InterfaceC8489yF r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.adapty.internal.domain.C2125xc1641456.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$1$2$1 r0 = (com.adapty.internal.domain.C2125xc1641456.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$1$2$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r8)
                        goto L48
                    L27:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r8)
                        A90 r8 = r6.$this_unsafeFlow
                        com.adapty.internal.data.models.Variation r7 = (com.adapty.internal.data.models.Variation) r7
                        boolean r2 = r7 instanceof com.adapty.internal.data.models.FlowDto
                        if (r2 != 0) goto L3b
                        r7 = 0
                    L3b:
                        com.adapty.internal.data.models.FlowDto r7 = (com.adapty.internal.data.models.FlowDto) r7
                        if (r7 == 0) goto L4b
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r7, r0)
                        if (r7 != r1) goto L48
                        return r1
                    L48:
                        Ti2 r7 = p000.Ti2.f14964a
                        return r7
                    L4b:
                        com.adapty.errors.AdaptyErrorCode r3 = com.adapty.errors.AdaptyErrorCode.DECODING_FAILED
                        com.adapty.errors.AdaptyError r0 = new com.adapty.errors.AdaptyError
                        r1 = 0
                        java.lang.String r2 = "current variation is not a flow"
                        r4 = 1
                        r5 = 0
                        r0.<init>(r1, r2, r3, r4, r5)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2125xc1641456.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$2

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "com/adapty/internal/domain/BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1$2", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$2$2", m28806f = "BasePlacementFetcher.kt", m28807l = {Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90) {
                    this.$this_unsafeFlow = a90;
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
                        boolean r0 = r6 instanceof com.adapty.internal.domain.C2126xc1641457.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$2$2$1 r0 = (com.adapty.internal.domain.C2126xc1641457.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$2$2$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$2$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L41
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        boolean r2 = r5 instanceof com.adapty.internal.data.models.FlowDto
                        if (r2 == 0) goto L41
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L41
                        return r1
                    L41:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2126xc1641457.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final InterfaceC13999y90 fetchFlowUntargeted(String id, AdaptyPlacementFetchPolicy fetchPolicy) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        VariationType variationType = VariationType.Flow;
        final InterfaceC13999y90 paywallInternal = getPaywallInternal(fetchPolicy, new BasePlacementFetcher$fetchFlowUntargeted$1(this, id, variationType), new BasePlacementFetcher$fetchFlowUntargeted$2(fetchPolicy, this, id, variationType));
        final InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "com/adapty/internal/domain/BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1$2", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$1$2", m28806f = "BasePlacementFetcher.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$1$2$1, reason: invalid class name */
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
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, p000.InterfaceC8489yF r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.adapty.internal.domain.C2127x72eace3f.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$1$2$1 r0 = (com.adapty.internal.domain.C2127x72eace3f.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$1$2$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r8)
                        goto L48
                    L27:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r8)
                        A90 r8 = r6.$this_unsafeFlow
                        com.adapty.internal.data.models.Variation r7 = (com.adapty.internal.data.models.Variation) r7
                        boolean r2 = r7 instanceof com.adapty.internal.data.models.FlowDto
                        if (r2 != 0) goto L3b
                        r7 = 0
                    L3b:
                        com.adapty.internal.data.models.FlowDto r7 = (com.adapty.internal.data.models.FlowDto) r7
                        if (r7 == 0) goto L4b
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r7, r0)
                        if (r7 != r1) goto L48
                        return r1
                    L48:
                        Ti2 r7 = p000.Ti2.f14964a
                        return r7
                    L4b:
                        com.adapty.errors.AdaptyErrorCode r3 = com.adapty.errors.AdaptyErrorCode.DECODING_FAILED
                        com.adapty.errors.AdaptyError r0 = new com.adapty.errors.AdaptyError
                        r1 = 0
                        java.lang.String r2 = "current variation is not a flow"
                        r4 = 1
                        r5 = 0
                        r0.<init>(r1, r2, r3, r4, r5)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2127x72eace3f.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$2

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "com/adapty/internal/domain/BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1$2", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$2$2", m28806f = "BasePlacementFetcher.kt", m28807l = {Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90) {
                    this.$this_unsafeFlow = a90;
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
                        boolean r0 = r6 instanceof com.adapty.internal.domain.C2128x72eace40.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$2$2$1 r0 = (com.adapty.internal.domain.C2128x72eace40.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$2$2$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$2$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L41
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        boolean r2 = r5 instanceof com.adapty.internal.data.models.FlowDto
                        if (r2 == 0) goto L41
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L41
                        return r1
                    L41:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2128x72eace40.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final InterfaceC13999y90 fetchOnboarding(String id, String locale, AdaptyPlacementFetchPolicy fetchPolicy, int loadTimeout) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        VariationType variationType = VariationType.Onboarding;
        final InterfaceC13999y90 paywallInternal = getPaywallInternal(fetchPolicy, new BasePlacementFetcher$fetchOnboarding$1(this, id, locale, loadTimeout, variationType), new BasePlacementFetcher$fetchOnboarding$2(fetchPolicy, this, id, locale, variationType));
        final InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "com/adapty/internal/domain/BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1$2", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$1$2", m28806f = "BasePlacementFetcher.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$1$2$1, reason: invalid class name */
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
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, p000.InterfaceC8489yF r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.adapty.internal.domain.C2129x2f969d83.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$1$2$1 r0 = (com.adapty.internal.domain.C2129x2f969d83.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$1$2$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r8)
                        goto L48
                    L27:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r8)
                        A90 r8 = r6.$this_unsafeFlow
                        com.adapty.internal.data.models.Variation r7 = (com.adapty.internal.data.models.Variation) r7
                        boolean r2 = r7 instanceof com.adapty.internal.data.models.Onboarding
                        if (r2 != 0) goto L3b
                        r7 = 0
                    L3b:
                        com.adapty.internal.data.models.Onboarding r7 = (com.adapty.internal.data.models.Onboarding) r7
                        if (r7 == 0) goto L4b
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r7, r0)
                        if (r7 != r1) goto L48
                        return r1
                    L48:
                        Ti2 r7 = p000.Ti2.f14964a
                        return r7
                    L4b:
                        com.adapty.errors.AdaptyErrorCode r3 = com.adapty.errors.AdaptyErrorCode.DECODING_FAILED
                        com.adapty.errors.AdaptyError r0 = new com.adapty.errors.AdaptyError
                        r1 = 0
                        java.lang.String r2 = "current variation is not an onboarding"
                        r4 = 1
                        r5 = 0
                        r0.<init>(r1, r2, r3, r4, r5)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2129x2f969d83.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$2

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "com/adapty/internal/domain/BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1$2", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$2$2", m28806f = "BasePlacementFetcher.kt", m28807l = {Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90) {
                    this.$this_unsafeFlow = a90;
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
                        boolean r0 = r6 instanceof com.adapty.internal.domain.C2130x2f969d84.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$2$2$1 r0 = (com.adapty.internal.domain.C2130x2f969d84.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$2$2$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$2$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L41
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        boolean r2 = r5 instanceof com.adapty.internal.data.models.Onboarding
                        if (r2 == 0) goto L41
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L41
                        return r1
                    L41:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2130x2f969d84.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final InterfaceC13999y90 fetchOnboardingUntargeted(String id, String locale, AdaptyPlacementFetchPolicy fetchPolicy) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        VariationType variationType = VariationType.Onboarding;
        final InterfaceC13999y90 paywallInternal = getPaywallInternal(fetchPolicy, new BasePlacementFetcher$fetchOnboardingUntargeted$1(this, id, locale, variationType), new BasePlacementFetcher$fetchOnboardingUntargeted$2(fetchPolicy, this, id, locale, variationType));
        final InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "com/adapty/internal/domain/BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1$2", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$1$2", m28806f = "BasePlacementFetcher.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$1$2$1, reason: invalid class name */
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
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, p000.InterfaceC8489yF r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.adapty.internal.domain.C2131xda79832c.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$1$2$1 r0 = (com.adapty.internal.domain.C2131xda79832c.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$1$2$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r8)
                        goto L48
                    L27:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r8)
                        A90 r8 = r6.$this_unsafeFlow
                        com.adapty.internal.data.models.Variation r7 = (com.adapty.internal.data.models.Variation) r7
                        boolean r2 = r7 instanceof com.adapty.internal.data.models.Onboarding
                        if (r2 != 0) goto L3b
                        r7 = 0
                    L3b:
                        com.adapty.internal.data.models.Onboarding r7 = (com.adapty.internal.data.models.Onboarding) r7
                        if (r7 == 0) goto L4b
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r7, r0)
                        if (r7 != r1) goto L48
                        return r1
                    L48:
                        Ti2 r7 = p000.Ti2.f14964a
                        return r7
                    L4b:
                        com.adapty.errors.AdaptyErrorCode r3 = com.adapty.errors.AdaptyErrorCode.DECODING_FAILED
                        com.adapty.errors.AdaptyError r0 = new com.adapty.errors.AdaptyError
                        r1 = 0
                        java.lang.String r2 = "current variation is not an onboarding"
                        r4 = 1
                        r5 = 0
                        r0.<init>(r1, r2, r3, r4, r5)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2131xda79832c.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$2

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "com/adapty/internal/domain/BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1$2", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$2$2", m28806f = "BasePlacementFetcher.kt", m28807l = {Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90) {
                    this.$this_unsafeFlow = a90;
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
                        boolean r0 = r6 instanceof com.adapty.internal.domain.C2132xda79832d.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$2$2$1 r0 = (com.adapty.internal.domain.C2132xda79832d.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$2$2$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$2$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L41
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        boolean r2 = r5 instanceof com.adapty.internal.data.models.Onboarding
                        if (r2 == 0) goto L41
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L41
                        return r1
                    L41:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2132xda79832d.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    private final Variation getEntityFromCache(String placementId, String locale, VariationType variationType, Long maxAgeMillis) {
        return getEntityFromCache(placementId, AbstractC13019s81.m34095f0(locale), variationType, maxAgeMillis);
    }

    public static /* synthetic */ Variation getEntityFromCache$default(BasePlacementFetcher basePlacementFetcher, String str, String str2, VariationType variationType, Long l, int i, Object obj) {
        if ((i & 8) != 0) {
            l = null;
        }
        return basePlacementFetcher.getEntityFromCache(str, str2, variationType, l);
    }
}
