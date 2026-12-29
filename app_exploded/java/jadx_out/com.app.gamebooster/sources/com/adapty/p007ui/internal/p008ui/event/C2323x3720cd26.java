package com.adapty.p007ui.internal.p008ui.event;

import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.EI0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.ui.internal.ui.event.EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2323x3720cd26 extends EI0 implements Function1 {
    public static final C2323x3720cd26 INSTANCE = new C2323x3720cd26();

    public C2323x3720cd26() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Set<Long> invoke(List<Long> list) {
        AbstractC10379bz0.m10865q(list, "it");
        return AbstractC8207tz.m34828x1(list);
    }
}
