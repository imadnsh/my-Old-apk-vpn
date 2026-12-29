.class public final Lcom/unity3d/ads/core/data/model/AssetCacheTracker;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;,
        Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Companion;,
        Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010#\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u000c\u0018\u0000 42\u00020\u0001:\u0003564B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ1\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011JR\u0010\u0016\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u0015\u001a\u0018\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00132\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0013H\u0086@\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010\u001eR \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u001a\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00060$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R\u001a\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u00060$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010)R\u0013\u0010.\u001a\u0004\u0018\u00010+8F\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010-R\u0013\u00101\u001a\u0004\u0018\u00010!8F\u00a2\u0006\u0006\u001a\u0004\u0008/\u00100R\u0013\u00103\u001a\u0004\u0018\u00010!8F\u00a2\u0006\u0006\u001a\u0004\u00082\u00100\u00a8\u00067"
    }
    d2 = {
        "Lcom/unity3d/ads/core/data/model/AssetCacheTracker;",
        "",
        "LDb2;",
        "timeSource",
        "<init>",
        "(LDb2;)V",
        "",
        "url",
        "LTi2;",
        "requestStarted",
        "(Ljava/lang/String;)V",
        "LIA;",
        "start",
        "end",
        "Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;",
        "cachedAsset",
        "requestFinished",
        "(Ljava/lang/String;LIA;LIA;Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;)V",
        "T",
        "Lkotlin/Function1;",
        "LyF;",
        "request",
        "track",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;",
        "Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;",
        "snapshot",
        "()Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;",
        "LDb2;",
        "",
        "requestCount",
        "I",
        "cacheHitCount",
        "",
        "",
        "sizeBytesByUrl",
        "Ljava/util/Map;",
        "",
        "requestedUrls",
        "Ljava/util/Set;",
        "cachedUrls",
        "firstStart",
        "LIA;",
        "lastEnd",
        "",
        "getCacheHit",
        "()Ljava/lang/Boolean;",
        "cacheHit",
        "getCachedAssetSizeBytes",
        "()Ljava/lang/Long;",
        "cachedAssetSizeBytes",
        "getCachingTimeMs",
        "cachingTimeMs",
        "Companion",
        "CachedAsset",
        "Snapshot",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Companion;

.field public static final MANDATORY_PRIORITY:I


# instance fields
.field private cacheHitCount:I

.field private final cachedUrls:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private firstStart:LIA;

.field private lastEnd:LIA;

.field private requestCount:I

.field private final requestedUrls:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final sizeBytesByUrl:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private final timeSource:LDb2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->Companion:Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;-><init>(LDb2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LDb2;)V
    .locals 1

    const-string v0, "timeSource"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->timeSource:LDb2;

    .line 4
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->sizeBytesByUrl:Ljava/util/Map;

    .line 5
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->requestedUrls:Ljava/util/Set;

    .line 6
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->cachedUrls:Ljava/util/Set;

    return-void
.end method

.method public synthetic constructor <init>(LDb2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 7
    sget-object p1, LeZ;->j:LeZ;

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;-><init>(LDb2;)V

    return-void
.end method

.method private final declared-synchronized requestFinished(Ljava/lang/String;LIA;LIA;Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->firstStart:LIA;

    if-eqz v0, :cond_0

    const-string v1, "b"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v0

    check-cast v1, LCb2;

    invoke-virtual {v1, p2}, LCb2;->compareTo(Ljava/lang/Object;)I

    move-result v1

    if-gtz v1, :cond_0

    move-object p2, v0

    :cond_0
    iput-object p2, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->firstStart:LIA;

    iget-object p2, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->lastEnd:LIA;

    if-eqz p2, :cond_1

    invoke-static {p2, p3}, LHP;->H(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    move-result-object p2

    move-object p3, p2

    check-cast p3, LIA;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    iput-object p3, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->lastEnd:LIA;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p4, :cond_2

    monitor-exit p0

    return-void

    :cond_2
    :try_start_1
    iget-object p2, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->cachedUrls:Ljava/util/Set;

    invoke-interface {p2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {p4}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;->getFromCache()Z

    move-result p2

    if-eqz p2, :cond_3

    iget p2, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->cacheHitCount:I

    add-int/lit8 p2, p2, 0x1

    iput p2, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->cacheHitCount:I

    :cond_3
    invoke-virtual {p4}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;->getSizeBytes()J

    move-result-wide p2

    const-wide/16 v0, 0x0

    cmp-long p2, p2, v0

    if-ltz p2, :cond_4

    iget-object p2, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->sizeBytesByUrl:Ljava/util/Map;

    invoke-virtual {p4}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;->getSizeBytes()J

    move-result-wide p3

    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_4
    monitor-exit p0

    return-void

    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method private final declared-synchronized requestStarted(Ljava/lang/String;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget v0, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->requestCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->requestCount:I

    iget-object v0, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->requestedUrls:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method


# virtual methods
.method public final declared-synchronized getCacheHit()Ljava/lang/Boolean;
    .locals 2

    monitor-enter p0

    :try_start_0
    iget v0, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->requestCount:I

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_1

    :cond_0
    iget v1, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->cacheHitCount:I

    if-ne v1, v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final declared-synchronized getCachedAssetSizeBytes()Ljava/lang/Long;
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->sizeBytesByUrl:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    if-eqz v0, :cond_2

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const-wide/16 v1, 0x0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    add-long/2addr v1, v3

    goto :goto_1

    :cond_1
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_2
    :goto_2
    monitor-exit p0

    return-object v2

    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final declared-synchronized getCachingTimeMs()Ljava/lang/Long;
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->firstStart:LIA;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    monitor-exit p0

    return-object v1

    :cond_0
    :try_start_1
    iget-object v2, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->lastEnd:LIA;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v2, :cond_1

    monitor-exit p0

    return-object v1

    :cond_1
    :try_start_2
    check-cast v2, LCb2;

    invoke-virtual {v2, v0}, LCb2;->d(LIA;)J

    move-result-wide v0

    invoke-static {v0, v1}, LZX;->f(J)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method

.method public final declared-synchronized snapshot()Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;
    .locals 7

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->getCacheHit()Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {p0}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->getCachedAssetSizeBytes()Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {p0}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->getCachingTimeMs()Ljava/lang/Long;

    move-result-object v3

    iget-object v0, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->requestedUrls:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v4

    const/4 v5, 0x0

    if-lez v4, :cond_0

    move-object v4, v0

    goto :goto_0

    :cond_0
    move-object v4, v5

    :goto_0
    iget-object v0, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->cachedUrls:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v6, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->requestedUrls:Ljava/util/Set;

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_1

    move-object v5, v0

    :cond_1
    new-instance v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;

    invoke-direct/range {v0 .. v5}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;-><init>(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final track(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1;",
            "Lkotlin/jvm/functions/Function1;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;

    iget v1, v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;

    invoke-direct {v0, p0, p4}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;-><init>(Lcom/unity3d/ads/core/data/model/AssetCacheTracker;LyF;)V

    :goto_0
    iget-object p4, v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->L$2:Ljava/lang/Object;

    check-cast p1, LIA;

    iget-object p2, v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->L$1:Ljava/lang/Object;

    move-object p3, p2

    check-cast p3, Lkotlin/jvm/functions/Function1;

    iget-object p2, v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->L$0:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    :try_start_0
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v4, p4

    move-object p4, p1

    move-object p1, p2

    move-object p2, v4

    goto :goto_1

    :catchall_0
    move-exception p3

    move-object p4, p1

    move-object p1, p2

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    invoke-direct {p0, p1}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->requestStarted(Ljava/lang/String;)V

    iget-object p4, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->timeSource:LDb2;

    invoke-interface {p4}, LDb2;->n()LCb2;

    move-result-object p4

    :try_start_1
    iput-object p1, v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->L$0:Ljava/lang/Object;

    iput-object p3, v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->L$1:Ljava/lang/Object;

    iput-object p4, v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->L$2:Ljava/lang/Object;

    iput v3, v0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->label:I

    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->timeSource:LDb2;

    invoke-interface {v0}, LDb2;->n()LCb2;

    move-result-object v0

    invoke-interface {p3, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;

    invoke-direct {p0, p1, p4, v0, p3}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->requestFinished(Ljava/lang/String;LIA;LIA;Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;)V

    return-object p2

    :catchall_1
    move-exception p3

    :goto_2
    iget-object p2, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->timeSource:LDb2;

    invoke-interface {p2}, LDb2;->n()LCb2;

    move-result-object p2

    const/4 v0, 0x0

    invoke-direct {p0, p1, p4, p2, v0}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->requestFinished(Ljava/lang/String;LIA;LIA;Lcom/unity3d/ads/core/data/model/AssetCacheTracker$CachedAsset;)V

    throw p3
.end method
