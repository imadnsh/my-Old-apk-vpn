.class public final LJ90;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ly90;

.field public final synthetic c:LP32;


# direct methods
.method public constructor <init>(Ly90;LHe0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LJ90;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LJ90;->b:Ly90;

    check-cast p2, LP32;

    iput-object p2, p0, LJ90;->c:LP32;

    return-void
.end method

.method public constructor <init>(Ly90;LIe0;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LJ90;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LJ90;->b:Ly90;

    check-cast p2, LP32;

    iput-object p2, p0, LJ90;->c:LP32;

    return-void
.end method

.method public constructor <init>(Ly90;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LJ90;->a:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    check-cast p2, LP32;

    iput-object p2, p0, LJ90;->c:LP32;

    iput-object p1, p0, LJ90;->b:Ly90;

    return-void
.end method

.method public constructor <init>(Ly90;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    iput p3, p0, LJ90;->a:I

    packed-switch p3, :pswitch_data_0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, LJ90;->b:Ly90;

    check-cast p2, LP32;

    iput-object p2, p0, LJ90;->c:LP32;

    return-void

    .line 9
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, LJ90;->b:Ly90;

    check-cast p2, LP32;

    iput-object p2, p0, LJ90;->c:LP32;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LJ90;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LQ90;

    iget-object v1, p0, LJ90;->c:LP32;

    invoke-direct {v0, p1, v1}, LQ90;-><init>(LA90;Lkotlin/jvm/functions/Function2;)V

    iget-object p1, p0, LJ90;->b:Ly90;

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
    new-instance v0, LTE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LKc;

    iget-object v2, p0, LJ90;->c:LP32;

    invoke-direct {v1, v0, p1, v2}, LKc;-><init>(LTE1;LA90;Lkotlin/jvm/functions/Function2;)V

    iget-object p1, p0, LJ90;->b:Ly90;

    invoke-interface {p1, v1, p2}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_1

    goto :goto_1

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    :goto_1
    return-object p1

    :pswitch_1
    instance-of v0, p2, LN90;

    if-eqz v0, :cond_2

    move-object v0, p2

    check-cast v0, LN90;

    iget v1, v0, LN90;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_2

    sub-int/2addr v1, v2

    iput v1, v0, LN90;->g:I

    goto :goto_2

    :cond_2
    new-instance v0, LN90;

    invoke-direct {v0, p0, p2}, LN90;-><init>(LJ90;LyF;)V

    :goto_2
    iget-object p2, v0, LN90;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LN90;->g:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_5

    if-eq v2, v4, :cond_4

    if-ne v2, v3, :cond_3

    iget-wide v5, v0, LN90;->l:J

    iget-object p1, v0, LN90;->k:Ljava/lang/Throwable;

    iget-object v2, v0, LN90;->j:LA90;

    iget-object v7, v0, LN90;->i:LJ90;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_6

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    iget-wide v5, v0, LN90;->l:J

    iget-object p1, v0, LN90;->j:LA90;

    iget-object v2, v0, LN90;->i:LJ90;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v7, v2

    :goto_3
    move-object v2, p1

    goto :goto_5

    :cond_5
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    const-wide/16 v5, 0x0

    move-object p2, p0

    :goto_4
    iget-object v2, p2, LJ90;->b:Ly90;

    iput-object p2, v0, LN90;->i:LJ90;

    iput-object p1, v0, LN90;->j:LA90;

    const/4 v7, 0x0

    iput-object v7, v0, LN90;->k:Ljava/lang/Throwable;

    iput-wide v5, v0, LN90;->l:J

    iput v4, v0, LN90;->g:I

    invoke-static {v0, v2, p1}, LC90;->o(LAF;Ly90;LA90;)Ljava/io/Serializable;

    move-result-object v2

    if-ne v2, v1, :cond_6

    goto :goto_9

    :cond_6
    move-object v7, p2

    move-object p2, v2

    goto :goto_3

    :goto_5
    move-object p1, p2

    check-cast p1, Ljava/lang/Throwable;

    if-eqz p1, :cond_9

    iget-object p2, v7, LJ90;->c:LP32;

    new-instance v8, Ljava/lang/Long;

    invoke-direct {v8, v5, v6}, Ljava/lang/Long;-><init>(J)V

    iput-object v7, v0, LN90;->i:LJ90;

    iput-object v2, v0, LN90;->j:LA90;

    iput-object p1, v0, LN90;->k:Ljava/lang/Throwable;

    iput-wide v5, v0, LN90;->l:J

    iput v3, v0, LN90;->g:I

    invoke-interface {p2, v2, p1, v8, v0}, LIe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_7

    goto :goto_9

    :cond_7
    :goto_6
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_8

    const-wide/16 p1, 0x1

    add-long/2addr v5, p1

    move p1, v4

    :goto_7
    move-object p2, v7

    goto :goto_8

    :cond_8
    throw p1

    :cond_9
    const/4 p1, 0x0

    goto :goto_7

    :goto_8
    if-nez p1, :cond_a

    sget-object v1, LTi2;->a:LTi2;

    :goto_9
    return-object v1

    :cond_a
    move-object p1, v2

    goto :goto_4

    :pswitch_2
    instance-of v0, p2, LK90;

    if-eqz v0, :cond_b

    move-object v0, p2

    check-cast v0, LK90;

    iget v1, v0, LK90;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_b

    sub-int/2addr v1, v2

    iput v1, v0, LK90;->g:I

    goto :goto_a

    :cond_b
    new-instance v0, LK90;

    invoke-direct {v0, p0, p2}, LK90;-><init>(LJ90;LyF;)V

    :goto_a
    iget-object p2, v0, LK90;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LK90;->g:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_e

    if-eq v2, v4, :cond_d

    if-ne v2, v3, :cond_c

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_c

    :cond_c
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_d
    iget-object p1, v0, LK90;->j:LA90;

    iget-object v2, v0, LK90;->i:LJ90;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_b

    :cond_e
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, LK90;->i:LJ90;

    iput-object p1, v0, LK90;->j:LA90;

    iput v4, v0, LK90;->g:I

    iget-object p2, p0, LJ90;->b:Ly90;

    invoke-static {v0, p2, p1}, LC90;->o(LAF;Ly90;LA90;)Ljava/io/Serializable;

    move-result-object p2

    if-ne p2, v1, :cond_f

    goto :goto_d

    :cond_f
    move-object v2, p0

    :goto_b
    check-cast p2, Ljava/lang/Throwable;

    if-eqz p2, :cond_10

    iget-object v2, v2, LJ90;->c:LP32;

    const/4 v4, 0x0

    iput-object v4, v0, LK90;->i:LJ90;

    iput-object v4, v0, LK90;->j:LA90;

    iput v3, v0, LK90;->g:I

    invoke-interface {v2, p1, p2, v0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_10

    goto :goto_d

    :cond_10
    :goto_c
    sget-object v1, LTi2;->a:LTi2;

    :goto_d
    return-object v1

    :pswitch_3
    instance-of v0, p2, LI90;

    if-eqz v0, :cond_11

    move-object v0, p2

    check-cast v0, LI90;

    iget v1, v0, LI90;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_11

    sub-int/2addr v1, v2

    iput v1, v0, LI90;->g:I

    goto :goto_e

    :cond_11
    new-instance v0, LI90;

    invoke-direct {v0, p0, p2}, LI90;-><init>(LJ90;LyF;)V

    :goto_e
    iget-object p2, v0, LI90;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LI90;->g:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_14

    if-eq v2, v4, :cond_13

    if-ne v2, v3, :cond_12

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_10

    :cond_12
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_13
    iget-object p1, v0, LI90;->k:LXK1;

    iget-object v2, v0, LI90;->j:LA90;

    iget-object v4, v0, LI90;->i:LJ90;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_f

    :catchall_0
    move-exception p2

    goto :goto_12

    :cond_14
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, LXK1;

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v2

    invoke-direct {p2, p1, v2}, LXK1;-><init>(LA90;LHG;)V

    :try_start_1
    iget-object v2, p0, LJ90;->c:LP32;

    iput-object p0, v0, LI90;->i:LJ90;

    iput-object p1, v0, LI90;->j:LA90;

    iput-object p2, v0, LI90;->k:LXK1;

    iput v4, v0, LI90;->g:I

    invoke-interface {v2, p2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v2, v1, :cond_15

    goto :goto_11

    :cond_15
    move-object v4, p0

    move-object v2, p1

    move-object p1, p2

    :goto_f
    invoke-virtual {p1}, LAF;->releaseIntercepted()V

    iget-object p1, v4, LJ90;->b:Ly90;

    const/4 p2, 0x0

    iput-object p2, v0, LI90;->i:LJ90;

    iput-object p2, v0, LI90;->j:LA90;

    iput-object p2, v0, LI90;->k:LXK1;

    iput v3, v0, LI90;->g:I

    invoke-interface {p1, v2, v0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_16

    goto :goto_11

    :cond_16
    :goto_10
    sget-object v1, LTi2;->a:LTi2;

    :goto_11
    return-object v1

    :catchall_1
    move-exception p1

    move-object v9, p2

    move-object p2, p1

    move-object p1, v9

    :goto_12
    invoke-virtual {p1}, LAF;->releaseIntercepted()V

    throw p2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
