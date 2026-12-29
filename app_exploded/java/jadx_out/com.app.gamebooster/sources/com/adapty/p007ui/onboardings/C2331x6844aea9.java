package com.adapty.p007ui.onboardings;

import android.content.Context;
import android.net.Uri;
import com.adapty.internal.data.cloud.BrowserLauncher;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"LTi2;", "invoke", "()V", "com/adapty/ui/onboardings/AdaptyOnboardingView$withViewModel$1", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* renamed from: com.adapty.ui.onboardings.AdaptyOnboardingView$1$3$openExternalUrl$$inlined$withViewModel$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2331x6844aea9 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Context $context$inlined;
    final /* synthetic */ Uri $uri$inlined;
    final /* synthetic */ AdaptyOnboardingView this$0;
    final /* synthetic */ AdaptyOnboardingView this$0$inline_fun;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2331x6844aea9(AdaptyOnboardingView adaptyOnboardingView, AdaptyOnboardingView adaptyOnboardingView2, Context context, Uri uri) {
        super(0);
        this.this$0$inline_fun = adaptyOnboardingView;
        this.this$0 = adaptyOnboardingView2;
        this.$context$inlined = context;
        this.$uri$inlined = uri;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36619invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36619invoke() {
        OnboardingViewModel viewModel;
        AdaptyWebPresentation adaptyWebPresentation;
        BrowserLauncher browserLauncher;
        viewModel = this.this$0$inline_fun.getViewModel();
        if (viewModel != null) {
            AdaptyOnboardingConfiguration onboardingConfig = viewModel.getOnboardingConfig();
            if (onboardingConfig == null || (adaptyWebPresentation = onboardingConfig.getExternalUrlsPresentation()) == null) {
                adaptyWebPresentation = AdaptyWebPresentation.InAppBrowser;
            }
            browserLauncher = this.this$0.getBrowserLauncher();
            browserLauncher.openUrl(this.$context$inlined, this.$uri$inlined, adaptyWebPresentation);
        }
    }
}
