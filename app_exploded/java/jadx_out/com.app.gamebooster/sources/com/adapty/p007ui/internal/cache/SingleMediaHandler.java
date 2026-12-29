package com.adapty.p007ui.internal.cache;

import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.net.HttpURLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.RunnableC12808qs1;

@Metadata(m32049d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJF\u0010\u0017\u001a\u00020\u00132\u001c\b\u0002\u0010\u0014\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00102\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0010ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, m32050d2 = {"Lcom/adapty/ui/internal/cache/SingleMediaHandler;", "", "Lcom/adapty/ui/internal/cache/MediaDownloader;", "mediaDownloader", "Lcom/adapty/ui/internal/cache/MediaSaver;", "mediaSaver", "Lcom/adapty/ui/internal/cache/CacheFileManager;", "cacheFileManager", "Lcom/adapty/ui/internal/cache/CacheCleanupService;", "cacheCleanupService", "Ljava/util/concurrent/ExecutorService;", "executor", "", "url", "<init>", "(Lcom/adapty/ui/internal/cache/MediaDownloader;Lcom/adapty/ui/internal/cache/MediaSaver;Lcom/adapty/ui/internal/cache/CacheFileManager;Lcom/adapty/ui/internal/cache/CacheCleanupService;Ljava/util/concurrent/ExecutorService;Ljava/lang/String;)V", "Lkotlin/Function1;", "LjI1;", "Ljava/io/File;", "LTi2;", "onResult", "", "onCachedSkipped", "loadMedia", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/adapty/ui/internal/cache/MediaDownloader;", "Lcom/adapty/ui/internal/cache/MediaSaver;", "Lcom/adapty/ui/internal/cache/CacheFileManager;", "Lcom/adapty/ui/internal/cache/CacheCleanupService;", "Ljava/util/concurrent/ExecutorService;", "Ljava/lang/String;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SingleMediaHandler {
    private final CacheCleanupService cacheCleanupService;
    private final CacheFileManager cacheFileManager;
    private final ExecutorService executor;
    private final ReentrantLock lock;
    private final MediaDownloader mediaDownloader;
    private final MediaSaver mediaSaver;
    private final String url;

    public SingleMediaHandler(MediaDownloader mediaDownloader, MediaSaver mediaSaver, CacheFileManager cacheFileManager, CacheCleanupService cacheCleanupService, ExecutorService executorService, String str) {
        AbstractC10379bz0.m10865q(mediaDownloader, "mediaDownloader");
        AbstractC10379bz0.m10865q(mediaSaver, "mediaSaver");
        AbstractC10379bz0.m10865q(cacheFileManager, "cacheFileManager");
        AbstractC10379bz0.m10865q(cacheCleanupService, "cacheCleanupService");
        AbstractC10379bz0.m10865q(executorService, "executor");
        AbstractC10379bz0.m10865q(str, "url");
        this.mediaDownloader = mediaDownloader;
        this.mediaSaver = mediaSaver;
        this.cacheFileManager = cacheFileManager;
        this.cacheCleanupService = cacheCleanupService;
        this.executor = executorService;
        this.url = str;
        this.lock = new ReentrantLock();
    }

    public static /* synthetic */ void loadMedia$default(SingleMediaHandler singleMediaHandler, Function1 function1, Function1 function12, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        if ((i & 2) != 0) {
            function12 = null;
        }
        singleMediaHandler.loadMedia(function1, function12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadMedia$lambda$3(SingleMediaHandler singleMediaHandler, Function1 function1, Function1 function12) {
        AbstractC10379bz0.m10865q(singleMediaHandler, "this$0");
        try {
            File file$default = CacheFileManager.getFile$default(singleMediaHandler.cacheFileManager, singleMediaHandler.url, false, 2, null);
            if (file$default.exists() && singleMediaHandler.cacheFileManager.getSize(file$default) > 0) {
                UtilsKt.log(AdaptyLogLevel.VERBOSE, new SingleMediaHandler$loadMedia$2$1(singleMediaHandler));
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
                if (function12 != null) {
                    function12.invoke(new C11574jI1(file$default));
                    return;
                }
                return;
            }
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            singleMediaHandler.lock.lock();
            if (file$default.exists() && singleMediaHandler.cacheFileManager.getSize(file$default) > 0) {
                com.adapty.internal.utils.UtilsKt.unlockQuietly(singleMediaHandler.lock);
                UtilsKt.log(AdaptyLogLevel.VERBOSE, new SingleMediaHandler$loadMedia$2$2(singleMediaHandler));
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
                if (function12 != null) {
                    function12.invoke(new C11574jI1(file$default));
                    return;
                }
                return;
            }
            Object m36461downloadIoAF18A = singleMediaHandler.mediaDownloader.m36461downloadIoAF18A(singleMediaHandler.url);
            if (!(m36461downloadIoAF18A instanceof C11411iI1)) {
                try {
                    m36461downloadIoAF18A = new C11574jI1(singleMediaHandler.mediaSaver.m36463savegIAlus(singleMediaHandler.url, (HttpURLConnection) m36461downloadIoAF18A));
                } catch (Throwable th) {
                    m36461downloadIoAF18A = AbstractC13426uh0.m34972o(th);
                }
            }
            if (!(m36461downloadIoAF18A instanceof C11411iI1)) {
                Object obj = ((C11574jI1) m36461downloadIoAF18A).f49919a;
                com.adapty.internal.utils.UtilsKt.unlockQuietly(singleMediaHandler.lock);
                if (function12 != null) {
                    function12.invoke(new C11574jI1(obj));
                }
                singleMediaHandler.cacheCleanupService.clearExpired();
            }
            Throwable m31478a = C11574jI1.m31478a(m36461downloadIoAF18A);
            if (m31478a != null) {
                com.adapty.internal.utils.UtilsKt.unlockQuietly(singleMediaHandler.lock);
                if (function12 != null) {
                    function12.invoke(new C11574jI1(AbstractC13426uh0.m34972o(m31478a)));
                }
            }
        } catch (Throwable th2) {
            com.adapty.internal.utils.UtilsKt.unlockQuietly(singleMediaHandler.lock);
            if (function12 != null) {
                function12.invoke(new C11574jI1(AbstractC13426uh0.m34972o(th2)));
            }
        }
    }

    public final void loadMedia(Function1 onResult, Function1 onCachedSkipped) {
        UtilsKt.log(AdaptyLogLevel.VERBOSE, new SingleMediaHandler$loadMedia$1(this));
        this.executor.execute(new RunnableC12808qs1(this, onCachedSkipped, onResult, 4));
    }
}
