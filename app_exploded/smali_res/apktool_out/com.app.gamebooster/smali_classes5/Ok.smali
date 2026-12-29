.class public final LOk;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LlI0;
.implements LC50;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lq41;LQU1;LBm2;LOk;Ljava/util/List;)V
    .locals 1

    const-string v0, "strings"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "contextExtensions"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOk;->a:Ljava/lang/Object;

    iput-object p2, p0, LOk;->b:Ljava/lang/Object;

    iput-object p3, p0, LOk;->c:Ljava/lang/Object;

    iput-object p4, p0, LOk;->d:Ljava/lang/Object;

    iput-object p5, p0, LOk;->e:Ljava/lang/Object;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LOk;->f:Ljava/lang/Object;

    sget-object p1, Lg01;->a:Lf01;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf01;->a()Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LOk;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public B(Lo41;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LOk;->a:Ljava/lang/Object;

    check-cast v0, LXx2;

    invoke-static {v0, p1, p2}, LXx2;->u(LXx2;Lo41;Ljava/lang/Object;)LKD;

    move-result-object p2

    iget-object v0, p0, LOk;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public a()V
    .locals 7

    iget-object v0, p0, LOk;->c:Ljava/lang/Object;

    check-cast v0, LXx2;

    iget-object v1, p0, LOk;->e:Ljava/lang/Object;

    check-cast v1, Lkx;

    iget-object v2, p0, LOk;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    const-string v3, "arguments"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, LeY1;->b:Lkx;

    invoke-virtual {v1, v3}, Lkx;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_0

    goto :goto_1

    :cond_0
    const-string v3, "value"

    invoke-static {v3}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v5, v3, LjE0;

    const/4 v6, 0x0

    if-eqz v5, :cond_1

    check-cast v3, LjE0;

    goto :goto_0

    :cond_1
    move-object v3, v6

    :goto_0
    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    iget-object v3, v3, LKD;->a:Ljava/lang/Object;

    instance-of v5, v3, LhE0;

    if-eqz v5, :cond_3

    move-object v6, v3

    check-cast v6, LhE0;

    :cond_3
    if-nez v6, :cond_4

    goto :goto_1

    :cond_4
    iget-object v3, v6, LhE0;->a:Lnx;

    iget-object v3, v3, Lnx;->a:Lkx;

    invoke-virtual {v0, v3}, LXx2;->S(Lkx;)Z

    move-result v4

    :goto_1
    if-eqz v4, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual {v0, v1}, LXx2;->S(Lkx;)Z

    move-result v0

    if-eqz v0, :cond_6

    :goto_2
    return-void

    :cond_6
    iget-object v0, p0, LOk;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    new-instance v1, LJd;

    iget-object v3, p0, LOk;->d:Ljava/lang/Object;

    check-cast v3, Ldx;

    invoke-interface {v3}, Ldx;->h()LKU1;

    move-result-object v3

    iget-object v4, p0, LOk;->g:Ljava/lang/Object;

    check-cast v4, LIX1;

    invoke-direct {v1, v3, v2, v4}, LJd;-><init>(LKU1;Ljava/util/Map;LIX1;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public b(Landroid/app/Activity;)V
    .locals 3

    iget-object v0, p0, LOk;->f:Ljava/lang/Object;

    check-cast v0, Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    invoke-virtual {p0}, LOk;->e()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :cond_0
    :try_start_1
    new-instance v1, Lio/sentry/android/core/b;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lio/sentry/android/core/b;-><init>(LOk;Landroid/app/Activity;I)V

    const-string v2, "FrameMetricsAggregator.add"

    invoke-virtual {p0, v1, v2}, LOk;->f(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {p0}, LOk;->c()Lio/sentry/android/core/c;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v2, p0, LOk;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/WeakHashMap;

    invoke-virtual {v2, p1, v1}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :catchall_0
    move-exception p1

    :try_start_2
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw p1
.end method

.method public c()Lio/sentry/android/core/c;
    .locals 8

    invoke-virtual {p0}, LOk;->e()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LOk;->g:Ljava/lang/Object;

    check-cast v0, Lio/sentry/util/f;

    invoke-virtual {v0}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    const/4 v0, 0x0

    return-object v0

    :cond_1
    iget-object v0, p0, LOk;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/util/f;

    invoke-virtual {v0}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/core/app/FrameMetricsAggregator;

    iget-object v0, v0, Landroidx/core/app/FrameMetricsAggregator;->a:Laa;

    iget-object v0, v0, Laa;->b:Ljava/lang/Object;

    check-cast v0, [Landroid/util/SparseIntArray;

    array-length v1, v0

    const/4 v2, 0x0

    if-lez v1, :cond_5

    aget-object v0, v0, v2

    if-eqz v0, :cond_5

    move v1, v2

    move v3, v1

    move v4, v3

    :goto_1
    invoke-virtual {v0}, Landroid/util/SparseIntArray;->size()I

    move-result v5

    if-ge v2, v5, :cond_4

    invoke-virtual {v0, v2}, Landroid/util/SparseIntArray;->keyAt(I)I

    move-result v5

    invoke-virtual {v0, v2}, Landroid/util/SparseIntArray;->valueAt(I)I

    move-result v6

    add-int/2addr v1, v6

    const/16 v7, 0x2bc

    if-le v5, v7, :cond_2

    add-int/2addr v4, v6

    goto :goto_2

    :cond_2
    const/16 v7, 0x10

    if-le v5, v7, :cond_3

    add-int/2addr v3, v6

    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_4
    move v2, v1

    goto :goto_3

    :cond_5
    move v3, v2

    move v4, v3

    :goto_3
    new-instance v0, Lio/sentry/android/core/c;

    invoke-direct {v0, v2, v3, v4}, Lio/sentry/android/core/c;-><init>(III)V

    return-object v0
.end method

.method public d(I)Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, LOk;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-nez v0, :cond_1

    iget-object v0, p0, LOk;->d:Ljava/lang/Object;

    check-cast v0, LOk;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LOk;->d(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1

    :cond_1
    return-object v0
.end method

.method public e()Z
    .locals 2

    iget-object v0, p0, LOk;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v1, p0, LOk;->g:Ljava/lang/Object;

    check-cast v1, Lio/sentry/util/f;

    invoke-virtual {v1}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableFramesTracking()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lio/sentry/android/core/SentryAndroidOptions;->isEnablePerformanceV2()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public f(Ljava/lang/Runnable;Ljava/lang/String;)V
    .locals 3

    :try_start_0
    sget-object v0, Lio/sentry/android/core/internal/util/e;->a:Lio/sentry/android/core/internal/util/e;

    invoke-virtual {v0}, Lio/sentry/android/core/internal/util/e;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void

    :cond_0
    iget-object v0, p0, LOk;->e:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/T;

    new-instance v1, Lio/sentry/android/core/w0;

    const/4 v2, 0x1

    invoke-direct {v1, p0, p1, p2, v2}, Lio/sentry/android/core/w0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object p1, v0, Lio/sentry/android/core/T;->a:Ljava/lang/Object;

    check-cast p1, Landroid/os/Handler;

    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    if-eqz p2, :cond_1

    iget-object p1, p0, LOk;->b:Ljava/lang/Object;

    check-cast p1, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v1, "Failed to execute "

    invoke-virtual {v1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {p1, v0, p2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public g(Ljava/util/List;)LOk;
    .locals 7

    const-string v0, "typeParameters"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LOk;

    iget-object v0, p0, LOk;->a:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lq41;

    iget-object v0, p0, LOk;->b:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LQU1;

    iget-object v0, p0, LOk;->c:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LBm2;

    iget-object v0, p0, LOk;->e:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Ljava/util/List;

    move-object v5, p0

    invoke-direct/range {v1 .. v6}, LOk;-><init>(Lq41;LQU1;LBm2;LOk;Ljava/util/List;)V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LHu1;

    iget-object v2, v1, LOk;->f:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashMap;

    iget v3, v0, LHu1;->e:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget v0, v0, LHu1;->d:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v2, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public get()Ljava/lang/Object;
    .locals 11

    iget-object v0, p0, LOk;->a:Ljava/lang/Object;

    check-cast v0, Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Landroid/content/Context;

    iget-object v0, p0, LOk;->b:Ljava/lang/Object;

    check-cast v0, Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ld01;

    iget-object v0, p0, LOk;->c:Ljava/lang/Object;

    check-cast v0, Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LH20;

    iget-object v0, p0, LOk;->d:Ljava/lang/Object;

    check-cast v0, LpI1;

    invoke-virtual {v0}, LpI1;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, LbB0;

    iget-object v0, p0, LOk;->e:Ljava/lang/Object;

    check-cast v0, Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Ljava/util/concurrent/Executor;

    iget-object v0, p0, LOk;->f:Ljava/lang/Object;

    check-cast v0, Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lu42;

    new-instance v8, LTh1;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    new-instance v9, LQc1;

    const/16 v0, 0x9

    invoke-direct {v9, v0}, LQc1;-><init>(I)V

    iget-object v0, p0, LOk;->g:Ljava/lang/Object;

    check-cast v0, Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, LOx;

    new-instance v1, Lzk2;

    invoke-direct/range {v1 .. v10}, Lzk2;-><init>(Landroid/content/Context;Ld01;LH20;LbB0;Ljava/util/concurrent/Executor;Lu42;LBy;LBy;LOx;)V

    return-object v1
.end method

.method public m(Lo41;Lnx;)V
    .locals 2

    new-instance v0, LjE0;

    new-instance v1, LhE0;

    invoke-direct {v1, p2}, LhE0;-><init>(Lnx;)V

    invoke-direct {v0, v1}, LKD;-><init>(Ljava/lang/Object;)V

    iget-object p2, p0, LOk;->b:Ljava/lang/Object;

    check-cast p2, Ljava/util/HashMap;

    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public o(Lo41;)LmI0;
    .locals 2

    new-instance v0, LTs;

    iget-object v1, p0, LOk;->a:Ljava/lang/Object;

    check-cast v1, LXx2;

    invoke-direct {v0, v1, p1, p0}, LTs;-><init>(LXx2;Lo41;LOk;)V

    return-object v0
.end method

.method public q(Lo41;Lkx;Lo41;)V
    .locals 1

    new-instance v0, LB10;

    invoke-direct {v0, p2, p3}, LB10;-><init>(Lkx;Lo41;)V

    iget-object p2, p0, LOk;->b:Ljava/lang/Object;

    check-cast p2, Ljava/util/HashMap;

    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public u(Lkx;Lo41;)LlI0;
    .locals 3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LOk;->a:Ljava/lang/Object;

    check-cast v1, LXx2;

    sget-object v2, LIX1;->j9:Ltd1;

    invoke-virtual {v1, p1, v2, v0}, LXx2;->U(Lkx;LIX1;Ljava/util/List;)LOk;

    move-result-object p1

    new-instance v1, LO02;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object p1, v1, LO02;->b:Ljava/lang/Object;

    iput-object p0, v1, LO02;->c:Ljava/lang/Object;

    iput-object p2, v1, LO02;->d:Ljava/lang/Object;

    iput-object v0, v1, LO02;->e:Ljava/lang/Object;

    iput-object p1, v1, LO02;->a:Ljava/lang/Object;

    return-object v1
.end method
