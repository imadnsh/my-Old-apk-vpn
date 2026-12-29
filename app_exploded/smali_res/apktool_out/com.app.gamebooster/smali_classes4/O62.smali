.class public final LO62;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;
.implements LHW;
.implements LOP1;


# instance fields
.field public a:Lwd;

.field public b:LF92;

.field public c:LHb0;

.field public d:Lkotlin/jvm/functions/Function1;

.field public e:I

.field public f:Z

.field public g:I

.field public h:I

.field public i:Ljava/util/List;

.field public j:Lkotlin/jvm/functions/Function1;

.field public k:LHz;

.field public l:LW62;

.field public m:Lkotlin/jvm/functions/Function1;

.field public n:Ljava/util/Map;

.field public o:LV21;

.field public p:LM62;

.field public q:LN62;


# virtual methods
.method public final J(LYP1;)V
    .locals 6

    iget-object v0, p0, LO62;->p:LM62;

    if-nez v0, :cond_0

    new-instance v0, LM62;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LM62;-><init>(LO62;I)V

    iput-object v0, p0, LO62;->p:LM62;

    :cond_0
    iget-object v1, p0, LO62;->a:Lwd;

    sget-object v2, LWP1;->a:[LqF0;

    sget-object v2, LUP1;->B:LXP1;

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {p1, v2, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-object v1, p0, LO62;->q:LN62;

    if-eqz v1, :cond_1

    iget-object v2, v1, LN62;->b:Lwd;

    sget-object v3, LUP1;->C:LXP1;

    sget-object v4, LWP1;->a:[LqF0;

    const/16 v5, 0x10

    aget-object v5, v4, v5

    invoke-interface {p1, v3, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-boolean v1, v1, LN62;->c:Z

    sget-object v2, LUP1;->D:LXP1;

    const/16 v3, 0x11

    aget-object v3, v4, v3

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {p1, v2, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_1
    new-instance v1, LM62;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LM62;-><init>(LO62;I)V

    sget-object v2, LJP1;->l:LXP1;

    new-instance v3, Lz2;

    const/4 v4, 0x0

    invoke-direct {v3, v4, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v2, v3}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v1, LM62;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, LM62;-><init>(LO62;I)V

    sget-object v2, LJP1;->m:LXP1;

    new-instance v3, Lz2;

    invoke-direct {v3, v4, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v2, v3}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v1, LKN1;

    const/4 v2, 0x7

    invoke-direct {v1, p0, v2}, LKN1;-><init>(Ljava/lang/Object;I)V

    sget-object v2, LJP1;->n:LXP1;

    new-instance v3, Lz2;

    invoke-direct {v3, v4, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v2, v3}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    invoke-static {p1, v0}, LWP1;->a(LYP1;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final draw(LKE;)V
    .locals 13

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_8

    :cond_0
    move-object v0, p1

    check-cast v0, LwJ0;

    iget-object v1, v0, LwJ0;->a:Lvu;

    iget-object v1, v1, Lvu;->b:LHS;

    invoke-virtual {v1}, LHS;->B()Ltu;

    move-result-object v3

    invoke-virtual {p0, p1}, LO62;->s0(LcR;)LV21;

    move-result-object p1

    iget-object v1, p1, LV21;->o:Le92;

    if-eqz v1, :cond_12

    iget-object v2, v1, Le92;->b:LS21;

    invoke-virtual {v1}, Le92;->d()Z

    move-result p1

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz p1, :cond_2

    iget p1, p0, LO62;->e:I

    const/4 v4, 0x3

    if-ne p1, v4, :cond_1

    goto :goto_0

    :cond_1
    move p1, v9

    goto :goto_1

    :cond_2
    :goto_0
    move p1, v10

    :goto_1
    if-eqz p1, :cond_3

    iget-wide v4, v1, Le92;->c:J

    const/16 v1, 0x20

    shr-long v6, v4, v1

    long-to-int v6, v6

    int-to-float v6, v6

    const-wide v7, 0xffffffffL

    and-long/2addr v4, v7

    long-to-int v4, v4

    int-to-float v4, v4

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v5, v5

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v11, v4

    shl-long v4, v5, v1

    and-long v6, v11, v7

    or-long/2addr v4, v6

    const-wide/16 v6, 0x0

    invoke-static {v6, v7, v4, v5}, LUv2;->g(JJ)LiE1;

    move-result-object v1

    invoke-interface {v3}, Ltu;->n()V

    invoke-static {v3, v1}, Ltu;->s(Ltu;LiE1;)V

    :cond_3
    :try_start_0
    iget-object v1, p0, LO62;->b:LF92;

    iget-object v1, v1, LF92;->a:LPX1;

    iget-object v4, v1, LPX1;->m:Lv72;

    if-nez v4, :cond_4

    sget-object v4, Lv72;->b:Lv72;

    :cond_4
    move-object v7, v4

    goto :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_a

    :goto_2
    iget-object v4, v1, LPX1;->n:LsS1;

    if-nez v4, :cond_5

    sget-object v4, LsS1;->d:LsS1;

    :cond_5
    move-object v6, v4

    iget-object v4, v1, LPX1;->p:LJW;

    if-nez v4, :cond_6

    sget-object v4, LG70;->a:LG70;

    :cond_6
    move-object v8, v4

    iget-object v1, v1, LPX1;->a:LD82;

    invoke-interface {v1}, LD82;->c()LRq;

    move-result-object v4

    if-eqz v4, :cond_7

    iget-object v1, p0, LO62;->b:LF92;

    iget-object v1, v1, LF92;->a:LPX1;

    iget-object v1, v1, LPX1;->a:LD82;

    invoke-interface {v1}, LD82;->a()F

    move-result v5

    invoke-static/range {v2 .. v8}, LS21;->j(LS21;Ltu;LRq;FLsS1;Lv72;LJW;)V

    goto :goto_5

    :cond_7
    iget-object v1, p0, LO62;->k:LHz;

    if-eqz v1, :cond_8

    invoke-interface {v1}, LHz;->a()J

    move-result-wide v4

    goto :goto_3

    :cond_8
    sget-wide v4, Lzz;->g:J

    :goto_3
    const-wide/16 v11, 0x10

    cmp-long v1, v4, v11

    if-eqz v1, :cond_9

    goto :goto_4

    :cond_9
    iget-object v1, p0, LO62;->b:LF92;

    invoke-virtual {v1}, LF92;->b()J

    move-result-wide v4

    cmp-long v1, v4, v11

    if-eqz v1, :cond_a

    iget-object v1, p0, LO62;->b:LF92;

    invoke-virtual {v1}, LF92;->b()J

    move-result-wide v4

    goto :goto_4

    :cond_a
    sget-wide v4, Lzz;->b:J

    :goto_4
    invoke-static/range {v2 .. v8}, LS21;->i(LS21;Ltu;JLsS1;Lv72;LJW;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_5
    if-eqz p1, :cond_b

    invoke-interface {v3}, Ltu;->h()V

    :cond_b
    iget-object p1, p0, LO62;->q:LN62;

    if-eqz p1, :cond_c

    iget-boolean p1, p1, LN62;->c:Z

    if-ne p1, v9, :cond_c

    move p1, v10

    goto :goto_6

    :cond_c
    iget-object p1, p0, LO62;->a:Lwd;

    invoke-static {p1}, Luh0;->A(Lwd;)Z

    move-result p1

    :goto_6
    if-nez p1, :cond_10

    iget-object p1, p0, LO62;->i:Ljava/util/List;

    check-cast p1, Ljava/util/Collection;

    if-eqz p1, :cond_e

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_d

    goto :goto_7

    :cond_d
    move v9, v10

    :cond_e
    :goto_7
    if-nez v9, :cond_f

    goto :goto_9

    :cond_f
    :goto_8
    return-void

    :cond_10
    :goto_9
    invoke-virtual {v0}, LwJ0;->a()V

    return-void

    :goto_a
    if-eqz p1, :cond_11

    invoke-interface {v3}, Ltu;->h()V

    :cond_11
    throw v0

    :cond_12
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 0

    invoke-virtual {p0, p1}, LO62;->s0(LcR;)LV21;

    move-result-object p2

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object p1

    invoke-virtual {p2, p3, p1}, LV21;->a(ILbJ0;)I

    move-result p1

    return p1
.end method

.method public final maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 0

    invoke-virtual {p0, p1}, LO62;->s0(LcR;)LV21;

    move-result-object p2

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object p1

    invoke-virtual {p2, p1}, LV21;->e(LbJ0;)LsN;

    move-result-object p1

    invoke-virtual {p1}, LsN;->b()F

    move-result p1

    invoke-static {p1}, LGz0;->F(F)I

    move-result p1

    return p1
.end method

.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 4

    const-string v0, "TextAnnotatedStringNode:measure"

    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0, p1}, LO62;->s0(LcR;)LV21;

    move-result-object v0

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v1

    invoke-virtual {v0, p3, p4, v1}, LV21;->c(JLbJ0;)Z

    move-result p3

    iget-object p4, v0, LV21;->o:Le92;

    if-eqz p4, :cond_4

    iget-wide v0, p4, Le92;->c:J

    iget-object v2, p4, Le92;->b:LS21;

    iget-object v2, v2, LS21;->a:LsN;

    invoke-virtual {v2}, LsN;->a()Z

    if-eqz p3, :cond_2

    const/4 p3, 0x2

    invoke-static {p0, p3}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v2

    invoke-virtual {v2}, Lk91;->b1()V

    iget-object v2, p0, LO62;->d:Lkotlin/jvm/functions/Function1;

    if-eqz v2, :cond_0

    invoke-interface {v2, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v2, p0, LO62;->n:Ljava/util/Map;

    if-nez v2, :cond_1

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2, p3}, Ljava/util/LinkedHashMap;-><init>(I)V

    :cond_1
    sget-object p3, Ls7;->a:LXk0;

    iget v3, p4, Le92;->d:F

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, p3, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p3, Ls7;->b:LXk0;

    iget v3, p4, Le92;->e:F

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, p3, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v2, p0, LO62;->n:Ljava/util/Map;

    :cond_2
    iget-object p3, p0, LO62;->j:Lkotlin/jvm/functions/Function1;

    if-eqz p3, :cond_3

    iget-object p4, p4, Le92;->f:Ljava/util/ArrayList;

    invoke-interface {p3, p4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    const/16 p3, 0x20

    shr-long p3, v0, p3

    long-to-int p3, p3

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int p4, v0

    invoke-static {p3, p3, p4, p4}, LY51;->A(IIII)J

    move-result-wide v0

    invoke-interface {p2, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget-object v0, p0, LO62;->n:Ljava/util/Map;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, Lui;

    const/4 v2, 0x6

    invoke-direct {v1, p2, v2}, Lui;-><init>(Leo1;I)V

    invoke-interface {p1, p3, p4, v0, v1}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object p1

    :cond_4
    :try_start_1
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public final minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 0

    invoke-virtual {p0, p1}, LO62;->s0(LcR;)LV21;

    move-result-object p2

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object p1

    invoke-virtual {p2, p3, p1}, LV21;->a(ILbJ0;)I

    move-result p1

    return p1
.end method

.method public final minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 0

    invoke-virtual {p0, p1}, LO62;->s0(LcR;)LV21;

    move-result-object p2

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object p1

    invoke-virtual {p2, p1}, LV21;->e(LbJ0;)LsN;

    move-result-object p1

    invoke-virtual {p1}, LsN;->c()F

    move-result p1

    invoke-static {p1}, LGz0;->F(F)I

    move-result p1

    return p1
.end method

.method public final r0()LV21;
    .locals 11

    iget-object v0, p0, LO62;->o:LV21;

    if-nez v0, :cond_0

    new-instance v1, LV21;

    iget-object v2, p0, LO62;->a:Lwd;

    iget-object v3, p0, LO62;->b:LF92;

    iget-object v4, p0, LO62;->c:LHb0;

    iget v5, p0, LO62;->e:I

    iget-boolean v6, p0, LO62;->f:Z

    iget v7, p0, LO62;->g:I

    iget v8, p0, LO62;->h:I

    iget-object v9, p0, LO62;->i:Ljava/util/List;

    iget-object v10, p0, LO62;->l:LW62;

    invoke-direct/range {v1 .. v10}, LV21;-><init>(Lwd;LF92;LHb0;IZIILjava/util/List;LW62;)V

    iput-object v1, p0, LO62;->o:LV21;

    :cond_0
    iget-object v0, p0, LO62;->o:LV21;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method

.method public final s0(LcR;)LV21;
    .locals 2

    iget-object v0, p0, LO62;->q:LN62;

    if-eqz v0, :cond_0

    iget-boolean v1, v0, LN62;->c:Z

    if-eqz v1, :cond_0

    iget-object v0, v0, LN62;->d:LV21;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LV21;->d(LcR;)V

    return-object v0

    :cond_0
    invoke-virtual {p0}, LO62;->r0()LV21;

    move-result-object v0

    invoke-virtual {v0, p1}, LV21;->d(LcR;)V

    return-object v0
.end method
