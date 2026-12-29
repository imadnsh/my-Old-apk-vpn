.class public final LW00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF50;


# static fields
.field public static final w:LwN;


# instance fields
.field public final a:LV00;

.field public final b:Ls02;

.field public final c:LZ00;

.field public final d:Ltq1;

.field public final e:LwN;

.field public final f:LX00;

.field public final g:Lzh0;

.field public final h:Lzh0;

.field public final i:Lzh0;

.field public final j:Ljava/util/concurrent/atomic/AtomicInteger;

.field public k:LY00;

.field public l:Z

.field public m:Z

.field public n:LJH1;

.field public o:I

.field public p:Z

.field public q:Lcom/bumptech/glide/load/engine/GlideException;

.field public r:Z

.field public s:La10;

.field public t:LyM;

.field public volatile u:Z

.field public v:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LwN;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, LwN;-><init>(I)V

    sput-object v0, LW00;->w:LwN;

    return-void
.end method

.method public constructor <init>(Lzh0;Lzh0;Lzh0;Lzh0;LS00;LS00;LjU;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p3, LV00;

    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-direct {p3, v0}, LV00;-><init>(Ljava/util/ArrayList;)V

    iput-object p3, p0, LW00;->a:LV00;

    new-instance p3, Ls02;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LW00;->b:Ls02;

    new-instance p3, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {p3}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object p3, p0, LW00;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    iput-object p1, p0, LW00;->g:Lzh0;

    iput-object p2, p0, LW00;->h:Lzh0;

    iput-object p4, p0, LW00;->i:Lzh0;

    iput-object p5, p0, LW00;->f:LX00;

    iput-object p6, p0, LW00;->c:LZ00;

    iput-object p7, p0, LW00;->d:Ltq1;

    sget-object p1, LW00;->w:LwN;

    iput-object p1, p0, LW00;->e:LwN;

    return-void
.end method


# virtual methods
.method public final declared-synchronized a(LWU1;Ljava/util/concurrent/Executor;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LW00;->b:Ls02;

    invoke-virtual {v0}, Ls02;->a()V

    iget-object v0, p0, LW00;->a:LV00;

    iget-object v0, v0, LV00;->a:Ljava/util/ArrayList;

    new-instance v1, LU00;

    invoke-direct {v1, p1, p2}, LU00;-><init>(LWU1;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-boolean v0, p0, LW00;->p:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {p0, v1}, LW00;->e(I)V

    new-instance v0, LT00;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, LT00;-><init>(LW00;LWU1;I)V

    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    iget-boolean v0, p0, LW00;->r:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0, v1}, LW00;->e(I)V

    new-instance v0, LT00;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LT00;-><init>(LW00;LWU1;I)V

    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_1
    iget-boolean p1, p0, LW00;->u:Z

    xor-int/2addr p1, v1

    const-string p2, "Cannot add callbacks to a cancelled EngineJob"

    invoke-static {p1, p2}, LH02;->n(ZLjava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final b()Ls02;
    .locals 1

    iget-object v0, p0, LW00;->b:Ls02;

    return-object v0
.end method

.method public final c()V
    .locals 4

    invoke-virtual {p0}, LW00;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LW00;->u:Z

    iget-object v1, p0, LW00;->t:LyM;

    iput-boolean v0, v1, LyM;->C:Z

    iget-object v0, v1, LyM;->A:LAJ;

    if-eqz v0, :cond_1

    invoke-interface {v0}, LAJ;->cancel()V

    :cond_1
    iget-object v0, p0, LW00;->f:LX00;

    iget-object v1, p0, LW00;->k:LY00;

    check-cast v0, LS00;

    monitor-enter v0

    :try_start_0
    iget-object v2, v0, LS00;->a:LQ71;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v2, LQ71;->a:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public final d()V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LW00;->b:Ls02;

    invoke-virtual {v0}, Ls02;->a()V

    invoke-virtual {p0}, LW00;->f()Z

    move-result v0

    const-string v1, "Not yet complete!"

    invoke-static {v0, v1}, LH02;->n(ZLjava/lang/String;)V

    iget-object v0, p0, LW00;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    move-result v0

    if-ltz v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "Can\'t decrement below 0"

    invoke-static {v1, v2}, LH02;->n(ZLjava/lang/String;)V

    if-nez v0, :cond_1

    iget-object v0, p0, LW00;->s:La10;

    invoke-virtual {p0}, LW00;->g()V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    const/4 v0, 0x0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, La10;->c()V

    :cond_2
    return-void

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final declared-synchronized e(I)V
    .locals 2

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, LW00;->f()Z

    move-result v0

    const-string v1, "Not yet complete!"

    invoke-static {v0, v1}, LH02;->n(ZLjava/lang/String;)V

    iget-object v0, p0, LW00;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndAdd(I)I

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, LW00;->s:La10;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, La10;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final f()Z
    .locals 1

    iget-boolean v0, p0, LW00;->r:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, LW00;->p:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, LW00;->u:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final declared-synchronized g()V
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LW00;->k:LY00;

    if-eqz v0, :cond_1

    iget-object v0, p0, LW00;->a:LV00;

    iget-object v0, v0, LV00;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    const/4 v0, 0x0

    iput-object v0, p0, LW00;->k:LY00;

    iput-object v0, p0, LW00;->s:La10;

    iput-object v0, p0, LW00;->n:LJH1;

    const/4 v1, 0x0

    iput-boolean v1, p0, LW00;->r:Z

    iput-boolean v1, p0, LW00;->u:Z

    iput-boolean v1, p0, LW00;->p:Z

    iput-boolean v1, p0, LW00;->v:Z

    iget-object v2, p0, LW00;->t:LyM;

    iget-object v3, v2, LyM;->g:LNj;

    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v4, 0x1

    :try_start_1
    iput-boolean v4, v3, LNj;->a:Z

    invoke-virtual {v3}, LNj;->b()Z

    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit v3

    if-eqz v4, :cond_0

    invoke-virtual {v2}, LyM;->k()V

    :cond_0
    iput-object v0, p0, LW00;->t:LyM;

    iput-object v0, p0, LW00;->q:Lcom/bumptech/glide/load/engine/GlideException;

    iput v1, p0, LW00;->o:I

    iget-object v0, p0, LW00;->d:Ltq1;

    invoke-interface {v0, p0}, Ltq1;->a(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :catchall_1
    move-exception v0

    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :goto_0
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw v0
.end method

.method public final declared-synchronized h(LWU1;)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LW00;->b:Ls02;

    invoke-virtual {v0}, Ls02;->a()V

    iget-object v0, p0, LW00;->a:LV00;

    iget-object v0, v0, LV00;->a:Ljava/util/ArrayList;

    new-instance v1, LU00;

    sget-object v2, LY51;->f:Lv9;

    invoke-direct {v1, p1, v2}, LU00;-><init>(LWU1;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object p1, p0, LW00;->a:LV00;

    iget-object p1, p1, LV00;->a:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, LW00;->c()V

    iget-boolean p1, p0, LW00;->p:Z

    if-nez p1, :cond_0

    iget-boolean p1, p0, LW00;->r:Z

    if-eqz p1, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object p1, p0, LW00;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {p0}, LW00;->g()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
