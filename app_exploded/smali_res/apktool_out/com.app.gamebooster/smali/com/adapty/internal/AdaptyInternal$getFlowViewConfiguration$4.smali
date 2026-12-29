.class final Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.AdaptyInternal$getFlowViewConfiguration$4"
    f = "AdaptyInternal.kt"
    l = {
        0x178
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/AdaptyInternal;->getFlowViewConfiguration(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lkotlin/jvm/functions/Function1;Lcom/adapty/utils/ResultCallback;)V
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
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\u0008\u0000\u0010\u0000*\u00020\u0001H\u008a@\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "T",
        "LSG;",
        "LTi2;",
        "<anonymous>",
        "(LSG;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $callback:Lcom/adapty/utils/ResultCallback;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/utils/ResultCallback<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic $flow:Lcom/adapty/models/AdaptyFlow;

.field final synthetic $loadTimeout:Lcom/adapty/utils/TimeInterval;

.field final synthetic $locale:Ljava/lang/String;

.field final synthetic $requestEvent:Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;

.field final synthetic $transform:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/AdaptyInternal;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/AdaptyInternal;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lkotlin/jvm/functions/Function1;Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;Lcom/adapty/utils/ResultCallback;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/AdaptyInternal;",
            "Lcom/adapty/models/AdaptyFlow;",
            "Ljava/lang/String;",
            "Lcom/adapty/utils/TimeInterval;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;",
            "Lcom/adapty/utils/ResultCallback<",
            "TT;>;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->this$0:Lcom/adapty/internal/AdaptyInternal;

    iput-object p2, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$flow:Lcom/adapty/models/AdaptyFlow;

    iput-object p3, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$locale:Ljava/lang/String;

    iput-object p4, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$loadTimeout:Lcom/adapty/utils/TimeInterval;

    iput-object p5, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$transform:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$requestEvent:Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;

    iput-object p7, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$callback:Lcom/adapty/utils/ResultCallback;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;

    iget-object v1, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->this$0:Lcom/adapty/internal/AdaptyInternal;

    iget-object v2, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$flow:Lcom/adapty/models/AdaptyFlow;

    iget-object v3, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$locale:Ljava/lang/String;

    iget-object v4, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$loadTimeout:Lcom/adapty/utils/TimeInterval;

    iget-object v5, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$transform:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$requestEvent:Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;

    iget-object v7, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$callback:Lcom/adapty/utils/ResultCallback;

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;-><init>(Lcom/adapty/internal/AdaptyInternal;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lkotlin/jvm/functions/Function1;Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;Lcom/adapty/utils/ResultCallback;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->label:I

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

    iget-object p1, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->this$0:Lcom/adapty/internal/AdaptyInternal;

    invoke-static {p1}, Lcom/adapty/internal/AdaptyInternal;->access$getFlowInteractor$p(Lcom/adapty/internal/AdaptyInternal;)Lcom/adapty/internal/domain/FlowInteractor;

    move-result-object p1

    iget-object v1, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$flow:Lcom/adapty/models/AdaptyFlow;

    iget-object v3, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$locale:Ljava/lang/String;

    iget-object v4, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$loadTimeout:Lcom/adapty/utils/TimeInterval;

    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->getMIN_PLACEMENT_TIMEOUT()Lcom/adapty/utils/TimeInterval;

    move-result-object v5

    invoke-static {v4, v5}, Lfk0;->n(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    move-result-object v4

    check-cast v4, Lcom/adapty/utils/TimeInterval;

    invoke-static {v4}, Lcom/adapty/internal/utils/UtilsKt;->toMillis(Lcom/adapty/utils/TimeInterval;)I

    move-result v4

    invoke-virtual {p1, v1, v3, v4}, Lcom/adapty/internal/domain/FlowInteractor;->getViewConfiguration(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;I)Ly90;

    move-result-object p1

    iget-object v1, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->this$0:Lcom/adapty/internal/AdaptyInternal;

    iget-object v3, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$transform:Lkotlin/jvm/functions/Function1;

    new-instance v4, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4$invokeSuspend$$inlined$map$1;

    invoke-direct {v4, p1, v1, v3}, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4$invokeSuspend$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/AdaptyInternal;Lkotlin/jvm/functions/Function1;)V

    new-instance p1, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4$2;

    iget-object v1, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->this$0:Lcom/adapty/internal/AdaptyInternal;

    iget-object v3, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$requestEvent:Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;

    iget-object v5, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->$callback:Lcom/adapty/utils/ResultCallback;

    invoke-direct {p1, v1, v3, v5}, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4$2;-><init>(Lcom/adapty/internal/AdaptyInternal;Lcom/adapty/internal/data/models/AnalyticsEvent$SDKMethodRequestData$Basic;Lcom/adapty/utils/ResultCallback;)V

    invoke-static {v4, p1}, Lcom/adapty/internal/utils/UtilsKt;->onSingleResult(Ly90;Lkotlin/jvm/functions/Function1;)Ly90;

    move-result-object p1

    iput v2, p0, Lcom/adapty/internal/AdaptyInternal$getFlowViewConfiguration$4;->label:I

    invoke-static {p1, p0}, LC90;->r(Ly90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
