.class public final Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J2\u0010\u0019\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0086B\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;",
        "",
        "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;",
        "getOperativeEventApi",
        "Lcom/unity3d/ads/core/log/Logger;",
        "logger",
        "<init>",
        "(Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;Lcom/unity3d/ads/core/log/Logger;)V",
        "Lcom/unity3d/ads/core/data/model/LoadResult$Failure;",
        "failure",
        "",
        "messageFor",
        "(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)Ljava/lang/String;",
        "Lkg1;",
        "Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;",
        "assetCache",
        "LTi2;",
        "setAssetCache",
        "(Lkg1;Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;)V",
        "Lus;",
        "opportunityId",
        "Lcom/unity3d/ads/core/domain/LoadContext;",
        "loadContext",
        "",
        "isBanner",
        "invoke",
        "(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;Lus;Lcom/unity3d/ads/core/domain/LoadContext;ZLyF;)Ljava/lang/Object;",
        "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;",
        "Lcom/unity3d/ads/core/log/Logger;",
        "Companion",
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
.field public static final Companion:Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$Companion;


# instance fields
.field private final getOperativeEventApi:Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;

.field private final logger:Lcom/unity3d/ads/core/log/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;->Companion:Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;Lcom/unity3d/ads/core/log/Logger;)V
    .locals 1

    const-string v0, "getOperativeEventApi"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logger"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;->getOperativeEventApi:Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;->logger:Lcom/unity3d/ads/core/log/Logger;

    return-void
.end method

.method private final messageFor(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;->getThrowable()Ljava/lang/Throwable;

    move-result-object v0

    const-string v1, ""

    if-nez v0, :cond_2

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;->getReasonDebug()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    return-object v1

    :cond_0
    return-object p1

    :cond_1
    return-object v0

    :cond_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_3

    return-object v1

    :cond_3
    return-object p1
.end method

.method private final setAssetCache(Lkg1;Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;)V
    .locals 3

    invoke-virtual {p2}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;->getCacheHit()Ljava/lang/Boolean;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, p1, Lkg1;->a:Lmg1;

    invoke-virtual {v1, v0}, Lmg1;->b(Z)V

    :cond_0
    invoke-virtual {p2}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;->getCachedAssetSizeBytes()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object v2, p1, Lkg1;->a:Lmg1;

    invoke-virtual {v2, v0, v1}, Lmg1;->c(J)V

    :cond_1
    invoke-virtual {p2}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;->getCachingTimeMs()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object v2, p1, Lkg1;->a:Lmg1;

    invoke-virtual {v2, v0, v1}, Lmg1;->d(J)V

    :cond_2
    invoke-virtual {p2}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;->getMandatoryFilesRequested()Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    iget-object v1, p1, Lkg1;->a:Lmg1;

    invoke-virtual {v1, v0}, Lmg1;->i(I)V

    :cond_3
    invoke-virtual {p2}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;->getMandatoryFilesCached()Ljava/lang/Integer;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    iget-object p1, p1, Lkg1;->a:Lmg1;

    invoke-virtual {p1, p2}, Lmg1;->h(I)V

    :cond_4
    return-void
.end method


# virtual methods
.method public final invoke(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;Lus;Lcom/unity3d/ads/core/domain/LoadContext;ZLyF;)Ljava/lang/Object;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/LoadResult$Failure;",
            "Lus;",
            "Lcom/unity3d/ads/core/domain/LoadContext;",
            "Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p5

    instance-of v1, v0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;

    iget v2, v1, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;->label:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;->label:I

    :goto_0
    move-object v9, v1

    goto :goto_1

    :cond_0
    new-instance v1, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;

    invoke-direct {v1, p0, v0}, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;-><init>(Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v9, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v9, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;->label:I

    sget-object v10, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v10

    :catch_0
    move-exception v0

    move-object p1, v0

    goto/16 :goto_6

    :catch_1
    move-exception v0

    move-object p1, v0

    goto/16 :goto_7

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    sget-object v0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;->Companion:Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$Companion;

    invoke-virtual {v0, p1}, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$Companion;->errorTypeFor(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)Log1;

    move-result-object v0

    if-nez v0, :cond_3

    goto/16 :goto_5

    :cond_3
    const/4 v2, 0x0

    if-eqz p3, :cond_4

    invoke-virtual/range {p3 .. p3}, Lcom/unity3d/ads/core/domain/LoadContext;->getAdObject()Lcom/unity3d/ads/core/data/model/AdObject;

    move-result-object v4

    move-object v5, v2

    goto :goto_2

    :cond_4
    move-object v4, v2

    move-object v5, v4

    :goto_2
    :try_start_1
    iget-object v2, p0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;->getOperativeEventApi:Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;

    sget-object v6, Ltg1;->c:Ltg1;

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Lcom/unity3d/ads/core/data/model/AdObject;->getTrackingToken()Lus;

    move-result-object v7

    if-nez v7, :cond_6

    :cond_5
    sget-object v7, Lus;->b:Lrs;

    :cond_6
    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {}, Lng1;->n()Lmg1;

    move-result-object v8

    const-string v11, "newBuilder(...)"

    invoke-static {v8, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v11, Lkg1;

    invoke-direct {v11, v8}, Lkg1;-><init>(Lmg1;)V

    invoke-virtual {v8, v0}, Lmg1;->f(Log1;)V

    invoke-direct/range {p0 .. p1}, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;->messageFor(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)Ljava/lang/String;

    move-result-object v0

    const-string v12, "value"

    invoke-static {v0, v12}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v0}, Lmg1;->j(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/LoadResult$Failure;->getErrorToken()Lus;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-virtual {v8, p1}, Lmg1;->e(Lus;)V

    :cond_7
    if-eqz p3, :cond_8

    invoke-virtual/range {p3 .. p3}, Lcom/unity3d/ads/core/domain/LoadContext;->getStartTime()LLa2;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-static {p1}, Lcom/unity3d/ads/core/extensions/TimeExtensionsKt;->elapsedMillis(LLa2;)D

    move-result-wide v12

    double-to-long v12, v12

    invoke-virtual {v8, v12, v13}, Lmg1;->g(J)V

    :cond_8
    if-eqz v4, :cond_9

    invoke-virtual {v4}, Lcom/unity3d/ads/core/data/model/AdObject;->getAssetCacheTracker()Lcom/unity3d/ads/core/data/model/AssetCacheTracker;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->snapshot()Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-direct {p0, v11, p1}, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;->setAssetCache(Lkg1;Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;)V

    :cond_9
    invoke-virtual {v8}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p1

    const-string v0, "build(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lng1;

    invoke-virtual {p1}, LE1;->toByteString()Lus;

    move-result-object p1

    const-string v0, "toByteString(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v4, :cond_a

    invoke-virtual {v4}, Lcom/unity3d/ads/core/data/model/AdObject;->getPlayerServerId()Ljava/lang/String;

    move-result-object v0

    goto :goto_3

    :cond_a
    move-object v0, v5

    :goto_3
    sget-object v4, Le5;->e:Le5;

    if-eqz p4, :cond_b

    move-object v8, v4

    goto :goto_4

    :cond_b
    move-object v8, v5

    :goto_4
    iput v3, v9, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;->label:I

    move-object/from16 v4, p2

    move-object v3, v6

    move-object v5, v7

    move-object v6, p1

    move-object v7, v0

    invoke-virtual/range {v2 .. v9}, Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;->invoke(Ltg1;Lus;Lus;Lus;Ljava/lang/String;Le5;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v1, :cond_c

    return-object v1

    :cond_c
    :goto_5
    return-object v10

    :goto_6
    iget-object v0, p0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;->logger:Lcom/unity3d/ads/core/log/Logger;

    const-string v1, "Failed to send load_error operative event"

    invoke-interface {v0, v1, p1}, Lcom/unity3d/ads/core/log/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v10

    :goto_7
    throw p1
.end method
