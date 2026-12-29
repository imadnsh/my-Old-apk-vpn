.class public abstract LsF0;
.super LWD0;
.source "SourceFile"

# interfaces
.implements LtE0;


# virtual methods
.method public final isExternal()Z
    .locals 1

    invoke-virtual {p0}, LsF0;->t()Ltt1;

    move-result-object v0

    check-cast v0, Lut1;

    iget-boolean v0, v0, Lut1;->g:Z

    return v0
.end method

.method public final isInfix()Z
    .locals 1

    invoke-virtual {p0}, LsF0;->t()Ltt1;

    const/4 v0, 0x0

    return v0
.end method

.method public final isInline()Z
    .locals 1

    invoke-virtual {p0}, LsF0;->t()Ltt1;

    move-result-object v0

    check-cast v0, Lut1;

    iget-boolean v0, v0, Lut1;->j:Z

    return v0
.end method

.method public final isOperator()Z
    .locals 1

    invoke-virtual {p0}, LsF0;->t()Ltt1;

    const/4 v0, 0x0

    return v0
.end method

.method public final isSuspend()Z
    .locals 1

    invoke-virtual {p0}, LsF0;->t()Ltt1;

    const/4 v0, 0x0

    return v0
.end method

.method public final n()LrE0;
    .locals 1

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    iget-object v0, v0, LxF0;->g:LrE0;

    return-object v0
.end method

.method public final o()LAt;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final s()Z
    .locals 1

    invoke-virtual {p0}, LsF0;->u()LxF0;

    move-result-object v0

    invoke-virtual {v0}, LxF0;->s()Z

    move-result v0

    return v0
.end method

.method public abstract t()Ltt1;
.end method

.method public abstract u()LxF0;
.end method
