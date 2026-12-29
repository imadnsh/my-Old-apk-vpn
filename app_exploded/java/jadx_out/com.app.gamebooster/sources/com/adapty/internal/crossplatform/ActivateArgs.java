package com.adapty.internal.crossplatform;

import com.safedk.android.utils.C5668j;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ActivateArgs;", "", C5668j.f41191c, "Lcom/adapty/internal/crossplatform/CrossplatformConfig;", "(Lcom/adapty/internal/crossplatform/CrossplatformConfig;)V", "getConfiguration", "()Lcom/adapty/internal/crossplatform/CrossplatformConfig;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ActivateArgs {
    private final CrossplatformConfig configuration;

    public ActivateArgs(CrossplatformConfig crossplatformConfig) {
        AbstractC10379bz0.m10865q(crossplatformConfig, C5668j.f41191c);
        this.configuration = crossplatformConfig;
    }

    public final CrossplatformConfig getConfiguration() {
        return this.configuration;
    }
}
