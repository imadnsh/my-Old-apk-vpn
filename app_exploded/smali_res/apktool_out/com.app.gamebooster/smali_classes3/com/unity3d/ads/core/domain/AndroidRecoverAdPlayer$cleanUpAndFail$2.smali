.class final Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.core.domain.AndroidRecoverAdPlayer$cleanUpAndFail$2"
    f = "AndroidRecoverAdPlayer.kt"
    l = {
        0x88
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->cleanUpAndFail(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;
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
.field final synthetic $adPlayerScope:LSG;

.field final synthetic $newContainer:Lcom/unity3d/ads/adplayer/WebViewContainer;

.field final synthetic $newPlayer:Lcom/unity3d/ads/adplayer/AdPlayer;

.field label:I

.field final synthetic this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;",
            "Lcom/unity3d/ads/adplayer/AdPlayer;",
            "Lcom/unity3d/ads/adplayer/WebViewContainer;",
            "LSG;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->$newPlayer:Lcom/unity3d/ads/adplayer/AdPlayer;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->$newContainer:Lcom/unity3d/ads/adplayer/WebViewContainer;

    iput-object p4, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->$adPlayerScope:LSG;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;

    iget-object v2, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->$newPlayer:Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v3, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->$newContainer:Lcom/unity3d/ads/adplayer/WebViewContainer;

    iget-object v4, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->$adPlayerScope:LSG;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;-><init>(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->$newPlayer:Lcom/unity3d/ads/adplayer/AdPlayer;

    iget-object v3, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->$newContainer:Lcom/unity3d/ads/adplayer/WebViewContainer;

    iget-object v4, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->$adPlayerScope:LSG;

    iput v2, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$2;->label:I

    invoke-static {p1, v1, v3, v4, p0}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->access$destroy(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
