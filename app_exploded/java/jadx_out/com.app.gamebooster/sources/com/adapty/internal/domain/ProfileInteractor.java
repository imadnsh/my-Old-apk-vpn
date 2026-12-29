package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.utils.AttributionHelper;
import com.adapty.internal.utils.CustomAttributeValidator;
import com.adapty.internal.utils.IPv4Retriever;
import com.adapty.internal.utils.OfflineProfileManager;
import com.adapty.internal.utils.ProfileMapper;
import com.adapty.models.AdaptyIntegrationIdentifier;
import com.adapty.models.AdaptyProfileParameters;
import com.adapty.utils.ImmutableMap;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.C6556fK;
import p000.C6742iA;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.J90;
import p000.O90;
import p000.S31;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001:\u0001IBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00192\b\b\u0002\u0010%\u001a\u00020$¢\u0006\u0004\b'\u0010(J'\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010*\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010%\u001a\u00020$¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020&0\u0019¢\u0006\u0004\b-\u0010.J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b/\u0010.J/\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00162\u0006\u00101\u001a\u00020\u0017¢\u0006\u0004\b \u00102J#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00103\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u0017¢\u0006\u0004\b \u00104J!\u00108\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u00107\u001a\b\u0012\u0004\u0012\u00020605¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b;\u0010<J\u0013\u0010=\u001a\b\u0012\u0004\u0012\u00020&0\u0019¢\u0006\u0004\b=\u0010.J\u001f\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120>0\u0019¢\u0006\u0004\b?\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010CR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010DR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010ER\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010FR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010GR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010H¨\u0006J"}, m32050d2 = {"Lcom/adapty/internal/domain/ProfileInteractor;", "", "Lcom/adapty/internal/domain/AuthInteractor;", "authInteractor", "Lcom/adapty/internal/data/cloud/CloudRepository;", "cloudRepository", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/utils/ProfileMapper;", "profileMapper", "Lcom/adapty/internal/utils/AttributionHelper;", "attributionHelper", "Lcom/adapty/internal/utils/CustomAttributeValidator;", "customAttributeValidator", "Lcom/adapty/internal/utils/IPv4Retriever;", "iPv4Retriever", "Lcom/adapty/internal/utils/OfflineProfileManager;", "offlineProfileManager", "", "allowLocalPAL", "<init>", "(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/ProfileMapper;Lcom/adapty/internal/utils/AttributionHelper;Lcom/adapty/internal/utils/CustomAttributeValidator;Lcom/adapty/internal/utils/IPv4Retriever;Lcom/adapty/internal/utils/OfflineProfileManager;Z)V", "", "", "attrs", "Ly90;", "LTi2;", "validateCustomAttributes", "(Ljava/util/Map;)Ly90;", "Lkotlin/Function0;", "Lcom/adapty/internal/data/models/AttributionData;", "attributionData", "updateAttribution", "(Lte0;)Ly90;", "sendIpWhenReceived", "()V", "", "maxAttemptCount", "Lcom/adapty/models/AdaptyProfile;", "getProfile", "(J)Ly90;", "Lcom/adapty/models/AdaptyProfileParameters;", "params", "updateProfile", "(Lcom/adapty/models/AdaptyProfileParameters;J)Ly90;", "getProfileOnStart", "()Ly90;", "syncMetaOnStart", "attribution", "source", "(Ljava/util/Map;Ljava/lang/String;)Ly90;", "attributionJson", "(Ljava/lang/String;Ljava/lang/String;)Ly90;", "", "Lcom/adapty/models/AdaptyIntegrationIdentifier;", "identifiers", "setIntegrationIdentifiers", "(Ljava/util/List;)Ly90;", "replacementProfileId", "syncCrossPlacementInfo", "(Ljava/lang/String;)Ly90;", "subscribeOnProfileChanges", "Lkotlin/Pair;", "subscribeOnEventsForStartRequests", "Lcom/adapty/internal/domain/AuthInteractor;", "Lcom/adapty/internal/data/cloud/CloudRepository;", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/utils/ProfileMapper;", "Lcom/adapty/internal/utils/AttributionHelper;", "Lcom/adapty/internal/utils/CustomAttributeValidator;", "Lcom/adapty/internal/utils/IPv4Retriever;", "Lcom/adapty/internal/utils/OfflineProfileManager;", "Z", "NothingToUpdateException", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ProfileInteractor {
    private final boolean allowLocalPAL;
    private final AttributionHelper attributionHelper;
    private final AuthInteractor authInteractor;
    private final CacheRepository cacheRepository;
    private final CloudRepository cloudRepository;
    private final CustomAttributeValidator customAttributeValidator;
    private final IPv4Retriever iPv4Retriever;
    private final OfflineProfileManager offlineProfileManager;
    private final ProfileMapper profileMapper;

    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/adapty/internal/domain/ProfileInteractor$NothingToUpdateException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class NothingToUpdateException extends Exception {
    }

    public ProfileInteractor(AuthInteractor authInteractor, CloudRepository cloudRepository, CacheRepository cacheRepository, ProfileMapper profileMapper, AttributionHelper attributionHelper, CustomAttributeValidator customAttributeValidator, IPv4Retriever iPv4Retriever, OfflineProfileManager offlineProfileManager, boolean z) {
        AbstractC10379bz0.m10865q(authInteractor, "authInteractor");
        AbstractC10379bz0.m10865q(cloudRepository, "cloudRepository");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(profileMapper, "profileMapper");
        AbstractC10379bz0.m10865q(attributionHelper, "attributionHelper");
        AbstractC10379bz0.m10865q(customAttributeValidator, "customAttributeValidator");
        AbstractC10379bz0.m10865q(iPv4Retriever, "iPv4Retriever");
        AbstractC10379bz0.m10865q(offlineProfileManager, "offlineProfileManager");
        this.authInteractor = authInteractor;
        this.cloudRepository = cloudRepository;
        this.cacheRepository = cacheRepository;
        this.profileMapper = profileMapper;
        this.attributionHelper = attributionHelper;
        this.customAttributeValidator = customAttributeValidator;
        this.iPv4Retriever = iPv4Retriever;
        this.offlineProfileManager = offlineProfileManager;
        this.allowLocalPAL = z;
    }

    public static /* synthetic */ InterfaceC13999y90 getProfile$default(ProfileInteractor profileInteractor, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 3;
        }
        return profileInteractor.getProfile(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendIpWhenReceived() {
        this.iPv4Retriever.setOnValueReceived(new ProfileInteractor$sendIpWhenReceived$1(this));
    }

    public static /* synthetic */ InterfaceC13999y90 syncCrossPlacementInfo$default(ProfileInteractor profileInteractor, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return profileInteractor.syncCrossPlacementInfo(str);
    }

    public static /* synthetic */ InterfaceC13999y90 updateProfile$default(ProfileInteractor profileInteractor, AdaptyProfileParameters adaptyProfileParameters, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 3;
        }
        return profileInteractor.updateProfile(adaptyProfileParameters, j);
    }

    private final InterfaceC13999y90 validateCustomAttributes(Map<String, ? extends Object> attrs) {
        return new C6556fK(new ProfileInteractor$validateCustomAttributes$1(attrs, this, null));
    }

    public final InterfaceC13999y90 getProfile(long maxAttemptCount) {
        final InterfaceC13999y90 runWhenAuthDataSynced$default = AuthInteractor.runWhenAuthDataSynced$default(this.authInteractor, maxAttemptCount, null, new ProfileInteractor$getProfile$baseProfileFlow$1(this, null), 2, null);
        final J90 j90 = new J90(new InterfaceC13999y90() { // from class: com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$1$2 */
            public static final class C21472<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ ProfileInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$1$2", m28806f = "ProfileInteractor.kt", m28807l = {225, 223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C21472.this.emit(null, this);
                    }
                }

                public C21472(A90 a90, ProfileInteractor profileInteractor) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = profileInteractor;
                }

                /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
                
                    if (r9.emit(r10, r0) != r1) goto L27;
                 */
                /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r9, p000.InterfaceC8489yF r10) {
                    /*
                        r8 = this;
                        boolean r0 = r10 instanceof com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$1.C21472.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r10
                        com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$1.C21472.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$1$2$1
                        r0.<init>(r10)
                    L18:
                        java.lang.Object r10 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 0
                        r4 = 2
                        r5 = 1
                        if (r2 == 0) goto L3b
                        if (r2 == r5) goto L33
                        if (r2 != r4) goto L2b
                        p000.AbstractC13426uh0.m34954S(r10)
                        goto L77
                    L2b:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r10)
                        throw r9
                    L33:
                        java.lang.Object r9 = r0.L$0
                        A90 r9 = (p000.A90) r9
                        p000.AbstractC13426uh0.m34954S(r10)
                        goto L6c
                    L3b:
                        p000.AbstractC13426uh0.m34954S(r10)
                        A90 r10 = r8.$this_unsafeFlow
                        com.adapty.internal.data.cloud.Response r9 = (com.adapty.internal.data.cloud.Response) r9
                        java.lang.Object r2 = r9.component1()
                        com.adapty.internal.data.models.ProfileDto r2 = (com.adapty.internal.data.models.ProfileDto) r2
                        com.adapty.internal.data.cloud.Request r9 = r9.getRequest()
                        com.adapty.internal.domain.ProfileInteractor r6 = r8.this$0
                        com.adapty.internal.data.cache.CacheRepository r6 = com.adapty.internal.domain.ProfileInteractor.access$getCacheRepository$p(r6)
                        com.adapty.internal.data.cloud.Request$CurrentDataWhenSent r9 = r9.getCurrentDataWhenSent()
                        if (r9 == 0) goto L5d
                        java.lang.String r9 = r9.getProfileId()
                        goto L5e
                    L5d:
                        r9 = r3
                    L5e:
                        r0.L$0 = r10
                        r0.label = r5
                        java.lang.Object r9 = r6.updateOnProfileReceived(r2, r9, r0)
                        if (r9 != r1) goto L69
                        goto L76
                    L69:
                        r7 = r10
                        r10 = r9
                        r9 = r7
                    L6c:
                        r0.L$0 = r3
                        r0.label = r4
                        java.lang.Object r9 = r9.emit(r10, r0)
                        if (r9 != r1) goto L77
                    L76:
                        return r1
                    L77:
                        Ti2 r9 = p000.Ti2.f14964a
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$1.C21472.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21472(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        }, new ProfileInteractor$getProfile$baseProfileFlow$3(this, null));
        return this.allowLocalPAL ? new C6742iA(this.offlineProfileManager.getLocalPAL(), j90, new ProfileInteractor$getProfile$1(this, null)) : new InterfaceC13999y90() { // from class: com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$2

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$2$2 */
            public static final class C21482<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ ProfileInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$2$2", m28806f = "ProfileInteractor.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$2$2$1, reason: invalid class name */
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
                        return C21482.this.emit(null, this);
                    }
                }

                public C21482(A90 a90, ProfileInteractor profileInteractor) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = profileInteractor;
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
                        boolean r0 = r6 instanceof com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$2.C21482.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$2$2$1 r0 = (com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$2.C21482.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$2$2$1 r0 = new com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$2$2$1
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
                        com.adapty.internal.data.models.ProfileDto r5 = (com.adapty.internal.data.models.ProfileDto) r5
                        com.adapty.internal.domain.ProfileInteractor r2 = r4.this$0
                        com.adapty.internal.utils.ProfileMapper r2 = com.adapty.internal.domain.ProfileInteractor.access$getProfileMapper$p(r2)
                        com.adapty.models.AdaptyProfile r5 = r2.map(r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L49
                        return r1
                    L49:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.ProfileInteractor$getProfile$$inlined$map$2.C21482.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21482(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final InterfaceC13999y90 getProfileOnStart() {
        return getProfile(-1L);
    }

    public final InterfaceC13999y90 setIntegrationIdentifiers(List<AdaptyIntegrationIdentifier> identifiers) {
        AbstractC10379bz0.m10865q(identifiers, "identifiers");
        return AuthInteractor.runWhenAuthDataSynced$default(this.authInteractor, 0L, null, new ProfileInteractor$setIntegrationIdentifiers$1(this, identifiers, null), 3, null);
    }

    public final InterfaceC13999y90 subscribeOnEventsForStartRequests() {
        final C6742iA c6742iA = new C6742iA(new Pair(null, null), new J90(C90.m1108u(this.cacheRepository.getCurrentProfile()), new ProfileInteractor$subscribeOnEventsForStartRequests$1(this, null)), new ProfileInteractor$subscribeOnEventsForStartRequests$2(null));
        final InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$map$1$2", m28806f = "ProfileInteractor.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$map$1$2$1, reason: invalid class name */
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

                /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r9, p000.InterfaceC8489yF r10) {
                    /*
                        r8 = this;
                        boolean r0 = r10 instanceof com.adapty.internal.domain.C2151x62354793.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r10
                        com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.C2151x62354793.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$map$1$2$1
                        r0.<init>(r10)
                    L18:
                        java.lang.Object r10 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L30
                        if (r2 != r3) goto L28
                        p000.AbstractC13426uh0.m34954S(r10)
                        goto L8d
                    L28:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r10)
                        throw r9
                    L30:
                        p000.AbstractC13426uh0.m34954S(r10)
                        A90 r10 = r8.$this_unsafeFlow
                        kotlin.Pair r9 = (kotlin.Pair) r9
                        java.lang.Object r2 = r9.f51157a
                        com.adapty.internal.data.models.ProfileDto r2 = (com.adapty.internal.data.models.ProfileDto) r2
                        java.lang.Object r9 = r9.f51158b
                        com.adapty.internal.data.models.ProfileDto r9 = (com.adapty.internal.data.models.ProfileDto) r9
                        r4 = 0
                        if (r2 == 0) goto L47
                        java.lang.String r5 = r2.getProfileId()
                        goto L48
                    L47:
                        r5 = r4
                    L48:
                        java.lang.String r6 = ""
                        if (r5 != 0) goto L4d
                        r5 = r6
                    L4d:
                        if (r9 == 0) goto L54
                        java.lang.String r7 = r9.getProfileId()
                        goto L55
                    L54:
                        r7 = r4
                    L55:
                        if (r7 != 0) goto L58
                        r7 = r6
                    L58:
                        boolean r5 = r5.equals(r7)
                        r5 = r5 ^ r3
                        if (r2 == 0) goto L64
                        java.lang.String r2 = r2.getCustomerUserId()
                        goto L65
                    L64:
                        r2 = r4
                    L65:
                        if (r2 != 0) goto L68
                        r2 = r6
                    L68:
                        if (r9 == 0) goto L6e
                        java.lang.String r4 = r9.getCustomerUserId()
                    L6e:
                        if (r4 != 0) goto L71
                        goto L72
                    L71:
                        r6 = r4
                    L72:
                        boolean r9 = r2.equals(r6)
                        r9 = r9 ^ r3
                        java.lang.Boolean r2 = java.lang.Boolean.valueOf(r5)
                        java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
                        kotlin.Pair r4 = new kotlin.Pair
                        r4.<init>(r2, r9)
                        r0.label = r3
                        java.lang.Object r9 = r10.emit(r4, r0)
                        if (r9 != r1) goto L8d
                        return r1
                    L8d:
                        Ti2 r9 = p000.Ti2.f14964a
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2151x62354793.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$filter$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$filter$1$2", m28806f = "ProfileInteractor.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$filter$1$2$1, reason: invalid class name */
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
                public final java.lang.Object emit(java.lang.Object r6, p000.InterfaceC8489yF r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.adapty.internal.domain.C2150x63eb151b.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$filter$1$2$1 r0 = (com.adapty.internal.domain.C2150x63eb151b.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$filter$1$2$1 r0 = new com.adapty.internal.domain.ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$filter$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r7)
                        goto L54
                    L27:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r7)
                        A90 r7 = r5.$this_unsafeFlow
                        r2 = r6
                        kotlin.Pair r2 = (kotlin.Pair) r2
                        java.lang.Object r4 = r2.f51157a
                        java.lang.Boolean r4 = (java.lang.Boolean) r4
                        boolean r4 = r4.booleanValue()
                        java.lang.Object r2 = r2.f51158b
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                        boolean r2 = r2.booleanValue()
                        if (r4 != 0) goto L4b
                        if (r2 == 0) goto L54
                    L4b:
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L54
                        return r1
                    L54:
                        Ti2 r6 = p000.Ti2.f14964a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2150x63eb151b.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final InterfaceC13999y90 subscribeOnProfileChanges() {
        InterfaceC13999y90 interfaceC13999y90;
        if (this.allowLocalPAL) {
            interfaceC13999y90 = new C6742iA(this.offlineProfileManager.getLocalPAL(), this.cacheRepository.getCurrentProfile(), new ProfileInteractor$subscribeOnProfileChanges$1(this, null));
        } else {
            final S31 currentProfile = this.cacheRepository.getCurrentProfile();
            interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.adapty.internal.domain.ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                /* renamed from: com.adapty.internal.domain.ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1$2 */
                public static final class C21522<T> implements A90 {
                    final /* synthetic */ A90 $this_unsafeFlow;
                    final /* synthetic */ ProfileInteractor this$0;

                    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1$2", m28806f = "ProfileInteractor.kt", m28807l = {223}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.adapty.internal.domain.ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1$2$1, reason: invalid class name */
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
                            return C21522.this.emit(null, this);
                        }
                    }

                    public C21522(A90 a90, ProfileInteractor profileInteractor) {
                        this.$this_unsafeFlow = a90;
                        this.this$0 = profileInteractor;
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
                            boolean r0 = r6 instanceof com.adapty.internal.domain.ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1.C21522.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.adapty.internal.domain.ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1.C21522.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.adapty.internal.domain.ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1$2$1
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
                            com.adapty.internal.data.models.ProfileDto r5 = (com.adapty.internal.data.models.ProfileDto) r5
                            com.adapty.internal.domain.ProfileInteractor r2 = r4.this$0
                            com.adapty.internal.utils.ProfileMapper r2 = com.adapty.internal.domain.ProfileInteractor.access$getProfileMapper$p(r2)
                            com.adapty.models.AdaptyProfile r5 = r2.map(r5)
                            r0.label = r3
                            java.lang.Object r5 = r6.emit(r5, r0)
                            if (r5 != r1) goto L49
                            return r1
                        L49:
                            Ti2 r5 = p000.Ti2.f14964a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1.C21522.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new C21522(a90, this), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            };
        }
        return C90.m1108u(interfaceC13999y90);
    }

    public final InterfaceC13999y90 syncCrossPlacementInfo(String replacementProfileId) {
        final InterfaceC13999y90 runWhenAuthDataSynced$default = AuthInteractor.runWhenAuthDataSynced$default(this.authInteractor, 0L, null, new ProfileInteractor$syncCrossPlacementInfo$1(this, replacementProfileId, null), 3, null);
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1$2 */
            public static final class C21532<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ ProfileInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1$2", m28806f = "ProfileInteractor.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C21532.this.emit(null, this);
                    }
                }

                public C21532(A90 a90, ProfileInteractor profileInteractor) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = profileInteractor;
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, p000.InterfaceC8489yF r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.adapty.internal.domain.ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1.C21532.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.adapty.internal.domain.ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1.C21532.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        Ti2 r3 = p000.Ti2.f14964a
                        r4 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r4) goto L29
                        p000.AbstractC13426uh0.m34954S(r7)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        p000.AbstractC13426uh0.m34954S(r7)
                        A90 r7 = r5.$this_unsafeFlow
                        com.adapty.internal.data.models.CrossPlacementInfo r6 = (com.adapty.internal.data.models.CrossPlacementInfo) r6
                        com.adapty.internal.domain.ProfileInteractor r2 = r5.this$0
                        com.adapty.internal.data.cache.CacheRepository r2 = com.adapty.internal.domain.ProfileInteractor.access$getCacheRepository$p(r2)
                        r2.saveCrossPlacementInfo(r6)
                        r0.label = r4
                        java.lang.Object r6 = r7.emit(r3, r0)
                        if (r6 != r1) goto L4a
                        return r1
                    L4a:
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1.C21532.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21532(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final InterfaceC13999y90 syncMetaOnStart() {
        return updateProfile(null, -1L);
    }

    public final InterfaceC13999y90 updateAttribution(Map<String, ? extends Object> attribution, String source) {
        AbstractC10379bz0.m10865q(attribution, "attribution");
        AbstractC10379bz0.m10865q(source, "source");
        return updateAttribution(new ProfileInteractor$updateAttribution$1(this, attribution, source));
    }

    public final InterfaceC13999y90 updateProfile(AdaptyProfileParameters params, long maxAttemptCount) {
        Boolean analyticsDisabled;
        ImmutableMap<String, Object> customAttributes;
        O90 m1054F = C90.m1054F(C90.m1054F(validateCustomAttributes((params == null || (customAttributes = params.getCustomAttributes()) == null) ? null : customAttributes.getMap()), new ProfileInteractor$updateProfile$1(this, null)), new ProfileInteractor$updateProfile$2(this, maxAttemptCount, params, null));
        if (params != null && (analyticsDisabled = params.getAnalyticsDisabled()) != null) {
            this.cacheRepository.saveExternalAnalyticsEnabled(!analyticsDisabled.booleanValue());
        }
        return m1054F;
    }

    public final InterfaceC13999y90 updateAttribution(String attributionJson, String source) {
        AbstractC10379bz0.m10865q(attributionJson, "attributionJson");
        AbstractC10379bz0.m10865q(source, "source");
        return updateAttribution(new ProfileInteractor$updateAttribution$2(this, attributionJson, source));
    }

    private final InterfaceC13999y90 updateAttribution(InterfaceC13254te0 attributionData) {
        final InterfaceC13999y90 runWhenAuthDataSynced$default = AuthInteractor.runWhenAuthDataSynced$default(this.authInteractor, 0L, null, new ProfileInteractor$updateAttribution$3(this, attributionData, null), 3, null);
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.ProfileInteractor$updateAttribution$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.ProfileInteractor$updateAttribution$$inlined$map$1$2 */
            public static final class C21542<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ ProfileInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$updateAttribution$$inlined$map$1$2", m28806f = "ProfileInteractor.kt", m28807l = {225, 223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.ProfileInteractor$updateAttribution$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C21542.this.emit(null, this);
                    }
                }

                public C21542(A90 a90, ProfileInteractor profileInteractor) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = profileInteractor;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0077 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0076 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r9, p000.InterfaceC8489yF r10) {
                    /*
                        r8 = this;
                        boolean r0 = r10 instanceof com.adapty.internal.domain.ProfileInteractor$updateAttribution$$inlined$map$1.C21542.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r10
                        com.adapty.internal.domain.ProfileInteractor$updateAttribution$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.ProfileInteractor$updateAttribution$$inlined$map$1.C21542.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.ProfileInteractor$updateAttribution$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.ProfileInteractor$updateAttribution$$inlined$map$1$2$1
                        r0.<init>(r10)
                    L18:
                        java.lang.Object r10 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        Ti2 r3 = p000.Ti2.f14964a
                        r4 = 0
                        r5 = 2
                        r6 = 1
                        if (r2 == 0) goto L3d
                        if (r2 == r6) goto L35
                        if (r2 != r5) goto L2d
                        p000.AbstractC13426uh0.m34954S(r10)
                        goto L77
                    L2d:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r10)
                        throw r9
                    L35:
                        java.lang.Object r9 = r0.L$0
                        A90 r9 = (p000.A90) r9
                        p000.AbstractC13426uh0.m34954S(r10)
                        goto L6c
                    L3d:
                        p000.AbstractC13426uh0.m34954S(r10)
                        A90 r10 = r8.$this_unsafeFlow
                        com.adapty.internal.data.cloud.Response r9 = (com.adapty.internal.data.cloud.Response) r9
                        java.lang.Object r2 = r9.component1()
                        com.adapty.internal.data.models.ProfileDto r2 = (com.adapty.internal.data.models.ProfileDto) r2
                        com.adapty.internal.data.cloud.Request r9 = r9.getRequest()
                        com.adapty.internal.domain.ProfileInteractor r7 = r8.this$0
                        com.adapty.internal.data.cache.CacheRepository r7 = com.adapty.internal.domain.ProfileInteractor.access$getCacheRepository$p(r7)
                        com.adapty.internal.data.cloud.Request$CurrentDataWhenSent r9 = r9.getCurrentDataWhenSent()
                        if (r9 == 0) goto L5f
                        java.lang.String r9 = r9.getProfileId()
                        goto L60
                    L5f:
                        r9 = r4
                    L60:
                        r0.L$0 = r10
                        r0.label = r6
                        java.lang.Object r9 = r7.updateOnProfileReceived(r2, r9, r0)
                        if (r9 != r1) goto L6b
                        goto L76
                    L6b:
                        r9 = r10
                    L6c:
                        r0.L$0 = r4
                        r0.label = r5
                        java.lang.Object r9 = r9.emit(r3, r0)
                        if (r9 != r1) goto L77
                    L76:
                        return r1
                    L77:
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.ProfileInteractor$updateAttribution$$inlined$map$1.C21542.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21542(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }
}
