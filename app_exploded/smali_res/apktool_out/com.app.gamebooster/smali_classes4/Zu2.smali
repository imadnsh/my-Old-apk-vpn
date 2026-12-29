.class public final LZu2;
.super Landroidx/work/WorkManager;
.source "SourceFile"


# static fields
.field public static k:LZu2;

.field public static l:LZu2;

.field public static final m:Ljava/lang/Object;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LsD;

.field public final c:Landroidx/work/impl/WorkDatabase;

.field public final d:Lv62;

.field public final e:Ljava/util/List;

.field public final f:Lrs1;

.field public final g:LGq0;

.field public h:Z

.field public i:Landroid/content/BroadcastReceiver$PendingResult;

.field public final j:Ljd2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "WorkManagerImpl"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    const/4 v0, 0x0

    sput-object v0, LZu2;->k:LZu2;

    sput-object v0, LZu2;->l:LZu2;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LZu2;->m:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LsD;Lv62;Landroidx/work/impl/WorkDatabase;Ljava/util/List;Lrs1;Ljd2;)V
    .locals 3

    invoke-direct {p0}, Landroidx/work/WorkManager;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LZu2;->h:Z

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, LYu2;->a(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Ly80;

    iget v1, p2, LsD;->g:I

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Ly80;-><init>(II)V

    sget-object v1, Ly80;->c:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    sput-object v0, Ly80;->d:Ly80;

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-object p1, p0, LZu2;->a:Landroid/content/Context;

    iput-object p3, p0, LZu2;->d:Lv62;

    iput-object p4, p0, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    iput-object p6, p0, LZu2;->f:Lrs1;

    iput-object p7, p0, LZu2;->j:Ljd2;

    iput-object p2, p0, LZu2;->b:LsD;

    iput-object p5, p0, LZu2;->e:Ljava/util/List;

    new-instance p7, LGq0;

    invoke-direct {p7, p4, v2}, LGq0;-><init>(Landroidx/work/impl/WorkDatabase;I)V

    iput-object p7, p0, LZu2;->g:LGq0;

    move-object p7, p3

    check-cast p7, Lev2;

    iget-object p7, p7, Lev2;->a:LDQ1;

    sget-object v0, LmM1;->a:Ljava/lang/String;

    new-instance v0, LlM1;

    invoke-direct {v0, p7, p5, p2, p4}, LlM1;-><init>(LDQ1;Ljava/util/List;LsD;Landroidx/work/impl/WorkDatabase;)V

    invoke-virtual {p6, v0}, Lrs1;->a(LN20;)V

    new-instance p2, Luc0;

    invoke-direct {p2, p1, p0}, Luc0;-><init>(Landroid/content/Context;LZu2;)V

    invoke-interface {p3, p2}, Lv62;->a(Ljava/lang/Runnable;)V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Cannot initialize WorkManager in direct boot mode"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static e(Landroid/content/Context;)LZu2;
    .locals 2

    sget-object v0, LZu2;->m:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    sget-object v1, LZu2;->k:LZu2;

    if-eqz v1, :cond_0

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    sget-object v1, LZu2;->l:LZu2;

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    if-eqz v1, :cond_1

    :try_start_2
    monitor-exit v0

    return-object v1

    :catchall_1
    move-exception p0

    goto :goto_2

    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v1, "WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider."

    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_1
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw p0

    :goto_2
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p0
.end method

.method public static f(Landroid/content/Context;LsD;)V
    .locals 3

    sget-object v0, LZu2;->m:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, LZu2;->k:LZu2;

    if-eqz v1, :cond_1

    sget-object v2, LZu2;->l:LZu2;

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_1
    :goto_0
    if-nez v1, :cond_3

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    sget-object v1, LZu2;->l:LZu2;

    if-nez v1, :cond_2

    invoke-static {p0, p1}, Lbv2;->s(Landroid/content/Context;LsD;)LZu2;

    move-result-object p0

    sput-object p0, LZu2;->l:LZu2;

    :cond_2
    sget-object p0, LZu2;->l:LZu2;

    sput-object p0, LZu2;->k:LZu2;

    :cond_3
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method


# virtual methods
.method public final c(Ljava/lang/String;)Lgz2;
    .locals 2

    new-instance v0, Lgu;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, Lgu;-><init>(LZu2;Ljava/lang/Object;I)V

    iget-object p1, p0, LZu2;->d:Lv62;

    invoke-interface {p1, v0}, Lv62;->a(Ljava/lang/Runnable;)V

    iget-object p1, v0, Liu;->b:Ljava/lang/Object;

    check-cast p1, Lgz2;

    return-object p1
.end method

.method public final d(Ljava/lang/String;Lbn1;)Lgz2;
    .locals 6

    new-instance v0, LLu2;

    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    const/4 v5, 0x0

    const/4 v3, 0x2

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, LLu2;-><init>(LZu2;Ljava/lang/String;ILjava/util/List;I)V

    invoke-virtual {v0}, LLu2;->d()Lgz2;

    move-result-object p1

    return-object p1
.end method

.method public final g()V
    .locals 2

    sget-object v0, LZu2;->m:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x1

    :try_start_0
    iput-boolean v1, p0, LZu2;->h:Z

    iget-object v1, p0, LZu2;->i:Landroid/content/BroadcastReceiver$PendingResult;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    const/4 v1, 0x0

    iput-object v1, p0, LZu2;->i:Landroid/content/BroadcastReceiver$PendingResult;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final h()V
    .locals 6

    sget-object v0, LO42;->f:Ljava/lang/String;

    const-string v0, "jobscheduler"

    iget-object v1, p0, LZu2;->a:Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/job/JobScheduler;

    if-eqz v0, :cond_0

    invoke-static {v1, v0}, LO42;->d(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/job/JobInfo;

    invoke-virtual {v2}, Landroid/app/job/JobInfo;->getId()I

    move-result v2

    invoke-static {v0, v2}, LO42;->a(Landroid/app/job/JobScheduler;I)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v1

    check-cast v1, Lsv2;

    iget-object v2, v1, Lsv2;->m:LK42;

    iget-object v1, v1, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v3

    if-eqz v3, :cond_1

    const-string v4, "db.sql.room"

    const-string v5, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v3, v4, v5}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v3

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    :goto_1
    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v2}, LG;->a()LA32;

    move-result-object v4

    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v4}, LA32;->n()I

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v3, :cond_2

    sget-object v5, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v3, v5}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v3, :cond_3

    invoke-interface {v3}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v2, v4}, LG;->l(LA32;)V

    iget-object v1, p0, LZu2;->b:LsD;

    iget-object v2, p0, LZu2;->e:Ljava/util/List;

    invoke-static {v1, v0, v2}, LmM1;->b(LsD;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    return-void

    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v3, :cond_4

    invoke-interface {v3}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v2, v4}, LG;->l(LA32;)V

    throw v0
.end method
