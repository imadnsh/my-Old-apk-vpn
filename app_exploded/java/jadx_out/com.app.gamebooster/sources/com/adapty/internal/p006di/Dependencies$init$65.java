package com.adapty.internal.p006di;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.domain.AuthInteractor;
import com.adapty.internal.utils.AdIdRetriever;
import com.adapty.internal.utils.AppSetIdRetriever;
import com.adapty.internal.utils.HashingHelper;
import com.adapty.internal.utils.InstallationMetaCreator;
import com.adapty.internal.utils.LifecycleManager;
import com.adapty.internal.utils.ProfileStateChangeChecker;
import com.adapty.internal.utils.StoreCountryRetriever;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.JF1;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/domain/AuthInteractor;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$65 extends EI0 implements InterfaceC13254te0 {
    public static final Dependencies$init$65 INSTANCE = new Dependencies$init$65();

    public Dependencies$init$65() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final AuthInteractor invoke() {
        Dependencies dependencies = Dependencies.INSTANCE;
        JF1 jf1 = IF1.f6249a;
        return new AuthInteractor((CloudRepository) dependencies.resolve(null, jf1.mo3768b(CloudRepository.class), null), (CacheRepository) dependencies.resolve(null, jf1.mo3768b(CacheRepository.class), null), (LifecycleManager) dependencies.resolve(null, jf1.mo3768b(LifecycleManager.class), null), (InstallationMetaCreator) dependencies.resolve(null, jf1.mo3768b(InstallationMetaCreator.class), null), (AdIdRetriever) dependencies.resolve(null, jf1.mo3768b(AdIdRetriever.class), null), (AppSetIdRetriever) dependencies.resolve(null, jf1.mo3768b(AppSetIdRetriever.class), null), (StoreCountryRetriever) dependencies.resolve(null, jf1.mo3768b(StoreCountryRetriever.class), null), (HashingHelper) dependencies.resolve(null, jf1.mo3768b(HashingHelper.class), null), (ProfileStateChangeChecker) dependencies.resolve(null, jf1.mo3768b(ProfileStateChangeChecker.class), null));
    }
}
