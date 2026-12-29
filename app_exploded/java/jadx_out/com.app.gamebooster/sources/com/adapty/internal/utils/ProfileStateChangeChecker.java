package com.adapty.internal.utils;

import com.adapty.internal.data.cache.CacheKeysKt;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cache.PreferenceManager;
import com.adapty.internal.data.models.ProfileDto;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/utils/ProfileStateChangeChecker;", "", "cacheRepository", "Lcom/adapty/internal/data/cache/CacheRepository;", "preferenceManager", "Lcom/adapty/internal/data/cache/PreferenceManager;", "(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cache/PreferenceManager;)V", "getProfileStateChange", "Lcom/adapty/internal/utils/ProfileStateChange;", "newProfile", "Lcom/adapty/internal/data/models/ProfileDto;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ProfileStateChangeChecker {
    private final CacheRepository cacheRepository;
    private final PreferenceManager preferenceManager;

    public ProfileStateChangeChecker(CacheRepository cacheRepository, PreferenceManager preferenceManager) {
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(preferenceManager, "preferenceManager");
        this.cacheRepository = cacheRepository;
        this.preferenceManager = preferenceManager;
    }

    public final ProfileStateChange getProfileStateChange(ProfileDto newProfile) {
        AbstractC10379bz0.m10865q(newProfile, "newProfile");
        long orDefault$default = UtilsKt.orDefault$default(newProfile.getTimestamp(), 0L, 1, null);
        ProfileDto profile = this.cacheRepository.getProfile();
        if (orDefault$default < UtilsKt.orDefault$default(profile != null ? profile.getTimestamp() : null, 0L, 1, null)) {
            return ProfileStateChange.OUTDATED;
        }
        String string = this.preferenceManager.getString(CacheKeysKt.PROFILE_ID);
        return string == null ? ProfileStateChange.NEW : !AbstractC10379bz0.m10859k(newProfile.getProfileId(), string) ? ProfileStateChange.IDENTIFIED_TO_ANOTHER : ProfileStateChange.IDENTIFIED_TO_SELF;
    }
}
