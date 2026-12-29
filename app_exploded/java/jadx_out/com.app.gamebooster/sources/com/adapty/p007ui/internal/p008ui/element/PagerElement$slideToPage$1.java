package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.PagerElement", m28806f = "PagerElement.kt", m28807l = {368, 369, 372}, m28808m = "slideToPage")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$slideToPage$1 extends AbstractC0017AF {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PagerElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerElement$slideToPage$1(PagerElement pagerElement, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = pagerElement;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object slideToPage;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        slideToPage = this.this$0.slideToPage(null, 0, null, false, this);
        return slideToPage;
    }
}
