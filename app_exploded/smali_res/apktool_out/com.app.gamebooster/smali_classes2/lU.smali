.class public final LlU;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LzF;


# instance fields
.field public final synthetic a:Lys1;

.field public final synthetic b:Lvs1;

.field public final synthetic c:Ljm;

.field public final synthetic d:LmU;


# direct methods
.method public constructor <init>(LmU;Lys1;Lvs1;Ljm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlU;->d:LmU;

    iput-object p2, p0, LlU;->a:Lys1;

    iput-object p3, p0, LlU;->b:Lvs1;

    iput-object p4, p0, LlU;->c:Ljm;

    return-void
.end method


# virtual methods
.method public final a(Lt62;)V
    .locals 7

    iget-object v0, p0, LlU;->d:LmU;

    iget-object v1, p0, LlU;->c:Ljm;

    const-string v2, "DiskCacheProducer"

    iget-object v3, p0, LlU;->a:Lys1;

    iget-object v4, p0, LlU;->b:Lvs1;

    iget-object v5, p1, Lt62;->a:Ljava/lang/Object;

    monitor-enter v5

    :try_start_0
    iget-boolean v6, p1, Lt62;->c:Z

    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v6, :cond_3

    invoke-virtual {p1}, Lt62;->d()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-virtual {p1}, Lt62;->c()Ljava/lang/Exception;

    move-result-object v5

    instance-of v5, v5, Ljava/util/concurrent/CancellationException;

    if-eqz v5, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lt62;->d()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-virtual {p1}, Lt62;->c()Ljava/lang/Exception;

    move-result-object p1

    const/4 v5, 0x0

    invoke-interface {v3, v4, v2, p1, v5}, Lys1;->h(Lvs1;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V

    iget-object p1, v0, LmU;->d:Ljava/lang/Object;

    check-cast p1, LmU;

    invoke-virtual {p1, v1, v4}, LmU;->b(Ljm;Lvs1;)V

    return-void

    :cond_1
    iget-object v5, p1, Lt62;->a:Ljava/lang/Object;

    monitor-enter v5

    :try_start_1
    iget-object p1, p1, Lt62;->d:Ljava/lang/Object;

    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast p1, LF00;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, LF00;->p()I

    move-result v0

    const/4 v5, 0x1

    invoke-static {v3, v4, v5, v0}, LmU;->c(Lys1;Lvs1;ZI)Ljava/util/Map;

    move-result-object v0

    invoke-interface {v3, v4, v2, v0}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-interface {v3, v4, v2, v5}, Lys1;->c(Lvs1;Ljava/lang/String;Z)V

    const-string v0, "disk"

    check-cast v4, LDm;

    const-string v2, "default"

    invoke-virtual {v4, v0, v2}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {v1, v0}, Ljm;->i(F)V

    invoke-virtual {v1, v5, p1}, Ljm;->g(ILjava/lang/Object;)V

    invoke-virtual {p1}, LF00;->close()V

    return-void

    :cond_2
    const/4 p1, 0x0

    invoke-static {v3, v4, p1, p1}, LmU;->c(Lys1;Lvs1;ZI)Ljava/util/Map;

    move-result-object p1

    invoke-interface {v3, v4, v2, p1}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    iget-object p1, v0, LmU;->d:Ljava/lang/Object;

    check-cast p1, LmU;

    invoke-virtual {p1, v1, v4}, LmU;->b(Ljm;Lvs1;)V

    return-void

    :catchall_0
    move-exception p1

    :try_start_2
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :cond_3
    :goto_0
    invoke-interface {v3, v4, v2}, Lys1;->f(Lvs1;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljm;->c()V

    return-void

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p1
.end method
