.class public final LO90;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ly90;


# direct methods
.method public synthetic constructor <init>(Ly90;I)V
    .locals 0

    iput p2, p0, LO90;->a:I

    iput-object p1, p0, LO90;->b:Ly90;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LO90;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LeK;

    const/4 v1, 0x2

    invoke-direct {v0, p1, v1}, LeK;-><init>(LA90;I)V

    iget-object p1, p0, LO90;->b:Ly90;

    invoke-interface {p1, v0, p2}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    :goto_0
    return-object p1

    :pswitch_0
    new-instance v0, LeK;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LeK;-><init>(LA90;I)V

    iget-object p1, p0, LO90;->b:Ly90;

    invoke-interface {p1, v0, p2}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_1

    goto :goto_1

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    :goto_1
    return-object p1

    :pswitch_1
    instance-of v0, p2, LT90;

    if-eqz v0, :cond_2

    move-object v0, p2

    check-cast v0, LT90;

    iget v1, v0, LT90;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_2

    sub-int/2addr v1, v2

    iput v1, v0, LT90;->g:I

    goto :goto_2

    :cond_2
    new-instance v0, LT90;

    invoke-direct {v0, p0, p2}, LT90;-><init>(LO90;LyF;)V

    :goto_2
    iget-object p2, v0, LT90;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LT90;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_4

    if-ne v2, v3, :cond_3

    iget-object p1, v0, LT90;->i:Ljava/lang/Object;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    move-exception p2

    goto :goto_3

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, Ljava/lang/Object;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    new-instance v2, LWE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    :try_start_1
    iget-object v4, p0, LO90;->b:Ly90;

    new-instance v5, LKc;

    const/4 v6, 0x2

    invoke-direct {v5, v2, p1, p2, v6}, LKc;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object p2, v0, LT90;->i:Ljava/lang/Object;

    iput v3, v0, LT90;->g:I

    invoke-interface {v4, v5, v0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p1, v1, :cond_5

    goto :goto_5

    :catch_1
    move-exception p1

    move-object v7, p2

    move-object p2, p1

    move-object p1, v7

    :goto_3
    iget-object v0, p2, Lkotlinx/coroutines/flow/internal/AbortFlowException;->a:Ljava/lang/Object;

    if-ne v0, p1, :cond_6

    :cond_5
    :goto_4
    sget-object v1, LTi2;->a:LTi2;

    :goto_5
    return-object v1

    :cond_6
    throw p2

    :pswitch_2
    new-instance v0, LWE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LQ90;

    const/4 v2, 0x0

    invoke-direct {v1, v2, v0, p1}, LQ90;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, LO90;->b:Ly90;

    invoke-interface {p1, v1, p2}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_7

    goto :goto_6

    :cond_7
    sget-object p1, LTi2;->a:LTi2;

    :goto_6
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
