.class final Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$2"
    f = "AdRefresh.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/AdRefresh;->startRequestObserver()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "LTi2;",
        "<anonymous>",
        "(Ljava/lang/String;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field label:I

.field final synthetic this$0:Lcom/unity3d/ads/core/domain/AdRefresh;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/domain/AdRefresh;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/domain/AdRefresh;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;->this$0:Lcom/unity3d/ads/core/domain/AdRefresh;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method

.method public static synthetic d(Lcom/unity3d/ads/core/domain/AdRefresh;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Throwable;)LTi2;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;->invokeSuspend$lambda$1$lambda$0(Lcom/unity3d/ads/core/domain/AdRefresh;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Throwable;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method private static final invokeSuspend$lambda$1$lambda$0(Lcom/unity3d/ads/core/domain/AdRefresh;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Throwable;)LTi2;
    .locals 0

    invoke-static {p0}, Lcom/unity3d/ads/core/domain/AdRefresh;->access$getRefreshing$p(Lcom/unity3d/ads/core/domain/AdRefresh;)Ljava/util/Set;

    move-result-object p0

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/AdObject;->getOpportunityId()Lus;

    move-result-object p1

    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance p1, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;->this$0:Lcom/unity3d/ads/core/domain/AdRefresh;

    invoke-direct {p1, v0, p2}, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;-><init>(Lcom/unity3d/ads/core/domain/AdRefresh;LyF;)V

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;->invoke(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;->label:I

    if-nez v0, :cond_2

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;->this$0:Lcom/unity3d/ads/core/domain/AdRefresh;

    invoke-static {p1}, Lcom/unity3d/ads/core/domain/AdRefresh;->access$getAdRepository$p(Lcom/unity3d/ads/core/domain/AdRefresh;)Lcom/unity3d/ads/core/data/repository/AdRepository;

    move-result-object p1

    invoke-interface {p1}, Lcom/unity3d/ads/core/data/repository/AdRepository;->getAllAds()Ljava/util/Map;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2;->this$0:Lcom/unity3d/ads/core/domain/AdRefresh;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-virtual {v1}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdPlayer()Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v2

    instance-of v2, v2, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    if-eqz v2, :cond_0

    invoke-static {v0}, Lcom/unity3d/ads/core/domain/AdRefresh;->access$getRefreshing$p(Lcom/unity3d/ads/core/domain/AdRefresh;)Ljava/util/Set;

    move-result-object v2

    invoke-virtual {v1}, Lcom/unity3d/ads/core/data/model/AdObject;->getOpportunityId()Lus;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdScope()LSG;

    move-result-object v2

    new-instance v3, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2$1$1;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v1, v4}, Lcom/unity3d/ads/core/domain/AdRefresh$startRequestObserver$2$1$1;-><init>(Lcom/unity3d/ads/core/domain/AdRefresh;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)V

    const/4 v5, 0x3

    invoke-static {v2, v4, v4, v3, v5}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v2

    new-instance v3, Lcom/unity3d/ads/core/domain/a;

    invoke-direct {v3, v0, v1}, Lcom/unity3d/ads/core/domain/a;-><init>(Lcom/unity3d/ads/core/domain/AdRefresh;Lcom/unity3d/ads/core/data/model/AdObject;)V

    invoke-virtual {v2, v3}, LnB0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    goto :goto_0

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
