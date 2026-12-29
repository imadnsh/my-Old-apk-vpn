package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyConfig;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/CrossplatformConfigWithUi;", "Lcom/adapty/internal/crossplatform/CrossplatformConfig;", "baseConfig", "Lcom/adapty/models/AdaptyConfig;", "logLevel", "Lcom/adapty/utils/AdaptyLogLevel;", "crossPlatformSdkName", "", "crossPlatformSdkVersion", "mediaCache", "Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;", "(Lcom/adapty/models/AdaptyConfig;Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V", "getMediaCache", "()Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CrossplatformConfigWithUi extends CrossplatformConfig {
    private final AdaptyUI.MediaCacheConfiguration mediaCache;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossplatformConfigWithUi(AdaptyConfig adaptyConfig, AdaptyLogLevel adaptyLogLevel, String str, String str2, AdaptyUI.MediaCacheConfiguration mediaCacheConfiguration) {
        super(adaptyConfig, adaptyLogLevel, str, str2);
        AbstractC10379bz0.m10865q(adaptyConfig, "baseConfig");
        this.mediaCache = mediaCacheConfiguration;
    }

    public final AdaptyUI.MediaCacheConfiguration getMediaCache() {
        return this.mediaCache;
    }
}
