package com.adapty.p007ui.internal.utils;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.script.StateHandler;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.utils.UtilsKt$initializeFlowStateAsync$1", m28806f = "utils.kt", m28807l = {153}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "<anonymous>", "()V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UtilsKt$initializeFlowStateAsync$1 extends P32 implements Function1 {
    final /* synthetic */ String $sdkEnvJson;
    final /* synthetic */ String $sdkProductsJson;
    final /* synthetic */ StateHandler $this_initializeFlowStateAsync;
    final /* synthetic */ AdaptyUI.FlowConfiguration $viewConfiguration;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$initializeFlowStateAsync$1(StateHandler stateHandler, AdaptyUI.FlowConfiguration flowConfiguration, String str, String str2, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.$this_initializeFlowStateAsync = stateHandler;
        this.$viewConfiguration = flowConfiguration;
        this.$sdkEnvJson = str;
        this.$sdkProductsJson = str2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new UtilsKt$initializeFlowStateAsync$1(this.$this_initializeFlowStateAsync, this.$viewConfiguration, this.$sdkEnvJson, this.$sdkProductsJson, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
        return ((UtilsKt$initializeFlowStateAsync$1) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            StateHandler stateHandler = this.$this_initializeFlowStateAsync;
            AdaptyUI.FlowConfiguration flowConfiguration = this.$viewConfiguration;
            String str = this.$sdkEnvJson;
            String str2 = this.$sdkProductsJson;
            this.label = 1;
            if (UtilsKt.initializeFlowState(stateHandler, flowConfiguration, str, str2, this) == enumC1281TG) {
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
