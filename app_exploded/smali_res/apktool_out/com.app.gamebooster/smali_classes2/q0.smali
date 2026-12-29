.class public abstract Lq0;
.super LnB0;
.source "SourceFile"

# interfaces
.implements LyF;
.implements LSG;


# instance fields
.field public final c:LHG;


# direct methods
.method public constructor <init>(LHG;Z)V
    .locals 0

    invoke-direct {p0, p2}, LnB0;-><init>(Z)V

    sget-object p2, LV81;->h:LV81;

    invoke-interface {p1, p2}, LHG;->get(LGG;)LFG;

    move-result-object p2

    check-cast p2, LZA0;

    invoke-virtual {p0, p2}, LnB0;->O(LZA0;)V

    invoke-interface {p1, p0}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    iput-object p1, p0, Lq0;->c:LHG;

    return-void
.end method


# virtual methods
.method public final N(Lkotlinx/coroutines/CompletionHandlerException;)V
    .locals 1

    iget-object v0, p0, Lq0;->c:LHG;

    invoke-static {v0, p1}, LYI;->q(LHG;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final Y(Ljava/lang/Object;)V
    .locals 2

    instance-of v0, p1, LUA;

    if-eqz v0, :cond_1

    check-cast p1, LUA;

    iget-object v0, p1, LUA;->a:Ljava/lang/Throwable;

    sget-object v1, LUA;->b:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result p1

    const/4 v1, 0x1

    if-ne p1, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p0, v1, v0}, Lq0;->g0(ZLjava/lang/Throwable;)V

    return-void

    :cond_1
    invoke-virtual {p0, p1}, Lq0;->h0(Ljava/lang/Object;)V

    return-void
.end method

.method public g0(ZLjava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public final getContext()LHG;
    .locals 1

    iget-object v0, p0, Lq0;->c:LHG;

    return-object v0
.end method

.method public final getCoroutineContext()LHG;
    .locals 1

    iget-object v0, p0, Lq0;->c:LHG;

    return-object v0
.end method

.method public h0(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public final i0(LVG;Lq0;Lkotlin/jvm/functions/Function2;)V
    .locals 3

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    sget-object v0, LTi2;->a:LTi2;

    if-eqz p1, :cond_5

    const/4 v1, 0x1

    if-eq p1, v1, :cond_4

    const/4 v1, 0x2

    if-eq p1, v1, :cond_3

    const/4 v0, 0x3

    if-ne p1, v0, :cond_2

    :try_start_0
    iget-object p1, p0, Lq0;->c:LHG;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LHP;->V(LHG;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    instance-of v2, p3, Lkm;

    if-nez v2, :cond_0

    invoke-static {p3, p2, p0}, Lbv2;->Q(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p2

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_1

    :cond_0
    invoke-static {v1, p3}, LCg2;->p(ILjava/lang/Object;)V

    invoke-interface {p3, p2, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    :try_start_2
    invoke-static {p1, v0}, LHP;->O(LHG;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    sget-object p1, LTG;->a:LTG;

    if-eq p2, p1, :cond_4

    invoke-virtual {p0, p2}, Lq0;->resumeWith(Ljava/lang/Object;)V

    return-void

    :catchall_1
    move-exception p1

    goto :goto_2

    :goto_1
    :try_start_3
    invoke-static {p1, v0}, LHP;->O(LHG;Ljava/lang/Object;)V

    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_2
    instance-of p2, p1, Lkotlinx/coroutines/DispatchException;

    if-eqz p2, :cond_1

    check-cast p1, Lkotlinx/coroutines/DispatchException;

    iget-object p1, p1, Lkotlinx/coroutines/DispatchException;->a:Ljava/lang/Throwable;

    :cond_1
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    invoke-virtual {p0, p1}, Lq0;->resumeWith(Ljava/lang/Object;)V

    return-void

    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_3
    const-string p1, "<this>"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2, p0, p3}, Lbv2;->q(LyF;LyF;Lkotlin/jvm/functions/Function2;)LyF;

    move-result-object p1

    invoke-static {p1}, Lbv2;->y(LyF;)LyF;

    move-result-object p1

    invoke-interface {p1, v0}, LyF;->resumeWith(Ljava/lang/Object;)V

    :cond_4
    return-void

    :cond_5
    :try_start_4
    invoke-static {p2, p0, p3}, Lbv2;->q(LyF;LyF;Lkotlin/jvm/functions/Function2;)LyF;

    move-result-object p1

    invoke-static {p1}, Lbv2;->y(LyF;)LyF;

    move-result-object p1

    invoke-static {p1, v0}, Lpe0;->R(LyF;Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    return-void

    :catchall_2
    move-exception p1

    instance-of p2, p1, Lkotlinx/coroutines/DispatchException;

    if-eqz p2, :cond_6

    check-cast p1, Lkotlinx/coroutines/DispatchException;

    iget-object p1, p1, Lkotlinx/coroutines/DispatchException;->a:Ljava/lang/Throwable;

    :cond_6
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    invoke-virtual {p0, p2}, Lq0;->resumeWith(Ljava/lang/Object;)V

    throw p1
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 2

    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, LUA;

    const/4 v1, 0x0

    invoke-direct {p1, v1, v0}, LUA;-><init>(ZLjava/lang/Throwable;)V

    :goto_0
    invoke-virtual {p0, p1}, LnB0;->U(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LK8;->g:LpV;

    if-ne p1, v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0, p1}, Lq0;->r(Ljava/lang/Object;)V

    return-void
.end method

.method public final w()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v1, " was cancelled"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
