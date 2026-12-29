.class final Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.core.domain.LoadAdViewer$invoke$4"
    f = "LoadAdViewer.kt"
    l = {
        0x6f,
        0x71
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/LoadAdViewer;->invoke(Lcom/unity3d/ads/core/data/model/AdObject;Lt5;Ljava/lang/String;LjT;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;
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
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LSG;",
        "LTi2;",
        "<anonymous>",
        "(LSG;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $container:Lcom/unity3d/ads/adplayer/WebViewContainer;

.field final synthetic $player:LYE1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LYE1;"
        }
    .end annotation
.end field

.field label:I


# direct methods
.method public constructor <init>(LYE1;Lcom/unity3d/ads/adplayer/WebViewContainer;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LYE1;",
            "Lcom/unity3d/ads/adplayer/WebViewContainer;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->$player:LYE1;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->$container:Lcom/unity3d/ads/adplayer/WebViewContainer;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance p1, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->$player:LYE1;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->$container:Lcom/unity3d/ads/adplayer/WebViewContainer;

    invoke-direct {p1, v0, v1, p2}, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;-><init>(LYE1;Lcom/unity3d/ads/adplayer/WebViewContainer;LyF;)V

    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->label:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->$player:LYE1;

    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    if-eqz p1, :cond_3

    check-cast p1, Lcom/unity3d/ads/adplayer/AdPlayer;

    iput v3, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->label:I

    invoke-interface {p1, p0}, Lcom/unity3d/ads/adplayer/AdPlayer;->destroy(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_1

    :cond_3
    iget-object p1, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->$container:Lcom/unity3d/ads/adplayer/WebViewContainer;

    iput v2, p0, Lcom/unity3d/ads/core/domain/LoadAdViewer$invoke$4;->label:I

    invoke-interface {p1, p0}, Lcom/unity3d/ads/adplayer/WebViewContainer;->destroy(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
