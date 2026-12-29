.class public final Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1;->collect(LA90;LyF;)Ljava/lang/Object;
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
        "Ljava/lang/Object;",
        "LA90;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\u0008\u0000\u0010\u0000\"\u0004\u0008\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "T",
        "R",
        "value",
        "LTi2;",
        "emit",
        "(Ljava/lang/Object;LyF;)Ljava/lang/Object;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $paywalls$inlined:Ljava/lang/Iterable;

.field final synthetic $this_unsafeFlow:LA90;

.field final synthetic this$0:Lcom/adapty/internal/domain/PaywallInteractor;


# direct methods
.method public constructor <init>(LA90;Ljava/lang/Iterable;Lcom/adapty/internal/domain/PaywallInteractor;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2;->$this_unsafeFlow:LA90;

    iput-object p2, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2;->$paywalls$inlined:Ljava/lang/Iterable;

    iput-object p3, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2;->this$0:Lcom/adapty/internal/domain/PaywallInteractor;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p2, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2$1;

    iget v1, v0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2$1;-><init>(Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2;->$this_unsafeFlow:LA90;

    check-cast p1, Ljava/util/Map;

    iget-object v2, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2;->$paywalls$inlined:Ljava/lang/Iterable;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/models/AdaptyFlowPaywall;

    iget-object v6, p0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2;->this$0:Lcom/adapty/internal/domain/PaywallInteractor;

    invoke-static {v6}, Lcom/adapty/internal/domain/PaywallInteractor;->access$getProductMapper$p(Lcom/adapty/internal/domain/PaywallInteractor;)Lcom/adapty/internal/utils/ProductMapper;

    move-result-object v6

    invoke-virtual {v5}, Lcom/adapty/models/AdaptyFlowPaywall;->getProducts$adapty_release()Ljava/util/List;

    move-result-object v7

    invoke-virtual {v6, v7, p1, v5}, Lcom/adapty/internal/utils/ProductMapper;->map(Ljava/util/List;Ljava/util/Map;Lcom/adapty/models/AdaptyFlowPaywall;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    invoke-static {v5, v4}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_1

    :cond_3
    iput v3, v0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2$invokeSuspend$$inlined$map$1$2$1;->label:I

    invoke-interface {p2, v4, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
