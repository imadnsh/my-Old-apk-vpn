package com.adapty.internal.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.AuthInteractor", m28806f = "AuthInteractor.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.ILRD_CALLBACK_RESULT_VALUE, Sdk.SDKMetric.SDKMetricType.ILRD_DELIVERY_RESULT_VALUE}, m28808m = "syncCrossPlacementInfoOnProfileChange")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AuthInteractor$syncCrossPlacementInfoOnProfileChange$1 extends AbstractC0017AF {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthInteractor$syncCrossPlacementInfoOnProfileChange$1(AuthInteractor authInteractor, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = authInteractor;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object syncCrossPlacementInfoOnProfileChange;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        syncCrossPlacementInfoOnProfileChange = this.this$0.syncCrossPlacementInfoOnProfileChange(null, this);
        return syncCrossPlacementInfoOnProfileChange;
    }
}
