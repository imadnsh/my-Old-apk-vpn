.class final Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.domain.FlowInteractor$getViewConfiguration$3"
    f = "FlowInteractor.kt"
    l = {
        0x4d
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/FlowInteractor;->getViewConfiguration(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;I)Ly90;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "LHe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0007\u001a\u00020\u0006*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u008a@\u00a2\u0006\u0004\u0008\u0007\u0010\u0008"
    }
    d2 = {
        "LA90;",
        "",
        "",
        "",
        "",
        "e",
        "LTi2;",
        "<anonymous>",
        "(LA90;Ljava/lang/Throwable;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $flow:Lcom/adapty/models/AdaptyFlow;

.field final synthetic $viewConfigurationId:Ljava/lang/String;

.field private synthetic L$0:Ljava/lang/Object;

.field synthetic L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/domain/FlowInteractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/FlowInteractor;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/domain/FlowInteractor;",
            "Lcom/adapty/models/AdaptyFlow;",
            "Ljava/lang/String;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->this$0:Lcom/adapty/internal/domain/FlowInteractor;

    iput-object p2, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->$flow:Lcom/adapty/models/AdaptyFlow;

    iput-object p3, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->$viewConfigurationId:Ljava/lang/String;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(LA90;Ljava/lang/Throwable;LyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA90;",
            "Ljava/lang/Throwable;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;

    iget-object v1, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->this$0:Lcom/adapty/internal/domain/FlowInteractor;

    iget-object v2, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->$flow:Lcom/adapty/models/AdaptyFlow;

    iget-object v3, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->$viewConfigurationId:Ljava/lang/String;

    invoke-direct {v0, v1, v2, v3, p3}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;-><init>(Lcom/adapty/internal/domain/FlowInteractor;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->L$1:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LA90;

    check-cast p2, Ljava/lang/Throwable;

    check-cast p3, LyF;

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->invoke(LA90;Ljava/lang/Throwable;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->L$0:Ljava/lang/Object;

    check-cast p1, LA90;

    iget-object v1, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->L$1:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Throwable;

    instance-of v3, v1, Lcom/adapty/errors/AdaptyError;

    if-eqz v3, :cond_3

    move-object v4, v1

    check-cast v4, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {v4}, Lcom/adapty/errors/AdaptyError;->getAdaptyErrorCode()Lcom/adapty/errors/AdaptyErrorCode;

    move-result-object v4

    sget-object v5, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    if-eq v4, v5, :cond_2

    goto :goto_0

    :cond_2
    throw v1

    :cond_3
    :goto_0
    instance-of v4, v1, Ljava/util/concurrent/TimeoutException;

    if-nez v4, :cond_5

    if-eqz v3, :cond_4

    goto :goto_1

    :cond_4
    throw v1

    :cond_5
    :goto_1
    iget-object v1, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->this$0:Lcom/adapty/internal/domain/FlowInteractor;

    invoke-static {v1}, Lcom/adapty/internal/domain/FlowInteractor;->access$getCloudRepository$p(Lcom/adapty/internal/domain/FlowInteractor;)Lcom/adapty/internal/data/cloud/CloudRepository;

    move-result-object v1

    iget-object v3, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->$flow:Lcom/adapty/models/AdaptyFlow;

    invoke-virtual {v3}, Lcom/adapty/models/AdaptyFlow;->getId()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->$viewConfigurationId:Ljava/lang/String;

    invoke-virtual {v1, v3, v4}, Lcom/adapty/internal/data/cloud/CloudRepository;->getFlowViewConfiguration(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object v1

    const/4 v3, 0x0

    iput-object v3, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->L$0:Ljava/lang/Object;

    iput v2, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;->label:I

    invoke-interface {p1, v1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    return-object v0

    :cond_6
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
