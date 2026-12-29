package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyConfig;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/CrossplatformConfig;", "", "baseConfig", "Lcom/adapty/models/AdaptyConfig;", "logLevel", "Lcom/adapty/utils/AdaptyLogLevel;", "crossPlatformSdkName", "", "crossPlatformSdkVersion", "(Lcom/adapty/models/AdaptyConfig;Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/lang/String;)V", "getBaseConfig", "()Lcom/adapty/models/AdaptyConfig;", "getCrossPlatformSdkName", "()Ljava/lang/String;", "getCrossPlatformSdkVersion", "getLogLevel", "()Lcom/adapty/utils/AdaptyLogLevel;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class CrossplatformConfig {
    private final AdaptyConfig baseConfig;
    private final String crossPlatformSdkName;
    private final String crossPlatformSdkVersion;
    private final AdaptyLogLevel logLevel;

    public CrossplatformConfig(AdaptyConfig adaptyConfig, AdaptyLogLevel adaptyLogLevel, String str, String str2) {
        AbstractC10379bz0.m10865q(adaptyConfig, "baseConfig");
        this.baseConfig = adaptyConfig;
        this.logLevel = adaptyLogLevel;
        this.crossPlatformSdkName = str;
        this.crossPlatformSdkVersion = str2;
    }

    public final AdaptyConfig getBaseConfig() {
        return this.baseConfig;
    }

    public final String getCrossPlatformSdkName() {
        return this.crossPlatformSdkName;
    }

    public final String getCrossPlatformSdkVersion() {
        return this.crossPlatformSdkVersion;
    }

    public final AdaptyLogLevel getLogLevel() {
        return this.logLevel;
    }
}
