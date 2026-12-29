.class final Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.domain.FlowInteractor$getViewConfiguration$baseFlow$1"
    f = "FlowInteractor.kt"
    l = {}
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
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"
    }
    d2 = {
        "<anonymous>",
        "",
        "",
        ""
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $flow:Lcom/adapty/models/AdaptyFlow;

.field final synthetic $viewConfigurationId:Ljava/lang/String;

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

    iput-object p1, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->this$0:Lcom/adapty/internal/domain/FlowInteractor;

    iput-object p2, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->$flow:Lcom/adapty/models/AdaptyFlow;

    iput-object p3, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->$viewConfigurationId:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;

    iget-object v1, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->this$0:Lcom/adapty/internal/domain/FlowInteractor;

    iget-object v2, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->$flow:Lcom/adapty/models/AdaptyFlow;

    iget-object v3, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->$viewConfigurationId:Ljava/lang/String;

    invoke-direct {v0, v1, v2, v3, p1}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;-><init>(Lcom/adapty/internal/domain/FlowInteractor;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;LyF;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->invoke(LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->label:I

    if-nez v0, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->this$0:Lcom/adapty/internal/domain/FlowInteractor;

    invoke-static {p1}, Lcom/adapty/internal/domain/FlowInteractor;->access$getCloudRepository$p(Lcom/adapty/internal/domain/FlowInteractor;)Lcom/adapty/internal/data/cloud/CloudRepository;

    move-result-object p1

    iget-object v0, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->$flow:Lcom/adapty/models/AdaptyFlow;

    invoke-virtual {v0}, Lcom/adapty/models/AdaptyFlow;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;->$viewConfigurationId:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Lcom/adapty/internal/data/cloud/CloudRepository;->getFlowViewConfigurationFallback(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
