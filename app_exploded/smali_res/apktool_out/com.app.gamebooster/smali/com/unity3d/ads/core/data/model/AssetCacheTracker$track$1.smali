.class final Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;
.super LAF;
.source "SourceFile"


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.core.data.model.AssetCacheTracker"
    f = "AssetCacheTracker.kt"
    l = {
        0x5d
    }
    m = "track"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->track(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LAF;"
    }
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

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/unity3d/ads/core/data/model/AssetCacheTracker;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/data/model/AssetCacheTracker;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/data/model/AssetCacheTracker;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->this$0:Lcom/unity3d/ads/core/data/model/AssetCacheTracker;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->label:I

    iget-object p1, p0, Lcom/unity3d/ads/core/data/model/AssetCacheTracker$track$1;->this$0:Lcom/unity3d/ads/core/data/model/AssetCacheTracker;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, v0, p0}, Lcom/unity3d/ads/core/data/model/AssetCacheTracker;->track(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
