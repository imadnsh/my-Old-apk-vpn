package com.adapty.p007ui.internal.script;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.script.JSStateHandler", m28806f = "JSStateHandler.kt", m28807l = {TelnetCommand.EOR}, m28808m = "checkSetterExists")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSStateHandler$checkSetterExists$1 extends AbstractC0017AF {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ JSStateHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSStateHandler$checkSetterExists$1(JSStateHandler jSStateHandler, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = jSStateHandler;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object checkSetterExists;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        checkSetterExists = this.this$0.checkSetterExists(null, this);
        return checkSetterExists;
    }
}
