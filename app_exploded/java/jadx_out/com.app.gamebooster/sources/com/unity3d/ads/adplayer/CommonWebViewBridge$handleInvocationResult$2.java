package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.C10319bf0;
import p000.InterfaceC8489yF;

@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public /* synthetic */ class CommonWebViewBridge$handleInvocationResult$2 extends C10319bf0 implements Function2 {
    public CommonWebViewBridge$handleInvocationResult$2(Object obj) {
        super(2, 0, CommonWebViewBridge.class, obj, "sendEvent", "sendEvent(Lcom/unity3d/ads/adplayer/model/WebViewEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(WebViewEvent webViewEvent, InterfaceC8489yF interfaceC8489yF) {
        return ((CommonWebViewBridge) this.receiver).sendEvent(webViewEvent, interfaceC8489yF);
    }
}
