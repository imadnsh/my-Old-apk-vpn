package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.LoadAdViewer", m28806f = "LoadAdViewer.kt", m28807l = {Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE}, m28808m = "createContainer")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LoadAdViewer$createContainer$1 extends AbstractC0017AF {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadAdViewer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadAdViewer$createContainer$1(LoadAdViewer loadAdViewer, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = loadAdViewer;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object createContainer;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        createContainer = this.this$0.createContainer(null, this);
        return createContainer;
    }
}
