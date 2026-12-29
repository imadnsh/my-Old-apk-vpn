.class public abstract LzQ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lus1;


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:LHw0;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;LHw0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LzQ0;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, LzQ0;->b:LHw0;

    return-void
.end method


# virtual methods
.method public final b(Ljm;Lvs1;)V
    .locals 10

    move-object v0, p2

    check-cast v0, LDm;

    iget-object v4, v0, LDm;->c:Lys1;

    iget-object v7, v0, LDm;->a:LIr0;

    const-string v1, "local"

    const-string v2, "fetch"

    invoke-virtual {v0, v1, v2}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v1, LyQ0;

    invoke-virtual {p0}, LzQ0;->e()Ljava/lang/String;

    move-result-object v6

    move-object v8, v4

    move-object v9, p2

    move-object v2, p0

    move-object v3, p1

    move-object v5, p2

    invoke-direct/range {v1 .. v9}, LyQ0;-><init>(LzQ0;Ljm;Lys1;Lvs1;Ljava/lang/String;LIr0;Lys1;Lvs1;)V

    new-instance p1, LDM;

    const/4 p2, 0x3

    invoke-direct {p1, v1, p2}, LDM;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, p1}, LDm;->a(LEm;)V

    iget-object p1, v2, LzQ0;->a:Ljava/util/concurrent/Executor;

    invoke-interface {p1, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final c(ILjava/io/InputStream;)LF00;
    .locals 5

    const-string v0, "inputStream"

    iget-object v1, p0, LzQ0;->b:LHw0;

    const/4 v2, 0x0

    if-gtz p1, :cond_0

    :try_start_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LkZ0;

    iget-object v0, v1, LHw0;->b:Ljava/lang/Object;

    check-cast v0, LhZ0;

    iget-object v3, v0, LhZ0;->j:[I

    const/4 v4, 0x0

    aget v3, v3, v4

    invoke-direct {p1, v0, v3}, LkZ0;-><init>(LhZ0;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v0, v1, LHw0;->c:Ljava/lang/Object;

    check-cast v0, Ldm;

    invoke-virtual {v0, p2, p1}, Ldm;->u(Ljava/io/InputStream;Ljava/io/OutputStream;)V

    invoke-virtual {p1}, LkZ0;->e()LjZ0;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {p1}, LkZ0;->close()V

    invoke-static {v0}, LAN;->D(Ljava/io/Closeable;)LAN;

    move-result-object p1

    :goto_0
    move-object v2, p1

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1}, LkZ0;->close()V

    throw v0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LkZ0;

    iget-object v3, v1, LHw0;->b:Ljava/lang/Object;

    check-cast v3, LhZ0;

    invoke-direct {v0, v3, p1}, LkZ0;-><init>(LhZ0;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object p1, v1, LHw0;->c:Ljava/lang/Object;

    check-cast p1, Ldm;

    invoke-virtual {p1, p2, v0}, Ldm;->u(Ljava/io/InputStream;Ljava/io/OutputStream;)V

    invoke-virtual {v0}, LkZ0;->e()LjZ0;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    invoke-virtual {v0}, LkZ0;->close()V

    invoke-static {p1}, LAN;->D(Ljava/io/Closeable;)LAN;

    move-result-object p1

    goto :goto_0

    :goto_1
    new-instance p1, LF00;

    invoke-direct {p1, v2}, LF00;-><init>(LAN;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-static {p2}, Laz;->b(Ljava/io/InputStream;)V

    invoke-virtual {v2}, LAN;->close()V

    return-object p1

    :catchall_2
    move-exception p1

    :try_start_5
    invoke-virtual {v0}, LkZ0;->close()V

    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_2
    invoke-static {p2}, Laz;->b(Ljava/io/InputStream;)V

    invoke-static {v2}, LAN;->h(LAN;)V

    throw p1
.end method

.method public abstract d(LIr0;)LF00;
.end method

.method public abstract e()Ljava/lang/String;
.end method
