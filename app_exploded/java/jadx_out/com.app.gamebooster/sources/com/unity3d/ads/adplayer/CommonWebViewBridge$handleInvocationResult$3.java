package com.unity3d.ads.adplayer;

import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.log.Logger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.A90;
import p000.AbstractC10949fW0;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$3", m28806f = "CommonWebViewBridge.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "Lcom/unity3d/ads/adplayer/model/WebViewEvent;", "", "e", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CommonWebViewBridge$handleInvocationResult$3 extends P32 implements InterfaceC9040He0 {
    final /* synthetic */ Invocation $invocation;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommonWebViewBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonWebViewBridge$handleInvocationResult$3(CommonWebViewBridge commonWebViewBridge, Invocation invocation, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.this$0 = commonWebViewBridge;
        this.$invocation = invocation;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
        CommonWebViewBridge$handleInvocationResult$3 commonWebViewBridge$handleInvocationResult$3 = new CommonWebViewBridge$handleInvocationResult$3(this.this$0, this.$invocation, interfaceC8489yF);
        commonWebViewBridge$handleInvocationResult$3.L$0 = th;
        return commonWebViewBridge$handleInvocationResult$3.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Logger logger;
        SendDiagnosticEvent sendDiagnosticEvent;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        Throwable th = (Throwable) this.L$0;
        logger = this.this$0.logger;
        logger.error("Error delivering flow event", th);
        sendDiagnosticEvent = this.this$0.sendDiagnosticEvent;
        String message = th.getMessage();
        if (message == null) {
            message = th.getClass().getSimpleName();
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_webview_invocation_error", (Double) null, AbstractC10949fW0.m29437j0(new Pair("reason_debug", message), new Pair("webview_invocation", this.$invocation.getLocation())), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 250, (Object) null);
        return Ti2.f14964a;
    }
}
