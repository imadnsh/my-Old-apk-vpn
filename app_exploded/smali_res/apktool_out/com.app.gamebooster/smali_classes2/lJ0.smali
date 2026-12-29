.class public interface abstract LlJ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf11;


# virtual methods
.method public maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 4

    new-instance v0, LHO;

    sget-object v1, LBX0;->b:LBX0;

    sget-object v2, LCX0;->b:LCX0;

    const/4 v3, 0x1

    invoke-direct {v0, p2, v1, v2, v3}, LHO;-><init>(LSy0;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    const/4 p2, 0x0

    const/16 v1, 0xd

    invoke-static {p3, p2, v1}, LtE;->b(III)J

    move-result-wide p2

    new-instance v1, Lhz0;

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v2

    invoke-direct {v1, p1, v2}, Lhz0;-><init>(LTy0;LbJ0;)V

    invoke-interface {p0, v1, v0, p2, p3}, LlJ0;->measure-3p2s80s(LpX0;LiX0;J)LoX0;

    move-result-object p1

    invoke-interface {p1}, LoX0;->getHeight()I

    move-result p1

    return p1
.end method

.method public maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 4

    new-instance v0, LHO;

    sget-object v1, LBX0;->b:LBX0;

    sget-object v2, LCX0;->a:LCX0;

    const/4 v3, 0x1

    invoke-direct {v0, p2, v1, v2, v3}, LHO;-><init>(LSy0;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    const/4 p2, 0x0

    const/4 v1, 0x7

    invoke-static {p2, p3, v1}, LtE;->b(III)J

    move-result-wide p2

    new-instance v1, Lhz0;

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v2

    invoke-direct {v1, p1, v2}, Lhz0;-><init>(LTy0;LbJ0;)V

    invoke-interface {p0, v1, v0, p2, p3}, LlJ0;->measure-3p2s80s(LpX0;LiX0;J)LoX0;

    move-result-object p1

    invoke-interface {p1}, LoX0;->getWidth()I

    move-result p1

    return p1
.end method

.method public abstract measure-3p2s80s(LpX0;LiX0;J)LoX0;
.end method

.method public minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 4

    new-instance v0, LHO;

    sget-object v1, LBX0;->a:LBX0;

    sget-object v2, LCX0;->b:LCX0;

    const/4 v3, 0x1

    invoke-direct {v0, p2, v1, v2, v3}, LHO;-><init>(LSy0;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    const/4 p2, 0x0

    const/16 v1, 0xd

    invoke-static {p3, p2, v1}, LtE;->b(III)J

    move-result-wide p2

    new-instance v1, Lhz0;

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v2

    invoke-direct {v1, p1, v2}, Lhz0;-><init>(LTy0;LbJ0;)V

    invoke-interface {p0, v1, v0, p2, p3}, LlJ0;->measure-3p2s80s(LpX0;LiX0;J)LoX0;

    move-result-object p1

    invoke-interface {p1}, LoX0;->getHeight()I

    move-result p1

    return p1
.end method

.method public minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 4

    new-instance v0, LHO;

    sget-object v1, LBX0;->a:LBX0;

    sget-object v2, LCX0;->a:LCX0;

    const/4 v3, 0x1

    invoke-direct {v0, p2, v1, v2, v3}, LHO;-><init>(LSy0;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    const/4 p2, 0x0

    const/4 v1, 0x7

    invoke-static {p2, p3, v1}, LtE;->b(III)J

    move-result-wide p2

    new-instance v1, Lhz0;

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v2

    invoke-direct {v1, p1, v2}, Lhz0;-><init>(LTy0;LbJ0;)V

    invoke-interface {p0, v1, v0, p2, p3}, LlJ0;->measure-3p2s80s(LpX0;LiX0;J)LoX0;

    move-result-object p1

    invoke-interface {p1}, LoX0;->getWidth()I

    move-result p1

    return p1
.end method
