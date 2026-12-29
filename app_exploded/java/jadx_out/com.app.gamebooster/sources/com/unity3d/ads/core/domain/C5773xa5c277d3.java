package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC7997r0;
import p000.C0756LG;
import p000.InterfaceC0481HG;
import p000.InterfaceC0823MG;

@Metadata(m32049d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m32050d2 = {"com/unity3d/ads/core/domain/CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1", "Lr0;", "LMG;", "LHG;", "context", "", "exception", "LTi2;", "handleException", "(LHG;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5773xa5c277d3 extends AbstractC7997r0 implements InterfaceC0823MG {
    final /* synthetic */ CleanUpWhenOpportunityExpires this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5773xa5c277d3(C0756LG c0756lg, CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires) {
        super(c0756lg);
        this.this$0 = cleanUpWhenOpportunityExpires;
    }

    @Override // p000.InterfaceC0823MG
    public void handleException(InterfaceC0481HG context, Throwable exception) {
        Logger logger;
        logger = this.this$0.logger;
        logger.debug("CleanUpExpiredOpportunity: " + exception.getMessage());
    }
}
