.class final Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.store.DataLoadingEffectHandler$handle$1"
    f = "DataLoadingEffectHandler.kt"
    l = {
        0x44
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;->handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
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

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/Effect;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->this$0:Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method

.method public static final synthetic access$invokeSuspend$load(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->invokeSuspend$load(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$invokeSuspend$loadWithRetry(Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->invokeSuspend$loadWithRetry(Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final invokeSuspend$load(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/models/AdaptyFlow;",
            "Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    new-instance p2, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1;

    invoke-direct {p2, v0, p1}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$load$2$1;-><init>(Llu;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;)V

    invoke-static {p0, p2}, Lcom/adapty/Adapty;->getPaywallProducts(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/utils/ResultCallback;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    return-object p0
.end method

.method private static final invokeSuspend$loadWithRetry(Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;",
            "Lcom/adapty/models/AdaptyFlow;",
            "Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;

    iget v1, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;

    invoke-direct {v0, p3}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;-><init>(LyF;)V

    :goto_0
    iget-object p3, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->label:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object p3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$2:Ljava/lang/Object;

    check-cast p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;

    iget-object p1, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$1:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/models/AdaptyFlow;

    iget-object p2, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$0:Ljava/lang/Object;

    check-cast p2, Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    iget-object p0, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$2:Ljava/lang/Object;

    move-object p2, p0

    check-cast p2, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;

    iget-object p0, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$1:Ljava/lang/Object;

    move-object p1, p0

    check-cast p1, Lcom/adapty/models/AdaptyFlow;

    iget-object p0, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$0:Ljava/lang/Object;

    check-cast p0, Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$2:Ljava/lang/Object;

    iput v5, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->label:I

    invoke-static {p1, p2, v0}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->invokeSuspend$load(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_5

    goto :goto_3

    :cond_5
    :goto_1
    check-cast p3, Lcom/adapty/utils/AdaptyResult;

    instance-of v2, p3, Lcom/adapty/utils/AdaptyResult$Success;

    if-eqz v2, :cond_6

    goto :goto_4

    :cond_6
    instance-of v2, p3, Lcom/adapty/utils/AdaptyResult$Error;

    if-eqz v2, :cond_a

    move-object v2, p3

    check-cast v2, Lcom/adapty/utils/AdaptyResult$Error;

    invoke-virtual {v2}, Lcom/adapty/utils/AdaptyResult$Error;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object v2

    invoke-interface {p0, v2}, Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;->onLoadingProductsFailure(Lcom/adapty/errors/AdaptyError;)Z

    move-result v2

    if-eqz v2, :cond_9

    iput-object p0, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$2:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->label:I

    const-wide/16 v4, 0x7d0

    invoke-static {v4, v5, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_7

    goto :goto_3

    :cond_7
    move-object v6, p2

    move-object p2, p0

    move-object p0, v6

    :goto_2
    const/4 p3, 0x0

    iput-object p3, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$0:Ljava/lang/Object;

    iput-object p3, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$1:Ljava/lang/Object;

    iput-object p3, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->L$2:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$loadWithRetry$1;->label:I

    invoke-static {p2, p1, p0, v0}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->invokeSuspend$loadWithRetry(Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_8

    :goto_3
    return-object v1

    :cond_8
    return-object p0

    :cond_9
    :goto_4
    return-object p3

    :cond_a
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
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

    new-instance p1, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;

    iget-object v0, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->this$0:Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;

    invoke-direct {p1, v0, v1, v2, p2}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;-><init>(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)V

    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/models/AdaptyFlow;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$1;

    iget-object v3, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->this$0:Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;

    invoke-direct {v1, v3}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1$1;-><init>(Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;)V

    invoke-static {p1, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    check-cast p1, Lcom/adapty/ui/internal/store/Effect$LoadProducts;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$LoadProducts;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object p1

    iget-object v1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->$effect:Lcom/adapty/ui/internal/store/Effect;

    check-cast v1, Lcom/adapty/ui/internal/store/Effect$LoadProducts;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Effect$LoadProducts;->getFailureCallback()Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    move-result-object v1

    iget-object v3, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->this$0:Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;

    iput-object p1, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->L$0:Ljava/lang/Object;

    iput v2, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->label:I

    invoke-static {v1, p1, v3, p0}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->invokeSuspend$loadWithRetry(Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, p1

    move-object p1, v1

    :goto_0
    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    instance-of v1, p1, Lcom/adapty/utils/AdaptyResult$Success;

    if-eqz v1, :cond_3

    check-cast p1, Lcom/adapty/utils/AdaptyResult$Success;

    invoke-virtual {p1}, Lcom/adapty/utils/AdaptyResult$Success;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->associateProductsToIds(Ljava/util/List;Lcom/adapty/models/AdaptyFlow;)Ljava/util/Map;

    move-result-object p1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$ProductsLoaded;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/store/Message$ProductsLoaded;-><init>(Ljava/util/Map;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    instance-of v0, p1, Lcom/adapty/utils/AdaptyResult$Error;

    if-eqz v0, :cond_4

    iget-object v0, p0, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler$handle$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$ProductsLoadFailed;

    check-cast p1, Lcom/adapty/utils/AdaptyResult$Error;

    invoke-virtual {p1}, Lcom/adapty/utils/AdaptyResult$Error;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object p1

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/store/Message$ProductsLoadFailed;-><init>(Lcom/adapty/errors/AdaptyError;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
