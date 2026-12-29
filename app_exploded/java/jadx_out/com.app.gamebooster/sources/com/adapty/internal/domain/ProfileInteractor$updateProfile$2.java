package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.data.models.InstallationMeta;
import com.adapty.internal.domain.ProfileInteractor;
import com.adapty.internal.utils.IPv4Retriever;
import com.adapty.models.AdaptyProfileParameters;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.J90;
import p000.P32;
import p000.Ti2;
import p000.YE1;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$updateProfile$2", m28806f = "ProfileInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/models/InstallationMeta;", "installationMeta", "Ly90;", "LTi2;", "<anonymous>", "(Lcom/adapty/internal/data/models/InstallationMeta;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ProfileInteractor$updateProfile$2 extends P32 implements Function2 {
    final /* synthetic */ long $maxAttemptCount;
    final /* synthetic */ AdaptyProfileParameters $params;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ProfileInteractor this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$updateProfile$2$1", m28806f = "ProfileInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/cloud/Response;", "Lcom/adapty/internal/data/models/ProfileDto;"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.internal.domain.ProfileInteractor$updateProfile$2$1 */
    public static final class C21571 extends P32 implements Function1 {
        final /* synthetic */ YE1 $ip;
        final /* synthetic */ InstallationMeta $metaToBeSent;
        final /* synthetic */ AdaptyProfileParameters $params;
        int label;
        final /* synthetic */ ProfileInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21571(YE1 ye1, ProfileInteractor profileInteractor, AdaptyProfileParameters adaptyProfileParameters, InstallationMeta installationMeta, InterfaceC8489yF interfaceC8489yF) {
            super(1, interfaceC8489yF);
            this.$ip = ye1;
            this.this$0 = profileInteractor;
            this.$params = adaptyProfileParameters;
            this.$metaToBeSent = installationMeta;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
            return new C21571(this.$ip, this.this$0, this.$params, this.$metaToBeSent, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
            return ((C21571) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            IPv4Retriever iPv4Retriever;
            String str;
            CloudRepository cloudRepository;
            CacheRepository cacheRepository;
            IPv4Retriever iPv4Retriever2;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            YE1 ye1 = this.$ip;
            iPv4Retriever = this.this$0.iPv4Retriever;
            String str2 = null;
            if (iPv4Retriever.getDisabled()) {
                str = null;
            } else {
                iPv4Retriever2 = this.this$0.iPv4Retriever;
                str = iPv4Retriever2.getValue();
                ProfileInteractor profileInteractor = this.this$0;
                if (str == null) {
                    profileInteractor.sendIpWhenReceived();
                }
            }
            if (str != null) {
                cacheRepository = this.this$0.cacheRepository;
                if (!str.equals(cacheRepository.getLastSentIp())) {
                    str2 = str;
                }
            }
            ye1.f18428a = str2;
            if (this.$ip.f18428a == null && this.$params == null && this.$metaToBeSent == null) {
                throw new ProfileInteractor.NothingToUpdateException();
            }
            cloudRepository = this.this$0.cloudRepository;
            return cloudRepository.updateProfile(this.$params, this.$metaToBeSent, (String) this.$ip.f18428a);
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$updateProfile$2$3", m28806f = "ProfileInteractor.kt", m28807l = {96}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "LTi2;", "", "e", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.ProfileInteractor$updateProfile$2$3 */
    public static final class C21583 extends P32 implements InterfaceC9040He0 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C21583(InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            C21583 c21583 = new C21583(interfaceC8489yF);
            c21583.L$0 = a90;
            c21583.L$1 = th;
            return c21583.invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            Ti2 ti2 = Ti2.f14964a;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                A90 a90 = (A90) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if (!(th instanceof ProfileInteractor.NothingToUpdateException)) {
                    throw th;
                }
                this.L$0 = null;
                this.label = 1;
                if (a90.emit(ti2, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return ti2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileInteractor$updateProfile$2(ProfileInteractor profileInteractor, long j, AdaptyProfileParameters adaptyProfileParameters, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = profileInteractor;
        this.$maxAttemptCount = j;
        this.$params = adaptyProfileParameters;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        ProfileInteractor$updateProfile$2 profileInteractor$updateProfile$2 = new ProfileInteractor$updateProfile$2(this.this$0, this.$maxAttemptCount, this.$params, interfaceC8489yF);
        profileInteractor$updateProfile$2.L$0 = obj;
        return profileInteractor$updateProfile$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InstallationMeta installationMeta, InterfaceC8489yF interfaceC8489yF) {
        return ((ProfileInteractor$updateProfile$2) create(installationMeta, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CacheRepository cacheRepository;
        AuthInteractor authInteractor;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        InstallationMeta installationMeta = (InstallationMeta) this.L$0;
        cacheRepository = this.this$0.cacheRepository;
        final InstallationMeta installationMeta2 = installationMeta.hasChanged(cacheRepository.getInstallationMeta()) ? installationMeta : null;
        final YE1 ye1 = new YE1();
        authInteractor = this.this$0.authInteractor;
        final InterfaceC13999y90 runWhenAuthDataSynced$default = AuthInteractor.runWhenAuthDataSynced$default(authInteractor, this.$maxAttemptCount, null, new C21571(ye1, this.this$0, this.$params, installationMeta2, null), 2, null);
        final ProfileInteractor profileInteractor = this.this$0;
        return new J90(new InterfaceC13999y90() { // from class: com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1$2 */
            public static final class C21552<T> implements A90 {
                final /* synthetic */ YE1 $ip$inlined;
                final /* synthetic */ InstallationMeta $metaToBeSent$inlined;
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ ProfileInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1$2", m28806f = "ProfileInteractor.kt", m28807l = {225, 223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C21552.this.emit(null, this);
                    }
                }

                public C21552(A90 a90, ProfileInteractor profileInteractor, InstallationMeta installationMeta, YE1 ye1) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = profileInteractor;
                    this.$metaToBeSent$inlined = installationMeta;
                    this.$ip$inlined = ye1;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x00b2 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x00b1 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r10, p000.InterfaceC8489yF r11) {
                    /*
                        r9 = this;
                        boolean r0 = r11 instanceof com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1.C21552.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r11
                        com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1.C21552.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1$2$1
                        r0.<init>(r11)
                    L18:
                        java.lang.Object r11 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        Ti2 r3 = p000.Ti2.f14964a
                        r4 = 2
                        r5 = 1
                        r6 = 0
                        if (r2 == 0) goto L46
                        if (r2 == r5) goto L36
                        if (r2 != r4) goto L2e
                        p000.AbstractC13426uh0.m34954S(r11)
                        goto Lb2
                    L2e:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L36:
                        java.lang.Object r10 = r0.L$2
                        com.adapty.internal.data.cloud.Request r10 = (com.adapty.internal.data.cloud.Request) r10
                        java.lang.Object r2 = r0.L$1
                        A90 r2 = (p000.A90) r2
                        java.lang.Object r5 = r0.L$0
                        com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1$2 r5 = (com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1.C21552) r5
                        p000.AbstractC13426uh0.m34954S(r11)
                        goto L79
                    L46:
                        p000.AbstractC13426uh0.m34954S(r11)
                        A90 r2 = r9.$this_unsafeFlow
                        com.adapty.internal.data.cloud.Response r10 = (com.adapty.internal.data.cloud.Response) r10
                        java.lang.Object r11 = r10.component1()
                        com.adapty.internal.data.models.ProfileDto r11 = (com.adapty.internal.data.models.ProfileDto) r11
                        com.adapty.internal.data.cloud.Request r10 = r10.getRequest()
                        com.adapty.internal.domain.ProfileInteractor r7 = r9.this$0
                        com.adapty.internal.data.cache.CacheRepository r7 = com.adapty.internal.domain.ProfileInteractor.access$getCacheRepository$p(r7)
                        com.adapty.internal.data.cloud.Request$CurrentDataWhenSent r8 = r10.getCurrentDataWhenSent()
                        if (r8 == 0) goto L68
                        java.lang.String r8 = r8.getProfileId()
                        goto L69
                    L68:
                        r8 = r6
                    L69:
                        r0.L$0 = r9
                        r0.L$1 = r2
                        r0.L$2 = r10
                        r0.label = r5
                        java.lang.Object r11 = r7.updateOnProfileReceived(r11, r8, r0)
                        if (r11 != r1) goto L78
                        goto Lb1
                    L78:
                        r5 = r9
                    L79:
                        com.adapty.internal.data.models.InstallationMeta r11 = r5.$metaToBeSent$inlined
                        if (r11 == 0) goto L86
                        com.adapty.internal.domain.ProfileInteractor r7 = r5.this$0
                        com.adapty.internal.data.cache.CacheRepository r7 = com.adapty.internal.domain.ProfileInteractor.access$getCacheRepository$p(r7)
                        r7.saveLastSentInstallationMeta(r11)
                    L86:
                        YE1 r11 = r5.$ip$inlined
                        java.lang.Object r11 = r11.f18428a
                        java.lang.String r11 = (java.lang.String) r11
                        if (r11 == 0) goto La3
                        com.adapty.internal.domain.ProfileInteractor r5 = r5.this$0
                        com.adapty.internal.data.cache.CacheRepository r5 = com.adapty.internal.domain.ProfileInteractor.access$getCacheRepository$p(r5)
                        com.adapty.internal.data.cloud.Request$CurrentDataWhenSent r10 = r10.getCurrentDataWhenSent()
                        if (r10 == 0) goto L9f
                        java.lang.String r10 = r10.getProfileId()
                        goto La0
                    L9f:
                        r10 = r6
                    La0:
                        r5.saveLastSentIp(r11, r10)
                    La3:
                        r0.L$0 = r6
                        r0.L$1 = r6
                        r0.L$2 = r6
                        r0.label = r4
                        java.lang.Object r10 = r2.emit(r3, r0)
                        if (r10 != r1) goto Lb2
                    Lb1:
                        return r1
                    Lb2:
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1.C21552.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21552(a90, profileInteractor, installationMeta2, ye1), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        }, new C21583(null));
    }
}
