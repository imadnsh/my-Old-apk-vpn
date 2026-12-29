.class public final LF51;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lo30;

.field public final b:LT42;

.field public final c:Lu51;

.field public final d:LSG;

.field public final e:LIU;

.field public final f:Lte0;

.field public final g:Lte0;

.field public final h:Lte0;

.field public final i:LoQ1;

.field public final j:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final k:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final l:LQA;

.field public final m:Lg02;


# direct methods
.method public constructor <init>(Lo30;LT42;Lu51;LSG;LIU;LFg;LoQ1;)V
    .locals 2

    new-instance v0, Lmj0;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, Lmj0;-><init>(I)V

    sget-object v1, Lt51;->b:Lt51;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LF51;->a:Lo30;

    iput-object p2, p0, LF51;->b:LT42;

    iput-object p3, p0, LF51;->c:Lu51;

    iput-object p4, p0, LF51;->d:LSG;

    iput-object p5, p0, LF51;->e:LIU;

    iput-object p6, p0, LF51;->f:Lte0;

    iput-object v0, p0, LF51;->g:Lte0;

    iput-object v1, p0, LF51;->h:Lte0;

    iput-object p7, p0, LF51;->i:LoQ1;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, LF51;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, LF51;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-static {}, LC90;->a()LQA;

    move-result-object p1

    iput-object p1, p0, LF51;->l:LQA;

    sget-object p1, Lz51;->a:Lz51;

    invoke-static {p1}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object p1

    iput-object p1, p0, LF51;->m:Lg02;

    return-void
.end method

.method public static b(LF51;)Lx51;
    .locals 2

    iget-object v0, p0, LF51;->c:Lu51;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LF51;->l:LQA;

    invoke-virtual {v0}, LnB0;->R()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LnB0;->E()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lx51;

    return-object p0

    :cond_0
    new-instance v0, LD51;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LD51;-><init>(LF51;LyF;)V

    sget-object p0, Lp00;->a:Lp00;

    invoke-static {p0, v0}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lx51;

    return-object p0
.end method

.method public static d(JJ)J
    .locals 1

    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    sub-long/2addr p2, p0

    invoke-virtual {v0, p2, p3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide p0

    return-wide p0
.end method


# virtual methods
.method public final a(Ljava/io/File;Ljava/lang/String;)V
    .locals 8

    const-string v0, "filesDir"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "caller"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LF51;->l:LQA;

    invoke-virtual {v0}, LnB0;->R()Z

    move-result v0

    const-string v1, " thread="

    iget-object v2, p0, LF51;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    const-string v3, "NativeCoreInit"

    const/4 v4, 0x1

    if-eqz v0, :cond_1

    const/4 p1, 0x0

    invoke-virtual {v2, p1, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "first native access caller="

    const-string v2, " waited=0ms"

    invoke-static {v0, p2, v1, p1, v2}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    invoke-static {p0}, LF51;->b(LF51;)Lx51;

    return-void

    :cond_1
    invoke-virtual {v2, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {p0, p1}, LF51;->c(Ljava/io/File;)V

    iget-object p1, p0, LF51;->g:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_2

    const-string v0, " is waiting for native init on the main thread"

    invoke-virtual {p2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    iget-object v0, p0, LF51;->h:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v4

    invoke-static {p0}, LF51;->b(LF51;)Lx51;

    move-result-object v2

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    invoke-static {v4, v5, v6, v7}, LF51;->d(JJ)J

    move-result-wide v4

    if-nez v2, :cond_3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "gate timed out after "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "ms: caller="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "; continuing without native init"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, LV51;

    invoke-direct {v0, p2, v4, v5, p1}, LV51;-><init>(Ljava/lang/String;JZ)V

    iget-object p1, p0, LF51;->i:LoQ1;

    invoke-virtual {p1, v0}, LoQ1;->a(LX51;)V

    return-void

    :cond_3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v2, "gate caller="

    const-string v6, " mainThread="

    invoke-static {v2, p2, v1, v0, v6}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p1, " waited="

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p1, "ms"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final c(Ljava/io/File;)V
    .locals 4

    const-string v0, "filesDir"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    iget-object v2, p0, LF51;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LF51;->m:Lg02;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    sget-object v2, LA51;->a:LA51;

    invoke-virtual {v0, v1, v2}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object v0, p0, LF51;->e:LIU;

    check-cast v0, LSN;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LJU;->a:LAP;

    sget-object v0, LIO;->b:LIO;

    new-instance v2, LE51;

    invoke-direct {v2, p0, p1, v1}, LE51;-><init>(LF51;Ljava/io/File;LyF;)V

    const/4 p1, 0x2

    iget-object v3, p0, LF51;->d:LSG;

    invoke-static {v3, v0, v1, v2, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method
