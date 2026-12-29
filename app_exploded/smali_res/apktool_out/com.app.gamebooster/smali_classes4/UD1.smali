.class public final LUD1;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public f:Ljava/util/List;

.field public g:Ljava/util/List;

.field public h:Ljava/util/List;

.field public i:LP31;

.field public j:LP31;

.field public k:LP31;

.field public l:Ljava/util/Set;

.field public m:LP31;

.field public n:I

.field public synthetic o:LN11;

.field public final synthetic p:LVD1;


# direct methods
.method public constructor <init>(LVD1;LyF;)V
    .locals 0

    iput-object p1, p0, LUD1;->p:LVD1;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method

.method public static final d(LVD1;Ljava/util/List;Ljava/util/List;Ljava/util/List;LP31;LP31;LP31;LP31;)V
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p3

    move-object/from16 v2, p4

    move-object/from16 v3, p5

    move-object/from16 v4, p7

    iget-object v5, v0, LVD1;->d:Ljava/lang/Object;

    monitor-enter v5

    :try_start_0
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->clear()V

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->clear()V

    move-object v6, v1

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v8, 0x0

    :goto_0
    if-ge v8, v6, :cond_0

    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LLC;

    invoke-virtual {v9}, LLC;->a()V

    invoke-virtual {v0, v9}, LVD1;->L(LLC;)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_0
    invoke-interface {v1}, Ljava/util/List;->clear()V

    iget-object v1, v2, LP31;->b:[Ljava/lang/Object;

    iget-object v6, v2, LP31;->a:[J

    array-length v8, v6

    add-int/lit8 v8, v8, -0x2

    const/16 v7, 0x8

    const-wide/16 p2, 0x80

    if-ltz v8, :cond_4

    const/4 v9, 0x0

    const-wide/16 v16, 0xff

    :goto_1
    aget-wide v11, v6, v9

    const/4 v10, 0x7

    const-wide v18, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    not-long v13, v11

    shl-long/2addr v13, v10

    and-long/2addr v13, v11

    and-long v13, v13, v18

    cmp-long v13, v13, v18

    if-eqz v13, :cond_3

    sub-int v13, v9, v8

    not-int v13, v13

    ushr-int/lit8 v13, v13, 0x1f

    rsub-int/lit8 v13, v13, 0x8

    const/4 v14, 0x0

    :goto_2
    if-ge v14, v13, :cond_2

    and-long v20, v11, v16

    cmp-long v15, v20, p2

    if-gez v15, :cond_1

    shl-int/lit8 v15, v9, 0x3

    add-int/2addr v15, v14

    aget-object v15, v1, v15

    check-cast v15, LLC;

    invoke-virtual {v15}, LLC;->a()V

    invoke-virtual {v0, v15}, LVD1;->L(LLC;)V

    :cond_1
    shr-long/2addr v11, v7

    add-int/lit8 v14, v14, 0x1

    goto :goto_2

    :cond_2
    if-ne v13, v7, :cond_5

    :cond_3
    if-eq v9, v8, :cond_5

    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_4
    const/4 v10, 0x7

    const-wide/16 v16, 0xff

    const-wide v18, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    :cond_5
    invoke-virtual {v2}, LP31;->b()V

    iget-object v1, v3, LP31;->b:[Ljava/lang/Object;

    iget-object v2, v3, LP31;->a:[J

    array-length v6, v2

    add-int/lit8 v6, v6, -0x2

    if-ltz v6, :cond_9

    const/4 v8, 0x0

    :goto_3
    aget-wide v11, v2, v8

    not-long v13, v11

    shl-long/2addr v13, v10

    and-long/2addr v13, v11

    and-long v13, v13, v18

    cmp-long v9, v13, v18

    if-eqz v9, :cond_8

    sub-int v9, v8, v6

    not-int v9, v9

    ushr-int/lit8 v9, v9, 0x1f

    rsub-int/lit8 v9, v9, 0x8

    const/4 v13, 0x0

    :goto_4
    if-ge v13, v9, :cond_7

    and-long v14, v11, v16

    cmp-long v14, v14, p2

    if-gez v14, :cond_6

    shl-int/lit8 v14, v8, 0x3

    add-int/2addr v14, v13

    aget-object v14, v1, v14

    check-cast v14, LLC;

    invoke-virtual {v14}, LLC;->g()V

    :cond_6
    shr-long/2addr v11, v7

    add-int/lit8 v13, v13, 0x1

    goto :goto_4

    :cond_7
    if-ne v9, v7, :cond_9

    :cond_8
    if-eq v8, v6, :cond_9

    add-int/lit8 v8, v8, 0x1

    goto :goto_3

    :cond_9
    invoke-virtual {v3}, LP31;->b()V

    invoke-virtual/range {p6 .. p6}, LP31;->b()V

    iget-object v1, v4, LP31;->b:[Ljava/lang/Object;

    iget-object v2, v4, LP31;->a:[J

    array-length v3, v2

    add-int/lit8 v3, v3, -0x2

    if-ltz v3, :cond_d

    const/4 v6, 0x0

    :goto_5
    aget-wide v8, v2, v6

    not-long v11, v8

    shl-long/2addr v11, v10

    and-long/2addr v11, v8

    and-long v11, v11, v18

    cmp-long v11, v11, v18

    if-eqz v11, :cond_c

    sub-int v11, v6, v3

    not-int v11, v11

    ushr-int/lit8 v11, v11, 0x1f

    rsub-int/lit8 v11, v11, 0x8

    const/4 v12, 0x0

    :goto_6
    if-ge v12, v11, :cond_b

    and-long v13, v8, v16

    cmp-long v13, v13, p2

    if-gez v13, :cond_a

    shl-int/lit8 v13, v6, 0x3

    add-int/2addr v13, v12

    aget-object v13, v1, v13

    check-cast v13, LLC;

    invoke-virtual {v13}, LLC;->a()V

    invoke-virtual {v0, v13}, LVD1;->L(LLC;)V

    :cond_a
    shr-long/2addr v8, v7

    add-int/lit8 v12, v12, 0x1

    goto :goto_6

    :cond_b
    if-ne v11, v7, :cond_d

    :cond_c
    if-eq v6, v3, :cond_d

    add-int/lit8 v6, v6, 0x1

    goto :goto_5

    :cond_d
    invoke-virtual {v4}, LP31;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v5

    return-void

    :goto_7
    monitor-exit v5

    throw v0
.end method

.method public static final g(Ljava/util/List;LVD1;)V
    .locals 6

    invoke-interface {p0}, Ljava/util/List;->clear()V

    iget-object v0, p1, LVD1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p1, LVD1;->l:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lu21;

    move-object v5, p0

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    iget-object p0, p1, LVD1;->l:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p0
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LSG;

    check-cast p2, LN11;

    check-cast p3, LyF;

    new-instance p1, LUD1;

    iget-object v0, p0, LUD1;->p:LVD1;

    invoke-direct {p1, v0, p3}, LUD1;-><init>(LVD1;LyF;)V

    iput-object p2, p1, LUD1;->o:LN11;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LUD1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v1, p0

    sget-object v0, LTG;->a:LTG;

    iget v2, v1, LUD1;->n:I

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v5, :cond_1

    if-ne v2, v4, :cond_0

    iget-object v2, v1, LUD1;->m:LP31;

    iget-object v6, v1, LUD1;->l:Ljava/util/Set;

    check-cast v6, Ljava/util/Set;

    iget-object v7, v1, LUD1;->k:LP31;

    iget-object v8, v1, LUD1;->j:LP31;

    iget-object v9, v1, LUD1;->i:LP31;

    iget-object v10, v1, LUD1;->h:Ljava/util/List;

    check-cast v10, Ljava/util/List;

    iget-object v11, v1, LUD1;->g:Ljava/util/List;

    check-cast v11, Ljava/util/List;

    iget-object v12, v1, LUD1;->f:Ljava/util/List;

    check-cast v12, Ljava/util/List;

    iget-object v13, v1, LUD1;->o:LN11;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v21, v13

    move-object v13, v2

    move-object/from16 v2, v21

    goto/16 :goto_6

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v2, v1, LUD1;->m:LP31;

    iget-object v6, v1, LUD1;->l:Ljava/util/Set;

    check-cast v6, Ljava/util/Set;

    iget-object v7, v1, LUD1;->k:LP31;

    iget-object v8, v1, LUD1;->j:LP31;

    iget-object v9, v1, LUD1;->i:LP31;

    iget-object v10, v1, LUD1;->h:Ljava/util/List;

    check-cast v10, Ljava/util/List;

    iget-object v11, v1, LUD1;->g:Ljava/util/List;

    check-cast v11, Ljava/util/List;

    iget-object v12, v1, LUD1;->f:Ljava/util/List;

    check-cast v12, Ljava/util/List;

    iget-object v13, v1, LUD1;->o:LN11;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v14, v9

    move-object v9, v2

    move-object v2, v13

    move-object v13, v10

    move-object v10, v12

    move-object v12, v14

    :goto_0
    move-object v15, v6

    move-object v14, v8

    move-object v8, v7

    goto/16 :goto_4

    :cond_2
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v1, LUD1;->o:LN11;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    sget-object v9, LYL1;->a:LP31;

    new-instance v9, LP31;

    invoke-direct {v9}, LP31;-><init>()V

    new-instance v10, LP31;

    invoke-direct {v10}, LP31;-><init>()V

    new-instance v11, LP31;

    invoke-direct {v11}, LP31;-><init>()V

    new-instance v12, LaM1;

    invoke-direct {v12, v11}, LaM1;-><init>(LP31;)V

    new-instance v13, LP31;

    invoke-direct {v13}, LP31;-><init>()V

    move-object/from16 v21, v12

    move-object v12, v6

    move-object/from16 v6, v21

    move-object/from16 v21, v11

    move-object v11, v7

    move-object/from16 v7, v21

    move-object/from16 v21, v10

    move-object v10, v8

    move-object/from16 v8, v21

    :goto_1
    iget-object v14, v1, LUD1;->p:LVD1;

    iget-object v14, v14, LVD1;->d:Ljava/lang/Object;

    monitor-enter v14

    monitor-exit v14

    iget-object v14, v1, LUD1;->p:LVD1;

    iput-object v2, v1, LUD1;->o:LN11;

    move-object v15, v12

    check-cast v15, Ljava/util/List;

    iput-object v15, v1, LUD1;->f:Ljava/util/List;

    move-object v15, v11

    check-cast v15, Ljava/util/List;

    iput-object v15, v1, LUD1;->g:Ljava/util/List;

    move-object v15, v10

    check-cast v15, Ljava/util/List;

    iput-object v15, v1, LUD1;->h:Ljava/util/List;

    iput-object v9, v1, LUD1;->i:LP31;

    iput-object v8, v1, LUD1;->j:LP31;

    iput-object v7, v1, LUD1;->k:LP31;

    move-object v15, v6

    check-cast v15, Ljava/util/Set;

    iput-object v15, v1, LUD1;->l:Ljava/util/Set;

    iput-object v13, v1, LUD1;->m:LP31;

    iput v5, v1, LUD1;->n:I

    invoke-virtual {v14}, LVD1;->C()Z

    move-result v15

    if-nez v15, :cond_6

    new-instance v15, Lnu;

    invoke-static {v1}, Lbv2;->y(LyF;)LyF;

    move-result-object v3

    invoke-direct {v15, v5, v3}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v15}, Lnu;->t()V

    iget-object v3, v14, LVD1;->d:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    invoke-virtual {v14}, LVD1;->C()Z

    move-result v16

    if-eqz v16, :cond_3

    move-object v14, v15

    goto :goto_2

    :cond_3
    iput-object v15, v14, LVD1;->s:Lnu;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v14, 0x0

    :goto_2
    monitor-exit v3

    if-eqz v14, :cond_4

    sget-object v3, LTi2;->a:LTi2;

    invoke-virtual {v14, v3}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :cond_4
    invoke-virtual {v15}, Lnu;->s()Ljava/lang/Object;

    move-result-object v3

    sget-object v14, LTG;->a:LTG;

    if-ne v3, v14, :cond_5

    goto :goto_3

    :cond_5
    sget-object v3, LTi2;->a:LTi2;

    goto :goto_3

    :catchall_0
    move-exception v0

    monitor-exit v3

    throw v0

    :cond_6
    sget-object v3, LTi2;->a:LTi2;

    :goto_3
    if-ne v3, v0, :cond_7

    goto :goto_5

    :cond_7
    move-object v14, v12

    move-object v12, v9

    move-object v9, v13

    move-object v13, v10

    move-object v10, v14

    goto/16 :goto_0

    :goto_4
    iget-object v3, v1, LUD1;->p:LVD1;

    sget-object v6, LVD1;->A:Lg02;

    invoke-virtual {v3}, LVD1;->K()Z

    move-result v3

    if-eqz v3, :cond_c

    iget-object v7, v1, LUD1;->p:LVD1;

    new-instance v6, LTD1;

    invoke-direct/range {v6 .. v15}, LTD1;-><init>(LVD1;LP31;LP31;Ljava/util/List;Ljava/util/List;LP31;Ljava/util/List;LP31;Ljava/util/Set;)V

    iput-object v2, v1, LUD1;->o:LN11;

    move-object v3, v10

    check-cast v3, Ljava/util/List;

    iput-object v3, v1, LUD1;->f:Ljava/util/List;

    move-object v3, v11

    check-cast v3, Ljava/util/List;

    iput-object v3, v1, LUD1;->g:Ljava/util/List;

    move-object v3, v13

    check-cast v3, Ljava/util/List;

    iput-object v3, v1, LUD1;->h:Ljava/util/List;

    iput-object v12, v1, LUD1;->i:LP31;

    iput-object v14, v1, LUD1;->j:LP31;

    iput-object v8, v1, LUD1;->k:LP31;

    move-object v3, v15

    check-cast v3, Ljava/util/Set;

    iput-object v3, v1, LUD1;->l:Ljava/util/Set;

    iput-object v9, v1, LUD1;->m:LP31;

    iput v4, v1, LUD1;->n:I

    invoke-interface {v2, v6, v1}, LN11;->i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_8

    :goto_5
    return-object v0

    :cond_8
    move-object v6, v13

    move-object v13, v9

    move-object v9, v12

    move-object v12, v10

    move-object v10, v6

    move-object v7, v8

    move-object v8, v14

    move-object v6, v15

    :goto_6
    iget-object v3, v1, LUD1;->p:LVD1;

    iget-object v14, v3, LVD1;->d:Ljava/lang/Object;

    monitor-enter v14

    :try_start_1
    iget-object v15, v3, LVD1;->m:LO31;

    invoke-virtual {v15}, LO31;->j()Z

    move-result v15

    if-eqz v15, :cond_a

    iget-object v15, v3, LVD1;->m:LO31;

    invoke-static {v15}, LY21;->b(LO31;)LE31;

    move-result-object v15

    iget-object v5, v3, LVD1;->m:LO31;

    invoke-virtual {v5}, LO31;->a()V

    iget-object v5, v3, LVD1;->n:LHw0;

    iget-object v4, v5, LHw0;->b:Ljava/lang/Object;

    check-cast v4, LO31;

    invoke-virtual {v4}, LO31;->a()V

    iget-object v4, v5, LHw0;->c:Ljava/lang/Object;

    check-cast v4, LO31;

    invoke-virtual {v4}, LO31;->a()V

    iget-object v4, v3, LVD1;->p:LO31;

    invoke-virtual {v4}, LO31;->a()V

    new-instance v4, LE31;

    iget v5, v15, LE31;->b:I

    invoke-direct {v4, v5}, LE31;-><init>(I)V

    iget-object v5, v15, LE31;->a:[Ljava/lang/Object;

    iget v15, v15, LE31;->b:I

    move-object/from16 v17, v0

    const/4 v0, 0x0

    :goto_7
    if-ge v0, v15, :cond_9

    aget-object v18, v5, v0

    move/from16 v19, v0

    move-object/from16 v0, v18

    check-cast v0, Lu21;

    move-object/from16 v18, v2

    iget-object v2, v3, LVD1;->o:LO31;

    invoke-virtual {v2, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v20, v5

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v5}, LE31;->a(Ljava/lang/Object;)V

    add-int/lit8 v0, v19, 0x1

    move-object/from16 v2, v18

    move-object/from16 v5, v20

    goto :goto_7

    :catchall_1
    move-exception v0

    goto :goto_a

    :cond_9
    move-object/from16 v18, v2

    iget-object v0, v3, LVD1;->o:LO31;

    invoke-virtual {v0}, LO31;->a()V

    goto :goto_8

    :cond_a
    move-object/from16 v17, v0

    move-object/from16 v18, v2

    sget-object v4, LVc1;->b:LE31;

    const-string v0, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>"

    invoke-static {v4, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_8
    monitor-exit v14

    iget-object v0, v4, LE31;->a:[Ljava/lang/Object;

    iget v2, v4, LE31;->b:I

    const/4 v3, 0x0

    :goto_9
    if-ge v3, v2, :cond_b

    aget-object v4, v0, v3

    check-cast v4, Lkotlin/Pair;

    iget-object v5, v4, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v5, Lu21;

    iget-object v4, v4, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v4, Lt21;

    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_b
    iget-object v0, v1, LUD1;->p:LVD1;

    iget-object v0, v0, LVD1;->c:LjU;

    iget-object v2, v0, LjU;->b:Ljava/lang/Object;

    check-cast v2, Ldj;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    iget-object v0, v0, LjU;->c:Ljava/lang/Object;

    check-cast v0, LyQ;

    new-instance v2, LSB0;

    const/16 v3, 0x12

    invoke-direct {v2, v3}, LSB0;-><init>(I)V

    invoke-virtual {v0, v2}, LyQ;->e(Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v0, v17

    move-object/from16 v2, v18

    const/4 v4, 0x2

    const/4 v5, 0x1

    goto/16 :goto_1

    :goto_a
    monitor-exit v14

    throw v0

    :cond_c
    move-object v6, v13

    move-object v13, v9

    move-object v9, v12

    move-object v12, v10

    move-object v10, v6

    move-object v7, v8

    move-object v8, v14

    move-object v6, v15

    goto/16 :goto_1
.end method
