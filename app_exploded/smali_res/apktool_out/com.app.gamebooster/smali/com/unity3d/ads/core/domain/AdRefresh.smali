.class public final Lcom/unity3d/ads/core/domain/AdRefresh;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0008\u0002\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J(\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0013\u00a2\u0006\u0004\u0008 \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010$R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010&R\u001a\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\'R8\u0010+\u001a&\u0012\u000c\u0012\n )*\u0004\u0018\u00010\u00180\u0018 )*\u0012\u0012\u000c\u0012\n )*\u0004\u0018\u00010\u00180\u0018\u0018\u00010*0(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/\u00a8\u00060"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/AdRefresh;",
        "",
        "LSG;",
        "scope",
        "Lcom/unity3d/ads/core/data/repository/AdRepository;",
        "adRepository",
        "Lcom/unity3d/ads/core/domain/CacheAssets;",
        "cacheAssets",
        "Lcom/unity3d/ads/core/domain/Refresh;",
        "refresh",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
        "sendDiagnosticEvent",
        "Ly90;",
        "",
        "broadcastEvents",
        "<init>",
        "(LSG;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/CacheAssets;Lcom/unity3d/ads/core/domain/Refresh;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ly90;)V",
        "Lcom/unity3d/ads/core/data/model/AdObject;",
        "adObject",
        "LTi2;",
        "refreshAd",
        "(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;",
        "Lcom/unity3d/ads/adplayer/DeferredAdPlayer;",
        "player",
        "Lus;",
        "token",
        "applyRefresh",
        "(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lus;LyF;)Ljava/lang/Object;",
        "Lcom/unity3d/ads/core/data/model/AdRefreshState;",
        "outcome",
        "report",
        "(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/data/model/AdRefreshState;)V",
        "startRequestObserver",
        "()V",
        "LSG;",
        "Lcom/unity3d/ads/core/data/repository/AdRepository;",
        "Lcom/unity3d/ads/core/domain/CacheAssets;",
        "Lcom/unity3d/ads/core/domain/Refresh;",
        "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
        "Ly90;",
        "",
        "kotlin.jvm.PlatformType",
        "",
        "refreshing",
        "Ljava/util/Set;",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "isRunning",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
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


# instance fields
.field private final adRepository:Lcom/unity3d/ads/core/data/repository/AdRepository;

.field private final broadcastEvents:Ly90;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly90;"
        }
    .end annotation
.end field

.field private final cacheAssets:Lcom/unity3d/ads/core/domain/CacheAssets;

.field private final isRunning:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final refresh:Lcom/unity3d/ads/core/domain/Refresh;

.field private final refreshing:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lus;",
            ">;"
        }
    .end annotation
.end field

.field private final scope:LSG;

.field private final sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;


# direct methods
.method public constructor <init>(LSG;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/CacheAssets;Lcom/unity3d/ads/core/domain/Refresh;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ly90;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "Lcom/unity3d/ads/core/data/repository/AdRepository;",
            "Lcom/unity3d/ads/core/domain/CacheAssets;",
            "Lcom/unity3d/ads/core/domain/Refresh;",
            "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;",
            "Ly90;",
            ")V"
        }
    .end annotation

    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheAssets"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "refresh"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sendDiagnosticEvent"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "broadcastEvents"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->scope:LSG;

    .line 3
    iput-object p2, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->adRepository:Lcom/unity3d/ads/core/data/repository/AdRepository;

    .line 4
    iput-object p3, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->cacheAssets:Lcom/unity3d/ads/core/domain/CacheAssets;

    .line 5
    iput-object p4, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->refresh:Lcom/unity3d/ads/core/domain/Refresh;

    .line 6
    iput-object p5, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    .line 7
    iput-object p6, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->broadcastEvents:Ly90;

    .line 8
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    invoke-static {p1}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object p1

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->refreshing:Ljava/util/Set;

    .line 9
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->isRunning:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method public synthetic constructor <init>(LSG;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/CacheAssets;Lcom/unity3d/ads/core/domain/Refresh;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ly90;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_0

    .line 10
    sget-object p6, Lcom/unity3d/ads/adplayer/AdPlayer;->Companion:Lcom/unity3d/ads/adplayer/AdPlayer$Companion;

    invoke-virtual {p6}, Lcom/unity3d/ads/adplayer/AdPlayer$Companion;->getBroadcastEventChannel()LS31;

    move-result-object p6

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 11
    invoke-direct/range {v0 .. v6}, Lcom/unity3d/ads/core/domain/AdRefresh;-><init>(LSG;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/CacheAssets;Lcom/unity3d/ads/core/domain/Refresh;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ly90;)V

    return-void
.end method

.method public static synthetic a(Lc5;Lt5;)Lt5;
    .locals 0

    invoke-static {p0, p1}, Lcom/unity3d/ads/core/domain/AdRefresh;->applyRefresh$lambda$7$lambda$6(Lc5;Lt5;)Lt5;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$applyRefresh(Lcom/unity3d/ads/core/domain/AdRefresh;Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lus;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/unity3d/ads/core/domain/AdRefresh;->applyRefresh(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lus;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getAdRepository$p(Lcom/unity3d/ads/core/domain/AdRefresh;)Lcom/unity3d/ads/core/data/repository/AdRepository;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->adRepository:Lcom/unity3d/ads/core/data/repository/AdRepository;

    return-object p0
.end method

.method public static final synthetic access$getRefreshing$p(Lcom/unity3d/ads/core/domain/AdRefresh;)Ljava/util/Set;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->refreshing:Ljava/util/Set;

    return-object p0
.end method

.method public static final synthetic access$refreshAd(Lcom/unity3d/ads/core/domain/AdRefresh;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AdRefresh;->refreshAd(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final applyRefresh(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lus;LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "Lcom/unity3d/ads/adplayer/DeferredAdPlayer;",
            "Lus;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;

    iget v1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;

    invoke-direct {v0, p0, p4}, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;-><init>(Lcom/unity3d/ads/core/domain/AdRefresh;LyF;)V

    :goto_0
    iget-object p4, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->L$2:Ljava/lang/Object;

    check-cast p1, Lc5;

    iget-object p2, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->L$1:Ljava/lang/Object;

    check-cast p2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    iget-object p3, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->L$0:Ljava/lang/Object;

    check-cast p3, Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->L$1:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    iget-object p1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p4, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->refresh:Lcom/unity3d/ads/core/domain/Refresh;

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/AdObject;->getOpportunityId()Lus;

    move-result-object v2

    iput-object p1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->L$1:Ljava/lang/Object;

    iput v4, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->label:I

    invoke-interface {p4, v2, p3, v0}, Lcom/unity3d/ads/core/domain/Refresh;->invoke(Lus;Lus;LyF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    move-object p3, p4

    check-cast p3, Lc5;

    invoke-virtual {p3}, Lc5;->l()Z

    move-result p4

    if-eqz p4, :cond_6

    invoke-virtual {p3}, Lc5;->i()LL10;

    move-result-object p4

    invoke-virtual {p4}, LL10;->g()LM10;

    move-result-object p4

    sget-object v0, LM10;->l:LM10;

    if-ne p4, v0, :cond_5

    sget-object p4, Lcom/unity3d/ads/core/data/model/AdRefreshState;->REUSE_NO_FILL:Lcom/unity3d/ads/core/data/model/AdRefreshState;

    goto :goto_6

    :cond_5
    sget-object p4, Lcom/unity3d/ads/core/data/model/AdRefreshState;->REUSE_ERROR:Lcom/unity3d/ads/core/data/model/AdRefreshState;

    goto :goto_6

    :cond_6
    invoke-virtual {p3}, Lc5;->e()Lus;

    move-result-object p4

    invoke-virtual {p4}, Lus;->isEmpty()Z

    move-result p4

    if-nez p4, :cond_a

    invoke-virtual {p3}, Lc5;->k()Z

    move-result p4

    if-eqz p4, :cond_a

    invoke-virtual {p3}, Lc5;->g()LXt;

    move-result-object p4

    invoke-virtual {p4}, LXt;->g()Lky0;

    move-result-object p4

    invoke-interface {p4}, Ljava/util/List;->isEmpty()Z

    move-result p4

    if-eqz p4, :cond_7

    goto :goto_5

    :cond_7
    iget-object p4, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->cacheAssets:Lcom/unity3d/ads/core/domain/CacheAssets;

    invoke-virtual {p3}, Lc5;->g()LXt;

    move-result-object v2

    invoke-virtual {v2}, LXt;->g()Lky0;

    move-result-object v2

    const-string v4, "getAssetsToCacheList(...)"

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->L$1:Ljava/lang/Object;

    iput-object p3, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->L$2:Ljava/lang/Object;

    iput v3, v0, Lcom/unity3d/ads/core/domain/AdRefresh$applyRefresh$1;->label:I

    invoke-virtual {p4, p1, v2, v0}, Lcom/unity3d/ads/core/domain/CacheAssets;->invoke(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/util/List;LyF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_8

    :goto_2
    return-object v1

    :cond_8
    move-object v5, p3

    move-object p3, p1

    move-object p1, v5

    :goto_3
    check-cast p4, Ljava/lang/Boolean;

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p4

    if-nez p4, :cond_9

    sget-object p4, Lcom/unity3d/ads/core/data/model/AdRefreshState;->REUSE_ERROR:Lcom/unity3d/ads/core/data/model/AdRefreshState;

    :goto_4
    move-object v5, p3

    move-object p3, p1

    move-object p1, v5

    goto :goto_6

    :cond_9
    const/4 p4, 0x0

    goto :goto_4

    :cond_a
    :goto_5
    sget-object p4, Lcom/unity3d/ads/core/data/model/AdRefreshState;->REUSE_NO_FILL:Lcom/unity3d/ads/core/data/model/AdRefreshState;

    :goto_6
    if-nez p4, :cond_c

    new-instance p4, Lk0;

    const/4 v0, 0x4

    invoke-direct {p4, p3, v0}, Lk0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, p4}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->tryRefresh(Lkotlin/jvm/functions/Function1;)Z

    move-result p2

    if-eqz p2, :cond_b

    sget-object p2, Lcom/unity3d/ads/core/data/model/AdRefreshState;->REUSE_RELOADED:Lcom/unity3d/ads/core/data/model/AdRefreshState;

    :goto_7
    move-object p4, p2

    goto :goto_8

    :cond_b
    sget-object p2, Lcom/unity3d/ads/core/data/model/AdRefreshState;->REUSE_DURING_RELOAD:Lcom/unity3d/ads/core/data/model/AdRefreshState;

    goto :goto_7

    :cond_c
    :goto_8
    invoke-direct {p0, p1, p4}, Lcom/unity3d/ads/core/domain/AdRefresh;->report(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/data/model/AdRefreshState;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method private static final applyRefresh$lambda$7$lambda$6(Lc5;Lt5;)Lt5;
    .locals 2

    const-string v0, "stored"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/google/protobuf/e;->toBuilder()LHf0;

    move-result-object p1

    const-string v0, "toBuilder(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ls5;

    invoke-virtual {p0}, Lc5;->e()Lus;

    move-result-object v0

    const-string v1, "getAdData(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ls5;->b(Lus;)V

    invoke-virtual {p0}, Lc5;->f()Lus;

    move-result-object v0

    const-string v1, "getAdDataRefreshToken(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ls5;->c(Lus;)V

    invoke-virtual {p0}, Lc5;->j()Lus;

    move-result-object v0

    const-string v1, "getTrackingToken(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ls5;->i(Lus;)V

    invoke-virtual {p0}, Lc5;->g()LXt;

    move-result-object p0

    const-string v0, "getCampaignMetadata(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ls5;->e(LXt;)V

    invoke-virtual {p1}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object p0

    const-string p1, "build(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Lt5;

    return-object p0
.end method

.method public static synthetic b(Lcom/unity3d/ads/core/domain/AdRefresh;Ljava/lang/Throwable;)LTi2;
    .locals 0

    invoke-static {p0, p1}, Lcom/unity3d/ads/core/domain/AdRefresh;->startRequestObserver$lambda$2(Lcom/unity3d/ads/core/domain/AdRefresh;Ljava/lang/Throwable;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method private final refreshAd(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;

    iget v1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;

    invoke-direct {v0, p0, p2}, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;-><init>(Lcom/unity3d/ads/core/domain/AdRefresh;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    sget-object v6, LTi2;->a:LTi2;

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/unity3d/ads/core/data/model/AdObject;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_6

    :catchall_0
    move-exception p2

    goto/16 :goto_7

    :catch_0
    move-exception p1

    goto/16 :goto_9

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->L$2:Ljava/lang/Object;

    check-cast p1, Lt5;

    iget-object v2, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->L$1:Ljava/lang/Object;

    check-cast v2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    iget-object v4, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->L$0:Ljava/lang/Object;

    check-cast v4, Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v4

    goto :goto_4

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object p2

    instance-of v2, p2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    if-eqz v2, :cond_4

    check-cast p2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    move-object v2, p2

    goto :goto_1

    :cond_4
    move-object v2, v5

    :goto_1
    if-nez v2, :cond_5

    goto/16 :goto_a

    :cond_5
    invoke-virtual {v2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->getCurrentAd()Lt5;

    move-result-object p2

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Lt5;->p()LXt;

    move-result-object v7

    if-eqz v7, :cond_6

    invoke-virtual {v7}, LXt;->e()I

    move-result v7

    goto :goto_2

    :cond_6
    const/4 v7, 0x0

    :goto_2
    if-eqz p2, :cond_d

    invoke-virtual {p2}, Lt5;->o()Lus;

    move-result-object v8

    invoke-virtual {v8}, Lus;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_d

    if-gtz v7, :cond_7

    goto :goto_a

    :cond_7
    sget-object v8, LZX;->b:LYX;

    sget-object v8, LdY;->d:LdY;

    invoke-static {v7, v8}, LY51;->T(ILdY;)J

    move-result-wide v7

    iput-object p1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->L$0:Ljava/lang/Object;

    iput-object v2, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->L$2:Ljava/lang/Object;

    iput v4, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->label:I

    invoke-static {v7, v8}, LFB1;->I0(J)J

    move-result-wide v7

    invoke-static {v7, v8, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v1, :cond_8

    goto :goto_3

    :cond_8
    move-object v4, v6

    :goto_3
    if-ne v4, v1, :cond_9

    goto :goto_5

    :cond_9
    :goto_4
    invoke-virtual {v2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->isCommittedToShow()Z

    move-result v4

    if-eqz v4, :cond_a

    sget-object p2, Lcom/unity3d/ads/core/data/model/AdRefreshState;->REUSE_DURING_RELOAD:Lcom/unity3d/ads/core/data/model/AdRefreshState;

    invoke-direct {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AdRefresh;->report(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/data/model/AdRefreshState;)V

    return-object v6

    :cond_a
    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdRefreshState()Lcom/unity3d/ads/core/data/model/AdRefreshState;

    move-result-object v4

    if-nez v4, :cond_b

    sget-object v4, Lcom/unity3d/ads/core/data/model/AdRefreshState;->REUSE_DURING_RELOAD:Lcom/unity3d/ads/core/data/model/AdRefreshState;

    invoke-virtual {p1, v4}, Lcom/unity3d/ads/core/data/model/AdObject;->setAdRefreshState(Lcom/unity3d/ads/core/data/model/AdRefreshState;)V

    :cond_b
    :try_start_1
    invoke-virtual {p2}, Lt5;->o()Lus;

    move-result-object p2

    const-string v4, "getAdDataRefreshToken(...)"

    invoke-static {p2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->L$0:Ljava/lang/Object;

    iput-object v5, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->L$1:Ljava/lang/Object;

    iput-object v5, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->L$2:Ljava/lang/Object;

    iput v3, v0, Lcom/unity3d/ads/core/domain/AdRefresh$refreshAd$1;->label:I

    invoke-static {p0, p1, v2, p2, v0}, Lcom/unity3d/ads/core/domain/AdRefresh;->access$applyRefresh(Lcom/unity3d/ads/core/domain/AdRefresh;Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lus;LyF;)Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p2, v1, :cond_c

    :goto_5
    return-object v1

    :cond_c
    :goto_6
    move-object p2, v6

    goto :goto_8

    :goto_7
    invoke-static {p2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    :goto_8
    invoke-static {p2}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p2

    if-eqz p2, :cond_d

    sget-object p2, Lcom/unity3d/ads/core/data/model/AdRefreshState;->REUSE_ERROR:Lcom/unity3d/ads/core/data/model/AdRefreshState;

    invoke-direct {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AdRefresh;->report(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/data/model/AdRefreshState;)V

    goto :goto_a

    :goto_9
    throw p1

    :cond_d
    :goto_a
    return-object v6
.end method

.method private final report(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/data/model/AdRefreshState;)V
    .locals 11

    invoke-virtual {p1, p2}, Lcom/unity3d/ads/core/data/model/AdObject;->setAdRefreshState(Lcom/unity3d/ads/core/data/model/AdRefreshState;)V

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->sendDiagnosticEvent:Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;

    const-string v1, "reason"

    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p2

    invoke-static {v1, p2}, LLz;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v3

    const/16 v9, 0xea

    const/4 v10, 0x0

    const-string v1, "native_ad_refresh_outcome"

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v5, p1

    invoke-static/range {v0 .. v10}, Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$DefaultImpls;->invoke$default(Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lus;Lcom/unity3d/ads/MediationInfo;ILjava/lang/Object;)V

    return-void
.end method

.method private static final startRequestObserver$lambda$2(Lcom/unity3d/ads/core/domain/AdRefresh;Ljava/lang/Throwable;)LTi2;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->isRunning:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final startRequestObserver()V
    .locals 4

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->isRunning:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->broadcastEvents:Ly90;

    new-instance v1, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$$inlined$filter$1;

    invoke-direct {v1, v0, p0}, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$$inlined$filter$1;-><init>(Ly90;Lcom/unity3d/ads/core/domain/AdRefresh;)V

    new-instance v0, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;-><init>(Lcom/unity3d/ads/core/domain/AdRefresh;LyF;)V

    new-instance v2, LW90;

    const/4 v3, 0x2

    invoke-direct {v2, v1, v0, v3}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/AdRefresh;->scope:LSG;

    invoke-static {v2, v0}, LC90;->R(Ly90;LSG;)LzZ1;

    move-result-object v0

    new-instance v1, Lk0;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, Lk0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, LnB0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    return-void
.end method
