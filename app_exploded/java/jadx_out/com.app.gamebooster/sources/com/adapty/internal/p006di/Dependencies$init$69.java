package com.adapty.internal.p006di;

import com.adapty.internal.AdaptyInternal;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.domain.AuthInteractor;
import com.adapty.internal.domain.FlowInteractor;
import com.adapty.internal.domain.OnboardingInteractor;
import com.adapty.internal.domain.PaywallInteractor;
import com.adapty.internal.domain.ProfileInteractor;
import com.adapty.internal.domain.PurchasesInteractor;
import com.adapty.internal.domain.UserAcquisitionInteractor;
import com.adapty.internal.utils.AdaptyUiAccessor;
import com.adapty.internal.utils.LifecycleAwareRequestRunner;
import com.adapty.internal.utils.LifecycleManager;
import com.adapty.models.AdaptyConfig;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.JF1;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/AdaptyInternal;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$69 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyConfig $config;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dependencies$init$69(AdaptyConfig adaptyConfig) {
        super(0);
        this.$config = adaptyConfig;
    }

    @Override // p000.InterfaceC13254te0
    public final AdaptyInternal invoke() {
        Dependencies dependencies = Dependencies.INSTANCE;
        JF1 jf1 = IF1.f6249a;
        return new AdaptyInternal((AuthInteractor) dependencies.resolve(null, jf1.mo3768b(AuthInteractor.class), null), (ProfileInteractor) dependencies.resolve(null, jf1.mo3768b(ProfileInteractor.class), null), (PurchasesInteractor) dependencies.resolve(null, jf1.mo3768b(PurchasesInteractor.class), null), (PaywallInteractor) dependencies.resolve(null, jf1.mo3768b(PaywallInteractor.class), null), (OnboardingInteractor) dependencies.resolve(null, jf1.mo3768b(OnboardingInteractor.class), null), (UserAcquisitionInteractor) dependencies.resolve(null, jf1.mo3768b(UserAcquisitionInteractor.class), null), (AnalyticsTracker) dependencies.resolve("base", jf1.mo3768b(AnalyticsTracker.class), null), (LifecycleAwareRequestRunner) dependencies.resolve(null, jf1.mo3768b(LifecycleAwareRequestRunner.class), null), (LifecycleManager) dependencies.resolve(null, jf1.mo3768b(LifecycleManager.class), null), (AdaptyUiAccessor) dependencies.resolve(null, jf1.mo3768b(AdaptyUiAccessor.class), null), (FlowInteractor) dependencies.resolve(null, jf1.mo3768b(FlowInteractor.class), null), this.$config.getObserverMode(), this.$config.getIpAddressCollectionDisabled());
    }
}
