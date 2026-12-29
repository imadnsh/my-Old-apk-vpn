.class final Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.AdaptyInternal$setupStartRequests$1$2"
    f = "AdaptyInternal.kt"
    l = {
        0x285
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lkotlin/Pair;",
        "",
        "<name for destructuring parameter 0>",
        "Ly90;",
        "",
        "<anonymous>",
        "(Lkotlin/Pair;)Ly90;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/AdaptyInternal;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/AdaptyInternal;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/AdaptyInternal;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->this$0:Lcom/adapty/internal/AdaptyInternal;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;

    iget-object v1, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->this$0:Lcom/adapty/internal/AdaptyInternal;

    invoke-direct {v0, v1, p2}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;-><init>(Lcom/adapty/internal/AdaptyInternal;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Pair;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->invoke(Lkotlin/Pair;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Lkotlin/Pair;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->label:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->L$2:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->L$1:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/internal/AdaptyInternal;

    iget-object v3, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->L$0:Ljava/lang/Object;

    check-cast v3, Ljava/util/List;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->L$0:Ljava/lang/Object;

    check-cast p1, Lkotlin/Pair;

    iget-object v1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iget-object v4, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->this$0:Lcom/adapty/internal/AdaptyInternal;

    invoke-static {v4}, Lcom/adapty/internal/AdaptyInternal;->access$getProfileInteractor$p(Lcom/adapty/internal/AdaptyInternal;)Lcom/adapty/internal/domain/ProfileInteractor;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/internal/domain/ProfileInteractor;->syncMetaOnStart()Ly90;

    move-result-object v4

    new-instance v5, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2$1;

    invoke-direct {v5, v2}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2$1;-><init>(LyF;)V

    new-instance v6, LJ90;

    invoke-direct {v6, v4, v5}, LJ90;-><init>(Ly90;LHe0;)V

    new-array v4, v3, [Ly90;

    const/4 v5, 0x0

    aput-object v6, v4, v5

    invoke-static {v4}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v4

    iget-object v5, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->this$0:Lcom/adapty/internal/AdaptyInternal;

    if-nez v1, :cond_2

    if-eqz p1, :cond_4

    :cond_2
    invoke-static {v5}, Lcom/adapty/internal/AdaptyInternal;->access$getPurchasesInteractor$p(Lcom/adapty/internal/AdaptyInternal;)Lcom/adapty/internal/domain/PurchasesInteractor;

    move-result-object p1

    iput-object v4, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->L$0:Ljava/lang/Object;

    iput-object v5, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->L$1:Ljava/lang/Object;

    iput-object v4, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->L$2:Ljava/lang/Object;

    iput v3, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;->label:I

    invoke-virtual {p1, p0}, Lcom/adapty/internal/domain/PurchasesInteractor;->syncPurchasesOnStart(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    move-object v0, v4

    move-object v3, v0

    move-object v1, v5

    :goto_0
    check-cast p1, Ly90;

    new-instance v4, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2$2$1;

    invoke-direct {v4, v1, v2}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2$2$1;-><init>(Lcom/adapty/internal/AdaptyInternal;LyF;)V

    new-instance v1, LJ90;

    invoke-direct {v1, p1, v4}, LJ90;-><init>(Ly90;LHe0;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object v4, v3

    :cond_4
    check-cast v4, Ljava/lang/Iterable;

    sget p1, Lea0;->a:I

    new-instance p1, Lxv;

    const/4 v0, -0x2

    sget-object v1, Lcr;->a:Lcr;

    sget-object v2, Lp00;->a:Lp00;

    invoke-direct {p1, v4, v2, v0, v1}, Lxv;-><init>(Ljava/lang/Iterable;LHG;ILcr;)V

    return-object p1
.end method
