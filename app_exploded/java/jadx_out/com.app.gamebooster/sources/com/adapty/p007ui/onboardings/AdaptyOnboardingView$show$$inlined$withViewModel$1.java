package com.adapty.p007ui.onboardings;

import com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"LTi2;", "invoke", "()V", "com/adapty/ui/onboardings/AdaptyOnboardingView$withViewModel$1", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyOnboardingView$show$$inlined$withViewModel$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyOnboardingConfiguration $viewConfig$inlined;
    final /* synthetic */ AdaptyOnboardingView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyOnboardingView$show$$inlined$withViewModel$1(AdaptyOnboardingView adaptyOnboardingView, AdaptyOnboardingConfiguration adaptyOnboardingConfiguration) {
        super(0);
        this.this$0 = adaptyOnboardingView;
        this.$viewConfig$inlined = adaptyOnboardingConfiguration;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36622invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36622invoke() {
        OnboardingViewModel viewModel;
        viewModel = this.this$0.getViewModel();
        if (viewModel != null) {
            viewModel.setOnboardingConfig(this.$viewConfig$inlined);
        }
    }
}
