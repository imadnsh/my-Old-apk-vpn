package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.ClosingNavigator;
import com.adapty.p007ui.internal.store.FlowState;
import com.adapty.p007ui.internal.store.NavigationState;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.C13157t00;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$closingEntries$2$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2239x20d837f8 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ FlowViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2239x20d837f8(FlowViewModel flowViewModel) {
        super(0);
        this.$viewModel = flowViewModel;
    }

    @Override // p000.InterfaceC13254te0
    public final Map<String, ClosingNavigator> invoke() {
        NavigationState navigation;
        Map<String, ClosingNavigator> closingEntries;
        FlowState state = this.$viewModel.getState();
        return (state == null || (navigation = state.getNavigation()) == null || (closingEntries = navigation.getClosingEntries()) == null) ? C13157t00.f57499a : closingEntries;
    }
}
