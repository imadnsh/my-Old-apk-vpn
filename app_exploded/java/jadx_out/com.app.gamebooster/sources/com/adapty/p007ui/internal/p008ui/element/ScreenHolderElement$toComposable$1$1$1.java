package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.AdaptyFlowInternalKt;
import com.adapty.p007ui.internal.p008ui.LifecycleEvent;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.event.EventDispatcher;
import com.adapty.p007ui.internal.p008ui.event.LifecyclePhase;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.FB1;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.V31;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.ScreenHolderElement$toComposable$1$1$1", m28806f = "ScreenHolderElement.kt", m28807l = {Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ScreenHolderElement$toComposable$1$1$1 extends P32 implements Function2 {
    final /* synthetic */ NavigationEntry $capturedPrevEntry;
    final /* synthetic */ V31 $currentEntry$delegate;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ EventDispatcher $eventDispatcher;
    final /* synthetic */ V31 $isTransitioning$delegate;
    final /* synthetic */ AdaptyUI.FlowConfiguration.NavigatorConfig $navigatorConfig;
    final /* synthetic */ V31 $previousEntry$delegate;
    final /* synthetic */ AdaptyUI.FlowConfiguration.ScreenBundle $screenBundle;
    final /* synthetic */ long $totalDuration;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenHolderElement$toComposable$1$1$1(NavigationEntry navigationEntry, EventDispatcher eventDispatcher, AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig, AdaptyUI.FlowConfiguration.ScreenBundle screenBundle, long j, V31 v31, Function1 function1, V31 v312, V31 v313, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$capturedPrevEntry = navigationEntry;
        this.$eventDispatcher = eventDispatcher;
        this.$navigatorConfig = navigatorConfig;
        this.$screenBundle = screenBundle;
        this.$totalDuration = j;
        this.$currentEntry$delegate = v31;
        this.$dispatch = function1;
        this.$isTransitioning$delegate = v312;
        this.$previousEntry$delegate = v313;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new ScreenHolderElement$toComposable$1$1$1(this.$capturedPrevEntry, this.$eventDispatcher, this.$navigatorConfig, this.$screenBundle, this.$totalDuration, this.$currentEntry$delegate, this.$dispatch, this.$isTransitioning$delegate, this.$previousEntry$delegate, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((ScreenHolderElement$toComposable$1$1$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        NavigationEntry invoke$lambda$4;
        NavigationEntry invoke$lambda$42;
        NavigationEntry invoke$lambda$43;
        NavigationEntry invoke$lambda$44;
        NavigationEntry invoke$lambda$45;
        NavigationEntry invoke$lambda$46;
        NavigationEntry invoke$lambda$47;
        NavigationEntry invoke$lambda$48;
        NavigationEntry invoke$lambda$49;
        NavigationEntry invoke$lambda$410;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            NavigationEntry navigationEntry = this.$capturedPrevEntry;
            if (navigationEntry != null) {
                this.$eventDispatcher.publishLifecycle(LifecyclePhase.WILL_DISAPPEAR, navigationEntry.getScreenInstanceId(), navigationEntry.getTransitionId(), navigationEntry.getEpoch());
            }
            EventDispatcher eventDispatcher = this.$eventDispatcher;
            LifecyclePhase lifecyclePhase = LifecyclePhase.WILL_APPEAR;
            invoke$lambda$4 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
            String screenInstanceId = invoke$lambda$4.getScreenInstanceId();
            invoke$lambda$42 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
            String transitionId = invoke$lambda$42.getTransitionId();
            invoke$lambda$43 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
            eventDispatcher.publishLifecycle(lifecyclePhase, screenInstanceId, transitionId, invoke$lambda$43.getEpoch());
            AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig = this.$navigatorConfig;
            if (navigatorConfig != null) {
                NavigationEntry navigationEntry2 = this.$capturedPrevEntry;
                if (navigationEntry2 != null) {
                    AdaptyUI.FlowConfiguration.ScreenBundle screenBundle = this.$screenBundle;
                    Function1 function1 = this.$dispatch;
                    List<Action> resolveScreenLifecycle = AdaptyFlowInternalKt.resolveScreenLifecycle(LifecycleEvent.WILL_DISAPPEAR, navigationEntry2, screenBundle, navigatorConfig);
                    if (resolveScreenLifecycle != null) {
                        if (resolveScreenLifecycle.isEmpty()) {
                            resolveScreenLifecycle = null;
                        }
                        if (resolveScreenLifecycle != null) {
                            function1.invoke(new Message.ActionsRequested(resolveScreenLifecycle, navigationEntry2));
                        }
                    }
                }
                LifecycleEvent lifecycleEvent = LifecycleEvent.WILL_APPEAR;
                invoke$lambda$44 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
                List<Action> resolveScreenLifecycle2 = AdaptyFlowInternalKt.resolveScreenLifecycle(lifecycleEvent, invoke$lambda$44, this.$screenBundle, this.$navigatorConfig);
                if (resolveScreenLifecycle2 != null) {
                    if (resolveScreenLifecycle2.isEmpty()) {
                        resolveScreenLifecycle2 = null;
                    }
                    if (resolveScreenLifecycle2 != null) {
                        Function1 function12 = this.$dispatch;
                        invoke$lambda$45 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
                        function12.invoke(new Message.ActionsRequested(resolveScreenLifecycle2, invoke$lambda$45));
                    }
                }
            }
            long j = this.$totalDuration;
            if (j > 0) {
                this.label = 1;
                if (FB1.m2152Y(j, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        NavigationEntry navigationEntry3 = this.$capturedPrevEntry;
        if (navigationEntry3 != null) {
            this.$eventDispatcher.publishLifecycle(LifecyclePhase.DID_DISAPPEAR, navigationEntry3.getScreenInstanceId(), navigationEntry3.getTransitionId(), navigationEntry3.getEpoch());
        }
        EventDispatcher eventDispatcher2 = this.$eventDispatcher;
        LifecyclePhase lifecyclePhase2 = LifecyclePhase.DID_APPEAR;
        invoke$lambda$46 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
        String screenInstanceId2 = invoke$lambda$46.getScreenInstanceId();
        invoke$lambda$47 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
        String transitionId2 = invoke$lambda$47.getTransitionId();
        invoke$lambda$48 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
        eventDispatcher2.publishLifecycle(lifecyclePhase2, screenInstanceId2, transitionId2, invoke$lambda$48.getEpoch());
        AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig2 = this.$navigatorConfig;
        if (navigatorConfig2 != null) {
            NavigationEntry navigationEntry4 = this.$capturedPrevEntry;
            if (navigationEntry4 != null) {
                AdaptyUI.FlowConfiguration.ScreenBundle screenBundle2 = this.$screenBundle;
                Function1 function13 = this.$dispatch;
                List<Action> resolveScreenLifecycle3 = AdaptyFlowInternalKt.resolveScreenLifecycle(LifecycleEvent.DID_DISAPPEAR, navigationEntry4, screenBundle2, navigatorConfig2);
                if (resolveScreenLifecycle3 != null) {
                    if (resolveScreenLifecycle3.isEmpty()) {
                        resolveScreenLifecycle3 = null;
                    }
                    if (resolveScreenLifecycle3 != null) {
                        function13.invoke(new Message.ActionsRequested(resolveScreenLifecycle3, navigationEntry4));
                    }
                }
            }
            LifecycleEvent lifecycleEvent2 = LifecycleEvent.DID_APPEAR;
            invoke$lambda$49 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
            List<Action> resolveScreenLifecycle4 = AdaptyFlowInternalKt.resolveScreenLifecycle(lifecycleEvent2, invoke$lambda$49, this.$screenBundle, this.$navigatorConfig);
            if (resolveScreenLifecycle4 != null) {
                if (resolveScreenLifecycle4.isEmpty()) {
                    resolveScreenLifecycle4 = null;
                }
                if (resolveScreenLifecycle4 != null) {
                    Function1 function14 = this.$dispatch;
                    invoke$lambda$410 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
                    function14.invoke(new Message.ActionsRequested(resolveScreenLifecycle4, invoke$lambda$410));
                }
            }
        }
        ScreenHolderElement$toComposable$1.invoke$lambda$8(this.$isTransitioning$delegate, false);
        this.$previousEntry$delegate.setValue(null);
        return Ti2.f14964a;
    }
}
