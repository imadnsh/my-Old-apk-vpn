package com.adapty.p007ui.internal.p008ui.event;

import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.EI0;
import p000.LL1;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.ui.internal.ui.event.EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2322x3720cd25 extends EI0 implements Function2 {
    public static final C2322x3720cd25 INSTANCE = new C2322x3720cd25();

    public C2322x3720cd25() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final List<Long> invoke(LL1 ll1, Set<Long> set) {
        AbstractC10379bz0.m10865q(ll1, "$this$listSaver");
        AbstractC10379bz0.m10865q(set, "it");
        return AbstractC8207tz.m34825u1(set);
    }
}
