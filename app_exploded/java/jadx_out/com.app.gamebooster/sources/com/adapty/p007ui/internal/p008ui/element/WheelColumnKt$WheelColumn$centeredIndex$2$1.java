package com.adapty.p007ui.internal.p008ui.element;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.C10987fk0;
import p000.C13866xM0;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelColumnKt$WheelColumn$centeredIndex$2$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ float $itemHeightPx;
    final /* synthetic */ C13866xM0 $listState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WheelColumnKt$WheelColumn$centeredIndex$2$1(float f, C13866xM0 c13866xM0) {
        super(0);
        this.$itemHeightPx = f;
        this.$listState = c13866xM0;
    }

    @Override // p000.InterfaceC13254te0
    public final Integer invoke() {
        int m29576l0;
        if (this.$itemHeightPx <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            m29576l0 = this.$listState.f60304e.f61775b.m4510h();
        } else {
            m29576l0 = C10987fk0.m29576l0((this.$listState.f60304e.f61776c.m4510h() / this.$itemHeightPx) + this.$listState.f60304e.f61775b.m4510h());
        }
        return Integer.valueOf(m29576l0);
    }
}
