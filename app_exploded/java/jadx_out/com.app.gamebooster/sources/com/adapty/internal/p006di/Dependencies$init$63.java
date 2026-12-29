package com.adapty.internal.p006di;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.domain.AuthInteractor;
import com.adapty.internal.domain.ProfileInteractor;
import com.adapty.internal.utils.AttributionHelper;
import com.adapty.internal.utils.CustomAttributeValidator;
import com.adapty.internal.utils.IPv4Retriever;
import com.adapty.internal.utils.OfflineProfileManager;
import com.adapty.internal.utils.ProfileMapper;
import com.adapty.models.AdaptyConfig;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.JF1;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/domain/ProfileInteractor;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$63 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyConfig $config;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dependencies$init$63(AdaptyConfig adaptyConfig) {
        super(0);
        this.$config = adaptyConfig;
    }

    @Override // p000.InterfaceC13254te0
    public final ProfileInteractor invoke() {
        Dependencies dependencies = Dependencies.INSTANCE;
        JF1 jf1 = IF1.f6249a;
        return new ProfileInteractor((AuthInteractor) dependencies.resolve(null, jf1.mo3768b(AuthInteractor.class), null), (CloudRepository) dependencies.resolve(null, jf1.mo3768b(CloudRepository.class), null), (CacheRepository) dependencies.resolve(null, jf1.mo3768b(CacheRepository.class), null), (ProfileMapper) dependencies.resolve(null, jf1.mo3768b(ProfileMapper.class), null), (AttributionHelper) dependencies.resolve(null, jf1.mo3768b(AttributionHelper.class), null), (CustomAttributeValidator) dependencies.resolve(null, jf1.mo3768b(CustomAttributeValidator.class), null), (IPv4Retriever) dependencies.resolve(null, jf1.mo3768b(IPv4Retriever.class), null), (OfflineProfileManager) dependencies.resolve(null, jf1.mo3768b(OfflineProfileManager.class), null), this.$config.getAllowLocalPAL());
    }
}
