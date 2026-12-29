.class public abstract Liu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    iput p1, p0, Liu;->a:I

    packed-switch p1, :pswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Lgz2;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Lgz2;-><init>(IB)V

    iput-object p1, p0, Liu;->b:Ljava/lang/Object;

    return-void

    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, LnS1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liu;->b:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public static a(LZu2;Ljava/lang/String;)V
    .locals 10

    iget-object v0, p0, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v1

    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->dependencyDao()LhR;

    move-result-object v0

    new-instance v2, Ljava/util/LinkedList;

    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    invoke-virtual {v2, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    :goto_0
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v3

    const/4 v4, 0x1

    if-nez v3, :cond_6

    invoke-virtual {v2}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    move-object v5, v1

    check-cast v5, Lsv2;

    invoke-virtual {v5, v3}, Lsv2;->i(Ljava/lang/String;)LVu2;

    move-result-object v6

    sget-object v7, LVu2;->c:LVu2;

    if-eq v6, v7, :cond_5

    sget-object v7, LVu2;->d:LVu2;

    if-eq v6, v7, :cond_5

    iget-object v6, v5, Lsv2;->e:LK42;

    iget-object v5, v5, Lsv2;->a:Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v7

    if-eqz v7, :cond_0

    const-string v8, "db.sql.room"

    const-string v9, "androidx.work.impl.model.WorkSpecDao"

    invoke-interface {v7, v8, v9}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v7

    goto :goto_1

    :cond_0
    const/4 v7, 0x0

    :goto_1
    invoke-virtual {v5}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v6}, LG;->a()LA32;

    move-result-object v8

    if-nez v3, :cond_1

    invoke-interface {v8, v4}, Ly32;->a0(I)V

    goto :goto_2

    :cond_1
    invoke-interface {v8, v4, v3}, Ly32;->J(ILjava/lang/String;)V

    :goto_2
    invoke-virtual {v5}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v8}, LA32;->n()I

    invoke-virtual {v5}, LuJ1;->setTransactionSuccessful()V

    if-eqz v7, :cond_2

    sget-object v4, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v7, v4}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p0

    goto :goto_4

    :cond_2
    :goto_3
    invoke-virtual {v5}, LuJ1;->endTransaction()V

    if-eqz v7, :cond_3

    invoke-interface {v7}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v6, v8}, LG;->l(LA32;)V

    goto :goto_5

    :goto_4
    invoke-virtual {v5}, LuJ1;->endTransaction()V

    if-eqz v7, :cond_4

    invoke-interface {v7}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v6, v8}, LG;->l(LA32;)V

    throw p0

    :cond_5
    :goto_5
    move-object v4, v0

    check-cast v4, Lgz2;

    invoke-virtual {v4, v3}, Lgz2;->o(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_6
    iget-object v0, p0, LZu2;->f:Lrs1;

    const-string v1, "Processor cancelling "

    iget-object v2, v0, Lrs1;->k:Ljava/lang/Object;

    monitor-enter v2

    :try_start_1
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v3

    sget-object v5, Lrs1;->l:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v5, v1}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, v0, Lrs1;->i:Ljava/util/HashSet;

    invoke-virtual {v1, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0, p1}, Lrs1;->b(Ljava/lang/String;)LAv2;

    move-result-object v0

    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-static {p1, v0, v4}, Lrs1;->d(Ljava/lang/String;LAv2;I)Z

    iget-object p0, p0, LZu2;->e:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LiM1;

    invoke-interface {v0, p1}, LiM1;->b(Ljava/lang/String;)V

    goto :goto_6

    :cond_7
    return-void

    :catchall_1
    move-exception p0

    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p0
.end method


# virtual methods
.method public abstract b()V
.end method

.method public abstract c()Ljava/util/List;
.end method

.method public final run()V
    .locals 3

    iget v0, p0, Liu;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Liu;->b:Ljava/lang/Object;

    check-cast v0, LnS1;

    :try_start_0
    invoke-virtual {p0}, Liu;->c()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, LnS1;->h(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-virtual {v0, v1}, LnS1;->i(Ljava/lang/Throwable;)Z

    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, Liu;->b:Ljava/lang/Object;

    check-cast v0, Lgz2;

    :try_start_1
    invoke-virtual {p0}, Liu;->b()V

    sget-object v1, Lgz2;->d:LLf1;

    invoke-virtual {v0, v1}, Lgz2;->q(LMf1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v1

    new-instance v2, LJf1;

    invoke-direct {v2, v1}, LJf1;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v0, v2}, Lgz2;->q(LMf1;)V

    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
