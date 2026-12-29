.class public final LHJ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHB;


# instance fields
.field public final a:Landroidx/compose/ui/node/LayoutNode;

.field public b:LFC;

.field public c:Lb22;

.field public d:I

.field public e:I

.field public final f:LO31;

.field public final g:LO31;

.field public final h:LCJ0;

.field public final i:LzJ0;

.field public final j:LO31;

.field public final k:La22;

.field public final l:LO31;

.field public final m:LX31;

.field public n:I

.field public o:I

.field public final p:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/node/LayoutNode;Lb22;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iput-object p2, p0, LHJ0;->c:Lb22;

    sget-object p1, LXL1;->a:[J

    new-instance p1, LO31;

    invoke-direct {p1}, LO31;-><init>()V

    iput-object p1, p0, LHJ0;->f:LO31;

    new-instance p1, LO31;

    invoke-direct {p1}, LO31;-><init>()V

    iput-object p1, p0, LHJ0;->g:LO31;

    new-instance p1, LCJ0;

    invoke-direct {p1, p0}, LCJ0;-><init>(LHJ0;)V

    iput-object p1, p0, LHJ0;->h:LCJ0;

    new-instance p1, LzJ0;

    invoke-direct {p1, p0}, LzJ0;-><init>(LHJ0;)V

    iput-object p1, p0, LHJ0;->i:LzJ0;

    new-instance p1, LO31;

    invoke-direct {p1}, LO31;-><init>()V

    iput-object p1, p0, LHJ0;->j:LO31;

    new-instance p1, La22;

    invoke-direct {p1}, La22;-><init>()V

    iput-object p1, p0, LHJ0;->k:La22;

    new-instance p1, LO31;

    invoke-direct {p1}, LO31;-><init>()V

    iput-object p1, p0, LHJ0;->l:LO31;

    new-instance p1, LX31;

    const/16 p2, 0x10

    new-array p2, p2, [Ljava/lang/Object;

    invoke-direct {p1, p2}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, LHJ0;->m:LX31;

    const-string p1, "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve \'match parent\' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement."

    iput-object p1, p0, LHJ0;->p:Ljava/lang/String;

    return-void
.end method

.method public static c(LAJ0;)V
    .locals 5

    iget-object v0, p0, LAJ0;->f:LQm1;

    if-eqz v0, :cond_3

    iget-object v1, v0, LQm1;->h:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v2, LSm1;->b:LSm1;

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-object v1, v0, LQm1;->k:LuG1;

    iget-object v2, v1, LuG1;->d:LP31;

    invoke-virtual {v2}, LP31;->h()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    iget-object v2, v1, LuG1;->d:LP31;

    sget-object v4, LYL1;->a:LP31;

    new-instance v4, LP31;

    invoke-direct {v4}, LP31;-><init>()V

    iput-object v4, v1, LuG1;->d:LP31;

    iget-object v4, v1, LuG1;->c:LX31;

    invoke-virtual {v4}, LX31;->h()V

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    invoke-virtual {v1}, LuG1;->b()V

    iget-object v0, v0, LQm1;->a:LLC;

    iput-object v3, v0, LLC;->q:LQm1;

    if-eqz v2, :cond_1

    iget-object v1, v0, LLC;->u:LuG1;

    iput-object v2, v1, LuG1;->k:LP31;

    const/4 v1, 0x2

    iput v1, v0, LLC;->w:I

    :cond_1
    iput-object v3, p0, LAJ0;->f:LQm1;

    iget-object v0, p0, LAJ0;->c:LLC;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, LLC;->dispose()V

    :cond_2
    iput-object v3, p0, LAJ0;->c:LLC;

    :cond_3
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LHJ0;->i(Z)V

    return-void
.end method

.method public final b(LAJ0;Z)V
    .locals 7

    iget-object v0, p1, LAJ0;->f:LQm1;

    if-eqz v0, :cond_2

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v3

    goto :goto_0

    :cond_0
    move-object v3, v2

    :goto_0
    invoke-static {v1}, LeM;->c0(LOW1;)LOW1;

    move-result-object v4

    :try_start_0
    iget-object v5, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v6, 0x1

    iput-boolean v6, v5, Landroidx/compose/ui/node/LayoutNode;->r:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz p2, :cond_1

    :goto_1
    :try_start_1
    invoke-virtual {v0}, LQm1;->c()Z

    move-result p2

    if-nez p2, :cond_1

    new-instance p2, LHT;

    const/16 v6, 0x1b

    invoke-direct {p2, v6}, LHT;-><init>(I)V

    invoke-virtual {v0, p2}, LQm1;->e(LHT;)Z

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    invoke-virtual {v0}, LQm1;->a()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iput-object v2, p1, LAJ0;->f:LQm1;

    const/4 p1, 0x0

    iput-boolean p1, v5, Landroidx/compose/ui/node/LayoutNode;->r:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-static {v1, v4, v3}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    return-void

    :catchall_1
    move-exception p1

    goto :goto_3

    :goto_2
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_3
    invoke-static {v1, v4, v3}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p1

    :cond_2
    return-void
.end method

.method public final d(Ljava/lang/Object;)LW12;
    .locals 1

    iget-object v0, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance p1, LFJ0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    return-object p1

    :cond_0
    new-instance v0, LGJ0;

    invoke-direct {v0, p0, p1}, LGJ0;-><init>(LHJ0;Ljava/lang/Object;)V

    return-object v0
.end method

.method public final e()V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LHJ0;->i(Z)V

    return-void
.end method

.method public final f()V
    .locals 17

    move-object/from16 v0, p0

    const/4 v1, 0x1

    iget-object v2, v0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iput-boolean v1, v2, Landroidx/compose/ui/node/LayoutNode;->r:Z

    iget-object v1, v0, LHJ0;->f:LO31;

    iget-object v3, v1, LO31;->c:[Ljava/lang/Object;

    iget-object v4, v1, LO31;->a:[J

    array-length v5, v4

    add-int/lit8 v5, v5, -0x2

    const/4 v6, 0x0

    if-ltz v5, :cond_3

    move v7, v6

    :goto_0
    aget-wide v8, v4, v7

    not-long v10, v8

    const/4 v12, 0x7

    shl-long/2addr v10, v12

    and-long/2addr v10, v8

    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v10, v12

    cmp-long v10, v10, v12

    if-eqz v10, :cond_2

    sub-int v10, v7, v5

    not-int v10, v10

    ushr-int/lit8 v10, v10, 0x1f

    const/16 v11, 0x8

    rsub-int/lit8 v10, v10, 0x8

    move v12, v6

    :goto_1
    if-ge v12, v10, :cond_1

    const-wide/16 v13, 0xff

    and-long/2addr v13, v8

    const-wide/16 v15, 0x80

    cmp-long v13, v13, v15

    if-gez v13, :cond_0

    shl-int/lit8 v13, v7, 0x3

    add-int/2addr v13, v12

    aget-object v13, v3, v13

    check-cast v13, LAJ0;

    iget-object v13, v13, LAJ0;->c:LLC;

    if-eqz v13, :cond_0

    invoke-virtual {v13}, LLC;->dispose()V

    :cond_0
    shr-long/2addr v8, v11

    add-int/lit8 v12, v12, 0x1

    goto :goto_1

    :cond_1
    if-ne v10, v11, :cond_3

    :cond_2
    if-eq v7, v5, :cond_3

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->S()V

    iput-boolean v6, v2, Landroidx/compose/ui/node/LayoutNode;->r:Z

    invoke-virtual {v1}, LO31;->a()V

    iget-object v1, v0, LHJ0;->g:LO31;

    invoke-virtual {v1}, LO31;->a()V

    iput v6, v0, LHJ0;->o:I

    iput v6, v0, LHJ0;->n:I

    iget-object v1, v0, LHJ0;->j:LO31;

    invoke-virtual {v1}, LO31;->a()V

    invoke-virtual {v0}, LHJ0;->h()V

    return-void
.end method

.method public final g(I)V
    .locals 13

    const/4 v0, 0x0

    iput v0, p0, LHJ0;->n:I

    iget-object v1, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LC31;

    iget-object v3, v2, LC31;->b:Ljava/lang/Object;

    check-cast v3, LX31;

    iget v3, v3, LX31;->c:I

    iget v4, p0, LHJ0;->o:I

    sub-int/2addr v3, v4

    const/4 v4, 0x1

    sub-int/2addr v3, v4

    if-gt p1, v3, :cond_7

    iget-object v5, p0, LHJ0;->k:La22;

    invoke-virtual {v5}, La22;->clear()V

    if-gt p1, v3, :cond_0

    move v5, p1

    :goto_0
    invoke-virtual {v2, v5}, LC31;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/compose/ui/node/LayoutNode;

    iget-object v7, p0, LHJ0;->f:LO31;

    invoke-virtual {v7, v6}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v6, LAJ0;

    iget-object v6, v6, LAJ0;->a:Ljava/lang/Object;

    iget-object v7, p0, LHJ0;->k:La22;

    iget-object v7, v7, La22;->b:Ljava/lang/Object;

    check-cast v7, LF31;

    invoke-virtual {v7, v6}, LF31;->a(Ljava/lang/Object;)Z

    if-eq v5, v3, :cond_0

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    iget-object v2, p0, LHJ0;->c:Lb22;

    iget-object v5, p0, LHJ0;->k:La22;

    invoke-interface {v2, v5}, Lb22;->f(La22;)V

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v2}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v5

    goto :goto_1

    :cond_1
    const/4 v5, 0x0

    :goto_1
    invoke-static {v2}, LeM;->c0(LOW1;)LOW1;

    move-result-object v6

    move v7, v0

    :goto_2
    if-lt v3, p1, :cond_6

    :try_start_0
    move-object v8, v1

    check-cast v8, LC31;

    invoke-virtual {v8, v3}, LC31;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/compose/ui/node/LayoutNode;

    iget-object v9, p0, LHJ0;->f:LO31;

    invoke-virtual {v9, v8}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v9, LAJ0;

    iget-object v10, v9, LAJ0;->a:Ljava/lang/Object;

    iget-object v11, p0, LHJ0;->k:La22;

    iget-object v11, v11, La22;->b:Ljava/lang/Object;

    check-cast v11, LF31;

    invoke-virtual {v11, v10}, LF31;->c(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_3

    iget v11, p0, LHJ0;->n:I

    add-int/2addr v11, v4

    iput v11, p0, LHJ0;->n:I

    iget-object v11, v9, LAJ0;->g:LOl1;

    invoke-virtual {v11}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    if-eqz v11, :cond_5

    iget-object v8, v8, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v11, v8, LyJ0;->p:LmX0;

    sget-object v12, LtJ0;->c:LtJ0;

    iput-object v12, v11, LmX0;->l:LtJ0;

    iget-object v8, v8, LyJ0;->q:LeU0;

    if-eqz v8, :cond_2

    iput-object v12, v8, LeU0;->j:LtJ0;

    :cond_2
    invoke-virtual {p0, v9, v0}, LHJ0;->k(LAJ0;Z)V

    iget-boolean v8, v9, LAJ0;->h:Z

    if-eqz v8, :cond_5

    move v7, v4

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_3
    iget-object v11, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iput-boolean v4, v11, Landroidx/compose/ui/node/LayoutNode;->r:Z

    iget-object v12, p0, LHJ0;->f:LO31;

    invoke-virtual {v12, v8}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v8, v9, LAJ0;->c:LLC;

    if-eqz v8, :cond_4

    invoke-virtual {v8}, LLC;->dispose()V

    :cond_4
    iget-object v8, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v8, v3, v4}, Landroidx/compose/ui/node/LayoutNode;->T(II)V

    iput-boolean v0, v11, Landroidx/compose/ui/node/LayoutNode;->r:Z

    :cond_5
    :goto_3
    iget-object v8, p0, LHJ0;->g:LO31;

    invoke-virtual {v8, v10}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v3, v3, -0x1

    goto :goto_2

    :goto_4
    invoke-static {v2, v6, v5}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p1

    :cond_6
    invoke-static {v2, v6, v5}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    goto :goto_5

    :cond_7
    move v7, v0

    :goto_5
    if-eqz v7, :cond_9

    sget-object p1, LVW1;->c:Ljava/lang/Object;

    monitor-enter p1

    :try_start_1
    sget-object v1, LVW1;->j:LJh0;

    iget-object v1, v1, LT31;->h:LP31;

    if-eqz v1, :cond_8

    invoke-virtual {v1}, LP31;->h()Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v1, v4, :cond_8

    move v0, v4

    :cond_8
    monitor-exit p1

    if-eqz v0, :cond_9

    invoke-static {}, LVW1;->a()V

    goto :goto_6

    :catchall_1
    move-exception v0

    monitor-exit p1

    throw v0

    :cond_9
    :goto_6
    invoke-virtual {p0}, LHJ0;->h()V

    return-void
.end method

.method public final h()V
    .locals 4

    iget-object v0, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v0

    check-cast v0, LC31;

    iget-object v0, v0, LC31;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    iget v0, v0, LX31;->c:I

    iget-object v1, p0, LHJ0;->f:LO31;

    iget v2, v1, LO31;->e:I

    if-ne v2, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Inconsistency between the count of nodes tracked by the state ("

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, v1, LO31;->e:I

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ") and the children count on the SubcomposeLayout ("

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "). Are you trying to use the state of the disposed SubcomposeLayout?"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lsw0;->a(Ljava/lang/String;)V

    :goto_0
    iget v1, p0, LHJ0;->n:I

    sub-int v1, v0, v1

    iget v2, p0, LHJ0;->o:I

    sub-int/2addr v1, v2

    if-ltz v1, :cond_1

    goto :goto_1

    :cond_1
    const-string v1, "Incorrect state. Total children "

    const-string v2, ". Reusable children "

    invoke-static {v0, v1, v2}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, LHJ0;->n:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ". Precomposed children "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LHJ0;->o:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsw0;->a(Ljava/lang/String;)V

    :goto_1
    iget-object v0, p0, LHJ0;->j:LO31;

    iget v1, v0, LO31;->e:I

    iget v2, p0, LHJ0;->o:I

    if-ne v1, v2, :cond_2

    return-void

    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Incorrect state. Precomposed children "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, LHJ0;->o:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ". Map size "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, v0, LO31;->e:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsw0;->a(Ljava/lang/String;)V

    return-void
.end method

.method public final i(Z)V
    .locals 10

    const/4 v0, 0x0

    iput v0, p0, LHJ0;->o:I

    iget-object v1, p0, LHJ0;->j:LO31;

    invoke-virtual {v1}, LO31;->a()V

    iget-object v1, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LC31;

    iget-object v2, v2, LC31;->b:Ljava/lang/Object;

    check-cast v2, LX31;

    iget v2, v2, LX31;->c:I

    iget v3, p0, LHJ0;->n:I

    if-eq v3, v2, :cond_4

    iput v2, p0, LHJ0;->n:I

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v3}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v4

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    invoke-static {v3}, LeM;->c0(LOW1;)LOW1;

    move-result-object v5

    :goto_1
    if-ge v0, v2, :cond_3

    :try_start_0
    move-object v6, v1

    check-cast v6, LC31;

    invoke-virtual {v6, v0}, LC31;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/compose/ui/node/LayoutNode;

    iget-object v7, p0, LHJ0;->f:LO31;

    invoke-virtual {v7, v6}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LAJ0;

    if-eqz v7, :cond_2

    iget-object v8, v7, LAJ0;->g:LOl1;

    invoke-virtual {v8}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-eqz v8, :cond_2

    iget-object v6, v6, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v8, v6, LyJ0;->p:LmX0;

    sget-object v9, LtJ0;->c:LtJ0;

    iput-object v9, v8, LmX0;->l:LtJ0;

    iget-object v6, v6, LyJ0;->q:LeU0;

    if-eqz v6, :cond_1

    iput-object v9, v6, LeU0;->j:LtJ0;

    :cond_1
    invoke-virtual {p0, v7, p1}, LHJ0;->k(LAJ0;Z)V

    sget-object v6, Lbv2;->i:LTk1;

    iput-object v6, v7, LAJ0;->a:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :goto_3
    invoke-static {v3, v5, v4}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p1

    :cond_3
    invoke-static {v3, v5, v4}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    iget-object p1, p0, LHJ0;->g:LO31;

    invoke-virtual {p1}, LO31;->a()V

    :cond_4
    invoke-virtual {p0}, LHJ0;->h()V

    return-void
.end method

.method public final j(II)V
    .locals 2

    iget-object v0, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    const/4 v1, 0x1

    iput-boolean v1, v0, Landroidx/compose/ui/node/LayoutNode;->r:Z

    invoke-virtual {v0, p1, p2, v1}, Landroidx/compose/ui/node/LayoutNode;->N(III)V

    const/4 p1, 0x0

    iput-boolean p1, v0, Landroidx/compose/ui/node/LayoutNode;->r:Z

    return-void
.end method

.method public final k(LAJ0;Z)V
    .locals 2

    if-nez p2, :cond_0

    iget-boolean v0, p1, LAJ0;->h:Z

    if-eqz v0, :cond_0

    iget-object v0, p1, LAJ0;->g:LOl1;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p1, LAJ0;->g:LOl1;

    :goto_0
    iget-object v0, p1, LAJ0;->f:LQm1;

    if-eqz v0, :cond_1

    invoke-static {p1}, LHJ0;->c(LAJ0;)V

    return-void

    :cond_1
    if-eqz p2, :cond_2

    iget-object p1, p1, LAJ0;->c:LLC;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, LLC;->l()V

    return-void

    :cond_2
    iget-object p2, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {p2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object p2

    invoke-interface {p2}, LJj1;->getOutOfFrameExecutor()LOg1;

    move-result-object p2

    if-eqz p2, :cond_4

    new-instance v0, Lma;

    const/16 v1, 0x11

    invoke-direct {v0, p1, v1}, Lma;-><init>(Ljava/lang/Object;I)V

    check-cast p2, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object p1, p2, Landroidx/compose/ui/platform/AndroidComposeView;->h:LRh;

    invoke-virtual {p1}, LRh;->isEmpty()Z

    move-result v1

    invoke-virtual {p1, v0}, LRh;->addLast(Ljava/lang/Object;)V

    if-eqz v1, :cond_5

    invoke-virtual {p2}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-object p2, p2, Landroidx/compose/ui/platform/AndroidComposeView;->i:Lj8;

    invoke-virtual {p1, p2}, Landroid/os/Handler;->postAtFrontOfQueue(Ljava/lang/Runnable;)Z

    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "schedule is called when outOfFrameExecutor is not available (view is detached)"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    iget-boolean p2, p1, LAJ0;->h:Z

    if-nez p2, :cond_5

    iget-object p1, p1, LAJ0;->c:LLC;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, LLC;->l()V

    :cond_5
    return-void
.end method

.method public final l(Landroidx/compose/ui/node/LayoutNode;Ljava/lang/Object;ZLkotlin/jvm/functions/Function2;)V
    .locals 9

    iget-object v0, p0, LHJ0;->f:LO31;

    invoke-virtual {v0, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    new-instance v1, LAJ0;

    sget-object v3, LCB;->a:LwB;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object p2, v1, LAJ0;->a:Ljava/lang/Object;

    iput-object v3, v1, LAJ0;->b:Lkotlin/jvm/functions/Function2;

    iput-object v2, v1, LAJ0;->c:LLC;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p2}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p2

    iput-object p2, v1, LAJ0;->g:LOl1;

    invoke-virtual {v0, p1, v1}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    check-cast v1, LAJ0;

    iget-object p2, v1, LAJ0;->b:Lkotlin/jvm/functions/Function2;

    const/4 v0, 0x0

    const/4 v3, 0x1

    if-eq p2, p4, :cond_1

    move p2, v3

    goto :goto_0

    :cond_1
    move p2, v0

    :goto_0
    iget-object v4, v1, LAJ0;->f:LQm1;

    if-eqz v4, :cond_4

    if-eqz p2, :cond_2

    invoke-static {v1}, LHJ0;->c(LAJ0;)V

    goto :goto_1

    :cond_2
    if-eqz p3, :cond_3

    goto :goto_4

    :cond_3
    invoke-virtual {p0, v1, v3}, LHJ0;->b(LAJ0;Z)V

    :cond_4
    :goto_1
    iget-object v4, v1, LAJ0;->c:LLC;

    if-eqz v4, :cond_6

    iget-object v5, v4, LLC;->d:Ljava/lang/Object;

    monitor-enter v5

    :try_start_0
    iget-object v4, v4, LLC;->n:LO31;

    iget v4, v4, LO31;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lez v4, :cond_5

    move v4, v3

    goto :goto_2

    :cond_5
    move v4, v0

    :goto_2
    monitor-exit v5

    goto :goto_3

    :catchall_0
    move-exception p1

    monitor-exit v5

    throw p1

    :cond_6
    move v4, v3

    :goto_3
    if-nez p2, :cond_8

    if-nez v4, :cond_8

    iget-boolean p2, v1, LAJ0;->d:Z

    if-eqz p2, :cond_7

    goto :goto_5

    :cond_7
    :goto_4
    return-void

    :cond_8
    :goto_5
    iput-object p4, v1, LAJ0;->b:Lkotlin/jvm/functions/Function2;

    iget-object p2, v1, LAJ0;->f:LQm1;

    if-nez p2, :cond_9

    goto :goto_6

    :cond_9
    const-string p2, "new subcompose call while paused composition is still active"

    invoke-static {p2}, Lsw0;->a(Ljava/lang/String;)V

    :goto_6
    invoke-static {}, LeM;->J()LOW1;

    move-result-object p2

    if-eqz p2, :cond_a

    invoke-virtual {p2}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v2

    :cond_a
    invoke-static {p2}, LeM;->c0(LOW1;)LOW1;

    move-result-object p4

    :try_start_1
    iget-object v4, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iput-boolean v3, v4, Landroidx/compose/ui/node/LayoutNode;->r:Z

    iget-object v5, v1, LAJ0;->c:LLC;

    iget-object v6, p0, LHJ0;->b:LFC;

    if-eqz v6, :cond_13

    if-eqz v5, :cond_c

    iget v7, v5, LLC;->w:I

    const/4 v8, 0x3

    if-ne v7, v8, :cond_b

    move v7, v3

    goto :goto_7

    :cond_b
    move v7, v0

    :goto_7
    if-eqz v7, :cond_e

    goto :goto_8

    :catchall_1
    move-exception p1

    goto/16 :goto_d

    :cond_c
    :goto_8
    if-eqz p3, :cond_d

    sget-object v5, LLv2;->a:Landroid/view/ViewGroup$LayoutParams;

    new-instance v5, Lwi2;

    invoke-direct {v5, p1}, LG;-><init>(Ljava/lang/Object;)V

    new-instance p1, LLC;

    invoke-direct {p1, v6, v5}, LLC;-><init>(LFC;LG;)V

    :goto_9
    move-object v5, p1

    goto :goto_a

    :cond_d
    sget-object v5, LLv2;->a:Landroid/view/ViewGroup$LayoutParams;

    new-instance v5, Lwi2;

    invoke-direct {v5, p1}, LG;-><init>(Ljava/lang/Object;)V

    new-instance p1, LLC;

    invoke-direct {p1, v6, v5}, LLC;-><init>(LFC;LG;)V

    goto :goto_9

    :cond_e
    :goto_a
    iput-object v5, v1, LAJ0;->c:LLC;

    iget-object p1, v1, LAJ0;->b:Lkotlin/jvm/functions/Function2;

    iget-object v6, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v6}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v6

    invoke-interface {v6}, LJj1;->getOutOfFrameExecutor()LOg1;

    move-result-object v6

    if-eqz v6, :cond_f

    iput-boolean v0, v1, LAJ0;->h:Z

    goto :goto_b

    :cond_f
    iput-boolean v3, v1, LAJ0;->h:Z

    new-instance v6, Lb7;

    const/4 v7, 0x7

    invoke-direct {v6, v7, v1, p1}, Lb7;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, LwB;

    const v7, 0x5ad8c84e

    invoke-direct {p1, v6, v3, v7}, LwB;-><init>(Ljava/lang/Object;ZI)V

    :goto_b
    if-eqz p3, :cond_11

    iget-boolean p3, v1, LAJ0;->e:Z

    if-eqz p3, :cond_10

    invoke-virtual {v5}, LLC;->i()Z

    invoke-virtual {v5}, LLC;->p()V

    invoke-virtual {v5, v3, p1}, LLC;->k(ZLkotlin/jvm/functions/Function2;)LQm1;

    move-result-object p1

    iput-object p1, v1, LAJ0;->f:LQm1;

    goto :goto_c

    :cond_10
    invoke-virtual {v5}, LLC;->i()Z

    move-result p3

    invoke-virtual {v5, p3, p1}, LLC;->k(ZLkotlin/jvm/functions/Function2;)LQm1;

    move-result-object p1

    iput-object p1, v1, LAJ0;->f:LQm1;

    goto :goto_c

    :cond_11
    iget-boolean p3, v1, LAJ0;->e:Z

    if-eqz p3, :cond_12

    invoke-virtual {v5}, LLC;->i()Z

    invoke-virtual {v5}, LLC;->p()V

    iget-object p3, v5, LLC;->v:LfC;

    iput v0, p3, LfC;->z:I

    iput-boolean v3, p3, LfC;->y:Z

    iput-object p1, v5, LLC;->x:Lkotlin/jvm/functions/Function2;

    iget-object v3, v5, LLC;->a:LFC;

    invoke-virtual {v3, v5, p1}, LFC;->a(LLC;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {p3}, LfC;->s()V

    goto :goto_c

    :cond_12
    invoke-virtual {v5, p1}, LLC;->A(Lkotlin/jvm/functions/Function2;)V

    :goto_c
    iput-boolean v0, v1, LAJ0;->e:Z

    iput-boolean v0, v4, Landroidx/compose/ui/node/LayoutNode;->r:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-static {p2, p4, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    iput-boolean v0, v1, LAJ0;->d:Z

    return-void

    :cond_13
    :try_start_2
    const-string p1, "parent composition reference not set"

    invoke-static {p1}, Lsw0;->c(Ljava/lang/String;)Ljava/lang/Void;

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_d
    invoke-static {p2, p4, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p1
.end method

.method public final m(Ljava/lang/Object;)Landroidx/compose/ui/node/LayoutNode;
    .locals 10

    iget v0, p0, LHJ0;->n:I

    if-nez v0, :cond_0

    goto/16 :goto_5

    :cond_0
    iget-object v0, p0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v0

    check-cast v0, LC31;

    iget-object v1, v0, LC31;->b:Ljava/lang/Object;

    check-cast v1, LX31;

    iget v1, v1, LX31;->c:I

    iget v2, p0, LHJ0;->o:I

    sub-int/2addr v1, v2

    iget v2, p0, LHJ0;->n:I

    sub-int v2, v1, v2

    const/4 v3, 0x1

    sub-int/2addr v1, v3

    move v4, v1

    :goto_0
    iget-object v5, p0, LHJ0;->f:LO31;

    const/4 v6, -0x1

    if-lt v4, v2, :cond_2

    invoke-virtual {v0, v4}, LC31;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v5, v7}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v7, LAJ0;

    iget-object v7, v7, LAJ0;->a:Ljava/lang/Object;

    invoke-static {v7, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    move v7, v4

    goto :goto_1

    :cond_1
    add-int/lit8 v4, v4, -0x1

    goto :goto_0

    :cond_2
    move v7, v6

    :goto_1
    if-ne v7, v6, :cond_6

    :goto_2
    if-lt v1, v2, :cond_5

    invoke-virtual {v0, v1}, LC31;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v5, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v4, LAJ0;

    iget-object v8, v4, LAJ0;->a:Ljava/lang/Object;

    sget-object v9, Lbv2;->i:LTk1;

    if-eq v8, v9, :cond_4

    iget-object v9, p0, LHJ0;->c:Lb22;

    invoke-interface {v9, p1, v8}, Lb22;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_3

    goto :goto_3

    :cond_3
    add-int/lit8 v1, v1, -0x1

    goto :goto_2

    :cond_4
    :goto_3
    iput-object p1, v4, LAJ0;->a:Ljava/lang/Object;

    move v4, v1

    move v7, v4

    goto :goto_4

    :cond_5
    move v4, v1

    :cond_6
    :goto_4
    if-ne v7, v6, :cond_7

    :goto_5
    const/4 p1, 0x0

    return-object p1

    :cond_7
    if-eq v4, v2, :cond_8

    invoke-virtual {p0, v4, v2}, LHJ0;->j(II)V

    :cond_8
    iget p1, p0, LHJ0;->n:I

    add-int/2addr p1, v6

    iput p1, p0, LHJ0;->n:I

    invoke-virtual {v0, v2}, LC31;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v5, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v0, LAJ0;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v1

    iput-object v1, v0, LAJ0;->g:LOl1;

    iput-boolean v3, v0, LAJ0;->e:Z

    iput-boolean v3, v0, LAJ0;->d:Z

    return-object p1
.end method
