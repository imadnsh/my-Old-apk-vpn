.class public final Lsv2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqv2;


# instance fields
.field public final a:Landroidx/work/impl/WorkDatabase_Impl;

.field public final b:LiR;

.field public final c:LK42;

.field public final d:LK42;

.field public final e:LK42;

.field public final f:LK42;

.field public final g:LK42;

.field public final h:LK42;

.field public final i:LK42;

.field public final j:LK42;

.field public final k:LK42;

.field public final l:LK42;

.field public final m:LK42;

.field public final n:LK42;


# direct methods
.method public constructor <init>(Landroidx/work/impl/WorkDatabase_Impl;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    new-instance v0, LiR;

    const/4 v1, 0x0

    const/4 v2, 0x5

    invoke-direct {v0, p1, v1, v2}, LiR;-><init>(LuJ1;ZI)V

    iput-object v0, p0, Lsv2;->b:LiR;

    new-instance v0, Lrv2;

    invoke-direct {v0, p1, v1}, Lrv2;-><init>(LuJ1;I)V

    new-instance v0, LK42;

    const/16 v1, 0xc

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->c:LK42;

    new-instance v0, LK42;

    const/16 v1, 0xd

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->d:LK42;

    new-instance v0, LK42;

    const/16 v1, 0xe

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->e:LK42;

    new-instance v0, LK42;

    const/16 v1, 0xf

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->f:LK42;

    new-instance v0, LK42;

    const/16 v1, 0x10

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->g:LK42;

    new-instance v0, LK42;

    const/16 v1, 0x11

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->h:LK42;

    new-instance v0, LK42;

    const/16 v1, 0x12

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->i:LK42;

    new-instance v0, LK42;

    const/4 v1, 0x4

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->j:LK42;

    new-instance v0, LK42;

    const/4 v1, 0x5

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    new-instance v0, LK42;

    const/4 v1, 0x6

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->k:LK42;

    new-instance v0, LK42;

    const/4 v1, 0x7

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->l:LK42;

    new-instance v0, LK42;

    const/16 v1, 0x8

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->m:LK42;

    new-instance v0, LK42;

    const/16 v1, 0x9

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    new-instance v0, LK42;

    const/16 v1, 0xa

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    new-instance v0, LK42;

    const/16 v1, 0xb

    invoke-direct {v0, p1, v1}, LK42;-><init>(LuJ1;I)V

    iput-object v0, p0, Lsv2;->n:LK42;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/HashMap;)V
    .locals 7

    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    move-result v1

    const/16 v2, 0x3e7

    const/4 v3, 0x0

    if-le v1, v2, :cond_4

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    move v4, v3

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {p1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/ArrayList;

    invoke-virtual {v1, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v4, v4, 0x1

    if-ne v4, v2, :cond_1

    invoke-virtual {p0, v1}, Lsv2;->a(Ljava/util/HashMap;)V

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    goto :goto_0

    :cond_2
    if-lez v4, :cond_3

    invoke-virtual {p0, v1}, Lsv2;->a(Ljava/util/HashMap;)V

    :cond_3
    :goto_1
    return-void

    :cond_4
    const-string v1, "SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN ("

    invoke-static {v1}, Lvk;->p(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Set;->size()I

    move-result v2

    invoke-static {v2, v1}, Lgw2;->g(ILjava/lang/StringBuilder;)V

    const-string v4, ")"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x1

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-nez v4, :cond_5

    invoke-virtual {v1, v2}, LwJ1;->a0(I)V

    goto :goto_3

    :cond_5
    invoke-virtual {v1, v2, v4}, LwJ1;->J(ILjava/lang/String;)V

    :goto_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_6
    iget-object v0, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {v0, v1, v3}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v0

    :try_start_0
    const-string v1, "work_spec_id"

    invoke-static {v0, v1}, Lsh0;->D(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, -0x1

    if-ne v1, v2, :cond_7

    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    return-void

    :cond_7
    :goto_4
    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/ArrayList;

    if-eqz v2, :cond_7

    invoke-interface {v0, v3}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_8

    const/4 v4, 0x0

    goto :goto_5

    :cond_8
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v4

    :goto_5
    invoke-static {v4}, LsJ;->a([B)LsJ;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception p1

    goto :goto_6

    :cond_9
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    return-void

    :goto_6
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    throw p1
.end method

.method public final b(Ljava/util/HashMap;)V
    .locals 7

    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    move-result v1

    const/16 v2, 0x3e7

    const/4 v3, 0x0

    if-le v1, v2, :cond_4

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    move v4, v3

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {p1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/ArrayList;

    invoke-virtual {v1, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v4, v4, 0x1

    if-ne v4, v2, :cond_1

    invoke-virtual {p0, v1}, Lsv2;->b(Ljava/util/HashMap;)V

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    goto :goto_0

    :cond_2
    if-lez v4, :cond_3

    invoke-virtual {p0, v1}, Lsv2;->b(Ljava/util/HashMap;)V

    :cond_3
    :goto_1
    return-void

    :cond_4
    const-string v1, "SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN ("

    invoke-static {v1}, Lvk;->p(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Set;->size()I

    move-result v2

    invoke-static {v2, v1}, Lgw2;->g(ILjava/lang/StringBuilder;)V

    const-string v4, ")"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x1

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-nez v4, :cond_5

    invoke-virtual {v1, v2}, LwJ1;->a0(I)V

    goto :goto_3

    :cond_5
    invoke-virtual {v1, v2, v4}, LwJ1;->J(ILjava/lang/String;)V

    :goto_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_6
    iget-object v0, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {v0, v1, v3}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v0

    :try_start_0
    const-string v1, "work_spec_id"

    invoke-static {v0, v1}, Lsh0;->D(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, -0x1

    if-ne v1, v2, :cond_7

    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    return-void

    :cond_7
    :goto_4
    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/ArrayList;

    if-eqz v2, :cond_7

    invoke-interface {v0, v3}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_8

    const/4 v4, 0x0

    goto :goto_5

    :cond_8
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    :goto_5
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception p1

    goto :goto_6

    :cond_9
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    return-void

    :goto_6
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    throw p1
.end method

.method public final c(Ljava/lang/String;)V
    .locals 5

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.room"

    const-string v2, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v2, p0, Lsv2;->c:LK42;

    invoke-virtual {v2}, LG;->a()LA32;

    move-result-object v3

    const/4 v4, 0x1

    if-nez p1, :cond_1

    invoke-interface {v3, v4}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v3, v4, p1}, Ly32;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v0, :cond_2

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    return-void

    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    throw p1
.end method

.method public final d()Ljava/util/ArrayList;
    .locals 78

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    move-object v2, v0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-string v0, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?"

    const/4 v3, 0x1

    invoke-static {v3, v0}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v4

    const/16 v0, 0xc8

    int-to-long v5, v0

    invoke-virtual {v4, v3, v5, v6}, LwJ1;->R(IJ)V

    move-object/from16 v5, p0

    iget-object v0, v5, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 v6, 0x0

    invoke-static {v0, v4, v6}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v7

    :try_start_0
    const-string v0, "id"

    invoke-static {v7, v0}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    const-string v8, "state"

    invoke-static {v7, v8}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    const-string v9, "worker_class_name"

    invoke-static {v7, v9}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    const-string v10, "input_merger_class_name"

    invoke-static {v7, v10}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    const-string v11, "input"

    invoke-static {v7, v11}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    const-string v12, "output"

    invoke-static {v7, v12}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    const-string v13, "initial_delay"

    invoke-static {v7, v13}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v13

    const-string v14, "interval_duration"

    invoke-static {v7, v14}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v14

    const-string v15, "flex_duration"

    invoke-static {v7, v15}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v15

    const-string v1, "run_attempt_count"

    invoke-static {v7, v1}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    const-string v3, "backoff_policy"

    invoke-static {v7, v3}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    const-string v6, "backoff_delay_duration"

    invoke-static {v7, v6}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    move-object/from16 v16, v2

    :try_start_1
    const-string v2, "last_enqueue_time"

    invoke-static {v7, v2}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v17, v4

    :try_start_2
    const-string v4, "minimum_retention_duration"

    invoke-static {v7, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v5, "schedule_requested_at"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v18, v5

    const-string v5, "run_in_foreground"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v19, v5

    const-string v5, "out_of_quota_policy"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v20, v5

    const-string v5, "period_count"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v21, v5

    const-string v5, "generation"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v22, v5

    const-string v5, "next_schedule_time_override"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v23, v5

    const-string v5, "next_schedule_time_override_generation"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v24, v5

    const-string v5, "stop_reason"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v25, v5

    const-string v5, "required_network_type"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v26, v5

    const-string v5, "requires_charging"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v27, v5

    const-string v5, "requires_device_idle"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v28, v5

    const-string v5, "requires_battery_not_low"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v29, v5

    const-string v5, "requires_storage_not_low"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v30, v5

    const-string v5, "trigger_content_update_delay"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v31, v5

    const-string v5, "trigger_max_content_delay"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v32, v5

    const-string v5, "content_uri_triggers"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v33, v5

    new-instance v5, Ljava/util/ArrayList;

    move/from16 v34, v4

    invoke-interface {v7}, Landroid/database/Cursor;->getCount()I

    move-result v4

    invoke-direct {v5, v4}, Ljava/util/ArrayList;-><init>(I)V

    :goto_1
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v7, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_1

    const/16 v36, 0x0

    goto :goto_2

    :cond_1
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v36, v4

    :goto_2
    invoke-interface {v7, v8}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    invoke-static {v4}, LYo2;->f(I)LVu2;

    move-result-object v37

    invoke-interface {v7, v9}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v38, 0x0

    goto :goto_3

    :cond_2
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v38, v4

    :goto_3
    invoke-interface {v7, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_3

    const/16 v39, 0x0

    goto :goto_4

    :cond_3
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v39, v4

    :goto_4
    invoke-interface {v7, v11}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_4

    const/4 v4, 0x0

    goto :goto_5

    :cond_4
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v4

    :goto_5
    invoke-static {v4}, LsJ;->a([B)LsJ;

    move-result-object v40

    invoke-interface {v7, v12}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_5

    const/4 v4, 0x0

    goto :goto_6

    :cond_5
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v4

    :goto_6
    invoke-static {v4}, LsJ;->a([B)LsJ;

    move-result-object v41

    invoke-interface {v7, v13}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v42

    invoke-interface {v7, v14}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v44

    invoke-interface {v7, v15}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v46

    invoke-interface {v7, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v49

    invoke-interface {v7, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    invoke-static {v4}, LYo2;->c(I)I

    move-result v50

    invoke-interface {v7, v6}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v51

    invoke-interface {v7, v2}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v53

    move/from16 v4, v34

    invoke-interface {v7, v4}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v55

    move/from16 v34, v0

    move/from16 v0, v18

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v57

    move/from16 v18, v0

    move/from16 v0, v19

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v19

    if-eqz v19, :cond_6

    const/16 v59, 0x1

    :goto_7
    move/from16 v19, v0

    move/from16 v0, v20

    goto :goto_8

    :cond_6
    const/16 v59, 0x0

    goto :goto_7

    :goto_8
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v20

    invoke-static/range {v20 .. v20}, LYo2;->e(I)I

    move-result v60

    move/from16 v20, v0

    move/from16 v0, v21

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v61

    move/from16 v21, v0

    move/from16 v0, v22

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v62

    move/from16 v22, v0

    move/from16 v0, v23

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v63

    move/from16 v23, v0

    move/from16 v0, v24

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v65

    move/from16 v24, v0

    move/from16 v0, v25

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v66

    move/from16 v25, v0

    move/from16 v0, v26

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v26

    invoke-static/range {v26 .. v26}, LYo2;->d(I)I

    move-result v68

    move/from16 v26, v0

    move/from16 v0, v27

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v27

    if-eqz v27, :cond_7

    const/16 v69, 0x1

    :goto_9
    move/from16 v27, v0

    move/from16 v0, v28

    goto :goto_a

    :cond_7
    const/16 v69, 0x0

    goto :goto_9

    :goto_a
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v28

    if-eqz v28, :cond_8

    const/16 v70, 0x1

    :goto_b
    move/from16 v28, v0

    move/from16 v0, v29

    goto :goto_c

    :cond_8
    const/16 v70, 0x0

    goto :goto_b

    :goto_c
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    if-eqz v29, :cond_9

    const/16 v71, 0x1

    :goto_d
    move/from16 v29, v0

    move/from16 v0, v30

    goto :goto_e

    :cond_9
    const/16 v71, 0x0

    goto :goto_d

    :goto_e
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    if-eqz v30, :cond_a

    const/16 v72, 0x1

    :goto_f
    move/from16 v30, v0

    move/from16 v0, v31

    goto :goto_10

    :cond_a
    const/16 v72, 0x0

    goto :goto_f

    :goto_10
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v73

    move/from16 v31, v0

    move/from16 v0, v32

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v75

    move/from16 v32, v0

    move/from16 v0, v33

    invoke-interface {v7, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v33

    if-eqz v33, :cond_b

    const/16 v33, 0x0

    goto :goto_11

    :cond_b
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v33

    :goto_11
    invoke-static/range {v33 .. v33}, LYo2;->a([B)Ljava/util/LinkedHashSet;

    move-result-object v77

    new-instance v48, LpE;

    move-object/from16 v67, v48

    invoke-direct/range {v67 .. v77}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    move-object/from16 v48, v67

    new-instance v35, Lpv2;

    invoke-direct/range {v35 .. v66}, Lpv2;-><init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIIJII)V

    move/from16 v33, v0

    move-object/from16 v0, v35

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move/from16 v0, v34

    move/from16 v34, v4

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto :goto_13

    :cond_c
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_d

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_d
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    return-object v5

    :catchall_1
    move-exception v0

    :goto_12
    move-object/from16 v17, v4

    goto :goto_13

    :catchall_2
    move-exception v0

    move-object/from16 v16, v2

    goto :goto_12

    :goto_13
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_e

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_e
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    throw v0
.end method

.method public final e(I)Ljava/util/ArrayList;
    .locals 78

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    move-object v2, v0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-string v0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))"

    const/4 v3, 0x1

    invoke-static {v3, v0}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v4

    move/from16 v0, p1

    int-to-long v5, v0

    invoke-virtual {v4, v3, v5, v6}, LwJ1;->R(IJ)V

    move-object/from16 v5, p0

    iget-object v0, v5, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 v6, 0x0

    invoke-static {v0, v4, v6}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v7

    :try_start_0
    const-string v0, "id"

    invoke-static {v7, v0}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    const-string v8, "state"

    invoke-static {v7, v8}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    const-string v9, "worker_class_name"

    invoke-static {v7, v9}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    const-string v10, "input_merger_class_name"

    invoke-static {v7, v10}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    const-string v11, "input"

    invoke-static {v7, v11}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    const-string v12, "output"

    invoke-static {v7, v12}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    const-string v13, "initial_delay"

    invoke-static {v7, v13}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v13

    const-string v14, "interval_duration"

    invoke-static {v7, v14}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v14

    const-string v15, "flex_duration"

    invoke-static {v7, v15}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v15

    const-string v1, "run_attempt_count"

    invoke-static {v7, v1}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    const-string v3, "backoff_policy"

    invoke-static {v7, v3}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    const-string v6, "backoff_delay_duration"

    invoke-static {v7, v6}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    move-object/from16 v16, v2

    :try_start_1
    const-string v2, "last_enqueue_time"

    invoke-static {v7, v2}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v17, v4

    :try_start_2
    const-string v4, "minimum_retention_duration"

    invoke-static {v7, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v5, "schedule_requested_at"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v18, v5

    const-string v5, "run_in_foreground"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v19, v5

    const-string v5, "out_of_quota_policy"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v20, v5

    const-string v5, "period_count"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v21, v5

    const-string v5, "generation"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v22, v5

    const-string v5, "next_schedule_time_override"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v23, v5

    const-string v5, "next_schedule_time_override_generation"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v24, v5

    const-string v5, "stop_reason"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v25, v5

    const-string v5, "required_network_type"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v26, v5

    const-string v5, "requires_charging"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v27, v5

    const-string v5, "requires_device_idle"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v28, v5

    const-string v5, "requires_battery_not_low"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v29, v5

    const-string v5, "requires_storage_not_low"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v30, v5

    const-string v5, "trigger_content_update_delay"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v31, v5

    const-string v5, "trigger_max_content_delay"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v32, v5

    const-string v5, "content_uri_triggers"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v33, v5

    new-instance v5, Ljava/util/ArrayList;

    move/from16 v34, v4

    invoke-interface {v7}, Landroid/database/Cursor;->getCount()I

    move-result v4

    invoke-direct {v5, v4}, Ljava/util/ArrayList;-><init>(I)V

    :goto_1
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v7, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_1

    const/16 v36, 0x0

    goto :goto_2

    :cond_1
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v36, v4

    :goto_2
    invoke-interface {v7, v8}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    invoke-static {v4}, LYo2;->f(I)LVu2;

    move-result-object v37

    invoke-interface {v7, v9}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v38, 0x0

    goto :goto_3

    :cond_2
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v38, v4

    :goto_3
    invoke-interface {v7, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_3

    const/16 v39, 0x0

    goto :goto_4

    :cond_3
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v39, v4

    :goto_4
    invoke-interface {v7, v11}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_4

    const/4 v4, 0x0

    goto :goto_5

    :cond_4
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v4

    :goto_5
    invoke-static {v4}, LsJ;->a([B)LsJ;

    move-result-object v40

    invoke-interface {v7, v12}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_5

    const/4 v4, 0x0

    goto :goto_6

    :cond_5
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v4

    :goto_6
    invoke-static {v4}, LsJ;->a([B)LsJ;

    move-result-object v41

    invoke-interface {v7, v13}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v42

    invoke-interface {v7, v14}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v44

    invoke-interface {v7, v15}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v46

    invoke-interface {v7, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v49

    invoke-interface {v7, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    invoke-static {v4}, LYo2;->c(I)I

    move-result v50

    invoke-interface {v7, v6}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v51

    invoke-interface {v7, v2}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v53

    move/from16 v4, v34

    invoke-interface {v7, v4}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v55

    move/from16 v34, v0

    move/from16 v0, v18

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v57

    move/from16 v18, v0

    move/from16 v0, v19

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v19

    if-eqz v19, :cond_6

    const/16 v59, 0x1

    :goto_7
    move/from16 v19, v0

    move/from16 v0, v20

    goto :goto_8

    :cond_6
    const/16 v59, 0x0

    goto :goto_7

    :goto_8
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v20

    invoke-static/range {v20 .. v20}, LYo2;->e(I)I

    move-result v60

    move/from16 v20, v0

    move/from16 v0, v21

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v61

    move/from16 v21, v0

    move/from16 v0, v22

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v62

    move/from16 v22, v0

    move/from16 v0, v23

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v63

    move/from16 v23, v0

    move/from16 v0, v24

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v65

    move/from16 v24, v0

    move/from16 v0, v25

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v66

    move/from16 v25, v0

    move/from16 v0, v26

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v26

    invoke-static/range {v26 .. v26}, LYo2;->d(I)I

    move-result v68

    move/from16 v26, v0

    move/from16 v0, v27

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v27

    if-eqz v27, :cond_7

    const/16 v69, 0x1

    :goto_9
    move/from16 v27, v0

    move/from16 v0, v28

    goto :goto_a

    :cond_7
    const/16 v69, 0x0

    goto :goto_9

    :goto_a
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v28

    if-eqz v28, :cond_8

    const/16 v70, 0x1

    :goto_b
    move/from16 v28, v0

    move/from16 v0, v29

    goto :goto_c

    :cond_8
    const/16 v70, 0x0

    goto :goto_b

    :goto_c
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    if-eqz v29, :cond_9

    const/16 v71, 0x1

    :goto_d
    move/from16 v29, v0

    move/from16 v0, v30

    goto :goto_e

    :cond_9
    const/16 v71, 0x0

    goto :goto_d

    :goto_e
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    if-eqz v30, :cond_a

    const/16 v72, 0x1

    :goto_f
    move/from16 v30, v0

    move/from16 v0, v31

    goto :goto_10

    :cond_a
    const/16 v72, 0x0

    goto :goto_f

    :goto_10
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v73

    move/from16 v31, v0

    move/from16 v0, v32

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v75

    move/from16 v32, v0

    move/from16 v0, v33

    invoke-interface {v7, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v33

    if-eqz v33, :cond_b

    const/16 v33, 0x0

    goto :goto_11

    :cond_b
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v33

    :goto_11
    invoke-static/range {v33 .. v33}, LYo2;->a([B)Ljava/util/LinkedHashSet;

    move-result-object v77

    new-instance v48, LpE;

    move-object/from16 v67, v48

    invoke-direct/range {v67 .. v77}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    move-object/from16 v48, v67

    new-instance v35, Lpv2;

    invoke-direct/range {v35 .. v66}, Lpv2;-><init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIIJII)V

    move/from16 v33, v0

    move-object/from16 v0, v35

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move/from16 v0, v34

    move/from16 v34, v4

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto :goto_13

    :cond_c
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_d

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_d
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    return-object v5

    :catchall_1
    move-exception v0

    :goto_12
    move-object/from16 v17, v4

    goto :goto_13

    :catchall_2
    move-exception v0

    move-object/from16 v16, v2

    goto :goto_12

    :goto_13
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_e

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_e
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    throw v0
.end method

.method public final f()Ljava/util/ArrayList;
    .locals 78

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    move-object v2, v0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-string v0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time"

    const/4 v3, 0x0

    invoke-static {v3, v0}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v4

    move-object/from16 v5, p0

    iget-object v0, v5, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-static {v0, v4, v3}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v6

    :try_start_0
    const-string v0, "id"

    invoke-static {v6, v0}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    const-string v7, "state"

    invoke-static {v6, v7}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    const-string v8, "worker_class_name"

    invoke-static {v6, v8}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    const-string v9, "input_merger_class_name"

    invoke-static {v6, v9}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    const-string v10, "input"

    invoke-static {v6, v10}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    const-string v11, "output"

    invoke-static {v6, v11}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    const-string v12, "initial_delay"

    invoke-static {v6, v12}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    const-string v13, "interval_duration"

    invoke-static {v6, v13}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v13

    const-string v14, "flex_duration"

    invoke-static {v6, v14}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v14

    const-string v15, "run_attempt_count"

    invoke-static {v6, v15}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v15

    const-string v1, "backoff_policy"

    invoke-static {v6, v1}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    const-string v3, "backoff_delay_duration"

    invoke-static {v6, v3}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    move-object/from16 v16, v2

    :try_start_1
    const-string v2, "last_enqueue_time"

    invoke-static {v6, v2}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v17, v4

    :try_start_2
    const-string v4, "minimum_retention_duration"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v5, "schedule_requested_at"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v18, v5

    const-string v5, "run_in_foreground"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v19, v5

    const-string v5, "out_of_quota_policy"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v20, v5

    const-string v5, "period_count"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v21, v5

    const-string v5, "generation"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v22, v5

    const-string v5, "next_schedule_time_override"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v23, v5

    const-string v5, "next_schedule_time_override_generation"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v24, v5

    const-string v5, "stop_reason"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v25, v5

    const-string v5, "required_network_type"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v26, v5

    const-string v5, "requires_charging"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v27, v5

    const-string v5, "requires_device_idle"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v28, v5

    const-string v5, "requires_battery_not_low"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v29, v5

    const-string v5, "requires_storage_not_low"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v30, v5

    const-string v5, "trigger_content_update_delay"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v31, v5

    const-string v5, "trigger_max_content_delay"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v32, v5

    const-string v5, "content_uri_triggers"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v33, v5

    new-instance v5, Ljava/util/ArrayList;

    move/from16 v34, v4

    invoke-interface {v6}, Landroid/database/Cursor;->getCount()I

    move-result v4

    invoke-direct {v5, v4}, Ljava/util/ArrayList;-><init>(I)V

    :goto_1
    invoke-interface {v6}, Landroid/database/Cursor;->moveToNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_1

    const/16 v36, 0x0

    goto :goto_2

    :cond_1
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v36, v4

    :goto_2
    invoke-interface {v6, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    invoke-static {v4}, LYo2;->f(I)LVu2;

    move-result-object v37

    invoke-interface {v6, v8}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v38, 0x0

    goto :goto_3

    :cond_2
    invoke-interface {v6, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v38, v4

    :goto_3
    invoke-interface {v6, v9}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_3

    const/16 v39, 0x0

    goto :goto_4

    :cond_3
    invoke-interface {v6, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v39, v4

    :goto_4
    invoke-interface {v6, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_4

    const/4 v4, 0x0

    goto :goto_5

    :cond_4
    invoke-interface {v6, v10}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v4

    :goto_5
    invoke-static {v4}, LsJ;->a([B)LsJ;

    move-result-object v40

    invoke-interface {v6, v11}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_5

    const/4 v4, 0x0

    goto :goto_6

    :cond_5
    invoke-interface {v6, v11}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v4

    :goto_6
    invoke-static {v4}, LsJ;->a([B)LsJ;

    move-result-object v41

    invoke-interface {v6, v12}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v42

    invoke-interface {v6, v13}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v44

    invoke-interface {v6, v14}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v46

    invoke-interface {v6, v15}, Landroid/database/Cursor;->getInt(I)I

    move-result v49

    invoke-interface {v6, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    invoke-static {v4}, LYo2;->c(I)I

    move-result v50

    invoke-interface {v6, v3}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v51

    invoke-interface {v6, v2}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v53

    move/from16 v4, v34

    invoke-interface {v6, v4}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v55

    move/from16 v34, v0

    move/from16 v0, v18

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v57

    move/from16 v18, v0

    move/from16 v0, v19

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v19

    const/16 v35, 0x1

    if-eqz v19, :cond_6

    move/from16 v59, v35

    :goto_7
    move/from16 v19, v0

    move/from16 v0, v20

    goto :goto_8

    :cond_6
    const/16 v59, 0x0

    goto :goto_7

    :goto_8
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v20

    invoke-static/range {v20 .. v20}, LYo2;->e(I)I

    move-result v60

    move/from16 v20, v0

    move/from16 v0, v21

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v61

    move/from16 v21, v0

    move/from16 v0, v22

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v62

    move/from16 v22, v0

    move/from16 v0, v23

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v63

    move/from16 v23, v0

    move/from16 v0, v24

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v65

    move/from16 v24, v0

    move/from16 v0, v25

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v66

    move/from16 v25, v0

    move/from16 v0, v26

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v26

    invoke-static/range {v26 .. v26}, LYo2;->d(I)I

    move-result v68

    move/from16 v26, v0

    move/from16 v0, v27

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v27

    if-eqz v27, :cond_7

    move/from16 v69, v35

    :goto_9
    move/from16 v27, v0

    move/from16 v0, v28

    goto :goto_a

    :cond_7
    const/16 v69, 0x0

    goto :goto_9

    :goto_a
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v28

    if-eqz v28, :cond_8

    move/from16 v70, v35

    :goto_b
    move/from16 v28, v0

    move/from16 v0, v29

    goto :goto_c

    :cond_8
    const/16 v70, 0x0

    goto :goto_b

    :goto_c
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    if-eqz v29, :cond_9

    move/from16 v71, v35

    :goto_d
    move/from16 v29, v0

    move/from16 v0, v30

    goto :goto_e

    :cond_9
    const/16 v71, 0x0

    goto :goto_d

    :goto_e
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    if-eqz v30, :cond_a

    move/from16 v72, v35

    :goto_f
    move/from16 v30, v0

    move/from16 v0, v31

    goto :goto_10

    :cond_a
    const/16 v72, 0x0

    goto :goto_f

    :goto_10
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v73

    move/from16 v31, v0

    move/from16 v0, v32

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v75

    move/from16 v32, v0

    move/from16 v0, v33

    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v33

    if-eqz v33, :cond_b

    const/16 v33, 0x0

    goto :goto_11

    :cond_b
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v33

    :goto_11
    invoke-static/range {v33 .. v33}, LYo2;->a([B)Ljava/util/LinkedHashSet;

    move-result-object v77

    new-instance v48, LpE;

    move-object/from16 v67, v48

    invoke-direct/range {v67 .. v77}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    move-object/from16 v48, v67

    new-instance v35, Lpv2;

    invoke-direct/range {v35 .. v66}, Lpv2;-><init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIIJII)V

    move/from16 v33, v0

    move-object/from16 v0, v35

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move/from16 v0, v34

    move/from16 v34, v4

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto :goto_13

    :cond_c
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_d

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_d
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    return-object v5

    :catchall_1
    move-exception v0

    :goto_12
    move-object/from16 v17, v4

    goto :goto_13

    :catchall_2
    move-exception v0

    move-object/from16 v16, v2

    goto :goto_12

    :goto_13
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_e

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_e
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    throw v0
.end method

.method public final g()Ljava/util/ArrayList;
    .locals 78

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    move-object v2, v0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-string v0, "SELECT * FROM workspec WHERE state=1"

    const/4 v3, 0x0

    invoke-static {v3, v0}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v4

    move-object/from16 v5, p0

    iget-object v0, v5, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-static {v0, v4, v3}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v6

    :try_start_0
    const-string v0, "id"

    invoke-static {v6, v0}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    const-string v7, "state"

    invoke-static {v6, v7}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    const-string v8, "worker_class_name"

    invoke-static {v6, v8}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    const-string v9, "input_merger_class_name"

    invoke-static {v6, v9}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    const-string v10, "input"

    invoke-static {v6, v10}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    const-string v11, "output"

    invoke-static {v6, v11}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    const-string v12, "initial_delay"

    invoke-static {v6, v12}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    const-string v13, "interval_duration"

    invoke-static {v6, v13}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v13

    const-string v14, "flex_duration"

    invoke-static {v6, v14}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v14

    const-string v15, "run_attempt_count"

    invoke-static {v6, v15}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v15

    const-string v1, "backoff_policy"

    invoke-static {v6, v1}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    const-string v3, "backoff_delay_duration"

    invoke-static {v6, v3}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    move-object/from16 v16, v2

    :try_start_1
    const-string v2, "last_enqueue_time"

    invoke-static {v6, v2}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v17, v4

    :try_start_2
    const-string v4, "minimum_retention_duration"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v5, "schedule_requested_at"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v18, v5

    const-string v5, "run_in_foreground"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v19, v5

    const-string v5, "out_of_quota_policy"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v20, v5

    const-string v5, "period_count"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v21, v5

    const-string v5, "generation"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v22, v5

    const-string v5, "next_schedule_time_override"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v23, v5

    const-string v5, "next_schedule_time_override_generation"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v24, v5

    const-string v5, "stop_reason"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v25, v5

    const-string v5, "required_network_type"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v26, v5

    const-string v5, "requires_charging"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v27, v5

    const-string v5, "requires_device_idle"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v28, v5

    const-string v5, "requires_battery_not_low"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v29, v5

    const-string v5, "requires_storage_not_low"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v30, v5

    const-string v5, "trigger_content_update_delay"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v31, v5

    const-string v5, "trigger_max_content_delay"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v32, v5

    const-string v5, "content_uri_triggers"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v33, v5

    new-instance v5, Ljava/util/ArrayList;

    move/from16 v34, v4

    invoke-interface {v6}, Landroid/database/Cursor;->getCount()I

    move-result v4

    invoke-direct {v5, v4}, Ljava/util/ArrayList;-><init>(I)V

    :goto_1
    invoke-interface {v6}, Landroid/database/Cursor;->moveToNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_1

    const/16 v36, 0x0

    goto :goto_2

    :cond_1
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v36, v4

    :goto_2
    invoke-interface {v6, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    invoke-static {v4}, LYo2;->f(I)LVu2;

    move-result-object v37

    invoke-interface {v6, v8}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v38, 0x0

    goto :goto_3

    :cond_2
    invoke-interface {v6, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v38, v4

    :goto_3
    invoke-interface {v6, v9}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_3

    const/16 v39, 0x0

    goto :goto_4

    :cond_3
    invoke-interface {v6, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v39, v4

    :goto_4
    invoke-interface {v6, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_4

    const/4 v4, 0x0

    goto :goto_5

    :cond_4
    invoke-interface {v6, v10}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v4

    :goto_5
    invoke-static {v4}, LsJ;->a([B)LsJ;

    move-result-object v40

    invoke-interface {v6, v11}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_5

    const/4 v4, 0x0

    goto :goto_6

    :cond_5
    invoke-interface {v6, v11}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v4

    :goto_6
    invoke-static {v4}, LsJ;->a([B)LsJ;

    move-result-object v41

    invoke-interface {v6, v12}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v42

    invoke-interface {v6, v13}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v44

    invoke-interface {v6, v14}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v46

    invoke-interface {v6, v15}, Landroid/database/Cursor;->getInt(I)I

    move-result v49

    invoke-interface {v6, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    invoke-static {v4}, LYo2;->c(I)I

    move-result v50

    invoke-interface {v6, v3}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v51

    invoke-interface {v6, v2}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v53

    move/from16 v4, v34

    invoke-interface {v6, v4}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v55

    move/from16 v34, v0

    move/from16 v0, v18

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v57

    move/from16 v18, v0

    move/from16 v0, v19

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v19

    const/16 v35, 0x1

    if-eqz v19, :cond_6

    move/from16 v59, v35

    :goto_7
    move/from16 v19, v0

    move/from16 v0, v20

    goto :goto_8

    :cond_6
    const/16 v59, 0x0

    goto :goto_7

    :goto_8
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v20

    invoke-static/range {v20 .. v20}, LYo2;->e(I)I

    move-result v60

    move/from16 v20, v0

    move/from16 v0, v21

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v61

    move/from16 v21, v0

    move/from16 v0, v22

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v62

    move/from16 v22, v0

    move/from16 v0, v23

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v63

    move/from16 v23, v0

    move/from16 v0, v24

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v65

    move/from16 v24, v0

    move/from16 v0, v25

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v66

    move/from16 v25, v0

    move/from16 v0, v26

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v26

    invoke-static/range {v26 .. v26}, LYo2;->d(I)I

    move-result v68

    move/from16 v26, v0

    move/from16 v0, v27

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v27

    if-eqz v27, :cond_7

    move/from16 v69, v35

    :goto_9
    move/from16 v27, v0

    move/from16 v0, v28

    goto :goto_a

    :cond_7
    const/16 v69, 0x0

    goto :goto_9

    :goto_a
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v28

    if-eqz v28, :cond_8

    move/from16 v70, v35

    :goto_b
    move/from16 v28, v0

    move/from16 v0, v29

    goto :goto_c

    :cond_8
    const/16 v70, 0x0

    goto :goto_b

    :goto_c
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    if-eqz v29, :cond_9

    move/from16 v71, v35

    :goto_d
    move/from16 v29, v0

    move/from16 v0, v30

    goto :goto_e

    :cond_9
    const/16 v71, 0x0

    goto :goto_d

    :goto_e
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    if-eqz v30, :cond_a

    move/from16 v72, v35

    :goto_f
    move/from16 v30, v0

    move/from16 v0, v31

    goto :goto_10

    :cond_a
    const/16 v72, 0x0

    goto :goto_f

    :goto_10
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v73

    move/from16 v31, v0

    move/from16 v0, v32

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v75

    move/from16 v32, v0

    move/from16 v0, v33

    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v33

    if-eqz v33, :cond_b

    const/16 v33, 0x0

    goto :goto_11

    :cond_b
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v33

    :goto_11
    invoke-static/range {v33 .. v33}, LYo2;->a([B)Ljava/util/LinkedHashSet;

    move-result-object v77

    new-instance v48, LpE;

    move-object/from16 v67, v48

    invoke-direct/range {v67 .. v77}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    move-object/from16 v48, v67

    new-instance v35, Lpv2;

    invoke-direct/range {v35 .. v66}, Lpv2;-><init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIIJII)V

    move/from16 v33, v0

    move-object/from16 v0, v35

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move/from16 v0, v34

    move/from16 v34, v4

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto :goto_13

    :cond_c
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_d

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_d
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    return-object v5

    :catchall_1
    move-exception v0

    :goto_12
    move-object/from16 v17, v4

    goto :goto_13

    :catchall_2
    move-exception v0

    move-object/from16 v16, v2

    goto :goto_12

    :goto_13
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_e

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_e
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    throw v0
.end method

.method public final h()Ljava/util/ArrayList;
    .locals 78

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    move-object v2, v0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-string v0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1"

    const/4 v3, 0x0

    invoke-static {v3, v0}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v4

    move-object/from16 v5, p0

    iget-object v0, v5, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-static {v0, v4, v3}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v6

    :try_start_0
    const-string v0, "id"

    invoke-static {v6, v0}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    const-string v7, "state"

    invoke-static {v6, v7}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    const-string v8, "worker_class_name"

    invoke-static {v6, v8}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    const-string v9, "input_merger_class_name"

    invoke-static {v6, v9}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    const-string v10, "input"

    invoke-static {v6, v10}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    const-string v11, "output"

    invoke-static {v6, v11}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    const-string v12, "initial_delay"

    invoke-static {v6, v12}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    const-string v13, "interval_duration"

    invoke-static {v6, v13}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v13

    const-string v14, "flex_duration"

    invoke-static {v6, v14}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v14

    const-string v15, "run_attempt_count"

    invoke-static {v6, v15}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v15

    const-string v1, "backoff_policy"

    invoke-static {v6, v1}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    const-string v3, "backoff_delay_duration"

    invoke-static {v6, v3}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    move-object/from16 v16, v2

    :try_start_1
    const-string v2, "last_enqueue_time"

    invoke-static {v6, v2}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v17, v4

    :try_start_2
    const-string v4, "minimum_retention_duration"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v5, "schedule_requested_at"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v18, v5

    const-string v5, "run_in_foreground"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v19, v5

    const-string v5, "out_of_quota_policy"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v20, v5

    const-string v5, "period_count"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v21, v5

    const-string v5, "generation"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v22, v5

    const-string v5, "next_schedule_time_override"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v23, v5

    const-string v5, "next_schedule_time_override_generation"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v24, v5

    const-string v5, "stop_reason"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v25, v5

    const-string v5, "required_network_type"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v26, v5

    const-string v5, "requires_charging"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v27, v5

    const-string v5, "requires_device_idle"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v28, v5

    const-string v5, "requires_battery_not_low"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v29, v5

    const-string v5, "requires_storage_not_low"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v30, v5

    const-string v5, "trigger_content_update_delay"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v31, v5

    const-string v5, "trigger_max_content_delay"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v32, v5

    const-string v5, "content_uri_triggers"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v33, v5

    new-instance v5, Ljava/util/ArrayList;

    move/from16 v34, v4

    invoke-interface {v6}, Landroid/database/Cursor;->getCount()I

    move-result v4

    invoke-direct {v5, v4}, Ljava/util/ArrayList;-><init>(I)V

    :goto_1
    invoke-interface {v6}, Landroid/database/Cursor;->moveToNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_1

    const/16 v36, 0x0

    goto :goto_2

    :cond_1
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v36, v4

    :goto_2
    invoke-interface {v6, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    invoke-static {v4}, LYo2;->f(I)LVu2;

    move-result-object v37

    invoke-interface {v6, v8}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v38, 0x0

    goto :goto_3

    :cond_2
    invoke-interface {v6, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v38, v4

    :goto_3
    invoke-interface {v6, v9}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_3

    const/16 v39, 0x0

    goto :goto_4

    :cond_3
    invoke-interface {v6, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v39, v4

    :goto_4
    invoke-interface {v6, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_4

    const/4 v4, 0x0

    goto :goto_5

    :cond_4
    invoke-interface {v6, v10}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v4

    :goto_5
    invoke-static {v4}, LsJ;->a([B)LsJ;

    move-result-object v40

    invoke-interface {v6, v11}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_5

    const/4 v4, 0x0

    goto :goto_6

    :cond_5
    invoke-interface {v6, v11}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v4

    :goto_6
    invoke-static {v4}, LsJ;->a([B)LsJ;

    move-result-object v41

    invoke-interface {v6, v12}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v42

    invoke-interface {v6, v13}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v44

    invoke-interface {v6, v14}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v46

    invoke-interface {v6, v15}, Landroid/database/Cursor;->getInt(I)I

    move-result v49

    invoke-interface {v6, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    invoke-static {v4}, LYo2;->c(I)I

    move-result v50

    invoke-interface {v6, v3}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v51

    invoke-interface {v6, v2}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v53

    move/from16 v4, v34

    invoke-interface {v6, v4}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v55

    move/from16 v34, v0

    move/from16 v0, v18

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v57

    move/from16 v18, v0

    move/from16 v0, v19

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v19

    const/16 v35, 0x1

    if-eqz v19, :cond_6

    move/from16 v59, v35

    :goto_7
    move/from16 v19, v0

    move/from16 v0, v20

    goto :goto_8

    :cond_6
    const/16 v59, 0x0

    goto :goto_7

    :goto_8
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v20

    invoke-static/range {v20 .. v20}, LYo2;->e(I)I

    move-result v60

    move/from16 v20, v0

    move/from16 v0, v21

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v61

    move/from16 v21, v0

    move/from16 v0, v22

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v62

    move/from16 v22, v0

    move/from16 v0, v23

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v63

    move/from16 v23, v0

    move/from16 v0, v24

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v65

    move/from16 v24, v0

    move/from16 v0, v25

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v66

    move/from16 v25, v0

    move/from16 v0, v26

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v26

    invoke-static/range {v26 .. v26}, LYo2;->d(I)I

    move-result v68

    move/from16 v26, v0

    move/from16 v0, v27

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v27

    if-eqz v27, :cond_7

    move/from16 v69, v35

    :goto_9
    move/from16 v27, v0

    move/from16 v0, v28

    goto :goto_a

    :cond_7
    const/16 v69, 0x0

    goto :goto_9

    :goto_a
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v28

    if-eqz v28, :cond_8

    move/from16 v70, v35

    :goto_b
    move/from16 v28, v0

    move/from16 v0, v29

    goto :goto_c

    :cond_8
    const/16 v70, 0x0

    goto :goto_b

    :goto_c
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    if-eqz v29, :cond_9

    move/from16 v71, v35

    :goto_d
    move/from16 v29, v0

    move/from16 v0, v30

    goto :goto_e

    :cond_9
    const/16 v71, 0x0

    goto :goto_d

    :goto_e
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    if-eqz v30, :cond_a

    move/from16 v72, v35

    :goto_f
    move/from16 v30, v0

    move/from16 v0, v31

    goto :goto_10

    :cond_a
    const/16 v72, 0x0

    goto :goto_f

    :goto_10
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v73

    move/from16 v31, v0

    move/from16 v0, v32

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v75

    move/from16 v32, v0

    move/from16 v0, v33

    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v33

    if-eqz v33, :cond_b

    const/16 v33, 0x0

    goto :goto_11

    :cond_b
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v33

    :goto_11
    invoke-static/range {v33 .. v33}, LYo2;->a([B)Ljava/util/LinkedHashSet;

    move-result-object v77

    new-instance v48, LpE;

    move-object/from16 v67, v48

    invoke-direct/range {v67 .. v77}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    move-object/from16 v48, v67

    new-instance v35, Lpv2;

    invoke-direct/range {v35 .. v66}, Lpv2;-><init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIIJII)V

    move/from16 v33, v0

    move-object/from16 v0, v35

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move/from16 v0, v34

    move/from16 v34, v4

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto :goto_13

    :cond_c
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_d

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_d
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    return-object v5

    :catchall_1
    move-exception v0

    :goto_12
    move-object/from16 v17, v4

    goto :goto_13

    :catchall_2
    move-exception v0

    move-object/from16 v16, v2

    goto :goto_12

    :goto_13
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_e

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_e
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    throw v0
.end method

.method public final i(Ljava/lang/String;)LVu2;
    .locals 5

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    const-string v2, "SELECT state FROM workspec WHERE id=?"

    const/4 v3, 0x1

    invoke-static {v3, v2}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v2

    if-nez p1, :cond_1

    invoke-virtual {v2, v3}, LwJ1;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-virtual {v2, v3, p1}, LwJ1;->J(ILjava/lang/String;)V

    :goto_1
    iget-object p1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {p1}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 v3, 0x0

    invoke-static {p1, v2, v3}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {p1, v3}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_2

    move-object v3, v1

    goto :goto_2

    :cond_2
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    :goto_2
    if-nez v3, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v1}, LYo2;->f(I)LVu2;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v1

    goto :goto_4

    :cond_4
    :goto_3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    if-eqz v0, :cond_5

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_5
    invoke-virtual {v2}, LwJ1;->release()V

    return-object v1

    :goto_4
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    if-eqz v0, :cond_6

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_6
    invoke-virtual {v2}, LwJ1;->release()V

    throw v1
.end method

.method public final j(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 6

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    const-string v2, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    const/4 v3, 0x1

    invoke-static {v3, v2}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v2

    if-nez p1, :cond_1

    invoke-virtual {v2, v3}, LwJ1;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-virtual {v2, v3, p1}, LwJ1;->J(ILjava/lang/String;)V

    :goto_1
    iget-object p1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {p1}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 v3, 0x0

    invoke-static {p1, v2, v3}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    new-instance v4, Ljava/util/ArrayList;

    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    :goto_2
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {p1, v3}, Landroid/database/Cursor;->isNull(I)Z

    move-result v5

    if-eqz v5, :cond_2

    move-object v5, v1

    goto :goto_3

    :cond_2
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v5

    :goto_3
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v1

    goto :goto_4

    :cond_3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2}, LwJ1;->release()V

    return-object v4

    :goto_4
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    if-eqz v0, :cond_5

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_5
    invoke-virtual {v2}, LwJ1;->release()V

    throw v1
.end method

.method public final k(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 6

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    const-string v2, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)"

    const/4 v3, 0x1

    invoke-static {v3, v2}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v2

    invoke-virtual {v2, v3, p1}, LwJ1;->J(ILjava/lang/String;)V

    iget-object p1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {p1}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 v3, 0x0

    invoke-static {p1, v2, v3}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    new-instance v4, Ljava/util/ArrayList;

    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {p1, v3}, Landroid/database/Cursor;->isNull(I)Z

    move-result v5

    if-eqz v5, :cond_1

    move-object v5, v1

    goto :goto_2

    :cond_1
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v5

    :goto_2
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_3

    :cond_2
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v2}, LwJ1;->release()V

    return-object v4

    :goto_3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2}, LwJ1;->release()V

    throw v1
.end method

.method public final l(Ljava/lang/String;)Lpv2;
    .locals 76

    move-object/from16 v0, p1

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v3, "db.sql.room"

    const-string v4, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v1, v3, v4}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v3, "SELECT * FROM workspec WHERE id=?"

    const/4 v4, 0x1

    invoke-static {v4, v3}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v3

    if-nez v0, :cond_1

    invoke-virtual {v3, v4}, LwJ1;->a0(I)V

    :goto_1
    move-object/from16 v5, p0

    goto :goto_2

    :cond_1
    invoke-virtual {v3, v4, v0}, LwJ1;->J(ILjava/lang/String;)V

    goto :goto_1

    :goto_2
    iget-object v0, v5, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 v6, 0x0

    invoke-static {v0, v3, v6}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v7

    :try_start_0
    const-string v0, "id"

    invoke-static {v7, v0}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    const-string v8, "state"

    invoke-static {v7, v8}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    const-string v9, "worker_class_name"

    invoke-static {v7, v9}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    const-string v10, "input_merger_class_name"

    invoke-static {v7, v10}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    const-string v11, "input"

    invoke-static {v7, v11}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    const-string v12, "output"

    invoke-static {v7, v12}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    const-string v13, "initial_delay"

    invoke-static {v7, v13}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v13

    const-string v14, "interval_duration"

    invoke-static {v7, v14}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v14

    const-string v15, "flex_duration"

    invoke-static {v7, v15}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v15

    const-string v2, "run_attempt_count"

    invoke-static {v7, v2}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v2

    const-string v4, "backoff_policy"

    invoke-static {v7, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    const-string v6, "backoff_delay_duration"

    invoke-static {v7, v6}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    move-object/from16 v16, v1

    :try_start_1
    const-string v1, "last_enqueue_time"

    invoke-static {v7, v1}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v17, v3

    :try_start_2
    const-string v3, "minimum_retention_duration"

    invoke-static {v7, v3}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    const-string v5, "schedule_requested_at"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v18, v5

    const-string v5, "run_in_foreground"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v19, v5

    const-string v5, "out_of_quota_policy"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v20, v5

    const-string v5, "period_count"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v21, v5

    const-string v5, "generation"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v22, v5

    const-string v5, "next_schedule_time_override"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v23, v5

    const-string v5, "next_schedule_time_override_generation"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v24, v5

    const-string v5, "stop_reason"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v25, v5

    const-string v5, "required_network_type"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v26, v5

    const-string v5, "requires_charging"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v27, v5

    const-string v5, "requires_device_idle"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v28, v5

    const-string v5, "requires_battery_not_low"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v29, v5

    const-string v5, "requires_storage_not_low"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v30, v5

    const-string v5, "trigger_content_update_delay"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v31, v5

    const-string v5, "trigger_max_content_delay"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    move/from16 v32, v5

    const-string v5, "content_uri_triggers"

    invoke-static {v7, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v33

    if-eqz v33, :cond_d

    invoke-interface {v7, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v33

    if-eqz v33, :cond_2

    const/16 v34, 0x0

    goto :goto_3

    :cond_2
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v34, v0

    :goto_3
    invoke-interface {v7, v8}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    invoke-static {v0}, LYo2;->f(I)LVu2;

    move-result-object v35

    invoke-interface {v7, v9}, Landroid/database/Cursor;->isNull(I)Z

    move-result v0

    if-eqz v0, :cond_3

    const/16 v36, 0x0

    goto :goto_4

    :cond_3
    invoke-interface {v7, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v36, v0

    :goto_4
    invoke-interface {v7, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v0

    if-eqz v0, :cond_4

    const/16 v37, 0x0

    goto :goto_5

    :cond_4
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v37, v0

    :goto_5
    invoke-interface {v7, v11}, Landroid/database/Cursor;->isNull(I)Z

    move-result v0

    if-eqz v0, :cond_5

    const/4 v0, 0x0

    goto :goto_6

    :cond_5
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v0

    :goto_6
    invoke-static {v0}, LsJ;->a([B)LsJ;

    move-result-object v38

    invoke-interface {v7, v12}, Landroid/database/Cursor;->isNull(I)Z

    move-result v0

    if-eqz v0, :cond_6

    const/4 v0, 0x0

    goto :goto_7

    :cond_6
    invoke-interface {v7, v12}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v0

    :goto_7
    invoke-static {v0}, LsJ;->a([B)LsJ;

    move-result-object v39

    invoke-interface {v7, v13}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v40

    invoke-interface {v7, v14}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v42

    invoke-interface {v7, v15}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v44

    invoke-interface {v7, v2}, Landroid/database/Cursor;->getInt(I)I

    move-result v47

    invoke-interface {v7, v4}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    invoke-static {v0}, LYo2;->c(I)I

    move-result v48

    invoke-interface {v7, v6}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v49

    invoke-interface {v7, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v51

    invoke-interface {v7, v3}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v53

    move/from16 v0, v18

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v55

    move/from16 v0, v19

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    if-eqz v0, :cond_7

    const/16 v57, 0x1

    :goto_8
    move/from16 v0, v20

    goto :goto_9

    :cond_7
    const/16 v57, 0x0

    goto :goto_8

    :goto_9
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    invoke-static {v0}, LYo2;->e(I)I

    move-result v58

    move/from16 v0, v21

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v59

    move/from16 v0, v22

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v60

    move/from16 v0, v23

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v61

    move/from16 v0, v24

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v63

    move/from16 v0, v25

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v64

    move/from16 v0, v26

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    invoke-static {v0}, LYo2;->d(I)I

    move-result v66

    move/from16 v0, v27

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    if-eqz v0, :cond_8

    const/16 v67, 0x1

    :goto_a
    move/from16 v0, v28

    goto :goto_b

    :cond_8
    const/16 v67, 0x0

    goto :goto_a

    :goto_b
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    if-eqz v0, :cond_9

    const/16 v68, 0x1

    :goto_c
    move/from16 v0, v29

    goto :goto_d

    :cond_9
    const/16 v68, 0x0

    goto :goto_c

    :goto_d
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    if-eqz v0, :cond_a

    const/16 v69, 0x1

    :goto_e
    move/from16 v0, v30

    goto :goto_f

    :cond_a
    const/16 v69, 0x0

    goto :goto_e

    :goto_f
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    if-eqz v0, :cond_b

    const/16 v70, 0x1

    :goto_10
    move/from16 v0, v31

    goto :goto_11

    :cond_b
    const/16 v70, 0x0

    goto :goto_10

    :goto_11
    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v71

    move/from16 v0, v32

    invoke-interface {v7, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v73

    invoke-interface {v7, v5}, Landroid/database/Cursor;->isNull(I)Z

    move-result v0

    if-eqz v0, :cond_c

    const/4 v2, 0x0

    goto :goto_12

    :cond_c
    invoke-interface {v7, v5}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v2

    :goto_12
    invoke-static {v2}, LYo2;->a([B)Ljava/util/LinkedHashSet;

    move-result-object v75

    new-instance v46, LpE;

    move-object/from16 v65, v46

    invoke-direct/range {v65 .. v75}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    move-object/from16 v46, v65

    new-instance v33, Lpv2;

    invoke-direct/range {v33 .. v64}, Lpv2;-><init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIIJII)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object/from16 v2, v33

    goto :goto_13

    :catchall_0
    move-exception v0

    goto :goto_15

    :cond_d
    const/4 v2, 0x0

    :goto_13
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_e

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_e
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    return-object v2

    :catchall_1
    move-exception v0

    :goto_14
    move-object/from16 v17, v3

    goto :goto_15

    :catchall_2
    move-exception v0

    move-object/from16 v16, v1

    goto :goto_14

    :goto_15
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    if-eqz v16, :cond_f

    invoke-interface/range {v16 .. v16}, Lio/sentry/p0;->e()V

    :cond_f
    invoke-virtual/range {v17 .. v17}, LwJ1;->release()V

    throw v0
.end method

.method public final m(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 10

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    const-string v2, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    const/4 v3, 0x1

    invoke-static {v3, v2}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v2

    if-nez p1, :cond_1

    invoke-virtual {v2, v3}, LwJ1;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-virtual {v2, v3, p1}, LwJ1;->J(ILjava/lang/String;)V

    :goto_1
    iget-object p1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {p1}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 v4, 0x0

    invoke-static {p1, v2, v4}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    new-instance v5, Ljava/util/ArrayList;

    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    :goto_2
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {p1, v4}, Landroid/database/Cursor;->isNull(I)Z

    move-result v6

    if-eqz v6, :cond_2

    move-object v6, v1

    goto :goto_3

    :cond_2
    invoke-interface {p1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v6

    :goto_3
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v7

    invoke-static {v7}, LYo2;->f(I)LVu2;

    move-result-object v7

    new-instance v8, Lnv2;

    const-string v9, "id"

    invoke-static {v6, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    iput-object v6, v8, Lnv2;->a:Ljava/lang/String;

    iput-object v7, v8, Lnv2;->b:LVu2;

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v1

    goto :goto_4

    :cond_3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2}, LwJ1;->release()V

    return-object v5

    :goto_4
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    if-eqz v0, :cond_5

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_5
    invoke-virtual {v2}, LwJ1;->release()V

    throw v1
.end method

.method public final n()Z
    .locals 5

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.room"

    const-string v2, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"

    const/4 v2, 0x0

    invoke-static {v2, v1}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v1

    iget-object v3, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v3}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-static {v3, v1, v2}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v3

    :try_start_0
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3, v2}, Landroid/database/Cursor;->getInt(I)I

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v4, :cond_1

    const/4 v2, 0x1

    goto :goto_1

    :catchall_0
    move-exception v2

    goto :goto_2

    :cond_1
    :goto_1
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    if-eqz v0, :cond_2

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_2
    invoke-virtual {v1}, LwJ1;->release()V

    return v2

    :goto_2
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v1}, LwJ1;->release()V

    throw v2
.end method

.method public final o(Ljava/lang/String;)V
    .locals 5

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.room"

    const-string v2, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v2, p0, Lsv2;->f:LK42;

    invoke-virtual {v2}, LG;->a()LA32;

    move-result-object v3

    const/4 v4, 0x1

    if-nez p1, :cond_1

    invoke-interface {v3, v4}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v3, v4, p1}, Ly32;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v0, :cond_2

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    return-void

    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    throw p1
.end method

.method public final p(Ljava/lang/String;)I
    .locals 5

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.room"

    const-string v2, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v2, p0, Lsv2;->i:LK42;

    invoke-virtual {v2}, LG;->a()LA32;

    move-result-object v3

    const/4 v4, 0x1

    if-nez p1, :cond_1

    invoke-interface {v3, v4}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v3, v4, p1}, Ly32;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    move-result p1

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v0, :cond_2

    sget-object v4, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, v4}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    return p1

    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    throw p1
.end method

.method public final q(Ljava/lang/String;J)I
    .locals 5

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.room"

    const-string v2, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v2, p0, Lsv2;->l:LK42;

    invoke-virtual {v2}, LG;->a()LA32;

    move-result-object v3

    const/4 v4, 0x1

    invoke-interface {v3, v4, p2, p3}, Ly32;->R(IJ)V

    const/4 p2, 0x2

    if-nez p1, :cond_1

    invoke-interface {v3, p2}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v3, p2, p1}, Ly32;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    move-result p1

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v0, :cond_2

    sget-object p2, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, p2}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    return p1

    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    throw p1
.end method

.method public final r(ILjava/lang/String;)V
    .locals 6

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.room"

    const-string v2, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v2, p0, Lsv2;->k:LK42;

    invoke-virtual {v2}, LG;->a()LA32;

    move-result-object v3

    const/4 v4, 0x1

    if-nez p2, :cond_1

    invoke-interface {v3, v4}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v3, v4, p2}, Ly32;->J(ILjava/lang/String;)V

    :goto_1
    const/4 p2, 0x2

    int-to-long v4, p1

    invoke-interface {v3, p2, v4, v5}, Ly32;->R(IJ)V

    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v0, :cond_2

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    return-void

    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    throw p1
.end method

.method public final s(Ljava/lang/String;)I
    .locals 5

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.room"

    const-string v2, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v2, p0, Lsv2;->j:LK42;

    invoke-virtual {v2}, LG;->a()LA32;

    move-result-object v3

    const/4 v4, 0x1

    if-nez p1, :cond_1

    invoke-interface {v3, v4}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v3, v4, p1}, Ly32;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    move-result p1

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v0, :cond_2

    sget-object v4, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, v4}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    return p1

    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    throw p1
.end method

.method public final t(Ljava/lang/String;J)V
    .locals 5

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.room"

    const-string v2, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v2, p0, Lsv2;->h:LK42;

    invoke-virtual {v2}, LG;->a()LA32;

    move-result-object v3

    const/4 v4, 0x1

    invoke-interface {v3, v4, p2, p3}, Ly32;->R(IJ)V

    const/4 p2, 0x2

    if-nez p1, :cond_1

    invoke-interface {v3, p2}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v3, p2, p1}, Ly32;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v0, :cond_2

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    return-void

    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    throw p1
.end method

.method public final u(Ljava/lang/String;LsJ;)V
    .locals 5

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.room"

    const-string v2, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v2, p0, Lsv2;->g:LK42;

    invoke-virtual {v2}, LG;->a()LA32;

    move-result-object v3

    invoke-static {p2}, LsJ;->e(LsJ;)[B

    move-result-object p2

    const/4 v4, 0x1

    if-nez p2, :cond_1

    invoke-interface {v3, v4}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v3, v4, p2}, Ly32;->T(I[B)V

    :goto_1
    const/4 p2, 0x2

    if-nez p1, :cond_2

    invoke-interface {v3, p2}, Ly32;->a0(I)V

    goto :goto_2

    :cond_2
    invoke-interface {v3, p2, p1}, Ly32;->J(ILjava/lang/String;)V

    :goto_2
    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v0, :cond_3

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_3
    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    return-void

    :goto_4
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_5

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_5
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    throw p1
.end method

.method public final v(LVu2;Ljava/lang/String;)I
    .locals 6

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.room"

    const-string v2, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v2, p0, Lsv2;->d:LK42;

    invoke-virtual {v2}, LG;->a()LA32;

    move-result-object v3

    invoke-static {p1}, LYo2;->h(LVu2;)I

    move-result p1

    int-to-long v4, p1

    const/4 p1, 0x1

    invoke-interface {v3, p1, v4, v5}, Ly32;->R(IJ)V

    const/4 p1, 0x2

    if-nez p2, :cond_1

    invoke-interface {v3, p1}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v3, p1, p2}, Ly32;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    move-result p1

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v0, :cond_2

    sget-object p2, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, p2}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    return p1

    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    throw p1
.end method

.method public final w(ILjava/lang/String;)V
    .locals 7

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.room"

    const-string v2, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    iget-object v2, p0, Lsv2;->n:LK42;

    invoke-virtual {v2}, LG;->a()LA32;

    move-result-object v3

    const/4 v4, 0x1

    int-to-long v5, p1

    invoke-interface {v3, v4, v5, v6}, Ly32;->R(IJ)V

    const/4 p1, 0x2

    if-nez p2, :cond_1

    invoke-interface {v3, p1}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v3, p1, p2}, Ly32;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v0, :cond_2

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    return-void

    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2, v3}, LG;->l(LA32;)V

    throw p1
.end method
