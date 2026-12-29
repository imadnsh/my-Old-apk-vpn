package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.EffectHandler;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12305no2;
import p000.AbstractC8161tH;
import p000.InterfaceC12960ro2;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/FlowViewModelFactory;", "Lro2;", "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;", "vmArgs", "<init>", "(Lcom/adapty/ui/internal/ui/FlowViewModelArgs;)V", "Lno2;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Lno2;", "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class FlowViewModelFactory implements InterfaceC12960ro2 {
    private final FlowViewModelArgs vmArgs;

    public FlowViewModelFactory(FlowViewModelArgs flowViewModelArgs) {
        AbstractC10379bz0.m10865q(flowViewModelArgs, "vmArgs");
        this.vmArgs = flowViewModelArgs;
    }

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
        List<? extends EffectHandler> buildEffectHandlers;
        AbstractC10379bz0.m10865q(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(FlowViewModel.class)) {
            FlowViewModel flowViewModel = new FlowViewModel(this.vmArgs.getFlowKey(), this.vmArgs.getIsObserverMode(), this.vmArgs.getTextResolver(), this.vmArgs.getStateHandler());
            buildEffectHandlers = FlowViewModelKt.buildEffectHandlers(flowViewModel, this.vmArgs);
            flowViewModel.setEffectHandlers$adapty_ui_release(buildEffectHandlers);
            return flowViewModel;
        }
        throw new IllegalArgumentException("Unknown ViewModel class: ".concat(modelClass.getName()));
    }
}
