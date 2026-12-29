package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$NavigatorLayer$4 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ List<Action> $bgActions;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ NavigationEntry $entry;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$NavigatorLayer$4(Function1 function1, List<Action> list, NavigationEntry navigationEntry) {
        super(0);
        this.$dispatch = function1;
        this.$bgActions = list;
        this.$entry = navigationEntry;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36476invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36476invoke() {
        this.$dispatch.invoke(new Message.ActionsRequested(this.$bgActions, this.$entry));
    }
}
