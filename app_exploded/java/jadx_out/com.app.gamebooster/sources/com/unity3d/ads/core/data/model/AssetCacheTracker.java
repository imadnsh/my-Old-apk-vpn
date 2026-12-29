package com.unity3d.ads.core.data.model;

import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0492HP;
import p000.AbstractC10379bz0;
import p000.AbstractC8432xM;
import p000.C1691ZX;
import p000.C6505eZ;
import p000.C8765Cb2;
import p000.InterfaceC0540IA;
import p000.InterfaceC8819Db2;

@Metadata(m32049d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 42\u00020\u0001:\u0003564B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JR\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00132\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0013H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u0013\u0010.\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u00101\u001a\u0004\u0018\u00010!8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0013\u00103\u001a\u0004\u0018\u00010!8F¢\u0006\u0006\u001a\u0004\b2\u00100¨\u00067"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/AssetCacheTracker;", "", "LDb2;", "timeSource", "<init>", "(LDb2;)V", "", "url", "LTi2;", "requestStarted", "(Ljava/lang/String;)V", "LIA;", "start", "end", "Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;", "cachedAsset", "requestFinished", "(Ljava/lang/String;LIA;LIA;Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function1;", "LyF;", "request", "track", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;", "snapshot", "()Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;", "LDb2;", "", "requestCount", "I", "cacheHitCount", "", "", "sizeBytesByUrl", "Ljava/util/Map;", "", "requestedUrls", "Ljava/util/Set;", "cachedUrls", "firstStart", "LIA;", "lastEnd", "", "getCacheHit", "()Ljava/lang/Boolean;", "cacheHit", "getCachedAssetSizeBytes", "()Ljava/lang/Long;", "cachedAssetSizeBytes", "getCachingTimeMs", "cachingTimeMs", "Companion", "CachedAsset", "Snapshot", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AssetCacheTracker {
    public static final int MANDATORY_PRIORITY = 0;
    private int cacheHitCount;
    private final Set<String> cachedUrls;
    private InterfaceC0540IA firstStart;
    private InterfaceC0540IA lastEnd;
    private int requestCount;
    private final Set<String> requestedUrls;
    private final Map<String, Long> sizeBytesByUrl;
    private final InterfaceC8819Db2 timeSource;

    @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;", "", "fromCache", "", "sizeBytes", "", "<init>", "(ZJ)V", "getFromCache", "()Z", "getSizeBytes", "()J", "component1", "component2", "copy", "equals", C5266r2.f37146d, "hashCode", "", "toString", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class CachedAsset {
        private final boolean fromCache;
        private final long sizeBytes;

        public CachedAsset(boolean z, long j) {
            this.fromCache = z;
            this.sizeBytes = j;
        }

        public static /* synthetic */ CachedAsset copy$default(CachedAsset cachedAsset, boolean z, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                z = cachedAsset.fromCache;
            }
            if ((i & 2) != 0) {
                j = cachedAsset.sizeBytes;
            }
            return cachedAsset.copy(z, j);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getFromCache() {
            return this.fromCache;
        }

        /* renamed from: component2, reason: from getter */
        public final long getSizeBytes() {
            return this.sizeBytes;
        }

        public final CachedAsset copy(boolean fromCache, long sizeBytes) {
            return new CachedAsset(fromCache, sizeBytes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachedAsset)) {
                return false;
            }
            CachedAsset cachedAsset = (CachedAsset) other;
            return this.fromCache == cachedAsset.fromCache && this.sizeBytes == cachedAsset.sizeBytes;
        }

        public final boolean getFromCache() {
            return this.fromCache;
        }

        public final long getSizeBytes() {
            return this.sizeBytes;
        }

        public int hashCode() {
            return Long.hashCode(this.sizeBytes) + (Boolean.hashCode(this.fromCache) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CachedAsset(fromCache=");
            sb.append(this.fromCache);
            sb.append(", sizeBytes=");
            return AbstractC8432xM.m35721g(sb, this.sizeBytes, ')');
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014JJ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\bHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014¨\u0006#"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;", "", "cacheHit", "", "cachedAssetSizeBytes", "", "cachingTimeMs", "mandatoryFilesRequested", "", "mandatoryFilesCached", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCacheHit", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCachedAssetSizeBytes", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCachingTimeMs", "getMandatoryFilesRequested", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMandatoryFilesCached", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;", "equals", C5266r2.f37146d, "hashCode", "toString", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class Snapshot {
        private final Boolean cacheHit;
        private final Long cachedAssetSizeBytes;
        private final Long cachingTimeMs;
        private final Integer mandatoryFilesCached;
        private final Integer mandatoryFilesRequested;

        public Snapshot(Boolean bool, Long l, Long l2, Integer num, Integer num2) {
            this.cacheHit = bool;
            this.cachedAssetSizeBytes = l;
            this.cachingTimeMs = l2;
            this.mandatoryFilesRequested = num;
            this.mandatoryFilesCached = num2;
        }

        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, Boolean bool, Long l, Long l2, Integer num, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = snapshot.cacheHit;
            }
            if ((i & 2) != 0) {
                l = snapshot.cachedAssetSizeBytes;
            }
            if ((i & 4) != 0) {
                l2 = snapshot.cachingTimeMs;
            }
            if ((i & 8) != 0) {
                num = snapshot.mandatoryFilesRequested;
            }
            if ((i & 16) != 0) {
                num2 = snapshot.mandatoryFilesCached;
            }
            Integer num3 = num2;
            Long l3 = l2;
            return snapshot.copy(bool, l, l3, num, num3);
        }

        /* renamed from: component1, reason: from getter */
        public final Boolean getCacheHit() {
            return this.cacheHit;
        }

        /* renamed from: component2, reason: from getter */
        public final Long getCachedAssetSizeBytes() {
            return this.cachedAssetSizeBytes;
        }

        /* renamed from: component3, reason: from getter */
        public final Long getCachingTimeMs() {
            return this.cachingTimeMs;
        }

        /* renamed from: component4, reason: from getter */
        public final Integer getMandatoryFilesRequested() {
            return this.mandatoryFilesRequested;
        }

        /* renamed from: component5, reason: from getter */
        public final Integer getMandatoryFilesCached() {
            return this.mandatoryFilesCached;
        }

        public final Snapshot copy(Boolean cacheHit, Long cachedAssetSizeBytes, Long cachingTimeMs, Integer mandatoryFilesRequested, Integer mandatoryFilesCached) {
            return new Snapshot(cacheHit, cachedAssetSizeBytes, cachingTimeMs, mandatoryFilesRequested, mandatoryFilesCached);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return AbstractC10379bz0.m10859k(this.cacheHit, snapshot.cacheHit) && AbstractC10379bz0.m10859k(this.cachedAssetSizeBytes, snapshot.cachedAssetSizeBytes) && AbstractC10379bz0.m10859k(this.cachingTimeMs, snapshot.cachingTimeMs) && AbstractC10379bz0.m10859k(this.mandatoryFilesRequested, snapshot.mandatoryFilesRequested) && AbstractC10379bz0.m10859k(this.mandatoryFilesCached, snapshot.mandatoryFilesCached);
        }

        public final Boolean getCacheHit() {
            return this.cacheHit;
        }

        public final Long getCachedAssetSizeBytes() {
            return this.cachedAssetSizeBytes;
        }

        public final Long getCachingTimeMs() {
            return this.cachingTimeMs;
        }

        public final Integer getMandatoryFilesCached() {
            return this.mandatoryFilesCached;
        }

        public final Integer getMandatoryFilesRequested() {
            return this.mandatoryFilesRequested;
        }

        public int hashCode() {
            Boolean bool = this.cacheHit;
            int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Long l = this.cachedAssetSizeBytes;
            int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.cachingTimeMs;
            int hashCode3 = (hashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Integer num = this.mandatoryFilesRequested;
            int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.mandatoryFilesCached;
            return hashCode4 + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            return "Snapshot(cacheHit=" + this.cacheHit + ", cachedAssetSizeBytes=" + this.cachedAssetSizeBytes + ", cachingTimeMs=" + this.cachingTimeMs + ", mandatoryFilesRequested=" + this.mandatoryFilesRequested + ", mandatoryFilesCached=" + this.mandatoryFilesCached + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AssetCacheTracker() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final synchronized void requestFinished(String url, InterfaceC0540IA start, InterfaceC0540IA end, CachedAsset cachedAsset) {
        try {
            InterfaceC0540IA interfaceC0540IA = this.firstStart;
            if (interfaceC0540IA != null) {
                AbstractC10379bz0.m10865q(start, FutureC5932b.f41786b);
                if (((C8765Cb2) interfaceC0540IA).compareTo(start) <= 0) {
                    start = interfaceC0540IA;
                }
            }
            this.firstStart = start;
            InterfaceC0540IA interfaceC0540IA2 = this.lastEnd;
            if (interfaceC0540IA2 != null) {
                end = (InterfaceC0540IA) AbstractC0492HP.m3104H(interfaceC0540IA2, end);
            }
            this.lastEnd = end;
            if (cachedAsset == null) {
                return;
            }
            this.cachedUrls.add(url);
            if (cachedAsset.getFromCache()) {
                this.cacheHitCount++;
            }
            if (cachedAsset.getSizeBytes() >= 0) {
                this.sizeBytesByUrl.put(url, Long.valueOf(cachedAsset.getSizeBytes()));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void requestStarted(String url) {
        this.requestCount++;
        this.requestedUrls.add(url);
    }

    public final synchronized Boolean getCacheHit() {
        Boolean valueOf;
        int i = this.requestCount;
        if (i == 0) {
            valueOf = null;
        } else {
            valueOf = Boolean.valueOf(this.cacheHitCount == i);
        }
        return valueOf;
    }

    public final synchronized Long getCachedAssetSizeBytes() {
        Long l;
        Collection<Long> values;
        Map<String, Long> map = this.sizeBytesByUrl;
        l = null;
        if (map.isEmpty()) {
            map = null;
        }
        if (map != null && (values = map.values()) != null) {
            Iterator<T> it = values.iterator();
            long j = 0;
            while (it.hasNext()) {
                j += ((Number) it.next()).longValue();
            }
            l = Long.valueOf(j);
        }
        return l;
    }

    public final synchronized Long getCachingTimeMs() {
        InterfaceC0540IA interfaceC0540IA = this.firstStart;
        if (interfaceC0540IA == null) {
            return null;
        }
        InterfaceC0540IA interfaceC0540IA2 = this.lastEnd;
        if (interfaceC0540IA2 == null) {
            return null;
        }
        return Long.valueOf(C1691ZX.m9000f(((C8765Cb2) interfaceC0540IA2).m1261d(interfaceC0540IA)));
    }

    public final synchronized Snapshot snapshot() {
        Boolean cacheHit;
        Long cachedAssetSizeBytes;
        Long cachingTimeMs;
        Integer valueOf;
        cacheHit = getCacheHit();
        cachedAssetSizeBytes = getCachedAssetSizeBytes();
        cachingTimeMs = getCachingTimeMs();
        valueOf = Integer.valueOf(this.requestedUrls.size());
        return new Snapshot(cacheHit, cachedAssetSizeBytes, cachingTimeMs, valueOf.intValue() > 0 ? valueOf : null, this.requestedUrls.isEmpty() ? null : Integer.valueOf(this.cachedUrls.size()));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object track(java.lang.String r6, kotlin.jvm.functions.Function1 r7, kotlin.jvm.functions.Function1 r8, p000.InterfaceC8489yF r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.unity3d.ads.core.data.model.AssetCacheTracker$track$1
            if (r0 == 0) goto L13
            r0 = r9
            com.unity3d.ads.core.data.model.AssetCacheTracker$track$1 r0 = (com.unity3d.ads.core.data.model.AssetCacheTracker$track$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.data.model.AssetCacheTracker$track$1 r0 = new com.unity3d.ads.core.data.model.AssetCacheTracker$track$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r6 = r0.L$2
            IA r6 = (p000.InterfaceC0540IA) r6
            java.lang.Object r7 = r0.L$1
            r8 = r7
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r7 = r0.L$0
            java.lang.String r7 = (java.lang.String) r7
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L38
            r4 = r9
            r9 = r6
            r6 = r7
            r7 = r4
            goto L5f
        L38:
            r8 = move-exception
            r9 = r6
            r6 = r7
            goto L70
        L3c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L44:
            p000.AbstractC13426uh0.m34954S(r9)
            r5.requestStarted(r6)
            Db2 r9 = r5.timeSource
            Cb2 r9 = r9.mo1548n()
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L6f
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L6f
            r0.L$2 = r9     // Catch: java.lang.Throwable -> L6f
            r0.label = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r7 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L6f
            if (r7 != r1) goto L5f
            return r1
        L5f:
            Db2 r0 = r5.timeSource
            Cb2 r0 = r0.mo1548n()
            java.lang.Object r8 = r8.invoke(r7)
            com.unity3d.ads.core.data.model.AssetCacheTracker$CachedAsset r8 = (com.unity3d.ads.core.data.model.AssetCacheTracker.CachedAsset) r8
            r5.requestFinished(r6, r9, r0, r8)
            return r7
        L6f:
            r8 = move-exception
        L70:
            Db2 r7 = r5.timeSource
            Cb2 r7 = r7.mo1548n()
            r0 = 0
            r5.requestFinished(r6, r9, r7, r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.model.AssetCacheTracker.track(java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, yF):java.lang.Object");
    }

    public AssetCacheTracker(InterfaceC8819Db2 interfaceC8819Db2) {
        AbstractC10379bz0.m10865q(interfaceC8819Db2, "timeSource");
        this.timeSource = interfaceC8819Db2;
        this.sizeBytesByUrl = new LinkedHashMap();
        this.requestedUrls = new LinkedHashSet();
        this.cachedUrls = new LinkedHashSet();
    }

    public /* synthetic */ AssetCacheTracker(InterfaceC8819Db2 interfaceC8819Db2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C6505eZ.f44226j : interfaceC8819Db2);
    }
}
