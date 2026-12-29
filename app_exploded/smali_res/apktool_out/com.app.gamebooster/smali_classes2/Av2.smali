.class public final LAv2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final s:Ljava/lang/String;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:LpI1;

.field public final d:Lpv2;

.field public e:LBP0;

.field public final f:Lev2;

.field public g:LAP0;

.field public final h:LsD;

.field public final i:Ltd1;

.field public final j:Lrs1;

.field public final k:Landroidx/work/impl/WorkDatabase;

.field public final l:Lqv2;

.field public final m:LhR;

.field public final n:Ljava/util/ArrayList;

.field public o:Ljava/lang/String;

.field public final p:LnS1;

.field public final q:LnS1;

.field public volatile r:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "WorkerWrapper"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LAv2;->s:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lig;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LxP0;

    invoke-direct {v0}, LxP0;-><init>()V

    iput-object v0, p0, LAv2;->g:LAP0;

    new-instance v0, LnS1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LAv2;->p:LnS1;

    new-instance v0, LnS1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LAv2;->q:LnS1;

    const/16 v0, -0x100

    iput v0, p0, LAv2;->r:I

    iget-object v0, p1, Lig;->a:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iput-object v0, p0, LAv2;->a:Landroid/content/Context;

    iget-object v0, p1, Lig;->c:Ljava/lang/Object;

    check-cast v0, Lev2;

    iput-object v0, p0, LAv2;->f:Lev2;

    iget-object v0, p1, Lig;->b:Ljava/lang/Object;

    check-cast v0, Lrs1;

    iput-object v0, p0, LAv2;->j:Lrs1;

    iget-object v0, p1, Lig;->f:Ljava/lang/Object;

    check-cast v0, Lpv2;

    iput-object v0, p0, LAv2;->d:Lpv2;

    iget-object v0, v0, Lpv2;->a:Ljava/lang/String;

    iput-object v0, p0, LAv2;->b:Ljava/lang/String;

    iget-object v0, p1, Lig;->h:Ljava/lang/Object;

    check-cast v0, LpI1;

    iput-object v0, p0, LAv2;->c:LpI1;

    const/4 v0, 0x0

    iput-object v0, p0, LAv2;->e:LBP0;

    iget-object v0, p1, Lig;->d:Ljava/lang/Object;

    check-cast v0, LsD;

    iput-object v0, p0, LAv2;->h:LsD;

    iget-object v0, v0, LsD;->c:Ltd1;

    iput-object v0, p0, LAv2;->i:Ltd1;

    iget-object v0, p1, Lig;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/work/impl/WorkDatabase;

    iput-object v0, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v1

    iput-object v1, p0, LAv2;->l:Lqv2;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->dependencyDao()LhR;

    move-result-object v0

    iput-object v0, p0, LAv2;->m:LhR;

    iget-object p1, p1, Lig;->g:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    iput-object p1, p0, LAv2;->n:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final a(LAP0;)V
    .locals 11

    instance-of v0, p1, LzP0;

    iget-object v1, p0, LAv2;->d:Lpv2;

    sget-object v2, LAv2;->s:Ljava/lang/String;

    if-eqz v0, :cond_3

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Worker result SUCCESS for "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, LAv2;->o:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v2, v0}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, Lpv2;->c()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, LAv2;->e()V

    return-void

    :cond_0
    iget-object p1, p0, LAv2;->m:LhR;

    iget-object v0, p0, LAv2;->b:Ljava/lang/String;

    iget-object v1, p0, LAv2;->l:Lqv2;

    iget-object v3, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v3}, LuJ1;->beginTransaction()V

    const/4 v4, 0x0

    :try_start_0
    sget-object v5, LVu2;->c:LVu2;

    move-object v6, v1

    check-cast v6, Lsv2;

    invoke-virtual {v6, v5, v0}, Lsv2;->v(LVu2;Ljava/lang/String;)I

    iget-object v5, p0, LAv2;->g:LAP0;

    check-cast v5, LzP0;

    iget-object v5, v5, LzP0;->a:LsJ;

    move-object v6, v1

    check-cast v6, Lsv2;

    invoke-virtual {v6, v0, v5}, Lsv2;->u(Ljava/lang/String;LsJ;)V

    iget-object v5, p0, LAv2;->i:Ltd1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    move-object v7, p1

    check-cast v7, Lgz2;

    invoke-virtual {v7, v0}, Lgz2;->o(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    move-object v8, v1

    check-cast v8, Lsv2;

    invoke-virtual {v8, v7}, Lsv2;->i(Ljava/lang/String;)LVu2;

    move-result-object v8

    sget-object v9, LVu2;->e:LVu2;

    if-ne v8, v9, :cond_1

    move-object v8, p1

    check-cast v8, Lgz2;

    invoke-virtual {v8, v7}, Lgz2;->p(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "Setting status to enqueued for "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v2, v9}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v8, LVu2;->a:LVu2;

    move-object v9, v1

    check-cast v9, Lsv2;

    invoke-virtual {v9, v8, v7}, Lsv2;->v(LVu2;Ljava/lang/String;)I

    move-object v8, v1

    check-cast v8, Lsv2;

    invoke-virtual {v8, v7, v5, v6}, Lsv2;->t(Ljava/lang/String;J)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    invoke-virtual {v3}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, LuJ1;->endTransaction()V

    invoke-virtual {p0, v4}, LAv2;->f(Z)V

    return-void

    :goto_1
    invoke-virtual {v3}, LuJ1;->endTransaction()V

    invoke-virtual {p0, v4}, LAv2;->f(Z)V

    throw p1

    :cond_3
    instance-of p1, p1, LyP0;

    if-eqz p1, :cond_4

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Worker result RETRY for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LAv2;->o:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v2, v0}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0}, LAv2;->d()V

    return-void

    :cond_4
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Worker result FAILURE for "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, LAv2;->o:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v2, v0}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, Lpv2;->c()Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-virtual {p0}, LAv2;->e()V

    return-void

    :cond_5
    invoke-virtual {p0}, LAv2;->h()V

    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 4

    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    :goto_0
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {v0}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v1, p0, LAv2;->l:Lqv2;

    check-cast v1, Lsv2;

    invoke-virtual {v1, p1}, Lsv2;->i(Ljava/lang/String;)LVu2;

    move-result-object v2

    sget-object v3, LVu2;->f:LVu2;

    if-eq v2, v3, :cond_0

    sget-object v2, LVu2;->d:LVu2;

    invoke-virtual {v1, v2, p1}, Lsv2;->v(LVu2;Ljava/lang/String;)I

    :cond_0
    iget-object v1, p0, LAv2;->m:LhR;

    check-cast v1, Lgz2;

    invoke-virtual {v1, p1}, Lgz2;->o(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final c()V
    .locals 3

    invoke-virtual {p0}, LAv2;->i()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, LuJ1;->beginTransaction()V

    :try_start_0
    iget-object v0, p0, LAv2;->l:Lqv2;

    iget-object v1, p0, LAv2;->b:Ljava/lang/String;

    check-cast v0, Lsv2;

    invoke-virtual {v0, v1}, Lsv2;->i(Ljava/lang/String;)LVu2;

    move-result-object v0

    iget-object v1, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->workProgressDao()Liv2;

    move-result-object v1

    iget-object v2, p0, LAv2;->b:Ljava/lang/String;

    check-cast v1, LRQ1;

    invoke-virtual {v1, v2}, LRQ1;->c(Ljava/lang/String;)V

    if-nez v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LAv2;->f(Z)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    sget-object v1, LVu2;->b:LVu2;

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LAv2;->g:LAP0;

    invoke-virtual {p0, v0}, LAv2;->a(LAP0;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, LVu2;->a()Z

    move-result v0

    if-nez v0, :cond_2

    const/16 v0, -0x200

    iput v0, p0, LAv2;->r:I

    invoke-virtual {p0}, LAv2;->d()V

    :cond_2
    :goto_0
    iget-object v0, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    return-void

    :goto_1
    iget-object v1, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, LuJ1;->endTransaction()V

    throw v0

    :cond_3
    return-void
.end method

.method public final d()V
    .locals 7

    iget-object v0, p0, LAv2;->b:Ljava/lang/String;

    iget-object v1, p0, LAv2;->l:Lqv2;

    iget-object v2, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v2}, LuJ1;->beginTransaction()V

    const/4 v3, 0x1

    :try_start_0
    sget-object v4, LVu2;->a:LVu2;

    move-object v5, v1

    check-cast v5, Lsv2;

    invoke-virtual {v5, v4, v0}, Lsv2;->v(LVu2;Ljava/lang/String;)I

    iget-object v4, p0, LAv2;->i:Ltd1;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    move-object v6, v1

    check-cast v6, Lsv2;

    invoke-virtual {v6, v0, v4, v5}, Lsv2;->t(Ljava/lang/String;J)V

    iget-object v4, p0, LAv2;->d:Lpv2;

    iget v4, v4, Lpv2;->v:I

    move-object v5, v1

    check-cast v5, Lsv2;

    invoke-virtual {v5, v4, v0}, Lsv2;->r(ILjava/lang/String;)V

    check-cast v1, Lsv2;

    const-wide/16 v4, -0x1

    invoke-virtual {v1, v0, v4, v5}, Lsv2;->q(Ljava/lang/String;J)I

    invoke-virtual {v2}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2}, LuJ1;->endTransaction()V

    invoke-virtual {p0, v3}, LAv2;->f(Z)V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {v2}, LuJ1;->endTransaction()V

    invoke-virtual {p0, v3}, LAv2;->f(Z)V

    throw v0
.end method

.method public final e()V
    .locals 7

    iget-object v0, p0, LAv2;->b:Ljava/lang/String;

    iget-object v1, p0, LAv2;->l:Lqv2;

    iget-object v2, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v2}, LuJ1;->beginTransaction()V

    const/4 v3, 0x0

    :try_start_0
    iget-object v4, p0, LAv2;->i:Ltd1;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    move-object v6, v1

    check-cast v6, Lsv2;

    invoke-virtual {v6, v0, v4, v5}, Lsv2;->t(Ljava/lang/String;J)V

    sget-object v4, LVu2;->a:LVu2;

    move-object v5, v1

    check-cast v5, Lsv2;

    invoke-virtual {v5, v4, v0}, Lsv2;->v(LVu2;Ljava/lang/String;)I

    move-object v4, v1

    check-cast v4, Lsv2;

    invoke-virtual {v4, v0}, Lsv2;->s(Ljava/lang/String;)I

    iget-object v4, p0, LAv2;->d:Lpv2;

    iget v4, v4, Lpv2;->v:I

    move-object v5, v1

    check-cast v5, Lsv2;

    invoke-virtual {v5, v4, v0}, Lsv2;->r(ILjava/lang/String;)V

    move-object v4, v1

    check-cast v4, Lsv2;

    invoke-virtual {v4, v0}, Lsv2;->o(Ljava/lang/String;)V

    check-cast v1, Lsv2;

    const-wide/16 v4, -0x1

    invoke-virtual {v1, v0, v4, v5}, Lsv2;->q(Ljava/lang/String;J)I

    invoke-virtual {v2}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2}, LuJ1;->endTransaction()V

    invoke-virtual {p0, v3}, LAv2;->f(Z)V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {v2}, LuJ1;->endTransaction()V

    invoke-virtual {p0, v3}, LAv2;->f(Z)V

    throw v0
.end method

.method public final f(Z)V
    .locals 4

    iget-object v0, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, LuJ1;->beginTransaction()V

    :try_start_0
    iget-object v0, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v0

    check-cast v0, Lsv2;

    invoke-virtual {v0}, Lsv2;->n()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LAv2;->a:Landroid/content/Context;

    const-class v1, Landroidx/work/impl/background/systemalarm/RescheduleReceiver;

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, LZj1;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    if-eqz p1, :cond_1

    iget-object v0, p0, LAv2;->l:Lqv2;

    sget-object v1, LVu2;->a:LVu2;

    iget-object v2, p0, LAv2;->b:Ljava/lang/String;

    check-cast v0, Lsv2;

    invoke-virtual {v0, v1, v2}, Lsv2;->v(LVu2;Ljava/lang/String;)I

    iget-object v0, p0, LAv2;->l:Lqv2;

    iget-object v1, p0, LAv2;->b:Ljava/lang/String;

    iget v2, p0, LAv2;->r:I

    check-cast v0, Lsv2;

    invoke-virtual {v0, v2, v1}, Lsv2;->w(ILjava/lang/String;)V

    iget-object v0, p0, LAv2;->l:Lqv2;

    iget-object v1, p0, LAv2;->b:Ljava/lang/String;

    check-cast v0, Lsv2;

    const-wide/16 v2, -0x1

    invoke-virtual {v0, v1, v2, v3}, Lsv2;->q(Ljava/lang/String;J)I

    :cond_1
    iget-object v0, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    iget-object v0, p0, LAv2;->p:LnS1;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v0, p1}, LnS1;->h(Ljava/lang/Object;)Z

    return-void

    :goto_1
    iget-object v0, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, LuJ1;->endTransaction()V

    throw p1
.end method

.method public final g()V
    .locals 6

    iget-object v0, p0, LAv2;->l:Lqv2;

    check-cast v0, Lsv2;

    iget-object v1, p0, LAv2;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lsv2;->i(Ljava/lang/String;)LVu2;

    move-result-object v0

    sget-object v2, LVu2;->b:LVu2;

    const-string v3, "Status for "

    sget-object v4, LAv2;->s:Ljava/lang/String;

    if-ne v0, v2, :cond_0

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " is RUNNING; not doing any work and rescheduling for later execution"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v4, v1}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LAv2;->f(Z)V

    return-void

    :cond_0
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " is "

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " ; not doing any work"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v4, v0}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LAv2;->f(Z)V

    return-void
.end method

.method public final h()V
    .locals 7

    iget-object v0, p0, LAv2;->l:Lqv2;

    iget-object v1, p0, LAv2;->b:Ljava/lang/String;

    iget-object v2, p0, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v2}, LuJ1;->beginTransaction()V

    const/4 v3, 0x0

    :try_start_0
    invoke-virtual {p0, v1}, LAv2;->b(Ljava/lang/String;)V

    iget-object v4, p0, LAv2;->g:LAP0;

    check-cast v4, LxP0;

    iget-object v4, v4, LxP0;->a:LsJ;

    iget-object v5, p0, LAv2;->d:Lpv2;

    iget v5, v5, Lpv2;->v:I

    move-object v6, v0

    check-cast v6, Lsv2;

    invoke-virtual {v6, v5, v1}, Lsv2;->r(ILjava/lang/String;)V

    check-cast v0, Lsv2;

    invoke-virtual {v0, v1, v4}, Lsv2;->u(Ljava/lang/String;LsJ;)V

    invoke-virtual {v2}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2}, LuJ1;->endTransaction()V

    invoke-virtual {p0, v3}, LAv2;->f(Z)V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {v2}, LuJ1;->endTransaction()V

    invoke-virtual {p0, v3}, LAv2;->f(Z)V

    throw v0
.end method

.method public final i()Z
    .locals 5

    iget v0, p0, LAv2;->r:I

    const/16 v1, -0x100

    const/4 v2, 0x0

    if-eq v0, v1, :cond_1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    sget-object v1, LAv2;->s:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Work interrupted for "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, LAv2;->o:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, LAv2;->l:Lqv2;

    iget-object v1, p0, LAv2;->b:Ljava/lang/String;

    check-cast v0, Lsv2;

    invoke-virtual {v0, v1}, Lsv2;->i(Ljava/lang/String;)LVu2;

    move-result-object v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    invoke-virtual {p0, v2}, LAv2;->f(Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LVu2;->a()Z

    move-result v0

    xor-int/2addr v0, v1

    invoke-virtual {p0, v0}, LAv2;->f(Z)V

    :goto_0
    return v1

    :cond_1
    return v2
.end method

.method public final run()V
    .locals 25

    move-object/from16 v1, p0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Work [ id="

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v1, LAv2;->b:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ", tags={ "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v1, LAv2;->n:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v5, 0x1

    move v6, v5

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    if-eqz v6, :cond_0

    const/4 v6, 0x0

    goto :goto_1

    :cond_0
    const-string v8, ", "

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_1
    const-string v4, " } ]"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, LAv2;->o:Ljava/lang/String;

    iget-object v4, v1, LAv2;->d:Lpv2;

    const-string v0, "Delaying execution for "

    invoke-virtual {v1}, LAv2;->i()Z

    move-result v6

    if-eqz v6, :cond_2

    goto/16 :goto_a

    :cond_2
    iget-object v6, v1, LAv2;->k:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v6}, LuJ1;->beginTransaction()V

    :try_start_0
    iget-object v7, v4, Lpv2;->b:LVu2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v9, v4, Lpv2;->d:Ljava/lang/String;

    iget-object v10, v4, Lpv2;->c:Ljava/lang/String;

    sget-object v11, LVu2;->a:LVu2;

    sget-object v12, LAv2;->s:Ljava/lang/String;

    if-eq v7, v11, :cond_3

    :try_start_1
    invoke-virtual {v1}, LAv2;->g()V

    invoke-virtual {v6}, LuJ1;->setTransactionSuccessful()V

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " is not in ENQUEUED state. Nothing more to do"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v12, v2}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v6}, LuJ1;->endTransaction()V

    return-void

    :catchall_0
    move-exception v0

    goto/16 :goto_d

    :cond_3
    :try_start_2
    invoke-virtual {v4}, Lpv2;->c()Z

    move-result v7

    if-nez v7, :cond_5

    iget-object v7, v4, Lpv2;->b:LVu2;

    if-ne v7, v11, :cond_4

    iget v7, v4, Lpv2;->k:I

    if-lez v7, :cond_4

    move v7, v5

    goto :goto_2

    :cond_4
    const/4 v7, 0x0

    :goto_2
    if-eqz v7, :cond_6

    :cond_5
    iget-object v7, v1, LAv2;->i:Ltd1;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    invoke-virtual {v4}, Lpv2;->a()J

    move-result-wide v15

    cmp-long v7, v13, v15

    if-gez v7, :cond_6

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " because it is being executed before schedule."

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v5}, LAv2;->f(Z)V

    invoke-virtual {v6}, LuJ1;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v6}, LuJ1;->endTransaction()V

    return-void

    :cond_6
    :try_start_3
    invoke-virtual {v6}, LuJ1;->setTransactionSuccessful()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-virtual {v6}, LuJ1;->endTransaction()V

    invoke-virtual {v4}, Lpv2;->c()Z

    move-result v0

    iget-object v7, v1, LAv2;->l:Lqv2;

    iget-object v13, v1, LAv2;->h:LsD;

    if-eqz v0, :cond_7

    iget-object v0, v4, Lpv2;->e:LsJ;

    goto/16 :goto_8

    :cond_7
    iget-object v0, v13, LsD;->e:Lbz2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "className"

    invoke-static {v9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LGw0;->a:Ljava/lang/String;

    const/4 v14, 0x0

    :try_start_4
    invoke-static {v9}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0, v14}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    invoke-virtual {v0, v14}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const-string v15, "null cannot be cast to non-null type androidx.work.InputMerger"

    invoke-static {v0, v15}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LFw0;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v15

    sget-object v14, LGw0;->a:Ljava/lang/String;

    const-string v8, "Trouble instantiating "

    invoke-virtual {v8, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v15, v14, v8, v0}, Ly80;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    :goto_3
    if-nez v0, :cond_8

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    const-string v2, "Could not create Input Merger "

    invoke-virtual {v2, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v12, v2}, Ly80;->f(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, LAv2;->h()V

    goto/16 :goto_a

    :cond_8
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    iget-object v9, v4, Lpv2;->e:LsJ;

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v9, v7

    check-cast v9, Lsv2;

    iget-object v9, v9, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v14

    if-eqz v14, :cond_9

    const-string v15, "db.sql.room"

    const-string v5, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v14, v15, v5}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v5

    goto :goto_4

    :cond_9
    const/4 v5, 0x0

    :goto_4
    const-string v14, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)"

    const/4 v15, 0x1

    invoke-static {v15, v14}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v14

    if-nez v2, :cond_a

    invoke-virtual {v14, v15}, LwJ1;->a0(I)V

    goto :goto_5

    :cond_a
    invoke-virtual {v14, v15, v2}, LwJ1;->J(ILjava/lang/String;)V

    :goto_5
    invoke-virtual {v9}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 v15, 0x0

    invoke-static {v9, v14, v15}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object v9

    :try_start_5
    new-instance v15, Ljava/util/ArrayList;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    move-object/from16 v18, v5

    :try_start_6
    invoke-interface {v9}, Landroid/database/Cursor;->getCount()I

    move-result v5

    invoke-direct {v15, v5}, Ljava/util/ArrayList;-><init>(I)V

    :goto_6
    invoke-interface {v9}, Landroid/database/Cursor;->moveToNext()Z

    move-result v5

    if-eqz v5, :cond_c

    const/4 v5, 0x0

    invoke-interface {v9, v5}, Landroid/database/Cursor;->isNull(I)Z

    move-result v17

    if-eqz v17, :cond_b

    const/16 v17, 0x0

    goto :goto_7

    :cond_b
    invoke-interface {v9, v5}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v17

    :goto_7
    invoke-static/range {v17 .. v17}, LsJ;->a([B)LsJ;

    move-result-object v5

    invoke-virtual {v15, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    goto :goto_6

    :catchall_1
    move-exception v0

    goto/16 :goto_c

    :cond_c
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    if-eqz v18, :cond_d

    invoke-interface/range {v18 .. v18}, Lio/sentry/p0;->e()V

    :cond_d
    invoke-virtual {v14}, LwJ1;->release()V

    invoke-virtual {v8, v15}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v0, v8}, LFw0;->a(Ljava/util/ArrayList;)LsJ;

    move-result-object v0

    :goto_8
    new-instance v5, Landroidx/work/WorkerParameters;

    invoke-static {v2}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    move-result-object v8

    iget v4, v4, Lpv2;->k:I

    iget-object v9, v13, LsD;->a:Ljava/util/concurrent/ExecutorService;

    iget-object v13, v13, LsD;->d:Lyv2;

    new-instance v14, Ljv2;

    iget-object v15, v1, LAv2;->f:Lev2;

    invoke-direct {v14, v6, v15}, Ljv2;-><init>(Landroidx/work/impl/WorkDatabase;Lev2;)V

    move-object/from16 v16, v7

    new-instance v7, LSu2;

    move-object/from16 v17, v11

    iget-object v11, v1, LAv2;->j:Lrs1;

    invoke-direct {v7, v6, v11, v15}, LSu2;-><init>(Landroidx/work/impl/WorkDatabase;Lrs1;Lev2;)V

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-object v8, v5, Landroidx/work/WorkerParameters;->a:Ljava/util/UUID;

    iput-object v0, v5, Landroidx/work/WorkerParameters;->b:LsJ;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    iput-object v0, v5, Landroidx/work/WorkerParameters;->c:Ljava/util/HashSet;

    iget-object v0, v1, LAv2;->c:LpI1;

    iput-object v0, v5, Landroidx/work/WorkerParameters;->d:LpI1;

    iput v4, v5, Landroidx/work/WorkerParameters;->e:I

    iput-object v9, v5, Landroidx/work/WorkerParameters;->f:Ljava/util/concurrent/ExecutorService;

    iput-object v15, v5, Landroidx/work/WorkerParameters;->g:Lev2;

    iput-object v13, v5, Landroidx/work/WorkerParameters;->h:Lyv2;

    iput-object v14, v5, Landroidx/work/WorkerParameters;->i:Ljv2;

    iput-object v7, v5, Landroidx/work/WorkerParameters;->j:LSu2;

    iget-object v0, v1, LAv2;->e:LBP0;

    if-nez v0, :cond_e

    iget-object v0, v1, LAv2;->a:Landroid/content/Context;

    invoke-virtual {v13, v0, v10, v5}, Lzv2;->a(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)LBP0;

    move-result-object v0

    iput-object v0, v1, LAv2;->e:LBP0;

    :cond_e
    iget-object v0, v1, LAv2;->e:LBP0;

    if-nez v0, :cond_f

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Could not create Worker "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v12, v2}, Ly80;->f(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, LAv2;->h()V

    goto/16 :goto_a

    :cond_f
    invoke-virtual {v0}, LBP0;->isUsed()Z

    move-result v0

    if-eqz v0, :cond_10

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Received an already-used Worker "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "; Worker Factory should return new instances"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v12, v2}, Ly80;->f(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, LAv2;->h()V

    goto/16 :goto_a

    :cond_10
    iget-object v0, v1, LAv2;->e:LBP0;

    invoke-virtual {v0}, LBP0;->setUsed()V

    invoke-virtual {v6}, LuJ1;->beginTransaction()V

    :try_start_7
    move-object/from16 v0, v16

    check-cast v0, Lsv2;

    invoke-virtual {v0, v2}, Lsv2;->i(Ljava/lang/String;)LVu2;

    move-result-object v0

    move-object/from16 v3, v17

    if-ne v0, v3, :cond_11

    sget-object v0, LVu2;->b:LVu2;

    move-object/from16 v3, v16

    check-cast v3, Lsv2;

    invoke-virtual {v3, v0, v2}, Lsv2;->v(LVu2;Ljava/lang/String;)I

    move-object/from16 v0, v16

    check-cast v0, Lsv2;

    invoke-virtual {v0, v2}, Lsv2;->p(Ljava/lang/String;)I

    move-object/from16 v0, v16

    check-cast v0, Lsv2;

    const/16 v3, -0x100

    invoke-virtual {v0, v3, v2}, Lsv2;->w(ILjava/lang/String;)V

    const/4 v5, 0x1

    goto :goto_9

    :catchall_2
    move-exception v0

    goto :goto_b

    :cond_11
    const/4 v5, 0x0

    :goto_9
    invoke-virtual {v6}, LuJ1;->setTransactionSuccessful()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    invoke-virtual {v6}, LuJ1;->endTransaction()V

    if-eqz v5, :cond_13

    invoke-virtual {v1}, LAv2;->i()Z

    move-result v0

    if-eqz v0, :cond_12

    goto :goto_a

    :cond_12
    new-instance v19, LQu2;

    iget-object v0, v1, LAv2;->e:LBP0;

    iget-object v2, v1, LAv2;->f:Lev2;

    iget-object v3, v1, LAv2;->a:Landroid/content/Context;

    iget-object v4, v1, LAv2;->d:Lpv2;

    move-object/from16 v22, v0

    move-object/from16 v24, v2

    move-object/from16 v20, v3

    move-object/from16 v21, v4

    move-object/from16 v23, v7

    invoke-direct/range {v19 .. v24}, LQu2;-><init>(Landroid/content/Context;Lpv2;LBP0;LSu2;Lev2;)V

    move-object/from16 v0, v19

    iget-object v2, v15, Lev2;->d:Lkp;

    invoke-virtual {v2, v0}, Lkp;->execute(Ljava/lang/Runnable;)V

    new-instance v2, Lhr2;

    const/4 v3, 0x6

    iget-object v0, v0, LQu2;->a:LnS1;

    invoke-direct {v2, v3, v1, v0}, Lhr2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lv9;

    const/4 v4, 0x7

    invoke-direct {v3, v4}, Lv9;-><init>(I)V

    iget-object v4, v1, LAv2;->q:LnS1;

    invoke-virtual {v4, v2, v3}, La1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    new-instance v2, Lp80;

    const/16 v3, 0x15

    invoke-direct {v2, v3, v1, v0}, Lp80;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v3, v15, Lev2;->d:Lkp;

    invoke-virtual {v0, v2, v3}, La1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    iget-object v0, v1, LAv2;->o:Ljava/lang/String;

    new-instance v2, Lp80;

    const/16 v3, 0x16

    invoke-direct {v2, v3, v1, v0}, Lp80;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v0, v15, Lev2;->a:LDQ1;

    invoke-virtual {v4, v2, v0}, La1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    goto :goto_a

    :cond_13
    invoke-virtual {v1}, LAv2;->g()V

    :goto_a
    return-void

    :goto_b
    invoke-virtual {v6}, LuJ1;->endTransaction()V

    throw v0

    :catchall_3
    move-exception v0

    move-object/from16 v18, v5

    :goto_c
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    if-eqz v18, :cond_14

    invoke-interface/range {v18 .. v18}, Lio/sentry/p0;->e()V

    :cond_14
    invoke-virtual {v14}, LwJ1;->release()V

    throw v0

    :goto_d
    invoke-virtual {v6}, LuJ1;->endTransaction()V

    throw v0
.end method
