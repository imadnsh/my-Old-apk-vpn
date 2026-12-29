.class final Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;
.super LAF;
.source "SourceFile"


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.core.domain.AndroidRecoverAdPlayer"
    f = "AndroidRecoverAdPlayer.kt"
    l = {
        0x88
    }
    m = "cleanUpAndFail"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->cleanUpAndFail(Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->label:I

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer$cleanUpAndFail$1;->this$0:Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v8, p0

    invoke-static/range {v0 .. v8}, Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;->access$cleanUpAndFail(Lcom/unity3d/ads/core/domain/AndroidRecoverAdPlayer;Lcom/unity3d/ads/core/data/model/AdObject;LLa2;Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewContainer;LSG;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
