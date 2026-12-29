package com.adapty.p007ui.internal.script;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSEngineAndroidx", m28806f = "JSEngineAndroidx.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_APP_OPENED_VALUE, Sdk.SDKMetric.SDKMetricType.AD_UNPLAYED_AT_CLEANUP_VALUE}, m28808m = "withSandboxRecovery")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineAndroidx$withSandboxRecovery$1<T> extends AbstractC0017AF {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JSEngineAndroidx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSEngineAndroidx$withSandboxRecovery$1(JSEngineAndroidx jSEngineAndroidx, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = jSEngineAndroidx;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object withSandboxRecovery;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        withSandboxRecovery = this.this$0.withSandboxRecovery(null, null, null, this);
        return withSandboxRecovery;
    }
}
