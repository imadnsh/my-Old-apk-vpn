.class public final LDU;
.super LFU;
.source "SourceFile"

# interfaces
.implements LUG;
.implements LyF;


# static fields
.field public static final synthetic h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile synthetic _reusableCancellableContinuation$volatile:Ljava/lang/Object;

.field public final d:LKG;

.field public final e:LAF;

.field public f:Ljava/lang/Object;

.field public final g:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-class v0, Ljava/lang/Object;

    const-string v1, "_reusableCancellableContinuation$volatile"

    const-class v2, LDU;

    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v0

    sput-object v0, LDU;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    return-void
.end method

.method public constructor <init>(LKG;LAF;)V
    .locals 1

    const/4 v0, -0x1

    invoke-direct {p0, v0}, LFU;-><init>(I)V

    iput-object p1, p0, LDU;->d:LKG;

    iput-object p2, p0, LDU;->e:LAF;

    sget-object p1, Lpe0;->b:LpV;

    iput-object p1, p0, LDU;->f:Ljava/lang/Object;

    invoke-interface {p2}, LyF;->getContext()LHG;

    move-result-object p1

    invoke-static {p1}, LHP;->S(LHG;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, LDU;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final d()LyF;
    .locals 0

    return-object p0
.end method

.method public final getCallerFrame()LUG;
    .locals 1

    iget-object v0, p0, LDU;->e:LAF;

    return-object v0
.end method

.method public final getContext()LHG;
    .locals 1

    iget-object v0, p0, LDU;->e:LAF;

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v0

    return-object v0
.end method

.method public final i()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LDU;->f:Ljava/lang/Object;

    sget-object v1, Lpe0;->b:LpV;

    iput-object v1, p0, LDU;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 8

    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move-object v2, p1

    goto :goto_0

    :cond_0
    new-instance v2, LUA;

    invoke-direct {v2, v1, v0}, LUA;-><init>(ZLjava/lang/Throwable;)V

    :goto_0
    iget-object v0, p0, LDU;->e:LAF;

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v3

    iget-object v4, p0, LDU;->d:LKG;

    invoke-static {v4, v3}, Lpe0;->V(LKG;LHG;)Z

    move-result v3

    if-eqz v3, :cond_1

    iput-object v2, p0, LDU;->f:Ljava/lang/Object;

    iput v1, p0, LFU;->c:I

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object p1

    invoke-static {v4, p1, p0}, Lpe0;->U(LKG;LHG;Ljava/lang/Runnable;)V

    return-void

    :cond_1
    invoke-static {}, LX92;->a()Lx20;

    move-result-object v3

    iget-wide v4, v3, Lx20;->b:J

    const-wide v6, 0x100000000L

    cmp-long v4, v4, v6

    if-ltz v4, :cond_2

    iput-object v2, p0, LDU;->f:Ljava/lang/Object;

    iput v1, p0, LFU;->c:I

    invoke-virtual {v3, p0}, Lx20;->l0(LFU;)V

    return-void

    :cond_2
    const/4 v1, 0x1

    invoke-virtual {v3, v1}, Lx20;->n0(Z)V

    :try_start_0
    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v2

    iget-object v4, p0, LDU;->g:Ljava/lang/Object;

    invoke-static {v2, v4}, LHP;->V(LHG;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-interface {v0, p1}, LyF;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {v2, v4}, LHP;->O(LHG;Ljava/lang/Object;)V

    :cond_3
    invoke-virtual {v3}, Lx20;->p0()Z

    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez p1, :cond_3

    :goto_1
    invoke-virtual {v3, v1}, Lx20;->k0(Z)V

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_2

    :catchall_1
    move-exception p1

    :try_start_3
    invoke-static {v2, v4}, LHP;->O(LHG;Ljava/lang/Object;)V

    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_2
    :try_start_4
    invoke-virtual {p0, p1}, LFU;->h(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_1

    :goto_3
    return-void

    :catchall_2
    move-exception p1

    invoke-virtual {v3, v1}, Lx20;->k0(Z)V

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DispatchedContinuation["

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LDU;->d:LKG;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LDU;->e:LAF;

    invoke-static {v1}, LeM;->r0(LyF;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x5d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
