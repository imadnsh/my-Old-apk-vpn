.class public abstract Lnm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHK;


# virtual methods
.method public a(LNJ;)V
    .locals 0

    return-void
.end method

.method public final b(LNJ;)V
    .locals 1

    :try_start_0
    invoke-virtual {p0, p1}, Lnm;->d(LNJ;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {p1}, LNJ;->close()Z

    return-void

    :catchall_0
    move-exception v0

    invoke-interface {p1}, LNJ;->close()Z

    throw v0
.end method

.method public final c(LNJ;)V
    .locals 2

    check-cast p1, Lt0;

    invoke-virtual {p1}, Lt0;->f()Z

    move-result v0

    :try_start_0
    invoke-virtual {p0, p1}, Lnm;->e(Lt0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    invoke-interface {p1}, LNJ;->close()Z

    :cond_0
    return-void

    :catchall_0
    move-exception v1

    if-eqz v0, :cond_1

    invoke-interface {p1}, LNJ;->close()Z

    :cond_1
    throw v1
.end method

.method public abstract d(LNJ;)V
.end method

.method public abstract e(Lt0;)V
.end method
