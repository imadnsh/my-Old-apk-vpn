package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ButtonElement$toComposable$1$1$1$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ NavigationEntry $screen;
    final /* synthetic */ ButtonElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonElement$toComposable$1$1$1$1(Function1 function1, ButtonElement buttonElement, NavigationEntry navigationEntry) {
        super(0);
        this.$dispatch = function1;
        this.this$0 = buttonElement;
        this.$screen = navigationEntry;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36555invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36555invoke() {
        this.$dispatch.invoke(new Message.ActionsRequested(this.this$0.getActions$adapty_ui_release(), this.$screen));
    }
}
