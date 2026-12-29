package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.data.cloud.ReferrerManager;
import com.adapty.internal.data.models.InstallData;
import com.adapty.internal.utils.AdIdRetriever;
import com.adapty.internal.utils.AppSetIdRetriever;
import com.adapty.internal.utils.InstallRegistrationResponseDataMapper;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.internal.utils.UtilsKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Calendar;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.AbstractC10938fQ1;
import p000.C10612dQ1;
import p000.C10775eQ1;
import p000.C6556fK;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.J90;
import p000.O90;
import p000.Ti2;
import p000.W90;

@Metadata(m32049d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001.BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u001dJ\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u0016¢\u0006\u0004\b\"\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, m32050d2 = {"Lcom/adapty/internal/domain/UserAcquisitionInteractor;", "", "Lcom/adapty/internal/domain/AuthInteractor;", "authInteractor", "Lcom/adapty/internal/data/cloud/ReferrerManager;", "referrerManager", "Lcom/adapty/internal/utils/AdIdRetriever;", "adIdRetriever", "Lcom/adapty/internal/utils/AppSetIdRetriever;", "appSetIdRetriever", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "metaInfoRetriever", "Lcom/adapty/internal/data/cloud/CloudRepository;", "cloudRepository", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;", "installationStatusMapper", "<init>", "(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/data/cloud/ReferrerManager;Lcom/adapty/internal/utils/AdIdRetriever;Lcom/adapty/internal/utils/AppSetIdRetriever;Lcom/adapty/internal/utils/MetaInfoRetriever;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;)V", "Lcom/adapty/internal/data/models/InstallData;", "installData", "Ly90;", "LTi2;", "registerInstall", "(Lcom/adapty/internal/data/models/InstallData;)Ly90;", "handleFirstLaunch", "()V", "handleNewSession", "()Ly90;", "Lcom/adapty/models/AdaptyInstallationStatus;", "getCurrentInstallationStatus", "Lcom/adapty/utils/AdaptyResult;", "Lcom/adapty/models/AdaptyInstallationDetails;", "subscribeOnInstallRegistration", "Lcom/adapty/internal/domain/AuthInteractor;", "Lcom/adapty/internal/data/cloud/ReferrerManager;", "Lcom/adapty/internal/utils/AdIdRetriever;", "Lcom/adapty/internal/utils/AppSetIdRetriever;", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "Lcom/adapty/internal/data/cloud/CloudRepository;", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;", "LaQ1;", "registerInstallSemaphore", "LaQ1;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UserAcquisitionInteractor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long REGISTER_INSTALL_MAX_RETRIES = 10;
    private final AdIdRetriever adIdRetriever;
    private final AppSetIdRetriever appSetIdRetriever;
    private final AuthInteractor authInteractor;
    private final CacheRepository cacheRepository;
    private final CloudRepository cloudRepository;
    private final InstallRegistrationResponseDataMapper installationStatusMapper;
    private final MetaInfoRetriever metaInfoRetriever;
    private final ReferrerManager referrerManager;
    private final InterfaceC10122aQ1 registerInstallSemaphore;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/domain/UserAcquisitionInteractor$Companion;", "", "()V", "REGISTER_INSTALL_MAX_RETRIES", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public UserAcquisitionInteractor(AuthInteractor authInteractor, ReferrerManager referrerManager, AdIdRetriever adIdRetriever, AppSetIdRetriever appSetIdRetriever, MetaInfoRetriever metaInfoRetriever, CloudRepository cloudRepository, CacheRepository cacheRepository, InstallRegistrationResponseDataMapper installRegistrationResponseDataMapper) {
        AbstractC10379bz0.m10865q(authInteractor, "authInteractor");
        AbstractC10379bz0.m10865q(referrerManager, "referrerManager");
        AbstractC10379bz0.m10865q(adIdRetriever, "adIdRetriever");
        AbstractC10379bz0.m10865q(appSetIdRetriever, "appSetIdRetriever");
        AbstractC10379bz0.m10865q(metaInfoRetriever, "metaInfoRetriever");
        AbstractC10379bz0.m10865q(cloudRepository, "cloudRepository");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(installRegistrationResponseDataMapper, "installationStatusMapper");
        this.authInteractor = authInteractor;
        this.referrerManager = referrerManager;
        this.adIdRetriever = adIdRetriever;
        this.appSetIdRetriever = appSetIdRetriever;
        this.metaInfoRetriever = metaInfoRetriever;
        this.cloudRepository = cloudRepository;
        this.cacheRepository = cacheRepository;
        this.installationStatusMapper = installRegistrationResponseDataMapper;
        int i = AbstractC10938fQ1.f44965a;
        this.registerInstallSemaphore = new C10775eQ1(1);
    }

    public final InterfaceC13999y90 getCurrentInstallationStatus() {
        return AuthInteractor.runWhenAuthDataSynced$default(this.authInteractor, 0L, null, new UserAcquisitionInteractor$getCurrentInstallationStatus$1(this, null), 3, null);
    }

    public final void handleFirstLaunch() {
        if (this.metaInfoRetriever.isJustInstalled()) {
            this.cacheRepository.saveInstallData(new InstallData(Calendar.getInstance().getTimeInMillis()));
        }
    }

    public final InterfaceC13999y90 handleNewSession() {
        return C90.m1054F(new C6556fK(new UserAcquisitionInteractor$handleNewSession$1(this, null)), new UserAcquisitionInteractor$handleNewSession$2(this, null));
    }

    public final InterfaceC13999y90 registerInstall() {
        return registerInstall(this.cacheRepository.getInstallData());
    }

    public final InterfaceC13999y90 subscribeOnInstallRegistration() {
        final InterfaceC13999y90 subscribeOnInstallRegistration = this.cacheRepository.subscribeOnInstallRegistration();
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.UserAcquisitionInteractor$subscribeOnInstallRegistration$$inlined$mapNotNull$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.UserAcquisitionInteractor$subscribeOnInstallRegistration$$inlined$mapNotNull$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ UserAcquisitionInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.UserAcquisitionInteractor$subscribeOnInstallRegistration$$inlined$mapNotNull$1$2", m28806f = "UserAcquisitionInteractor.kt", m28807l = {226}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.UserAcquisitionInteractor$subscribeOnInstallRegistration$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(A90 a90, UserAcquisitionInteractor userAcquisitionInteractor) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = userAcquisitionInteractor;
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
                        boolean r0 = r8 instanceof com.adapty.internal.domain.C2175xca82dcf8.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.adapty.internal.domain.UserAcquisitionInteractor$subscribeOnInstallRegistration$$inlined$mapNotNull$1$2$1 r0 = (com.adapty.internal.domain.C2175xca82dcf8.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.UserAcquisitionInteractor$subscribeOnInstallRegistration$$inlined$mapNotNull$1$2$1 r0 = new com.adapty.internal.domain.UserAcquisitionInteractor$subscribeOnInstallRegistration$$inlined$mapNotNull$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r8)
                        goto L5b
                    L27:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r8)
                        A90 r8 = r6.$this_unsafeFlow
                        com.adapty.utils.AdaptyResult r7 = (com.adapty.utils.AdaptyResult) r7
                        com.adapty.internal.domain.UserAcquisitionInteractor r2 = r6.this$0
                        com.adapty.internal.data.cache.CacheRepository r2 = com.adapty.internal.domain.UserAcquisitionInteractor.access$getCacheRepository$p(r2)
                        com.adapty.internal.data.models.InstallData r2 = r2.getInstallData()
                        if (r2 != 0) goto L44
                        r7 = 0
                        goto L4f
                    L44:
                        com.adapty.internal.domain.UserAcquisitionInteractor$subscribeOnInstallRegistration$1$1 r4 = new com.adapty.internal.domain.UserAcquisitionInteractor$subscribeOnInstallRegistration$1$1
                        com.adapty.internal.domain.UserAcquisitionInteractor r5 = r6.this$0
                        r4.<init>(r5, r2)
                        com.adapty.utils.AdaptyResult r7 = r7.map(r4)
                    L4f:
                        if (r7 != 0) goto L52
                        goto L5b
                    L52:
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r7, r0)
                        if (r7 != r1) goto L5b
                        return r1
                    L5b:
                        Ti2 r7 = p000.Ti2.f14964a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2175xca82dcf8.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC13999y90 registerInstall(InstallData installData) {
        int i;
        int i2 = 1;
        Ti2 ti2 = Ti2.f14964a;
        if (installData == null || this.cacheRepository.getInstallRegistrationResponseData() != null) {
            return new C6556fK(ti2, i2);
        }
        C10612dQ1 c10612dQ1 = (C10612dQ1) this.registerInstallSemaphore;
        int i3 = c10612dQ1.f43367a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C10612dQ1.f43366g;
        while (true) {
            int i4 = atomicIntegerFieldUpdater.get(c10612dQ1);
            if (i4 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(c10612dQ1);
                    if (i > i3) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(c10612dQ1, i, i3));
            } else {
                if (i4 <= 0) {
                    return new C6556fK(ti2, i2);
                }
                if (atomicIntegerFieldUpdater.compareAndSet(c10612dQ1, i4, i4 - 1)) {
                    if (this.cacheRepository.getInstallRegistrationResponseData() != null) {
                        UtilsKt.releaseQuietly(this.registerInstallSemaphore);
                        return new C6556fK(ti2, i2);
                    }
                    final O90 m1054F = C90.m1054F(new W90(new InterfaceC13999y90[]{this.adIdRetriever.getAdIdIfAvailable(), this.referrerManager.getData(), this.appSetIdRetriever.getAppSetIdIfAvailable()}, new UserAcquisitionInteractor$registerInstall$1(this, installData, null)), new UserAcquisitionInteractor$registerInstall$2(this, null));
                    return new J90(new W90(new InterfaceC13999y90() { // from class: com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$$inlined$map$1

                        @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                        /* renamed from: com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$$inlined$map$1$2 */
                        public static final class C21742<T> implements A90 {
                            final /* synthetic */ A90 $this_unsafeFlow;
                            final /* synthetic */ UserAcquisitionInteractor this$0;

                            @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$$inlined$map$1$2", m28806f = "UserAcquisitionInteractor.kt", m28807l = {223}, m28808m = "emit")
                            @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                            /* renamed from: com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$$inlined$map$1$2$1, reason: invalid class name */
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
                                    return C21742.this.emit(null, this);
                                }
                            }

                            public C21742(A90 a90, UserAcquisitionInteractor userAcquisitionInteractor) {
                                this.$this_unsafeFlow = a90;
                                this.this$0 = userAcquisitionInteractor;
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
                                    boolean r0 = r7 instanceof com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$$inlined$map$1.C21742.AnonymousClass1
                                    if (r0 == 0) goto L13
                                    r0 = r7
                                    com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$$inlined$map$1.C21742.AnonymousClass1) r0
                                    int r1 = r0.label
                                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r3 = r1 & r2
                                    if (r3 == 0) goto L13
                                    int r1 = r1 - r2
                                    r0.label = r1
                                    goto L18
                                L13:
                                    com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$$inlined$map$1$2$1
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
                                    com.adapty.internal.data.models.InstallRegistrationResponseData r6 = (com.adapty.internal.data.models.InstallRegistrationResponseData) r6
                                    com.adapty.internal.domain.UserAcquisitionInteractor r2 = r5.this$0
                                    com.adapty.internal.data.cache.CacheRepository r2 = com.adapty.internal.domain.UserAcquisitionInteractor.access$getCacheRepository$p(r2)
                                    r2.saveInstallRegistrationResponseData(r6)
                                    r0.label = r4
                                    java.lang.Object r6 = r7.emit(r3, r0)
                                    if (r6 != r1) goto L4a
                                    return r1
                                L4a:
                                    return r3
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$$inlined$map$1.C21742.emit(java.lang.Object, yF):java.lang.Object");
                            }
                        }

                        @Override // p000.InterfaceC13999y90
                        public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                            Object collect = InterfaceC13999y90.this.collect(new C21742(a90, this), interfaceC8489yF);
                            return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                        }
                    }, new UserAcquisitionInteractor$registerInstall$4(this, null), 2), new UserAcquisitionInteractor$registerInstall$5(this, null));
                }
            }
        }
    }
}
