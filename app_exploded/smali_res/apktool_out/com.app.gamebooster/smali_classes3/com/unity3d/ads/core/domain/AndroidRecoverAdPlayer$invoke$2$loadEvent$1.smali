.class final Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$invoke$2$loadEvent$1"
    f = "AndroidRecoverAdPlayer.kt"
    l = {
        0x4a,
        0x4c,
        0x56,
        0x57
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->invoke(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;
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
        "Lcom/unity3d/ads/adplayer/model/LoadEvent;",
        "<anonymous>",
        "(LSG;)Lcom/unity3d/ads/adplayer/model/LoadEvent;"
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

.field final synthetic $adPlayerScope:LSG;

.field final synthetic $loadData:Lcom/unity3d/ads/core/data/model/AdViewerLoadData;

.field final synthetic $newContainer:LYE1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LYE1;"
        }
    .end annotation
.end field

.field final synthetic $newPlayer:LYE1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LYE1;"
        }
    .end annotation
.end field

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/data/model/AdObject;LSG;Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;LYE1;LYE1;Lcom/unity3d/ads/core/data/model/AdViewerLoadData;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AdObject;",
            "LSG;",
            "Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;",
            "LYE1;",
            "LYE1;",
            "Lcom/unity3d/ads/core/data/model/AdViewerLoadData;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adPlayerScope:LSG;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;

    iput-object p4, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$newContainer:LYE1;

    iput-object p5, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$newPlayer:LYE1;

    iput-object p6, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$loadData:Lcom/unity3d/ads/core/data/model/AdViewerLoadData;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    iget-object v2, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adPlayerScope:LSG;

    iget-object v3, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;

    iget-object v4, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$newContainer:LYE1;

    iget-object v5, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$newPlayer:LYE1;

    iget-object v6, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$loadData:Lcom/unity3d/ads/core/data/model/AdViewerLoadData;

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;-><init>(Lcom/unity3d/ads/core/data/model/AdObject;LSG;Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;LYE1;LYE1;Lcom/unity3d/ads/core/data/model/AdViewerLoadData;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->label:I

    const/4 v2, 0x4

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_4

    if-eq v1, v5, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->L$0:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/ads/adplayer/AdPlayer;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_2
    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->L$0:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/ads/adplayer/WebViewContainer;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adPlayerScope:LSG;

    new-instance v6, Lcom/unity3d/ads/core/data/model/CoroutineOpportunity;

    iget-object v7, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-virtual {v7}, Lcom/unity3d/ads/core/data/model/AdObject;->getOpportunityId()Lus;

    move-result-object v7

    invoke-direct {v6, v7}, Lcom/unity3d/ads/core/data/model/CoroutineOpportunity;-><init>(Lus;)V

    invoke-static {v1, v6}, LZI;->M(LSG;LHG;)LuF;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/unity3d/ads/core/data/model/AdObject;->setAdScope(LSG;)V

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;

    invoke-static {p1}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->access$getGetWebViewContainerUseCase$p(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;)Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;

    move-result-object p1

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adPlayerScope:LSG;

    iget-object v6, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    iput v5, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->label:I

    invoke-interface {p1, v1, v6, p0}, Lcom/unity3d/ads/core/domain/GetWebViewContainerUseCase;->invoke(LSG;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto/16 :goto_3

    :cond_5
    :goto_0
    move-object v1, p1

    check-cast v1, Lcom/unity3d/ads/adplayer/WebViewContainer;

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$newContainer:LYE1;

    iput-object v1, p1, LYE1;->a:Ljava/lang/Object;

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;

    invoke-static {p1}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->access$getGetWebViewBridge$p(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;)Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;

    move-result-object p1

    iget-object v5, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adPlayerScope:LSG;

    iput-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->L$0:Ljava/lang/Object;

    iput v4, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->label:I

    invoke-interface {p1, v1, v5, p0}, Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;->invoke(Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_3

    :cond_6
    :goto_1
    check-cast p1, Lcom/unity3d/ads/adplayer/WebViewBridge;

    iget-object v4, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;

    invoke-static {v4}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->access$getGetAdPlayer$p(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;)Lcom/unity3d/ads/core/domain/GetAdPlayer;

    move-result-object v4

    iget-object v5, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-virtual {v5}, Lcom/unity3d/ads/core/data/model/AdObject;->getAdType()LjT;

    move-result-object v6

    invoke-interface {v4, p1, v1, v5, v6}, Lcom/unity3d/ads/core/domain/GetAdPlayer;->invoke(Lcom/unity3d/ads/adplayer/WebViewBridge;Lcom/unity3d/ads/adplayer/WebViewContainer;Lcom/unity3d/ads/core/data/model/AdObject;LjT;)Lcom/unity3d/ads/adplayer/AdPlayer;

    move-result-object v4

    iget-object v5, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$newPlayer:LYE1;

    iput-object v4, v5, LYE1;->a:Ljava/lang/Object;

    iget-object v5, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-virtual {v5, v4}, Lcom/unity3d/ads/core/data/model/AdObject;->setAdPlayer(Lcom/unity3d/ads/adplayer/AdPlayer;)V

    iget-object v5, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;

    invoke-static {v5}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->access$getGetHandleInvocationsFromAdViewer$p(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;)Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;

    move-result-object v5

    iget-object v6, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$loadData:Lcom/unity3d/ads/core/data/model/AdViewerLoadData;

    invoke-virtual {v6}, Lcom/unity3d/ads/core/data/model/AdViewerLoadData;->getAdData()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$loadData:Lcom/unity3d/ads/core/data/model/AdViewerLoadData;

    invoke-virtual {v7}, Lcom/unity3d/ads/core/data/model/AdViewerLoadData;->getImpressionConfiguration()Ljava/lang/String;

    move-result-object v7

    iget-object v8, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$loadData:Lcom/unity3d/ads/core/data/model/AdViewerLoadData;

    invoke-virtual {v8}, Lcom/unity3d/ads/core/data/model/AdViewerLoadData;->getAdDataRefreshToken()Ljava/lang/String;

    move-result-object v8

    iget-object v9, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$adObject:Lcom/unity3d/ads/core/data/model/AdObject;

    invoke-virtual {v5, v6, v8, v7, v9}, Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;->invoke(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;)Ljava/util/Map;

    move-result-object v5

    invoke-interface {p1, v5}, Lcom/unity3d/ads/adplayer/WebViewBridge;->setExposedFunctions(Ljava/util/Map;)V

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->$loadData:Lcom/unity3d/ads/core/data/model/AdViewerLoadData;

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/AdViewerLoadData;->getWebViewUrl()Ljava/lang/String;

    move-result-object p1

    iput-object v4, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->L$0:Ljava/lang/Object;

    iput v3, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->label:I

    invoke-interface {v1, p1, p0}, Lcom/unity3d/ads/adplayer/WebViewContainer;->loadUrl(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    goto :goto_3

    :cond_7
    move-object v1, v4

    :goto_2
    invoke-interface {v1}, Lcom/unity3d/ads/adplayer/AdPlayer;->getOnLoadEvent()Ly90;

    move-result-object p1

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->L$0:Ljava/lang/Object;

    iput v2, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$invoke$2$loadEvent$1;->label:I

    invoke-static {p1, p0}, LC90;->c0(Ly90;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    :goto_3
    return-object v0

    :cond_8
    return-object p1
.end method
