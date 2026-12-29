.class public final LO42;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LiM1;


# static fields
.field public static final f:Ljava/lang/String;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/app/job/JobScheduler;

.field public final c:LN42;

.field public final d:Landroidx/work/impl/WorkDatabase;

.field public final e:LsD;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "SystemJobScheduler"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LO42;->f:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;LsD;)V
    .locals 3

    const-string v0, "jobscheduler"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/job/JobScheduler;

    new-instance v1, LN42;

    iget-object v2, p3, LsD;->c:Ltd1;

    invoke-direct {v1, p1, v2}, LN42;-><init>(Landroid/content/Context;Ltd1;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO42;->a:Landroid/content/Context;

    iput-object v0, p0, LO42;->b:Landroid/app/job/JobScheduler;

    iput-object v1, p0, LO42;->c:LN42;

    iput-object p2, p0, LO42;->d:Landroidx/work/impl/WorkDatabase;

    iput-object p3, p0, LO42;->e:LsD;

    return-void
.end method

.method public static a(Landroid/app/job/JobScheduler;I)V
    .locals 3

    :try_start_0
    invoke-virtual {p0, p1}, Landroid/app/job/JobScheduler;->cancel(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v2, "Exception while trying to cancel job (%d)"

    invoke-static {v1, v2, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    sget-object v1, LO42;->f:Ljava/lang/String;

    invoke-virtual {v0, v1, p1, p0}, Ly80;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;
    .locals 4

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p1}, Landroid/app/job/JobScheduler;->getAllPendingJobs()Ljava/util/List;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v1

    sget-object v2, LO42;->f:Ljava/lang/String;

    const-string v3, "getAllPendingJobs() is not reliable on this device."

    invoke-virtual {v1, v2, v3, p1}, Ly80;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object p1, v0

    :goto_0
    if-nez p1, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v1, Landroid/content/ComponentName;

    const-class v2, Landroidx/work/impl/background/systemjob/SystemJobService;

    invoke-direct {v1, p0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/job/JobInfo;

    invoke-virtual {p1}, Landroid/app/job/JobInfo;->getService()Landroid/content/ComponentName;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/ComponentName;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    return-object v0
.end method

.method public static f(Landroid/app/job/JobInfo;)LTu2;
    .locals 3

    const-string v0, "EXTRA_WORK_SPEC_ID"

    invoke-virtual {p0}, Landroid/app/job/JobInfo;->getExtras()Landroid/os/PersistableBundle;

    move-result-object p0

    if-eqz p0, :cond_0

    :try_start_0
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "EXTRA_WORK_SPEC_GENERATION"

    const/4 v2, 0x0

    invoke-virtual {p0, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v1

    new-instance v2, LTu2;

    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v2, p0, v1}, LTu2;-><init>(Ljava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :catch_0
    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public final b(Ljava/lang/String;)V
    .locals 6

    iget-object v0, p0, LO42;->a:Landroid/content/Context;

    iget-object v1, p0, LO42;->b:Landroid/app/job/JobScheduler;

    invoke-static {v0, v1}, LO42;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    move-result-object v0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    move-object v3, v2

    goto :goto_1

    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    const/4 v4, 0x2

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/app/job/JobInfo;

    invoke-static {v4}, LO42;->f(Landroid/app/job/JobInfo;)LTu2;

    move-result-object v5

    if-eqz v5, :cond_1

    iget-object v5, v5, LTu2;->a:Ljava/lang/String;

    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-virtual {v4}, Landroid/app/job/JobInfo;->getId()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    :goto_1
    if-eqz v3, :cond_9

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-static {v1, v3}, LO42;->a(Landroid/app/job/JobScheduler;I)V

    goto :goto_2

    :cond_3
    iget-object v0, p0, LO42;->d:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->systemIdInfoDao()LJ42;

    move-result-object v0

    check-cast v0, LRQ1;

    iget-object v1, v0, LRQ1;->d:Ljava/lang/Object;

    check-cast v1, LK42;

    iget-object v0, v0, LRQ1;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v3

    if-eqz v3, :cond_4

    const-string v2, "db.sql.room"

    const-string v4, "androidx.work.impl.model.SystemIdInfoDao"

    invoke-interface {v3, v2, v4}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v2

    :cond_4
    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v1}, LG;->a()LA32;

    move-result-object v3

    const/4 v4, 0x1

    if-nez p1, :cond_5

    invoke-interface {v3, v4}, Ly32;->a0(I)V

    goto :goto_3

    :cond_5
    invoke-interface {v3, v4, p1}, Ly32;->J(ILjava/lang/String;)V

    :goto_3
    invoke-virtual {v0}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    invoke-virtual {v0}, LuJ1;->setTransactionSuccessful()V

    if-eqz v2, :cond_6

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v2, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_6
    :goto_4
    invoke-virtual {v0}, LuJ1;->endTransaction()V

    if-eqz v2, :cond_7

    invoke-interface {v2}, Lio/sentry/p0;->e()V

    :cond_7
    invoke-virtual {v1, v3}, LG;->l(LA32;)V

    return-void

    :goto_5
    invoke-virtual {v0}, LuJ1;->endTransaction()V

    if-eqz v2, :cond_8

    invoke-interface {v2}, Lio/sentry/p0;->e()V

    :cond_8
    invoke-virtual {v1, v3}, LG;->l(LA32;)V

    throw p1

    :cond_9
    return-void
.end method

.method public final varargs c([Lpv2;)V
    .locals 12

    iget-object v0, p0, LO42;->e:LsD;

    new-instance v1, LGq0;

    const/4 v2, 0x0

    iget-object v3, p0, LO42;->d:Landroidx/work/impl/WorkDatabase;

    invoke-direct {v1, v3, v2}, LGq0;-><init>(Landroidx/work/impl/WorkDatabase;I)V

    array-length v2, p1

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_4

    aget-object v5, p1, v4

    invoke-virtual {v3}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-virtual {v3}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v6

    iget-object v7, v5, Lpv2;->a:Ljava/lang/String;

    check-cast v6, Lsv2;

    invoke-virtual {v6, v7}, Lsv2;->l(Ljava/lang/String;)Lpv2;

    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v8, "Skipping scheduling "

    sget-object v9, LO42;->f:Ljava/lang/String;

    if-nez v6, :cond_0

    :try_start_1
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " because it\'s no longer in the DB"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v9, v6}, Ly80;->m(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3}, LuJ1;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    invoke-virtual {v3}, LuJ1;->endTransaction()V

    goto :goto_3

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_0
    :try_start_2
    iget-object v6, v6, Lpv2;->b:LVu2;

    sget-object v10, LVu2;->a:LVu2;

    if-eq v6, v10, :cond_1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " because it is no longer enqueued"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v9, v6}, Ly80;->m(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3}, LuJ1;->setTransactionSuccessful()V

    goto :goto_1

    :cond_1
    invoke-static {v5}, LXo2;->a(Lpv2;)LTu2;

    move-result-object v6

    invoke-virtual {v3}, Landroidx/work/impl/WorkDatabase;->systemIdInfoDao()LJ42;

    move-result-object v7

    check-cast v7, LRQ1;

    invoke-virtual {v7, v6}, LRQ1;->f(LTu2;)LI42;

    move-result-object v7

    if-eqz v7, :cond_2

    iget v8, v7, LI42;->c:I

    goto :goto_2

    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v8, v0, LsD;->h:I

    iget-object v9, v1, LGq0;->a:Landroidx/work/impl/WorkDatabase;

    new-instance v10, LFq0;

    const/4 v11, 0x0

    invoke-direct {v10, v1, v8, v11}, LFq0;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {v9, v10}, LuJ1;->runInTransaction(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    move-result-object v8

    const-string v9, "workDatabase.runInTransa\u2026            id\n        })"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    :goto_2
    if-nez v7, :cond_3

    new-instance v7, LI42;

    iget-object v9, v6, LTu2;->a:Ljava/lang/String;

    iget v6, v6, LTu2;->b:I

    invoke-direct {v7, v9, v6, v8}, LI42;-><init>(Ljava/lang/String;II)V

    invoke-virtual {v3}, Landroidx/work/impl/WorkDatabase;->systemIdInfoDao()LJ42;

    move-result-object v6

    check-cast v6, LRQ1;

    invoke-virtual {v6, v7}, LRQ1;->j(LI42;)V

    :cond_3
    invoke-virtual {p0, v5, v8}, LO42;->g(Lpv2;I)V

    invoke-virtual {v3}, LuJ1;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :goto_3
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_0

    :goto_4
    invoke-virtual {v3}, LuJ1;->endTransaction()V

    throw p1

    :cond_4
    return-void
.end method

.method public final e()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final g(Lpv2;I)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v0, p2

    iget-object v3, v1, LO42;->b:Landroid/app/job/JobScheduler;

    iget-object v4, v1, LO42;->c:LN42;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v5, v2, Lpv2;->j:LpE;

    new-instance v6, Landroid/os/PersistableBundle;

    invoke-direct {v6}, Landroid/os/PersistableBundle;-><init>()V

    iget-object v7, v2, Lpv2;->a:Ljava/lang/String;

    const-string v8, "EXTRA_WORK_SPEC_ID"

    invoke-virtual {v6, v8, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v8, "EXTRA_WORK_SPEC_GENERATION"

    iget v9, v2, Lpv2;->t:I

    invoke-virtual {v6, v8, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string v8, "EXTRA_IS_PERIODIC"

    invoke-virtual {v2}, Lpv2;->c()Z

    move-result v9

    invoke-virtual {v6, v8, v9}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    new-instance v8, Landroid/app/job/JobInfo$Builder;

    iget-object v9, v4, LN42;->a:Landroid/content/ComponentName;

    invoke-direct {v8, v0, v9}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    iget-boolean v9, v5, LpE;->b:Z

    invoke-virtual {v8, v9}, Landroid/app/job/JobInfo$Builder;->setRequiresCharging(Z)Landroid/app/job/JobInfo$Builder;

    move-result-object v8

    iget-boolean v9, v5, LpE;->c:Z

    invoke-virtual {v8, v9}, Landroid/app/job/JobInfo$Builder;->setRequiresDeviceIdle(Z)Landroid/app/job/JobInfo$Builder;

    move-result-object v8

    invoke-virtual {v8, v6}, Landroid/app/job/JobInfo$Builder;->setExtras(Landroid/os/PersistableBundle;)Landroid/app/job/JobInfo$Builder;

    move-result-object v6

    iget v8, v5, LpE;->a:I

    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v11, 0x1e

    const/4 v12, 0x2

    const/4 v13, 0x0

    const/4 v14, 0x1

    if-lt v10, v11, :cond_0

    const/4 v11, 0x6

    if-ne v8, v11, :cond_0

    new-instance v8, Landroid/net/NetworkRequest$Builder;

    invoke-direct {v8}, Landroid/net/NetworkRequest$Builder;-><init>()V

    const/16 v11, 0x19

    invoke-virtual {v8, v11}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    move-result-object v8

    invoke-virtual {v8}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    move-result-object v8

    invoke-static {v6, v8}, LFo1;->w(Landroid/app/job/JobInfo$Builder;Landroid/net/NetworkRequest;)V

    goto :goto_1

    :cond_0
    invoke-static {v8}, LLz;->A(I)I

    move-result v11

    if-eqz v11, :cond_3

    if-eq v11, v14, :cond_1

    if-eq v11, v12, :cond_2

    const/4 v15, 0x3

    if-eq v11, v15, :cond_4

    const/4 v15, 0x4

    if-eq v11, v15, :cond_4

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v11

    sget-object v15, LN42;->c:Ljava/lang/String;

    invoke-static {v8}, LGD0;->y(I)Ljava/lang/String;

    move-result-object v8

    const-string v14, "API version too low. Cannot convert network type value "

    invoke-virtual {v14, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v11, v15, v8}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    const/4 v15, 0x1

    goto :goto_0

    :cond_2
    move v15, v12

    goto :goto_0

    :cond_3
    move v15, v13

    :cond_4
    :goto_0
    invoke-virtual {v6, v15}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    :goto_1
    if-nez v9, :cond_6

    iget v8, v2, Lpv2;->l:I

    if-ne v8, v12, :cond_5

    move v8, v13

    goto :goto_2

    :cond_5
    const/4 v8, 0x1

    :goto_2
    iget-wide v11, v2, Lpv2;->m:J

    invoke-virtual {v6, v11, v12, v8}, Landroid/app/job/JobInfo$Builder;->setBackoffCriteria(JI)Landroid/app/job/JobInfo$Builder;

    :cond_6
    invoke-virtual {v2}, Lpv2;->a()J

    move-result-wide v8

    iget-object v4, v4, LN42;->b:LCy;

    check-cast v4, Ltd1;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    sub-long/2addr v8, v11

    const-wide/16 v11, 0x0

    invoke-static {v8, v9, v11, v12}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v8

    const/16 v4, 0x1c

    if-gt v10, v4, :cond_7

    invoke-virtual {v6, v8, v9}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    goto :goto_3

    :cond_7
    cmp-long v4, v8, v11

    if-lez v4, :cond_8

    invoke-virtual {v6, v8, v9}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    goto :goto_3

    :cond_8
    iget-boolean v4, v2, Lpv2;->q:Z

    if-nez v4, :cond_9

    invoke-static {v6}, LFo1;->v(Landroid/app/job/JobInfo$Builder;)V

    :cond_9
    :goto_3
    invoke-virtual {v5}, LpE;->a()Z

    move-result v4

    if-eqz v4, :cond_b

    iget-object v4, v5, LpE;->h:Ljava/util/Set;

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LoE;

    iget-boolean v14, v10, LoE;->b:Z

    new-instance v15, Landroid/app/job/JobInfo$TriggerContentUri;

    iget-object v10, v10, LoE;->a:Landroid/net/Uri;

    invoke-direct {v15, v10, v14}, Landroid/app/job/JobInfo$TriggerContentUri;-><init>(Landroid/net/Uri;I)V

    invoke-virtual {v6, v15}, Landroid/app/job/JobInfo$Builder;->addTriggerContentUri(Landroid/app/job/JobInfo$TriggerContentUri;)Landroid/app/job/JobInfo$Builder;

    goto :goto_4

    :cond_a
    iget-wide v14, v5, LpE;->f:J

    invoke-virtual {v6, v14, v15}, Landroid/app/job/JobInfo$Builder;->setTriggerContentUpdateDelay(J)Landroid/app/job/JobInfo$Builder;

    iget-wide v14, v5, LpE;->g:J

    invoke-virtual {v6, v14, v15}, Landroid/app/job/JobInfo$Builder;->setTriggerContentMaxDelay(J)Landroid/app/job/JobInfo$Builder;

    :cond_b
    invoke-virtual {v6, v13}, Landroid/app/job/JobInfo$Builder;->setPersisted(Z)Landroid/app/job/JobInfo$Builder;

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-boolean v10, v5, LpE;->d:Z

    invoke-virtual {v6, v10}, Landroid/app/job/JobInfo$Builder;->setRequiresBatteryNotLow(Z)Landroid/app/job/JobInfo$Builder;

    iget-boolean v5, v5, LpE;->e:Z

    invoke-virtual {v6, v5}, Landroid/app/job/JobInfo$Builder;->setRequiresStorageNotLow(Z)Landroid/app/job/JobInfo$Builder;

    iget v5, v2, Lpv2;->k:I

    if-lez v5, :cond_c

    const/4 v5, 0x1

    goto :goto_5

    :cond_c
    move v5, v13

    :goto_5
    cmp-long v8, v8, v11

    if-lez v8, :cond_d

    const/4 v8, 0x1

    goto :goto_6

    :cond_d
    move v8, v13

    :goto_6
    const/16 v9, 0x1f

    if-lt v4, v9, :cond_e

    iget-boolean v4, v2, Lpv2;->q:Z

    if-eqz v4, :cond_e

    if-nez v5, :cond_e

    if-nez v8, :cond_e

    invoke-static {v6}, LLo1;->u(Landroid/app/job/JobInfo$Builder;)V

    :cond_e
    invoke-virtual {v6}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    move-result-object v4

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "Scheduling work ID "

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "Job ID "

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    sget-object v8, LO42;->f:Ljava/lang/String;

    invoke-virtual {v5, v8, v6}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {v3, v4}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    move-result v4

    if-nez v4, :cond_f

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Unable to schedule work ID "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v8, v5}, Ly80;->m(Ljava/lang/String;Ljava/lang/String;)V

    iget-boolean v4, v2, Lpv2;->q:Z

    if-eqz v4, :cond_f

    iget v4, v2, Lpv2;->r:I

    const/4 v5, 0x1

    if-ne v4, v5, :cond_f

    iput-boolean v13, v2, Lpv2;->q:Z

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Scheduling a non-expedited job (work ID "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ")"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v5

    invoke-virtual {v5, v8, v4}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p2}, LO42;->g(Lpv2;I)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    goto :goto_7

    :catch_0
    move-exception v0

    goto :goto_8

    :cond_f
    return-void

    :goto_7
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Unable to schedule "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v8, v2, v0}, Ly80;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :goto_8
    iget-object v2, v1, LO42;->a:Landroid/content/Context;

    invoke-static {v2, v3}, LO42;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    move-result-object v2

    if-eqz v2, :cond_10

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v13

    :cond_10
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget-object v4, v1, LO42;->d:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v4

    check-cast v4, Lsv2;

    invoke-virtual {v4}, Lsv2;->h()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget-object v5, v1, LO42;->e:LsD;

    iget v5, v5, LsD;->j:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v3, v4, v5}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d."

    invoke-static {v2, v4, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v3

    invoke-virtual {v3, v8, v2}, Ly80;->f(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v3, Ljava/lang/IllegalStateException;

    invoke-direct {v3, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v3
.end method
