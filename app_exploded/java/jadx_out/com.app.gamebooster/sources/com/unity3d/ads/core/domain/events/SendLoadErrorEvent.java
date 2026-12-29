package com.unity3d.ads.core.domain.events;

import com.ironsource.C5126m4;
import com.unity3d.ads.core.data.model.AssetCacheTracker;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C11791kg1;

@Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J2\u0010\u0019\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0086B¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001e"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;", "", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "getOperativeEventApi", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;Lcom/unity3d/ads/core/log/Logger;)V", "Lcom/unity3d/ads/core/data/model/LoadResult$Failure;", "failure", "", "messageFor", "(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)Ljava/lang/String;", "Lkg1;", "Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;", "assetCache", "LTi2;", "setAssetCache", "(Lkg1;Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;)V", "Lus;", "opportunityId", "Lcom/unity3d/ads/core/domain/LoadContext;", "loadContext", "", C5126m4.f35757w, "invoke", "(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;Lus;Lcom/unity3d/ads/core/domain/LoadContext;ZLyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "Lcom/unity3d/ads/core/log/Logger;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SendLoadErrorEvent {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final GetOperativeEventApi getOperativeEventApi;
    private final Logger logger;

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$Companion;", "", "<init>", "()V", "Lcom/unity3d/ads/core/data/model/LoadResult$Failure;", "failure", "Log1;", "errorTypeFor", "(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)Log1;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
        
            if (r4.equals("asset_cache") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0072, code lost:
        
            return p000.EnumC12445og1.OPERATIVE_EVENT_ERROR_TYPE_DOWNLOAD_FAILED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            if (r4.equals("webview_assets_cache") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
        
            if (r4.equals("timeout_initialization") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
        
            return p000.EnumC12445og1.OPERATIVE_EVENT_ERROR_TYPE_TIMEOUT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
        
            if (r4.equals("invalid_url") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006d, code lost:
        
            if (r4.equals("no_webview_entry_point") == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0079, code lost:
        
            if (r4.equals("timeout") == false) goto L44;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final p000.EnumC12445og1 errorTypeFor(com.unity3d.ads.core.data.model.LoadResult.Failure r4) {
            /*
                r3 = this;
                java.lang.String r0 = "failure"
                p000.AbstractC10379bz0.m10865q(r4, r0)
                java.lang.Throwable r0 = r4.getThrowable()
                boolean r1 = r0 instanceof com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException
                r2 = 0
                if (r1 == 0) goto L13
                boolean r0 = r0 instanceof com.unity3d.ads.core.data.model.exception.GatewayException
                if (r0 != 0) goto L13
                return r2
            L13:
                java.lang.String r4 = r4.getReason()
                int r0 = r4.hashCode()
                switch(r0) {
                    case -1313911455: goto L73;
                    case -1131560769: goto L67;
                    case -952823001: goto L5e;
                    case -711698443: goto L52;
                    case -189118908: goto L46;
                    case 98044734: goto L3d;
                    case 631128403: goto L31;
                    case 1039188556: goto L28;
                    case 1581910387: goto L1f;
                    default: goto L1e;
                }
            L1e:
                goto L7b
            L1f:
                java.lang.String r0 = "asset_cache"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L70
                goto L7b
            L28:
                java.lang.String r0 = "webview_assets_cache"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L70
                goto L7b
            L31:
                java.lang.String r0 = "invalid_admarkup"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L3a
                goto L7b
            L3a:
                og1 r4 = p000.EnumC12445og1.OPERATIVE_EVENT_ERROR_TYPE_INVALID_AD_MARKUP
                return r4
            L3d:
                java.lang.String r0 = "timeout_initialization"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L7c
                goto L7b
            L46:
                java.lang.String r0 = "gateway"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L4f
                goto L7b
            L4f:
                og1 r4 = p000.EnumC12445og1.OPERATIVE_EVENT_ERROR_TYPE_GATEWAY
                return r4
            L52:
                java.lang.String r0 = "adviewer"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L5b
                goto L7b
            L5b:
                og1 r4 = p000.EnumC12445og1.OPERATIVE_EVENT_ERROR_TYPE_AD_VIEWER
                return r4
            L5e:
                java.lang.String r0 = "invalid_url"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L70
                goto L7b
            L67:
                java.lang.String r0 = "no_webview_entry_point"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L70
                goto L7b
            L70:
                og1 r4 = p000.EnumC12445og1.OPERATIVE_EVENT_ERROR_TYPE_DOWNLOAD_FAILED
                return r4
            L73:
                java.lang.String r0 = "timeout"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L7c
            L7b:
                return r2
            L7c:
                og1 r4 = p000.EnumC12445og1.OPERATIVE_EVENT_ERROR_TYPE_TIMEOUT
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.SendLoadErrorEvent.Companion.errorTypeFor(com.unity3d.ads.core.data.model.LoadResult$Failure):og1");
        }

        private Companion() {
        }
    }

    public SendLoadErrorEvent(GetOperativeEventApi getOperativeEventApi, Logger logger) {
        AbstractC10379bz0.m10865q(getOperativeEventApi, "getOperativeEventApi");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.getOperativeEventApi = getOperativeEventApi;
        this.logger = logger;
    }

    private final String messageFor(LoadResult.Failure failure) {
        Throwable throwable = failure.getThrowable();
        if (throwable != null) {
            String message = throwable.getMessage();
            return message == null ? "" : message;
        }
        String reasonDebug = failure.getReasonDebug();
        if (reasonDebug != null) {
            return reasonDebug;
        }
        String message2 = failure.getMessage();
        return message2 == null ? "" : message2;
    }

    private final void setAssetCache(C11791kg1 c11791kg1, AssetCacheTracker.Snapshot snapshot) {
        Boolean cacheHit = snapshot.getCacheHit();
        if (cacheHit != null) {
            c11791kg1.f51060a.m32503b(cacheHit.booleanValue());
        }
        Long cachedAssetSizeBytes = snapshot.getCachedAssetSizeBytes();
        if (cachedAssetSizeBytes != null) {
            c11791kg1.f51060a.m32504c(cachedAssetSizeBytes.longValue());
        }
        Long cachingTimeMs = snapshot.getCachingTimeMs();
        if (cachingTimeMs != null) {
            c11791kg1.f51060a.m32505d(cachingTimeMs.longValue());
        }
        Integer mandatoryFilesRequested = snapshot.getMandatoryFilesRequested();
        if (mandatoryFilesRequested != null) {
            c11791kg1.f51060a.m32510i(mandatoryFilesRequested.intValue());
        }
        Integer mandatoryFilesCached = snapshot.getMandatoryFilesCached();
        if (mandatoryFilesCached != null) {
            c11791kg1.f51060a.m32509h(mandatoryFilesCached.intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(com.unity3d.ads.core.data.model.LoadResult.Failure r15, p000.AbstractC8264us r16, com.unity3d.ads.core.domain.LoadContext r17, boolean r18, p000.InterfaceC8489yF r19) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.SendLoadErrorEvent.invoke(com.unity3d.ads.core.data.model.LoadResult$Failure, us, com.unity3d.ads.core.domain.LoadContext, boolean, yF):java.lang.Object");
    }
}
