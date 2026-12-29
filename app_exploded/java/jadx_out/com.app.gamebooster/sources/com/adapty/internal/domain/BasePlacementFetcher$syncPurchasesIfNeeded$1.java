package com.adapty.internal.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher", m28806f = "BasePlacementFetcher.kt", m28807l = {550}, m28808m = "syncPurchasesIfNeeded")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher$syncPurchasesIfNeeded$1 extends AbstractC0017AF {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BasePlacementFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePlacementFetcher$syncPurchasesIfNeeded$1(BasePlacementFetcher basePlacementFetcher, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = basePlacementFetcher;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object syncPurchasesIfNeeded;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        syncPurchasesIfNeeded = this.this$0.syncPurchasesIfNeeded(this);
        return syncPurchasesIfNeeded;
    }
}
