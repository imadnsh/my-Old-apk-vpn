.class public final LzW;
.super LnW;
.source "SourceFile"


# instance fields
.field public u:LbW1;

.field public v:LFg1;

.field public w:Z

.field public x:LHe0;

.field public y:LHe0;

.field public z:Z


# virtual methods
.method public final D0(J)V
    .locals 4

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LzW;->x:LHe0;

    sget-object v1, LvW;->a:LuW;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    sget-object v1, LVG;->d:LVG;

    new-instance v2, LxW;

    const/4 v3, 0x0

    invoke-direct {v2, p0, p1, p2, v3}, LxW;-><init>(LzW;JLyF;)V

    const/4 p1, 0x1

    invoke-static {v0, v3, v1, v2, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_1
    :goto_0
    return-void
.end method

.method public final E0(LXV;)V
    .locals 4

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LzW;->y:LHe0;

    sget-object v1, LvW;->b:LuW;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    sget-object v1, LVG;->d:LVG;

    new-instance v2, LyW;

    const/4 v3, 0x0

    invoke-direct {v2, p0, p1, v3}, LyW;-><init>(LzW;LXV;LyF;)V

    const/4 p1, 0x1

    invoke-static {v0, v3, v1, v2, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_1
    :goto_0
    return-void
.end method

.method public final J0()Z
    .locals 1

    iget-boolean v0, p0, LzW;->w:Z

    return v0
.end method

.method public final y0(LlW;LmW;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LzW;->u:LbW1;

    sget-object v1, LZ31;->a:LZ31;

    new-instance v1, LwW;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, v2}, LwW;-><init>(LlW;LzW;LyF;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, LZV1;

    invoke-direct {p1, v0, v1, v2}, LZV1;-><init>(LbW1;LwW;LyF;)V

    invoke-static {p1, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    sget-object v0, LTi2;->a:LTi2;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-ne p1, p2, :cond_1

    return-object p1

    :cond_1
    return-object v0
.end method
