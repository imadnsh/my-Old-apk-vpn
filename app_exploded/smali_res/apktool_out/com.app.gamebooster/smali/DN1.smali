.class public final LDN1;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;
.implements LOP1;


# instance fields
.field public a:LHN1;

.field public b:Z

.field public c:Z


# virtual methods
.method public final J(LYP1;)V
    .locals 4

    invoke-static {p1}, LWP1;->g(LYP1;)V

    new-instance v0, LqN1;

    new-instance v1, LCN1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LCN1;-><init>(LDN1;I)V

    new-instance v2, LCN1;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, LCN1;-><init>(LDN1;I)V

    iget-boolean v3, p0, LDN1;->b:Z

    invoke-direct {v0, v1, v2, v3}, LqN1;-><init>(Lte0;Lte0;Z)V

    iget-boolean v1, p0, LDN1;->c:Z

    if-eqz v1, :cond_0

    sget-object v1, LUP1;->v:LXP1;

    sget-object v2, LWP1;->a:[LqF0;

    const/16 v3, 0xd

    aget-object v2, v2, v3

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-void

    :cond_0
    sget-object v1, LUP1;->u:LXP1;

    sget-object v2, LWP1;->a:[LqF0;

    const/16 v3, 0xc

    aget-object v2, v2, v3

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-void
.end method

.method public final maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 0

    iget-boolean p1, p0, LDN1;->c:Z

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const p3, 0x7fffffff

    :goto_0
    invoke-interface {p2, p3}, LSy0;->c(I)I

    move-result p1

    return p1
.end method

.method public final maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 0

    iget-boolean p1, p0, LDN1;->c:Z

    if-eqz p1, :cond_0

    const p3, 0x7fffffff

    :cond_0
    invoke-interface {p2, p3}, LSy0;->N(I)I

    move-result p1

    return p1
.end method

.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 9

    iget-boolean v0, p0, LDN1;->c:Z

    if-eqz v0, :cond_0

    sget-object v0, LFg1;->a:LFg1;

    goto :goto_0

    :cond_0
    sget-object v0, LFg1;->b:LFg1;

    :goto_0
    invoke-static {p3, p4, v0}, LQF0;->r(JLFg1;)V

    iget-boolean v0, p0, LDN1;->c:Z

    const v1, 0x7fffffff

    if-eqz v0, :cond_1

    move v7, v1

    goto :goto_1

    :cond_1
    invoke-static {p3, p4}, LqE;->g(J)I

    move-result v0

    move v7, v0

    :goto_1
    iget-boolean v0, p0, LDN1;->c:Z

    if-eqz v0, :cond_2

    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v1

    :cond_2
    move v5, v1

    const/4 v6, 0x0

    const/4 v8, 0x5

    const/4 v4, 0x0

    move-wide v2, p3

    invoke-static/range {v2 .. v8}, LqE;->a(JIIIII)J

    move-result-wide p3

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p2, Leo1;->a:I

    invoke-static {v2, v3}, LqE;->h(J)I

    move-result p4

    if-le p3, p4, :cond_3

    move p3, p4

    :cond_3
    iget p4, p2, Leo1;->b:I

    invoke-static {v2, v3}, LqE;->g(J)I

    move-result v0

    if-le p4, v0, :cond_4

    move p4, v0

    :cond_4
    iget v0, p2, Leo1;->b:I

    sub-int/2addr v0, p4

    iget v1, p2, Leo1;->a:I

    sub-int/2addr v1, p3

    iget-boolean v2, p0, LDN1;->c:Z

    if-eqz v2, :cond_5

    goto :goto_2

    :cond_5
    move v0, v1

    :goto_2
    iget-object v1, p0, LDN1;->a:LHN1;

    iget-object v2, v1, LHN1;->e:LLl1;

    iget-object v1, v1, LHN1;->a:LLl1;

    invoke-virtual {v2, v0}, LLl1;->i(I)V

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-virtual {v2}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v3

    goto :goto_3

    :cond_6
    const/4 v3, 0x0

    :goto_3
    invoke-static {v2}, LeM;->c0(LOW1;)LOW1;

    move-result-object v4

    :try_start_0
    invoke-virtual {v1}, LLl1;->h()I

    move-result v5

    if-le v5, v0, :cond_7

    invoke-virtual {v1, v0}, LLl1;->i(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_7

    :cond_7
    :goto_4
    invoke-static {v2, v4, v3}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    iget-object v1, p0, LDN1;->a:LHN1;

    iget-boolean v2, p0, LDN1;->c:Z

    if-eqz v2, :cond_8

    move v2, p4

    goto :goto_5

    :cond_8
    move v2, p3

    :goto_5
    iget-object v1, v1, LHN1;->b:LLl1;

    invoke-virtual {v1, v2}, LLl1;->i(I)V

    iget-object v1, p0, LDN1;->a:LHN1;

    iget-boolean v2, p0, LDN1;->c:Z

    if-eqz v2, :cond_9

    iget v2, p2, Leo1;->b:I

    goto :goto_6

    :cond_9
    iget v2, p2, Leo1;->a:I

    :goto_6
    iget-object v1, v1, LHN1;->c:LLl1;

    invoke-virtual {v1, v2}, LLl1;->i(I)V

    new-instance v1, LMD1;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v0, p2, v2}, LMD1;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v1}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1

    :goto_7
    invoke-static {v2, v4, v3}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p1
.end method

.method public final minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 0

    iget-boolean p1, p0, LDN1;->c:Z

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const p3, 0x7fffffff

    :goto_0
    invoke-interface {p2, p3}, LSy0;->E(I)I

    move-result p1

    return p1
.end method

.method public final minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 0

    iget-boolean p1, p0, LDN1;->c:Z

    if-eqz p1, :cond_0

    const p3, 0x7fffffff

    :cond_0
    invoke-interface {p2, p3}, LSy0;->L(I)I

    move-result p1

    return p1
.end method
