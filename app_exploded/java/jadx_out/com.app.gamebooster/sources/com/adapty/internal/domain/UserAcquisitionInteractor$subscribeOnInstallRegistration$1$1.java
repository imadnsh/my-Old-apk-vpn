package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.models.InstallData;
import com.adapty.internal.data.models.InstallRegistrationResponseData;
import com.adapty.internal.utils.InstallRegistrationResponseDataMapper;
import com.adapty.models.AdaptyInstallationDetails;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m32050d2 = {"<anonymous>", "Lcom/adapty/models/AdaptyInstallationDetails;", "it", "Lcom/adapty/internal/data/models/InstallRegistrationResponseData;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UserAcquisitionInteractor$subscribeOnInstallRegistration$1$1 extends EI0 implements Function1 {
    final /* synthetic */ InstallData $installData;
    final /* synthetic */ UserAcquisitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAcquisitionInteractor$subscribeOnInstallRegistration$1$1(UserAcquisitionInteractor userAcquisitionInteractor, InstallData installData) {
        super(1);
        this.this$0 = userAcquisitionInteractor;
        this.$installData = installData;
    }

    @Override // kotlin.jvm.functions.Function1
    public final AdaptyInstallationDetails invoke(InstallRegistrationResponseData installRegistrationResponseData) {
        InstallRegistrationResponseDataMapper installRegistrationResponseDataMapper;
        CacheRepository cacheRepository;
        AbstractC10379bz0.m10865q(installRegistrationResponseData, "it");
        installRegistrationResponseDataMapper = this.this$0.installationStatusMapper;
        InstallData installData = this.$installData;
        cacheRepository = this.this$0.cacheRepository;
        return installRegistrationResponseDataMapper.mapDetails(installRegistrationResponseData, installData, cacheRepository.getSessionCount());
    }
}
