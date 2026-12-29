package com.adapty.p007ui.internal.script;

import androidx.javascriptengine.SandboxDeadException;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, m32050d2 = {"isSandboxDead", "", "e", "", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class JSEngineAndroidxKt {
    public static final boolean isSandboxDead(Throwable th) {
        AbstractC10379bz0.m10865q(th, "e");
        return (th instanceof SandboxDeadException) || (th.getCause() instanceof SandboxDeadException);
    }
}
