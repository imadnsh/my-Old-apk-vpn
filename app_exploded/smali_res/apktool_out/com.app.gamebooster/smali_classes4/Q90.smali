.class public final LQ90;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LQ90;->a:I

    iput-object p2, p0, LQ90;->c:Ljava/lang/Object;

    iput-object p3, p0, LQ90;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LA90;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LQ90;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ90;->b:Ljava/lang/Object;

    check-cast p2, LP32;

    iput-object p2, p0, LQ90;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LA90;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .line 3
    iput p3, p0, LQ90;->a:I

    iput-object p1, p0, LQ90;->b:Ljava/lang/Object;

    iput-object p2, p0, LQ90;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ILyF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, LSZ1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LSZ1;

    iget v1, v0, LSZ1;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LSZ1;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LSZ1;

    invoke-direct {v0, p0, p2}, LSZ1;-><init>(LQ90;LyF;)V

    :goto_0
    iget-object p2, v0, LSZ1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LSZ1;->h:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    if-lez p1, :cond_3

    iget-object p1, p0, LQ90;->c:Ljava/lang/Object;

    check-cast p1, LTE1;

    iget-boolean p2, p1, LTE1;->a:Z

    if-nez p2, :cond_3

    iput-boolean v4, p1, LTE1;->a:Z

    iget-object p1, p0, LQ90;->b:Ljava/lang/Object;

    check-cast p1, LA90;

    sget-object p2, LET1;->a:LET1;

    iput v4, v0, LSZ1;->h:I

    invoke-interface {p1, p2, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    return-object v3
.end method

.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LQ90;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LwE;

    iget-object p2, p0, LQ90;->c:Ljava/lang/Object;

    check-cast p2, LYd1;

    iget-object v0, p0, LQ90;->b:Ljava/lang/Object;

    check-cast v0, Lpv2;

    invoke-interface {p2, v0, p1}, LYd1;->d(Lpv2;LwE;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LRx0;

    iget-object p2, p0, LQ90;->c:Ljava/lang/Object;

    check-cast p2, LWE1;

    instance-of v0, p1, LFr1;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget p1, p2, LWE1;->a:I

    add-int/2addr p1, v1

    iput p1, p2, LWE1;->a:I

    goto :goto_0

    :cond_0
    instance-of v0, p1, LGr1;

    if-eqz v0, :cond_1

    iget p1, p2, LWE1;->a:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p2, LWE1;->a:I

    goto :goto_0

    :cond_1
    instance-of p1, p1, LEr1;

    if-eqz p1, :cond_2

    iget p1, p2, LWE1;->a:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p2, LWE1;->a:I

    :cond_2
    :goto_0
    iget p1, p2, LWE1;->a:I

    if-lez p1, :cond_3

    goto :goto_1

    :cond_3
    const/4 v1, 0x0

    :goto_1
    iget-object p1, p0, LQ90;->b:Ljava/lang/Object;

    check-cast p1, Lza2;

    iget-boolean p2, p1, Lza2;->c:Z

    if-eq p2, v1, :cond_4

    iput-boolean v1, p1, Lza2;->c:Z

    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->G()V

    :cond_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-virtual {p0, p1, p2}, LQ90;->a(ILyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, Lsd1;

    iget-wide v0, p1, Lsd1;->a:J

    iget-object p1, p0, LQ90;->c:Ljava/lang/Object;

    check-cast p1, LMb;

    invoke-virtual {p1}, LMb;->d()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lsd1;

    iget-wide v2, v2, Lsd1;->a:J

    const-wide v4, 0x7fffffff7fffffffL

    and-long/2addr v2, v4

    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v2, v2, v6

    sget-object v3, LTi2;->a:LTi2;

    if-eqz v2, :cond_6

    and-long/2addr v4, v0

    cmp-long v2, v4, v6

    if-eqz v2, :cond_6

    invoke-virtual {p1}, LMb;->d()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lsd1;

    iget-wide v4, v2, Lsd1;->a:J

    const-wide v6, 0xffffffffL

    and-long/2addr v4, v6

    long-to-int v2, v4

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    and-long v4, v0, v6

    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    cmpg-float v2, v2, v4

    if-nez v2, :cond_5

    goto :goto_2

    :cond_5
    iget-object p2, p0, LQ90;->b:Ljava/lang/Object;

    check-cast p2, LSG;

    new-instance v2, LEP1;

    const/4 v4, 0x0

    invoke-direct {v2, p1, v0, v1, v4}, LEP1;-><init>(LMb;JLyF;)V

    const/4 p1, 0x3

    invoke-static {p2, v4, v4, v2, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    goto :goto_3

    :cond_6
    :goto_2
    new-instance v2, Lsd1;

    invoke-direct {v2, v0, v1}, Lsd1;-><init>(J)V

    invoke-virtual {p1, p2, v2}, LMb;->e(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_7

    move-object v3, p1

    :cond_7
    :goto_3
    return-object v3

    :pswitch_3
    check-cast p1, LRx0;

    iget-object p2, p0, LQ90;->c:Ljava/lang/Object;

    check-cast p2, Landroidx/compose/material/ripple/RippleNode;

    instance-of v0, p1, LHr1;

    if-eqz v0, :cond_9

    iget-boolean v0, p2, Landroidx/compose/material/ripple/RippleNode;->h:Z

    if-eqz v0, :cond_8

    check-cast p1, LHr1;

    invoke-virtual {p2, p1}, Landroidx/compose/material/ripple/RippleNode;->r0(LHr1;)V

    goto :goto_4

    :cond_8
    iget-object p2, p2, Landroidx/compose/material/ripple/RippleNode;->i:LE31;

    invoke-virtual {p2, p1}, LE31;->a(Ljava/lang/Object;)V

    goto :goto_4

    :cond_9
    iget-object v0, p0, LQ90;->b:Ljava/lang/Object;

    check-cast v0, LSG;

    iget-object v1, p2, Landroidx/compose/material/ripple/RippleNode;->e:Lsc;

    if-nez v1, :cond_a

    new-instance v1, Lsc;

    iget-boolean v2, p2, Landroidx/compose/material/ripple/RippleNode;->b:Z

    iget-object v3, p2, Landroidx/compose/material/ripple/RippleNode;->d:Landroidx/compose/material3/b;

    invoke-direct {v1, v2, v3}, Lsc;-><init>(ZLte0;)V

    invoke-static {p2}, Laz0;->u(LHW;)V

    iput-object v1, p2, Landroidx/compose/material/ripple/RippleNode;->e:Lsc;

    :cond_a
    invoke-virtual {v1, p1, v0}, Lsc;->b(LRx0;LSG;)V

    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    check-cast p1, LRx0;

    iget-object p2, p0, LQ90;->c:Ljava/lang/Object;

    check-cast p2, LDa;

    instance-of v0, p1, LFr1;

    if-eqz v0, :cond_c

    move-object v2, p1

    check-cast v2, LFr1;

    iget-object p1, p2, LDa;->h:LfJ1;

    if-eqz p1, :cond_b

    goto :goto_5

    :cond_b
    iget-object p1, p2, LDa;->g:Landroid/view/ViewGroup;

    invoke-static {p1}, LGz0;->s(Landroid/view/ViewGroup;)LfJ1;

    move-result-object p1

    iput-object p1, p2, LDa;->h:LfJ1;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    :goto_5
    invoke-virtual {p1, p2}, LfJ1;->a(LgJ1;)LiJ1;

    move-result-object v1

    iget-boolean v3, p2, LDa;->c:Z

    iget-wide v4, p2, LDa;->k:J

    iget v6, p2, LDa;->l:I

    iget-object p1, p2, LDa;->e:LV31;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lzz;

    iget-wide v7, p1, Lzz;->a:J

    iget-object p1, p2, LDa;->f:LV31;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LcJ1;

    iget v9, p1, LcJ1;->d:F

    iget-object v10, p2, LDa;->m:LV7;

    invoke-virtual/range {v1 .. v10}, LiJ1;->b(LFr1;ZJIJFLte0;)V

    iget-object p1, p2, LDa;->i:LOl1;

    invoke-virtual {p1, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_6

    :cond_c
    instance-of v0, p1, LGr1;

    if-eqz v0, :cond_d

    check-cast p1, LGr1;

    iget-object p1, p1, LGr1;->a:LFr1;

    iget-object p1, p2, LDa;->i:LOl1;

    invoke-virtual {p1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LiJ1;

    if-eqz p1, :cond_f

    invoke-virtual {p1}, LiJ1;->d()V

    goto :goto_6

    :cond_d
    instance-of v0, p1, LEr1;

    if-eqz v0, :cond_e

    check-cast p1, LEr1;

    iget-object p1, p1, LEr1;->a:LFr1;

    iget-object p1, p2, LDa;->i:LOl1;

    invoke-virtual {p1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LiJ1;

    if-eqz p1, :cond_f

    invoke-virtual {p1}, LiJ1;->d()V

    goto :goto_6

    :cond_e
    iget-object v0, p0, LQ90;->b:Ljava/lang/Object;

    check-cast v0, LSG;

    iget-object p2, p2, LDa;->b:Lsc;

    invoke-virtual {p2, p1, v0}, Lsc;->b(LRx0;LSG;)V

    :cond_f
    :goto_6
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_5
    check-cast p1, LRx0;

    iget-object p2, p0, LQ90;->b:Ljava/lang/Object;

    check-cast p2, LNO0;

    iget-object v0, p0, LQ90;->c:Ljava/lang/Object;

    check-cast v0, LE31;

    instance-of v1, p1, Lil0;

    if-nez v1, :cond_14

    instance-of v1, p1, LMa0;

    if-nez v1, :cond_14

    instance-of v1, p1, LFr1;

    if-eqz v1, :cond_10

    goto :goto_7

    :cond_10
    instance-of v1, p1, Ljl0;

    if-eqz v1, :cond_11

    check-cast p1, Ljl0;

    iget-object p1, p1, Ljl0;->a:Lil0;

    invoke-virtual {v0, p1}, LE31;->j(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_11
    instance-of v1, p1, LNa0;

    if-eqz v1, :cond_12

    check-cast p1, LNa0;

    iget-object p1, p1, LNa0;->a:LMa0;

    invoke-virtual {v0, p1}, LE31;->j(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_12
    instance-of v1, p1, LGr1;

    if-eqz v1, :cond_13

    check-cast p1, LGr1;

    iget-object p1, p1, LGr1;->a:LFr1;

    invoke-virtual {v0, p1}, LE31;->j(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_13
    instance-of v1, p1, LEr1;

    if-eqz v1, :cond_15

    check-cast p1, LEr1;

    iget-object p1, p1, LEr1;->a:LFr1;

    invoke-virtual {v0, p1}, LE31;->j(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_14
    :goto_7
    invoke-virtual {v0, p1}, LE31;->a(Ljava/lang/Object;)V

    :cond_15
    :goto_8
    iget-object p1, v0, LE31;->a:[Ljava/lang/Object;

    iget v0, v0, LE31;->b:I

    const/4 v1, 0x0

    move v2, v1

    :goto_9
    if-ge v1, v0, :cond_19

    aget-object v3, p1, v1

    check-cast v3, LRx0;

    instance-of v4, v3, Lil0;

    if-eqz v4, :cond_16

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 v2, v2, 0x2

    goto :goto_a

    :cond_16
    instance-of v4, v3, LMa0;

    if-eqz v4, :cond_17

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 v2, v2, 0x1

    goto :goto_a

    :cond_17
    instance-of v3, v3, LFr1;

    if-eqz v3, :cond_18

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 v2, v2, 0x4

    :cond_18
    :goto_a
    add-int/lit8 v1, v1, 0x1

    goto :goto_9

    :cond_19
    iget-object p1, p2, LNO0;->b:LLl1;

    invoke-virtual {p1, v2}, LLl1;->i(I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_6
    instance-of v0, p2, Lpa0;

    if-eqz v0, :cond_1a

    move-object v0, p2

    check-cast v0, Lpa0;

    iget v1, v0, Lpa0;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_1a

    sub-int/2addr v1, v2

    iput v1, v0, Lpa0;->g:I

    goto :goto_b

    :cond_1a
    new-instance v0, Lpa0;

    invoke-direct {v0, p0, p2}, Lpa0;-><init>(LQ90;LyF;)V

    :goto_b
    iget-object p2, v0, Lpa0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lpa0;->g:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_1d

    if-eq v2, v4, :cond_1c

    if-ne v2, v3, :cond_1b

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_d

    :cond_1b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1c
    iget-object p1, v0, Lpa0;->j:LA90;

    iget-object v2, v0, Lpa0;->i:Ljava/lang/Object;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_c

    :cond_1d
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LQ90;->b:Ljava/lang/Object;

    check-cast p2, LA90;

    iput-object p1, v0, Lpa0;->i:Ljava/lang/Object;

    iput-object p2, v0, Lpa0;->j:LA90;

    iput v4, v0, Lpa0;->g:I

    iget-object v2, p0, LQ90;->c:Ljava/lang/Object;

    invoke-interface {v2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_1e

    goto :goto_e

    :cond_1e
    move-object v2, p1

    move-object p1, p2

    :goto_c
    const/4 p2, 0x0

    iput-object p2, v0, Lpa0;->i:Ljava/lang/Object;

    iput-object p2, v0, Lpa0;->j:LA90;

    iput v3, v0, Lpa0;->g:I

    invoke-interface {p1, v2, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_1f

    goto :goto_e

    :cond_1f
    :goto_d
    sget-object v1, LTi2;->a:LTi2;

    :goto_e
    return-object v1

    :pswitch_7
    instance-of v0, p2, Lga0;

    if-eqz v0, :cond_20

    move-object v0, p2

    check-cast v0, Lga0;

    iget v1, v0, Lga0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_20

    sub-int/2addr v1, v2

    iput v1, v0, Lga0;->h:I

    goto :goto_f

    :cond_20
    new-instance v0, Lga0;

    invoke-direct {v0, p0, p2}, Lga0;-><init>(LQ90;LyF;)V

    :goto_f
    iget-object p2, v0, Lga0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lga0;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_22

    if-ne v2, v3, :cond_21

    iget-object p1, v0, Lga0;->j:Ljava/lang/Object;

    iget-object v0, v0, Lga0;->f:LQ90;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_10

    :cond_21
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_22
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LQ90;->c:Ljava/lang/Object;

    check-cast p2, Lkotlin/jvm/functions/Function2;

    iput-object p0, v0, Lga0;->f:LQ90;

    iput-object p1, v0, Lga0;->j:Ljava/lang/Object;

    iput v3, v0, Lga0;->h:I

    invoke-interface {p2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_23

    goto :goto_11

    :cond_23
    move-object v0, p0

    :goto_10
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_24

    sget-object v1, LTi2;->a:LTi2;

    :goto_11
    return-object v1

    :cond_24
    iget-object p2, v0, LQ90;->b:Ljava/lang/Object;

    check-cast p2, LYE1;

    iput-object p1, p2, LYE1;->a:Ljava/lang/Object;

    new-instance p1, Lkotlinx/coroutines/flow/internal/AbortFlowException;

    invoke-direct {p1, v0}, Lkotlinx/coroutines/flow/internal/AbortFlowException;-><init>(Ljava/lang/Object;)V

    throw p1

    :pswitch_8
    instance-of v0, p2, Lca0;

    if-eqz v0, :cond_25

    move-object v0, p2

    check-cast v0, Lca0;

    iget v1, v0, Lca0;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_25

    sub-int/2addr v1, v2

    iput v1, v0, Lca0;->g:I

    goto :goto_12

    :cond_25
    new-instance v0, Lca0;

    invoke-direct {v0, p0, p2}, Lca0;-><init>(LQ90;LyF;)V

    :goto_12
    iget-object p2, v0, Lca0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lca0;->g:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_28

    if-eq v2, v4, :cond_27

    if-ne v2, v3, :cond_26

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_14

    :cond_26
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_27
    iget-object p1, v0, Lca0;->h:LA90;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_13

    :cond_28
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LQ90;->b:Ljava/lang/Object;

    check-cast p2, LA90;

    iget-object v2, p0, LQ90;->c:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function2;

    iput-object p2, v0, Lca0;->h:LA90;

    iput v4, v0, Lca0;->g:I

    invoke-interface {v2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_29

    goto :goto_15

    :cond_29
    move-object v11, p2

    move-object p2, p1

    move-object p1, v11

    :goto_13
    const/4 v2, 0x0

    iput-object v2, v0, Lca0;->h:LA90;

    iput v3, v0, Lca0;->g:I

    invoke-interface {p1, p2, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_2a

    goto :goto_15

    :cond_2a
    :goto_14
    sget-object v1, LTi2;->a:LTi2;

    :goto_15
    return-object v1

    :pswitch_9
    instance-of v0, p2, Lba0;

    if-eqz v0, :cond_2b

    move-object v0, p2

    check-cast v0, Lba0;

    iget v1, v0, Lba0;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_2b

    sub-int/2addr v1, v2

    iput v1, v0, Lba0;->g:I

    goto :goto_16

    :cond_2b
    new-instance v0, Lba0;

    invoke-direct {v0, p0, p2}, Lba0;-><init>(LQ90;LyF;)V

    :goto_16
    iget-object p2, v0, Lba0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lba0;->g:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_2e

    if-eq v2, v4, :cond_2d

    if-ne v2, v3, :cond_2c

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_18

    :cond_2c
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2d
    iget-object p1, v0, Lba0;->h:LA90;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_17

    :cond_2e
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LQ90;->b:Ljava/lang/Object;

    check-cast p2, LA90;

    iget-object v2, p0, LQ90;->c:Ljava/lang/Object;

    check-cast v2, LP32;

    iput-object p2, v0, Lba0;->h:LA90;

    iput v4, v0, Lba0;->g:I

    invoke-interface {v2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_2f

    goto :goto_19

    :cond_2f
    move-object v11, p2

    move-object p2, p1

    move-object p1, v11

    :goto_17
    const/4 v2, 0x0

    iput-object v2, v0, Lba0;->h:LA90;

    iput v3, v0, Lba0;->g:I

    invoke-interface {p1, p2, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_30

    goto :goto_19

    :cond_30
    :goto_18
    sget-object v1, LTi2;->a:LTi2;

    :goto_19
    return-object v1

    :pswitch_a
    instance-of v0, p2, LX90;

    if-eqz v0, :cond_31

    move-object v0, p2

    check-cast v0, LX90;

    iget v1, v0, LX90;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_31

    sub-int/2addr v1, v2

    iput v1, v0, LX90;->h:I

    goto :goto_1a

    :cond_31
    new-instance v0, LX90;

    invoke-direct {v0, p0, p2}, LX90;-><init>(LQ90;LyF;)V

    :goto_1a
    iget-object p2, v0, LX90;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LX90;->h:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_34

    if-eq v2, v4, :cond_33

    if-ne v2, v3, :cond_32

    iget-object p1, v0, LX90;->f:LQ90;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1c

    :cond_32
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_33
    iget-object p1, v0, LX90;->j:Ljava/lang/Object;

    iget-object v2, v0, LX90;->f:LQ90;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v11, p2

    move-object p2, p1

    move-object p1, v2

    move-object v2, v11

    goto :goto_1b

    :cond_34
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LQ90;->c:Ljava/lang/Object;

    check-cast p2, LaK;

    iput-object p0, v0, LX90;->f:LQ90;

    iput-object p1, v0, LX90;->j:Ljava/lang/Object;

    iput v4, v0, LX90;->h:I

    invoke-virtual {p2, p1, v0}, LaK;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_35

    goto :goto_1d

    :cond_35
    move-object v2, p2

    move-object p2, p1

    move-object p1, p0

    :goto_1b
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_36

    iget-object v2, p1, LQ90;->b:Ljava/lang/Object;

    check-cast v2, LA90;

    iput-object p1, v0, LX90;->f:LQ90;

    const/4 v5, 0x0

    iput-object v5, v0, LX90;->j:Ljava/lang/Object;

    iput v3, v0, LX90;->h:I

    invoke-interface {v2, p2, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_37

    goto :goto_1d

    :cond_36
    const/4 v4, 0x0

    :cond_37
    :goto_1c
    if-eqz v4, :cond_38

    sget-object v1, LTi2;->a:LTi2;

    :goto_1d
    return-object v1

    :cond_38
    new-instance p2, Lkotlinx/coroutines/flow/internal/AbortFlowException;

    invoke-direct {p2, p1}, Lkotlinx/coroutines/flow/internal/AbortFlowException;-><init>(Ljava/lang/Object;)V

    throw p2

    :pswitch_b
    instance-of v0, p2, LP90;

    if-eqz v0, :cond_39

    move-object v0, p2

    check-cast v0, LP90;

    iget v1, v0, LP90;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_39

    sub-int/2addr v1, v2

    iput v1, v0, LP90;->h:I

    goto :goto_1e

    :cond_39
    new-instance v0, LP90;

    invoke-direct {v0, p0, p2}, LP90;-><init>(LQ90;LyF;)V

    :goto_1e
    iget-object p2, v0, LP90;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LP90;->h:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    if-eqz v2, :cond_3c

    if-ne v2, v4, :cond_3b

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :cond_3a
    :goto_1f
    move-object v1, v3

    goto :goto_20

    :cond_3b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3c
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LQ90;->c:Ljava/lang/Object;

    check-cast p2, LWE1;

    iget v2, p2, LWE1;->a:I

    if-lt v2, v4, :cond_3d

    iget-object p2, p0, LQ90;->b:Ljava/lang/Object;

    check-cast p2, LA90;

    iput v4, v0, LP90;->h:I

    invoke-interface {p2, p1, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3a

    goto :goto_20

    :cond_3d
    add-int/2addr v2, v4

    iput v2, p2, LWE1;->a:I

    goto :goto_1f

    :goto_20
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
