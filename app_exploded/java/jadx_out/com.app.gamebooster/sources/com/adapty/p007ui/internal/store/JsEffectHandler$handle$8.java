package com.adapty.p007ui.internal.store;

import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.p007ui.internal.script.StateHandler;
import com.adapty.p007ui.internal.store.Effect;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.GV0;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.store.JsEffectHandler$handle$8", m28806f = "JsEffectHandler.kt", m28807l = {69}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class JsEffectHandler$handle$8 extends P32 implements Function2 {
    final /* synthetic */ Effect $effect;
    int label;
    final /* synthetic */ JsEffectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsEffectHandler$handle$8(JsEffectHandler jsEffectHandler, Effect effect, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = jsEffectHandler;
        this.$effect = effect;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new JsEffectHandler$handle$8(this.this$0, this.$effect, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((JsEffectHandler$handle$8) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        StateHandler stateHandler;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            Effect effect = this.$effect;
            GV0 gv0 = new GV0();
            Effect.InvokeJSPermissionCallback invokeJSPermissionCallback = (Effect.InvokeJSPermissionCallback) effect;
            gv0.put(AdaptyUiEventListener.PERMISSION, invokeJSPermissionCallback.getPermission());
            if (invokeJSPermissionCallback.getCustomArgs() != null) {
                gv0.put("customArgs", invokeJSPermissionCallback.getCustomArgs());
            }
            gv0.put("result", Boolean.valueOf(invokeJSPermissionCallback.getGranted()));
            gv0.put("detailResult", invokeJSPermissionCallback.getDetailResult());
            GV0 m2639b = gv0.m2639b();
            stateHandler = this.this$0.stateHandler;
            String callbackId = ((Effect.InvokeJSPermissionCallback) this.$effect).getCallbackId();
            this.label = 1;
            if (stateHandler.invokePermissionCallback(callbackId, m2639b, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
