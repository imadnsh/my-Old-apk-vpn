.class public final Lc10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final c:Ljava/lang/String;


# instance fields
.field public final a:LLu2;

.field public final b:Lgz2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "EnqueueRunnable"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lc10;->c:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(LLu2;Lgz2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc10;->a:LLu2;

    iput-object p2, p0, Lc10;->b:Lgz2;

    return-void
.end method

.method public static a(LLu2;)Z
    .locals 29

    move-object/from16 v0, p0

    invoke-static {v0}, LLu2;->e(LLu2;)Ljava/util/HashSet;

    move-result-object v1

    iget-object v2, v0, LLu2;->a:LZu2;

    iget-object v3, v0, LLu2;->d:Ljava/util/List;

    const/4 v4, 0x0

    new-array v5, v4, [Ljava/lang/String;

    invoke-virtual {v1, v5}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    iget-object v5, v0, LLu2;->b:Ljava/lang/String;

    iget v6, v0, LLu2;->c:I

    iget-object v7, v2, LZu2;->b:LsD;

    iget-object v7, v7, LsD;->c:Ltd1;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iget-object v9, v2, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    if-eqz v1, :cond_0

    array-length v11, v1

    if-lez v11, :cond_0

    const/4 v11, 0x1

    goto :goto_0

    :cond_0
    move v11, v4

    :goto_0
    sget-object v12, LVu2;->c:LVu2;

    sget-object v13, LVu2;->f:LVu2;

    sget-object v14, LVu2;->d:LVu2;

    if-eqz v11, :cond_7

    array-length v15, v1

    move v10, v4

    move/from16 v17, v10

    move/from16 v18, v17

    const/16 v16, 0x1

    :goto_1
    if-ge v10, v15, :cond_6

    aget-object v4, v1, v10

    invoke-virtual {v9}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v19

    move-object/from16 v20, v3

    move-object/from16 v3, v19

    check-cast v3, Lsv2;

    invoke-virtual {v3, v4}, Lsv2;->l(Ljava/lang/String;)Lpv2;

    move-result-object v3

    if-nez v3, :cond_2

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Prerequisite "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " doesn\'t exist; not enqueuing"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Lc10;->c:Ljava/lang/String;

    invoke-virtual {v1, v3, v2}, Ly80;->f(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    :goto_2
    const/4 v1, 0x1

    const/4 v4, 0x0

    goto/16 :goto_25

    :cond_2
    iget-object v3, v3, Lpv2;->b:LVu2;

    if-ne v3, v12, :cond_3

    const/4 v4, 0x1

    goto :goto_3

    :cond_3
    const/4 v4, 0x0

    :goto_3
    and-int v16, v16, v4

    if-ne v3, v14, :cond_4

    const/16 v18, 0x1

    goto :goto_4

    :cond_4
    if-ne v3, v13, :cond_5

    const/16 v17, 0x1

    :cond_5
    :goto_4
    add-int/lit8 v10, v10, 0x1

    move-object/from16 v3, v20

    const/4 v4, 0x0

    goto :goto_1

    :cond_6
    :goto_5
    move-object/from16 v20, v3

    goto :goto_6

    :cond_7
    const/16 v16, 0x1

    const/16 v17, 0x0

    const/16 v18, 0x0

    goto :goto_5

    :goto_6
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    const-string v4, "androidx.work.impl.model.DependencyDao"

    sget-object v10, LVu2;->a:LVu2;

    const-string v15, "db.sql.room"

    const/16 v19, 0x0

    if-nez v3, :cond_1c

    if-nez v11, :cond_1c

    invoke-virtual {v9}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v21

    move/from16 v22, v3

    move-object/from16 v3, v21

    check-cast v3, Lsv2;

    invoke-virtual {v3, v5}, Lsv2;->m(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v21

    if-nez v21, :cond_1b

    move-object/from16 v21, v3

    const/4 v3, 0x3

    move-object/from16 v23, v9

    const/4 v9, 0x4

    if-eq v6, v3, :cond_c

    if-ne v6, v9, :cond_8

    goto :goto_8

    :cond_8
    const/4 v3, 0x2

    if-ne v6, v3, :cond_a

    invoke-virtual/range {v21 .. v21}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lnv2;

    iget-object v6, v6, Lnv2;->b:LVu2;

    if-eq v6, v10, :cond_1

    sget-object v9, LVu2;->b:LVu2;

    if-ne v6, v9, :cond_9

    goto :goto_2

    :cond_a
    new-instance v3, Lhu;

    const/4 v6, 0x0

    invoke-direct {v3, v2, v5, v6}, Lhu;-><init>(LZu2;Ljava/lang/String;Z)V

    invoke-virtual {v3}, Liu;->run()V

    invoke-virtual/range {v23 .. v23}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v3

    invoke-virtual/range {v21 .. v21}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_7
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_b

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lnv2;

    iget-object v9, v9, Lnv2;->a:Ljava/lang/String;

    move-object v12, v3

    check-cast v12, Lsv2;

    invoke-virtual {v12, v9}, Lsv2;->c(Ljava/lang/String;)V

    goto :goto_7

    :cond_b
    move-object/from16 v26, v2

    move-object/from16 v28, v4

    const/4 v3, 0x0

    const/4 v6, 0x1

    goto/16 :goto_13

    :cond_c
    :goto_8
    invoke-virtual/range {v23 .. v23}, Landroidx/work/impl/WorkDatabase;->dependencyDao()LhR;

    move-result-object v3

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual/range {v21 .. v21}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v21

    :goto_9
    invoke-interface/range {v21 .. v21}, Ljava/util/Iterator;->hasNext()Z

    move-result v24

    if-eqz v24, :cond_16

    invoke-interface/range {v21 .. v21}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v24

    move-object/from16 v9, v24

    check-cast v9, Lnv2;

    move-object/from16 v24, v3

    iget-object v3, v9, Lnv2;->a:Ljava/lang/String;

    move-object/from16 v0, v24

    check-cast v0, Lgz2;

    iget-object v0, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/work/impl/WorkDatabase_Impl;

    move-object/from16 v26, v2

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v2

    if-eqz v2, :cond_d

    invoke-interface {v2, v15, v4}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v2

    move-object/from16 v27, v2

    goto :goto_a

    :cond_d
    move-object/from16 v27, v19

    :goto_a
    const-string v2, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?"

    move-object/from16 v28, v4

    const/4 v4, 0x1

    invoke-static {v4, v2}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v2

    if-nez v3, :cond_e

    invoke-virtual {v2, v4}, LwJ1;->a0(I)V

    goto :goto_b

    :cond_e
    invoke-virtual {v2, v4, v3}, LwJ1;->J(ILjava/lang/String;)V

    :goto_b
    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 v3, 0x0

    invoke-static {v0, v2, v3}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v4

    :try_start_0
    invoke-interface {v4}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface {v4, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_f

    const/4 v0, 0x1

    goto :goto_c

    :catchall_0
    move-exception v0

    goto :goto_f

    :cond_f
    move v0, v3

    :goto_c
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    if-eqz v27, :cond_10

    invoke-interface/range {v27 .. v27}, Lio/sentry/p0;->e()V

    :cond_10
    invoke-virtual {v2}, LwJ1;->release()V

    if-nez v0, :cond_14

    iget-object v0, v9, Lnv2;->b:LVu2;

    if-ne v0, v12, :cond_11

    const/4 v2, 0x1

    goto :goto_d

    :cond_11
    move v2, v3

    :goto_d
    and-int v2, v16, v2

    if-ne v0, v14, :cond_12

    const/16 v18, 0x1

    goto :goto_e

    :cond_12
    if-ne v0, v13, :cond_13

    const/16 v17, 0x1

    :cond_13
    :goto_e
    iget-object v0, v9, Lnv2;->a:Ljava/lang/String;

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v16, v2

    :cond_14
    move-object/from16 v0, p0

    move-object/from16 v3, v24

    move-object/from16 v2, v26

    move-object/from16 v4, v28

    const/4 v9, 0x4

    goto/16 :goto_9

    :goto_f
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    if-eqz v27, :cond_15

    invoke-interface/range {v27 .. v27}, Lio/sentry/p0;->e()V

    :cond_15
    invoke-virtual {v2}, LwJ1;->release()V

    throw v0

    :cond_16
    move-object/from16 v26, v2

    move-object/from16 v28, v4

    move v0, v9

    const/4 v3, 0x0

    if-ne v6, v0, :cond_19

    if-nez v17, :cond_17

    if-eqz v18, :cond_19

    :cond_17
    invoke-virtual/range {v23 .. v23}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v0

    check-cast v0, Lsv2;

    invoke-virtual {v0, v5}, Lsv2;->m(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_18

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lnv2;

    iget-object v4, v4, Lnv2;->a:Ljava/lang/String;

    invoke-virtual {v0, v4}, Lsv2;->c(Ljava/lang/String;)V

    goto :goto_10

    :cond_18
    sget-object v11, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    move/from16 v17, v3

    move/from16 v18, v17

    :cond_19
    invoke-interface {v11, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, [Ljava/lang/String;

    array-length v0, v1

    if-lez v0, :cond_1a

    const/4 v11, 0x1

    goto :goto_11

    :cond_1a
    move v11, v3

    :goto_11
    move v6, v3

    goto :goto_13

    :cond_1b
    move-object/from16 v26, v2

    :goto_12
    move-object/from16 v28, v4

    move-object/from16 v23, v9

    const/4 v3, 0x0

    goto :goto_11

    :cond_1c
    move-object/from16 v26, v2

    move/from16 v22, v3

    goto :goto_12

    :goto_13
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v4, v6

    :goto_14
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_33

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llv2;

    iget-object v6, v2, Llv2;->b:Lpv2;

    iget-object v9, v2, Llv2;->a:Ljava/util/UUID;

    if-eqz v11, :cond_1f

    if-nez v16, :cond_1f

    if-eqz v18, :cond_1d

    iput-object v14, v6, Lpv2;->b:LVu2;

    goto :goto_15

    :cond_1d
    if-eqz v17, :cond_1e

    iput-object v13, v6, Lpv2;->b:LVu2;

    goto :goto_15

    :cond_1e
    sget-object v12, LVu2;->e:LVu2;

    iput-object v12, v6, Lpv2;->b:LVu2;

    goto :goto_15

    :cond_1f
    iput-wide v7, v6, Lpv2;->n:J

    :goto_15
    iget-object v12, v6, Lpv2;->b:LVu2;

    if-ne v12, v10, :cond_20

    const/4 v4, 0x1

    :cond_20
    invoke-virtual/range {v23 .. v23}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v12

    move-object/from16 v20, v0

    move-object/from16 v3, v26

    iget-object v0, v3, LZu2;->e:Ljava/util/List;

    const-string v3, "schedulers"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v12, Lsv2;

    iget-object v3, v12, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    move-object/from16 v21, v3

    if-eqz v0, :cond_21

    const-string v3, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v15, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    move-object v3, v0

    goto :goto_16

    :cond_21
    move-object/from16 v3, v19

    :goto_16
    invoke-virtual/range {v21 .. v21}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual/range {v21 .. v21}, LuJ1;->beginTransaction()V

    :try_start_1
    iget-object v0, v12, Lsv2;->b:LiR;

    invoke-virtual {v0, v6}, Lp10;->q(Ljava/lang/Object;)V

    invoke-virtual/range {v21 .. v21}, LuJ1;->setTransactionSuccessful()V

    if-eqz v3, :cond_22

    sget-object v0, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v3, v0}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_17

    :catchall_1
    move-exception v0

    goto/16 :goto_24

    :cond_22
    :goto_17
    invoke-virtual/range {v21 .. v21}, LuJ1;->endTransaction()V

    if-eqz v3, :cond_23

    invoke-interface {v3}, Lio/sentry/p0;->e()V

    :cond_23
    const-string v0, "id.toString()"

    if-eqz v11, :cond_28

    array-length v3, v1

    const/4 v6, 0x0

    :goto_18
    if-ge v6, v3, :cond_28

    aget-object v12, v1, v6

    move-object/from16 v24, v1

    new-instance v1, LfR;

    move/from16 v21, v3

    invoke-virtual {v9}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v3, v12}, LfR;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual/range {v23 .. v23}, Landroidx/work/impl/WorkDatabase;->dependencyDao()LhR;

    move-result-object v3

    check-cast v3, Lgz2;

    iget-object v12, v3, Lgz2;->b:Ljava/lang/Object;

    check-cast v12, Landroidx/work/impl/WorkDatabase_Impl;

    move/from16 v25, v4

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v4

    move/from16 v27, v6

    move-object/from16 v6, v28

    if-eqz v4, :cond_24

    invoke-interface {v4, v15, v6}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v4

    goto :goto_19

    :cond_24
    move-object/from16 v4, v19

    :goto_19
    invoke-virtual {v12}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v12}, LuJ1;->beginTransaction()V

    :try_start_2
    iget-object v3, v3, Lgz2;->c:Ljava/lang/Object;

    check-cast v3, LiR;

    invoke-virtual {v3, v1}, Lp10;->q(Ljava/lang/Object;)V

    invoke-virtual {v12}, LuJ1;->setTransactionSuccessful()V

    if-eqz v4, :cond_25

    sget-object v1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v4, v1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_1a

    :catchall_2
    move-exception v0

    goto :goto_1b

    :cond_25
    :goto_1a
    invoke-virtual {v12}, LuJ1;->endTransaction()V

    if-eqz v4, :cond_26

    invoke-interface {v4}, Lio/sentry/p0;->e()V

    :cond_26
    add-int/lit8 v1, v27, 0x1

    move-object/from16 v28, v6

    move/from16 v3, v21

    move/from16 v4, v25

    move v6, v1

    move-object/from16 v1, v24

    goto :goto_18

    :goto_1b
    invoke-virtual {v12}, LuJ1;->endTransaction()V

    if-eqz v4, :cond_27

    invoke-interface {v4}, Lio/sentry/p0;->e()V

    :cond_27
    throw v0

    :cond_28
    move-object/from16 v24, v1

    move/from16 v25, v4

    move-object/from16 v6, v28

    invoke-virtual/range {v23 .. v23}, Landroidx/work/impl/WorkDatabase;->workTagDao()Luv2;

    move-result-object v1

    invoke-virtual {v9}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v2, Llv2;->c:Ljava/util/Set;

    check-cast v1, LhJ1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "id"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "tags"

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    new-instance v12, Ltv2;

    invoke-direct {v12, v4, v3}, Ltv2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v4, v1, LhJ1;->a:Ljava/lang/Object;

    check-cast v4, Landroidx/work/impl/WorkDatabase_Impl;

    move-object/from16 v21, v2

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v2

    move-object/from16 v27, v3

    if-eqz v2, :cond_29

    const-string v3, "db.sql.room"

    move-object/from16 v28, v4

    const-string v4, "androidx.work.impl.model.WorkTagDao"

    invoke-interface {v2, v3, v4}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v2

    goto :goto_1d

    :cond_29
    move-object/from16 v28, v4

    const/4 v2, 0x0

    :goto_1d
    invoke-virtual/range {v28 .. v28}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual/range {v28 .. v28}, LuJ1;->beginTransaction()V

    :try_start_3
    iget-object v3, v1, LhJ1;->b:Ljava/lang/Object;

    check-cast v3, LiR;

    invoke-virtual {v3, v12}, Lp10;->q(Ljava/lang/Object;)V

    invoke-virtual/range {v28 .. v28}, LuJ1;->setTransactionSuccessful()V

    if-eqz v2, :cond_2a

    sget-object v3, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v2, v3}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_1e

    :catchall_3
    move-exception v0

    goto :goto_1f

    :cond_2a
    :goto_1e
    invoke-virtual/range {v28 .. v28}, LuJ1;->endTransaction()V

    if-eqz v2, :cond_2b

    invoke-interface {v2}, Lio/sentry/p0;->e()V

    :cond_2b
    move-object/from16 v2, v21

    move-object/from16 v3, v27

    goto :goto_1c

    :goto_1f
    invoke-virtual/range {v28 .. v28}, LuJ1;->endTransaction()V

    if-eqz v2, :cond_2c

    invoke-interface {v2}, Lio/sentry/p0;->e()V

    :cond_2c
    throw v0

    :cond_2d
    if-nez v22, :cond_31

    invoke-virtual/range {v23 .. v23}, Landroidx/work/impl/WorkDatabase;->workNameDao()Lgv2;

    move-result-object v1

    new-instance v2, Lfv2;

    invoke-virtual {v9}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v2, v5, v3}, Lfv2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    check-cast v1, LPH1;

    iget-object v0, v1, LPH1;->a:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_2e

    const-string v4, "androidx.work.impl.model.WorkNameDao"

    invoke-interface {v0, v15, v4}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    move-object v4, v0

    goto :goto_20

    :cond_2e
    move-object/from16 v4, v19

    :goto_20
    invoke-virtual {v3}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v3}, LuJ1;->beginTransaction()V

    :try_start_4
    iget-object v0, v1, LPH1;->b:Ljava/lang/Object;

    check-cast v0, LiR;

    invoke-virtual {v0, v2}, Lp10;->q(Ljava/lang/Object;)V

    invoke-virtual {v3}, LuJ1;->setTransactionSuccessful()V

    if-eqz v4, :cond_2f

    sget-object v0, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v4, v0}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto :goto_21

    :catchall_4
    move-exception v0

    goto :goto_22

    :cond_2f
    :goto_21
    invoke-virtual {v3}, LuJ1;->endTransaction()V

    if-eqz v4, :cond_31

    invoke-interface {v4}, Lio/sentry/p0;->e()V

    goto :goto_23

    :goto_22
    invoke-virtual {v3}, LuJ1;->endTransaction()V

    if-eqz v4, :cond_30

    invoke-interface {v4}, Lio/sentry/p0;->e()V

    :cond_30
    throw v0

    :cond_31
    :goto_23
    move-object/from16 v28, v6

    move-object/from16 v0, v20

    move-object/from16 v1, v24

    move/from16 v4, v25

    const/4 v3, 0x0

    goto/16 :goto_14

    :goto_24
    invoke-virtual/range {v21 .. v21}, LuJ1;->endTransaction()V

    if-eqz v3, :cond_32

    invoke-interface {v3}, Lio/sentry/p0;->e()V

    :cond_32
    throw v0

    :cond_33
    const/4 v1, 0x1

    move-object/from16 v0, p0

    :goto_25
    iput-boolean v1, v0, LLu2;->g:Z

    return v4
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-object v0, p0, Lc10;->b:Lgz2;

    iget-object v1, p0, Lc10;->a:LLu2;

    iget-object v2, v1, LLu2;->a:LZu2;

    const-string v3, "WorkContinuation has cycles ("

    :try_start_0
    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    iget-object v5, v1, LLu2;->e:Ljava/util/ArrayList;

    invoke-interface {v4, v5}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    invoke-static {v1}, LLu2;->e(LLu2;)Ljava/util/HashSet;

    move-result-object v5

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v5, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    const/4 v4, 0x1

    goto :goto_0

    :cond_1
    iget-object v5, v1, LLu2;->e:Ljava/util/ArrayList;

    invoke-interface {v4, v5}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    const/4 v4, 0x0

    :goto_0
    if-nez v4, :cond_3

    iget-object v3, v2, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v3}, LuJ1;->beginTransaction()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v4, v2, LZu2;->b:LsD;

    invoke-static {v3, v4, v1}, LK8;->r(Landroidx/work/impl/WorkDatabase;LsD;LLu2;)V

    invoke-static {v1}, Lc10;->a(LLu2;)Z

    move-result v1

    invoke-virtual {v3}, LuJ1;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v3}, LuJ1;->endTransaction()V

    if-eqz v1, :cond_2

    iget-object v1, v2, LZu2;->a:Landroid/content/Context;

    const-class v3, Landroidx/work/impl/background/systemalarm/RescheduleReceiver;

    const/4 v4, 0x1

    invoke-static {v1, v3, v4}, LZj1;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    iget-object v1, v2, LZu2;->b:LsD;

    iget-object v3, v2, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    iget-object v2, v2, LZu2;->e:Ljava/util/List;

    invoke-static {v1, v3, v2}, LmM1;->b(LsD;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_2
    :goto_1
    sget-object v1, Lgz2;->d:LLf1;

    invoke-virtual {v0, v1}, Lgz2;->q(LMf1;)V

    return-void

    :catchall_1
    move-exception v1

    invoke-virtual {v3}, LuJ1;->endTransaction()V

    throw v1

    :cond_3
    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_2
    new-instance v2, LJf1;

    invoke-direct {v2, v1}, LJf1;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v0, v2}, Lgz2;->q(LMf1;)V

    return-void
.end method
