.class final Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.domain.PaywallInteractor$getPaywallProducts$2"
    f = "PaywallInteractor.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/PaywallInteractor;->getPaywallProducts(Ljava/lang/Iterable;)Ly90;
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
        "\u0000\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00040\u00000\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "",
        "Lcom/adapty/internal/domain/models/BackendProduct;",
        "products",
        "Ly90;",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "<anonymous>",
        "(Ljava/util/List;)Ly90;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $paywalls:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "Lcom/adapty/models/AdaptyFlowPaywall;",
            ">;"
        }
    .end annotation
.end field

.field synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/domain/PaywallInteractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/PaywallInteractor;Ljava/lang/Iterable;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/domain/PaywallInteractor;",
            "Ljava/lang/Iterable<",
            "Lcom/adapty/models/AdaptyFlowPaywall;",
            ">;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->this$0:Lcom/adapty/internal/domain/PaywallInteractor;

    iput-object p2, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->$paywalls:Ljava/lang/Iterable;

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

    new-instance v0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;

    iget-object v1, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->this$0:Lcom/adapty/internal/domain/PaywallInteractor;

    iget-object v2, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->$paywalls:Ljava/lang/Iterable;

    invoke-direct {v0, v1, v2, p2}, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;-><init>(Lcom/adapty/internal/domain/PaywallInteractor;Ljava/lang/Iterable;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->invoke(Ljava/util/List;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ljava/util/List;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/internal/domain/models/BackendProduct;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->label:I

    if-nez v0, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->L$0:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->this$0:Lcom/adapty/internal/domain/PaywallInteractor;

    const-wide/16 v1, 0x3

    invoke-static {v0, p1, v1, v2}, Lcom/adapty/internal/domain/PaywallInteractor;->access$getBillingInfo(Lcom/adapty/internal/domain/PaywallInteractor;Ljava/util/List;J)Ly90;

    move-result-object p1

    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->$paywalls:Ljava/lang/Iterable;

    iget-object v1, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;->this$0:Lcom/adapty/internal/domain/PaywallInteractor;

    new-instance v2, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1;

    invoke-direct {v2, p1, v0, v1}, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1;-><init>(Ly90;Ljava/lang/Iterable;Lcom/adapty/internal/domain/PaywallInteractor;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
