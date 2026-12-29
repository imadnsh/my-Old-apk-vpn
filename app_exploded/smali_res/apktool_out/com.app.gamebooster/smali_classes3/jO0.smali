.class public final LjO0;
.super LKG;
.source "SourceFile"

# interfaces
.implements LCQ;


# static fields
.field public static final synthetic g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field public final synthetic b:LCQ;

.field public final c:LKG;

.field public final d:I

.field public final e:LAR0;

.field public final f:Ljava/lang/Object;

.field private volatile synthetic runningWorkers$volatile:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, LjO0;

    const-string v1, "runningWorkers$volatile"

    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    move-result-object v0

    sput-object v0, LjO0;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    return-void
.end method

.method public constructor <init>(LKG;I)V
    .locals 1

    invoke-direct {p0}, LKG;-><init>()V

    instance-of v0, p1, LCQ;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LCQ;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    sget-object v0, LhO;->a:LCQ;

    :cond_1
    iput-object v0, p0, LjO0;->b:LCQ;

    iput-object p1, p0, LjO0;->c:LKG;

    iput p2, p0, LjO0;->d:I

    new-instance p1, LAR0;

    invoke-direct {p1}, LAR0;-><init>()V

    iput-object p1, p0, LjO0;->e:LAR0;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LjO0;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final M(JLjava/lang/Runnable;LHG;)LRU;
    .locals 1

    iget-object v0, p0, LjO0;->b:LCQ;

    invoke-interface {v0, p1, p2, p3, p4}, LCQ;->M(JLjava/lang/Runnable;LHG;)LRU;

    move-result-object p1

    return-object p1
.end method

.method public final g0(LHG;Ljava/lang/Runnable;)V
    .locals 2

    iget-object p1, p0, LjO0;->e:LAR0;

    invoke-virtual {p1, p2}, LAR0;->a(Ljava/lang/Runnable;)Z

    sget-object p1, LjO0;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result p2

    iget v0, p0, LjO0;->d:I

    if-ge p2, v0, :cond_1

    invoke-virtual {p0}, LjO0;->l0()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {p0}, LjO0;->k0()Ljava/lang/Runnable;

    move-result-object p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    new-instance v0, Lp80;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p0, p2}, Lp80;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p2, p0, LjO0;->c:LKG;

    invoke-static {p2, p0, v0}, Lpe0;->U(LKG;LHG;Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p2

    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->decrementAndGet(Ljava/lang/Object;)I

    throw p2

    :cond_1
    :goto_0
    return-void
.end method

.method public final h0(LHG;Ljava/lang/Runnable;)V
    .locals 2

    iget-object p1, p0, LjO0;->e:LAR0;

    invoke-virtual {p1, p2}, LAR0;->a(Ljava/lang/Runnable;)Z

    sget-object p1, LjO0;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result p2

    iget v0, p0, LjO0;->d:I

    if-ge p2, v0, :cond_1

    invoke-virtual {p0}, LjO0;->l0()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {p0}, LjO0;->k0()Ljava/lang/Runnable;

    move-result-object p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    new-instance v0, Lp80;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p0, p2}, Lp80;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p2, p0, LjO0;->c:LKG;

    invoke-virtual {p2, p0, v0}, LKG;->h0(LHG;Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p2

    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->decrementAndGet(Ljava/lang/Object;)I

    throw p2

    :cond_1
    :goto_0
    return-void
.end method

.method public final k0()Ljava/lang/Runnable;
    .locals 3

    :goto_0
    iget-object v0, p0, LjO0;->e:LAR0;

    invoke-virtual {v0}, LAR0;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Runnable;

    if-nez v0, :cond_1

    iget-object v0, p0, LjO0;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, LjO0;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->decrementAndGet(Ljava/lang/Object;)I

    iget-object v2, p0, LjO0;->e:LAR0;

    invoke-virtual {v2}, LAR0;->c()I

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v2, :cond_0

    monitor-exit v0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    :try_start_1
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->incrementAndGet(Ljava/lang/Object;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :cond_1
    return-object v0
.end method

.method public final l0()Z
    .locals 4

    iget-object v0, p0, LjO0;->f:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, LjO0;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result v2

    iget v3, p0, LjO0;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lt v2, v3, :cond_0

    monitor-exit v0

    const/4 v0, 0x0

    return v0

    :cond_0
    :try_start_1
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->incrementAndGet(Ljava/lang/Object;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    const/4 v0, 0x1

    return v0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final p(JLnu;)V
    .locals 1

    iget-object v0, p0, LjO0;->b:LCQ;

    invoke-interface {v0, p1, p2, p3}, LCQ;->p(JLnu;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LjO0;->c:LKG;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ".limitedParallelism("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LjO0;->d:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
