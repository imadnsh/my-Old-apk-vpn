package com.adapty.p007ui.internal.script;

import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC13426uh0;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSStateMachine$initialize$4$1", m28806f = "JSStateMachine.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.NATIVE_PLAY_ASSET_TYPE_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "<anonymous>", "()V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSStateMachine$initialize$4$1 extends P32 implements Function1 {
    int label;
    final /* synthetic */ JSStateMachine this$0;

    @Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.script.JSStateMachine$initialize$4$1$1 */
    public static final class C22251 extends EI0 implements InterfaceC13254te0 {
        public static final C22251 INSTANCE = new C22251();

        public C22251() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            return "UI v4.0.2: WebView renderer died — re-setting up bridge functions";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSStateMachine$initialize$4$1(JSStateMachine jSStateMachine, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.this$0 = jSStateMachine;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new JSStateMachine$initialize$4$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
        return ((JSStateMachine$initialize$4$1) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            UtilsKt.log(AdaptyLogLevel.WARN, C22251.INSTANCE);
            InterfaceC13254te0 onEngineStateLost = this.this$0.getOnEngineStateLost();
            if (onEngineStateLost != null) {
                onEngineStateLost.invoke();
            }
            JSStateMachine jSStateMachine = this.this$0;
            this.label = 1;
            obj2 = jSStateMachine.setupBridgeFunctions(this);
            if (obj2 == enumC1281TG) {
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
