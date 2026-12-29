package com.adapty.p007ui.internal.script;

import com.adapty.p007ui.internal.script.JSEngineAndroidx;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSEngineAndroidx$Companion", m28806f = "JSEngineAndroidx.kt", m28807l = {Sdk.SDKError.Reason.GENERATE_JSON_DATA_ERROR_VALUE, Sdk.SDKMetric.SDKMetricType.INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE}, m28808m = "reconnectSandbox")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineAndroidx$Companion$reconnectSandbox$1 extends AbstractC0017AF {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JSEngineAndroidx.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSEngineAndroidx$Companion$reconnectSandbox$1(JSEngineAndroidx.Companion companion, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = companion;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.reconnectSandbox(null, 0L, this);
    }
}
