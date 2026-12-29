.class public final Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly90;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/FlowInteractor;->getViewConfiguration(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;I)Ly90;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ly90;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0007"
    }
    d2 = {
        "kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1",
        "Ly90;",
        "LA90;",
        "collector",
        "LTi2;",
        "collect",
        "(LA90;LyF;)Ljava/lang/Object;",
        "kotlinx-coroutines-core"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $flow$inlined:Lcom/adapty/models/AdaptyFlow;

.field final synthetic $locale$inlined:Ljava/lang/String;

.field final synthetic $this_unsafeTransform$inlined:Ly90;

.field final synthetic $viewConfigurationId$inlined:Ljava/lang/String;

.field final synthetic this$0:Lcom/adapty/internal/domain/FlowInteractor;


# direct methods
.method public constructor <init>(Ly90;Lcom/adapty/internal/domain/FlowInteractor;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;->$this_unsafeTransform$inlined:Ly90;

    iput-object p2, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;->this$0:Lcom/adapty/internal/domain/FlowInteractor;

    iput-object p3, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;->$flow$inlined:Lcom/adapty/models/AdaptyFlow;

    iput-object p4, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;->$viewConfigurationId$inlined:Ljava/lang/String;

    iput-object p5, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;->$locale$inlined:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public collect(LA90;LyF;)Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;->$this_unsafeTransform$inlined:Ly90;

    new-instance v1, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1$2;

    iget-object v3, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;->this$0:Lcom/adapty/internal/domain/FlowInteractor;

    iget-object v4, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;->$flow$inlined:Lcom/adapty/models/AdaptyFlow;

    iget-object v5, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;->$viewConfigurationId$inlined:Ljava/lang/String;

    iget-object v6, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;->$locale$inlined:Ljava/lang/String;

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1$2;-><init>(LA90;Lcom/adapty/internal/domain/FlowInteractor;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1, p2}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
