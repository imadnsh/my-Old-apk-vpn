.class public final LAv;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p5, p0, LAv;->a:I

    iput-object p1, p0, LAv;->b:Ljava/lang/Object;

    iput-object p2, p0, LAv;->c:Ljava/lang/Object;

    iput-object p3, p0, LAv;->d:Ljava/lang/Object;

    iput-object p4, p0, LAv;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ly90;LyF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p2, Lzv;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lzv;

    iget v1, v0, Lzv;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lzv;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Lzv;

    invoke-direct {v0, p0, p2}, Lzv;-><init>(LAv;LyF;)V

    :goto_0
    iget-object p2, v0, Lzv;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lzv;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lzv;->g:Ly90;

    iget-object v0, v0, Lzv;->f:LAv;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LAv;->b:Ljava/lang/Object;

    check-cast p2, LZA0;

    if-eqz p2, :cond_4

    invoke-interface {p2}, LZA0;->isActive()Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {p2}, LZA0;->g()Ljava/util/concurrent/CancellationException;

    move-result-object p1

    throw p1

    :cond_4
    :goto_1
    iget-object p2, p0, LAv;->c:Ljava/lang/Object;

    check-cast p2, LeQ1;

    iput-object p0, v0, Lzv;->f:LAv;

    iput-object p1, v0, Lzv;->g:Ly90;

    iput v3, v0, Lzv;->j:I

    invoke-virtual {p2, v0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_5

    return-object v1

    :cond_5
    move-object v0, p0

    :goto_2
    iget-object p2, v0, LAv;->d:Ljava/lang/Object;

    check-cast p2, Lzs1;

    new-instance v1, Lyv;

    iget-object v2, v0, LAv;->e:Ljava/lang/Object;

    check-cast v2, LiQ1;

    iget-object v0, v0, LAv;->c:Ljava/lang/Object;

    check-cast v0, LeQ1;

    const/4 v3, 0x0

    invoke-direct {v1, p1, v2, v0, v3}, Lyv;-><init>(Ly90;LiQ1;LeQ1;LyF;)V

    const/4 p1, 0x3

    invoke-static {p2, v3, v3, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LAv;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LRx0;

    iget-object p2, p0, LAv;->d:Ljava/lang/Object;

    check-cast p2, LWE1;

    iget-object v0, p0, LAv;->c:Ljava/lang/Object;

    check-cast v0, LWE1;

    iget-object v1, p0, LAv;->b:Ljava/lang/Object;

    check-cast v1, LWE1;

    instance-of v2, p1, LFr1;

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    iget p1, v1, LWE1;->a:I

    add-int/2addr p1, v3

    iput p1, v1, LWE1;->a:I

    goto :goto_0

    :cond_0
    instance-of v2, p1, LGr1;

    if-eqz v2, :cond_1

    iget p1, v1, LWE1;->a:I

    add-int/lit8 p1, p1, -0x1

    iput p1, v1, LWE1;->a:I

    goto :goto_0

    :cond_1
    instance-of v2, p1, LEr1;

    if-eqz v2, :cond_2

    iget p1, v1, LWE1;->a:I

    add-int/lit8 p1, p1, -0x1

    iput p1, v1, LWE1;->a:I

    goto :goto_0

    :cond_2
    instance-of v2, p1, Lil0;

    if-eqz v2, :cond_3

    iget p1, v0, LWE1;->a:I

    add-int/2addr p1, v3

    iput p1, v0, LWE1;->a:I

    goto :goto_0

    :cond_3
    instance-of v2, p1, Ljl0;

    if-eqz v2, :cond_4

    iget p1, v0, LWE1;->a:I

    add-int/lit8 p1, p1, -0x1

    iput p1, v0, LWE1;->a:I

    goto :goto_0

    :cond_4
    instance-of v2, p1, LMa0;

    if-eqz v2, :cond_5

    iget p1, p2, LWE1;->a:I

    add-int/2addr p1, v3

    iput p1, p2, LWE1;->a:I

    goto :goto_0

    :cond_5
    instance-of p1, p1, LNa0;

    if-eqz p1, :cond_6

    iget p1, p2, LWE1;->a:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p2, LWE1;->a:I

    :cond_6
    :goto_0
    iget p1, v1, LWE1;->a:I

    const/4 v1, 0x0

    if-lez p1, :cond_7

    move p1, v3

    goto :goto_1

    :cond_7
    move p1, v1

    :goto_1
    iget v0, v0, LWE1;->a:I

    if-lez v0, :cond_8

    move v0, v3

    goto :goto_2

    :cond_8
    move v0, v1

    :goto_2
    iget p2, p2, LWE1;->a:I

    if-lez p2, :cond_9

    move p2, v3

    goto :goto_3

    :cond_9
    move p2, v1

    :goto_3
    iget-object v2, p0, LAv;->e:Ljava/lang/Object;

    check-cast v2, LMN;

    iget-boolean v4, v2, LMN;->b:Z

    if-eq v4, p1, :cond_a

    iput-boolean p1, v2, LMN;->b:Z

    move v1, v3

    :cond_a
    iget-boolean p1, v2, LMN;->c:Z

    if-eq p1, v0, :cond_b

    iput-boolean v0, v2, LMN;->c:Z

    move v1, v3

    :cond_b
    iget-boolean p1, v2, LMN;->d:Z

    if-eq p1, p2, :cond_c

    iput-boolean p2, v2, LMN;->d:Z

    goto :goto_4

    :cond_c
    move v3, v1

    :goto_4
    if-eqz v3, :cond_d

    invoke-static {v2}, Laz0;->u(LHW;)V

    :cond_d
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    iget-object p1, p0, LAv;->b:Ljava/lang/Object;

    check-cast p1, LxM0;

    iget-object p1, p1, LxM0;->e:LzK0;

    iget-object p2, p1, LzK0;->b:LLl1;

    invoke-virtual {p2}, LLl1;->h()I

    move-result p2

    div-int/lit8 p2, p2, 0xc

    iget-object p1, p1, LzK0;->b:LLl1;

    invoke-virtual {p1}, LLl1;->h()I

    move-result p1

    rem-int/lit8 p1, p1, 0xc

    const/4 v0, 0x1

    add-int/2addr p1, v0

    iget-object v1, p0, LAv;->c:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, LAv;->d:Ljava/lang/Object;

    check-cast v2, Lgt;

    iget-object v3, p0, LAv;->e:Ljava/lang/Object;

    check-cast v3, LBx0;

    iget v3, v3, Lzx0;->a:I

    add-int/2addr v3, p2

    check-cast v2, Lht;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, p1, v0}, Ljava/time/LocalDate;->of(III)Ljava/time/LocalDate;

    move-result-object p1

    invoke-virtual {v2, p1}, Lht;->d(Ljava/time/LocalDate;)Ljt;

    move-result-object p1

    iget-wide p1, p1, Ljt;->e:J

    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, p1, p2}, Ljava/lang/Long;-><init>(J)V

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iget-object p2, p0, LAv;->d:Ljava/lang/Object;

    check-cast p2, Lq82;

    iget-object v0, p0, LAv;->b:Ljava/lang/Object;

    check-cast v0, LeN0;

    if-eqz p1, :cond_e

    invoke-virtual {v0}, LeN0;->b()Z

    move-result p1

    if-eqz p1, :cond_e

    iget-object p1, p0, LAv;->c:Ljava/lang/Object;

    check-cast p1, LO82;

    invoke-virtual {p2}, Lq82;->n()LB82;

    move-result-object v1

    iget-object v2, p0, LAv;->e:Ljava/lang/Object;

    check-cast v2, LZr0;

    iget-object p2, p2, Lq82;->b:Lvd1;

    invoke-static {p1, v0, v1, v2, p2}, LCg2;->n0(LO82;LeN0;LB82;LZr0;Lvd1;)V

    goto :goto_5

    :cond_e
    invoke-static {v0}, LCg2;->J(LeN0;)V

    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    instance-of v0, p2, LGv;

    if-eqz v0, :cond_f

    move-object v0, p2

    check-cast v0, LGv;

    iget v1, v0, LGv;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_f

    sub-int/2addr v1, v2

    iput v1, v0, LGv;->j:I

    goto :goto_6

    :cond_f
    new-instance v0, LGv;

    invoke-direct {v0, p0, p2}, LGv;-><init>(LAv;LyF;)V

    :goto_6
    iget-object p2, v0, LGv;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LGv;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_11

    if-ne v2, v3, :cond_10

    iget-object p1, v0, LGv;->g:Ljava/lang/Object;

    iget-object v0, v0, LGv;->f:LAv;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_7

    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_11
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LAv;->b:Ljava/lang/Object;

    check-cast p2, LYE1;

    iget-object p2, p2, LYE1;->a:Ljava/lang/Object;

    check-cast p2, LZA0;

    if-eqz p2, :cond_12

    new-instance v2, Lkotlinx/coroutines/flow/internal/ChildCancelledException;

    invoke-direct {v2}, Lkotlinx/coroutines/flow/internal/ChildCancelledException;-><init>()V

    invoke-interface {p2, v2}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    iput-object p0, v0, LGv;->f:LAv;

    iput-object p1, v0, LGv;->g:Ljava/lang/Object;

    iput v3, v0, LGv;->j:I

    invoke-interface {p2, v0}, LZA0;->C(LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_12

    goto :goto_8

    :cond_12
    move-object v0, p0

    :goto_7
    iget-object p2, v0, LAv;->b:Ljava/lang/Object;

    check-cast p2, LYE1;

    iget-object v1, v0, LAv;->c:Ljava/lang/Object;

    check-cast v1, LSG;

    sget-object v2, LVG;->d:LVG;

    new-instance v4, LFv;

    iget-object v5, v0, LAv;->d:Ljava/lang/Object;

    check-cast v5, LIv;

    iget-object v0, v0, LAv;->e:Ljava/lang/Object;

    check-cast v0, LA90;

    const/4 v6, 0x0

    invoke-direct {v4, v5, v0, p1, v6}, LFv;-><init>(LIv;LA90;Ljava/lang/Object;LyF;)V

    invoke-static {v1, v6, v2, v4, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    iput-object p1, p2, LYE1;->a:Ljava/lang/Object;

    sget-object v1, LTi2;->a:LTi2;

    :goto_8
    return-object v1

    :pswitch_3
    check-cast p1, Ly90;

    invoke-virtual {p0, p1, p2}, LAv;->a(Ly90;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
