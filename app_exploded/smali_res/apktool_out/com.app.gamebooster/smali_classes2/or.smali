.class public final Lor;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LQ60;

.field public final b:LHw0;

.field public final c:Ldm;

.field public final d:Ljava/util/concurrent/Executor;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:LX81;

.field public final g:LxZ1;


# direct methods
.method public constructor <init>(LQ60;LHw0;Ldm;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;LX81;)V
    .locals 1

    const-string v0, "fileCache"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "readExecutor"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "writeExecutor"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "imageCacheStatsTracker"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lor;->a:LQ60;

    iput-object p2, p0, Lor;->b:LHw0;

    iput-object p3, p0, Lor;->c:Ldm;

    iput-object p4, p0, Lor;->d:Ljava/util/concurrent/Executor;

    iput-object p5, p0, Lor;->e:Ljava/util/concurrent/Executor;

    iput-object p6, p0, Lor;->f:LX81;

    new-instance p1, LxZ1;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, LxZ1;-><init>(I)V

    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p1, LxZ1;->b:Ljava/lang/Object;

    iput-object p1, p0, Lor;->g:LxZ1;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, Lor;->g:LxZ1;

    invoke-virtual {v0}, LxZ1;->O()V

    :try_start_0
    new-instance v0, Lnr;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lnr;-><init>(Ljava/lang/Object;I)V

    iget-object v1, p0, Lor;->e:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1}, Lt62;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lt62;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "Failed to schedule disk-cache clear"

    invoke-static {v0, v2, v1}, Lv50;->r(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v0}, Lt62;->b(Ljava/lang/Exception;)Lt62;

    return-void
.end method

.method public final b(LtU1;)Z
    .locals 8

    iget-object v0, p0, Lor;->g:LxZ1;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, LxZ1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v2, 0x1

    if-nez v1, :cond_0

    monitor-exit v0

    goto :goto_0

    :cond_0
    :try_start_1
    iget-object v1, v0, LxZ1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LF00;

    monitor-enter v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {v1}, LF00;->G(LF00;)Z

    move-result v3

    if-nez v3, :cond_3

    iget-object v3, v0, LxZ1;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashMap;

    invoke-virtual {v3, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    const-class v3, LxZ1;

    const-string v4, "Found closed reference %d for key %s (%d)"

    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iget-object v6, p1, LtU1;->a:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    filled-new-array {v5, v6, v7}, [Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3, v4, v5}, Lv50;->q(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Object;)V

    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    :goto_0
    iget-object v0, p0, Lor;->a:LQ60;

    check-cast v0, LCU;

    invoke-virtual {v0, p1}, LCU;->e(LtU1;)Z

    move-result v0

    if-eqz v0, :cond_1

    return v2

    :cond_1
    iget-object v0, p0, Lor;->f:LX81;

    const-class v1, Lor;

    iget-object v3, p0, Lor;->g:LxZ1;

    invoke-virtual {v3, p1}, LxZ1;->Q(LtU1;)LF00;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v3}, LF00;->close()V

    const-string v3, "Found image for %s in staging area"

    iget-object p1, p1, LtU1;->a:Ljava/lang/String;

    invoke-static {v1, v3, p1}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return v2

    :cond_2
    const-string v2, "Did not find image for %s in staging area"

    iget-object v3, p1, LtU1;->a:Ljava/lang/String;

    invoke-static {v1, v2, v3}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_3
    iget-object v0, p0, Lor;->a:LQ60;

    check-cast v0, LCU;

    invoke-virtual {v0, p1}, LCU;->d(LtU1;)Z

    move-result p1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_1

    :catch_0
    const/4 p1, 0x0

    :goto_1
    return p1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_3
    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit v0

    return v2

    :goto_2
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    throw p1

    :catchall_1
    move-exception p1

    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    throw p1
.end method

.method public final c(LtU1;)LjZ0;
    .locals 7

    iget-object v0, p1, LtU1;->a:Ljava/lang/String;

    iget-object v1, p0, Lor;->f:LX81;

    const-class v2, Lor;

    :try_start_0
    const-string v3, "Disk cache read for %s"

    invoke-static {v2, v3, v0}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v3, p0, Lor;->a:LQ60;

    check-cast v3, LCU;

    invoke-virtual {v3, p1}, LCU;->b(LtU1;)LP60;

    move-result-object p1

    if-nez p1, :cond_0

    const-string p1, "Disk cache miss for %s"

    invoke-static {v2, p1, v0}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    const-string v3, "Found entry in disk cache for %s"

    invoke-static {v2, v3, v0}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Ljava/io/FileInputStream;

    iget-object v4, p1, LP60;->a:Ljava/io/File;

    invoke-direct {v3, v4}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    invoke-static {v3, v4}, Lio/sentry/config/a;->g(Ljava/io/FileInputStream;Ljava/io/File;)Ljava/io/FileInputStream;

    move-result-object v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v4, p0, Lor;->b:LHw0;

    iget-object p1, p1, LP60;->a:Ljava/io/File;

    invoke-virtual {p1}, Ljava/io/File;->length()J

    move-result-wide v5

    long-to-int p1, v5

    new-instance v5, LkZ0;

    iget-object v6, v4, LHw0;->b:Ljava/lang/Object;

    check-cast v6, LhZ0;

    invoke-direct {v5, v6, p1}, LkZ0;-><init>(LhZ0;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-object p1, v4, LHw0;->c:Ljava/lang/Object;

    check-cast p1, Ldm;

    invoke-virtual {p1, v3, v5}, Ldm;->u(Ljava/io/InputStream;Ljava/io/OutputStream;)V

    invoke-virtual {v5}, LkZ0;->e()LjZ0;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v5}, LkZ0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V

    const-string v3, "Successful read from disk cache for %s"

    invoke-static {v2, v3, v0}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_5
    invoke-virtual {v5}, LkZ0;->close()V

    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :catchall_1
    move-exception p1

    :try_start_6
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V

    throw p1
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0

    :goto_0
    const-string v2, "Exception reading from cache for %s"

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {p1, v2, v0}, Lv50;->r(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw p1
.end method

.method public final d(LtU1;)V
    .locals 2

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lor;->g:LxZ1;

    invoke-virtual {v0, p1}, LxZ1;->W(LOs;)V

    :try_start_0
    new-instance v0, Ld9;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p0, p1}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v1, p0, Lor;->e:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1}, Lt62;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lt62;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    iget-object p1, p1, LtU1;->a:Ljava/lang/String;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v1, "Failed to schedule disk-cache remove for %s"

    invoke-static {v0, v1, p1}, Lv50;->r(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v0}, Lt62;->b(Ljava/lang/Exception;)Lt62;

    return-void
.end method

.method public final e(LOs;LF00;)V
    .locals 4

    const-string v0, "About to write to disk-cache for key %s"

    invoke-interface {p1}, LOs;->a()Ljava/lang/String;

    move-result-object v1

    const-class v2, Lor;

    invoke-static {v2, v0, v1}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_0
    iget-object v0, p0, Lor;->a:LQ60;

    new-instance v1, Lzg;

    const/4 v3, 0x1

    invoke-direct {v1, v3, p2, p0}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    check-cast v0, LCU;

    invoke-virtual {v0, p1, v1}, LCU;->f(LOs;Lzg;)LP60;

    iget-object p2, p0, Lor;->f:LX81;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "Successful disk-cache write for key %s"

    invoke-interface {p1}, LOs;->a()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, p2, v0}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p2

    invoke-interface {p1}, LOs;->a()Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v0, "Failed to write to disk-cache for key %s"

    invoke-static {p2, v0, p1}, Lv50;->r(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method
