package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdViewerLoadData;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.YE1;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$invoke$2$loadEvent$1", m28806f = "AndroidRecoverAdPlayer.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.CREATIVE_TRIGGERED_REDIRECT_VALUE, Sdk.SDKMetric.SDKMetricType.DNS_OVER_HTTP_FLOW_VALUE, Sdk.SDKMetric.SDKMetricType.DEEPLINK_OPEN_ATTEMPTED_VALUE, Sdk.SDKMetric.SDKMetricType.ILRD_SUBSCRIPTION_RESULT_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/adplayer/model/LoadEvent;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/adplayer/model/LoadEvent;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidRecoverAdPlayer$invoke$2$loadEvent$1 extends P32 implements Function2 {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ InterfaceC1218SG $adPlayerScope;
    final /* synthetic */ AdViewerLoadData $loadData;
    final /* synthetic */ YE1 $newContainer;
    final /* synthetic */ YE1 $newPlayer;
    Object L$0;
    int label;
    final /* synthetic */ AndroidRecoverAdPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidRecoverAdPlayer$invoke$2$loadEvent$1(AdObject adObject, InterfaceC1218SG interfaceC1218SG, AndroidRecoverAdPlayer androidRecoverAdPlayer, YE1 ye1, YE1 ye12, AdViewerLoadData adViewerLoadData, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$adObject = adObject;
        this.$adPlayerScope = interfaceC1218SG;
        this.this$0 = androidRecoverAdPlayer;
        this.$newContainer = ye1;
        this.$newPlayer = ye12;
        this.$loadData = adViewerLoadData;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidRecoverAdPlayer$invoke$2$loadEvent$1(this.$adObject, this.$adPlayerScope, this.this$0, this.$newContainer, this.$newPlayer, this.$loadData, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidRecoverAdPlayer$invoke$2$loadEvent$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        if (r11 == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        if (r11 == r0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d8 A[RETURN] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r10.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L33
            if (r1 == r5) goto L2f
            if (r1 == r4) goto L27
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            p000.AbstractC13426uh0.m34954S(r11)
            return r11
        L16:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1e:
            java.lang.Object r1 = r10.L$0
            com.unity3d.ads.adplayer.AdPlayer r1 = (com.unity3d.ads.adplayer.AdPlayer) r1
            p000.AbstractC13426uh0.m34954S(r11)
            goto Lc8
        L27:
            java.lang.Object r1 = r10.L$0
            com.unity3d.ads.adplayer.WebViewContainer r1 = (com.unity3d.ads.adplayer.WebViewContainer) r1
            p000.AbstractC13426uh0.m34954S(r11)
            goto L7a
        L2f:
            p000.AbstractC13426uh0.m34954S(r11)
            goto L60
        L33:
            p000.AbstractC13426uh0.m34954S(r11)
            com.unity3d.ads.core.data.model.AdObject r11 = r10.$adObject
            SG r1 = r10.$adPlayerScope
            com.unity3d.ads.core.data.model.CoroutineOpportunity r6 = new com.unity3d.ads.core.data.model.CoroutineOpportunity
            com.unity3d.ads.core.data.model.AdObject r7 = r10.$adObject
            us r7 = r7.getOpportunityId()
            r6.<init>(r7)
            uF r1 = p000.AbstractC1676ZI.m8913M(r1, r6)
            r11.setAdScope(r1)
            com.unity3d.ads.core.domain.AndroidRecoverAdPlayer r11 = r10.this$0
            com.unity3d.ads.core.domain.GetWebViewContainerUseCase r11 = com.unity3d.ads.core.domain.AndroidRecoverAdPlayer.access$getGetWebViewContainerUseCase$p(r11)
            SG r1 = r10.$adPlayerScope
            com.unity3d.ads.core.data.model.AdObject r6 = r10.$adObject
            r10.label = r5
            java.lang.Object r11 = r11.invoke(r1, r6, r10)
            if (r11 != r0) goto L60
            goto Ld7
        L60:
            r1 = r11
            com.unity3d.ads.adplayer.WebViewContainer r1 = (com.unity3d.ads.adplayer.WebViewContainer) r1
            YE1 r11 = r10.$newContainer
            r11.f18428a = r1
            com.unity3d.ads.core.domain.AndroidRecoverAdPlayer r11 = r10.this$0
            com.unity3d.ads.core.domain.GetWebViewBridgeUseCase r11 = com.unity3d.ads.core.domain.AndroidRecoverAdPlayer.access$getGetWebViewBridge$p(r11)
            SG r5 = r10.$adPlayerScope
            r10.L$0 = r1
            r10.label = r4
            java.lang.Object r11 = r11.invoke(r1, r5, r10)
            if (r11 != r0) goto L7a
            goto Ld7
        L7a:
            com.unity3d.ads.adplayer.WebViewBridge r11 = (com.unity3d.ads.adplayer.WebViewBridge) r11
            com.unity3d.ads.core.domain.AndroidRecoverAdPlayer r4 = r10.this$0
            com.unity3d.ads.core.domain.GetAdPlayer r4 = com.unity3d.ads.core.domain.AndroidRecoverAdPlayer.access$getGetAdPlayer$p(r4)
            com.unity3d.ads.core.data.model.AdObject r5 = r10.$adObject
            jT r6 = r5.getAdType()
            com.unity3d.ads.adplayer.AdPlayer r4 = r4.invoke(r11, r1, r5, r6)
            YE1 r5 = r10.$newPlayer
            r5.f18428a = r4
            com.unity3d.ads.core.data.model.AdObject r5 = r10.$adObject
            r5.setAdPlayer(r4)
            com.unity3d.ads.core.domain.AndroidRecoverAdPlayer r5 = r10.this$0
            com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer r5 = com.unity3d.ads.core.domain.AndroidRecoverAdPlayer.access$getGetHandleInvocationsFromAdViewer$p(r5)
            com.unity3d.ads.core.data.model.AdViewerLoadData r6 = r10.$loadData
            java.lang.String r6 = r6.getAdData()
            com.unity3d.ads.core.data.model.AdViewerLoadData r7 = r10.$loadData
            java.lang.String r7 = r7.getImpressionConfiguration()
            com.unity3d.ads.core.data.model.AdViewerLoadData r8 = r10.$loadData
            java.lang.String r8 = r8.getAdDataRefreshToken()
            com.unity3d.ads.core.data.model.AdObject r9 = r10.$adObject
            java.util.Map r5 = r5.invoke(r6, r8, r7, r9)
            r11.setExposedFunctions(r5)
            com.unity3d.ads.core.data.model.AdViewerLoadData r11 = r10.$loadData
            java.lang.String r11 = r11.getWebViewUrl()
            r10.L$0 = r4
            r10.label = r3
            java.lang.Object r11 = r1.loadUrl(r11, r10)
            if (r11 != r0) goto Lc7
            goto Ld7
        Lc7:
            r1 = r4
        Lc8:
            y90 r11 = r1.getOnLoadEvent()
            r1 = 0
            r10.L$0 = r1
            r10.label = r2
            java.lang.Object r11 = p000.C90.m1080c0(r11, r10)
            if (r11 != r0) goto Ld8
        Ld7:
            return r0
        Ld8:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$invoke$2$loadEvent$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
