.class public final synthetic LUN1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LUN1;->a:I

    iput-object p2, p0, LUN1;->b:Ljava/lang/Object;

    iput-object p3, p0, LUN1;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lk92;Lvd;LNO0;)V
    .locals 0

    .line 2
    const/4 p1, 0x4

    iput p1, p0, LUN1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LUN1;->b:Ljava/lang/Object;

    iput-object p3, p0, LUN1;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iget v0, p0, LUN1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, LXt2;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/View;

    check-cast p1, LPU;

    invoke-virtual {v0, v1}, LXt2;->a(Landroid/view/View;)V

    new-instance p1, LM8;

    const/16 v2, 0x9

    invoke-direct {p1, v2, v0, v1}, LM8;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :pswitch_0
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/We;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    check-cast p1, Lcom/ironsource/He;

    invoke-static {v0, v1, p1}, Lcom/ironsource/We;->l(Lcom/ironsource/We;Landroid/content/Context;Lcom/ironsource/He;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/We;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, LYE1;

    check-cast p1, Lcom/ironsource/Je;

    invoke-static {v0, v1, p1}, Lcom/ironsource/We;->r(Lcom/ironsource/We;LYE1;Lcom/ironsource/Je;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_2
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, LNq2;

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LjI1;

    if-eqz p1, :cond_0

    iget-object p1, p1, LjI1;->a:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/util/concurrent/CancellationException;

    const-string v0, "Session cancelled before start"

    invoke-direct {p1, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    iget-object v0, v1, LNq2;->i:Ljr;

    new-instance v1, Lvq2;

    invoke-direct {v1, p1}, Lvq2;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, v1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Lnk2;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    iget p1, v0, Lnk2;->e:F

    const/4 v2, 0x0

    iput v2, v0, Lnk2;->e:F

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, LhL1;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, Ljh2;

    check-cast p1, Lmh2;

    iget-object v2, v0, LhL1;->a:Ljava/lang/Object;

    check-cast v2, Lf91;

    monitor-enter v2

    :try_start_0
    invoke-interface {p1}, Lmh2;->a()Z

    move-result v3

    if-eqz v3, :cond_1

    iget-object v0, v0, LhL1;->b:Ljava/lang/Object;

    check-cast v0, LYU0;

    invoke-virtual {v0, v1, p1}, LYU0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lmh2;

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    iget-object p1, v0, LhL1;->b:Ljava/lang/Object;

    check-cast p1, LYU0;

    invoke-virtual {p1, v1}, LYU0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lmh2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit v2

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_2
    monitor-exit v2

    throw p1

    :pswitch_5
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Lde2;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, LZd2;

    check-cast p1, LPU;

    iget-object p1, v0, Lde2;->i:LlX1;

    invoke-virtual {p1, v1}, LlX1;->add(Ljava/lang/Object;)Z

    new-instance p1, LM8;

    const/16 v2, 0x8

    invoke-direct {p1, v2, v0, v1}, LM8;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :pswitch_6
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Lde2;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, LVd2;

    check-cast p1, LPU;

    new-instance p1, LM8;

    const/4 v2, 0x7

    invoke-direct {p1, v2, v0, v1}, LM8;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :pswitch_7
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Lde2;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, Lde2;

    check-cast p1, LPU;

    iget-object p1, v0, Lde2;->j:LlX1;

    invoke-virtual {p1, v1}, LlX1;->add(Ljava/lang/Object;)Z

    new-instance p1, LM8;

    const/4 v2, 0x6

    invoke-direct {p1, v2, v0, v1}, LM8;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :pswitch_8
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, LSG;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, Lde2;

    check-cast p1, LPU;

    sget-object p1, LVG;->d:LVG;

    new-instance v2, Lbe2;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, Lbe2;-><init>(Lde2;LyF;)V

    const/4 v1, 0x1

    invoke-static {v0, v3, p1, v2, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance p1, Lsa;

    const/4 v0, 0x2

    invoke-direct {p1, v0}, Lsa;-><init>(I)V

    return-object p1

    :pswitch_9
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    check-cast p1, Ldo1;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    move-object v3, v0

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    move v4, v2

    :goto_3
    if-ge v4, v3, :cond_2

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lkotlin/Pair;

    iget-object v6, v5, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v6, Leo1;

    iget-object v5, v5, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v5, Lyx0;

    iget-wide v7, v5, Lyx0;->a:J

    invoke-static {p1, v6, v7, v8}, Ldo1;->o(Ldo1;Leo1;J)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_2
    if-eqz v1, :cond_4

    move-object v0, v1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    :goto_4
    if-ge v2, v0, :cond_4

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlin/Pair;

    iget-object v4, v3, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v4, Leo1;

    iget-object v3, v3, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v3, Lte0;

    if-eqz v3, :cond_3

    invoke-interface {v3}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lyx0;

    iget-wide v5, v3, Lyx0;->a:J

    goto :goto_5

    :cond_3
    const-wide/16 v5, 0x0

    :goto_5
    invoke-static {p1, v4, v5, v6}, Ldo1;->o(Ldo1;Leo1;J)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_a
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Lk92;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, Lvd;

    check-cast p1, Lvi0;

    iget-object v2, v0, Lk92;->b:Lwd;

    iget-object v0, v0, Lk92;->a:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Le92;

    const/4 v4, 0x0

    if-eqz v3, :cond_5

    iget-object v3, v3, Le92;->a:LZ82;

    if-eqz v3, :cond_5

    iget-object v3, v3, LZ82;->a:Lwd;

    goto :goto_6

    :cond_5
    move-object v3, v4

    :goto_6
    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x1

    if-nez v2, :cond_7

    :cond_6
    :goto_7
    move-object v6, v4

    goto :goto_9

    :cond_7
    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le92;

    if-eqz v0, :cond_6

    iget-object v2, v0, Le92;->b:LS21;

    invoke-static {v1, v0}, Lk92;->c(Lvd;Le92;)Lvd;

    move-result-object v1

    if-nez v1, :cond_8

    goto :goto_7

    :cond_8
    iget v5, v1, Lvd;->c:I

    iget v1, v1, Lvd;->b:I

    invoke-virtual {v0, v1, v5}, Le92;->i(II)Lia;

    move-result-object v6

    invoke-virtual {v0, v1}, Le92;->b(I)LiE1;

    move-result-object v7

    sub-int/2addr v5, v3

    invoke-virtual {v0, v5}, Le92;->b(I)LiE1;

    move-result-object v0

    invoke-virtual {v2, v1}, LS21;->d(I)I

    move-result v1

    invoke-virtual {v2, v5}, LS21;->d(I)I

    move-result v2

    if-ne v1, v2, :cond_9

    iget v0, v0, LiE1;->a:F

    iget v1, v7, LiE1;->a:F

    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    move-result v0

    goto :goto_8

    :cond_9
    const/4 v0, 0x0

    :goto_8
    iget v1, v7, LiE1;->b:F

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v7, v0

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v0, v0

    const/16 v2, 0x20

    shl-long/2addr v7, v2

    const-wide v9, 0xffffffffL

    and-long/2addr v0, v9

    or-long/2addr v0, v7

    const-wide v7, -0x7fffffff80000000L    # -1.0609978955E-314

    xor-long/2addr v0, v7

    invoke-virtual {v6, v0, v1}, Lia;->h(J)V

    :goto_9
    if-eqz v6, :cond_a

    new-instance v4, Lj92;

    invoke-direct {v4, v6}, Lj92;-><init>(Lia;)V

    :cond_a
    if-eqz v4, :cond_b

    check-cast p1, LBI1;

    invoke-virtual {p1, v4}, LBI1;->v(LAS1;)V

    invoke-virtual {p1, v3}, LBI1;->k(Z)V

    :cond_b
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_b
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Lvd;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, LNO0;

    iget-object v1, v1, LNO0;->b:LLl1;

    check-cast p1, LP62;

    iget-object v2, v0, Lvd;->a:Ljava/lang/Object;

    check-cast v2, LLO0;

    invoke-virtual {v2}, LLO0;->b()Ll92;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_c

    iget-object v3, v3, Ll92;->a:LPX1;

    goto :goto_a

    :cond_c
    move-object v3, v4

    :goto_a
    invoke-virtual {v1}, LLl1;->h()I

    move-result v5

    and-int/lit8 v5, v5, 0x1

    if-eqz v5, :cond_d

    invoke-virtual {v2}, LLO0;->b()Ll92;

    move-result-object v5

    if-eqz v5, :cond_d

    iget-object v5, v5, Ll92;->b:LPX1;

    goto :goto_b

    :cond_d
    move-object v5, v4

    :goto_b
    if-eqz v3, :cond_e

    invoke-virtual {v3, v5}, LPX1;->c(LPX1;)LPX1;

    move-result-object v5

    :cond_e
    invoke-virtual {v1}, LLl1;->h()I

    move-result v3

    and-int/lit8 v3, v3, 0x2

    if-eqz v3, :cond_f

    invoke-virtual {v2}, LLO0;->b()Ll92;

    move-result-object v3

    if-eqz v3, :cond_f

    iget-object v3, v3, Ll92;->c:LPX1;

    goto :goto_c

    :cond_f
    move-object v3, v4

    :goto_c
    if-eqz v5, :cond_10

    invoke-virtual {v5, v3}, LPX1;->c(LPX1;)LPX1;

    move-result-object v3

    :cond_10
    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    and-int/lit8 v1, v1, 0x4

    if-eqz v1, :cond_11

    invoke-virtual {v2}, LLO0;->b()Ll92;

    move-result-object v1

    if-eqz v1, :cond_11

    iget-object v4, v1, Ll92;->d:LPX1;

    :cond_11
    if-eqz v3, :cond_12

    invoke-virtual {v3, v4}, LPX1;->c(LPX1;)LPX1;

    move-result-object v4

    :cond_12
    new-instance v1, LTE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iget-object v2, p1, LP62;->a:Lwd;

    new-instance v3, LIb;

    invoke-direct {v3, v1, v0, v4}, LIb;-><init>(LTE1;Lvd;LPX1;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lud;

    invoke-direct {v0, v2}, Lud;-><init>(Lwd;)V

    iget-object v1, v0, Lud;->c:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v4, 0x0

    :goto_d
    if-ge v4, v2, :cond_13

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ltd;

    const/high16 v6, -0x80000000

    invoke-virtual {v5, v6}, Ltd;->a(I)Lvd;

    move-result-object v5

    invoke-virtual {v3, v5}, LIb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lvd;

    new-instance v6, Ltd;

    iget-object v7, v5, Lvd;->a:Ljava/lang/Object;

    iget v8, v5, Lvd;->b:I

    iget v9, v5, Lvd;->c:I

    iget-object v5, v5, Lvd;->d:Ljava/lang/String;

    invoke-direct {v6, v5, v8, v9, v7}, Ltd;-><init>(Ljava/lang/String;IILjava/lang/Object;)V

    invoke-virtual {v1, v4, v6}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v4, v4, 0x1

    goto :goto_d

    :cond_13
    invoke-virtual {v0}, Lud;->e()Lwd;

    move-result-object v0

    iput-object v0, p1, LP62;->b:Lwd;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_c
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Lte0;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, Lte0;

    check-cast p1, Lq72;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    if-eqz v1, :cond_14

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_e

    :cond_14
    const/4 v0, 0x1

    :goto_e
    if-eqz v0, :cond_15

    invoke-interface {p1}, Lq72;->close()V

    :cond_15
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_d
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, LV31;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, Ls31;

    check-cast p1, LPU;

    new-instance p1, LM8;

    const/4 v2, 0x4

    invoke-direct {p1, v2, v0, v1}, LM8;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :pswitch_e
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Pd;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/Sd;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/ironsource/Sd;->b(Lcom/ironsource/Pd;Lcom/ironsource/Sd;Z)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_f
    iget-object v0, p0, LUN1;->b:Ljava/lang/Object;

    check-cast v0, LiO1;

    iget-object v1, p0, LUN1;->c:Ljava/lang/Object;

    check-cast v1, LlO1;

    check-cast p1, LVV;

    iget-boolean v2, p1, LVV;->b:Z

    if-eqz v2, :cond_16

    const/high16 v2, -0x40800000    # -1.0f

    goto :goto_f

    :cond_16
    const/high16 v2, 0x3f800000    # 1.0f

    :goto_f
    iget-wide v3, p1, LVV;->a:J

    iget-object p1, v1, LlO1;->d:LFg1;

    sget-object v1, LFg1;->b:LFg1;

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-ne p1, v1, :cond_17

    invoke-static {v3, v4, v5, v6}, Lsd1;->a(JIF)J

    move-result-wide v3

    goto :goto_10

    :cond_17
    const/4 p1, 0x2

    invoke-static {v3, v4, p1, v6}, Lsd1;->a(JIF)J

    move-result-wide v3

    :goto_10
    invoke-static {v2, v3, v4}, Lsd1;->h(FJ)J

    move-result-wide v1

    invoke-virtual {v0, v5, v1, v2}, LiO1;->a(IJ)J

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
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
