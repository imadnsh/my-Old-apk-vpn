.class public final LZy0;
.super LWy0;
.source "SourceFile"


# instance fields
.field public b:LVy0;

.field public c:Z


# virtual methods
.method public final maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 1

    iget-object p1, p0, LZy0;->b:LVy0;

    sget-object v0, LVy0;->a:LVy0;

    if-ne p1, v0, :cond_0

    invoke-interface {p2, p3}, LSy0;->L(I)I

    move-result p1

    return p1

    :cond_0
    invoke-interface {p2, p3}, LSy0;->N(I)I

    move-result p1

    return p1
.end method

.method public final minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 1

    iget-object p1, p0, LZy0;->b:LVy0;

    sget-object v0, LVy0;->a:LVy0;

    if-ne p1, v0, :cond_0

    invoke-interface {p2, p3}, LSy0;->L(I)I

    move-result p1

    return p1

    :cond_0
    invoke-interface {p2, p3}, LSy0;->N(I)I

    move-result p1

    return p1
.end method

.method public final r0(LiX0;J)J
    .locals 2

    iget-object v0, p0, LZy0;->b:LVy0;

    sget-object v1, LVy0;->a:LVy0;

    if-ne v0, v1, :cond_0

    invoke-static {p2, p3}, LqE;->g(J)I

    move-result p2

    invoke-interface {p1, p2}, LSy0;->L(I)I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-static {p2, p3}, LqE;->g(J)I

    move-result p2

    invoke-interface {p1, p2}, LSy0;->N(I)I

    move-result p1

    :goto_0
    const/4 p2, 0x0

    if-gez p1, :cond_1

    move p1, p2

    :cond_1
    if-ltz p1, :cond_2

    goto :goto_1

    :cond_2
    const-string p3, "width must be >= 0"

    invoke-static {p3}, Luw0;->a(Ljava/lang/String;)V

    :goto_1
    const p3, 0x7fffffff

    invoke-static {p1, p1, p2, p3}, LtE;->h(IIII)J

    move-result-wide p1

    return-wide p1
.end method

.method public final s0()Z
    .locals 1

    iget-boolean v0, p0, LZy0;->c:Z

    return v0
.end method
