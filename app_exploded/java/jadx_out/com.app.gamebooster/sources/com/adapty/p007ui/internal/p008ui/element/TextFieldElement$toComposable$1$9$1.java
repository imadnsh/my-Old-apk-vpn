package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.EnumC10797eb0;
import p000.InterfaceC10634db0;
import p000.Ti2;
import p000.V31;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TextFieldElement$toComposable$1$9$1 extends EI0 implements Function1 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ V31 $hadFocus$delegate;
    final /* synthetic */ V31 $isFieldFocused$delegate;
    final /* synthetic */ TextFieldElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldElement$toComposable$1$9$1(TextFieldElement textFieldElement, Function1 function1, V31 v31, V31 v312) {
        super(1);
        this.this$0 = textFieldElement;
        this.$dispatch = function1;
        this.$isFieldFocused$delegate = v31;
        this.$hadFocus$delegate = v312;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((InterfaceC10634db0) obj);
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC10634db0 interfaceC10634db0) {
        boolean invoke$lambda$6;
        AbstractC10379bz0.m10865q(interfaceC10634db0, "focusState");
        EnumC10797eb0 enumC10797eb0 = (EnumC10797eb0) interfaceC10634db0;
        TextFieldElement$toComposable$1.invoke$lambda$18(this.$isFieldFocused$delegate, enumC10797eb0.m29161a());
        String focusId$adapty_ui_release = this.this$0.getBaseProps().getFocusId$adapty_ui_release();
        if (enumC10797eb0.m29161a() && focusId$adapty_ui_release != null) {
            this.$dispatch.invoke(new Message.FocusChanged(focusId$adapty_ui_release));
        } else if (!enumC10797eb0.m29161a()) {
            invoke$lambda$6 = TextFieldElement$toComposable$1.invoke$lambda$6(this.$hadFocus$delegate);
            if (invoke$lambda$6 && focusId$adapty_ui_release != null) {
                this.$dispatch.invoke(new Message.FocusLost(focusId$adapty_ui_release));
            }
        }
        TextFieldElement$toComposable$1.invoke$lambda$7(this.$hadFocus$delegate, enumC10797eb0.m29161a());
    }
}
