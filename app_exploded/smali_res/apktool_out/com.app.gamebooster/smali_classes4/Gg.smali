.class public final synthetic LGg;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V
    .locals 0

    iput p7, p0, LGg;->b:I

    move-object p7, p4

    move-object p4, p3

    move p3, p6

    move-object p6, p7

    move-object p7, p5

    move-object p5, p2

    move p2, p1

    move-object p1, p0

    invoke-direct/range {p1 .. p7}, Laf0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LGg;->b:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LtI0;

    check-cast p2, LtI0;

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "p1"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, LL81;

    invoke-virtual {v0, p1, p2}, LL81;->a(LtI0;LtI0;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, LtI0;

    check-cast p2, LtI0;

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "p1"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, LBg2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LK81;->b:LJ81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LJ81;->b:LL81;

    invoke-virtual {v0, p1, p2}, LL81;->b(LtI0;LtI0;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p2, p1}, LL81;->b(LtI0;LtI0;)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result p2

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/features/overlay/OverlayService;

    iget-boolean v1, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->n:Z

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v1, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    new-instance v2, Lwi1;

    invoke-static {p1}, Lfk0;->l0(F)I

    move-result p1

    invoke-static {p2}, Lfk0;->l0(F)I

    move-result p2

    invoke-direct {v2, p1, p2}, Lwi1;-><init>(II)V

    invoke-virtual {v1, v2}, Lgz2;->m(LRi1;)V

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->a()V

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, LAQ1;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, LRB0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p1, p2}, LAQ1;->j(I)Z

    move-result v1

    if-nez v1, :cond_2

    invoke-interface {p1, p2}, LAQ1;->h(I)LAQ1;

    move-result-object p1

    invoke-interface {p1}, LAQ1;->c()Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    goto :goto_2

    :cond_2
    const/4 p1, 0x0

    :goto_2
    iput-boolean p1, v0, LRB0;->b:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_3
    check-cast p1, Ldb0;

    check-cast p2, Ldb0;

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lqb0;

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_3

    goto/16 :goto_5

    :cond_3
    check-cast p2, Leb0;

    invoke-virtual {p2}, Leb0;->a()Z

    move-result p2

    check-cast p1, Leb0;

    invoke-virtual {p1}, Leb0;->a()Z

    move-result p1

    if-ne p2, p1, :cond_4

    goto/16 :goto_5

    :cond_4
    iget-object p1, v0, Lqb0;->d:Lkotlin/jvm/functions/Function1;

    if-eqz p1, :cond_5

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    const/4 p1, 0x0

    if-eqz p2, :cond_7

    invoke-virtual {v0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v1

    new-instance v2, Lpb0;

    invoke-direct {v2, v0, p1}, Lpb0;-><init>(Lqb0;LyF;)V

    const/4 v3, 0x3

    invoke-static {v1, p1, p1, v2, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v1, LYE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, LV9;

    const/16 v3, 0xc

    invoke-direct {v2, v3, v1, v0}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v2}, Lpe0;->I(Lg11;Lte0;)V

    iget-object v1, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v1, LOL0;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, LOL0;->a()LOL0;

    goto :goto_3

    :cond_6
    move-object v1, p1

    :goto_3
    iput-object v1, v0, Lqb0;->f:LOL0;

    iget-object v1, v0, Lqb0;->g:Lk91;

    if-eqz v1, :cond_9

    invoke-virtual {v1}, Lk91;->k()Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-virtual {v0}, Lqb0;->v0()V

    goto :goto_4

    :cond_7
    iget-object v1, v0, Lqb0;->f:LOL0;

    if-eqz v1, :cond_8

    invoke-virtual {v1}, LOL0;->b()V

    :cond_8
    iput-object p1, v0, Lqb0;->f:LOL0;

    invoke-virtual {v0}, Lqb0;->v0()V

    :cond_9
    :goto_4
    invoke-static {v0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->H()V

    iget-object v1, v0, Lqb0;->c:Ls31;

    if-eqz v1, :cond_c

    if-eqz p2, :cond_b

    iget-object p2, v0, Lqb0;->e:LMa0;

    if-eqz p2, :cond_a

    new-instance v2, LNa0;

    invoke-direct {v2, p2}, LNa0;-><init>(LMa0;)V

    invoke-virtual {v0, v1, v2}, Lqb0;->u0(Ls31;LRx0;)V

    iput-object p1, v0, Lqb0;->e:LMa0;

    :cond_a
    new-instance p1, LMa0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v1, p1}, Lqb0;->u0(Ls31;LRx0;)V

    iput-object p1, v0, Lqb0;->e:LMa0;

    goto :goto_5

    :cond_b
    iget-object p2, v0, Lqb0;->e:LMa0;

    if-eqz p2, :cond_c

    new-instance v2, LNa0;

    invoke-direct {v2, p2}, LNa0;-><init>(LMa0;)V

    invoke-virtual {v0, v1, v2}, Lqb0;->u0(Ls31;LRx0;)V

    iput-object p1, v0, Lqb0;->e:LMa0;

    :cond_c
    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    check-cast p1, Ldb0;

    check-cast p2, Ldb0;

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lhb0;

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_d

    goto :goto_6

    :cond_d
    check-cast p2, Leb0;

    invoke-virtual {p2}, Leb0;->a()Z

    move-result p2

    check-cast p1, Leb0;

    invoke-virtual {p1}, Leb0;->a()Z

    move-result p1

    if-ne p2, p1, :cond_e

    goto :goto_6

    :cond_e
    const/4 p1, 0x0

    if-eqz p2, :cond_10

    new-instance p2, LYE1;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lf3;

    const/4 v2, 0x7

    invoke-direct {v1, v2, p2, v0}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v1}, Lpe0;->I(Lg11;Lte0;)V

    iget-object p2, p2, LYE1;->a:Ljava/lang/Object;

    check-cast p2, LOL0;

    if-eqz p2, :cond_f

    invoke-virtual {p2}, LOL0;->a()LOL0;

    move-object p1, p2

    :cond_f
    iput-object p1, v0, Lhb0;->d:LOL0;

    goto :goto_6

    :cond_10
    iget-object p2, v0, Lhb0;->d:LOL0;

    if-eqz p2, :cond_11

    invoke-virtual {p2}, LOL0;->b()V

    :cond_11
    iput-object p1, v0, Lhb0;->d:LOL0;

    :goto_6
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_5
    check-cast p1, Ljava/lang/String;

    check-cast p2, Lhy1;

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, LQ61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, p2}, LQ61;->a(Ljava/lang/String;Lhy1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
