.class public final LQ02;
.super Liu;
.source "SourceFile"


# instance fields
.field public final synthetic c:I

.field public final synthetic d:LZu2;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LZu2;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, LQ02;->c:I

    iput-object p1, p0, LQ02;->d:LZu2;

    iput-object p2, p0, LQ02;->e:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Liu;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final c()Ljava/util/List;
    .locals 45

    move-object/from16 v1, p0

    iget v0, v1, LQ02;->c:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, LQ02;->d:LZu2;

    iget-object v0, v0, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v0

    check-cast v0, Lsv2;

    iget-object v2, v0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    const-string v5, "db.sql.room"

    const-string v6, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v3, v5, v6}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v3

    goto :goto_0

    :cond_0
    move-object v3, v4

    :goto_0
    const-string v5, "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    const/4 v6, 0x1

    invoke-static {v6, v5}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v5

    iget-object v7, v1, LQ02;->e:Ljava/lang/String;

    if-nez v7, :cond_1

    invoke-virtual {v5, v6}, LwJ1;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-virtual {v5, v6, v7}, LwJ1;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v2}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v2}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-static {v2, v5, v6}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    new-instance v9, Ljava/util/HashMap;

    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    :cond_2
    :goto_2
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    move-result v10

    const/4 v11, 0x0

    if-eqz v10, :cond_4

    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/ArrayList;

    if-nez v12, :cond_3

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v8, v10, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :catchall_0
    move-exception v0

    goto/16 :goto_c

    :cond_3
    :goto_3
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/ArrayList;

    if-nez v11, :cond_2

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v9, v10, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_4
    const/4 v10, -0x1

    invoke-interface {v7, v10}, Landroid/database/Cursor;->moveToPosition(I)Z

    invoke-virtual {v0, v8}, Lsv2;->b(Ljava/util/HashMap;)V

    invoke-virtual {v0, v9}, Lsv2;->a(Ljava/util/HashMap;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {v7}, Landroid/database/Cursor;->getCount()I

    move-result v10

    invoke-direct {v0, v10}, Ljava/util/ArrayList;-><init>(I)V

    :goto_4
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    move-result v10

    if-eqz v10, :cond_e

    invoke-interface {v7, v11}, Landroid/database/Cursor;->isNull(I)Z

    move-result v10

    if-eqz v10, :cond_5

    move-object v13, v4

    goto :goto_5

    :cond_5
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v10

    move-object v13, v10

    :goto_5
    invoke-interface {v7, v6}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    invoke-static {v10}, LYo2;->f(I)LVu2;

    move-result-object v14

    const/4 v10, 0x2

    invoke-interface {v7, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v12

    if-eqz v12, :cond_6

    move-object v10, v4

    goto :goto_6

    :cond_6
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v10

    :goto_6
    invoke-static {v10}, LsJ;->a([B)LsJ;

    move-result-object v15

    const/4 v10, 0x3

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v23

    const/4 v10, 0x4

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    const/16 v10, 0xd

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v16

    const/16 v10, 0xe

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v18

    const/16 v10, 0xf

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v20

    const/16 v10, 0x10

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    invoke-static {v10}, LYo2;->c(I)I

    move-result v24

    const/16 v10, 0x11

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v25

    const/16 v10, 0x12

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v27

    const/16 v10, 0x13

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    const/16 v10, 0x14

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v31

    const/16 v10, 0x15

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v33

    const/4 v10, 0x5

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    invoke-static {v10}, LYo2;->d(I)I

    move-result v35

    const/4 v10, 0x6

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    if-eqz v10, :cond_7

    move/from16 v36, v6

    goto :goto_7

    :cond_7
    move/from16 v36, v11

    :goto_7
    const/4 v10, 0x7

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    if-eqz v10, :cond_8

    move/from16 v37, v6

    goto :goto_8

    :cond_8
    move/from16 v37, v11

    :goto_8
    const/16 v10, 0x8

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    if-eqz v10, :cond_9

    move/from16 v38, v6

    goto :goto_9

    :cond_9
    move/from16 v38, v11

    :goto_9
    const/16 v10, 0x9

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    if-eqz v10, :cond_a

    move/from16 v39, v6

    goto :goto_a

    :cond_a
    move/from16 v39, v11

    :goto_a
    const/16 v10, 0xa

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v40

    const/16 v10, 0xb

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v42

    const/16 v10, 0xc

    invoke-interface {v7, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v12

    if-eqz v12, :cond_b

    move-object v10, v4

    goto :goto_b

    :cond_b
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v10

    :goto_b
    invoke-static {v10}, LYo2;->a([B)Ljava/util/LinkedHashSet;

    move-result-object v44

    new-instance v34, LpE;

    invoke-direct/range {v34 .. v44}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/ArrayList;

    if-nez v10, :cond_c

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    :cond_c
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v9, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/ArrayList;

    if-nez v12, :cond_d

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    :cond_d
    move-object/from16 v35, v12

    new-instance v12, Lov2;

    move-object/from16 v22, v34

    move-object/from16 v34, v10

    invoke-direct/range {v12 .. v35}, Lov2;-><init>(Ljava/lang/String;LVu2;LsJ;JJJLpE;IIJJIIJILjava/util/ArrayList;Ljava/util/ArrayList;)V

    invoke-virtual {v0, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :cond_e
    invoke-virtual {v2}, LuJ1;->setTransactionSuccessful()V

    if-eqz v3, :cond_f

    sget-object v4, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v3, v4}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_f
    :try_start_2
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    invoke-virtual {v5}, LwJ1;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-virtual {v2}, LuJ1;->endTransaction()V

    if-eqz v3, :cond_10

    invoke-interface {v3}, Lio/sentry/p0;->e()V

    :cond_10
    sget-object v2, Lpv2;->y:LqP1;

    invoke-virtual {v2, v0}, LqP1;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    check-cast v0, Ljava/util/List;

    return-object v0

    :catchall_1
    move-exception v0

    goto :goto_d

    :goto_c
    :try_start_3
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    invoke-virtual {v5}, LwJ1;->release()V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_d
    invoke-virtual {v2}, LuJ1;->endTransaction()V

    if-eqz v3, :cond_11

    invoke-interface {v3}, Lio/sentry/p0;->e()V

    :cond_11
    throw v0

    :pswitch_0
    iget-object v0, v1, LQ02;->d:LZu2;

    iget-object v0, v0, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v0

    check-cast v0, Lsv2;

    iget-object v2, v0, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_12

    const-string v5, "db.sql.room"

    const-string v6, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v3, v5, v6}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v3

    goto :goto_e

    :cond_12
    move-object v3, v4

    :goto_e
    const-string v5, "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)"

    const/4 v6, 0x1

    invoke-static {v6, v5}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v5

    iget-object v7, v1, LQ02;->e:Ljava/lang/String;

    invoke-virtual {v5, v6, v7}, LwJ1;->J(ILjava/lang/String;)V

    invoke-virtual {v2}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v2}, LuJ1;->beginTransaction()V

    :try_start_4
    invoke-static {v2, v5, v6}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :try_start_5
    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    new-instance v9, Ljava/util/HashMap;

    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    :cond_13
    :goto_f
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    move-result v10

    const/4 v11, 0x0

    if-eqz v10, :cond_15

    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/ArrayList;

    if-nez v12, :cond_14

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v8, v10, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_10

    :catchall_2
    move-exception v0

    goto/16 :goto_19

    :cond_14
    :goto_10
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/ArrayList;

    if-nez v11, :cond_13

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v9, v10, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_f

    :cond_15
    const/4 v10, -0x1

    invoke-interface {v7, v10}, Landroid/database/Cursor;->moveToPosition(I)Z

    invoke-virtual {v0, v8}, Lsv2;->b(Ljava/util/HashMap;)V

    invoke-virtual {v0, v9}, Lsv2;->a(Ljava/util/HashMap;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {v7}, Landroid/database/Cursor;->getCount()I

    move-result v10

    invoke-direct {v0, v10}, Ljava/util/ArrayList;-><init>(I)V

    :goto_11
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    move-result v10

    if-eqz v10, :cond_1f

    invoke-interface {v7, v11}, Landroid/database/Cursor;->isNull(I)Z

    move-result v10

    if-eqz v10, :cond_16

    move-object v13, v4

    goto :goto_12

    :cond_16
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v10

    move-object v13, v10

    :goto_12
    invoke-interface {v7, v6}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    invoke-static {v10}, LYo2;->f(I)LVu2;

    move-result-object v14

    const/4 v10, 0x2

    invoke-interface {v7, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v12

    if-eqz v12, :cond_17

    move-object v10, v4

    goto :goto_13

    :cond_17
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v10

    :goto_13
    invoke-static {v10}, LsJ;->a([B)LsJ;

    move-result-object v15

    const/4 v10, 0x3

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v23

    const/4 v10, 0x4

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    const/16 v10, 0xd

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v16

    const/16 v10, 0xe

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v18

    const/16 v10, 0xf

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v20

    const/16 v10, 0x10

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    invoke-static {v10}, LYo2;->c(I)I

    move-result v24

    const/16 v10, 0x11

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v25

    const/16 v10, 0x12

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v27

    const/16 v10, 0x13

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    const/16 v10, 0x14

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v31

    const/16 v10, 0x15

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v33

    const/4 v10, 0x5

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    invoke-static {v10}, LYo2;->d(I)I

    move-result v35

    const/4 v10, 0x6

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    if-eqz v10, :cond_18

    move/from16 v36, v6

    goto :goto_14

    :cond_18
    move/from16 v36, v11

    :goto_14
    const/4 v10, 0x7

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    if-eqz v10, :cond_19

    move/from16 v37, v6

    goto :goto_15

    :cond_19
    move/from16 v37, v11

    :goto_15
    const/16 v10, 0x8

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    if-eqz v10, :cond_1a

    move/from16 v38, v6

    goto :goto_16

    :cond_1a
    move/from16 v38, v11

    :goto_16
    const/16 v10, 0x9

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getInt(I)I

    move-result v10

    if-eqz v10, :cond_1b

    move/from16 v39, v6

    goto :goto_17

    :cond_1b
    move/from16 v39, v11

    :goto_17
    const/16 v10, 0xa

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v40

    const/16 v10, 0xb

    invoke-interface {v7, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v42

    const/16 v10, 0xc

    invoke-interface {v7, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v12

    if-eqz v12, :cond_1c

    move-object v10, v4

    goto :goto_18

    :cond_1c
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v10

    :goto_18
    invoke-static {v10}, LYo2;->a([B)Ljava/util/LinkedHashSet;

    move-result-object v44

    new-instance v34, LpE;

    invoke-direct/range {v34 .. v44}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/ArrayList;

    if-nez v10, :cond_1d

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    :cond_1d
    invoke-interface {v7, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v9, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/ArrayList;

    if-nez v12, :cond_1e

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    :cond_1e
    move-object/from16 v35, v12

    new-instance v12, Lov2;

    move-object/from16 v22, v34

    move-object/from16 v34, v10

    invoke-direct/range {v12 .. v35}, Lov2;-><init>(Ljava/lang/String;LVu2;LsJ;JJJLpE;IIJJIIJILjava/util/ArrayList;Ljava/util/ArrayList;)V

    invoke-virtual {v0, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_11

    :cond_1f
    invoke-virtual {v2}, LuJ1;->setTransactionSuccessful()V

    if-eqz v3, :cond_20

    sget-object v4, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v3, v4}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :cond_20
    :try_start_6
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    invoke-virtual {v5}, LwJ1;->release()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    invoke-virtual {v2}, LuJ1;->endTransaction()V

    if-eqz v3, :cond_21

    invoke-interface {v3}, Lio/sentry/p0;->e()V

    :cond_21
    sget-object v2, Lpv2;->y:LqP1;

    invoke-virtual {v2, v0}, LqP1;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    check-cast v0, Ljava/util/List;

    return-object v0

    :catchall_3
    move-exception v0

    goto :goto_1a

    :goto_19
    :try_start_7
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    invoke-virtual {v5}, LwJ1;->release()V

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :goto_1a
    invoke-virtual {v2}, LuJ1;->endTransaction()V

    if-eqz v3, :cond_22

    invoke-interface {v3}, Lio/sentry/p0;->e()V

    :cond_22
    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
