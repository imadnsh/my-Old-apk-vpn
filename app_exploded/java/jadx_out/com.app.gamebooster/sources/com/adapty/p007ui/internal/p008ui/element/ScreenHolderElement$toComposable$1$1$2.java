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
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.V31;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.ScreenHolderElement$toComposable$1$1$2", m28806f = "ScreenHolderElement.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ScreenHolderElement$toComposable$1$1$2 extends P32 implements Function2 {
    final /* synthetic */ NavigationEntry $capturedPrevEntry;
    final /* synthetic */ V31 $currentEntry$delegate;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ EventDispatcher $eventDispatcher;
    final /* synthetic */ AdaptyUI.FlowConfiguration.NavigatorConfig $navigatorConfig;
    final /* synthetic */ V31 $previousEntry$delegate;
    final /* synthetic */ AdaptyUI.FlowConfiguration.ScreenBundle $screenBundle;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenHolderElement$toComposable$1$1$2(EventDispatcher eventDispatcher, NavigationEntry navigationEntry, AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig, AdaptyUI.FlowConfiguration.ScreenBundle screenBundle, V31 v31, Function1 function1, V31 v312, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$eventDispatcher = eventDispatcher;
        this.$capturedPrevEntry = navigationEntry;
        this.$navigatorConfig = navigatorConfig;
        this.$screenBundle = screenBundle;
        this.$currentEntry$delegate = v31;
        this.$dispatch = function1;
        this.$previousEntry$delegate = v312;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new ScreenHolderElement$toComposable$1$1$2(this.$eventDispatcher, this.$capturedPrevEntry, this.$navigatorConfig, this.$screenBundle, this.$currentEntry$delegate, this.$dispatch, this.$previousEntry$delegate, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((ScreenHolderElement$toComposable$1$1$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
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
        List<Action> resolveScreenLifecycle;
        NavigationEntry invoke$lambda$49;
        NavigationEntry invoke$lambda$410;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        this.$eventDispatcher.publishLifecycle(LifecyclePhase.WILL_DISAPPEAR, this.$capturedPrevEntry.getScreenInstanceId(), this.$capturedPrevEntry.getTransitionId(), this.$capturedPrevEntry.getEpoch());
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
            List<Action> resolveScreenLifecycle2 = AdaptyFlowInternalKt.resolveScreenLifecycle(LifecycleEvent.WILL_DISAPPEAR, this.$capturedPrevEntry, this.$screenBundle, navigatorConfig);
            if (resolveScreenLifecycle2 != null) {
                if (resolveScreenLifecycle2.isEmpty()) {
                    resolveScreenLifecycle2 = null;
                }
                if (resolveScreenLifecycle2 != null) {
                    this.$dispatch.invoke(new Message.ActionsRequested(resolveScreenLifecycle2, this.$capturedPrevEntry));
                }
            }
            LifecycleEvent lifecycleEvent = LifecycleEvent.WILL_APPEAR;
            invoke$lambda$49 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
            List<Action> resolveScreenLifecycle3 = AdaptyFlowInternalKt.resolveScreenLifecycle(lifecycleEvent, invoke$lambda$49, this.$screenBundle, this.$navigatorConfig);
            if (resolveScreenLifecycle3 != null) {
                if (resolveScreenLifecycle3.isEmpty()) {
                    resolveScreenLifecycle3 = null;
                }
                if (resolveScreenLifecycle3 != null) {
                    Function1 function1 = this.$dispatch;
                    invoke$lambda$410 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
                    function1.invoke(new Message.ActionsRequested(resolveScreenLifecycle3, invoke$lambda$410));
                }
            }
        }
        this.$eventDispatcher.publishLifecycle(LifecyclePhase.DID_DISAPPEAR, this.$capturedPrevEntry.getScreenInstanceId(), this.$capturedPrevEntry.getTransitionId(), this.$capturedPrevEntry.getEpoch());
        AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig2 = this.$navigatorConfig;
        if (navigatorConfig2 != null && (resolveScreenLifecycle = AdaptyFlowInternalKt.resolveScreenLifecycle(LifecycleEvent.DID_DISAPPEAR, this.$capturedPrevEntry, this.$screenBundle, navigatorConfig2)) != null) {
            if (resolveScreenLifecycle.isEmpty()) {
                resolveScreenLifecycle = null;
            }
            if (resolveScreenLifecycle != null) {
                this.$dispatch.invoke(new Message.ActionsRequested(resolveScreenLifecycle, this.$capturedPrevEntry));
            }
        }
        EventDispatcher eventDispatcher2 = this.$eventDispatcher;
        LifecyclePhase lifecyclePhase2 = LifecyclePhase.DID_APPEAR;
        invoke$lambda$44 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
        String screenInstanceId2 = invoke$lambda$44.getScreenInstanceId();
        invoke$lambda$45 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
        String transitionId2 = invoke$lambda$45.getTransitionId();
        invoke$lambda$46 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
        eventDispatcher2.publishLifecycle(lifecyclePhase2, screenInstanceId2, transitionId2, invoke$lambda$46.getEpoch());
        if (this.$navigatorConfig != null) {
            LifecycleEvent lifecycleEvent2 = LifecycleEvent.DID_APPEAR;
            invoke$lambda$47 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
            List<Action> resolveScreenLifecycle4 = AdaptyFlowInternalKt.resolveScreenLifecycle(lifecycleEvent2, invoke$lambda$47, this.$screenBundle, this.$navigatorConfig);
            if (resolveScreenLifecycle4 != null) {
                if (resolveScreenLifecycle4.isEmpty()) {
                    resolveScreenLifecycle4 = null;
                }
                if (resolveScreenLifecycle4 != null) {
                    Function1 function12 = this.$dispatch;
                    invoke$lambda$48 = ScreenHolderElement$toComposable$1.invoke$lambda$4(this.$currentEntry$delegate);
                    function12.invoke(new Message.ActionsRequested(resolveScreenLifecycle4, invoke$lambda$48));
                }
            }
        }
        this.$previousEntry$delegate.setValue(null);
        return Ti2.f14964a;
    }
}
