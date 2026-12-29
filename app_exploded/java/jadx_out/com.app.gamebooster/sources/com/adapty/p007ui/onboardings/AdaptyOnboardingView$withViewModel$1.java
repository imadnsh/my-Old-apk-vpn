package com.adapty.p007ui.onboardings;

import com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyOnboardingView$withViewModel$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Function1 $block;
    final /* synthetic */ AdaptyOnboardingView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyOnboardingView$withViewModel$1(AdaptyOnboardingView adaptyOnboardingView, Function1 function1) {
        super(0);
        this.this$0 = adaptyOnboardingView;
        this.$block = function1;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36625invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36625invoke() {
        OnboardingViewModel viewModel;
        viewModel = this.this$0.getViewModel();
        if (viewModel != null) {
            this.$block.invoke(viewModel);
        }
    }
}
