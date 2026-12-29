.class public final LxM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LdO1;


# static fields
.field public static final x:LPH1;


# instance fields
.field public final a:LQO;

.field public b:Z

.field public c:LoM0;

.field public d:Z

.field public final e:LzK0;

.field public final f:LOl1;

.field public final g:Lt31;

.field public h:F

.field public final i:LFP;

.field public final j:Z

.field public k:Landroidx/compose/ui/node/LayoutNode;

.field public final l:LEK0;

.field public final m:Lpl;

.field public final n:LBL0;

.field public final o:LxZ1;

.field public final p:LSL0;

.field public final q:Lsr2;

.field public final r:LPL0;

.field public final s:LV31;

.field public final t:LOl1;

.field public final u:LOl1;

.field public final v:LV31;

.field public final w:LbA2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LIG;

    const/16 v1, 0xf

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LIG;-><init>(IB)V

    new-instance v1, LSB0;

    const/4 v2, 0x6

    invoke-direct {v1, v2}, LSB0;-><init>(I)V

    invoke-static {v0, v1}, Lth0;->H(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)LPH1;

    move-result-object v0

    sput-object v0, LxM0;->x:LPH1;

    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    new-instance v0, LQO;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, -0x1

    iput v1, v0, LQO;->a:I

    iput v1, v0, LQO;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LxM0;->a:LQO;

    new-instance v0, LzK0;

    const/4 v1, 0x1

    invoke-direct {v0, p1, p2, v1}, LzK0;-><init>(III)V

    iput-object v0, p0, LxM0;->e:LzK0;

    sget-object p2, LyM0;->a:LoM0;

    sget-object v0, LY81;->g:LY81;

    new-instance v1, LOl1;

    invoke-direct {v1, p2, v0}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object v1, p0, LxM0;->f:LOl1;

    new-instance p2, Lt31;

    invoke-direct {p2}, Lt31;-><init>()V

    iput-object p2, p0, LxM0;->g:Lt31;

    new-instance p2, Lk0;

    const/16 v0, 0x1a

    invoke-direct {p2, p0, v0}, Lk0;-><init>(Ljava/lang/Object;I)V

    new-instance v0, LFP;

    invoke-direct {v0, p2}, LFP;-><init>(Lkotlin/jvm/functions/Function1;)V

    iput-object v0, p0, LxM0;->i:LFP;

    const/4 p2, 0x1

    iput-boolean p2, p0, LxM0;->j:Z

    new-instance p2, LEK0;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v0}, LEK0;-><init>(LdO1;I)V

    iput-object p2, p0, LxM0;->l:LEK0;

    new-instance p2, Lpl;

    invoke-direct {p2}, Lpl;-><init>()V

    iput-object p2, p0, LxM0;->m:Lpl;

    new-instance p2, LBL0;

    invoke-direct {p2}, LBL0;-><init>()V

    iput-object p2, p0, LxM0;->n:LBL0;

    new-instance p2, LxZ1;

    const/16 v0, 0x14

    invoke-direct {p2, v0}, LxZ1;-><init>(I)V

    iput-object p2, p0, LxM0;->o:LxZ1;

    new-instance p2, LSL0;

    new-instance v0, LtM0;

    invoke-direct {v0, p0, p1}, LtM0;-><init>(LxM0;I)V

    invoke-direct {p2, v0}, LSL0;-><init>(Lkotlin/jvm/functions/Function1;)V

    iput-object p2, p0, LxM0;->p:LSL0;

    new-instance p1, Lsr2;

    const/16 p2, 0x14

    invoke-direct {p1, p0, p2}, Lsr2;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LxM0;->q:Lsr2;

    new-instance p1, LPL0;

    invoke-direct {p1}, LPL0;-><init>()V

    iput-object p1, p0, LxM0;->r:LPL0;

    invoke-static {}, Lje0;->p()LV31;

    move-result-object p1

    iput-object p1, p0, LxM0;->s:LV31;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p2

    iput-object p2, p0, LxM0;->t:LOl1;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LxM0;->u:LOl1;

    invoke-static {}, Lje0;->p()LV31;

    move-result-object p1

    iput-object p1, p0, LxM0;->v:LV31;

    new-instance p1, LbA2;

    const/16 p2, 0x13

    invoke-direct {p1, p2}, LbA2;-><init>(I)V

    iput-object p1, p0, LxM0;->w:LbA2;

    return-void
.end method

.method public static f(LxM0;ILP32;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LuM0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LuM0;-><init>(LxM0;ILyF;)V

    sget-object p1, LZ31;->a:LZ31;

    invoke-virtual {p0, p1, v0, p2}, LxM0;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static j(LxM0;ILP32;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LwM0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LwM0;-><init>(LxM0;ILyF;)V

    sget-object p1, LZ31;->a:LZ31;

    invoke-virtual {p0, p1, v0, p2}, LxM0;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, LxM0;->i:LFP;

    invoke-virtual {v0}, LFP;->a()Z

    move-result v0

    return v0
.end method

.method public final b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p3, LvM0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LvM0;

    iget v1, v0, LvM0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LvM0;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LvM0;

    invoke-direct {v0, p0, p3}, LvM0;-><init>(LxM0;LAF;)V

    :goto_0
    iget-object p3, v0, LvM0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LvM0;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LvM0;->g:LP32;

    move-object p2, p1

    check-cast p2, Lkotlin/jvm/functions/Function2;

    iget-object p1, v0, LvM0;->f:LZ31;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p3, p0, LxM0;->f:LOl1;

    invoke-virtual {p3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p3

    sget-object v2, LyM0;->a:LoM0;

    if-ne p3, v2, :cond_4

    iput-object p1, v0, LvM0;->f:LZ31;

    move-object p3, p2

    check-cast p3, LP32;

    iput-object p3, v0, LvM0;->g:LP32;

    iput v4, v0, LvM0;->j:I

    iget-object p3, p0, LxM0;->m:Lpl;

    invoke-virtual {p3, v0}, Lpl;->d(LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    const/4 p3, 0x0

    iput-object p3, v0, LvM0;->f:LZ31;

    iput-object p3, v0, LvM0;->g:LP32;

    iput v3, v0, LvM0;->j:I

    iget-object p3, p0, LxM0;->i:LFP;

    invoke-virtual {p3, p1, p2, v0}, LFP;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, LxM0;->u:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, LxM0;->t:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final e(F)F
    .locals 1

    iget-object v0, p0, LxM0;->i:LFP;

    invoke-virtual {v0, p1}, LFP;->e(F)F

    move-result p1

    return p1
.end method

.method public final g(LoM0;ZZ)V
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget-object v2, v0, LoM0;->k:Ljava/lang/Object;

    iget v3, v0, LoM0;->n:I

    iget v4, v0, LoM0;->b:I

    iget-object v5, v0, LoM0;->a:LpM0;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    iget-object v7, v1, LxM0;->p:LSL0;

    iput v6, v7, LSL0;->e:I

    iget-object v6, v1, LxM0;->w:LbA2;

    iget-object v7, v1, LxM0;->e:LzK0;

    const/4 v8, 0x0

    const/4 v9, 0x0

    if-nez p2, :cond_4

    iget-boolean v10, v1, LxM0;->b:Z

    if-eqz v10, :cond_4

    iput-object v0, v1, LxM0;->c:LoM0;

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    move-object v3, v0

    goto :goto_0

    :cond_0
    move-object v3, v8

    :goto_0
    invoke-static {v2}, LeM;->c0(LOW1;)LOW1;

    move-result-object v10

    :try_start_0
    iget-object v0, v6, LbA2;->b:Ljava/lang/Object;

    check-cast v0, Ljd;

    iget-object v0, v0, Ljd;->b:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    cmpg-float v0, v0, v9

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    if-eqz v5, :cond_3

    iget v0, v5, LpM0;->a:I

    iget-object v5, v7, LzK0;->b:LLl1;

    invoke-virtual {v5}, LLl1;->h()I

    move-result v5

    if-ne v0, v5, :cond_3

    iget-object v0, v7, LzK0;->c:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    if-ne v4, v0, :cond_3

    iget-object v0, v6, LbA2;->a:Ljava/lang/Object;

    check-cast v0, LzZ1;

    if-eqz v0, :cond_2

    invoke-virtual {v0, v8}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    new-instance v0, Ljd;

    sget-object v4, Lsh0;->b:Lnf2;

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    const/16 v7, 0x3c

    invoke-direct {v0, v4, v5, v8, v7}, Ljd;-><init>(Lmf2;Ljava/lang/Object;Lpd;I)V

    iput-object v0, v6, LbA2;->b:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_3
    :goto_1
    invoke-static {v2, v10, v3}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    return-void

    :goto_2
    invoke-static {v2, v10, v3}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw v0

    :cond_4
    const/4 v10, 0x1

    if-eqz p2, :cond_5

    iput-boolean v10, v1, LxM0;->b:Z

    :cond_5
    if-eqz v5, :cond_6

    iget v12, v5, LpM0;->a:I

    goto :goto_3

    :cond_6
    const/4 v12, 0x0

    :goto_3
    if-nez v12, :cond_8

    if-eqz v4, :cond_7

    goto :goto_4

    :cond_7
    const/4 v12, 0x0

    goto :goto_5

    :cond_8
    :goto_4
    move v12, v10

    :goto_5
    iget-object v13, v1, LxM0;->u:LOl1;

    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v12

    invoke-virtual {v13, v12}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-boolean v12, v0, LoM0;->c:Z

    iget-object v13, v1, LxM0;->t:LOl1;

    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v12

    invoke-virtual {v13, v12}, LOl1;->setValue(Ljava/lang/Object;)V

    iget v12, v1, LxM0;->h:F

    iget v13, v0, LoM0;->d:F

    sub-float/2addr v12, v13

    iput v12, v1, LxM0;->h:F

    iget-object v12, v1, LxM0;->f:LOl1;

    invoke-virtual {v12, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    const-string v12, "scrollOffset should be non-negative"

    if-eqz p3, :cond_b

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    int-to-float v2, v4

    cmpl-float v2, v2, v9

    if-ltz v2, :cond_9

    goto :goto_6

    :cond_9
    const/4 v10, 0x0

    :goto_6
    if-nez v10, :cond_a

    invoke-static {v12}, Lvw0;->c(Ljava/lang/String;)V

    :cond_a
    iget-object v2, v7, LzK0;->c:LLl1;

    invoke-virtual {v2, v4}, LLl1;->i(I)V

    goto/16 :goto_e

    :cond_b
    invoke-static {v2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LpM0;

    invoke-static {v2}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LpM0;

    const-wide/16 v15, -0x1

    if-eqz v13, :cond_c

    iget v13, v13, LpM0;->a:I

    move-object/from16 v17, v12

    int-to-long v11, v13

    goto :goto_7

    :cond_c
    move-object/from16 v17, v12

    move-wide v11, v15

    :goto_7
    const-string v13, "firstVisibleItem:index"

    invoke-static {v13, v11, v12}, Lgw2;->d0(Ljava/lang/String;J)V

    if-eqz v14, :cond_d

    iget v11, v14, LpM0;->a:I

    int-to-long v11, v11

    goto :goto_8

    :cond_d
    move-wide v11, v15

    :goto_8
    const-string v13, "lastVisibleItem:index"

    invoke-static {v13, v11, v12}, Lgw2;->d0(Ljava/lang/String;J)V

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v5, :cond_e

    iget-object v11, v5, LpM0;->i:Ljava/lang/Object;

    goto :goto_9

    :cond_e
    move-object v11, v8

    :goto_9
    iput-object v11, v7, LzK0;->e:Ljava/lang/Object;

    iget-boolean v11, v7, LzK0;->d:Z

    if-nez v11, :cond_f

    if-lez v3, :cond_13

    :cond_f
    iput-boolean v10, v7, LzK0;->d:Z

    int-to-float v11, v4

    cmpl-float v11, v11, v9

    if-ltz v11, :cond_10

    move v11, v10

    goto :goto_a

    :cond_10
    const/4 v11, 0x0

    :goto_a
    if-nez v11, :cond_11

    invoke-static/range {v17 .. v17}, Lvw0;->c(Ljava/lang/String;)V

    :cond_11
    if-eqz v5, :cond_12

    iget v5, v5, LpM0;->a:I

    goto :goto_b

    :cond_12
    const/4 v5, 0x0

    :goto_b
    invoke-virtual {v7, v5, v4}, LzK0;->a(II)V

    :cond_13
    iget-boolean v4, v1, LxM0;->j:Z

    if-eqz v4, :cond_19

    iget-object v4, v1, LxM0;->a:LQO;

    iget v5, v4, LQO;->a:I

    iget-boolean v7, v4, LQO;->b:Z

    const/4 v11, -0x1

    if-eq v5, v11, :cond_15

    move-object v12, v2

    check-cast v12, Ljava/util/Collection;

    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    move-result v12

    if-nez v12, :cond_15

    invoke-static {v0, v7}, LQO;->b(LoM0;Z)I

    move-result v7

    if-eq v5, v7, :cond_15

    iput v11, v4, LQO;->a:I

    iget-object v5, v4, LQO;->e:Ljava/lang/Object;

    check-cast v5, LRL0;

    if-eqz v5, :cond_14

    invoke-interface {v5}, LRL0;->cancel()V

    :cond_14
    iput-object v8, v4, LQO;->e:Ljava/lang/Object;

    :cond_15
    iget v5, v4, LQO;->c:I

    if-eq v5, v11, :cond_18

    iget v7, v4, LQO;->d:F

    cmpg-float v7, v7, v9

    if-nez v7, :cond_16

    goto :goto_d

    :cond_16
    if-eq v5, v3, :cond_18

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_18

    iget v2, v4, LQO;->d:F

    cmpg-float v2, v2, v9

    if-gez v2, :cond_17

    goto :goto_c

    :cond_17
    const/4 v10, 0x0

    :goto_c
    invoke-static {v0, v10}, LQO;->b(LoM0;Z)I

    move-result v2

    if-ltz v2, :cond_18

    if-ge v2, v3, :cond_18

    iput v2, v4, LQO;->a:I

    iget-object v5, v1, LxM0;->q:Lsr2;

    invoke-static {v5, v2}, Lsr2;->W(Lsr2;I)LRL0;

    move-result-object v2

    iput-object v2, v4, LQO;->e:Ljava/lang/Object;

    :cond_18
    :goto_d
    iput v3, v4, LQO;->c:I

    :cond_19
    :goto_e
    if-eqz p2, :cond_1a

    iget v2, v0, LoM0;->f:F

    iget-object v3, v0, LoM0;->i:LcR;

    iget-object v0, v0, LoM0;->h:LSG;

    invoke-virtual {v6, v2, v3, v0}, LbA2;->W(FLcR;LSG;)V

    :cond_1a
    return-void
.end method

.method public final h()LoM0;
    .locals 1

    iget-object v0, p0, LxM0;->f:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoM0;

    return-object v0
.end method

.method public final i(FLoM0;)V
    .locals 5

    iget-boolean v0, p0, LxM0;->j:Z

    if-eqz v0, :cond_6

    iget-object v0, p2, LoM0;->k:Ljava/lang/Object;

    iget-object v1, p2, LoM0;->k:Ljava/lang/Object;

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    iget-object v2, p0, LxM0;->a:LQO;

    if-nez v0, :cond_5

    const/4 v0, 0x0

    cmpg-float v0, p1, v0

    if-gez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {p2, v0}, LQO;->b(LoM0;Z)I

    move-result v3

    if-ltz v3, :cond_5

    iget v4, p2, LoM0;->n:I

    if-ge v3, v4, :cond_5

    iget v4, v2, LQO;->a:I

    if-eq v3, v4, :cond_3

    iget-boolean v4, v2, LQO;->b:Z

    if-eq v4, v0, :cond_2

    const/4 v4, -0x1

    iput v4, v2, LQO;->a:I

    iget-object v4, v2, LQO;->e:Ljava/lang/Object;

    check-cast v4, LRL0;

    if-eqz v4, :cond_1

    invoke-interface {v4}, LRL0;->cancel()V

    :cond_1
    const/4 v4, 0x0

    iput-object v4, v2, LQO;->e:Ljava/lang/Object;

    :cond_2
    iput-boolean v0, v2, LQO;->b:Z

    iput v3, v2, LQO;->a:I

    iget-object v4, p0, LxM0;->q:Lsr2;

    invoke-static {v4, v3}, Lsr2;->W(Lsr2;I)LRL0;

    move-result-object v3

    iput-object v3, v2, LQO;->e:Ljava/lang/Object;

    :cond_3
    if-eqz v0, :cond_4

    invoke-static {v1}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LpM0;

    iget v1, p2, LoM0;->q:I

    iget v3, v0, LpM0;->l:I

    iget v0, v0, LpM0;->m:I

    add-int/2addr v3, v0

    add-int/2addr v3, v1

    iget p2, p2, LoM0;->m:I

    sub-int/2addr v3, p2

    int-to-float p2, v3

    neg-float v0, p1

    cmpg-float p2, p2, v0

    if-gez p2, :cond_5

    iget-object p2, v2, LQO;->e:Ljava/lang/Object;

    check-cast p2, LRL0;

    if-eqz p2, :cond_5

    invoke-interface {p2}, LRL0;->a()V

    goto :goto_1

    :cond_4
    invoke-static {v1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LpM0;

    iget p2, p2, LoM0;->l:I

    iget v0, v0, LpM0;->l:I

    sub-int/2addr p2, v0

    int-to-float p2, p2

    cmpg-float p2, p2, p1

    if-gez p2, :cond_5

    iget-object p2, v2, LQO;->e:Ljava/lang/Object;

    check-cast p2, LRL0;

    if-eqz p2, :cond_5

    invoke-interface {p2}, LRL0;->a()V

    :cond_5
    :goto_1
    iput p1, v2, LQO;->d:F

    :cond_6
    return-void
.end method

.method public final k(I)V
    .locals 3

    iget-object v0, p0, LxM0;->e:LzK0;

    iget-object v1, v0, LzK0;->b:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    const/4 v2, 0x0

    if-ne v1, p1, :cond_0

    iget-object v1, v0, LzK0;->c:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    iget-object v1, p0, LxM0;->n:LBL0;

    invoke-virtual {v1}, LBL0;->f()V

    iput-object v2, v1, LBL0;->b:Ljava/lang/Object;

    :cond_1
    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, LzK0;->a(II)V

    iput-object v2, v0, LzK0;->e:Ljava/lang/Object;

    iget-object p1, p0, LxM0;->k:Landroidx/compose/ui/node/LayoutNode;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->l()V

    :cond_2
    return-void
.end method
