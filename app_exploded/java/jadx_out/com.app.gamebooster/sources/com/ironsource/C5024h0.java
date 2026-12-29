package com.ironsource;

import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.RunnableC11336hr2;

/* renamed from: com.ironsource.h0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5024h0 implements ImpressionDataListener {

    /* renamed from: a */
    private final AdQualityBridge f35141a;

    /* renamed from: b */
    private final C3478Kb f35142b;

    public C5024h0(AdQualityBridge adQualityBridge, C3478Kb c3478Kb) {
        AbstractC10379bz0.m10865q(adQualityBridge, "adQualityBridge");
        AbstractC10379bz0.m10865q(c3478Kb, "tools");
        this.f35141a = adQualityBridge;
        this.f35142b = c3478Kb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m21851a(C5024h0 c5024h0, C5216o9 c5216o9) {
        c5024h0.f35141a.sendCustomMediationRevenue$mediationsdk_release(c5216o9);
    }

    @Override // com.ironsource.mediationsdk.impressionData.ImpressionDataListener
    public void onImpressionSuccess(C5216o9 c5216o9) {
        AbstractC10379bz0.m10865q(c5216o9, "impressionData");
        this.f35142b.m18872a(new RunnableC11336hr2(21, this, c5216o9));
    }

    public /* synthetic */ C5024h0(AdQualityBridge adQualityBridge, C3478Kb c3478Kb, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(adQualityBridge, (i & 2) != 0 ? new C3478Kb() : c3478Kb);
    }
}
