.class final Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.core.domain.CommonCacheFile$invoke$getFile$1"
    f = "CommonCacheFile.kt"
    l = {
        0x24
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/CommonCacheFile;->invoke(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lorg/json/JSONArray;IILjava/lang/Boolean;LHe0;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        "Lcom/unity3d/ads/core/data/model/CacheResult;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $headers:Lorg/json/JSONArray;

.field final synthetic $intervalMs:I

.field final synthetic $onProgress:LHe0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LHe0;"
        }
    .end annotation
.end field

.field final synthetic $priority:I

.field final synthetic $url:Ljava/lang/String;

.field label:I

.field final synthetic this$0:Lcom/unity3d/ads/core/domain/CommonCacheFile;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/domain/CommonCacheFile;Ljava/lang/String;Lorg/json/JSONArray;IILHe0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/domain/CommonCacheFile;",
            "Ljava/lang/String;",
            "Lorg/json/JSONArray;",
            "II",
            "LHe0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->this$0:Lcom/unity3d/ads/core/domain/CommonCacheFile;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$url:Ljava/lang/String;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$headers:Lorg/json/JSONArray;

    iput p4, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$priority:I

    iput p5, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$intervalMs:I

    iput-object p6, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$onProgress:LHe0;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p7}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->this$0:Lcom/unity3d/ads/core/domain/CommonCacheFile;

    iget-object v2, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$url:Ljava/lang/String;

    iget-object v3, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$headers:Lorg/json/JSONArray;

    iget v4, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$priority:I

    iget v5, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$intervalMs:I

    iget-object v6, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$onProgress:LHe0;

    move-object v7, p1

    invoke-direct/range {v0 .. v7}, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;-><init>(Lcom/unity3d/ads/core/domain/CommonCacheFile;Ljava/lang/String;Lorg/json/JSONArray;IILHe0;LyF;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->invoke(LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->label:I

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

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->this$0:Lcom/unity3d/ads/core/domain/CommonCacheFile;

    invoke-static {p1}, Lcom/unity3d/ads/core/domain/CommonCacheFile;->access$getCacheRepository$p(Lcom/unity3d/ads/core/domain/CommonCacheFile;)Lcom/unity3d/ads/core/data/repository/CacheRepository;

    move-result-object v3

    iget-object v4, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$url:Ljava/lang/String;

    iget-object v5, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$headers:Lorg/json/JSONArray;

    iget v6, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$priority:I

    iget v7, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$intervalMs:I

    iget-object v8, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->$onProgress:LHe0;

    iput v2, p0, Lcom/unity3d/ads/core/domain/CommonCacheFile$invoke$getFile$1;->label:I

    move-object v9, p0

    invoke-interface/range {v3 .. v9}, Lcom/unity3d/ads/core/data/repository/CacheRepository;->getFile(Ljava/lang/String;Lorg/json/JSONArray;IILHe0;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    return-object p1
.end method
