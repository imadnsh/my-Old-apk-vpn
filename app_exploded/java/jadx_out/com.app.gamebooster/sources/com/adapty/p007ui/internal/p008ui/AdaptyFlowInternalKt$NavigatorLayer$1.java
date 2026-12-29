package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.element.Action;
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

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.AdaptyFlowInternalKt$NavigatorLayer$1", m28806f = "AdaptyFlowInternal.kt", m28807l = {632}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$NavigatorLayer$1 extends P32 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ NavigationEntry $entry;
    final /* synthetic */ EventDispatcher $eventDispatcher;
    final /* synthetic */ V31 $hasAppeared$delegate;
    final /* synthetic */ String $navId;
    final /* synthetic */ List<Action> $onDidAppear;
    final /* synthetic */ List<Action> $onWillAppear;
    final /* synthetic */ long $totalDuration;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$NavigatorLayer$1(EventDispatcher eventDispatcher, NavigationEntry navigationEntry, List<Action> list, Function1 function1, long j, String str, List<Action> list2, V31 v31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$eventDispatcher = eventDispatcher;
        this.$entry = navigationEntry;
        this.$onWillAppear = list;
        this.$dispatch = function1;
        this.$totalDuration = j;
        this.$navId = str;
        this.$onDidAppear = list2;
        this.$hasAppeared$delegate = v31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AdaptyFlowInternalKt$NavigatorLayer$1(this.$eventDispatcher, this.$entry, this.$onWillAppear, this.$dispatch, this.$totalDuration, this.$navId, this.$onDidAppear, this.$hasAppeared$delegate, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AdaptyFlowInternalKt$NavigatorLayer$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.$eventDispatcher.publishLifecycle(LifecyclePhase.WILL_APPEAR, this.$entry.getScreenInstanceId(), this.$entry.getTransitionId(), this.$entry.getEpoch());
            List<Action> list = this.$onWillAppear;
            if (list != null && !list.isEmpty()) {
                this.$dispatch.invoke(new Message.ActionsRequested(this.$onWillAppear, this.$entry));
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
        AdaptyFlowInternalKt.NavigatorLayer$lambda$17(this.$hasAppeared$delegate, true);
        this.$dispatch.invoke(new Message.NavigatorAppeared(this.$navId));
        this.$eventDispatcher.publishLifecycle(LifecyclePhase.DID_APPEAR, this.$entry.getScreenInstanceId(), this.$entry.getTransitionId(), this.$entry.getEpoch());
        List<Action> list2 = this.$onDidAppear;
        if (list2 != null && !list2.isEmpty()) {
            this.$dispatch.invoke(new Message.ActionsRequested(this.$onDidAppear, this.$entry));
        }
        return Ti2.f14964a;
    }
}
