.class public final Landroidx/work/impl/workers/DiagnosticsWorker;
.super Landroidx/work/Worker;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/work/impl/workers/DiagnosticsWorker;",
        "Landroidx/work/Worker;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/WorkerParameters;",
        "parameters",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "work-runtime_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parameters"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    return-void
.end method


# virtual methods
.method public final doWork()LAP0;
    .locals 82

    invoke-virtual/range {p0 .. p0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v0

    iget-object v1, v0, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    const-string v2, "workManager.workDatabase"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v2

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->workNameDao()Lgv2;

    move-result-object v3

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->workTagDao()Luv2;

    move-result-object v4

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->systemIdInfoDao()LJ42;

    move-result-object v1

    iget-object v0, v0, LZu2;->b:LsD;

    iget-object v0, v0, LsD;->c:Ltd1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v7, 0x1

    invoke-virtual {v0, v7, v8}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v7

    sub-long/2addr v5, v7

    check-cast v2, Lsv2;

    iget-object v0, v2, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v7

    if-eqz v7, :cond_0

    const-string v9, "db.sql.room"

    const-string v10, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v7, v9, v10}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v7

    goto :goto_0

    :cond_0
    const/4 v7, 0x0

    :goto_0
    const-string v9, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC"

    const/4 v10, 0x1

    invoke-static {v10, v9}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v9

    invoke-virtual {v9, v10, v5, v6}, LwJ1;->R(IJ)V

    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 v5, 0x0

    invoke-static {v0, v9, v5}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v6

    :try_start_0
    const-string v0, "id"

    invoke-static {v6, v0}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    const-string v11, "state"

    invoke-static {v6, v11}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    const-string v12, "worker_class_name"

    invoke-static {v6, v12}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    const-string v13, "input_merger_class_name"

    invoke-static {v6, v13}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v13

    const-string v14, "input"

    invoke-static {v6, v14}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v14

    const-string v15, "output"

    invoke-static {v6, v15}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v15

    const-string v5, "initial_delay"

    invoke-static {v6, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    const-string v8, "interval_duration"

    invoke-static {v6, v8}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    const-string v10, "flex_duration"

    invoke-static {v6, v10}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    move-object/from16 v16, v2

    const-string v2, "run_attempt_count"

    invoke-static {v6, v2}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    move-object/from16 v17, v7

    :try_start_1
    const-string v7, "backoff_policy"

    invoke-static {v6, v7}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v18, v9

    :try_start_2
    const-string v9, "backoff_delay_duration"

    invoke-static {v6, v9}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    move-object/from16 v19, v1

    const-string v1, "last_enqueue_time"

    invoke-static {v6, v1}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    move-object/from16 v20, v3

    const-string v3, "minimum_retention_duration"

    invoke-static {v6, v3}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    move-object/from16 v21, v4

    const-string v4, "schedule_requested_at"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v22, v4

    const-string v4, "run_in_foreground"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v23, v4

    const-string v4, "out_of_quota_policy"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v24, v4

    const-string v4, "period_count"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v25, v4

    const-string v4, "generation"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v26, v4

    const-string v4, "next_schedule_time_override"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v27, v4

    const-string v4, "next_schedule_time_override_generation"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v28, v4

    const-string v4, "stop_reason"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v29, v4

    const-string v4, "required_network_type"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v30, v4

    const-string v4, "requires_charging"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v31, v4

    const-string v4, "requires_device_idle"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v32, v4

    const-string v4, "requires_battery_not_low"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v33, v4

    const-string v4, "requires_storage_not_low"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v34, v4

    const-string v4, "trigger_content_update_delay"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v35, v4

    const-string v4, "trigger_max_content_delay"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v36, v4

    const-string v4, "content_uri_triggers"

    invoke-static {v6, v4}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    move/from16 v37, v4

    new-instance v4, Ljava/util/ArrayList;

    move/from16 v38, v3

    invoke-interface {v6}, Landroid/database/Cursor;->getCount()I

    move-result v3

    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(I)V

    :goto_1
    invoke-interface {v6}, Landroid/database/Cursor;->moveToNext()Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v3

    if-eqz v3, :cond_1

    const/16 v40, 0x0

    goto :goto_2

    :cond_1
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v40, v3

    :goto_2
    invoke-interface {v6, v11}, Landroid/database/Cursor;->getInt(I)I

    move-result v3

    invoke-static {v3}, LYo2;->f(I)LVu2;

    move-result-object v41

    invoke-interface {v6, v12}, Landroid/database/Cursor;->isNull(I)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v42, 0x0

    goto :goto_3

    :cond_2
    invoke-interface {v6, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v42, v3

    :goto_3
    invoke-interface {v6, v13}, Landroid/database/Cursor;->isNull(I)Z

    move-result v3

    if-eqz v3, :cond_3

    const/16 v43, 0x0

    goto :goto_4

    :cond_3
    invoke-interface {v6, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v43, v3

    :goto_4
    invoke-interface {v6, v14}, Landroid/database/Cursor;->isNull(I)Z

    move-result v3

    if-eqz v3, :cond_4

    const/4 v3, 0x0

    goto :goto_5

    :cond_4
    invoke-interface {v6, v14}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v3

    :goto_5
    invoke-static {v3}, LsJ;->a([B)LsJ;

    move-result-object v44

    invoke-interface {v6, v15}, Landroid/database/Cursor;->isNull(I)Z

    move-result v3

    if-eqz v3, :cond_5

    const/4 v3, 0x0

    goto :goto_6

    :cond_5
    invoke-interface {v6, v15}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v3

    :goto_6
    invoke-static {v3}, LsJ;->a([B)LsJ;

    move-result-object v45

    invoke-interface {v6, v5}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v46

    invoke-interface {v6, v8}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v48

    invoke-interface {v6, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v50

    invoke-interface {v6, v2}, Landroid/database/Cursor;->getInt(I)I

    move-result v53

    invoke-interface {v6, v7}, Landroid/database/Cursor;->getInt(I)I

    move-result v3

    invoke-static {v3}, LYo2;->c(I)I

    move-result v54

    invoke-interface {v6, v9}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v55

    invoke-interface {v6, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v57

    move/from16 v3, v38

    invoke-interface {v6, v3}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v59

    move/from16 v38, v0

    move/from16 v0, v22

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v61

    move/from16 v22, v0

    move/from16 v0, v23

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v23

    if-eqz v23, :cond_6

    const/16 v63, 0x1

    :goto_7
    move/from16 v23, v0

    move/from16 v0, v24

    goto :goto_8

    :cond_6
    const/16 v63, 0x0

    goto :goto_7

    :goto_8
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v24

    invoke-static/range {v24 .. v24}, LYo2;->e(I)I

    move-result v64

    move/from16 v24, v0

    move/from16 v0, v25

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v65

    move/from16 v25, v0

    move/from16 v0, v26

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v66

    move/from16 v26, v0

    move/from16 v0, v27

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v67

    move/from16 v27, v0

    move/from16 v0, v28

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v69

    move/from16 v28, v0

    move/from16 v0, v29

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v70

    move/from16 v29, v0

    move/from16 v0, v30

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    invoke-static/range {v30 .. v30}, LYo2;->d(I)I

    move-result v72

    move/from16 v30, v0

    move/from16 v0, v31

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v31

    if-eqz v31, :cond_7

    const/16 v73, 0x1

    :goto_9
    move/from16 v31, v0

    move/from16 v0, v32

    goto :goto_a

    :cond_7
    const/16 v73, 0x0

    goto :goto_9

    :goto_a
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v32

    if-eqz v32, :cond_8

    const/16 v74, 0x1

    :goto_b
    move/from16 v32, v0

    move/from16 v0, v33

    goto :goto_c

    :cond_8
    const/16 v74, 0x0

    goto :goto_b

    :goto_c
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v33

    if-eqz v33, :cond_9

    const/16 v75, 0x1

    :goto_d
    move/from16 v33, v0

    move/from16 v0, v34

    goto :goto_e

    :cond_9
    const/16 v75, 0x0

    goto :goto_d

    :goto_e
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v34

    if-eqz v34, :cond_a

    const/16 v76, 0x1

    :goto_f
    move/from16 v34, v0

    move/from16 v0, v35

    goto :goto_10

    :cond_a
    const/16 v76, 0x0

    goto :goto_f

    :goto_10
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v77

    move/from16 v35, v0

    move/from16 v0, v36

    invoke-interface {v6, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v79

    move/from16 v36, v0

    move/from16 v0, v37

    invoke-interface {v6, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v37

    if-eqz v37, :cond_b

    const/16 v37, 0x0

    goto :goto_11

    :cond_b
    invoke-interface {v6, v0}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v37

    :goto_11
    invoke-static/range {v37 .. v37}, LYo2;->a([B)Ljava/util/LinkedHashSet;

    move-result-object v81

    new-instance v52, LpE;

    move-object/from16 v71, v52

    invoke-direct/range {v71 .. v81}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    move-object/from16 v52, v71

    new-instance v39, Lpv2;

    invoke-direct/range {v39 .. v70}, Lpv2;-><init>(Ljava/lang/String;LVu2;Ljava/lang/String;Ljava/lang/String;LsJ;LsJ;JJJLpE;IIJJJJZIIIJII)V

    move/from16 v37, v0

    move-object/from16 v0, v39

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move/from16 v0, v38

    move/from16 v38, v3

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_14

    :cond_c
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    if-eqz v17, :cond_d

    invoke-interface/range {v17 .. v17}, Lio/sentry/p0;->e()V

    :cond_d
    invoke-virtual/range {v18 .. v18}, LwJ1;->release()V

    invoke-virtual/range {v16 .. v16}, Lsv2;->g()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual/range {v16 .. v16}, Lsv2;->d()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_e

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    sget-object v3, LuT;->a:Ljava/lang/String;

    const-string v5, "Recently completed work:\n\n"

    invoke-virtual {v2, v3, v5}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    move-object/from16 v7, v19

    move-object/from16 v5, v20

    move-object/from16 v6, v21

    invoke-static {v5, v6, v7, v4}, LuT;->a(Lgv2;Luv2;LJ42;Ljava/util/ArrayList;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_12

    :cond_e
    move-object/from16 v7, v19

    move-object/from16 v5, v20

    move-object/from16 v6, v21

    :goto_12
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_f

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    sget-object v3, LuT;->a:Ljava/lang/String;

    const-string v4, "Running work:\n\n"

    invoke-virtual {v2, v3, v4}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    invoke-static {v5, v6, v7, v0}, LuT;->a(Lgv2;Luv2;LJ42;Ljava/util/ArrayList;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    :cond_f
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_10

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    sget-object v2, LuT;->a:Ljava/lang/String;

    const-string v3, "Enqueued work:\n\n"

    invoke-virtual {v0, v2, v3}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    invoke-static {v5, v6, v7, v1}, LuT;->a(Lgv2;Luv2;LJ42;Ljava/util/ArrayList;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    :cond_10
    invoke-static {}, LAP0;->a()LzP0;

    move-result-object v0

    return-object v0

    :catchall_1
    move-exception v0

    :goto_13
    move-object/from16 v18, v9

    goto :goto_14

    :catchall_2
    move-exception v0

    move-object/from16 v17, v7

    goto :goto_13

    :goto_14
    invoke-interface {v6}, Landroid/database/Cursor;->close()V

    if-eqz v17, :cond_11

    invoke-interface/range {v17 .. v17}, Lio/sentry/p0;->e()V

    :cond_11
    invoke-virtual/range {v18 .. v18}, LwJ1;->release()V

    throw v0
.end method
