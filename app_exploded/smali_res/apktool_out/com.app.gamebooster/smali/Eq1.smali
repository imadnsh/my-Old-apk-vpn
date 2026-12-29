.class public final LEq1;
.super LKQ;
.source "SourceFile"


# instance fields
.field public final c:Lys1;

.field public final d:Lvs1;

.field public final e:LDq1;

.field public f:Z

.field public g:LAN;

.field public h:I

.field public i:Z

.field public j:Z

.field public final synthetic k:LmU;


# direct methods
.method public constructor <init>(LmU;Ljm;Lys1;LDq1;Lvs1;)V
    .locals 0

    iput-object p1, p0, LEq1;->k:LmU;

    invoke-direct {p0, p2}, LKQ;-><init>(Ljm;)V

    const/4 p1, 0x0

    iput-object p1, p0, LEq1;->g:LAN;

    const/4 p1, 0x0

    iput p1, p0, LEq1;->h:I

    iput-boolean p1, p0, LEq1;->i:Z

    iput-boolean p1, p0, LEq1;->j:Z

    iput-object p3, p0, LEq1;->c:Lys1;

    iput-object p4, p0, LEq1;->e:LDq1;

    iput-object p5, p0, LEq1;->d:Lvs1;

    new-instance p1, LDM;

    const/4 p2, 0x6

    invoke-direct {p1, p0, p2}, LDM;-><init>(Ljava/lang/Object;I)V

    check-cast p5, LDm;

    invoke-virtual {p5, p1}, LDm;->a(LEm;)V

    return-void
.end method

.method public static m(LEq1;LAN;I)V
    .locals 7

    const-string v0, "Postprocessor"

    iget-object v1, p0, LEq1;->e:LDq1;

    iget-object v2, p0, LEq1;->d:Lvs1;

    iget-object v3, p0, LEq1;->c:Lys1;

    invoke-static {p1}, LAN;->C(LAN;)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LVy;

    instance-of v4, v4, LYy;

    if-nez v4, :cond_0

    invoke-virtual {p0, p2, p1}, LEq1;->o(ILAN;)V

    return-void

    :cond_0
    const-string v4, "PostprocessorProducer"

    invoke-interface {v3, v2, v4}, Lys1;->k(Lvs1;Ljava/lang/String;)V

    const/4 v5, 0x0

    :try_start_0
    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LVy;

    invoke-virtual {p0, p1}, LEq1;->p(LVy;)LAN;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-interface {v3, v2, v4}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v1}, LDq1;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v5

    :goto_0
    invoke-interface {v3, v2, v4, v5}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {p0, p2, p1}, LEq1;->o(ILAN;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {p1}, LAN;->h(LAN;)V

    return-void

    :catchall_0
    move-exception p0

    move-object v5, p1

    goto :goto_2

    :catchall_1
    move-exception p0

    goto :goto_2

    :catch_0
    move-exception p1

    :try_start_2
    invoke-interface {v3, v2, v4}, Lys1;->j(Lvs1;Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_2

    move-object p2, v5

    goto :goto_1

    :cond_2
    invoke-interface {v1}, LDq1;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-static {v0, p2}, Lss0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object p2

    :goto_1
    invoke-interface {v3, v2, v4, p1, p2}, Lys1;->h(Lvs1;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V

    invoke-virtual {p0}, LEq1;->n()Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p0, p0, LKQ;->b:Ljm;

    invoke-virtual {p0, p1}, Ljm;->e(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_3
    return-void

    :goto_2
    invoke-static {v5}, LAN;->h(LAN;)V

    throw p0

    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method


# virtual methods
.method public final d()V
    .locals 1

    invoke-virtual {p0}, LEq1;->n()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LKQ;->b:Ljm;

    invoke-virtual {v0}, Ljm;->c()V

    :cond_0
    return-void
.end method

.method public final f(Ljava/lang/Throwable;)V
    .locals 1

    invoke-virtual {p0}, LEq1;->n()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LKQ;->b:Ljm;

    invoke-virtual {v0, p1}, Ljm;->e(Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public final h(ILjava/lang/Object;)V
    .locals 1

    check-cast p2, LAN;

    invoke-static {p2}, LAN;->C(LAN;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1}, Ljm;->a(I)Z

    move-result p2

    if-eqz p2, :cond_2

    const/4 p2, 0x0

    invoke-virtual {p0, p1, p2}, LEq1;->o(ILAN;)V

    return-void

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LEq1;->f:Z

    if-eqz v0, :cond_1

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_1
    iget-object v0, p0, LEq1;->g:LAN;

    invoke-static {p2}, LAN;->g(LAN;)LAN;

    move-result-object p2

    iput-object p2, p0, LEq1;->g:LAN;

    iput p1, p0, LEq1;->h:I

    const/4 p1, 0x1

    iput-boolean p1, p0, LEq1;->i:Z

    invoke-virtual {p0}, LEq1;->q()Z

    move-result p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0}, LAN;->h(LAN;)V

    if-eqz p1, :cond_2

    iget-object p1, p0, LEq1;->k:LmU;

    iget-object p1, p1, LmU;->d:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/Executor;

    new-instance p2, LW3;

    const/16 v0, 0x18

    invoke-direct {p2, p0, v0}, LW3;-><init>(Ljava/lang/Object;I)V

    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_2
    return-void

    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final n()Z
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LEq1;->f:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LEq1;->g:LAN;

    const/4 v1, 0x0

    iput-object v1, p0, LEq1;->g:LAN;

    const/4 v1, 0x1

    iput-boolean v1, p0, LEq1;->f:Z

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0}, LAN;->h(LAN;)V

    return v1

    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final o(ILAN;)V
    .locals 2

    invoke-static {p1}, Ljm;->a(I)Z

    move-result v0

    if-nez v0, :cond_0

    monitor-enter p0

    :try_start_0
    iget-boolean v1, p0, LEq1;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    if-eqz v1, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_0
    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {p0}, LEq1;->n()Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    iget-object v0, p0, LKQ;->b:Ljm;

    invoke-virtual {v0, p1, p2}, Ljm;->g(ILjava/lang/Object;)V

    :cond_2
    return-void
.end method

.method public final p(LVy;)LAN;
    .locals 5

    move-object v0, p1

    check-cast v0, LYy;

    move-object v1, v0

    check-cast v1, LBN;

    iget-object v2, v1, LBN;->e:Landroid/graphics/Bitmap;

    iget-object v3, p0, LEq1;->e:LDq1;

    iget-object v4, p0, LEq1;->k:LmU;

    iget-object v4, v4, LmU;->c:Ljava/lang/Object;

    check-cast v4, Lmo1;

    invoke-interface {v3, v2, v4}, LDq1;->a(Landroid/graphics/Bitmap;Lmo1;)LAN;

    move-result-object v2

    iget v3, v1, LBN;->g:I

    iget v1, v1, LBN;->h:I

    :try_start_0
    invoke-interface {p1}, LVy;->W()LMv1;

    move-result-object p1

    sget v4, LBN;->i:I

    new-instance v4, LBN;

    invoke-direct {v4, v2, p1, v3, v1}, LBN;-><init>(LAN;LMv1;II)V

    check-cast v0, Lim;

    iget-object p1, v0, Lim;->a:Ljava/util/HashMap;

    invoke-virtual {v4, p1}, Lim;->c(Ljava/util/Map;)V

    invoke-static {v4}, LAN;->D(Ljava/io/Closeable;)LAN;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2}, LAN;->close()V

    return-object p1

    :catchall_0
    move-exception p1

    invoke-static {v2}, LAN;->h(LAN;)V

    throw p1
.end method

.method public final declared-synchronized q()Z
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LEq1;->f:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, LEq1;->i:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, LEq1;->j:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LEq1;->g:LAN;

    invoke-static {v0}, LAN;->C(LAN;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LEq1;->j:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    monitor-exit p0

    const/4 v0, 0x0

    return v0

    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
