.class public LvQ;
.super Lq0;
.source "SourceFile"

# interfaces
.implements LuQ;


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
