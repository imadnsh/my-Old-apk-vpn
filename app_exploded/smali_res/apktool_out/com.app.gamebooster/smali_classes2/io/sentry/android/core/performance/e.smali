.class public final synthetic Lio/sentry/android/core/performance/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/MessageQueue$IdleHandler;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/performance/g;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/performance/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/performance/e;->a:Lio/sentry/android/core/performance/g;

    return-void
.end method


# virtual methods
.method public final queueIdle()Z
    .locals 11

    iget-object v0, p0, Lio/sentry/android/core/performance/e;->a:Lio/sentry/android/core/performance/g;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v1

    iput-wide v1, v0, Lio/sentry/android/core/performance/g;->c:J

    iget-object v1, v0, Lio/sentry/android/core/performance/g;->p:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v1, v0, Lio/sentry/android/core/performance/g;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v1

    if-nez v1, :cond_e

    iget-object v1, v0, Lio/sentry/android/core/performance/g;->r:Lcl2;

    if-eqz v1, :cond_0

    invoke-static {}, Lio/sentry/android/core/S;->q()Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_5

    :cond_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v1, v0, Lio/sentry/android/core/performance/g;->b:Ljava/lang/Boolean;

    iget-object v1, v0, Lio/sentry/android/core/performance/g;->a:Lio/sentry/android/core/performance/f;

    sget-object v3, Lio/sentry/android/core/performance/f;->UNKNOWN:Lio/sentry/android/core/performance/f;

    if-ne v1, v3, :cond_1

    sget-object v1, Lio/sentry/android/core/performance/f;->COLD:Lio/sentry/android/core/performance/f;

    iput-object v1, v0, Lio/sentry/android/core/performance/g;->a:Lio/sentry/android/core/performance/f;

    :cond_1
    iget-object v1, v0, Lio/sentry/android/core/performance/g;->i:Lio/sentry/android/core/y;

    const/4 v3, 0x0

    if-eqz v1, :cond_2

    iget-object v1, v1, Lio/sentry/android/core/y;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, v0, Lio/sentry/android/core/performance/g;->i:Lio/sentry/android/core/y;

    invoke-virtual {v1}, Lio/sentry/android/core/y;->close()V

    iput-object v3, v0, Lio/sentry/android/core/performance/g;->i:Lio/sentry/android/core/y;

    :cond_2
    iget-object v1, v0, Lio/sentry/android/core/performance/g;->j:Lio/sentry/android/core/i;

    const/4 v4, 0x1

    if-eqz v1, :cond_3

    iget-boolean v5, v1, Lio/sentry/android/core/i;->i:Z

    if-eqz v5, :cond_3

    invoke-virtual {v1, v4}, Lio/sentry/android/core/i;->b(Z)V

    iput-object v3, v0, Lio/sentry/android/core/performance/g;->j:Lio/sentry/android/core/i;

    :cond_3
    iget-object v1, v0, Lio/sentry/android/core/performance/g;->r:Lcl2;

    if-eqz v1, :cond_e

    iget-object v5, v0, Lio/sentry/android/core/performance/g;->q:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v5, v2, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v4

    if-eqz v4, :cond_e

    iget-object v4, v0, Lio/sentry/android/core/performance/g;->f:Lio/sentry/android/core/performance/h;

    invoke-virtual {v4}, Lio/sentry/android/core/performance/h;->e()Z

    move-result v5

    if-eqz v5, :cond_4

    iget-wide v5, v4, Lio/sentry/android/core/performance/h;->c:J

    invoke-virtual {v4}, Lio/sentry/android/core/performance/h;->a()J

    move-result-wide v7

    add-long/2addr v7, v5

    invoke-virtual {v0, v7, v8}, Lio/sentry/android/core/performance/g;->i(J)V

    goto :goto_0

    :cond_4
    iget-object v4, v0, Lio/sentry/android/core/performance/g;->w:Landroid/app/ApplicationStartInfo;

    if-eqz v4, :cond_5

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x23

    if-lt v5, v6, :cond_5

    :try_start_0
    invoke-static {v4}, Lsg0;->k(Landroid/app/ApplicationStartInfo;)Ljava/util/Map;

    move-result-object v4

    const/4 v5, 0x2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Long;

    if-eqz v4, :cond_5

    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    invoke-virtual {v5, v6, v7}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, Lio/sentry/android/core/performance/g;->i(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    :cond_5
    sget-wide v4, Lio/sentry/android/core/performance/g;->y:J

    invoke-virtual {v0, v4, v5}, Lio/sentry/android/core/performance/g;->i(J)V

    :goto_0
    iget-object v0, v1, Lcl2;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/ActivityLifecycleIntegration;

    iget-object v1, v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    if-eqz v1, :cond_e

    iget-object v1, v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v1, :cond_e

    iget-boolean v1, v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->e:Z

    if-nez v1, :cond_6

    goto/16 :goto_5

    :cond_6
    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v1

    iput-object v3, v1, Lio/sentry/android/core/performance/g;->k:LO02;

    iget-object v4, v1, Lio/sentry/android/core/performance/g;->d:Lio/sentry/android/core/performance/h;

    invoke-virtual {v4}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v4}, Lio/sentry/android/core/performance/h;->e()Z

    move-result v5

    if-eqz v5, :cond_7

    goto :goto_1

    :cond_7
    iget-object v4, v1, Lio/sentry/android/core/performance/g;->e:Lio/sentry/android/core/performance/h;

    :goto_1
    invoke-virtual {v4}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v5

    if-eqz v5, :cond_e

    invoke-virtual {v4}, Lio/sentry/android/core/performance/h;->e()Z

    move-result v5

    if-nez v5, :cond_8

    goto/16 :goto_5

    :cond_8
    invoke-virtual {v4}, Lio/sentry/android/core/performance/h;->b()Lio/sentry/y2;

    move-result-object v5

    invoke-virtual {v4}, Lio/sentry/android/core/performance/h;->e()Z

    move-result v6

    if-eqz v6, :cond_a

    new-instance v6, Lio/sentry/y2;

    invoke-virtual {v4}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v7

    if-eqz v7, :cond_9

    iget-wide v7, v4, Lio/sentry/android/core/performance/h;->b:J

    invoke-virtual {v4}, Lio/sentry/android/core/performance/h;->a()J

    move-result-wide v9

    add-long/2addr v9, v7

    goto :goto_2

    :cond_9
    const-wide/16 v9, 0x0

    :goto_2
    const-wide/32 v7, 0xf4240

    mul-long/2addr v9, v7

    invoke-direct {v6, v9, v10}, Lio/sentry/y2;-><init>(J)V

    goto :goto_3

    :cond_a
    move-object v6, v3

    :goto_3
    if-eqz v5, :cond_e

    if-nez v6, :cond_b

    goto :goto_5

    :cond_b
    iput-object v6, v1, Lio/sentry/android/core/performance/g;->v:Lio/sentry/b2;

    iget-object v4, v1, Lio/sentry/android/core/performance/g;->x:Lio/sentry/internal/debugmeta/c;

    iget-object v4, v4, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast v4, Lio/sentry/util/a;

    invoke-virtual {v4}, Lio/sentry/util/a;->c()V

    invoke-virtual {v4}, Lio/sentry/util/a;->close()V

    iget-boolean v1, v1, Lio/sentry/android/core/performance/g;->m:Z

    if-eqz v1, :cond_e

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v1

    new-instance v4, Lio/sentry/q3;

    invoke-direct {v4}, Lio/sentry/q3;-><init>()V

    sget-object v7, Lio/sentry/H1;->OFF:Lio/sentry/H1;

    iput-object v7, v4, Lio/sentry/k3;->b:Lio/sentry/H1;

    iput-object v5, v4, Lio/sentry/k3;->a:Lio/sentry/b2;

    const-string v5, "auto.app.start"

    iput-object v5, v4, Lio/sentry/k3;->d:Ljava/lang/String;

    iput-boolean v2, v4, Lio/sentry/q3;->e:Z

    new-instance v5, Lio/sentry/p3;

    sget-object v7, Lio/sentry/protocol/H;->COMPONENT:Lio/sentry/protocol/H;

    const-string v8, "app.start"

    const-string v9, "App Start"

    invoke-direct {v5, v9, v7, v8, v3}, Lio/sentry/p3;-><init>(Ljava/lang/String;Lio/sentry/protocol/H;Ljava/lang/String;LO02;)V

    iget-object v0, v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    invoke-virtual {v0, v5, v4}, Lio/sentry/M1;->x(Lio/sentry/p3;Lio/sentry/q3;)Lio/sentry/r0;

    move-result-object v0

    invoke-virtual {v1}, Lio/sentry/android/core/performance/g;->a()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_c

    const-string v5, "app.vitals.start.reason"

    invoke-interface {v0, v4, v5}, Lio/sentry/p0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_c
    invoke-interface {v0}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object v4

    iget-object v4, v4, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    iput-object v4, v1, Lio/sentry/android/core/performance/g;->s:Lio/sentry/protocol/w;

    invoke-interface {v0}, Lio/sentry/p0;->b()Lio/sentry/a3;

    move-result-object v4

    invoke-virtual {v4}, Lio/sentry/a3;->a()Ljava/lang/String;

    move-result-object v4

    iput-object v4, v1, Lio/sentry/android/core/performance/g;->t:Ljava/lang/String;

    invoke-interface {v0}, Lio/sentry/p0;->n()Lio/sentry/d;

    move-result-object v4

    if-nez v4, :cond_d

    goto :goto_4

    :cond_d
    iget-object v3, v4, Lio/sentry/d;->a:Ljava/lang/String;

    :goto_4
    iput-object v3, v1, Lio/sentry/android/core/performance/g;->u:Ljava/lang/String;

    sget-object v1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, v1, v6}, Lio/sentry/p0;->v(Lio/sentry/l3;Lio/sentry/b2;)V

    :cond_e
    :goto_5
    return v2
.end method
