.class public final LEi0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LiM1;
.implements LYd1;
.implements LN20;


# static fields
.field public static final o:Ljava/lang/String;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/HashMap;

.field public final c:LIQ;

.field public d:Z

.field public final e:Ljava/lang/Object;

.field public final f:LPH1;

.field public final g:Lrs1;

.field public final h:LhL1;

.field public final i:LsD;

.field public final j:Ljava/util/HashMap;

.field public k:Ljava/lang/Boolean;

.field public final l:Lr11;

.field public final m:Lv62;

.field public final n:LyU;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "GreedyScheduler"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LEi0;->o:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LsD;Ljd2;Lrs1;LhL1;Lv62;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LEi0;->b:Ljava/util/HashMap;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LEi0;->e:Ljava/lang/Object;

    new-instance v0, LPH1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LPH1;-><init>(I)V

    iput-object v0, p0, LEi0;->f:LPH1;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LEi0;->j:Ljava/util/HashMap;

    iput-object p1, p0, LEi0;->a:Landroid/content/Context;

    iget-object p1, p2, LsD;->f:LO5;

    new-instance v0, LIQ;

    iget-object v1, p2, LsD;->c:Ltd1;

    invoke-direct {v0, p0, p1, v1}, LIQ;-><init>(LEi0;LO5;Ltd1;)V

    iput-object v0, p0, LEi0;->c:LIQ;

    new-instance v0, LyU;

    invoke-direct {v0, p1, p5}, LyU;-><init>(LO5;LhL1;)V

    iput-object v0, p0, LEi0;->n:LyU;

    iput-object p6, p0, LEi0;->m:Lv62;

    new-instance p1, Lr11;

    invoke-direct {p1, p3}, Lr11;-><init>(Ljd2;)V

    iput-object p1, p0, LEi0;->l:Lr11;

    iput-object p2, p0, LEi0;->i:LsD;

    iput-object p4, p0, LEi0;->g:Lrs1;

    iput-object p5, p0, LEi0;->h:LhL1;

    return-void
.end method


# virtual methods
.method public final a(LTu2;Z)V
    .locals 5

    iget-object v0, p0, LEi0;->f:LPH1;

    invoke-virtual {v0, p1}, LPH1;->j(LTu2;)LRZ1;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, LEi0;->n:LyU;

    invoke-virtual {v1, v0}, LyU;->a(LRZ1;)V

    :cond_0
    iget-object v0, p0, LEi0;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LEi0;->b:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LZA0;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v1, :cond_1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    sget-object v2, LEi0;->o:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Stopping tracking for "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-interface {v1, v0}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    if-nez p2, :cond_2

    iget-object p2, p0, LEi0;->e:Ljava/lang/Object;

    monitor-enter p2

    :try_start_1
    iget-object v0, p0, LEi0;->j:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit p2

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_2
    return-void

    :catchall_1
    move-exception p1

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1
.end method

.method public final b(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, LEi0;->k:Ljava/lang/Boolean;

    if-nez v0, :cond_0

    iget-object v0, p0, LEi0;->a:Landroid/content/Context;

    iget-object v1, p0, LEi0;->i:LsD;

    invoke-static {v0, v1}, Los1;->a(Landroid/content/Context;LsD;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, LEi0;->k:Ljava/lang/Boolean;

    :cond_0
    iget-object v0, p0, LEi0;->k:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    sget-object v1, LEi0;->o:Ljava/lang/String;

    if-nez v0, :cond_1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p1

    const-string v0, "Ignoring schedule request in non-main process"

    invoke-virtual {p1, v1, v0}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1
    iget-boolean v0, p0, LEi0;->d:Z

    if-nez v0, :cond_2

    iget-object v0, p0, LEi0;->g:Lrs1;

    invoke-virtual {v0, p0}, Lrs1;->a(LN20;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LEi0;->d:Z

    :cond_2
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Cancelling work ID "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, LEi0;->c:LIQ;

    if-eqz v0, :cond_3

    iget-object v1, v0, LIQ;->d:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Runnable;

    if-eqz v1, :cond_3

    iget-object v0, v0, LIQ;->b:LO5;

    iget-object v0, v0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    :cond_3
    iget-object v0, p0, LEi0;->f:LPH1;

    invoke-virtual {v0, p1}, LPH1;->k(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LRZ1;

    iget-object v1, p0, LEi0;->n:LyU;

    invoke-virtual {v1, v0}, LyU;->a(LRZ1;)V

    iget-object v1, p0, LEi0;->h:LhL1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v2, -0x200

    invoke-virtual {v1, v0, v2}, LhL1;->g(LRZ1;I)V

    goto :goto_0

    :cond_4
    return-void
.end method

.method public final varargs c([Lpv2;)V
    .locals 14

    iget-object v0, p0, LEi0;->k:Ljava/lang/Boolean;

    if-nez v0, :cond_0

    iget-object v0, p0, LEi0;->a:Landroid/content/Context;

    iget-object v1, p0, LEi0;->i:LsD;

    invoke-static {v0, v1}, Los1;->a(Landroid/content/Context;LsD;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, LEi0;->k:Ljava/lang/Boolean;

    :cond_0
    iget-object v0, p0, LEi0;->k:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p1

    sget-object v0, LEi0;->o:Ljava/lang/String;

    const-string v1, "Ignoring schedule request in a secondary process"

    invoke-virtual {p1, v0, v1}, Ly80;->k(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1
    iget-boolean v0, p0, LEi0;->d:Z

    if-nez v0, :cond_2

    iget-object v0, p0, LEi0;->g:Lrs1;

    invoke-virtual {v0, p0}, Lrs1;->a(LN20;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LEi0;->d:Z

    :cond_2
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    array-length v2, p1

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v2, :cond_b

    aget-object v5, p1, v4

    invoke-static {v5}, LXo2;->a(Lpv2;)LTu2;

    move-result-object v6

    iget-object v7, p0, LEi0;->f:LPH1;

    invoke-virtual {v7, v6}, LPH1;->g(LTu2;)Z

    move-result v6

    if-eqz v6, :cond_3

    goto/16 :goto_2

    :cond_3
    iget-object v6, p0, LEi0;->e:Ljava/lang/Object;

    monitor-enter v6

    :try_start_0
    invoke-static {v5}, LXo2;->a(Lpv2;)LTu2;

    move-result-object v7

    iget-object v8, p0, LEi0;->j:Ljava/util/HashMap;

    invoke-virtual {v8, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LDi0;

    if-nez v8, :cond_4

    new-instance v8, LDi0;

    iget v9, v5, Lpv2;->k:I

    iget-object v10, p0, LEi0;->i:LsD;

    iget-object v10, v10, LsD;->c:Ltd1;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    invoke-direct {v8, v9, v10, v11}, LDi0;-><init>(IJ)V

    iget-object v9, p0, LEi0;->j:Ljava/util/HashMap;

    invoke-virtual {v9, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :cond_4
    :goto_1
    iget-wide v9, v8, LDi0;->b:J

    iget v7, v5, Lpv2;->k:I

    iget v8, v8, LDi0;->a:I

    sub-int/2addr v7, v8

    add-int/lit8 v7, v7, -0x5

    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    move-result v7

    int-to-long v7, v7

    const-wide/16 v11, 0x7530

    mul-long/2addr v7, v11

    add-long/2addr v7, v9

    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v5}, Lpv2;->a()J

    move-result-wide v9

    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v6

    iget-object v8, p0, LEi0;->i:LsD;

    iget-object v8, v8, LsD;->c:Ltd1;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iget-object v10, v5, Lpv2;->b:LVu2;

    sget-object v11, LVu2;->a:LVu2;

    if-ne v10, v11, :cond_a

    cmp-long v8, v8, v6

    if-gez v8, :cond_6

    iget-object v8, p0, LEi0;->c:LIQ;

    if-eqz v8, :cond_a

    iget-object v9, v8, LIQ;->b:LO5;

    iget-object v10, v8, LIQ;->d:Ljava/util/HashMap;

    iget-object v11, v5, Lpv2;->a:Ljava/lang/String;

    invoke-virtual {v10, v11}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Runnable;

    if-eqz v11, :cond_5

    iget-object v12, v9, LO5;->b:Ljava/lang/Object;

    check-cast v12, Landroid/os/Handler;

    invoke-virtual {v12, v11}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    :cond_5
    new-instance v11, Lpf0;

    const/16 v12, 0x1d

    const/4 v13, 0x0

    invoke-direct {v11, v8, v13, v5, v12}, Lpf0;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    iget-object v5, v5, Lpv2;->a:Ljava/lang/String;

    invoke-virtual {v10, v5, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v8, LIQ;->c:LCy;

    check-cast v5, Ltd1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    sub-long/2addr v6, v12

    iget-object v5, v9, LO5;->b:Ljava/lang/Object;

    check-cast v5, Landroid/os/Handler;

    invoke-virtual {v5, v11, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto/16 :goto_2

    :cond_6
    invoke-virtual {v5}, Lpv2;->b()Z

    move-result v6

    if-eqz v6, :cond_9

    iget-object v6, v5, Lpv2;->j:LpE;

    iget-boolean v7, v6, LpE;->c:Z

    if-eqz v7, :cond_7

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v6

    sget-object v7, LEi0;->o:Ljava/lang/String;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "Ignoring "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ". Requires device idle."

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v6, v7, v5}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    :cond_7
    invoke-virtual {v6}, LpE;->a()Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v6

    sget-object v7, LEi0;->o:Ljava/lang/String;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "Ignoring "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ". Requires ContentUri triggers."

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v6, v7, v5}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    :cond_8
    invoke-virtual {v0, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v5, v5, Lpv2;->a:Ljava/lang/String;

    invoke-virtual {v1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_9
    iget-object v6, p0, LEi0;->f:LPH1;

    invoke-static {v5}, LXo2;->a(Lpv2;)LTu2;

    move-result-object v7

    invoke-virtual {v6, v7}, LPH1;->g(LTu2;)Z

    move-result v6

    if-nez v6, :cond_a

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v6

    sget-object v7, LEi0;->o:Ljava/lang/String;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "Starting work for "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v9, v5, Lpv2;->a:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v7, v8}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v6, p0, LEi0;->f:LPH1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, LXo2;->a(Lpv2;)LTu2;

    move-result-object v5

    invoke-virtual {v6, v5}, LPH1;->m(LTu2;)LRZ1;

    move-result-object v5

    iget-object v6, p0, LEi0;->n:LyU;

    invoke-virtual {v6, v5}, LyU;->c(LRZ1;)V

    iget-object v6, p0, LEi0;->h:LhL1;

    new-instance v7, Ly4;

    iget-object v8, v6, LhL1;->a:Ljava/lang/Object;

    check-cast v8, Lrs1;

    const/4 v9, 0x0

    invoke-direct {v7, v8, v5, v9}, Ly4;-><init>(Lrs1;LRZ1;LpI1;)V

    iget-object v5, v6, LhL1;->b:Ljava/lang/Object;

    check-cast v5, Lv62;

    invoke-interface {v5, v7}, Lv62;->a(Ljava/lang/Runnable;)V

    :cond_a
    :goto_2
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_0

    :goto_3
    :try_start_1
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_b
    iget-object p1, p0, LEi0;->e:Ljava/lang/Object;

    monitor-enter p1

    :try_start_2
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_d

    const-string v2, ","

    invoke-static {v2, v1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v2

    sget-object v3, LEi0;->o:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Starting tracking for "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v3, v1}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_c
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lpv2;

    invoke-static {v1}, LXo2;->a(Lpv2;)LTu2;

    move-result-object v2

    iget-object v3, p0, LEi0;->b:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    iget-object v3, p0, LEi0;->l:Lr11;

    iget-object v4, p0, LEi0;->m:Lv62;

    check-cast v4, Lev2;

    iget-object v4, v4, Lev2;->b:LKG;

    invoke-static {v3, v1, v4, p0}, LJu2;->a(Lr11;Lpv2;LKG;LYd1;)LaB0;

    move-result-object v1

    iget-object v3, p0, LEi0;->b:Ljava/util/HashMap;

    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :catchall_1
    move-exception v0

    goto :goto_5

    :cond_d
    monitor-exit p1

    return-void

    :goto_5
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0
.end method

.method public final d(Lpv2;LwE;)V
    .locals 7

    invoke-static {p1}, LXo2;->a(Lpv2;)LTu2;

    move-result-object p1

    instance-of v0, p2, LuE;

    iget-object v1, p0, LEi0;->h:LhL1;

    iget-object v2, p0, LEi0;->n:LyU;

    sget-object v3, LEi0;->o:Ljava/lang/String;

    iget-object v4, p0, LEi0;->f:LPH1;

    if-eqz v0, :cond_0

    invoke-virtual {v4, p1}, LPH1;->g(LTu2;)Z

    move-result p2

    if-nez p2, :cond_1

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object p2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v5, "Constraints met: Scheduling work ID "

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v3, v0}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4, p1}, LPH1;->m(LTu2;)LRZ1;

    move-result-object p1

    invoke-virtual {v2, p1}, LyU;->c(LRZ1;)V

    new-instance p2, Ly4;

    iget-object v0, v1, LhL1;->a:Ljava/lang/Object;

    check-cast v0, Lrs1;

    const/4 v2, 0x0

    invoke-direct {p2, v0, p1, v2}, Ly4;-><init>(Lrs1;LRZ1;LpI1;)V

    iget-object p1, v1, LhL1;->b:Ljava/lang/Object;

    check-cast p1, Lv62;

    invoke-interface {p1, p2}, Lv62;->a(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Constraints not met: Cancelling work ID "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v3, v5}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4, p1}, LPH1;->j(LTu2;)LRZ1;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {v2, p1}, LyU;->a(LRZ1;)V

    check-cast p2, LvE;

    iget p2, p2, LvE;->a:I

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, p1, p2}, LhL1;->g(LRZ1;I)V

    :cond_1
    return-void
.end method

.method public final e()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
