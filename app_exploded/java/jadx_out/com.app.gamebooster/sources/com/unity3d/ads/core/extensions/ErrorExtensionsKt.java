package com.unity3d.ads.core.extensions;

import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.L10;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005¨\u0006\u0006"}, m32050d2 = {"LL10;", "Lus;", "getErrorTokenOrNull", "(LL10;)Lus;", "", "(Ljava/lang/Throwable;)Lus;", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ErrorExtensionsKt {
    public static final AbstractC8264us getErrorTokenOrNull(L10 l10) {
        AbstractC10379bz0.m10865q(l10, "<this>");
        if (l10.m4236i().isEmpty()) {
            return null;
        }
        return l10.m4236i();
    }

    public static final AbstractC8264us getErrorTokenOrNull(Throwable th) {
        AbstractC10379bz0.m10865q(th, "<this>");
        GatewayException gatewayException = th instanceof GatewayException ? (GatewayException) th : null;
        if (gatewayException != null) {
            return gatewayException.getErrorToken();
        }
        return null;
    }
}
