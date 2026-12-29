package com.adapty.p007ui.onboardings;

import com.adapty.internal.p006di.Dependencies;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.internal.utils.UtilsKt$withAdaptyUIActivated$2$1;
import com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel;
import com.adapty.p007ui.onboardings.internal.serialization.OnboardingCommonDeserializer;
import com.adapty.utils.AdaptyLogLevel;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10188ap2;
import p000.AbstractC10379bz0;
import p000.AbstractC12305no2;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC8161tH;
import p000.C11574jI1;
import p000.C13286to2;
import p000.C8014rH;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC12960ro2;
import p000.InterfaceC13254te0;
import p000.InterfaceC13449uo2;
import p000.InterfaceC13921xj0;
import p000.RQ1;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyOnboardingView$viewModel$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyOnboardingView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyOnboardingView$viewModel$2(AdaptyOnboardingView adaptyOnboardingView) {
        super(0);
        this.this$0 = adaptyOnboardingView;
    }

    @Override // p000.InterfaceC13254te0
    public final OnboardingViewModel invoke() {
        Object m34972o;
        InterfaceC13449uo2 m10472a = AbstractC10188ap2.m10472a(this.this$0);
        if (m10472a == null) {
            UtilsKt.log(AdaptyLogLevel.ERROR, new AdaptyOnboardingView$viewModel$2$viewModelStoreOwner$1$1(this.this$0));
            return null;
        }
        try {
            m34972o = (OnboardingCommonDeserializer) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(OnboardingCommonDeserializer.class), null);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            if (!(m31478a instanceof NullPointerException)) {
                throw m31478a;
            }
            UtilsKt.log(AdaptyLogLevel.WARN, UtilsKt$withAdaptyUIActivated$2$1.INSTANCE);
            UtilsKt.ensureAdaptyUIInitialized();
            m34972o = (OnboardingCommonDeserializer) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(OnboardingCommonDeserializer.class), null);
        }
        final OnboardingCommonDeserializer onboardingCommonDeserializer = (OnboardingCommonDeserializer) m34972o;
        InterfaceC12960ro2 interfaceC12960ro2 = new InterfaceC12960ro2() { // from class: com.adapty.ui.onboardings.AdaptyOnboardingView$viewModel$2$factory$1
            @Override // p000.InterfaceC12960ro2
            public /* bridge */ /* synthetic */ AbstractC12305no2 create(XD0 xd0, AbstractC8161tH abstractC8161tH) {
                return super.create(xd0, abstractC8161tH);
            }

            @Override // p000.InterfaceC12960ro2
            public /* bridge */ /* synthetic */ AbstractC12305no2 create(Class cls, AbstractC8161tH abstractC8161tH) {
                return super.create(cls, abstractC8161tH);
            }

            @Override // p000.InterfaceC12960ro2
            public <T extends AbstractC12305no2> T create(Class<T> modelClass) {
                AbstractC10379bz0.m10865q(modelClass, "modelClass");
                return new OnboardingViewModel(OnboardingCommonDeserializer.this);
            }
        };
        C13286to2 viewModelStore = m10472a.getViewModelStore();
        AbstractC8161tH defaultViewModelCreationExtras = m10472a instanceof InterfaceC13921xj0 ? ((InterfaceC13921xj0) m10472a).getDefaultViewModelCreationExtras() : C8014rH.f56040b;
        AbstractC10379bz0.m10865q(viewModelStore, C5126m4.i.f35951X);
        AbstractC10379bz0.m10865q(defaultViewModelCreationExtras, "defaultCreationExtras");
        RQ1 rq1 = new RQ1(viewModelStore, interfaceC12960ro2, defaultViewModelCreationExtras);
        XD0 m34068K = AbstractC13019s81.m34068K(OnboardingViewModel.class);
        String mo8167h = m34068K.mo8167h();
        if (mo8167h != null) {
            return (OnboardingViewModel) rq1.m6389g("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(mo8167h), m34068K);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
