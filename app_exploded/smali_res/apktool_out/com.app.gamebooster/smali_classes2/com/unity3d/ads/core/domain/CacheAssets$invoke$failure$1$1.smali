.class final Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.core.domain.CacheAssets$invoke$failure$1$1"
    f = "CacheAssets.kt"
    l = {
        0x1f
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/CacheAssets;->invoke(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/util/List;LyF;)Ljava/lang/Object;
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
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LSG;",
        "",
        "Lcom/unity3d/ads/core/data/model/CacheResult;",
        "<anonymous>",
        "(LSG;)Ljava/util/List;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $adObject:Lcom/unity3d/ads/core/data/model/AdObject;

.field final synthetic $required:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LWt;",
            ">;"
        }
    .end annotation
.end field

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/unity3d/ads/core/domain/CacheAssets;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/unity3d/ads/core/domain/CacheAssets;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LWt;",
            ">;",
            "Lcom/unity3d/ads/core/domain/CacheAssets;",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->$required:Ljava/util/List;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->this$0:Lcom/unity3d/ads/core/domain/CacheAssets;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->$adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->$required:Ljava/util/List;

    iget-object v2, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->this$0:Lcom/unity3d/ads/core/domain/CacheAssets;

    iget-object v3, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->$adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-direct {v0, v1, v2, v3, p2}, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;-><init>(Ljava/util/List;Lcom/unity3d/ads/core/domain/CacheAssets;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)V

    iput-object p1, v0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(LSG;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->L$0:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->$required:Ljava/util/List;

    check-cast v1, Ljava/lang/Iterable;

    iget-object v3, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->this$0:Lcom/unity3d/ads/core/domain/CacheAssets;

    iget-object v4, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->$adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v1, v6}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LWt;

    new-instance v7, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1$1$1;

    const/4 v8, 0x0

    invoke-direct {v7, v3, v6, v4, v8}, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1$1$1;-><init>(Lcom/unity3d/ads/core/domain/CacheAssets;LWt;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)V

    invoke-static {p1, v7}, Lth0;->c(LSG;Lkotlin/jvm/functions/Function2;)LvQ;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    iput v2, p0, Lcom/unity3d/ads/core/domain/CacheAssets$invoke$failure$1$1;->label:I

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, Ls00;->a:Ls00;

    goto :goto_1

    :cond_3
    new-instance p1, Lnl;

    const/4 v1, 0x0

    new-array v1, v1, [LuQ;

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [LuQ;

    invoke-direct {p1, v1}, Lnl;-><init>([LuQ;)V

    invoke-virtual {p1, p0}, Lnl;->a(LP32;)Ljava/lang/Object;

    move-result-object p1

    :goto_1
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    return-object p1
.end method
