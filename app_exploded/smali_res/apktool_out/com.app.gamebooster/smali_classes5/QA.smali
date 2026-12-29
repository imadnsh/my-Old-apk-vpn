.class public final LQA;
.super LnB0;
.source "SourceFile"

# interfaces
.implements LPA;


# virtual methods
.method public final G(LAF;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0, p1}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    return-object p1
.end method

.method public final H()LTs;
    .locals 6

    new-instance v0, LTs;

    sget-object v2, LlB0;->b:LlB0;

    const/4 v1, 0x3

    invoke-static {v1, v2}, LCg2;->p(ILjava/lang/Object;)V

    sget-object v3, LmB0;->b:LmB0;

    invoke-static {v1, v3}, LCg2;->p(ILjava/lang/Object;)V

    const/16 v5, 0x1d

    const/4 v4, 0x0

    move-object v1, p0

    invoke-direct/range {v0 .. v5}, LTs;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v0
.end method

.method public final g0(Ljava/lang/Throwable;)Z
    .locals 2

    new-instance v0, LUA;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1}, LUA;-><init>(ZLjava/lang/Throwable;)V

    invoke-virtual {p0, v0}, LnB0;->T(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method
