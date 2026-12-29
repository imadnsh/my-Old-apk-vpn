package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C10002Za0;
import p000.C11574jI1;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.TextFieldElement$toComposable$1$2$1", m28806f = "TextFieldElement.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TextFieldElement$toComposable$1$2$1 extends P32 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ String $focusId;
    final /* synthetic */ C10002Za0 $focusRequester;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldElement$toComposable$1$2$1(Function1 function1, C10002Za0 c10002Za0, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$dispatch = function1;
        this.$focusRequester = c10002Za0;
        this.$focusId = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        TextFieldElement$toComposable$1$2$1 textFieldElement$toComposable$1$2$1 = new TextFieldElement$toComposable$1$2$1(this.$dispatch, this.$focusRequester, this.$focusId, interfaceC8489yF);
        textFieldElement$toComposable$1$2$1.L$0 = obj;
        return textFieldElement$toComposable$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((TextFieldElement$toComposable$1$2$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object m34972o;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        try {
            m34972o = Boolean.valueOf(C10002Za0.m9008a(this.$focusRequester));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        String str = this.$focusId;
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            UtilsKt.log(AdaptyLogLevel.WARN, new TextFieldElement$toComposable$1$2$1$2$1(str, m31478a));
        }
        this.$dispatch.invoke(Message.FocusCommandConsumed.INSTANCE);
        return Ti2.f14964a;
    }
}
