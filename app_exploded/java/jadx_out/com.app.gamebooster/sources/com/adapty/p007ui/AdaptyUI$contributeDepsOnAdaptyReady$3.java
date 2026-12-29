package com.adapty.p007ui;

import com.adapty.internal.p006di.Dependencies;
import com.adapty.p007ui.internal.cache.CacheCleanupService;
import com.adapty.p007ui.internal.cache.CacheFileManager;
import com.adapty.p007ui.internal.cache.MediaDownloader;
import com.adapty.p007ui.internal.cache.MediaFetchService;
import com.adapty.p007ui.internal.cache.MediaSaver;
import com.adapty.p007ui.internal.cache.SingleMediaHandlerFactory;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.JF1;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/internal/cache/MediaFetchService;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyUI$contributeDepsOnAdaptyReady$3 extends EI0 implements InterfaceC13254te0 {
    public static final AdaptyUI$contributeDepsOnAdaptyReady$3 INSTANCE = new AdaptyUI$contributeDepsOnAdaptyReady$3();

    public AdaptyUI$contributeDepsOnAdaptyReady$3() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final MediaFetchService invoke() {
        Dependencies dependencies = Dependencies.INSTANCE;
        JF1 jf1 = IF1.f6249a;
        CacheFileManager cacheFileManager = (CacheFileManager) dependencies.resolve(null, jf1.mo3768b(CacheFileManager.class), null);
        return new MediaFetchService(new SingleMediaHandlerFactory(new MediaDownloader(), new MediaSaver(cacheFileManager), cacheFileManager, (CacheCleanupService) dependencies.resolve(null, jf1.mo3768b(CacheCleanupService.class), null)));
    }
}
