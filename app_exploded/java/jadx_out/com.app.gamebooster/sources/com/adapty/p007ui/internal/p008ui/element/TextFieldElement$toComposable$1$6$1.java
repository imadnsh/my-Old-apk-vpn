package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC10427cG0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TextFieldElement$toComposable$1$6$1 extends EI0 implements Function1 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ NavigationEntry $screen;
    final /* synthetic */ TextFieldElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldElement$toComposable$1$6$1(TextFieldElement textFieldElement, Function1 function1, NavigationEntry navigationEntry) {
        super(1);
        this.this$0 = textFieldElement;
        this.$dispatch = function1;
        this.$screen = navigationEntry;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((InterfaceC10427cG0) obj);
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC10427cG0 interfaceC10427cG0) {
        AbstractC10379bz0.m10865q(interfaceC10427cG0, "$this$KeyboardActions");
        if (this.this$0.getSubmitActions$adapty_ui_release().isEmpty()) {
            this.$dispatch.invoke(new Message.JSCallback.ChangeFocus(null));
        } else {
            this.$dispatch.invoke(new Message.ActionsRequested(this.this$0.getSubmitActions$adapty_ui_release(), this.$screen));
        }
    }
}
