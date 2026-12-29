package com.unity3d.ads.adplayer;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer", m28806f = "AndroidEmbeddableWebViewAdPlayer.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_VISIBLE_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.CREATIVE_TRIGGERED_REDIRECT_VALUE, Sdk.SDKMetric.SDKMetricType.DNS_OVER_HTTP_FLOW_VALUE}, m28808m = "destroy")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidEmbeddableWebViewAdPlayer$destroy$1 extends AbstractC0017AF {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidEmbeddableWebViewAdPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidEmbeddableWebViewAdPlayer$destroy$1(AndroidEmbeddableWebViewAdPlayer androidEmbeddableWebViewAdPlayer, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = androidEmbeddableWebViewAdPlayer;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.destroy(this);
    }
}
