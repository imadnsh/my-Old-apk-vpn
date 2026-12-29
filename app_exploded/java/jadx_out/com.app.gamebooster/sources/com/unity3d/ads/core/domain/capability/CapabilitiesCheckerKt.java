package com.unity3d.ads.core.domain.capability;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, m32050d2 = {"isClassResolvable", "", "className", "", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CapabilitiesCheckerKt {
    public static final boolean isClassResolvable(String str) {
        Object m34972o;
        AbstractC10379bz0.m10865q(str, "className");
        try {
            m34972o = Class.forName(str, false, CapabilitiesChecker.class.getClassLoader());
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return !(m34972o instanceof C11411iI1);
    }
}
