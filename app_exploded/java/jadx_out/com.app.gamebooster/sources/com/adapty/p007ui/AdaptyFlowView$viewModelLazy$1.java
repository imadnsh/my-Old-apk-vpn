package com.adapty.p007ui;

import com.adapty.p007ui.internal.p008ui.FlowViewModel;
import com.adapty.p007ui.internal.p008ui.FlowViewModelArgs;
import com.adapty.p007ui.internal.p008ui.FlowViewModelFactory;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10188ap2;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC8161tH;
import p000.C13286to2;
import p000.C8014rH;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC13449uo2;
import p000.InterfaceC13921xj0;
import p000.RQ1;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/internal/ui/FlowViewModel;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowView$viewModelLazy$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ AdaptyFlowView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowView$viewModelLazy$1(AdaptyFlowView adaptyFlowView) {
        super(0);
        this.this$0 = adaptyFlowView;
    }

    @Override // p000.InterfaceC13254te0
    public final FlowViewModel invoke() {
        FlowViewModelArgs viewModelArgs;
        String resolveViewModelKey;
        InterfaceC13449uo2 m10472a = AbstractC10188ap2.m10472a(this.this$0);
        if (m10472a == null) {
            UtilsKt.log(AdaptyLogLevel.ERROR, new AdaptyFlowView$viewModelLazy$1$viewModelStoreOwner$1$1(this.this$0));
            return null;
        }
        viewModelArgs = this.this$0.getViewModelArgs();
        if (viewModelArgs == null) {
            return null;
        }
        AdaptyFlowView adaptyFlowView = this.this$0;
        FlowViewModelFactory flowViewModelFactory = new FlowViewModelFactory(viewModelArgs);
        C13286to2 viewModelStore = m10472a.getViewModelStore();
        AbstractC8161tH defaultViewModelCreationExtras = m10472a instanceof InterfaceC13921xj0 ? ((InterfaceC13921xj0) m10472a).getDefaultViewModelCreationExtras() : C8014rH.f56040b;
        AbstractC10379bz0.m10865q(viewModelStore, C5126m4.i.f35951X);
        AbstractC10379bz0.m10865q(defaultViewModelCreationExtras, "defaultCreationExtras");
        RQ1 rq1 = new RQ1(viewModelStore, flowViewModelFactory, defaultViewModelCreationExtras);
        resolveViewModelKey = adaptyFlowView.resolveViewModelKey();
        if (resolveViewModelKey != null) {
            return (FlowViewModel) rq1.m6389g(resolveViewModelKey, AbstractC13019s81.m34068K(FlowViewModel.class));
        }
        XD0 m34068K = AbstractC13019s81.m34068K(FlowViewModel.class);
        String mo8167h = m34068K.mo8167h();
        if (mo8167h != null) {
            return (FlowViewModel) rq1.m6389g("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(mo8167h), m34068K);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
