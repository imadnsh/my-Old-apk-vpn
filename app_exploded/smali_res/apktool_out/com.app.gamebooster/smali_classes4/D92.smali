.class public final LD92;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;
.implements LHW;
.implements LOP1;


# instance fields
.field public a:Ljava/lang/String;

.field public b:LF92;

.field public c:LHb0;

.field public d:I

.field public e:Z

.field public f:I

.field public g:I

.field public h:LHz;

.field public i:Ljava/util/HashMap;

.field public j:Lpl1;

.field public k:LB92;

.field public l:LC92;


# virtual methods
.method public final J(LYP1;)V
    .locals 6

    iget-object v0, p0, LD92;->k:LB92;

    if-nez v0, :cond_0

    new-instance v0, LB92;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LB92;-><init>(LD92;I)V

    iput-object v0, p0, LD92;->k:LB92;

    :cond_0
    new-instance v1, Lwd;

    iget-object v2, p0, LD92;->a:Ljava/lang/String;

    invoke-direct {v1, v2}, Lwd;-><init>(Ljava/lang/String;)V

    sget-object v2, LWP1;->a:[LqF0;

    sget-object v2, LUP1;->B:LXP1;

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {p1, v2, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-object v1, p0, LD92;->l:LC92;

    if-eqz v1, :cond_1

    iget-boolean v2, v1, LC92;->c:Z

    sget-object v3, LUP1;->D:LXP1;

    sget-object v4, LWP1;->a:[LqF0;

    const/16 v5, 0x11

    aget-object v5, v4, v5

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-interface {p1, v3, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v2, Lwd;

    iget-object v1, v1, LC92;->b:Ljava/lang/String;

    invoke-direct {v2, v1}, Lwd;-><init>(Ljava/lang/String;)V

    sget-object v1, LUP1;->C:LXP1;

    const/16 v3, 0x10

    aget-object v3, v4, v3

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_1
    new-instance v1, LB92;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LB92;-><init>(LD92;I)V

    sget-object v2, LJP1;->l:LXP1;

    new-instance v3, Lz2;

    const/4 v4, 0x0

    invoke-direct {v3, v4, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v2, v3}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v1, LB92;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, LB92;-><init>(LD92;I)V

    sget-object v2, LJP1;->m:LXP1;

    new-instance v3, Lz2;

    invoke-direct {v3, v4, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v2, v3}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v1, LKN1;

    const/16 v2, 0xb

    invoke-direct {v1, p0, v2}, LKN1;-><init>(Ljava/lang/Object;I)V

    sget-object v2, LJP1;->n:LXP1;

    new-instance v3, Lz2;

    invoke-direct {v3, v4, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v2, v3}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    invoke-static {p1, v0}, LWP1;->a(LYP1;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final draw(LKE;)V
    .locals 10

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_5

    :cond_0
    iget-object v0, p0, LD92;->l:LC92;

    if-eqz v0, :cond_2

    iget-boolean v1, v0, LC92;->c:Z

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    iget-object v0, v0, LC92;->d:Lpl1;

    if-nez v0, :cond_3

    :cond_2
    invoke-virtual {p0}, LD92;->r0()Lpl1;

    move-result-object v0

    :cond_3
    iget-object v1, v0, Lpl1;->j:Lda;

    if-eqz v1, :cond_e

    check-cast p1, LwJ0;

    iget-object p1, p1, LwJ0;->a:Lvu;

    iget-object p1, p1, Lvu;->b:LHS;

    invoke-virtual {p1}, LHS;->B()Ltu;

    move-result-object v2

    iget-boolean p1, v0, Lpl1;->k:Z

    if-eqz p1, :cond_4

    iget-wide v3, v0, Lpl1;->l:J

    const/16 v0, 0x20

    shr-long v5, v3, v0

    long-to-int v0, v5

    int-to-float v5, v0

    const-wide v6, 0xffffffffL

    and-long/2addr v3, v6

    long-to-int v0, v3

    int-to-float v6, v0

    invoke-interface {v2}, Ltu;->n()V

    const/4 v4, 0x0

    const/4 v7, 0x1

    const/4 v3, 0x0

    invoke-interface/range {v2 .. v7}, Ltu;->e(FFFFI)V

    :cond_4
    :try_start_0
    iget-object v0, p0, LD92;->b:LF92;

    iget-object v0, v0, LF92;->a:LPX1;

    iget-object v3, v0, LPX1;->m:Lv72;

    if-nez v3, :cond_5

    sget-object v3, Lv72;->b:Lv72;

    :cond_5
    move-object v6, v3

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_6

    :goto_1
    iget-object v3, v0, LPX1;->n:LsS1;

    if-nez v3, :cond_6

    sget-object v3, LsS1;->d:LsS1;

    :cond_6
    move-object v5, v3

    iget-object v3, v0, LPX1;->p:LJW;

    if-nez v3, :cond_7

    sget-object v3, LG70;->a:LG70;

    :cond_7
    move-object v7, v3

    iget-object v0, v0, LPX1;->a:LD82;

    invoke-interface {v0}, LD82;->c()LRq;

    move-result-object v3

    if-eqz v3, :cond_8

    iget-object v0, p0, LD92;->b:LF92;

    iget-object v0, v0, LF92;->a:LPX1;

    iget-object v0, v0, LPX1;->a:LD82;

    invoke-interface {v0}, LD82;->a()F

    move-result v4

    invoke-virtual/range {v1 .. v7}, Lda;->g(Ltu;LRq;FLsS1;Lv72;LJW;)V

    goto :goto_4

    :cond_8
    iget-object v0, p0, LD92;->h:LHz;

    if-eqz v0, :cond_9

    invoke-interface {v0}, LHz;->a()J

    move-result-wide v3

    goto :goto_2

    :cond_9
    sget-wide v3, Lzz;->g:J

    :goto_2
    const-wide/16 v8, 0x10

    cmp-long v0, v3, v8

    if-eqz v0, :cond_a

    goto :goto_3

    :cond_a
    iget-object v0, p0, LD92;->b:LF92;

    invoke-virtual {v0}, LF92;->b()J

    move-result-wide v3

    cmp-long v0, v3, v8

    if-eqz v0, :cond_b

    iget-object v0, p0, LD92;->b:LF92;

    invoke-virtual {v0}, LF92;->b()J

    move-result-wide v3

    goto :goto_3

    :cond_b
    sget-wide v3, Lzz;->b:J

    :goto_3
    invoke-virtual/range {v1 .. v7}, Lda;->f(Ltu;JLsS1;Lv72;LJW;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_4
    if-eqz p1, :cond_c

    invoke-interface {v2}, Ltu;->h()V

    :cond_c
    :goto_5
    return-void

    :goto_6
    if-eqz p1, :cond_d

    invoke-interface {v2}, Ltu;->h()V

    :cond_d
    throw v0

    :cond_e
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache="

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LD92;->j:Lpl1;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", textSubstitution="

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, LD92;->l:LC92;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v0, 0x29

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lvw0;->b(Ljava/lang/String;)Ljava/lang/Void;

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 2

    move-object p2, p1

    check-cast p2, LpX0;

    iget-object v0, p0, LD92;->l:LC92;

    if-eqz v0, :cond_1

    iget-boolean v1, v0, LC92;->c:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v0, LC92;->d:Lpl1;

    if-nez v0, :cond_2

    :cond_1
    invoke-virtual {p0}, LD92;->r0()Lpl1;

    move-result-object v0

    :cond_2
    invoke-virtual {v0, p2}, Lpl1;->d(LcR;)V

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object p1

    invoke-virtual {v0, p3, p1}, Lpl1;->a(ILbJ0;)I

    move-result p1

    return p1
.end method

.method public final maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 1

    move-object p2, p1

    check-cast p2, LpX0;

    iget-object p3, p0, LD92;->l:LC92;

    if-eqz p3, :cond_1

    iget-boolean v0, p3, LC92;->c:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    :goto_0
    if-eqz p3, :cond_1

    iget-object p3, p3, LC92;->d:Lpl1;

    if-nez p3, :cond_2

    :cond_1
    invoke-virtual {p0}, LD92;->r0()Lpl1;

    move-result-object p3

    :cond_2
    invoke-virtual {p3, p2}, Lpl1;->d(LcR;)V

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object p1

    invoke-virtual {p3, p1}, Lpl1;->e(LbJ0;)Lol1;

    move-result-object p1

    invoke-interface {p1}, Lol1;->b()F

    move-result p1

    invoke-static {p1}, LGz0;->F(F)I

    move-result p1

    return p1
.end method

.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 4

    const-string v0, "TextStringSimpleNode::measure"

    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, LD92;->l:LC92;

    if-eqz v0, :cond_1

    iget-boolean v1, v0, LC92;->c:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v0, LC92;->d:Lpl1;

    if-nez v0, :cond_2

    :cond_1
    invoke-virtual {p0}, LD92;->r0()Lpl1;

    move-result-object v0

    :cond_2
    invoke-virtual {v0, p1}, Lpl1;->d(LcR;)V

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v1

    invoke-virtual {v0, p3, p4, v1}, Lpl1;->b(JLbJ0;)Z

    move-result p3

    iget-object p4, v0, Lpl1;->n:Lol1;

    if-eqz p4, :cond_3

    invoke-interface {p4}, Lol1;->a()Z

    :cond_3
    iget-object p4, v0, Lpl1;->j:Lda;

    invoke-static {p4}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object p4, p4, Lda;->d:LY82;

    iget-wide v0, v0, Lpl1;->l:J

    if-eqz p3, :cond_5

    const/4 p3, 0x2

    invoke-static {p0, p3}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v2

    invoke-virtual {v2}, Lk91;->b1()V

    iget-object v2, p0, LD92;->i:Ljava/util/HashMap;

    if-nez v2, :cond_4

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2, p3}, Ljava/util/HashMap;-><init>(I)V

    iput-object v2, p0, LD92;->i:Ljava/util/HashMap;

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_4
    :goto_1
    sget-object p3, Ls7;->a:LXk0;

    const/4 v3, 0x0

    invoke-virtual {p4, v3}, LY82;->d(I)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, p3, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p3, Ls7;->b:LXk0;

    iget v3, p4, LY82;->g:I

    add-int/lit8 v3, v3, -0x1

    invoke-virtual {p4, v3}, LY82;->d(I)F

    move-result p4

    invoke-static {p4}, Ljava/lang/Math;->round(F)I

    move-result p4

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    invoke-interface {v2, p3, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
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

    iget-object v0, p0, LD92;->i:Ljava/util/HashMap;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v1, Lui;

    const/16 v2, 0x8

    invoke-direct {v1, p2, v2}, Lui;-><init>(Leo1;I)V

    invoke-interface {p1, p3, p4, v0, v1}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object p1

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public final minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 2

    move-object p2, p1

    check-cast p2, LpX0;

    iget-object v0, p0, LD92;->l:LC92;

    if-eqz v0, :cond_1

    iget-boolean v1, v0, LC92;->c:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v0, LC92;->d:Lpl1;

    if-nez v0, :cond_2

    :cond_1
    invoke-virtual {p0}, LD92;->r0()Lpl1;

    move-result-object v0

    :cond_2
    invoke-virtual {v0, p2}, Lpl1;->d(LcR;)V

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object p1

    invoke-virtual {v0, p3, p1}, Lpl1;->a(ILbJ0;)I

    move-result p1

    return p1
.end method

.method public final minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 1

    move-object p2, p1

    check-cast p2, LpX0;

    iget-object p3, p0, LD92;->l:LC92;

    if-eqz p3, :cond_1

    iget-boolean v0, p3, LC92;->c:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    :goto_0
    if-eqz p3, :cond_1

    iget-object p3, p3, LC92;->d:Lpl1;

    if-nez p3, :cond_2

    :cond_1
    invoke-virtual {p0}, LD92;->r0()Lpl1;

    move-result-object p3

    :cond_2
    invoke-virtual {p3, p2}, Lpl1;->d(LcR;)V

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object p1

    invoke-virtual {p3, p1}, Lpl1;->e(LbJ0;)Lol1;

    move-result-object p1

    invoke-interface {p1}, Lol1;->c()F

    move-result p1

    invoke-static {p1}, LGz0;->F(F)I

    move-result p1

    return p1
.end method

.method public final r0()Lpl1;
    .locals 9

    iget-object v0, p0, LD92;->j:Lpl1;

    if-nez v0, :cond_0

    new-instance v1, Lpl1;

    iget-object v2, p0, LD92;->a:Ljava/lang/String;

    iget-object v3, p0, LD92;->b:LF92;

    iget-object v4, p0, LD92;->c:LHb0;

    iget v5, p0, LD92;->d:I

    iget-boolean v6, p0, LD92;->e:Z

    iget v7, p0, LD92;->f:I

    iget v8, p0, LD92;->g:I

    invoke-direct/range {v1 .. v8}, Lpl1;-><init>(Ljava/lang/String;LF92;LHb0;IZII)V

    iput-object v1, p0, LD92;->j:Lpl1;

    :cond_0
    iget-object v0, p0, LD92;->j:Lpl1;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method
