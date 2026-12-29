.class public abstract Lu02;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final b:Ljm;

.field public final c:Lys1;

.field public final d:Lvs1;

.field public final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljm;Lys1;Lvs1;Ljava/lang/String;)V
    .locals 2

    const-string v0, "consumer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "producerListener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "producerContext"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "producerName"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object v0, p0, Lu02;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    iput-object p1, p0, Lu02;->b:Ljm;

    iput-object p2, p0, Lu02;->c:Lys1;

    iput-object p3, p0, Lu02;->d:Lvs1;

    iput-object p4, p0, Lu02;->e:Ljava/lang/String;

    invoke-interface {p2, p3, p4}, Lys1;->k(Lvs1;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x2

    iget-object v2, p0, Lu02;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lu02;->e()V

    :cond_0
    return-void
.end method

.method public abstract b(Ljava/lang/Object;)V
.end method

.method public c(Ljava/lang/Object;)Ljava/util/Map;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public abstract d()Ljava/lang/Object;
.end method

.method public e()V
    .locals 3

    iget-object v0, p0, Lu02;->c:Lys1;

    iget-object v1, p0, Lu02;->d:Lvs1;

    iget-object v2, p0, Lu02;->e:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    invoke-interface {v0, v1, v2}, Lys1;->f(Lvs1;Ljava/lang/String;)V

    iget-object v0, p0, Lu02;->b:Ljm;

    invoke-virtual {v0}, Ljm;->c()V

    return-void
.end method

.method public f(Ljava/lang/Exception;)V
    .locals 4

    iget-object v0, p0, Lu02;->c:Lys1;

    iget-object v1, p0, Lu02;->d:Lvs1;

    iget-object v2, p0, Lu02;->e:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    const/4 v3, 0x0

    invoke-interface {v0, v1, v2, p1, v3}, Lys1;->h(Lvs1;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V

    iget-object v0, p0, Lu02;->b:Ljm;

    invoke-virtual {v0, p1}, Ljm;->e(Ljava/lang/Throwable;)V

    return-void
.end method

.method public g(Ljava/lang/Object;)V
    .locals 4

    iget-object v0, p0, Lu02;->c:Lys1;

    iget-object v1, p0, Lu02;->d:Lvs1;

    iget-object v2, p0, Lu02;->e:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {p0, p1}, Lu02;->c(Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v3

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    invoke-interface {v0, v1, v2, v3}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    iget-object v0, p0, Lu02;->b:Ljm;

    const/4 v1, 0x1

    invoke-virtual {v0, v1, p1}, Ljm;->g(ILjava/lang/Object;)V

    return-void
.end method

.method public final run()V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x1

    iget-object v2, p0, Lu02;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Lu02;->d()Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v1, 0x3

    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    :try_start_1
    invoke-virtual {p0, v0}, Lu02;->g(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {p0, v0}, Lu02;->b(Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {p0, v0}, Lu02;->b(Ljava/lang/Object;)V

    throw v1

    :catch_0
    move-exception v0

    const/4 v1, 0x4

    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    invoke-virtual {p0, v0}, Lu02;->f(Ljava/lang/Exception;)V

    return-void
.end method
