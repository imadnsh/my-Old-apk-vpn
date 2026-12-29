.class public final LsY;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LzU;


# instance fields
.field public final a:I

.field public final b:Lm32;

.field public final c:Ljava/lang/String;

.field public final d:LU81;

.field public volatile e:LQz0;


# direct methods
.method public constructor <init>(ILiU;Ljava/lang/String;LU81;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LsY;->a:I

    iput-object p4, p0, LsY;->d:LU81;

    iput-object p2, p0, LsY;->b:Lm32;

    iput-object p3, p0, LsY;->c:Ljava/lang/String;

    new-instance p1, LQz0;

    const/4 p2, 0x0

    const/4 p3, 0x0

    invoke-direct {p1, p3, p2, p2}, LQz0;-><init>(ZLjava/lang/Object;Ljava/lang/Object;)V

    iput-object p1, p0, LsY;->e:LQz0;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    :try_start_0
    invoke-virtual {p0}, LsY;->i()LzU;

    move-result-object v0

    invoke-interface {v0}, LzU;->a()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-class v1, LsY;

    const-string v2, "purgeUnexpectedResources"

    invoke-static {v1, v2, v0}, Lv50;->f(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/String;)LHS;
    .locals 1

    invoke-virtual {p0}, LsY;->i()LzU;

    move-result-object v0

    invoke-interface {v0, p1, p2}, LzU;->b(Ljava/lang/Object;Ljava/lang/String;)LHS;

    move-result-object p1

    return-object p1
.end method

.method public final c(Ljava/lang/String;LtU1;)LP60;
    .locals 1

    invoke-virtual {p0}, LsY;->i()LzU;

    move-result-object v0

    invoke-interface {v0, p1, p2}, LzU;->c(Ljava/lang/String;LtU1;)LP60;

    move-result-object p1

    return-object p1
.end method

.method public final d(Ljava/lang/String;LtU1;)Z
    .locals 1

    invoke-virtual {p0}, LsY;->i()LzU;

    move-result-object v0

    invoke-interface {v0, p1, p2}, LzU;->d(Ljava/lang/String;LtU1;)Z

    move-result p1

    return p1
.end method

.method public final e(LPN;)J
    .locals 2

    invoke-virtual {p0}, LsY;->i()LzU;

    move-result-object v0

    invoke-interface {v0, p1}, LzU;->e(LPN;)J

    move-result-wide v0

    return-wide v0
.end method

.method public final f()Ljava/util/Collection;
    .locals 1

    invoke-virtual {p0}, LsY;->i()LzU;

    move-result-object v0

    invoke-interface {v0}, LzU;->f()Ljava/util/Collection;

    move-result-object v0

    return-object v0
.end method

.method public final g()V
    .locals 1

    invoke-virtual {p0}, LsY;->i()LzU;

    move-result-object v0

    invoke-interface {v0}, LzU;->g()V

    return-void
.end method

.method public final h()V
    .locals 6

    new-instance v0, Ljava/io/File;

    iget-object v1, p0, LsY;->b:Lm32;

    invoke-interface {v1}, Lm32;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/io/File;

    iget-object v2, p0, LsY;->c:Ljava/lang/String;

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    :try_start_0
    invoke-static {v0}, LH02;->F(Ljava/io/File;)V
    :try_end_0
    .catch Lcom/facebook/common/file/FileUtils$CreateDirectoryException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Lv50;->a:LW81;

    const/4 v3, 0x3

    invoke-virtual {v2, v3}, LW81;->m(I)Z

    move-result v2

    if-eqz v2, :cond_0

    const-class v2, LsY;

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Created cache directory "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v2, v1}, LW81;->n(ILjava/lang/String;Ljava/lang/String;)V

    :cond_0
    new-instance v1, LRN;

    iget v2, p0, LsY;->a:I

    iget-object v3, p0, LsY;->d:LU81;

    invoke-direct {v1, v0, v2, v3}, LRN;-><init>(Ljava/io/File;ILU81;)V

    new-instance v2, LQz0;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v0, v1}, LQz0;-><init>(ZLjava/lang/Object;Ljava/lang/Object;)V

    iput-object v2, p0, LsY;->e:LQz0;

    return-void

    :catch_0
    move-exception v0

    iget-object v1, p0, LsY;->d:LU81;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw v0
.end method

.method public final declared-synchronized i()LzU;
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LsY;->e:LQz0;

    iget-object v1, v0, LQz0;->a:Ljava/lang/Object;

    check-cast v1, LzU;

    if-eqz v1, :cond_0

    iget-object v0, v0, LQz0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_0
    iget-object v0, p0, LsY;->e:LQz0;

    iget-object v0, v0, LQz0;->a:Ljava/lang/Object;

    check-cast v0, LzU;

    if-eqz v0, :cond_1

    iget-object v0, p0, LsY;->e:LQz0;

    iget-object v0, v0, LQz0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    if-eqz v0, :cond_1

    iget-object v0, p0, LsY;->e:LQz0;

    iget-object v0, v0, LQz0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    invoke-static {v0}, LIK1;->V(Ljava/io/File;)Z

    :cond_1
    invoke-virtual {p0}, LsY;->h()V

    :cond_2
    iget-object v0, p0, LsY;->e:LQz0;

    iget-object v0, v0, LQz0;->a:Ljava/lang/Object;

    check-cast v0, LzU;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final isExternal()Z
    .locals 1

    :try_start_0
    invoke-virtual {p0}, LsY;->i()LzU;

    move-result-object v0

    invoke-interface {v0}, LzU;->isExternal()Z

    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    const/4 v0, 0x0

    return v0
.end method

.method public final remove(Ljava/lang/String;)J
    .locals 2

    invoke-virtual {p0}, LsY;->i()LzU;

    move-result-object v0

    invoke-interface {v0, p1}, LzU;->remove(Ljava/lang/String;)J

    move-result-wide v0

    return-wide v0
.end method
