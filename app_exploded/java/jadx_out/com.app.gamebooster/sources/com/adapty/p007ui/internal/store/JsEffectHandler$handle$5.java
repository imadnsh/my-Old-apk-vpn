package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.internal.script.StateHandler;
import com.adapty.p007ui.internal.store.Effect;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10949fW0;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.store.JsEffectHandler$handle$5", m28806f = "JsEffectHandler.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class JsEffectHandler$handle$5 extends P32 implements Function2 {
    final /* synthetic */ Effect $effect;
    int label;
    final /* synthetic */ JsEffectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsEffectHandler$handle$5(JsEffectHandler jsEffectHandler, Effect effect, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = jsEffectHandler;
        this.$effect = effect;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new JsEffectHandler$handle$5(this.this$0, this.$effect, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((JsEffectHandler$handle$5) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        StateHandler stateHandler;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            stateHandler = this.this$0.stateHandler;
            String callbackId = ((Effect.InvokeJSPurchaseCallback) this.$effect).getCallbackId();
            Map<String, ? extends Object> m29437j0 = AbstractC10949fW0.m29437j0(new Pair(InAppPurchaseMetaData.KEY_PRODUCT_ID, ((Effect.InvokeJSPurchaseCallback) this.$effect).getProductId()), new Pair("result", ((Effect.InvokeJSPurchaseCallback) this.$effect).getResult()));
            this.label = 1;
            if (stateHandler.invokePurchaseCallback(callbackId, m29437j0, this) == enumC1281TG) {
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
