package com.adapty.internal.domain;

import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.data.models.InstallRegistrationData;
import com.adapty.internal.data.models.InstallRegistrationResponseData;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.internal.utils.UtilsKt;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC10541cy1;
import p000.AbstractC10794ea0;
import p000.AbstractC13426uh0;
import p000.C6556fK;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.O90;
import p000.P32;
import p000.Ti2;
import p000.XE1;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$2", m28806f = "UserAcquisitionInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/models/InstallRegistrationData;", "installRegistrationData", "Ly90;", "Lcom/adapty/internal/data/models/InstallRegistrationResponseData;", "<anonymous>", "(Lcom/adapty/internal/data/models/InstallRegistrationData;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UserAcquisitionInteractor$registerInstall$2 extends P32 implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserAcquisitionInteractor this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$2$1", m28806f = "UserAcquisitionInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"Ly90;", "Lcom/adapty/internal/data/models/InstallRegistrationResponseData;", "<anonymous>", "()Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$2$1 */
    public static final class C21761 extends P32 implements Function1 {
        final /* synthetic */ InstallRegistrationData $installRegistrationData;
        final /* synthetic */ XE1 $retryAttempt;
        int label;
        final /* synthetic */ UserAcquisitionInteractor this$0;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$2$1$1", m28806f = "UserAcquisitionInteractor.kt", m28807l = {120}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/adapty/internal/data/models/InstallRegistrationResponseData;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$2$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends P32 implements Function2 {
            final /* synthetic */ InstallRegistrationData $installRegistrationData;
            final /* synthetic */ XE1 $retryAttempt;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ UserAcquisitionInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(UserAcquisitionInteractor userAcquisitionInteractor, InstallRegistrationData installRegistrationData, XE1 xe1, InterfaceC8489yF interfaceC8489yF) {
                super(2, interfaceC8489yF);
                this.this$0 = userAcquisitionInteractor;
                this.$installRegistrationData = installRegistrationData;
                this.$retryAttempt = xe1;
            }

            @Override // p000.AbstractC7556km
            public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$installRegistrationData, this.$retryAttempt, interfaceC8489yF);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                return ((AnonymousClass1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                CloudRepository cloudRepository;
                MetaInfoRetriever metaInfoRetriever;
                InstallRegistrationData copy;
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                int i = this.label;
                if (i == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    A90 a90 = (A90) this.L$0;
                    cloudRepository = this.this$0.cloudRepository;
                    InstallRegistrationData installRegistrationData = this.$installRegistrationData;
                    metaInfoRetriever = this.this$0.metaInfoRetriever;
                    copy = installRegistrationData.copy((r34 & 1) != 0 ? installRegistrationData.bundleId : null, (r34 & 2) != 0 ? installRegistrationData.referrer : null, (r34 & 4) != 0 ? installRegistrationData.gaid : null, (r34 & 8) != 0 ? installRegistrationData.appSetId : null, (r34 & 16) != 0 ? installRegistrationData.androidId : null, (r34 & 32) != 0 ? installRegistrationData.os : null, (r34 & 64) != 0 ? installRegistrationData.osMajor : null, (r34 & 128) != 0 ? installRegistrationData.deviceBrand : null, (r34 & 256) != 0 ? installRegistrationData.deviceModel : null, (r34 & 512) != 0 ? installRegistrationData.screenW : 0, (r34 & 1024) != 0 ? installRegistrationData.screenH : 0, (r34 & 2048) != 0 ? installRegistrationData.screenDpr : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (r34 & 4096) != 0 ? installRegistrationData.timezone : null, (r34 & 8192) != 0 ? installRegistrationData.locale : null, (r34 & 16384) != 0 ? installRegistrationData.clientTime : MetaInfoRetriever.formatDateTimeGMT$default(metaInfoRetriever, 0L, 1, null), (r34 & 32768) != 0 ? installRegistrationData.installTime : null);
                    XE1 xe1 = this.$retryAttempt;
                    long j = xe1.f17533a;
                    xe1.f17533a = 1 + j;
                    InstallRegistrationResponseData data = cloudRepository.registerInstall(copy, j, 10L).getData();
                    this.label = 1;
                    if (a90.emit(data, this) == enumC1281TG) {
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

        @Metadata(m32049d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"<anonymous>", "", "attempt", "invoke", "(J)Ljava/lang/Long;"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$2$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends EI0 implements Function1 {
            public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

            public AnonymousClass2() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).longValue());
            }

            public final Long invoke(long j) {
                float pow = (float) Math.pow(2.0f, (int) j);
                if (pow > 30.0f) {
                    pow = 30.0f;
                }
                long mo8015e = AbstractC10541cy1.f42956a.mo8015e(((long) (pow * 1000)) + 1);
                if (mo8015e < 500) {
                    mo8015e = 500;
                }
                return Long.valueOf(mo8015e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21761(UserAcquisitionInteractor userAcquisitionInteractor, InstallRegistrationData installRegistrationData, XE1 xe1, InterfaceC8489yF interfaceC8489yF) {
            super(1, interfaceC8489yF);
            this.this$0 = userAcquisitionInteractor;
            this.$installRegistrationData = installRegistrationData;
            this.$retryAttempt = xe1;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
            return new C21761(this.this$0, this.$installRegistrationData, this.$retryAttempt, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
            return ((C21761) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return UtilsKt.retryIfNecessary(new C6556fK(new AnonymousClass1(this.this$0, this.$installRegistrationData, this.$retryAttempt, null)), 10L, AnonymousClass2.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAcquisitionInteractor$registerInstall$2(UserAcquisitionInteractor userAcquisitionInteractor, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = userAcquisitionInteractor;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        UserAcquisitionInteractor$registerInstall$2 userAcquisitionInteractor$registerInstall$2 = new UserAcquisitionInteractor$registerInstall$2(this.this$0, interfaceC8489yF);
        userAcquisitionInteractor$registerInstall$2.L$0 = obj;
        return userAcquisitionInteractor$registerInstall$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InstallRegistrationData installRegistrationData, InterfaceC8489yF interfaceC8489yF) {
        return ((UserAcquisitionInteractor$registerInstall$2) create(installRegistrationData, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AuthInteractor authInteractor;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        InstallRegistrationData installRegistrationData = (InstallRegistrationData) this.L$0;
        XE1 xe1 = new XE1();
        authInteractor = this.this$0.authInteractor;
        InterfaceC13999y90 runWhenAuthDataSynced$default = AuthInteractor.runWhenAuthDataSynced$default(authInteractor, -1L, null, new C21761(this.this$0, installRegistrationData, xe1, null), 2, null);
        int i = AbstractC10794ea0.f44237a;
        return new O90(runWhenAuthDataSynced$default, 2);
    }
}
