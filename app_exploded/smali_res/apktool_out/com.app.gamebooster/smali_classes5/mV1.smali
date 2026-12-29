.class public LmV1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcp0;
.implements Lnn0;


# instance fields
.field public final a:Lc11;

.field public final b:LF20;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lc11;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc11;",
            ")V"
        }
    .end annotation

    const-string v0, "store"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LmV1;->a:Lc11;

    new-instance v0, LF20;

    invoke-direct {v0}, LF20;-><init>()V

    iput-object v0, p0, LmV1;->b:LF20;

    const-string v0, "-singleton-"

    iput-object v0, p0, LmV1;->c:Ljava/lang/String;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LmV1;->d:Ljava/lang/Object;

    iget-object p1, p1, Lc11;->c:LF20;

    invoke-virtual {p1, p0}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a()LQ01;
    .locals 3

    const-string v0, "Unable to initialize model from store "

    monitor-enter p0

    :try_start_0
    iget-object v1, p0, LmV1;->a:Lc11;

    iget-object v2, p0, LmV1;->c:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    monitor-exit p0

    return-object v1

    :cond_0
    :try_start_1
    iget-object v1, p0, LmV1;->a:Lc11;

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Lmn0;->j(Lorg/json/JSONObject;)LQ01;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v0, p0, LmV1;->c:Ljava/lang/String;

    invoke-virtual {v1, v0}, LQ01;->z(Ljava/lang/String;)V

    iget-object v0, p0, LmV1;->a:Lc11;

    const-string v2, "NORMAL"

    invoke-virtual {v0, v1, v2}, Lc11;->a(LQ01;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object v1

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_1
    :try_start_2
    new-instance v1, Ljava/lang/Exception;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LmV1;->a:Lc11;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_0
    monitor-exit p0

    throw v0
.end method

.method public final b(LQ01;Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, LmV1;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0}, LmV1;->a()LQ01;

    move-result-object v1

    iget-object v2, p0, LmV1;->c:Ljava/lang/String;

    invoke-virtual {v1, p1, v2}, LQ01;->u(LQ01;Ljava/lang/String;)V

    iget-object p1, p0, LmV1;->a:Lc11;

    invoke-virtual {p1}, Lc11;->h()V

    iget-object p1, p0, LmV1;->b:LF20;

    new-instance v2, LlV1;

    invoke-direct {v2, v1, p2}, LlV1;-><init>(LQ01;Ljava/lang/String;)V

    invoke-virtual {p1, v2}, LF20;->a(Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final c(LT01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LkV1;

    invoke-direct {v0, p1, p2}, LkV1;-><init>(LT01;Ljava/lang/String;)V

    iget-object p1, p0, LmV1;->b:LF20;

    invoke-virtual {p1, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final e(Ldp0;)V
    .locals 1

    const-string v0, "handler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LmV1;->b:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method

.method public final g(LQ01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "tag"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final h(LQ01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "tag"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final bridge synthetic i(Ljava/lang/Object;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method
