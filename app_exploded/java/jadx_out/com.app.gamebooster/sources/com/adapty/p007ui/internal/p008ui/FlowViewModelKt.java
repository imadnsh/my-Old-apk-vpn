package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.AnalyticsEffectHandler;
import com.adapty.p007ui.internal.store.ConfigEffectHandler;
import com.adapty.p007ui.internal.store.DataLoadingEffectHandler;
import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.store.EffectHandler;
import com.adapty.p007ui.internal.store.EventDispatcherEffectHandler;
import com.adapty.p007ui.internal.store.FocusLossVerifier;
import com.adapty.p007ui.internal.store.JsEffectHandler;
import com.adapty.p007ui.internal.store.ListenerEffectHandler;
import com.adapty.p007ui.internal.store.ObserverModeEffectHandler;
import com.adapty.p007ui.internal.store.PurchaseEffectHandler;
import com.adapty.p007ui.internal.store.TimerCallbackScheduler;
import com.adapty.p007ui.internal.store.TimerEffectHandler;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.C12994s00;
import p000.C1389Uy;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u0007"}, m32050d2 = {"buildEffectHandlers", "", "Lcom/adapty/ui/internal/store/EffectHandler;", "vm", "Lcom/adapty/ui/internal/ui/FlowViewModel;", "args", "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowViewModelKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [s00] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    public static final List<EffectHandler> buildEffectHandlers(FlowViewModel flowViewModel, FlowViewModelArgs flowViewModelArgs) {
        ?? r0;
        List list;
        C1389Uy m34981z = AbstractC13426uh0.m34981z(flowViewModel);
        List m7484S = Uv2.m7484S(new JsEffectHandler(m34981z, flowViewModelArgs.getStateHandler()), new PurchaseEffectHandler(m34981z, flowViewModelArgs.getFlowKey(), new FlowViewModelKt$buildEffectHandlers$1(flowViewModel), new FlowViewModelKt$buildEffectHandlers$2(flowViewModel)), new ObserverModeEffectHandler(m34981z, flowViewModelArgs.getFlowKey()), new DataLoadingEffectHandler(m34981z, flowViewModelArgs.getFlowKey(), flowViewModelArgs.getMediaFetchService()), new ListenerEffectHandler(new FlowViewModelKt$buildEffectHandlers$3(flowViewModel)), new EventDispatcherEffectHandler(flowViewModel.getEventDispatcher()), new ConfigEffectHandler(flowViewModelArgs.getTextResolver()), new AnalyticsEffectHandler(flowViewModelArgs.getFlowKey()), new TimerEffectHandler(flowViewModelArgs.getCacheRepository()), new TimerCallbackScheduler(m34981z), new FocusLossVerifier(m34981z));
        Function1 extraEffectHandlerFactory = flowViewModelArgs.getExtraEffectHandlerFactory();
        if (extraEffectHandlerFactory == null || (list = (List) extraEffectHandlerFactory.invoke(m34981z)) == null) {
            r0 = C12994s00.f56619a;
        } else {
            List<Function2> list2 = list;
            r0 = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
            for (final Function2 function2 : list2) {
                r0.add(new EffectHandler() { // from class: com.adapty.ui.internal.ui.FlowViewModelKt$buildEffectHandlers$4$1
                    @Override // com.adapty.p007ui.internal.store.EffectHandler
                    public final void handle(Effect effect, Function1 function1) {
                        AbstractC10379bz0.m10865q(effect, "effect");
                        AbstractC10379bz0.m10865q(function1, "dispatch");
                        Function2.this.invoke(effect, function1);
                    }
                });
            }
        }
        return AbstractC8207tz.m34810f1(r0, m7484S);
    }
}
