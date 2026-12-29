.class final Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.store.PurchaseEffectHandler$handle$3$1$onResult$1"
    f = "PurchaseEffectHandler.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;->onResult(Lcom/adapty/utils/AdaptyResult;)V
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
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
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
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $effect:Lcom/adapty/ui/internal/store/Effect;

.field final synthetic $result:Lcom/adapty/utils/AdaptyResult;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/utils/AdaptyResult<",
            "Lcom/adapty/models/AdaptyPurchaseResult;",
            ">;"
        }
    .end annotation
.end field

.field label:I

.field final synthetic this$0:Lcom/adapty/ui/internal/store/PurchaseEffectHandler;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/utils/AdaptyResult;Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/PurchaseEffectHandler;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/utils/AdaptyResult<",
            "Lcom/adapty/models/AdaptyPurchaseResult;",
            ">;",
            "Lcom/adapty/ui/internal/store/Effect;",
            "Lcom/adapty/ui/internal/store/PurchaseEffectHandler;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$result:Lcom/adapty/utils/AdaptyResult;

    iput-object p3, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    iput-object p4, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->this$0:Lcom/adapty/ui/internal/store/PurchaseEffectHandler;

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

    new-instance v0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$result:Lcom/adapty/utils/AdaptyResult;

    iget-object v3, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    iget-object v4, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->this$0:Lcom/adapty/ui/internal/store/PurchaseEffectHandler;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/adapty/utils/AdaptyResult;Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/PurchaseEffectHandler;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->label:I

    if-nez v0, :cond_2

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v0, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$result:Lcom/adapty/utils/AdaptyResult;

    instance-of v1, v0, Lcom/adapty/utils/AdaptyResult$Success;

    if-eqz v1, :cond_0

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1$1;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->this$0:Lcom/adapty/ui/internal/store/PurchaseEffectHandler;

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1$1;-><init>(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    new-instance v0, Lcom/adapty/ui/internal/store/Message$PurchaseSucceeded;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$result:Lcom/adapty/utils/AdaptyResult;

    check-cast v1, Lcom/adapty/utils/AdaptyResult$Success;

    invoke-virtual {v1}, Lcom/adapty/utils/AdaptyResult$Success;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/models/AdaptyPurchaseResult;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    check-cast v2, Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/store/Message$PurchaseSucceeded;-><init>(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;)V

    goto :goto_0

    :cond_0
    instance-of v1, v0, Lcom/adapty/utils/AdaptyResult$Error;

    if-eqz v1, :cond_1

    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1$2;

    iget-object v3, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->this$0:Lcom/adapty/ui/internal/store/PurchaseEffectHandler;

    invoke-direct {v2, v3, v0}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1$2;-><init>(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;Lcom/adapty/utils/AdaptyResult;)V

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    new-instance v0, Lcom/adapty/ui/internal/store/Message$PurchaseFailed;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$result:Lcom/adapty/utils/AdaptyResult;

    check-cast v1, Lcom/adapty/utils/AdaptyResult$Error;

    invoke-virtual {v1}, Lcom/adapty/utils/AdaptyResult$Error;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1$onResult$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    check-cast v2, Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/store/Message$PurchaseFailed;-><init>(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;)V

    :goto_0
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
