package com.adapty.internal.data.cloud;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.models.ProfileDto;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0004H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m32050d2 = {"API_KEY_PREFIX", "", "AUTHORIZATION_KEY", "getDisableCacheQueryParamOrEmpty", "Lcom/adapty/internal/data/cache/CacheRepository;", "adapty_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RequestKt {
    private static final String API_KEY_PREFIX = "Api-Key ";
    private static final String AUTHORIZATION_KEY = "Authorization";

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getDisableCacheQueryParamOrEmpty(CacheRepository cacheRepository) {
        ProfileDto profile = cacheRepository.getProfile();
        return profile != null ? AbstractC10379bz0.m10859k(profile.getIsTestUser(), Boolean.TRUE) : false ? "?disable_cache" : "";
    }
}
