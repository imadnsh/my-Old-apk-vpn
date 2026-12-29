package com.adapty.p007ui.internal.script;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSStateMachine", m28806f = "JSStateMachine.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.AD_UNPLAYED_AT_CLEANUP_VALUE}, m28808m = "reset")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSStateMachine$reset$1 extends AbstractC0017AF {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JSStateMachine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSStateMachine$reset$1(JSStateMachine jSStateMachine, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = jSStateMachine;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.reset(this);
    }
}
