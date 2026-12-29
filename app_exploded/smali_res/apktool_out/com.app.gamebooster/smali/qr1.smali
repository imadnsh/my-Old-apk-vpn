.class public final Lqr1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LRL0;


# instance fields
.field public final a:I

.field public final b:LjU;

.field public final c:Lkotlin/jvm/functions/Function1;

.field public d:LqE;

.field public e:LW12;

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:Ljava/lang/Object;

.field public j:Z

.field public k:Lpr1;

.field public l:Z

.field public m:J

.field public n:J

.field public o:J

.field public final synthetic p:Lne0;


# direct methods
.method public constructor <init>(Lne0;ILjU;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lqr1;->p:Lne0;

    iput p2, p0, Lqr1;->a:I

    iput-object p3, p0, Lqr1;->b:LjU;

    iput-object p4, p0, Lqr1;->c:Lkotlin/jvm/functions/Function1;

    invoke-static {}, LP11;->a()J

    move-result-wide p1

    iput-wide p1, p0, Lqr1;->o:J

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lqr1;->l:Z

    return-void
.end method

.method public final b()V
    .locals 1

    iget-object v0, p0, Lqr1;->e:LW12;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LW12;->dispose()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lqr1;->e:LW12;

    iput-object v0, p0, Lqr1;->k:Lpr1;

    return-void
.end method

.method public final c(LW22;)Z
    .locals 3

    iget-object v0, p0, Lqr1;->p:Lne0;

    iget-boolean v0, v0, Lne0;->a:Z

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-boolean v0, p0, Lqr1;->l:Z

    if-eqz v0, :cond_1

    const-string v0, "compose:lazy:prefetch:execute:urgent"

    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0, p1}, Lqr1;->d(LW22;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_1
    invoke-virtual {p0, p1}, Lqr1;->d(LW22;)Z

    move-result p1

    :goto_0
    const-string v0, "compose:lazy:prefetch:execute:item"

    const-wide/16 v1, -0x1

    invoke-static {v0, v1, v2}, Lgw2;->d0(Ljava/lang/String;J)V

    return p1
.end method

.method public final cancel()V
    .locals 1

    iget-boolean v0, p0, Lqr1;->g:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lqr1;->g:Z

    invoke-virtual {p0}, Lqr1;->b()V

    :cond_0
    return-void
.end method

.method public final d(LW22;)Z
    .locals 18

    move-object/from16 v1, p0

    iget v0, v1, Lqr1;->a:I

    int-to-long v2, v0

    const-string v4, "compose:lazy:prefetch:execute:item"

    invoke-static {v4, v2, v3}, Lgw2;->d0(Ljava/lang/String;J)V

    iget-object v5, v1, Lqr1;->p:Lne0;

    iget-object v6, v5, Lne0;->b:Ljava/lang/Object;

    check-cast v6, LDL0;

    iget-object v6, v6, LDL0;->b:Lab;

    invoke-virtual {v6}, Lab;->invoke()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LEL0;

    iget-boolean v7, v1, Lqr1;->g:Z

    const/4 v8, 0x0

    if-nez v7, :cond_20

    invoke-interface {v6}, LEL0;->a()I

    move-result v7

    if-ltz v0, :cond_20

    if-ge v0, v7, :cond_20

    invoke-interface {v6, v0}, LEL0;->e(I)Ljava/lang/Object;

    move-result-object v7

    iget-object v9, v1, Lqr1;->i:Ljava/lang/Object;

    if-eqz v9, :cond_0

    invoke-virtual {v7, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_0

    invoke-virtual {v1}, Lqr1;->b()V

    return v8

    :cond_0
    invoke-interface {v6, v0}, LEL0;->c(I)Ljava/lang/Object;

    move-result-object v6

    iget-object v9, v1, Lqr1;->b:LjU;

    iget-object v10, v9, LjU;->d:Ljava/lang/Object;

    check-cast v10, Lel;

    iget-object v11, v9, LjU;->c:Ljava/lang/Object;

    const/4 v12, -0x1

    if-ne v11, v6, :cond_1

    if-eqz v10, :cond_1

    goto :goto_0

    :cond_1
    iget-object v10, v9, LjU;->b:Ljava/lang/Object;

    check-cast v10, LO31;

    invoke-virtual {v10, v6}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    if-nez v11, :cond_2

    new-instance v11, Lel;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    iput v12, v11, Lel;->d:I

    invoke-virtual {v10, v6, v11}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    move-object v10, v11

    check-cast v10, Lel;

    iput-object v6, v9, LjU;->c:Ljava/lang/Object;

    iput-object v10, v9, LjU;->d:Ljava/lang/Object;

    :goto_0
    invoke-virtual {v1}, Lqr1;->e()Z

    invoke-virtual/range {p1 .. p1}, LW22;->a()J

    move-result-wide v13

    iput-wide v13, v1, Lqr1;->m:J

    invoke-static {}, LP11;->a()J

    move-result-wide v8

    iput-wide v8, v1, Lqr1;->o:J

    const-wide/16 v8, 0x0

    iput-wide v8, v1, Lqr1;->n:J

    const-string v15, "compose:lazy:prefetch:available_time_nanos"

    invoke-static {v15, v13, v14}, Lgw2;->d0(Ljava/lang/String;J)V

    invoke-virtual {v1}, Lqr1;->e()Z

    move-result v13

    const/4 v14, 0x1

    move-wide v15, v8

    if-nez v13, :cond_9

    iget-wide v8, v1, Lqr1;->m:J

    iget-wide v11, v10, Lel;->a:J

    invoke-virtual {v1, v8, v9, v11, v12}, Lqr1;->h(JJ)Z

    move-result v8

    if-eqz v8, :cond_8

    const-string v8, "compose:lazy:prefetch:compose"

    invoke-static {v8}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    iget-object v8, v1, Lqr1;->e:LW12;

    if-nez v8, :cond_3

    goto :goto_1

    :cond_3
    const-string v8, "Request was already composed!"

    invoke-static {v8}, Lvw0;->a(Ljava/lang/String;)V

    :goto_1
    iget-object v8, v5, Lne0;->b:Ljava/lang/Object;

    check-cast v8, LDL0;

    invoke-virtual {v8, v0, v7, v6}, LDL0;->a(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;

    move-result-object v0

    iput-object v7, v1, Lqr1;->i:Ljava/lang/Object;

    iget-object v5, v5, Lne0;->c:Ljava/lang/Object;

    check-cast v5, LY12;

    invoke-virtual {v5}, LY12;->a()LHJ0;

    move-result-object v5

    iget-object v6, v5, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v6}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v8

    if-nez v8, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v5}, LHJ0;->h()V

    iget-object v8, v5, LHJ0;->g:LO31;

    invoke-virtual {v8, v7}, LO31;->c(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_7

    iget-object v8, v5, LHJ0;->l:LO31;

    invoke-virtual {v8, v7}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v8, v5, LHJ0;->j:LO31;

    invoke-virtual {v8, v7}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-nez v9, :cond_6

    invoke-virtual {v5, v7}, LHJ0;->m(Ljava/lang/Object;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v9

    if-eqz v9, :cond_5

    invoke-virtual {v6}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v11

    check-cast v11, LC31;

    iget-object v11, v11, LC31;->b:Ljava/lang/Object;

    check-cast v11, LX31;

    invoke-virtual {v11, v9}, LX31;->j(Ljava/lang/Object;)I

    move-result v11

    invoke-virtual {v6}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v6

    check-cast v6, LC31;

    iget-object v6, v6, LC31;->b:Ljava/lang/Object;

    check-cast v6, LX31;

    iget v6, v6, LX31;->c:I

    invoke-virtual {v5, v11, v6}, LHJ0;->j(II)V

    iget v6, v5, LHJ0;->o:I

    add-int/2addr v6, v14

    iput v6, v5, LHJ0;->o:I

    goto :goto_2

    :cond_5
    invoke-virtual {v6}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v9

    check-cast v9, LC31;

    iget-object v9, v9, LC31;->b:Ljava/lang/Object;

    check-cast v9, LX31;

    iget v9, v9, LX31;->c:I

    new-instance v12, Landroidx/compose/ui/node/LayoutNode;

    const/4 v11, 0x2

    invoke-direct {v12, v11}, Landroidx/compose/ui/node/LayoutNode;-><init>(I)V

    iput-boolean v14, v6, Landroidx/compose/ui/node/LayoutNode;->r:Z

    invoke-virtual {v6, v9, v12}, Landroidx/compose/ui/node/LayoutNode;->D(ILandroidx/compose/ui/node/LayoutNode;)V

    const/4 v11, 0x0

    iput-boolean v11, v6, Landroidx/compose/ui/node/LayoutNode;->r:Z

    iget v6, v5, LHJ0;->o:I

    add-int/2addr v6, v14

    iput v6, v5, LHJ0;->o:I

    move-object v9, v12

    :goto_2
    invoke-virtual {v8, v7, v9}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_6
    check-cast v9, Landroidx/compose/ui/node/LayoutNode;

    const/4 v11, 0x0

    invoke-virtual {v5, v9, v7, v11, v0}, LHJ0;->l(Landroidx/compose/ui/node/LayoutNode;Ljava/lang/Object;ZLkotlin/jvm/functions/Function2;)V

    :cond_7
    :goto_3
    invoke-virtual {v5, v7}, LHJ0;->d(Ljava/lang/Object;)LW12;

    move-result-object v0

    iput-object v0, v1, Lqr1;->e:LW12;

    iput-boolean v14, v1, Lqr1;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    invoke-virtual {v1}, Lqr1;->i()V

    iget-wide v5, v1, Lqr1;->n:J

    iget-wide v7, v10, Lel;->a:J

    invoke-static {v5, v6, v7, v8}, Lel;->a(JJ)J

    move-result-wide v5

    iput-wide v5, v10, Lel;->a:J

    goto :goto_4

    :catchall_0
    move-exception v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_8
    :goto_4
    invoke-virtual {v1}, Lqr1;->e()Z

    move-result v0

    if-nez v0, :cond_9

    goto/16 :goto_f

    :cond_9
    iget-boolean v0, v1, Lqr1;->j:Z

    if-nez v0, :cond_a

    iget-wide v5, v1, Lqr1;->m:J

    cmp-long v0, v5, v15

    if-lez v0, :cond_18

    const-string v0, "compose:lazy:prefetch:resolve-nested"

    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_1
    invoke-virtual {v1}, Lqr1;->g()Lpr1;

    move-result-object v0

    iput-object v0, v1, Lqr1;->k:Lpr1;

    iput-boolean v14, v1, Lqr1;->j:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_5

    :catchall_1
    move-exception v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_a
    :goto_5
    iget-object v0, v1, Lqr1;->k:Lpr1;

    if-eqz v0, :cond_16

    iget v5, v10, Lel;->d:I

    iget-boolean v6, v1, Lqr1;->l:Z

    iget-object v7, v0, Lpr1;->b:[Ljava/util/List;

    iget v8, v0, Lpr1;->c:I

    iget-object v9, v0, Lpr1;->a:Ljava/util/List;

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v12

    if-lt v8, v12, :cond_b

    goto/16 :goto_e

    :cond_b
    iget-object v8, v0, Lpr1;->f:Lqr1;

    iget-boolean v8, v8, Lqr1;->g:Z

    if-eqz v8, :cond_c

    const-string v8, "Should not execute nested prefetch on canceled request"

    invoke-static {v8}, Lvw0;->c(Ljava/lang/String;)V

    :cond_c
    const-string v8, "compose:lazy:prefetch:update_nested_prefetch_count"

    invoke-static {v8}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_2
    move-object v8, v9

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v8

    const/4 v12, 0x0

    :goto_6
    if-ge v12, v8, :cond_d

    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v11, v17

    check-cast v11, LSL0;

    iput v5, v11, LSL0;->d:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    add-int/lit8 v12, v12, 0x1

    goto :goto_6

    :catchall_2
    move-exception v0

    goto/16 :goto_d

    :cond_d
    invoke-static {}, Landroid/os/Trace;->endSection()V

    const-string v5, "compose:lazy:prefetch:nested"

    invoke-static {v5}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :goto_7
    :try_start_3
    iget v5, v0, Lpr1;->c:I

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v8

    if-ge v5, v8, :cond_15

    iget v5, v0, Lpr1;->c:I

    aget-object v5, v7, v5

    if-nez v5, :cond_10

    invoke-virtual/range {p1 .. p1}, LW22;->a()J

    move-result-wide v11
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    cmp-long v5, v11, v15

    if-gtz v5, :cond_e

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v14

    :cond_e
    :try_start_4
    iget v5, v0, Lpr1;->c:I

    invoke-interface {v9, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LSL0;

    iget-object v11, v8, LSL0;->a:Lkotlin/jvm/functions/Function1;

    if-nez v11, :cond_f

    sget-object v8, Ls00;->a:Ls00;

    goto :goto_8

    :cond_f
    new-instance v12, LQL0;

    iget v13, v8, LSL0;->d:I

    invoke-direct {v12, v8, v13}, LQL0;-><init>(LSL0;I)V

    invoke-interface {v11, v12}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v11, v12, LQL0;->b:Ljava/util/ArrayList;

    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v12

    iput v12, v8, LSL0;->f:I

    move-object v8, v11

    :goto_8
    aput-object v8, v7, v5

    goto :goto_9

    :catchall_3
    move-exception v0

    goto :goto_c

    :cond_10
    :goto_9
    iget v5, v0, Lpr1;->c:I

    aget-object v5, v7, v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    :goto_a
    iget v8, v0, Lpr1;->d:I

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-ge v8, v11, :cond_14

    iget v8, v0, Lpr1;->d:I

    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lqr1;

    if-eqz v6, :cond_12

    if-eqz v8, :cond_11

    move-object v11, v8

    goto :goto_b

    :cond_11
    const/4 v11, 0x0

    :goto_b
    if-eqz v11, :cond_12

    iput-boolean v14, v11, Lqr1;->l:Z

    :cond_12
    iput-boolean v14, v0, Lpr1;->e:Z

    move-object/from16 v12, p1

    invoke-virtual {v8, v12}, Lqr1;->c(LW22;)Z

    move-result v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    if-eqz v8, :cond_13

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v14

    :cond_13
    :try_start_5
    iget v8, v0, Lpr1;->d:I

    add-int/2addr v8, v14

    iput v8, v0, Lpr1;->d:I

    goto :goto_a

    :cond_14
    move-object/from16 v12, p1

    const/4 v11, 0x0

    iput v11, v0, Lpr1;->d:I

    iget v5, v0, Lpr1;->c:I

    add-int/2addr v5, v14

    iput v5, v0, Lpr1;->c:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto/16 :goto_7

    :cond_15
    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_e

    :goto_c
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :goto_d
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_16
    :goto_e
    iget-object v0, v1, Lqr1;->k:Lpr1;

    if-eqz v0, :cond_17

    iget-boolean v0, v0, Lpr1;->e:Z

    if-ne v0, v14, :cond_17

    invoke-virtual {v1}, Lqr1;->i()V

    invoke-static {v4, v2, v3}, Lgw2;->d0(Ljava/lang/String;J)V

    iget-object v0, v1, Lqr1;->k:Lpr1;

    if-eqz v0, :cond_17

    const/4 v11, 0x0

    iput-boolean v11, v0, Lpr1;->e:Z

    :cond_17
    iget-object v0, v1, Lqr1;->d:LqE;

    iget-boolean v2, v1, Lqr1;->f:Z

    if-nez v2, :cond_19

    if-eqz v0, :cond_19

    iget-wide v2, v1, Lqr1;->m:J

    iget-wide v4, v10, Lel;->c:J

    invoke-virtual {v1, v2, v3, v4, v5}, Lqr1;->h(JJ)Z

    move-result v2

    if-eqz v2, :cond_18

    const-string v2, "compose:lazy:prefetch:measure"

    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_6
    iget-wide v2, v0, LqE;->a:J

    invoke-virtual {v1, v2, v3}, Lqr1;->f(J)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    invoke-static {}, Landroid/os/Trace;->endSection()V

    invoke-virtual {v1}, Lqr1;->i()V

    iget-wide v2, v1, Lqr1;->n:J

    iget-wide v4, v10, Lel;->c:J

    invoke-static {v2, v3, v4, v5}, Lel;->a(JJ)J

    move-result-wide v2

    iput-wide v2, v10, Lel;->c:J

    iget-object v0, v1, Lqr1;->c:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_19

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_10

    :catchall_4
    move-exception v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_18
    :goto_f
    return v14

    :cond_19
    :goto_10
    iget-object v0, v1, Lqr1;->k:Lpr1;

    iget-boolean v2, v1, Lqr1;->f:Z

    if-eqz v2, :cond_1f

    iget-boolean v2, v1, Lqr1;->j:Z

    if-eqz v2, :cond_1f

    if-eqz v0, :cond_1f

    iget-object v0, v0, Lpr1;->a:Ljava/util/List;

    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v3

    const v4, 0x7fffffff

    move v6, v4

    const/4 v5, 0x0

    :goto_11
    if-ge v5, v3, :cond_1a

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LSL0;

    iget v7, v7, LSL0;->e:I

    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    move-result v6

    add-int/lit8 v5, v5, 0x1

    goto :goto_11

    :cond_1a
    if-ne v6, v4, :cond_1b

    const/4 v6, 0x0

    :cond_1b
    iget v3, v10, Lel;->d:I

    const/4 v13, -0x1

    if-ne v3, v13, :cond_1c

    move v3, v6

    goto :goto_12

    :cond_1c
    mul-int/lit8 v3, v3, 0x3

    add-int/2addr v3, v6

    div-int/lit8 v3, v3, 0x4

    :goto_12
    iput v3, v10, Lel;->d:I

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    move v5, v4

    const/4 v3, 0x0

    :goto_13
    if-ge v3, v2, :cond_1d

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LSL0;

    iget v7, v7, LSL0;->f:I

    invoke-static {v5, v7}, Ljava/lang/Math;->min(II)I

    move-result v5

    add-int/lit8 v3, v3, 0x1

    goto :goto_13

    :cond_1d
    if-ne v5, v4, :cond_1e

    const/4 v5, 0x0

    :cond_1e
    if-ge v5, v6, :cond_1f

    move-wide v2, v15

    iput-wide v2, v10, Lel;->c:J

    const/4 v11, 0x0

    return v11

    :cond_1f
    const/4 v11, 0x0

    return v11

    :cond_20
    move v11, v8

    invoke-virtual {v1}, Lqr1;->b()V

    return v11
.end method

.method public final e()Z
    .locals 1

    iget-boolean v0, p0, Lqr1;->h:Z

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public final f(J)V
    .locals 3

    iget-boolean v0, p0, Lqr1;->g:Z

    if-eqz v0, :cond_0

    const-string v0, "Callers should check whether the request is still valid before calling performMeasure()"

    invoke-static {v0}, Lvw0;->a(Ljava/lang/String;)V

    :cond_0
    iget-boolean v0, p0, Lqr1;->f:Z

    if-eqz v0, :cond_1

    const-string v0, "Request was already measured!"

    invoke-static {v0}, Lvw0;->a(Ljava/lang/String;)V

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lqr1;->f:Z

    iget-object v0, p0, Lqr1;->e:LW12;

    if-eqz v0, :cond_3

    invoke-interface {v0}, LW12;->d()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    invoke-interface {v0, v2, p1, p2}, LW12;->c(IJ)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-void

    :cond_3
    const-string p1, "performComposition() must be called before performMeasure()"

    invoke-static {p1}, Lvw0;->b(Ljava/lang/String;)Ljava/lang/Void;

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method

.method public final g()Lpr1;
    .locals 4

    iget-object v0, p0, Lqr1;->e:LW12;

    if-eqz v0, :cond_1

    new-instance v1, LYE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lor1;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, Lor1;-><init>(LYE1;I)V

    invoke-interface {v0, v2}, LW12;->b(Lor1;)V

    iget-object v0, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_0

    new-instance v1, Lpr1;

    invoke-direct {v1, p0, v0}, Lpr1;-><init>(Lqr1;Ljava/util/List;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0

    :cond_1
    const-string v0, "Should precompose before resolving nested prefetch states"

    invoke-static {v0}, Lvw0;->b(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, Lkotlin/KotlinNothingValueException;

    invoke-direct {v0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw v0
.end method

.method public final h(JJ)Z
    .locals 1

    iget-boolean v0, p0, Lqr1;->l:Z

    if-eqz v0, :cond_0

    const-wide/16 p3, 0x0

    :cond_0
    cmp-long p1, p1, p3

    if-lez p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final i()V
    .locals 8

    invoke-static {}, LP11;->a()J

    move-result-wide v0

    iget-wide v2, p0, Lqr1;->o:J

    invoke-static {v0, v1, v2, v3}, LCb2;->c(JJ)J

    move-result-wide v2

    const/4 v4, 0x1

    shr-long v5, v2, v4

    sget-object v7, LZX;->b:LYX;

    long-to-int v2, v2

    and-int/2addr v2, v4

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    const-wide v2, 0x8637bd05af6L

    cmp-long v2, v5, v2

    if-lez v2, :cond_1

    const-wide v5, 0x7fffffffffffffffL

    goto :goto_0

    :cond_1
    const-wide v2, -0x8637bd05af6L

    cmp-long v2, v5, v2

    if-gez v2, :cond_2

    const-wide/high16 v5, -0x8000000000000000L

    goto :goto_0

    :cond_2
    const v2, 0xf4240

    int-to-long v2, v2

    mul-long/2addr v5, v2

    :goto_0
    iput-wide v5, p0, Lqr1;->n:J

    iget-wide v2, p0, Lqr1;->m:J

    sub-long/2addr v2, v5

    iput-wide v2, p0, Lqr1;->m:J

    iput-wide v0, p0, Lqr1;->o:J

    const-string v0, "compose:lazy:prefetch:available_time_nanos"

    invoke-static {v0, v2, v3}, Lgw2;->d0(Ljava/lang/String;J)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "HandleAndRequestImpl { index = "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lqr1;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", constraints = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lqr1;->d:LqE;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", isComposed = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lqr1;->e()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", isMeasured = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lqr1;->f:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", isCanceled = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lqr1;->g:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, " }"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
