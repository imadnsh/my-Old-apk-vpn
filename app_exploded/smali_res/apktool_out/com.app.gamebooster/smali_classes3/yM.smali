.class public final LyM;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LzJ;
.implements Ljava/lang/Runnable;
.implements Ljava/lang/Comparable;
.implements LF50;


# static fields
.field public static final H:Lyg1;


# instance fields
.field public volatile A:LAJ;

.field public volatile B:Z

.field public volatile C:Z

.field public D:Z

.field public E:I

.field public F:I

.field public G:I

.field public final a:LvM;

.field public final b:Ljava/util/ArrayList;

.field public final c:Ls02;

.field public final d:Lvy2;

.field public final e:Ltq1;

.field public final f:LHS;

.field public final g:LNj;

.field public h:Lvh0;

.field public i:LKF0;

.field public j:Lbs1;

.field public k:LY00;

.field public l:I

.field public m:I

.field public n:LnU;

.field public o:LBg1;

.field public p:LW00;

.field public q:I

.field public r:J

.field public s:Ljava/lang/Object;

.field public t:LAh0;

.field public u:Ljava/util/function/Supplier;

.field public v:Ljava/lang/Thread;

.field public w:LKF0;

.field public x:LKF0;

.field public y:Ljava/lang/Object;

.field public z:LyJ;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lyg1;

    const/4 v1, 0x0

    sget-object v2, Lyg1;->e:Lwg1;

    const-string v3, "glide_thread_priority_override"

    invoke-direct {v0, v3, v1, v2}, Lyg1;-><init>(Ljava/lang/String;Ljava/lang/Object;Lxg1;)V

    sput-object v0, LyM;->H:Lyg1;

    return-void
.end method

.method public constructor <init>(Lvy2;LjU;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LvM;

    invoke-direct {v0}, LvM;-><init>()V

    iput-object v0, p0, LyM;->a:LvM;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LyM;->b:Ljava/util/ArrayList;

    new-instance v0, Ls02;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LyM;->c:Ls02;

    new-instance v0, LHS;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LyM;->f:LHS;

    new-instance v0, LNj;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LyM;->g:LNj;

    iput-object p1, p0, LyM;->d:Lvy2;

    iput-object p2, p0, LyM;->e:Ltq1;

    return-void
.end method


# virtual methods
.method public final a(LKF0;Ljava/lang/Object;LyJ;ILKF0;)V
    .locals 0

    iput-object p1, p0, LyM;->w:LKF0;

    iput-object p2, p0, LyM;->y:Ljava/lang/Object;

    iput-object p3, p0, LyM;->z:LyJ;

    iput p4, p0, LyM;->G:I

    iput-object p5, p0, LyM;->x:LKF0;

    iget-object p2, p0, LyM;->a:LvM;

    invoke-virtual {p2}, LvM;->a()Ljava/util/ArrayList;

    move-result-object p2

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    if-eq p1, p2, :cond_0

    const/4 p3, 0x1

    :cond_0
    iput-boolean p3, p0, LyM;->D:Z

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    iget-object p2, p0, LyM;->v:Ljava/lang/Thread;

    if-eq p1, p2, :cond_1

    const/4 p1, 0x3

    invoke-virtual {p0, p1}, LyM;->l(I)V

    return-void

    :cond_1
    invoke-virtual {p0}, LyM;->f()V

    return-void
.end method

.method public final b()Ls02;
    .locals 1

    iget-object v0, p0, LyM;->c:Ls02;

    return-object v0
.end method

.method public final c(LKF0;Ljava/lang/Exception;LyJ;I)V
    .locals 2

    invoke-interface {p3}, LyJ;->b()V

    new-instance v0, Lcom/bumptech/glide/load/engine/GlideException;

    const-string v1, "Fetching data failed"

    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-direct {v0, v1, p2}, Lcom/bumptech/glide/load/engine/GlideException;-><init>(Ljava/lang/String;Ljava/util/List;)V

    invoke-interface {p3}, LyJ;->a()Ljava/lang/Class;

    move-result-object p2

    iput-object p1, v0, Lcom/bumptech/glide/load/engine/GlideException;->b:LKF0;

    iput p4, v0, Lcom/bumptech/glide/load/engine/GlideException;->c:I

    iput-object p2, v0, Lcom/bumptech/glide/load/engine/GlideException;->d:Ljava/lang/Class;

    iget-object p1, p0, LyM;->b:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    iget-object p2, p0, LyM;->v:Ljava/lang/Thread;

    if-eq p1, p2, :cond_0

    const/4 p1, 0x2

    invoke-virtual {p0, p1}, LyM;->l(I)V

    return-void

    :cond_0
    invoke-virtual {p0}, LyM;->n()V

    return-void
.end method

.method public final compareTo(Ljava/lang/Object;)I
    .locals 2

    check-cast p1, LyM;

    iget-object v0, p0, LyM;->j:Lbs1;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    iget-object v1, p1, LyM;->j:Lbs1;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    sub-int/2addr v0, v1

    if-nez v0, :cond_0

    iget v0, p0, LyM;->q:I

    iget p1, p1, LyM;->q:I

    sub-int/2addr v0, p1

    :cond_0
    return v0
.end method

.method public final d(LyJ;Ljava/lang/Object;I)LJH1;
    .locals 5

    const-string v0, "Decoded result "

    const/4 v1, 0x0

    if-nez p2, :cond_0

    invoke-interface {p1}, LyJ;->b()V

    return-object v1

    :cond_0
    :try_start_0
    sget v2, LwS0;->b:I

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v2

    invoke-virtual {p0, p3, p2}, LyM;->e(ILjava/lang/Object;)LJH1;

    move-result-object p2

    const-string p3, "DecodeJob"

    const/4 v4, 0x2

    invoke-static {p3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result p3

    if-eqz p3, :cond_1

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p0, v2, v3, p3, v1}, LyM;->i(JLjava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_1

    :cond_1
    :goto_0
    invoke-interface {p1}, LyJ;->b()V

    return-object p2

    :goto_1
    invoke-interface {p1}, LyJ;->b()V

    throw p2
.end method

.method public final e(ILjava/lang/Object;)LJH1;
    .locals 8

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    iget-object v1, p0, LyM;->a:LvM;

    invoke-virtual {v1, v0}, LvM;->c(Ljava/lang/Class;)LZP0;

    move-result-object v2

    iget-object v0, p0, LyM;->o:LBg1;

    const/4 v3, 0x4

    if-eq p1, v3, :cond_1

    iget-boolean v1, v1, LvM;->r:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    sget-object v3, LEV;->i:Lyg1;

    invoke-virtual {v0, v3}, LBg1;->a(Lyg1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_2

    if-eqz v1, :cond_3

    :cond_2
    :goto_2
    move-object v7, v0

    goto :goto_3

    :cond_3
    new-instance v0, LBg1;

    invoke-direct {v0}, LBg1;-><init>()V

    iget-object v4, p0, LyM;->o:LBg1;

    iget-object v4, v4, LBg1;->b:LVs;

    iget-object v5, v0, LBg1;->b:LVs;

    invoke-virtual {v5, v4}, LVs;->g(LcU1;)V

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v5, v3, v1}, LVs;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :goto_3
    iget-object v0, p0, LyM;->h:Lvh0;

    invoke-virtual {v0}, Lvh0;->a()LfG1;

    move-result-object v0

    invoke-virtual {v0, p2}, LfG1;->g(Ljava/lang/Object;)LIJ;

    move-result-object v6

    :try_start_0
    iget v3, p0, LyM;->l:I

    iget v4, p0, LyM;->m:I

    new-instance v5, Ldm;

    const/4 p2, 0x4

    invoke-direct {v5, p0, p1, p2}, Ldm;-><init>(Ljava/lang/Object;II)V

    invoke-virtual/range {v2 .. v7}, LZP0;->a(IILdm;LIJ;LBg1;)LJH1;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v6}, LIJ;->b()V

    return-object p1

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-interface {v6}, LIJ;->b()V

    throw p1
.end method

.method public final f()V
    .locals 13

    const-string v0, "DecodeJob"

    const/4 v1, 0x2

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "Retrieved data"

    iget-wide v2, p0, LyM;->r:J

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "data: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v5, p0, LyM;->y:Ljava/lang/Object;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ", cache key: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, LyM;->w:LKF0;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ", fetcher: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, LyM;->z:LyJ;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v2, v3, v0, v4}, LyM;->i(JLjava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, LyM;->t:LAh0;

    const-class v2, Lth0;

    iget-object v0, v0, LAh0;->a:Ljava/util/Map;

    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, LyM;->u:Ljava/util/function/Supplier;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    :try_start_0
    invoke-static {}, Landroid/os/Process;->myTid()I

    move-result v0

    iget-object v3, p0, LyM;->u:Ljava/util/function/Supplier;

    invoke-interface {v3}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-static {v0, v3}, Landroid/os/Process;->setThreadPriority(II)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    :goto_0
    iput-object v2, p0, LyM;->u:Ljava/util/function/Supplier;

    const-string v3, "DecodeJob"

    invoke-static {v3, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "DecodeJob"

    const-string v3, "Failed to set thread priority; using default priority for any subsequent jobs."

    invoke-static {v1, v3, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_1
    :goto_1
    :try_start_1
    iget-object v0, p0, LyM;->z:LyJ;

    iget-object v1, p0, LyM;->y:Ljava/lang/Object;

    iget v3, p0, LyM;->G:I

    invoke-virtual {p0, v0, v1, v3}, LyM;->d(LyJ;Ljava/lang/Object;I)LJH1;

    move-result-object v0
    :try_end_1
    .catch Lcom/bumptech/glide/load/engine/GlideException; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_2

    :catch_2
    move-exception v0

    iget-object v1, p0, LyM;->x:LKF0;

    iget v3, p0, LyM;->G:I

    iput-object v1, v0, Lcom/bumptech/glide/load/engine/GlideException;->b:LKF0;

    iput v3, v0, Lcom/bumptech/glide/load/engine/GlideException;->c:I

    iput-object v2, v0, Lcom/bumptech/glide/load/engine/GlideException;->d:Ljava/lang/Class;

    iget-object v1, p0, LyM;->b:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v0, v2

    :goto_2
    if-eqz v0, :cond_d

    iget v1, p0, LyM;->G:I

    iget-boolean v3, p0, LyM;->D:Z

    instance-of v4, v0, LMv0;

    if-eqz v4, :cond_2

    move-object v4, v0

    check-cast v4, LMv0;

    invoke-interface {v4}, LMv0;->initialize()V

    :cond_2
    iget-object v4, p0, LyM;->f:LHS;

    iget-object v4, v4, LHS;->c:Ljava/lang/Object;

    check-cast v4, LDR0;

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v4, :cond_3

    sget-object v2, LDR0;->e:LjU;

    invoke-virtual {v2}, LjU;->b()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LDR0;

    iput-boolean v5, v2, LDR0;->d:Z

    iput-boolean v6, v2, LDR0;->c:Z

    iput-object v0, v2, LDR0;->b:LJH1;

    move-object v0, v2

    :cond_3
    iget-object v4, p0, LyM;->t:LAh0;

    const-class v7, Lth0;

    iget-object v4, v4, LAh0;->a:Ljava/util/Map;

    invoke-interface {v4, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {p0}, LyM;->m()V

    :cond_4
    invoke-virtual {p0}, LyM;->p()V

    iget-object v4, p0, LyM;->p:LW00;

    monitor-enter v4

    :try_start_2
    iput-object v0, v4, LW00;->n:LJH1;

    iput v1, v4, LW00;->o:I

    iput-boolean v3, v4, LW00;->v:Z

    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    monitor-enter v4

    :try_start_3
    iget-object v0, v4, LW00;->b:Ls02;

    invoke-virtual {v0}, Ls02;->a()V

    iget-boolean v0, v4, LW00;->u:Z

    if-eqz v0, :cond_5

    iget-object v0, v4, LW00;->n:LJH1;

    invoke-interface {v0}, LJH1;->recycle()V

    invoke-virtual {v4}, LW00;->g()V

    monitor-exit v4

    goto :goto_4

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_5
    iget-object v0, v4, LW00;->a:LV00;

    iget-object v0, v0, LV00;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    iget-boolean v0, v4, LW00;->p:Z

    if-nez v0, :cond_b

    iget-object v0, v4, LW00;->e:LwN;

    iget-object v8, v4, LW00;->n:LJH1;

    iget-boolean v9, v4, LW00;->l:Z

    iget-object v11, v4, LW00;->k:LY00;

    iget-object v12, v4, LW00;->c:LZ00;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, La10;

    const/4 v10, 0x1

    invoke-direct/range {v7 .. v12}, La10;-><init>(LJH1;ZZLKF0;LZ00;)V

    iput-object v7, v4, LW00;->s:La10;

    iput-boolean v6, v4, LW00;->p:Z

    iget-object v0, v4, LW00;->a:LV00;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/util/ArrayList;

    iget-object v0, v0, LV00;->a:Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/2addr v0, v6

    invoke-virtual {v4, v0}, LW00;->e(I)V

    iget-object v0, v4, LW00;->k:LY00;

    iget-object v3, v4, LW00;->s:La10;

    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    iget-object v7, v4, LW00;->f:LX00;

    check-cast v7, LS00;

    invoke-virtual {v7, v4, v0, v3}, LS00;->d(LW00;LKF0;La10;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LU00;

    iget-object v3, v1, LU00;->b:Ljava/util/concurrent/Executor;

    new-instance v7, LT00;

    iget-object v1, v1, LU00;->a:LWU1;

    const/4 v8, 0x1

    invoke-direct {v7, v4, v1, v8}, LT00;-><init>(LW00;LWU1;I)V

    invoke-interface {v3, v7}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_3

    :cond_6
    invoke-virtual {v4}, LW00;->d()V

    :goto_4
    const/4 v0, 0x5

    iput v0, p0, LyM;->E:I

    :try_start_4
    iget-object v1, p0, LyM;->f:LHS;

    iget-object v0, v1, LHS;->c:Ljava/lang/Object;

    check-cast v0, LDR0;

    if-eqz v0, :cond_7

    move v5, v6

    :cond_7
    if-eqz v5, :cond_8

    iget-object v0, p0, LyM;->d:Lvy2;

    iget-object v3, p0, LyM;->o:LBg1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    invoke-virtual {v0}, Lvy2;->f()LhU;

    move-result-object v0

    iget-object v4, v1, LHS;->a:Ljava/lang/Object;

    check-cast v4, LKF0;

    new-instance v5, LHS;

    iget-object v7, v1, LHS;->b:Ljava/lang/Object;

    check-cast v7, LSH1;

    iget-object v8, v1, LHS;->c:Ljava/lang/Object;

    check-cast v8, LDR0;

    invoke-direct {v5, v7, v8, v3}, LHS;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v4, v5}, LhU;->j(LKF0;LHS;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    iget-object v0, v1, LHS;->c:Ljava/lang/Object;

    check-cast v0, LDR0;

    invoke-virtual {v0}, LDR0;->c()V

    goto :goto_5

    :catchall_1
    move-exception v0

    iget-object v1, v1, LHS;->c:Ljava/lang/Object;

    check-cast v1, LDR0;

    invoke-virtual {v1}, LDR0;->c()V

    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :catchall_2
    move-exception v0

    goto :goto_6

    :cond_8
    :goto_5
    if-eqz v2, :cond_9

    invoke-virtual {v2}, LDR0;->c()V

    :cond_9
    iget-object v1, p0, LyM;->g:LNj;

    monitor-enter v1

    :try_start_7
    iput-boolean v6, v1, LNj;->b:Z

    invoke-virtual {v1}, LNj;->b()Z

    move-result v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    monitor-exit v1

    if-eqz v0, :cond_e

    invoke-virtual {p0}, LyM;->k()V

    goto :goto_8

    :catchall_3
    move-exception v0

    :try_start_8
    monitor-exit v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    throw v0

    :goto_6
    if-eqz v2, :cond_a

    invoke-virtual {v2}, LDR0;->c()V

    :cond_a
    throw v0

    :cond_b
    :try_start_9
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Already have resource"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Received a resource without any callbacks to notify"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_7
    monitor-exit v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    throw v0

    :catchall_4
    move-exception v0

    :try_start_a
    monitor-exit v4
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    throw v0

    :cond_d
    invoke-virtual {p0}, LyM;->n()V

    :cond_e
    :goto_8
    return-void
.end method

.method public final g()LAJ;
    .locals 3

    iget v0, p0, LyM;->E:I

    invoke-static {v0}, LLz;->A(I)I

    move-result v0

    const/4 v1, 0x1

    iget-object v2, p0, LyM;->a:LvM;

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    iget v1, p0, LyM;->E:I

    invoke-static {v1}, LxM;->x(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Unrecognized stage: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, LJX1;

    invoke-direct {v0, v2, p0}, LJX1;-><init>(LvM;LyM;)V

    return-object v0

    :cond_2
    new-instance v0, LuJ;

    invoke-virtual {v2}, LvM;->a()Ljava/util/ArrayList;

    move-result-object v1

    invoke-direct {v0, v1, v2, p0}, LuJ;-><init>(Ljava/util/List;LvM;LzJ;)V

    return-object v0

    :cond_3
    new-instance v0, LKH1;

    invoke-direct {v0, v2, p0}, LKH1;-><init>(LvM;LyM;)V

    return-object v0
.end method

.method public final h(I)I
    .locals 4

    invoke-static {p1}, LLz;->A(I)I

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_5

    const/4 v2, 0x1

    const/4 v3, 0x3

    if-eq v0, v2, :cond_3

    if-eq v0, v1, :cond_2

    if-eq v0, v3, :cond_1

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static {p1}, LxM;->x(I)Ljava/lang/String;

    move-result-object p1

    const-string v1, "Unrecognized stage: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    const/4 p1, 0x6

    return p1

    :cond_2
    const/4 p1, 0x4

    return p1

    :cond_3
    iget-object p1, p0, LyM;->n:LnU;

    iget p1, p1, LnU;->a:I

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    const/4 p1, 0x1

    goto :goto_1

    :pswitch_1
    const/4 p1, 0x0

    :goto_1
    if-eqz p1, :cond_4

    return v3

    :cond_4
    invoke-virtual {p0, v3}, LyM;->h(I)I

    move-result p1

    return p1

    :cond_5
    iget-object p1, p0, LyM;->n:LnU;

    iget p1, p1, LnU;->a:I

    packed-switch p1, :pswitch_data_1

    const/4 p1, 0x1

    goto :goto_2

    :pswitch_2
    const/4 p1, 0x0

    :goto_2
    if-eqz p1, :cond_6

    return v1

    :cond_6
    invoke-virtual {p0, v1}, LyM;->h(I)I

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_2
        :pswitch_2
    .end packed-switch
.end method

.method public final i(JLjava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, " in "

    invoke-static {p3, v0}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p3

    invoke-static {p1, p2}, LwS0;->a(J)D

    move-result-wide p1

    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string p1, ", load key: "

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, LyM;->k:LY00;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    if-eqz p4, :cond_0

    const-string p1, ", "

    invoke-virtual {p1, p4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const-string p1, ""

    :goto_0
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ", thread: "

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "DecodeJob"

    invoke-static {p2, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final j()V
    .locals 7

    iget-object v0, p0, LyM;->t:LAh0;

    const-class v1, Lth0;

    iget-object v0, v0, LAh0;->a:Ljava/util/Map;

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LyM;->m()V

    :cond_0
    invoke-virtual {p0}, LyM;->p()V

    new-instance v0, Lcom/bumptech/glide/load/engine/GlideException;

    const-string v1, "Failed to load resource"

    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, p0, LyM;->b:Ljava/util/ArrayList;

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-direct {v0, v1, v2}, Lcom/bumptech/glide/load/engine/GlideException;-><init>(Ljava/lang/String;Ljava/util/List;)V

    iget-object v1, p0, LyM;->p:LW00;

    monitor-enter v1

    :try_start_0
    iput-object v0, v1, LW00;->q:Lcom/bumptech/glide/load/engine/GlideException;

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    monitor-enter v1

    :try_start_1
    iget-object v0, v1, LW00;->b:Ls02;

    invoke-virtual {v0}, Ls02;->a()V

    iget-boolean v0, v1, LW00;->u:Z

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {v1}, LW00;->g()V

    monitor-exit v1

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    iget-object v0, v1, LW00;->a:LV00;

    iget-object v0, v0, LV00;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    iget-boolean v0, v1, LW00;->r:Z

    if-nez v0, :cond_4

    iput-boolean v2, v1, LW00;->r:Z

    iget-object v0, v1, LW00;->k:LY00;

    iget-object v3, v1, LW00;->a:LV00;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Ljava/util/ArrayList;

    iget-object v3, v3, LV00;->a:Ljava/util/ArrayList;

    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v3

    add-int/2addr v3, v2

    invoke-virtual {v1, v3}, LW00;->e(I)V

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v3, v1, LW00;->f:LX00;

    const/4 v5, 0x0

    check-cast v3, LS00;

    invoke-virtual {v3, v1, v0, v5}, LS00;->d(LW00;LKF0;La10;)V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LU00;

    iget-object v4, v3, LU00;->b:Ljava/util/concurrent/Executor;

    new-instance v5, LT00;

    iget-object v3, v3, LU00;->a:LWU1;

    const/4 v6, 0x0

    invoke-direct {v5, v1, v3, v6}, LT00;-><init>(LW00;LWU1;I)V

    invoke-interface {v4, v5}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, LW00;->d()V

    :goto_1
    iget-object v0, p0, LyM;->g:LNj;

    monitor-enter v0

    :try_start_2
    iput-boolean v2, v0, LNj;->c:Z

    invoke-virtual {v0}, LNj;->b()Z

    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v0

    if-eqz v1, :cond_3

    invoke-virtual {p0}, LyM;->k()V

    :cond_3
    return-void

    :catchall_1
    move-exception v1

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v1

    :cond_4
    :try_start_4
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Already failed once"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Received an exception without any callbacks to notify"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_2
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw v0

    :catchall_2
    move-exception v0

    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    throw v0
.end method

.method public final k()V
    .locals 5

    iget-object v0, p0, LyM;->g:LNj;

    monitor-enter v0

    const/4 v1, 0x0

    :try_start_0
    iput-boolean v1, v0, LNj;->b:Z

    iput-boolean v1, v0, LNj;->a:Z

    iput-boolean v1, v0, LNj;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    iget-object v0, p0, LyM;->f:LHS;

    const/4 v2, 0x0

    iput-object v2, v0, LHS;->a:Ljava/lang/Object;

    iput-object v2, v0, LHS;->b:Ljava/lang/Object;

    iput-object v2, v0, LHS;->c:Ljava/lang/Object;

    iget-object v0, p0, LyM;->a:LvM;

    iput-object v2, v0, LvM;->c:Lvh0;

    iput-object v2, v0, LvM;->d:Ljava/lang/Object;

    iput-object v2, v0, LvM;->n:LKF0;

    iput-object v2, v0, LvM;->g:Ljava/lang/Class;

    iput-object v2, v0, LvM;->k:Ljava/lang/Class;

    iput-object v2, v0, LvM;->i:LBg1;

    iput-object v2, v0, LvM;->o:Lbs1;

    iput-object v2, v0, LvM;->j:Ljava/util/Map;

    iput-object v2, v0, LvM;->p:LnU;

    iget-object v3, v0, LvM;->a:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    iput-boolean v1, v0, LvM;->l:Z

    iget-object v3, v0, LvM;->b:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    iput-boolean v1, v0, LvM;->m:Z

    iput-boolean v1, p0, LyM;->B:Z

    iput-object v2, p0, LyM;->h:Lvh0;

    iput-object v2, p0, LyM;->i:LKF0;

    iput-object v2, p0, LyM;->o:LBg1;

    iput-object v2, p0, LyM;->j:Lbs1;

    iput-object v2, p0, LyM;->k:LY00;

    iput-object v2, p0, LyM;->p:LW00;

    iput v1, p0, LyM;->E:I

    iput-object v2, p0, LyM;->A:LAJ;

    iput-object v2, p0, LyM;->v:Ljava/lang/Thread;

    iput-object v2, p0, LyM;->w:LKF0;

    iput-object v2, p0, LyM;->y:Ljava/lang/Object;

    iput v1, p0, LyM;->G:I

    iput-object v2, p0, LyM;->z:LyJ;

    const-wide/16 v3, 0x0

    iput-wide v3, p0, LyM;->r:J

    iput-boolean v1, p0, LyM;->C:Z

    iput-object v2, p0, LyM;->s:Ljava/lang/Object;

    iget-object v0, p0, LyM;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, LyM;->e:Ltq1;

    invoke-interface {v0, p0}, Ltq1;->a(Ljava/lang/Object;)Z

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public final l(I)V
    .locals 1

    iput p1, p0, LyM;->F:I

    iget-object p1, p0, LyM;->p:LW00;

    iget-boolean v0, p1, LW00;->m:Z

    if-eqz v0, :cond_0

    iget-object p1, p1, LW00;->i:Lzh0;

    goto :goto_0

    :cond_0
    iget-object p1, p1, LW00;->h:Lzh0;

    :goto_0
    invoke-virtual {p1, p0}, Lzh0;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final m()V
    .locals 3

    iget-object v0, p0, LyM;->t:LAh0;

    const-class v1, Lth0;

    iget-object v0, v0, LAh0;->a:Ljava/util/Map;

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LyM;->u:Ljava/util/function/Supplier;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {}, Landroid/os/Process;->myTid()I

    move-result v0

    const/16 v1, 0x9

    invoke-static {v0, v1}, Landroid/os/Process;->setThreadPriority(II)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    :goto_0
    const/4 v1, 0x0

    iput-object v1, p0, LyM;->u:Ljava/util/function/Supplier;

    const/4 v1, 0x2

    const-string v2, "DecodeJob"

    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "Failed to set thread priority; using default priority for any subsequent jobs."

    invoke-static {v2, v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_0
    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "OverrideGlideThreadPriority experiment is not enabled."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final n()V
    .locals 3

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    iput-object v0, p0, LyM;->v:Ljava/lang/Thread;

    sget v0, LwS0;->b:I

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v0

    iput-wide v0, p0, LyM;->r:J

    const/4 v0, 0x0

    :cond_0
    iget-boolean v1, p0, LyM;->C:Z

    if-nez v1, :cond_1

    iget-object v1, p0, LyM;->A:LAJ;

    if-eqz v1, :cond_1

    iget-object v0, p0, LyM;->A:LAJ;

    invoke-interface {v0}, LAJ;->b()Z

    move-result v0

    if-nez v0, :cond_1

    iget v1, p0, LyM;->E:I

    invoke-virtual {p0, v1}, LyM;->h(I)I

    move-result v1

    iput v1, p0, LyM;->E:I

    invoke-virtual {p0}, LyM;->g()LAJ;

    move-result-object v1

    iput-object v1, p0, LyM;->A:LAJ;

    iget v1, p0, LyM;->E:I

    const/4 v2, 0x4

    if-ne v1, v2, :cond_0

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, LyM;->l(I)V

    return-void

    :cond_1
    iget v1, p0, LyM;->E:I

    const/4 v2, 0x6

    if-eq v1, v2, :cond_2

    iget-boolean v1, p0, LyM;->C:Z

    if-eqz v1, :cond_3

    :cond_2
    if-nez v0, :cond_3

    invoke-virtual {p0}, LyM;->j()V

    :cond_3
    return-void
.end method

.method public final o()V
    .locals 3

    iget v0, p0, LyM;->F:I

    invoke-static {v0}, LLz;->A(I)I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_5

    if-eq v0, v1, :cond_4

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, LyM;->f()V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    iget v1, p0, LyM;->F:I

    const/4 v2, 0x1

    if-eq v1, v2, :cond_3

    const/4 v2, 0x2

    if-eq v1, v2, :cond_2

    const/4 v2, 0x3

    if-eq v1, v2, :cond_1

    const-string v1, "null"

    goto :goto_0

    :cond_1
    const-string v1, "DECODE_DATA"

    goto :goto_0

    :cond_2
    const-string v1, "SWITCH_TO_SOURCE_SERVICE"

    goto :goto_0

    :cond_3
    const-string v1, "INITIALIZE"

    :goto_0
    const-string v2, "Unrecognized run reason: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    invoke-virtual {p0}, LyM;->n()V

    return-void

    :cond_5
    invoke-virtual {p0, v1}, LyM;->h(I)I

    move-result v0

    iput v0, p0, LyM;->E:I

    invoke-virtual {p0}, LyM;->g()LAJ;

    move-result-object v0

    iput-object v0, p0, LyM;->A:LAJ;

    invoke-virtual {p0}, LyM;->n()V

    return-void
.end method

.method public final p()V
    .locals 3

    iget-object v0, p0, LyM;->c:Ls02;

    invoke-virtual {v0}, Ls02;->a()V

    iget-boolean v0, p0, LyM;->B:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget-object v0, p0, LyM;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LyM;->b:Ljava/util/ArrayList;

    invoke-static {v1, v0}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Throwable;

    :goto_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Already notified"

    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :cond_1
    iput-boolean v1, p0, LyM;->B:Z

    return-void
.end method

.method public final run()V
    .locals 5

    const-string v0, "DecodeJob"

    const-string v1, "DecodeJob threw unexpectedly, isCancelled: "

    iget-object v2, p0, LyM;->z:LyJ;

    :try_start_0
    iget-boolean v3, p0, LyM;->C:Z

    if-eqz v3, :cond_0

    invoke-virtual {p0}, LyM;->j()V
    :try_end_0
    .catch Lqt; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_1

    invoke-interface {v2}, LyJ;->b()V

    return-void

    :catchall_0
    move-exception v3

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_0
    :try_start_1
    invoke-virtual {p0}, LyM;->o()V
    :try_end_1
    .catch Lqt; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v2, :cond_1

    invoke-interface {v2}, LyJ;->b()V

    :cond_1
    return-void

    :goto_0
    const/4 v4, 0x3

    :try_start_2
    invoke-static {v0, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v4

    if-eqz v4, :cond_2

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v1, p0, LyM;->C:Z

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", stage: "

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LyM;->E:I

    invoke-static {v1}, LxM;->x(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_1

    :catchall_1
    move-exception v0

    goto :goto_3

    :cond_2
    :goto_1
    iget v0, p0, LyM;->E:I

    const/4 v1, 0x5

    if-eq v0, v1, :cond_3

    iget-object v0, p0, LyM;->b:Ljava/util/ArrayList;

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, LyM;->j()V

    :cond_3
    iget-boolean v0, p0, LyM;->C:Z

    if-nez v0, :cond_4

    throw v3

    :cond_4
    throw v3

    :goto_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_3
    if-eqz v2, :cond_5

    invoke-interface {v2}, LyJ;->b()V

    :cond_5
    throw v0
.end method
