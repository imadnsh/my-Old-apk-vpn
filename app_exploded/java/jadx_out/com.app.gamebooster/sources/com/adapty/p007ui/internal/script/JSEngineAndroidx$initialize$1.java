package com.adapty.p007ui.internal.script;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSEngineAndroidx", m28806f = "JSEngineAndroidx.kt", m28807l = {Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, Sdk.SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE}, m28808m = "initialize")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineAndroidx$initialize$1 extends AbstractC0017AF {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JSEngineAndroidx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSEngineAndroidx$initialize$1(JSEngineAndroidx jSEngineAndroidx, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = jSEngineAndroidx;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.initialize(this);
    }
}
