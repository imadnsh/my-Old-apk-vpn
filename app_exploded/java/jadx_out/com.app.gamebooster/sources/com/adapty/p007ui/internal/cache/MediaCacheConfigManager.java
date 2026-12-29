package com.adapty.p007ui.internal.cache;

import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;", "", "()V", "currentCacheConfig", "Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;", "getCurrentCacheConfig", "()Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;", "setCurrentCacheConfig", "(Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MediaCacheConfigManager {
    private volatile AdaptyUI.MediaCacheConfiguration currentCacheConfig = new AdaptyUI.MediaCacheConfiguration.Builder().build();

    public final AdaptyUI.MediaCacheConfiguration getCurrentCacheConfig() {
        return this.currentCacheConfig;
    }

    public final void setCurrentCacheConfig(AdaptyUI.MediaCacheConfiguration mediaCacheConfiguration) {
        AbstractC10379bz0.m10865q(mediaCacheConfiguration, "<set-?>");
        this.currentCacheConfig = mediaCacheConfiguration;
    }
}
