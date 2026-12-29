package com.adapty.p007ui.internal.cache;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.TimeInterval;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.RunnableC7512k5;
import p000.RunnableC7579l;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/cache/CacheCleanupService;", "", "Lcom/adapty/ui/internal/cache/CacheFileManager;", "cacheFileManager", "Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;", "cacheConfigManager", "<init>", "(Lcom/adapty/ui/internal/cache/CacheFileManager;Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;)V", "LTi2;", "clearExpired", "()V", "clearAll", "Lcom/adapty/ui/internal/cache/CacheFileManager;", "Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "executor", "Ljava/util/concurrent/ExecutorService;", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CacheCleanupService {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final TimeInterval TEMP_FILE_VALIDITY_TIME;
    private final MediaCacheConfigManager cacheConfigManager;
    private final CacheFileManager cacheFileManager;
    private final ExecutorService executor;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/cache/CacheCleanupService$Companion;", "", "()V", "TEMP_FILE_VALIDITY_TIME", "Lcom/adapty/utils/TimeInterval;", "getTEMP_FILE_VALIDITY_TIME", "()Lcom/adapty/utils/TimeInterval;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TimeInterval getTEMP_FILE_VALIDITY_TIME() {
            return CacheCleanupService.TEMP_FILE_VALIDITY_TIME;
        }

        private Companion() {
        }
    }

    static {
        TimeInterval hours;
        hours = TimeInterval.INSTANCE.hours(1);
        TEMP_FILE_VALIDITY_TIME = hours;
    }

    public CacheCleanupService(CacheFileManager cacheFileManager, MediaCacheConfigManager mediaCacheConfigManager) {
        AbstractC10379bz0.m10865q(cacheFileManager, "cacheFileManager");
        AbstractC10379bz0.m10865q(mediaCacheConfigManager, "cacheConfigManager");
        this.cacheFileManager = cacheFileManager;
        this.cacheConfigManager = mediaCacheConfigManager;
        this.executor = Executors.newSingleThreadExecutor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearAll$lambda$4(CacheCleanupService cacheCleanupService) {
        AbstractC10379bz0.m10865q(cacheCleanupService, "this$0");
        try {
            File[] listFiles = cacheCleanupService.cacheFileManager.getDir().listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    if (file != null && file.exists()) {
                        CacheFileManager cacheFileManager = cacheCleanupService.cacheFileManager;
                        AbstractC10379bz0.m10864p(file, "file");
                        if (!cacheFileManager.isTemp(file) || cacheCleanupService.cacheFileManager.isOlderThan(TEMP_FILE_VALIDITY_TIME, file)) {
                            file.delete();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            UtilsKt.log(AdaptyLogLevel.ERROR, new CacheCleanupService$clearAll$1$2(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearExpired$lambda$2(CacheCleanupService cacheCleanupService, AdaptyUI.MediaCacheConfiguration mediaCacheConfiguration) {
        File[] listFiles;
        AbstractC10379bz0.m10865q(cacheCleanupService, "this$0");
        AbstractC10379bz0.m10865q(mediaCacheConfiguration, "$currentCacheConfig");
        try {
            File dir = cacheCleanupService.cacheFileManager.getDir();
            if (cacheCleanupService.cacheFileManager.getSize(dir) > mediaCacheConfiguration.getDiskStorageSizeLimit() && (listFiles = dir.listFiles()) != null) {
                for (File file : listFiles) {
                    if (file != null) {
                        boolean exists = file.exists();
                        boolean isOlderThan = !cacheCleanupService.cacheFileManager.isTemp(file) ? cacheCleanupService.cacheFileManager.isOlderThan(mediaCacheConfiguration.getDiskCacheValidityTime(), file) : cacheCleanupService.cacheFileManager.isOlderThan(TEMP_FILE_VALIDITY_TIME, file);
                        if (exists && isOlderThan) {
                            file.delete();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            UtilsKt.log(AdaptyLogLevel.ERROR, new CacheCleanupService$clearExpired$1$2(th));
        }
    }

    public final void clearAll() {
        this.executor.execute(new RunnableC7512k5(this, 13));
    }

    public final void clearExpired() {
        AdaptyUI.MediaCacheConfiguration currentCacheConfig = this.cacheConfigManager.getCurrentCacheConfig();
        if (currentCacheConfig.getDiskStorageSizeLimit() <= 0) {
            currentCacheConfig = null;
        }
        if (currentCacheConfig == null) {
            return;
        }
        this.executor.execute(new RunnableC7579l(21, this, currentCacheConfig));
    }
}
