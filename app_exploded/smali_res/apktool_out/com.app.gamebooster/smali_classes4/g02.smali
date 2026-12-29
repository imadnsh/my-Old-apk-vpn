.class public final Lg02;
.super Lb2;
.source "SourceFile"

# interfaces
.implements LW31;
.implements Ly90;
.implements Lnf0;


# static fields
.field public static final synthetic f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile synthetic _state$volatile:Ljava/lang/Object;

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-class v0, Ljava/lang/Object;

    const-string v1, "_state$volatile"

    const-class v2, Lg02;

    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v0

    sput-object v0, Lg02;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg02;->_state$volatile:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(LHG;ILcr;)Ly90;
    .locals 1

    if-ltz p2, :cond_0

    const/4 v0, 0x2

    if-ge p2, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, -0x2

    if-ne p2, v0, :cond_1

    :goto_0
    sget-object v0, Lcr;->b:Lcr;

    if-ne p3, v0, :cond_1

    move-object p1, p0

    goto :goto_1

    :cond_1
    invoke-static {p0, p1, p2, p3}, LU51;->s(LmT1;LHG;ILcr;)Ly90;

    move-result-object p1

    :goto_1
    return-object p1
.end method

.method public final b(Ljava/lang/Object;)Z
    .locals 0

    invoke-virtual {p0, p1}, Lg02;->j(Ljava/lang/Object;)V

    const/4 p1, 0x1

    return p1
.end method

.method public final c()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "MutableStateFlow.resetReplayCache is not supported"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    instance-of v3, v2, Lf02;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lf02;

    iget v4, v3, Lf02;->m:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lf02;->m:I

    goto :goto_0

    :cond_0
    new-instance v3, Lf02;

    invoke-direct {v3, v1, v2}, Lf02;-><init>(Lg02;LyF;)V

    :goto_0
    iget-object v2, v3, Lf02;->k:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, Lf02;->m:I

    const/4 v7, 0x3

    const/4 v8, 0x2

    const/4 v9, 0x1

    if-eqz v5, :cond_4

    if-eq v5, v9, :cond_3

    if-eq v5, v8, :cond_2

    if-ne v5, v7, :cond_1

    iget-object v0, v3, Lf02;->j:Ljava/lang/Object;

    iget-object v5, v3, Lf02;->i:LZA0;

    iget-object v10, v3, Lf02;->h:Lh02;

    iget-object v11, v3, Lf02;->g:LA90;

    iget-object v12, v3, Lf02;->f:Lg02;

    :try_start_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v0, v3, Lf02;->j:Ljava/lang/Object;

    iget-object v5, v3, Lf02;->i:LZA0;

    iget-object v10, v3, Lf02;->h:Lh02;

    iget-object v11, v3, Lf02;->g:LA90;

    iget-object v12, v3, Lf02;->f:Lg02;

    :try_start_1
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_5

    :cond_3
    iget-object v10, v3, Lf02;->h:Lh02;

    iget-object v0, v3, Lf02;->g:LA90;

    iget-object v12, v3, Lf02;->f:Lg02;

    :try_start_2
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :cond_4
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lb2;->d()Lc2;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Lh02;

    :try_start_3
    instance-of v2, v0, Lf22;

    if-eqz v2, :cond_5

    move-object v2, v0

    check-cast v2, Lf22;

    iput-object v1, v3, Lf02;->f:Lg02;

    iput-object v0, v3, Lf02;->g:LA90;

    iput-object v10, v3, Lf02;->h:Lh02;

    iput v9, v3, Lf02;->m:I

    invoke-virtual {v2, v3}, Lf22;->a(LAF;)Ljava/lang/Object;

    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-ne v2, v4, :cond_5

    goto/16 :goto_7

    :catchall_1
    move-exception v0

    move-object v12, v1

    goto/16 :goto_8

    :cond_5
    move-object v12, v1

    :goto_1
    :try_start_4
    invoke-interface {v3}, LyF;->getContext()LHG;

    move-result-object v2

    sget-object v5, LV81;->h:LV81;

    invoke-interface {v2, v5}, LHG;->get(LGG;)LFG;

    move-result-object v2

    check-cast v2, LZA0;

    move-object v11, v0

    move-object v5, v2

    const/4 v0, 0x0

    :cond_6
    :goto_2
    sget-object v2, Lg02;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v2, v12}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v5, :cond_8

    invoke-interface {v5}, LZA0;->isActive()Z

    move-result v13

    if-eqz v13, :cond_7

    goto :goto_3

    :cond_7
    invoke-interface {v5}, LZA0;->g()Ljava/util/concurrent/CancellationException;

    move-result-object v0

    throw v0

    :cond_8
    :goto_3
    if-eqz v0, :cond_9

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_c

    :cond_9
    sget-object v0, LY51;->g:LpV;

    if-ne v2, v0, :cond_a

    const/4 v0, 0x0

    goto :goto_4

    :cond_a
    move-object v0, v2

    :goto_4
    iput-object v12, v3, Lf02;->f:Lg02;

    iput-object v11, v3, Lf02;->g:LA90;

    iput-object v10, v3, Lf02;->h:Lh02;

    iput-object v5, v3, Lf02;->i:LZA0;

    iput-object v2, v3, Lf02;->j:Ljava/lang/Object;

    iput v8, v3, Lf02;->m:I

    invoke-interface {v11, v0, v3}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_b

    goto :goto_7

    :cond_b
    move-object v0, v2

    :cond_c
    :goto_5
    iget-object v2, v10, Lh02;->a:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v13, LGa2;->f:LpV;

    invoke-virtual {v2, v13}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v14, LGa2;->g:LpV;

    if-ne v2, v14, :cond_d

    goto :goto_2

    :cond_d
    iput-object v12, v3, Lf02;->f:Lg02;

    iput-object v11, v3, Lf02;->g:LA90;

    iput-object v10, v3, Lf02;->h:Lh02;

    iput-object v5, v3, Lf02;->i:LZA0;

    iput-object v0, v3, Lf02;->j:Ljava/lang/Object;

    iput v7, v3, Lf02;->m:I

    sget-object v2, LTi2;->a:LTi2;

    new-instance v14, Lnu;

    invoke-static {v3}, Lbv2;->y(LyF;)LyF;

    move-result-object v15

    invoke-direct {v14, v9, v15}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v14}, Lnu;->t()V

    iget-object v15, v10, Lh02;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_e
    invoke-virtual {v15, v13, v14}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_f

    goto :goto_6

    :cond_f
    invoke-virtual {v15}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v13, :cond_e

    invoke-virtual {v14, v2}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :goto_6
    invoke-virtual {v14}, Lnu;->s()Ljava/lang/Object;

    move-result-object v6

    sget-object v13, LTG;->a:LTG;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-ne v6, v13, :cond_10

    move-object v2, v6

    :cond_10
    if-ne v2, v4, :cond_6

    :goto_7
    return-object v4

    :goto_8
    invoke-virtual {v12, v10}, Lb2;->g(Lc2;)V

    throw v0
.end method

.method public final e()Lc2;
    .locals 1

    new-instance v0, Lh02;

    invoke-direct {v0}, Lh02;-><init>()V

    return-object v0
.end method

.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Lg02;->j(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final f()[Lc2;
    .locals 1

    const/4 v0, 0x2

    new-array v0, v0, [Lh02;

    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 2

    sget-object v0, LY51;->g:LpV;

    sget-object v1, Lg02;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    return-object v1
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    sget-object v0, LY51;->g:LpV;

    if-nez p1, :cond_0

    move-object p1, v0

    :cond_0
    if-nez p2, :cond_1

    move-object p2, v0

    :cond_1
    invoke-virtual {p0, p1, p2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final j(Ljava/lang/Object;)V
    .locals 1

    if-nez p1, :cond_0

    sget-object p1, LY51;->g:LpV;

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method public final k(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 9

    monitor-enter p0

    :try_start_0
    sget-object v0, Lg02;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p1, :cond_0

    monitor-exit p0

    return v2

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    :try_start_1
    invoke-static {v1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v1, 0x1

    if-eqz p1, :cond_1

    monitor-exit p0

    return v1

    :cond_1
    :try_start_2
    invoke-virtual {v0, p0, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    iget p1, p0, Lg02;->e:I

    and-int/lit8 p2, p1, 0x1

    if-nez p2, :cond_b

    add-int/2addr p1, v1

    iput p1, p0, Lg02;->e:I

    iget-object p2, p0, Lb2;->a:[Lc2;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    :goto_0
    check-cast p2, [Lh02;

    if-eqz p2, :cond_9

    array-length v0, p2

    move v3, v2

    :goto_1
    if-ge v3, v0, :cond_9

    aget-object v4, p2, v3

    if-eqz v4, :cond_8

    iget-object v4, v4, Lh02;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_2
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_2

    goto :goto_3

    :cond_2
    sget-object v6, LGa2;->g:LpV;

    if-ne v5, v6, :cond_3

    goto :goto_3

    :cond_3
    sget-object v7, LGa2;->f:LpV;

    if-ne v5, v7, :cond_6

    :cond_4
    invoke-virtual {v4, v5, v6}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v7

    if-eq v7, v5, :cond_4

    goto :goto_2

    :cond_6
    invoke-virtual {v4, v5, v7}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    check-cast v5, Lnu;

    sget-object v4, LTi2;->a:LTi2;

    invoke-virtual {v5, v4}, Lnu;->resumeWith(Ljava/lang/Object;)V

    goto :goto_3

    :cond_7
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v5, :cond_6

    goto :goto_2

    :cond_8
    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_9
    monitor-enter p0

    :try_start_3
    iget p2, p0, Lg02;->e:I

    if-ne p2, p1, :cond_a

    add-int/2addr p1, v1

    iput p1, p0, Lg02;->e:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    monitor-exit p0

    return v1

    :catchall_1
    move-exception p1

    goto :goto_4

    :cond_a
    :try_start_4
    iget-object p1, p0, Lb2;->a:[Lc2;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    monitor-exit p0

    move v8, p2

    move-object p2, p1

    move p1, v8

    goto :goto_0

    :goto_4
    monitor-exit p0

    throw p1

    :cond_b
    add-int/lit8 p1, p1, 0x2

    :try_start_5
    iput p1, p0, Lg02;->e:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    monitor-exit p0

    return v1

    :goto_5
    monitor-exit p0

    throw p1
.end method
