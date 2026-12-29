package com.adapty.internal.utils;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.StoreManager;
import com.adapty.internal.data.models.ProductPALMappings;
import com.adapty.internal.data.models.ProfileDto;
import com.adapty.internal.data.models.requests.ValidateReceiptRequest;
import com.adapty.internal.domain.models.IdentityParams;
import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.C6556fK;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.J90;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/utils/OfflineProfileManager;", "", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/data/cloud/StoreManager;", "storeManager", "<init>", "(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/StoreManager;)V", "Ly90;", "Lcom/adapty/internal/data/models/ProductPALMappings$ItemExtended;", "getLocalPAL", "()Ly90;", "Lcom/adapty/internal/data/models/ProfileDto;", "constructProfile", "()Lcom/adapty/internal/data/models/ProfileDto;", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/data/cloud/StoreManager;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OfflineProfileManager {
    private final CacheRepository cacheRepository;
    private final StoreManager storeManager;

    public OfflineProfileManager(CacheRepository cacheRepository, StoreManager storeManager) {
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(storeManager, "storeManager");
        this.cacheRepository = cacheRepository;
        this.storeManager = storeManager;
    }

    public final ProfileDto constructProfile() {
        Pair<String, IdentityParams> unsyncedAuthData = this.cacheRepository.getUnsyncedAuthData();
        String str = (String) unsyncedAuthData.f51157a;
        IdentityParams identityParams = (IdentityParams) unsyncedAuthData.f51158b;
        if (str == null) {
            str = this.cacheRepository.getProfileId();
        }
        return new ProfileDto(str, identityParams != null ? identityParams.getCustomerUserId() : null, "", Boolean.FALSE, Long.valueOf(System.currentTimeMillis()), null, null, null, null, null);
    }

    public final InterfaceC13999y90 getLocalPAL() {
        final Map<String, ValidateReceiptRequest> unsyncedValidateData = this.cacheRepository.getUnsyncedValidateData();
        if (unsyncedValidateData != null) {
            if (unsyncedValidateData.isEmpty()) {
                unsyncedValidateData = null;
            }
            if (unsyncedValidateData != null) {
                final ProductPALMappings productPALMappings = this.cacheRepository.getProductPALMappings();
                if (productPALMappings != null) {
                    if (productPALMappings.getItems().isEmpty()) {
                        productPALMappings = null;
                    }
                    if (productPALMappings != null) {
                        final J90 j90 = new J90(this.storeManager.queryActivePurchases(3L), new OfflineProfileManager$getLocalPAL$1(null));
                        return new InterfaceC13999y90() { // from class: com.adapty.internal.utils.OfflineProfileManager$getLocalPAL$$inlined$map$1

                            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                            /* renamed from: com.adapty.internal.utils.OfflineProfileManager$getLocalPAL$$inlined$map$1$2 */
                            public static final class C21892<T> implements A90 {
                                final /* synthetic */ ProductPALMappings $productPalMappings$inlined;
                                final /* synthetic */ A90 $this_unsafeFlow;
                                final /* synthetic */ Map $unsyncedValidateData$inlined;

                                @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.OfflineProfileManager$getLocalPAL$$inlined$map$1$2", m28806f = "OfflineProfileManager.kt", m28807l = {223}, m28808m = "emit")
                                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                                /* renamed from: com.adapty.internal.utils.OfflineProfileManager$getLocalPAL$$inlined$map$1$2$1, reason: invalid class name */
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
                                        return C21892.this.emit(null, this);
                                    }
                                }

                                public C21892(A90 a90, Map map, ProductPALMappings productPALMappings) {
                                    this.$this_unsafeFlow = a90;
                                    this.$unsyncedValidateData$inlined = map;
                                    this.$productPalMappings$inlined = productPALMappings;
                                }

                                /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
                                /* JADX WARN: Removed duplicated region for block: B:21:0x0120 A[RETURN] */
                                /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
                                @Override // p000.A90
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final java.lang.Object emit(java.lang.Object r24, p000.InterfaceC8489yF r25) {
                                    /*
                                        Method dump skipped, instructions count: 292
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.OfflineProfileManager$getLocalPAL$$inlined$map$1.C21892.emit(java.lang.Object, yF):java.lang.Object");
                                }
                            }

                            @Override // p000.InterfaceC13999y90
                            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                                Object collect = InterfaceC13999y90.this.collect(new C21892(a90, unsyncedValidateData, productPALMappings), interfaceC8489yF);
                                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                            }
                        };
                    }
                }
                Logger logger = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.WARN;
                if (logger.canLog(adaptyLogLevel.value)) {
                    AbstractC0804Lz.m4603t(adaptyLogLevel, "Cannot retrieve local access level: no product-to-access-level mappings available", logger.getLogExecutor());
                }
                return new C6556fK(null, 1);
            }
        }
        Logger logger2 = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel2 = AdaptyLogLevel.INFO;
        if (logger2.canLog(adaptyLogLevel2.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel2, "Cannot retrieve local access level: no unsynced validate data available", logger2.getLogExecutor());
        }
        return new C6556fK(null, 1);
    }
}
