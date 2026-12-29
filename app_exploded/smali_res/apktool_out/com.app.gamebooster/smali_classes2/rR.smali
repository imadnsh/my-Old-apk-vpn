.class public final LrR;
.super Lq02;
.source "SourceFile"

# interfaces
.implements Ld02;


# instance fields
.field public final b:Lte0;

.field public final c:LbX1;

.field public d:LqR;


# direct methods
.method public constructor <init>(Lte0;LbX1;)V
    .locals 2

    invoke-direct {p0}, Lq02;-><init>()V

    iput-object p1, p0, LrR;->b:Lte0;

    iput-object p2, p0, LrR;->c:LbX1;

    new-instance p1, LqR;

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object p2

    invoke-virtual {p2}, LOW1;->g()J

    move-result-wide v0

    invoke-direct {p1, v0, v1}, LqR;-><init>(J)V

    iput-object p1, p0, LrR;->d:LqR;

    return-void
.end method


# virtual methods
.method public final b(Lr02;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LqR;

    iput-object p1, p0, LrR;->d:LqR;

    return-void
.end method

.method public final d()Lr02;
    .locals 1

    iget-object v0, p0, LrR;->d:LqR;

    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 4

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v0

    invoke-virtual {v0}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v0

    iget-object v1, p0, LrR;->d:LqR;

    invoke-static {v1, v0}, LVW1;->i(Lr02;LOW1;)Lr02;

    move-result-object v1

    check-cast v1, LqR;

    const/4 v2, 0x1

    iget-object v3, p0, LrR;->b:Lte0;

    invoke-virtual {p0, v1, v0, v2, v3}, LrR;->h(LqR;LOW1;ZLte0;)LqR;

    move-result-object v0

    iget-object v0, v0, LqR;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final h(LqR;LOW1;ZLte0;)LqR;
    .locals 21

    move-object/from16 v3, p0

    move-object/from16 v6, p1

    move-object/from16 v0, p2

    invoke-virtual {v6, v3, v0}, LqR;->c(LrR;LOW1;)Z

    move-result v1

    if-eqz v1, :cond_9

    if-eqz p3, :cond_8

    invoke-static {}, Lje0;->s()LX31;

    move-result-object v1

    iget-object v2, v1, LX31;->a:[Ljava/lang/Object;

    iget v4, v1, LX31;->c:I

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v4, :cond_0

    aget-object v8, v2, v5

    check-cast v8, LeC;

    invoke-virtual {v8}, LeC;->b()V

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    :try_start_0
    iget-object v2, v6, LqR;->e:LA31;

    sget-object v4, LcX1;->a:LpI1;

    invoke-virtual {v4}, LpI1;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LDx0;

    if-nez v5, :cond_1

    new-instance v5, LDx0;

    invoke-direct {v5}, LDx0;-><init>()V

    invoke-virtual {v4, v5}, LpI1;->q(Ljava/lang/Object;)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_6

    :cond_1
    :goto_1
    iget v4, v5, LDx0;->a:I

    iget-object v8, v2, LA31;->b:[Ljava/lang/Object;

    iget-object v9, v2, LA31;->c:[I

    iget-object v2, v2, LA31;->a:[J

    array-length v10, v2

    add-int/lit8 v10, v10, -0x2

    if-ltz v10, :cond_6

    const/4 v11, 0x0

    :goto_2
    aget-wide v12, v2, v11

    not-long v14, v12

    const/16 v16, 0x7

    shl-long v14, v14, v16

    and-long/2addr v14, v12

    const-wide v16, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long v14, v14, v16

    cmp-long v14, v14, v16

    if-eqz v14, :cond_5

    sub-int v14, v11, v10

    not-int v14, v14

    ushr-int/lit8 v14, v14, 0x1f

    const/16 v15, 0x8

    rsub-int/lit8 v14, v14, 0x8

    const/4 v7, 0x0

    :goto_3
    if-ge v7, v14, :cond_4

    const-wide/16 v17, 0xff

    and-long v17, v12, v17

    const-wide/16 v19, 0x80

    cmp-long v17, v17, v19

    if-gez v17, :cond_2

    shl-int/lit8 v17, v11, 0x3

    add-int v17, v17, v7

    aget-object v18, v8, v17

    aget v17, v9, v17

    move/from16 p3, v15

    move-object/from16 v15, v18

    check-cast v15, Lp02;

    add-int v0, v4, v17

    iput v0, v5, LDx0;->a:I

    invoke-virtual/range {p2 .. p2}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-interface {v0, v15}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_2
    move/from16 p3, v15

    :cond_3
    :goto_4
    shr-long v12, v12, p3

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v0, p2

    move/from16 v15, p3

    goto :goto_3

    :cond_4
    move v0, v15

    if-ne v14, v0, :cond_6

    :cond_5
    if-eq v11, v10, :cond_6

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v0, p2

    goto :goto_2

    :cond_6
    iput v4, v5, LDx0;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, v1, LX31;->a:[Ljava/lang/Object;

    iget v1, v1, LX31;->c:I

    const/4 v7, 0x0

    :goto_5
    if-ge v7, v1, :cond_8

    aget-object v2, v0, v7

    check-cast v2, LeC;

    invoke-virtual {v2}, LeC;->a()V

    add-int/lit8 v7, v7, 0x1

    goto :goto_5

    :goto_6
    iget-object v2, v1, LX31;->a:[Ljava/lang/Object;

    iget v1, v1, LX31;->c:I

    const/4 v7, 0x0

    :goto_7
    if-ge v7, v1, :cond_7

    aget-object v4, v2, v7

    check-cast v4, LeC;

    invoke-virtual {v4}, LeC;->a()V

    add-int/lit8 v7, v7, 0x1

    goto :goto_7

    :cond_7
    throw v0

    :cond_8
    return-object v6

    :cond_9
    new-instance v5, LA31;

    invoke-direct {v5}, LA31;-><init>()V

    sget-object v0, LcX1;->a:LpI1;

    invoke-virtual {v0}, LpI1;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LDx0;

    if-nez v1, :cond_a

    new-instance v1, LDx0;

    invoke-direct {v1}, LDx0;-><init>()V

    invoke-virtual {v0, v1}, LpI1;->q(Ljava/lang/Object;)V

    :cond_a
    move-object v4, v1

    iget v1, v4, LDx0;->a:I

    invoke-static {}, Lje0;->s()LX31;

    move-result-object v7

    iget-object v0, v7, LX31;->a:[Ljava/lang/Object;

    iget v2, v7, LX31;->c:I

    const/4 v8, 0x0

    :goto_8
    if-ge v8, v2, :cond_b

    aget-object v9, v0, v8

    check-cast v9, LeC;

    invoke-virtual {v9}, LeC;->b()V

    add-int/lit8 v8, v8, 0x1

    goto :goto_8

    :cond_b
    add-int/lit8 v0, v1, 0x1

    :try_start_1
    iput v0, v4, LDx0;->a:I

    new-instance v0, LpR;

    const/4 v2, 0x0

    invoke-direct/range {v0 .. v5}, LpR;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v2, p4

    invoke-static {v0, v2}, LeM;->f0(LpR;Lte0;)Ljava/lang/Object;

    move-result-object v0

    iput v1, v4, LDx0;->a:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    iget-object v1, v7, LX31;->a:[Ljava/lang/Object;

    iget v2, v7, LX31;->c:I

    const/4 v7, 0x0

    :goto_9
    if-ge v7, v2, :cond_c

    aget-object v4, v1, v7

    check-cast v4, LeC;

    invoke-virtual {v4}, LeC;->a()V

    add-int/lit8 v7, v7, 0x1

    goto :goto_9

    :cond_c
    sget-object v1, LVW1;->c:Ljava/lang/Object;

    monitor-enter v1

    :try_start_2
    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v2

    iget-object v4, v6, LqR;->f:Ljava/lang/Object;

    sget-object v7, LqR;->h:Ljava/lang/Object;

    if-eq v4, v7, :cond_d

    iget-object v7, v3, LrR;->c:LbX1;

    if-eqz v7, :cond_d

    invoke-interface {v7, v0, v4}, LbX1;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    const/4 v7, 0x1

    if-ne v4, v7, :cond_d

    iput-object v5, v6, LqR;->e:LA31;

    invoke-virtual {v6, v3, v2}, LqR;->d(LrR;LOW1;)I

    move-result v0

    iput v0, v6, LqR;->g:I

    move-object v4, v6

    goto :goto_a

    :catchall_1
    move-exception v0

    goto :goto_b

    :cond_d
    iget-object v4, v3, LrR;->d:LqR;

    monitor-enter v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    invoke-static {v4, v3}, LVW1;->m(Lr02;Lp02;)Lr02;

    move-result-object v6

    invoke-virtual {v6, v4}, Lr02;->a(Lr02;)V

    invoke-virtual {v2}, LOW1;->g()J

    move-result-wide v7

    iput-wide v7, v6, Lr02;->a:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    :try_start_4
    monitor-exit v1

    move-object v4, v6

    check-cast v4, LqR;

    iput-object v5, v4, LqR;->e:LA31;

    invoke-virtual {v4, v3, v2}, LqR;->d(LrR;LOW1;)I

    move-result v2

    iput v2, v4, LqR;->g:I

    iput-object v0, v4, LqR;->f:Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_a
    monitor-exit v1

    sget-object v0, LcX1;->a:LpI1;

    invoke-virtual {v0}, LpI1;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDx0;

    if-eqz v0, :cond_e

    iget v0, v0, LDx0;->a:I

    if-nez v0, :cond_e

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v0

    invoke-virtual {v0}, LOW1;->m()V

    monitor-enter v1

    :try_start_5
    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v0

    invoke-virtual {v0}, LOW1;->g()J

    move-result-wide v5

    iput-wide v5, v4, LqR;->c:J

    invoke-virtual {v0}, LOW1;->h()I

    move-result v0

    iput v0, v4, LqR;->d:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    monitor-exit v1

    return-object v4

    :catchall_2
    move-exception v0

    monitor-exit v1

    throw v0

    :cond_e
    return-object v4

    :catchall_3
    move-exception v0

    :try_start_6
    monitor-exit v1

    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :goto_b
    monitor-exit v1

    throw v0

    :catchall_4
    move-exception v0

    iget-object v1, v7, LX31;->a:[Ljava/lang/Object;

    iget v2, v7, LX31;->c:I

    const/4 v7, 0x0

    :goto_c
    if-ge v7, v2, :cond_f

    aget-object v4, v1, v7

    check-cast v4, LeC;

    invoke-virtual {v4}, LeC;->a()V

    add-int/lit8 v7, v7, 0x1

    goto :goto_c

    :cond_f
    throw v0
.end method

.method public final i()LqR;
    .locals 4

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v0

    iget-object v1, p0, LrR;->d:LqR;

    invoke-static {v1, v0}, LVW1;->i(Lr02;LOW1;)Lr02;

    move-result-object v1

    check-cast v1, LqR;

    const/4 v2, 0x0

    iget-object v3, p0, LrR;->b:Lte0;

    invoke-virtual {p0, v1, v0, v2, v3}, LrR;->h(LqR;LOW1;ZLte0;)LqR;

    move-result-object v0

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LrR;->d:LqR;

    invoke-static {v0}, LVW1;->h(Lr02;)Lr02;

    move-result-object v0

    check-cast v0, LqR;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DerivedState(value="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LrR;->d:LqR;

    invoke-static {v1}, LVW1;->h(Lr02;)Lr02;

    move-result-object v1

    check-cast v1, LqR;

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v2

    invoke-virtual {v1, p0, v2}, LqR;->c(LrR;LOW1;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v1, v1, LqR;->f:Ljava/lang/Object;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const-string v1, "<Not calculated>"

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")@"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
