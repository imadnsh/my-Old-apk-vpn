package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.BI1;
import p000.EI0;
import p000.InterfaceC13592vi0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelColumnKt$WheelColumn$4$2$1$1$1 extends EI0 implements Function1 {
    final /* synthetic */ float $alpha;
    final /* synthetic */ float $angleX;
    final /* synthetic */ float $cylinderScale;
    final /* synthetic */ float $yCompression;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WheelColumnKt$WheelColumn$4$2$1$1$1(float f, float f2, float f3, float f4) {
        super(1);
        this.$angleX = f;
        this.$yCompression = f2;
        this.$cylinderScale = f3;
        this.$alpha = f4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((InterfaceC13592vi0) obj);
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC13592vi0 interfaceC13592vi0) {
        AbstractC10379bz0.m10865q(interfaceC13592vi0, "$this$graphicsLayer");
        BI1 bi1 = (BI1) interfaceC13592vi0;
        bi1.m502m(this.$angleX);
        bi1.m500j(bi1.f961q.getDensity() * 8.0f);
        bi1.m509y(this.$yCompression);
        bi1.m503o(1.0f - ((1.0f - this.$cylinderScale) * 0.15f));
        bi1.m497c(this.$alpha);
    }
}
