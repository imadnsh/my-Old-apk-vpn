package com.adapty.internal.crossplatform.p005ui;

import com.adapty.Adapty;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyFlowView;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ResultCallback;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC9040He0;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/adapty/utils/AdaptyResult;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "viewConfigResult", "LTi2;", "onResult", "(Lcom/adapty/utils/AdaptyResult;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowUiManager$setupFlowView$1$1<T> implements ResultCallback {
    final /* synthetic */ CreateFlowViewArgs $createFlowViewArgs;
    final /* synthetic */ AdaptyFlow $flow;
    final /* synthetic */ AdaptyFlowView $flowView;
    final /* synthetic */ String $id;
    final /* synthetic */ InterfaceC9040He0 $platformViewOnEvent;
    final /* synthetic */ FlowUiManager this$0;

    @Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.internal.crossplatform.ui.FlowUiManager$setupFlowView$1$1$2 */
    public static final class C20862 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ AdaptyResult<AdaptyUI.FlowConfiguration> $viewConfigResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20862(AdaptyResult<AdaptyUI.FlowConfiguration> adaptyResult) {
            super(0);
            this.$viewConfigResult = adaptyResult;
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            return AbstractC8323vk.m35202m("Failed to get view configuration: ", ((AdaptyResult.Error) this.$viewConfigResult).getError().getMessage());
        }
    }

    public FlowUiManager$setupFlowView$1$1(CreateFlowViewArgs createFlowViewArgs, AdaptyFlow adaptyFlow, FlowUiManager flowUiManager, AdaptyFlowView adaptyFlowView, String str, InterfaceC9040He0 interfaceC9040He0) {
        this.$createFlowViewArgs = createFlowViewArgs;
        this.$flow = adaptyFlow;
        this.this$0 = flowUiManager;
        this.$flowView = adaptyFlowView;
        this.$id = str;
        this.$platformViewOnEvent = interfaceC9040He0;
    }

    @Override // com.adapty.utils.Callback
    public final void onResult(AdaptyResult<AdaptyUI.FlowConfiguration> adaptyResult) {
        AbstractC10379bz0.m10865q(adaptyResult, "viewConfigResult");
        if (!(adaptyResult instanceof AdaptyResult.Success)) {
            if (adaptyResult instanceof AdaptyResult.Error) {
                LibraryGroupInternalsKt.log(AdaptyLogLevel.ERROR, new C20862(adaptyResult));
                return;
            }
            return;
        }
        final AdaptyUI.FlowConfiguration flowConfiguration = (AdaptyUI.FlowConfiguration) ((AdaptyResult.Success) adaptyResult).getValue();
        if (!this.$createFlowViewArgs.getPreloadProducts()) {
            this.this$0.showFlowWithConfig(this.$flowView, flowConfiguration, null, this.$createFlowViewArgs, this.$id, this.$platformViewOnEvent);
            return;
        }
        AdaptyFlow adaptyFlow = this.$flow;
        final FlowUiManager flowUiManager = this.this$0;
        final AdaptyFlowView adaptyFlowView = this.$flowView;
        final CreateFlowViewArgs createFlowViewArgs = this.$createFlowViewArgs;
        final String str = this.$id;
        final InterfaceC9040He0 interfaceC9040He0 = this.$platformViewOnEvent;
        Adapty.getPaywallProducts(adaptyFlow, (ResultCallback<List<AdaptyPaywallProduct>>) new ResultCallback() { // from class: com.adapty.internal.crossplatform.ui.FlowUiManager$setupFlowView$1$1.1
            @Override // com.adapty.utils.Callback
            public final void onResult(AdaptyResult<List<AdaptyPaywallProduct>> adaptyResult2) {
                AbstractC10379bz0.m10865q(adaptyResult2, "productsResult");
                if (adaptyResult2 instanceof AdaptyResult.Success) {
                    FlowUiManager.this.showFlowWithConfig(adaptyFlowView, flowConfiguration, (List) ((AdaptyResult.Success) adaptyResult2).getValue(), createFlowViewArgs, str, interfaceC9040He0);
                } else if (adaptyResult2 instanceof AdaptyResult.Error) {
                    FlowUiManager.this.showFlowWithConfig(adaptyFlowView, flowConfiguration, null, createFlowViewArgs, str, interfaceC9040He0);
                }
            }
        });
    }
}
