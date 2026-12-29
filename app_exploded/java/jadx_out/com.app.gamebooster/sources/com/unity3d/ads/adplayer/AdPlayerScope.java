package com.unity3d.ads.adplayer;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC1676ZI;
import p000.InterfaceC0481HG;
import p000.InterfaceC0823MG;
import p000.InterfaceC1218SG;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/AdPlayerScope;", "LSG;", "LKG;", "defaultDispatcher", "LMG;", "sdkErrorHandler", "<init>", "(LKG;LMG;)V", "LKG;", "LMG;", "LHG;", "getCoroutineContext", "()LHG;", "coroutineContext", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdPlayerScope implements InterfaceC1218SG {
    private final /* synthetic */ InterfaceC1218SG $$delegate_0;
    private final AbstractC0685KG defaultDispatcher;
    private final InterfaceC0823MG sdkErrorHandler;

    public AdPlayerScope(AbstractC0685KG abstractC0685KG, InterfaceC0823MG interfaceC0823MG) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "defaultDispatcher");
        AbstractC10379bz0.m10865q(interfaceC0823MG, "sdkErrorHandler");
        this.$$delegate_0 = AbstractC1676ZI.m8923b(abstractC0685KG.plus(interfaceC0823MG));
        this.defaultDispatcher = abstractC0685KG;
        this.sdkErrorHandler = interfaceC0823MG;
    }

    @Override // p000.InterfaceC1218SG
    public InterfaceC0481HG getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }
}
