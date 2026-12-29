.class public final Luc0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final e:Ljava/lang/String;

.field public static final f:J


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LZu2;

.field public final c:LGq0;

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "ForceStopRunnable"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Luc0;->e:Ljava/lang/String;

    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0xe42

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    sput-wide v0, Luc0;->f:J

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LZu2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Luc0;->a:Landroid/content/Context;

    iput-object p2, p0, Luc0;->b:LZu2;

    iget-object p1, p2, LZu2;->g:LGq0;

    iput-object p1, p0, Luc0;->c:LGq0;

    const/4 p1, 0x0

    iput p1, p0, Luc0;->d:I

    return-void
.end method

.method public static c(Landroid/content/Context;)V
    .locals 5

    const-string v0, "alarm"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlarmManager;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1f

    if-lt v1, v2, :cond_0

    const/high16 v1, 0xa000000

    goto :goto_0

    :cond_0
    const/high16 v1, 0x8000000

    :goto_0
    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    new-instance v3, Landroid/content/ComponentName;

    const-class v4, Landroidx/work/impl/utils/ForceStopRunnable$BroadcastReceiver;

    invoke-direct {v3, p0, v4}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v2, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    const-string v3, "ACTION_FORCE_STOP_RESCHEDULE"

    invoke-virtual {v2, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/4 v3, -0x1

    invoke-static {p0, v3, v2, v1}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    sget-wide v3, Luc0;->f:J

    add-long/2addr v1, v3

    if-eqz v0, :cond_1

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v1, v2, p0}, Landroid/app/AlarmManager;->setExact(IJLandroid/app/PendingIntent;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 17

    move-object/from16 v1, p0

    const-string v2, "last_force_stop_ms"

    iget-object v3, v1, Luc0;->c:LGq0;

    iget-object v4, v1, Luc0;->b:LZu2;

    iget-object v5, v4, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    sget-object v0, LO42;->f:Ljava/lang/String;

    const-string v0, "jobscheduler"

    iget-object v6, v1, Luc0;->a:Landroid/content/Context;

    invoke-virtual {v6, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/job/JobScheduler;

    invoke-static {v6, v0}, LO42;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    move-result-object v7

    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->systemIdInfoDao()LJ42;

    move-result-object v8

    check-cast v8, LRQ1;

    iget-object v8, v8, LRQ1;->a:Ljava/lang/Object;

    check-cast v8, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v9

    const/4 v10, 0x0

    if-eqz v9, :cond_0

    const-string v11, "db.sql.room"

    const-string v12, "androidx.work.impl.model.SystemIdInfoDao"

    invoke-interface {v9, v11, v12}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v9

    goto :goto_0

    :cond_0
    move-object v9, v10

    :goto_0
    const-string v11, "SELECT DISTINCT work_spec_id FROM SystemIdInfo"

    const/4 v12, 0x0

    invoke-static {v12, v11}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v11

    invoke-virtual {v8}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-static {v8, v11, v12}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v8

    :try_start_0
    new-instance v13, Ljava/util/ArrayList;

    invoke-interface {v8}, Landroid/database/Cursor;->getCount()I

    move-result v14

    invoke-direct {v13, v14}, Ljava/util/ArrayList;-><init>(I)V

    :goto_1
    invoke-interface {v8}, Landroid/database/Cursor;->moveToNext()Z

    move-result v14

    if-eqz v14, :cond_2

    invoke-interface {v8, v12}, Landroid/database/Cursor;->isNull(I)Z

    move-result v14

    if-eqz v14, :cond_1

    move-object v14, v10

    goto :goto_2

    :cond_1
    invoke-interface {v8, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v14

    :goto_2
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_12

    :cond_2
    invoke-interface {v8}, Landroid/database/Cursor;->close()V

    if-eqz v9, :cond_3

    invoke-interface {v9}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v11}, LwJ1;->release()V

    if-eqz v7, :cond_4

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v8

    goto :goto_3

    :cond_4
    move v8, v12

    :goto_3
    new-instance v9, Ljava/util/HashSet;

    invoke-direct {v9, v8}, Ljava/util/HashSet;-><init>(I)V

    if-eqz v7, :cond_6

    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_6

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/app/job/JobInfo;

    invoke-static {v8}, LO42;->f(Landroid/app/job/JobInfo;)LTu2;

    move-result-object v10

    if-eqz v10, :cond_5

    iget-object v8, v10, LTu2;->a:Ljava/lang/String;

    invoke-virtual {v9, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_5
    invoke-virtual {v8}, Landroid/app/job/JobInfo;->getId()I

    move-result v8

    invoke-static {v0, v8}, LO42;->a(Landroid/app/job/JobScheduler;I)V

    goto :goto_4

    :cond_6
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v9, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_7

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    sget-object v7, LO42;->f:Ljava/lang/String;

    const-string v9, "Reconciling jobs"

    invoke-virtual {v0, v7, v9}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x1

    goto :goto_5

    :cond_8
    move v0, v12

    :goto_5
    const-wide/16 v9, -0x1

    if-eqz v0, :cond_a

    invoke-virtual {v5}, LuJ1;->beginTransaction()V

    :try_start_1
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v7

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_6
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_9

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    move-object v14, v7

    check-cast v14, Lsv2;

    invoke-virtual {v14, v13, v9, v10}, Lsv2;->q(Ljava/lang/String;J)I

    goto :goto_6

    :catchall_1
    move-exception v0

    goto :goto_7

    :cond_9
    invoke-virtual {v5}, LuJ1;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-virtual {v5}, LuJ1;->endTransaction()V

    goto :goto_8

    :goto_7
    invoke-virtual {v5}, LuJ1;->endTransaction()V

    throw v0

    :cond_a
    :goto_8
    iget-object v5, v4, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v7

    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->workProgressDao()Liv2;

    move-result-object v11

    invoke-virtual {v5}, LuJ1;->beginTransaction()V

    :try_start_2
    check-cast v7, Lsv2;

    invoke-virtual {v7}, Lsv2;->g()Ljava/util/ArrayList;

    move-result-object v13

    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v14

    if-nez v14, :cond_b

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_9
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_b

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lpv2;

    sget-object v8, LVu2;->a:LVu2;

    iget-object v15, v15, Lpv2;->a:Ljava/lang/String;

    invoke-virtual {v7, v8, v15}, Lsv2;->v(LVu2;Ljava/lang/String;)I

    const/16 v8, -0x200

    invoke-virtual {v7, v8, v15}, Lsv2;->w(ILjava/lang/String;)V

    invoke-virtual {v7, v15, v9, v10}, Lsv2;->q(Ljava/lang/String;J)I

    goto :goto_9

    :catchall_2
    move-exception v0

    goto/16 :goto_11

    :cond_b
    check-cast v11, LRQ1;

    invoke-virtual {v11}, LRQ1;->d()V

    invoke-virtual {v5}, LuJ1;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    invoke-virtual {v5}, LuJ1;->endTransaction()V

    if-eqz v14, :cond_d

    if-eqz v0, :cond_c

    goto :goto_a

    :cond_c
    move v8, v12

    goto :goto_b

    :cond_d
    :goto_a
    const/4 v8, 0x1

    :goto_b
    iget-object v0, v4, LZu2;->g:LGq0;

    iget-object v0, v0, LGq0;->a:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->preferenceDao()LUq1;

    move-result-object v0

    check-cast v0, LQz0;

    const-string v5, "reschedule_needed"

    invoke-virtual {v0, v5}, LQz0;->o(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    const-wide/16 v9, 0x0

    sget-object v7, Luc0;->e:Ljava/lang/String;

    if-eqz v0, :cond_e

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    const-wide/16 v15, 0x1

    cmp-long v0, v13, v15

    if-nez v0, :cond_e

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    const-string v2, "Rescheduling Workers."

    invoke-virtual {v0, v7, v2}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4}, LZu2;->h()V

    iget-object v0, v4, LZu2;->g:LGq0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LTq1;

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-direct {v2, v5, v3}, LTq1;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    iget-object v0, v0, LGq0;->a:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->preferenceDao()LUq1;

    move-result-object v0

    check-cast v0, LQz0;

    invoke-virtual {v0, v2}, LQz0;->t(LTq1;)V

    return-void

    :cond_e
    :try_start_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1f

    if-lt v0, v5, :cond_f

    const/high16 v5, 0x22000000

    goto :goto_c

    :cond_f
    const/high16 v5, 0x20000000

    :goto_c
    new-instance v11, Landroid/content/Intent;

    invoke-direct {v11}, Landroid/content/Intent;-><init>()V

    new-instance v13, Landroid/content/ComponentName;

    const-class v14, Landroidx/work/impl/utils/ForceStopRunnable$BroadcastReceiver;

    invoke-direct {v13, v6, v14}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v11, v13}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    const-string v13, "ACTION_FORCE_STOP_RESCHEDULE"

    invoke-virtual {v11, v13}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/4 v13, -0x1

    invoke-static {v6, v13, v11, v5}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v5

    const/16 v11, 0x1e

    if-lt v0, v11, :cond_13

    if-eqz v5, :cond_10

    invoke-virtual {v5}, Landroid/app/PendingIntent;->cancel()V

    goto :goto_d

    :catch_0
    move-exception v0

    goto :goto_f

    :catch_1
    move-exception v0

    goto :goto_f

    :cond_10
    :goto_d
    const-string v0, "activity"

    invoke-virtual {v6, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    invoke-static {v0}, LS2;->n(Landroid/app/ActivityManager;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_14

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_14

    iget-object v5, v3, LGq0;->a:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->preferenceDao()LUq1;

    move-result-object v5

    check-cast v5, LQz0;

    invoke-virtual {v5, v2}, LQz0;->o(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v5

    if-eqz v5, :cond_11

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    :cond_11
    :goto_e
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v5

    if-ge v12, v5, :cond_14

    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, LS2;->i(Ljava/lang/Object;)Landroid/app/ApplicationExitInfo;

    move-result-object v5

    invoke-static {v5}, LS2;->b(Landroid/app/ApplicationExitInfo;)I

    move-result v6

    const/16 v11, 0xa

    if-ne v6, v11, :cond_12

    invoke-static {v5}, LS2;->g(Landroid/app/ApplicationExitInfo;)J

    move-result-wide v5

    cmp-long v5, v5, v9

    if-ltz v5, :cond_12

    goto :goto_10

    :cond_12
    add-int/lit8 v12, v12, 0x1

    goto :goto_e

    :cond_13
    if-nez v5, :cond_14

    invoke-static {v6}, Luc0;->c(Landroid/content/Context;)V
    :try_end_3
    .catch Ljava/lang/SecurityException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_10

    :cond_14
    if-eqz v8, :cond_15

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    const-string v2, "Found unfinished work, scheduling it."

    invoke-virtual {v0, v7, v2}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v4, LZu2;->b:LsD;

    iget-object v2, v4, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    iget-object v3, v4, LZu2;->e:Ljava/util/List;

    invoke-static {v0, v2, v3}, LmM1;->b(LsD;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    :cond_15
    return-void

    :goto_f
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v5

    iget v5, v5, Ly80;->b:I

    const/4 v6, 0x5

    if-gt v5, v6, :cond_16

    const-string v5, "Ignoring exception"

    invoke-static {v7, v5, v0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_16
    :goto_10
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    const-string v5, "Application was force-stopped, rescheduling."

    invoke-virtual {v0, v7, v5}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4}, LZu2;->h()V

    iget-object v0, v4, LZu2;->b:LsD;

    iget-object v0, v0, LsD;->c:Ltd1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LTq1;

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-direct {v0, v2, v4}, LTq1;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    iget-object v2, v3, LGq0;->a:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->preferenceDao()LUq1;

    move-result-object v2

    check-cast v2, LQz0;

    invoke-virtual {v2, v0}, LQz0;->t(LTq1;)V

    return-void

    :goto_11
    invoke-virtual {v5}, LuJ1;->endTransaction()V

    throw v0

    :goto_12
    invoke-interface {v8}, Landroid/database/Cursor;->close()V

    if-eqz v9, :cond_17

    invoke-interface {v9}, Lio/sentry/p0;->e()V

    :cond_17
    invoke-virtual {v11}, LwJ1;->release()V

    throw v0
.end method

.method public final b()Z
    .locals 5

    iget-object v0, p0, Luc0;->b:LZu2;

    iget-object v0, v0, LZu2;->b:LsD;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    sget-object v2, Luc0;->e:Ljava/lang/String;

    if-eqz v1, :cond_0

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    const-string v1, "The default process name was not specified."

    invoke-virtual {v0, v2, v1}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x1

    return v0

    :cond_0
    iget-object v1, p0, Luc0;->a:Landroid/content/Context;

    invoke-static {v1, v0}, Los1;->a(Landroid/content/Context;LsD;)Z

    move-result v0

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Is default app process = "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    return v0
.end method

.method public final run()V
    .locals 12

    iget-object v0, p0, Luc0;->a:Landroid/content/Context;

    sget-object v1, Luc0;->e:Ljava/lang/String;

    iget-object v2, p0, Luc0;->b:LZu2;

    :try_start_0
    invoke-virtual {p0}, Luc0;->b()Z

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v3, :cond_0

    invoke-virtual {v2}, LZu2;->g()V

    return-void

    :catch_0
    :cond_0
    :goto_0
    :try_start_1
    invoke-static {v0}, LOu2;->e(Landroid/content/Context;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_8
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v3

    const-string v4, "Performing cleanup operations."

    invoke-virtual {v3, v1, v4}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {p0}, Luc0;->a()V
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteCantOpenDatabaseException; {:try_start_3 .. :try_end_3} :catch_7
    .catch Landroid/database/sqlite/SQLiteDiskIOException; {:try_start_3 .. :try_end_3} :catch_6
    .catch Landroid/database/sqlite/SQLiteDatabaseCorruptException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Landroid/database/sqlite/SQLiteDatabaseLockedException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Landroid/database/sqlite/SQLiteTableLockedException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Landroid/database/sqlite/SQLiteConstraintException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Landroid/database/sqlite/SQLiteAccessPermException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-virtual {v2}, LZu2;->g()V

    return-void

    :catchall_0
    move-exception v0

    goto/16 :goto_3

    :catch_1
    move-exception v3

    goto :goto_1

    :catch_2
    move-exception v3

    goto :goto_1

    :catch_3
    move-exception v3

    goto :goto_1

    :catch_4
    move-exception v3

    goto :goto_1

    :catch_5
    move-exception v3

    goto :goto_1

    :catch_6
    move-exception v3

    goto :goto_1

    :catch_7
    move-exception v3

    :goto_1
    :try_start_4
    iget v4, p0, Luc0;->d:I

    add-int/lit8 v4, v4, 0x1

    iput v4, p0, Luc0;->d:I

    const/4 v5, 0x3

    if-lt v4, v5, :cond_2

    invoke-static {v0}, Lje0;->C(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "The file system on the device is in a bad state. WorkManager cannot access the app\'s internal data store."

    goto :goto_2

    :cond_1
    const-string v0, "WorkManager can\'t be accessed from direct boot, because credential encrypted storage isn\'t accessible.\nDon\'t access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot"

    :goto_2
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v4

    invoke-virtual {v4, v1, v0, v3}, Ly80;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, v2, LZu2;->b:LsD;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw v1

    :cond_2
    int-to-long v6, v4

    const-wide/16 v8, 0x12c

    mul-long/2addr v6, v8

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v4

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "Retrying after "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    iget v4, v4, Ly80;->b:I

    if-gt v4, v5, :cond_3

    invoke-static {v1, v6, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_3
    iget v3, p0, Luc0;->d:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    int-to-long v3, v3

    mul-long/2addr v3, v8

    :try_start_5
    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_0

    :catch_8
    move-exception v0

    :try_start_6
    const-string v3, "Unexpected SQLite exception during migrations"

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v4

    invoke-virtual {v4, v1, v3}, Ly80;->f(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, v2, LZu2;->b:LsD;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_3
    invoke-virtual {v2}, LZu2;->g()V

    throw v0
.end method
