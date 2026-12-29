package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC8323vk;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$renderPagerInternal$5$2$1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: $e */
    final /* synthetic */ Throwable f22897$e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerElement$renderPagerInternal$5$2$1(Throwable th) {
        super(0);
        this.f22897$e = th;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return AbstractC8323vk.m35202m("UI v4.0.2: Couldn't resolve pager indicator alignment: ", this.f22897$e.getLocalizedMessage());
    }
}
