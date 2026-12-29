package com.adapty.internal.crossplatform;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/IdentifyArgs;", "", "customerUserId", "", "gpObfuscatedAccountId", "(Ljava/lang/String;Ljava/lang/String;)V", "getCustomerUserId", "()Ljava/lang/String;", "getGpObfuscatedAccountId", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class IdentifyArgs {
    private final String customerUserId;
    private final String gpObfuscatedAccountId;

    public IdentifyArgs(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "customerUserId");
        this.customerUserId = str;
        this.gpObfuscatedAccountId = str2;
    }

    public final String getCustomerUserId() {
        return this.customerUserId;
    }

    public final String getGpObfuscatedAccountId() {
        return this.gpObfuscatedAccountId;
    }
}
