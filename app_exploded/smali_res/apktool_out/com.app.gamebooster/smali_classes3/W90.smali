.class public final LW90;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ly90;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .line 1
    iput p3, p0, LW90;->a:I

    iput-object p1, p0, LW90;->b:Ljava/lang/Object;

    iput-object p2, p0, LW90;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>([Ly90;LIe0;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LW90;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LW90;->b:Ljava/lang/Object;

    check-cast p2, LP32;

    iput-object p2, p0, LW90;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, LW90;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LW90;->b:Ljava/lang/Object;

    check-cast v0, [Ly90;

    sget-object v1, LLH;->u:LLH;

    new-instance v2, Lsa0;

    iget-object v3, p0, LW90;->c:Ljava/lang/Object;

    check-cast v3, LP32;

    const/4 v4, 0x0

    invoke-direct {v2, v4, v3}, Lsa0;-><init>(LyF;LIe0;)V

    invoke-static {p2, p1, v1, v2, v0}, LYI;->e(LyF;LA90;Lte0;LHe0;[Ly90;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    :goto_0
    return-object p1

    :pswitch_0
    iget-object v0, p0, LW90;->b:Ljava/lang/Object;

    check-cast v0, Ly90;

    new-instance v1, LQ90;

    iget-object v2, p0, LW90;->c:Ljava/lang/Object;

    const/4 v3, 0x5

    invoke-direct {v1, p1, v2, v3}, LQ90;-><init>(LA90;Lkotlin/jvm/functions/Function2;I)V

    invoke-interface {v0, v1, p2}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_1

    goto :goto_1

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    :goto_1
    return-object p1

    :pswitch_1
    iget-object v0, p0, LW90;->b:Ljava/lang/Object;

    check-cast v0, LW90;

    new-instance v1, LQ90;

    iget-object v2, p0, LW90;->c:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function2;

    const/4 v3, 0x3

    invoke-direct {v1, p1, v2, v3}, LQ90;-><init>(LA90;Lkotlin/jvm/functions/Function2;I)V

    invoke-virtual {v0, v1, p2}, LW90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_2

    goto :goto_2

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    :goto_2
    return-object p1

    :pswitch_2
    instance-of v0, p2, LV90;

    if-eqz v0, :cond_3

    move-object v0, p2

    check-cast v0, LV90;

    iget v1, v0, LV90;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_3

    sub-int/2addr v1, v2

    iput v1, v0, LV90;->g:I

    goto :goto_3

    :cond_3
    new-instance v0, LV90;

    invoke-direct {v0, p0, p2}, LV90;-><init>(LW90;LyF;)V

    :goto_3
    iget-object p2, v0, LV90;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LV90;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_5

    if-ne v2, v3, :cond_4

    iget-object p1, v0, LV90;->i:LQ90;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    move-exception p2

    goto :goto_4

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LW90;->b:Ljava/lang/Object;

    check-cast p2, LJ90;

    new-instance v2, LQ90;

    iget-object v4, p0, LW90;->c:Ljava/lang/Object;

    check-cast v4, LaK;

    const/4 v5, 0x1

    invoke-direct {v2, v5, v4, p1}, LQ90;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    :try_start_1
    iput-object v2, v0, LV90;->i:LQ90;

    iput v3, v0, LV90;->g:I

    invoke-virtual {p2, v2, v0}, LJ90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p1, v1, :cond_6

    goto :goto_6

    :catch_1
    move-exception p2

    move-object p1, v2

    :goto_4
    iget-object v1, p2, Lkotlinx/coroutines/flow/internal/AbortFlowException;->a:Ljava/lang/Object;

    if-ne v1, p1, :cond_7

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object p1

    invoke-static {p1}, Luh0;->v(LHG;)V

    :cond_6
    :goto_5
    sget-object v1, LTi2;->a:LTi2;

    :goto_6
    return-object v1

    :cond_7
    throw p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
