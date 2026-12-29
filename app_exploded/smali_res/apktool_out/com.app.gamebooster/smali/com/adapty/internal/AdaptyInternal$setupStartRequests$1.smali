.class final Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.AdaptyInternal$setupStartRequests$1"
    f = "AdaptyInternal.kt"
    l = {
        0x290
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/AdaptyInternal;->setupStartRequests()V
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

    iput-object p1, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;->this$0:Lcom/adapty/internal/AdaptyInternal;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance p1, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;

    iget-object v0, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;->this$0:Lcom/adapty/internal/AdaptyInternal;

    invoke-direct {p1, v0, p2}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;-><init>(Lcom/adapty/internal/AdaptyInternal;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;->this$0:Lcom/adapty/internal/AdaptyInternal;

    invoke-static {p1}, Lcom/adapty/internal/AdaptyInternal;->access$getProfileInteractor$p(Lcom/adapty/internal/AdaptyInternal;)Lcom/adapty/internal/domain/ProfileInteractor;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/domain/ProfileInteractor;->subscribeOnEventsForStartRequests()Ly90;

    move-result-object p1

    new-instance v1, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$1;

    iget-object v3, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;->this$0:Lcom/adapty/internal/AdaptyInternal;

    const/4 v4, 0x0

    invoke-direct {v1, v3, v4}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$1;-><init>(Lcom/adapty/internal/AdaptyInternal;LyF;)V

    new-instance v3, LW90;

    const/4 v5, 0x2

    invoke-direct {v3, p1, v1, v5}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    new-instance p1, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;

    iget-object v1, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;->this$0:Lcom/adapty/internal/AdaptyInternal;

    invoke-direct {p1, v1, v4}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$2;-><init>(Lcom/adapty/internal/AdaptyInternal;LyF;)V

    sget v7, Lea0;->a:I

    new-instance v6, LW90;

    const/4 v1, 0x1

    invoke-direct {v6, v3, p1, v1}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    if-lez v7, :cond_4

    if-ne v7, v2, :cond_2

    new-instance p1, LO90;

    const/4 v1, 0x2

    invoke-direct {p1, v6, v1}, LO90;-><init>(Ly90;I)V

    goto :goto_0

    :cond_2
    new-instance v5, LBv;

    const/4 v9, -0x2

    sget-object v10, Lcr;->a:Lcr;

    sget-object v8, Lp00;->a:Lp00;

    invoke-direct/range {v5 .. v10}, LBv;-><init>(LW90;ILHG;ILcr;)V

    move-object p1, v5

    :goto_0
    new-instance v1, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$3;

    invoke-direct {v1, v4}, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1$3;-><init>(LyF;)V

    new-instance v3, LJ90;

    invoke-direct {v3, p1, v1}, LJ90;-><init>(Ly90;LHe0;)V

    iput v2, p0, Lcom/adapty/internal/AdaptyInternal$setupStartRequests$1;->label:I

    invoke-static {v3, p0}, LC90;->r(Ly90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_4
    const-string p1, "Expected positive concurrency level, but had "

    invoke-static {v7, p1}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
