.class final Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$2"
    f = "DeferredAdPlayer.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->prepare(LyF;)Ljava/lang/Object;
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
.field final synthetic $previous:Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/unity3d/ads/adplayer/DeferredAdPlayer;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/adplayer/DeferredAdPlayer;",
            "Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->this$0:Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    iput-object p2, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->$previous:Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;

    iget-object v1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->this$0:Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    iget-object v2, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->$previous:Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;

    invoke-direct {v0, v1, v2, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;LyF;)V

    iput-object p1, v0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->L$0:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->label:I

    if-nez v0, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->L$0:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object v0, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->this$0:Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    new-instance v1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2$1;

    iget-object v2, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->$previous:Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;

    const/4 v3, 0x0

    invoke-direct {v1, v0, v2, v3}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2$1;-><init>(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage;LyF;)V

    const/4 v2, 0x3

    invoke-static {p1, v3, v3, v1, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->access$setLoading$p(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;LZA0;)V

    iget-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->this$0:Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    invoke-static {p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->access$getStage$p(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;)LW31;

    move-result-object p1

    check-cast p1, Lg02;

    invoke-virtual {p1}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object p1

    instance-of p1, p1, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$Stage$Destroyed;

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/unity3d/ads/adplayer/DeferredAdPlayer$prepare$2;->this$0:Lcom/unity3d/ads/adplayer/DeferredAdPlayer;

    invoke-static {p1}, Lcom/unity3d/ads/adplayer/DeferredAdPlayer;->access$getLoading$p(Lcom/unity3d/ads/adplayer/DeferredAdPlayer;)LZA0;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1, v3}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
