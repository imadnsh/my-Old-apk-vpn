.class final Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;
.super LAF;
.source "SourceFile"


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.core.domain.events.SendLoadErrorEvent"
    f = "SendLoadErrorEvent.kt"
    l = {
        0x3d
    }
    m = "invoke"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;->invoke(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;Lus;Lcom/unity3d/ads/core/domain/LoadContext;ZLyF;)Ljava/lang/Object;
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
.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;->this$0:Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;->label:I

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent$invoke$1;->this$0:Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;->invoke(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;Lus;Lcom/unity3d/ads/core/domain/LoadContext;ZLyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
