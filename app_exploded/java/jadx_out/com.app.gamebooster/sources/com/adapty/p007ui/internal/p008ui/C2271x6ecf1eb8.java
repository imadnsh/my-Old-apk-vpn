package com.adapty.p007ui.internal.p008ui;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.C9024Gx0;
import p000.C9271Ll1;
import p000.EI0;
import p000.InterfaceC12841r31;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.ui.internal.ui.ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1$1$1$1$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2271x6ecf1eb8 extends EI0 implements Function1 {
    final /* synthetic */ InterfaceC12841r31 $measuredContentHeightPxState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2271x6ecf1eb8(InterfaceC12841r31 interfaceC12841r31) {
        super(1);
        this.$measuredContentHeightPxState = interfaceC12841r31;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        m36531invokeozmzZPI(((C9024Gx0) obj).f5379a);
        return Ti2.f14964a;
    }

    /* renamed from: invoke-ozmzZPI, reason: not valid java name */
    public final void m36531invokeozmzZPI(long j) {
        int i = (int) (j & 4294967295L);
        if (i > 0 && ((C9271Ll1) this.$measuredContentHeightPxState).m4510h() != i) {
            ((C9271Ll1) this.$measuredContentHeightPxState).m4511i(i);
        }
    }
}
