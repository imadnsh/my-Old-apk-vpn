package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.domain.models.IdentityParams;
import com.adapty.internal.utils.AdIdRetriever;
import com.adapty.internal.utils.AppSetIdRetriever;
import com.adapty.internal.utils.HashingHelper;
import com.adapty.internal.utils.InstallationMetaCreator;
import com.adapty.internal.utils.LifecycleManager;
import com.adapty.internal.utils.Logger;
import com.adapty.internal.utils.ProfileStateChange;
import com.adapty.internal.utils.ProfileStateChangeChecker;
import com.adapty.internal.utils.StoreCountryRetriever;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10938fQ1;
import p000.AbstractC8323vk;
import p000.C10775eQ1;
import p000.C90;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.J90;
import p000.W90;

@Metadata(m32049d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001a¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b'\u0010(J\u001b\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00162\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b,\u0010-J!\u00100\u001a\u00020!2\b\u0010.\u001a\u0004\u0018\u00010\u001a2\b\u0010/\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b0\u00101JX\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\b\u0000\u001022\b\b\u0002\u00104\u001a\u0002032\u0012\b\u0002\u00106\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u0001052\u001c\u00109\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000008\u0012\u0006\u0012\u0004\u0018\u00010\u000107ø\u0001\u0000¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010AR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010BR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010CR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006H"}, m32050d2 = {"Lcom/adapty/internal/domain/AuthInteractor;", "", "Lcom/adapty/internal/data/cloud/CloudRepository;", "cloudRepository", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/utils/LifecycleManager;", "lifecycleManager", "Lcom/adapty/internal/utils/InstallationMetaCreator;", "installationMetaCreator", "Lcom/adapty/internal/utils/AdIdRetriever;", "adIdRetriever", "Lcom/adapty/internal/utils/AppSetIdRetriever;", "appSetIdRetriever", "Lcom/adapty/internal/utils/StoreCountryRetriever;", "storeCountryRetriever", "Lcom/adapty/internal/utils/HashingHelper;", "hashingHelper", "Lcom/adapty/internal/utils/ProfileStateChangeChecker;", "profileStateChangeChecker", "<init>", "(Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/utils/InstallationMetaCreator;Lcom/adapty/internal/utils/AdIdRetriever;Lcom/adapty/internal/utils/AppSetIdRetriever;Lcom/adapty/internal/utils/StoreCountryRetriever;Lcom/adapty/internal/utils/HashingHelper;Lcom/adapty/internal/utils/ProfileStateChangeChecker;)V", "Ly90;", "Lcom/adapty/internal/domain/models/ProfileRequestResult;", "createProfileIfNeeded", "(LyF;)Ljava/lang/Object;", "", "newProfileId", "Lcom/adapty/internal/data/models/CrossPlacementInfo;", "syncCrossPlacementInfoOnProfileChange", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "activateOrIdentify", "()Ly90;", "LTi2;", "clearDataOnLogout", "()V", "appKey", "handleAppKey", "(Ljava/lang/String;)V", "getCustomerUserId", "()Ljava/lang/String;", "", "isCreatingProfile", "Lcom/adapty/internal/data/models/InstallationMeta;", "createInstallationMeta", "(Z)Ly90;", "newCustomerUserId", "newObfuscatedAccountId", "prepareAuthDataToSync", "(Ljava/lang/String;Ljava/lang/String;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "maxAttemptCount", "Lkotlin/Function0;", "switchIfProfileCreationFailed", "Lkotlin/Function1;", "LyF;", "call", "runWhenAuthDataSynced", "(JLte0;Lkotlin/jvm/functions/Function1;)Ly90;", "Lcom/adapty/internal/data/cloud/CloudRepository;", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/utils/LifecycleManager;", "Lcom/adapty/internal/utils/InstallationMetaCreator;", "Lcom/adapty/internal/utils/AdIdRetriever;", "Lcom/adapty/internal/utils/AppSetIdRetriever;", "Lcom/adapty/internal/utils/StoreCountryRetriever;", "Lcom/adapty/internal/utils/HashingHelper;", "Lcom/adapty/internal/utils/ProfileStateChangeChecker;", "LaQ1;", "authSemaphore", "LaQ1;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AuthInteractor {
    private final AdIdRetriever adIdRetriever;
    private final AppSetIdRetriever appSetIdRetriever;
    private final InterfaceC10122aQ1 authSemaphore;
    private final CacheRepository cacheRepository;
    private final CloudRepository cloudRepository;
    private final HashingHelper hashingHelper;
    private final InstallationMetaCreator installationMetaCreator;
    private final LifecycleManager lifecycleManager;
    private final ProfileStateChangeChecker profileStateChangeChecker;
    private final StoreCountryRetriever storeCountryRetriever;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProfileStateChange.values().length];
            try {
                iArr[ProfileStateChange.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProfileStateChange.IDENTIFIED_TO_ANOTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProfileStateChange.IDENTIFIED_TO_SELF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProfileStateChange.OUTDATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AuthInteractor(CloudRepository cloudRepository, CacheRepository cacheRepository, LifecycleManager lifecycleManager, InstallationMetaCreator installationMetaCreator, AdIdRetriever adIdRetriever, AppSetIdRetriever appSetIdRetriever, StoreCountryRetriever storeCountryRetriever, HashingHelper hashingHelper, ProfileStateChangeChecker profileStateChangeChecker) {
        AbstractC10379bz0.m10865q(cloudRepository, "cloudRepository");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(lifecycleManager, "lifecycleManager");
        AbstractC10379bz0.m10865q(installationMetaCreator, "installationMetaCreator");
        AbstractC10379bz0.m10865q(adIdRetriever, "adIdRetriever");
        AbstractC10379bz0.m10865q(appSetIdRetriever, "appSetIdRetriever");
        AbstractC10379bz0.m10865q(storeCountryRetriever, "storeCountryRetriever");
        AbstractC10379bz0.m10865q(hashingHelper, "hashingHelper");
        AbstractC10379bz0.m10865q(profileStateChangeChecker, "profileStateChangeChecker");
        this.cloudRepository = cloudRepository;
        this.cacheRepository = cacheRepository;
        this.lifecycleManager = lifecycleManager;
        this.installationMetaCreator = installationMetaCreator;
        this.adIdRetriever = adIdRetriever;
        this.appSetIdRetriever = appSetIdRetriever;
        this.storeCountryRetriever = storeCountryRetriever;
        this.hashingHelper = hashingHelper;
        this.profileStateChangeChecker = profileStateChangeChecker;
        int i = AbstractC10938fQ1.f44965a;
        this.authSemaphore = new C10775eQ1(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createProfileIfNeeded(p000.InterfaceC8489yF r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.adapty.internal.domain.AuthInteractor$createProfileIfNeeded$1
            if (r0 == 0) goto L13
            r0 = r6
            com.adapty.internal.domain.AuthInteractor$createProfileIfNeeded$1 r0 = (com.adapty.internal.domain.AuthInteractor$createProfileIfNeeded$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.domain.AuthInteractor$createProfileIfNeeded$1 r0 = new com.adapty.internal.domain.AuthInteractor$createProfileIfNeeded$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.L$0
            com.adapty.internal.domain.AuthInteractor r0 = (com.adapty.internal.domain.AuthInteractor) r0
            p000.AbstractC13426uh0.m34954S(r6)
            goto L67
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            p000.AbstractC13426uh0.m34954S(r6)
            com.adapty.internal.data.cache.CacheRepository r6 = r5.cacheRepository
            kotlin.Pair r6 = r6.getUnsyncedAuthData()
            java.lang.Object r2 = r6.f51157a
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r6 = r6.f51158b
            com.adapty.internal.domain.models.IdentityParams r6 = (com.adapty.internal.domain.models.IdentityParams) r6
            if (r2 == 0) goto L4c
            int r2 = r2.length()
            if (r2 != 0) goto L57
        L4c:
            if (r6 != 0) goto L57
            com.adapty.internal.domain.models.ProfileRequestResult$ProfileIdSame r6 = com.adapty.internal.domain.models.ProfileRequestResult.ProfileIdSame.INSTANCE
            fK r0 = new fK
            r1 = 1
            r0.<init>(r6, r1)
            return r0
        L57:
            aQ1 r6 = r5.authSemaphore
            r0.L$0 = r5
            r0.label = r3
            dQ1 r6 = (p000.C10612dQ1) r6
            java.lang.Object r6 = r6.m28819a(r0)
            if (r6 != r1) goto L66
            return r1
        L66:
            r0 = r5
        L67:
            com.adapty.internal.data.cache.CacheRepository r6 = r0.cacheRepository
            kotlin.Pair r6 = r6.getUnsyncedAuthData()
            java.lang.Object r1 = r6.f51157a
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r6 = r6.f51158b
            com.adapty.internal.domain.models.IdentityParams r6 = (com.adapty.internal.domain.models.IdentityParams) r6
            if (r1 == 0) goto L7d
            int r1 = r1.length()
            if (r1 != 0) goto L8f
        L7d:
            if (r6 != 0) goto L8f
            aQ1 r6 = r0.authSemaphore
            dQ1 r6 = (p000.C10612dQ1) r6
            r6.m28821c()
            com.adapty.internal.domain.models.ProfileRequestResult$ProfileIdSame r6 = com.adapty.internal.domain.models.ProfileRequestResult.ProfileIdSame.INSTANCE
            fK r0 = new fK
            r1 = 1
            r0.<init>(r6, r1)
            return r0
        L8f:
            y90 r1 = r0.createInstallationMeta(r3)
            com.adapty.internal.domain.AuthInteractor$createProfileIfNeeded$$inlined$map$1 r2 = new com.adapty.internal.domain.AuthInteractor$createProfileIfNeeded$$inlined$map$1
            r2.<init>()
            com.adapty.internal.domain.AuthInteractor$createProfileIfNeeded$4 r6 = new com.adapty.internal.domain.AuthInteractor$createProfileIfNeeded$4
            r1 = 0
            r6.<init>(r0, r1)
            W90 r3 = new W90
            r4 = 2
            r3.<init>(r2, r6, r4)
            com.adapty.internal.domain.AuthInteractor$createProfileIfNeeded$5 r6 = new com.adapty.internal.domain.AuthInteractor$createProfileIfNeeded$5
            r6.<init>(r0, r1)
            J90 r0 = new J90
            r0.<init>(r3, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.AuthInteractor.createProfileIfNeeded(yF):java.lang.Object");
    }

    public static /* synthetic */ InterfaceC13999y90 runWhenAuthDataSynced$default(AuthInteractor authInteractor, long j, InterfaceC13254te0 interfaceC13254te0, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 3;
        }
        if ((i & 2) != 0) {
            interfaceC13254te0 = null;
        }
        return authInteractor.runWhenAuthDataSynced(j, interfaceC13254te0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object syncCrossPlacementInfoOnProfileChange(java.lang.String r7, p000.InterfaceC8489yF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.adapty.internal.domain.AuthInteractor$syncCrossPlacementInfoOnProfileChange$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.internal.domain.AuthInteractor$syncCrossPlacementInfoOnProfileChange$1 r0 = (com.adapty.internal.domain.AuthInteractor$syncCrossPlacementInfoOnProfileChange$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.domain.AuthInteractor$syncCrossPlacementInfoOnProfileChange$1 r0 = new com.adapty.internal.domain.AuthInteractor$syncCrossPlacementInfoOnProfileChange$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r8)
            return r8
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.adapty.internal.domain.AuthInteractor r2 = (com.adapty.internal.domain.AuthInteractor) r2
            p000.AbstractC13426uh0.m34954S(r8)
            goto L5c
        L3e:
            p000.AbstractC13426uh0.m34954S(r8)
            com.adapty.internal.data.cloud.CloudRepository r8 = r6.cloudRepository     // Catch: java.lang.Throwable -> L4c
            com.adapty.internal.data.cloud.Response r8 = r8.getCrossPlacementInfo(r7)     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r7 = r8.getData()     // Catch: java.lang.Throwable -> L4c
            return r7
        L4c:
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            r4 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r8 = p000.FB1.m2152Y(r4, r0)
            if (r8 != r1) goto L5b
            goto L69
        L5b:
            r2 = r6
        L5c:
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r7 = r2.syncCrossPlacementInfoOnProfileChange(r7, r0)
            if (r7 != r1) goto L6a
        L69:
            return r1
        L6a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.AuthInteractor.syncCrossPlacementInfoOnProfileChange(java.lang.String, yF):java.lang.Object");
    }

    public final InterfaceC13999y90 activateOrIdentify() {
        return UtilsKt.retryIfNecessary$default(C90.m1054F(this.lifecycleManager.onActivateAllowed(), new AuthInteractor$activateOrIdentify$1(this, null)), 3L, null, 2, null);
    }

    public final void clearDataOnLogout() {
        this.cacheRepository.clearOnLogout();
    }

    public final InterfaceC13999y90 createInstallationMeta(boolean isCreatingProfile) {
        return new W90(new InterfaceC13999y90[]{this.adIdRetriever.getAdIdIfAvailable(), this.storeCountryRetriever.getStoreCountryIfAvailable(!isCreatingProfile), this.appSetIdRetriever.getAppSetIdIfAvailable()}, new AuthInteractor$createInstallationMeta$1(this, null));
    }

    public final String getCustomerUserId() {
        return this.cacheRepository.getCustomerUserId();
    }

    public final void handleAppKey(String appKey) {
        AbstractC10379bz0.m10865q(appKey, "appKey");
        String sha256 = this.hashingHelper.sha256(appKey);
        String appKey2 = this.cacheRepository.getAppKey();
        if (AbstractC10379bz0.m10859k(sha256, appKey2)) {
            return;
        }
        if (appKey2 != null && appKey2.length() != 0 && !AbstractC10379bz0.m10859k(sha256, this.hashingHelper.sha256(appKey2))) {
            this.cacheRepository.clearOnAppKeyChanged();
        }
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC8323vk.m35202m("changing apiKeyHash = ", sha256), logger.getLogExecutor());
        }
        this.cacheRepository.saveAppKey(sha256);
    }

    public final void prepareAuthDataToSync(String newCustomerUserId, String newObfuscatedAccountId) {
        this.cacheRepository.prepareProfileIdToSync();
        this.cacheRepository.prepareIdentityParamsToSync(IdentityParams.INSTANCE.from(newCustomerUserId, newObfuscatedAccountId));
    }

    public final <T> InterfaceC13999y90 runWhenAuthDataSynced(long maxAttemptCount, InterfaceC13254te0 switchIfProfileCreationFailed, Function1 call) {
        AbstractC10379bz0.m10865q(call, "call");
        return UtilsKt.retryIfNecessary$default(C90.m1068T(new J90(C90.m1054F(this.lifecycleManager.onActivateAllowed(), new AuthInteractor$runWhenAuthDataSynced$1(this, null)), new AuthInteractor$runWhenAuthDataSynced$2(switchIfProfileCreationFailed, null)), new AuthInteractor$runWhenAuthDataSynced$3(switchIfProfileCreationFailed, call, null)), maxAttemptCount, null, 2, null);
    }
}
