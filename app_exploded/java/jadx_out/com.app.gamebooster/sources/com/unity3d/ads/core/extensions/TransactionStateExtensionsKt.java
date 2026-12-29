package com.unity3d.ads.core.extensions;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EnumC13090sd2;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"", "state", "Lsd2;", "fromPurchaseState", "(I)Lsd2;", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class TransactionStateExtensionsKt {
    public static final EnumC13090sd2 fromPurchaseState(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 4 ? EnumC13090sd2.UNRECOGNIZED : EnumC13090sd2.TRANSACTION_STATE_DEFERRED : EnumC13090sd2.TRANSACTION_STATE_PENDING : EnumC13090sd2.TRANSACTION_STATE_CANCELED : EnumC13090sd2.TRANSACTION_STATE_PURCHASED;
    }
}
