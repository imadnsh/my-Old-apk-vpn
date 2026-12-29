package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.models.InstallData;
import com.adapty.internal.data.models.InstallRegistrationResponseData;
import com.adapty.internal.utils.InstallRegistrationResponseDataMapper;
import com.adapty.models.AdaptyInstallationStatus;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.UserAcquisitionInteractor$getCurrentInstallationStatus$1", m28806f = "UserAcquisitionInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m32050d2 = {"<anonymous>", "Lcom/adapty/models/AdaptyInstallationStatus;"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UserAcquisitionInteractor$getCurrentInstallationStatus$1 extends P32 implements Function1 {
    int label;
    final /* synthetic */ UserAcquisitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAcquisitionInteractor$getCurrentInstallationStatus$1(UserAcquisitionInteractor userAcquisitionInteractor, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.this$0 = userAcquisitionInteractor;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new UserAcquisitionInteractor$getCurrentInstallationStatus$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
        return ((UserAcquisitionInteractor$getCurrentInstallationStatus$1) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CacheRepository cacheRepository;
        CacheRepository cacheRepository2;
        InstallRegistrationResponseDataMapper installRegistrationResponseDataMapper;
        CacheRepository cacheRepository3;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        cacheRepository = this.this$0.cacheRepository;
        InstallData installData = cacheRepository.getInstallData();
        if (installData == null) {
            return AdaptyInstallationStatus.Determined.NotAvailable.INSTANCE;
        }
        cacheRepository2 = this.this$0.cacheRepository;
        InstallRegistrationResponseData installRegistrationResponseData = cacheRepository2.getInstallRegistrationResponseData();
        if (installRegistrationResponseData == null) {
            return AdaptyInstallationStatus.NotDetermined.INSTANCE;
        }
        installRegistrationResponseDataMapper = this.this$0.installationStatusMapper;
        cacheRepository3 = this.this$0.cacheRepository;
        return installRegistrationResponseDataMapper.mapStatus(installRegistrationResponseData, installData, cacheRepository3.getSessionCount());
    }
}
