package com.adapty.p007ui.internal.p008ui.element;

import com.ironsource.InterfaceC5284s1;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.PagerElement", m28806f = "PagerElement.kt", m28807l = {398, 399, InterfaceC5284s1.a.b.f37201f}, m28808m = "slideBackToStart")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$slideBackToStart$1 extends AbstractC0017AF {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PagerElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerElement$slideBackToStart$1(PagerElement pagerElement, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = pagerElement;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object slideBackToStart;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        slideBackToStart = this.this$0.slideBackToStart(null, 0, null, null, false, this);
        return slideBackToStart;
    }
}
