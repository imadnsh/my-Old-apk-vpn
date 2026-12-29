package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.LegacyLoadUseCase", m28806f = "LegacyLoadUseCase.kt", m28807l = {278}, m28808m = "sendLoadSuccessOperativeEvent")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LegacyLoadUseCase$sendLoadSuccessOperativeEvent$1 extends AbstractC0017AF {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LegacyLoadUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyLoadUseCase$sendLoadSuccessOperativeEvent$1(LegacyLoadUseCase legacyLoadUseCase, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = legacyLoadUseCase;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object sendLoadSuccessOperativeEvent;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        sendLoadSuccessOperativeEvent = this.this$0.sendLoadSuccessOperativeEvent(null, this);
        return sendLoadSuccessOperativeEvent;
    }
}
