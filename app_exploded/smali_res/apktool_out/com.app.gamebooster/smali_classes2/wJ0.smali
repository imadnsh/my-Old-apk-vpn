.class public final LwJ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LIW;
.implements LKE;


# instance fields
.field public final a:Lvu;

.field public b:LHW;


# direct methods
.method public constructor <init>()V
    .locals 1

    new-instance v0, Lvu;

    invoke-direct {v0}, Lvu;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LwJ0;->a:Lvu;

    return-void
.end method


# virtual methods
.method public final G(F)I
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-interface {v0, p1}, LcR;->G(F)I

    move-result p1

    return p1
.end method

.method public final H(LRq;FJLJW;)V
    .locals 6

    iget-object v0, p0, LwJ0;->a:Lvu;

    move-object v1, p1

    move v2, p2

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v5}, Lvu;->H(LRq;FJLJW;)V

    return-void
.end method

.method public final I(J)F
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-interface {v0, p1, p2}, LcR;->I(J)F

    move-result p1

    return p1
.end method

.method public final S(FIJJ)V
    .locals 7

    iget-object v0, p0, LwJ0;->a:Lvu;

    move v1, p1

    move v2, p2

    move-wide v3, p3

    move-wide v5, p5

    invoke-virtual/range {v0 .. v6}, Lvu;->S(FIJJ)V

    return-void
.end method

.method public final U(LRq;FFJJLJW;)V
    .locals 9

    iget-object v0, p0, LwJ0;->a:Lvu;

    move-object v1, p1

    move v2, p2

    move v3, p3

    move-wide v4, p4

    move-wide v6, p6

    move-object/from16 v8, p8

    invoke-virtual/range {v0 .. v8}, Lvu;->U(LRq;FFJJLJW;)V

    return-void
.end method

.method public final X(I)F
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-interface {v0, p1}, LcR;->X(I)F

    move-result p1

    return p1
.end method

.method public final Y(F)F
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-virtual {v0}, Lvu;->getDensity()F

    move-result v0

    div-float/2addr p1, v0

    return p1
.end method

.method public final Z(LXq0;JJJFLDz;I)V
    .locals 11

    iget-object v0, p0, LwJ0;->a:Lvu;

    move-object v1, p1

    move-wide v2, p2

    move-wide v4, p4

    move-wide/from16 v6, p6

    move/from16 v8, p8

    move-object/from16 v9, p9

    move/from16 v10, p10

    invoke-virtual/range {v0 .. v10}, Lvu;->Z(LXq0;JJJFLDz;I)V

    return-void
.end method

.method public final a()V
    .locals 11

    iget-object v0, p0, LwJ0;->a:Lvu;

    iget-object v1, v0, Lvu;->b:LHS;

    invoke-virtual {v1}, LHS;->B()Ltu;

    move-result-object v3

    iget-object v1, p0, LwJ0;->b:LHW;

    if-eqz v1, :cond_f

    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->getChild$ui()Lg11;

    move-result-object v2

    const/4 v9, 0x0

    const/4 v10, 0x4

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v4

    and-int/2addr v4, v10

    if-nez v4, :cond_1

    goto :goto_1

    :cond_1
    :goto_0
    if-eqz v2, :cond_4

    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/lit8 v4, v4, 0x2

    if-eqz v4, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/2addr v4, v10

    if-eqz v4, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v2}, Lg11;->getChild$ui()Lg11;

    move-result-object v2

    goto :goto_0

    :cond_4
    :goto_1
    move-object v2, v9

    :goto_2
    if-eqz v2, :cond_d

    move-object v1, v9

    :goto_3
    if-eqz v2, :cond_c

    instance-of v4, v2, LHW;

    if-eqz v4, :cond_5

    move-object v7, v2

    check-cast v7, LHW;

    iget-object v2, v0, Lvu;->b:LHS;

    iget-object v2, v2, LHS;->b:Ljava/lang/Object;

    move-object v8, v2

    check-cast v8, Lri0;

    invoke-static {v7, v10}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v6

    iget-wide v4, v6, Leo1;->c:J

    invoke-static {v4, v5}, LH02;->c0(J)J

    move-result-wide v4

    iget-object v2, v6, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v2

    invoke-interface {v2}, LJj1;->getSharedDrawScope()LwJ0;

    move-result-object v2

    invoke-virtual/range {v2 .. v8}, LwJ0;->c(Ltu;JLk91;LHW;Lri0;)V

    goto :goto_6

    :cond_5
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/2addr v4, v10

    if-eqz v4, :cond_b

    instance-of v4, v2, LLQ;

    if-eqz v4, :cond_b

    move-object v4, v2

    check-cast v4, LLQ;

    iget-object v4, v4, LLQ;->b:Lg11;

    const/4 v5, 0x0

    :goto_4
    const/4 v6, 0x1

    if-eqz v4, :cond_a

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/2addr v7, v10

    if-eqz v7, :cond_9

    add-int/lit8 v5, v5, 0x1

    if-ne v5, v6, :cond_6

    move-object v2, v4

    goto :goto_5

    :cond_6
    if-nez v1, :cond_7

    new-instance v1, LX31;

    const/16 v6, 0x10

    new-array v6, v6, [Lg11;

    invoke-direct {v1, v6}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_7
    if-eqz v2, :cond_8

    invoke-virtual {v1, v2}, LX31;->b(Ljava/lang/Object;)V

    move-object v2, v9

    :cond_8
    invoke-virtual {v1, v4}, LX31;->b(Ljava/lang/Object;)V

    :cond_9
    :goto_5
    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    goto :goto_4

    :cond_a
    if-ne v5, v6, :cond_b

    goto :goto_3

    :cond_b
    :goto_6
    invoke-static {v1}, LIK1;->M(LX31;)Lg11;

    move-result-object v2

    goto :goto_3

    :cond_c
    return-void

    :cond_d
    invoke-static {v1, v10}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v2

    invoke-virtual {v2}, Lk91;->U0()Lg11;

    move-result-object v4

    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v1

    if-ne v4, v1, :cond_e

    iget-object v2, v2, Lk91;->p:Lk91;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    :cond_e
    iget-object v0, v0, Lvu;->b:LHS;

    iget-object v0, v0, LHS;->b:Ljava/lang/Object;

    check-cast v0, Lri0;

    invoke-virtual {v2, v3, v0}, Lk91;->j1(Ltu;Lri0;)V

    return-void

    :cond_f
    const-string v0, "Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer."

    invoke-static {v0}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0
.end method

.method public final a0(Lkm1;LRq;FLJW;I)V
    .locals 6

    iget-object v0, p0, LwJ0;->a:Lvu;

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move v5, p5

    invoke-virtual/range {v0 .. v5}, Lvu;->a0(Lkm1;LRq;FLJW;I)V

    return-void
.end method

.method public final b()J
    .locals 2

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-interface {v0}, LIW;->b()J

    move-result-wide v0

    return-wide v0
.end method

.method public final c(Ltu;JLk91;LHW;Lri0;)V
    .locals 9

    iget-object v0, p0, LwJ0;->b:LHW;

    iput-object p5, p0, LwJ0;->b:LHW;

    iget-object v1, p4, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    iget-object v2, p0, LwJ0;->a:Lvu;

    iget-object v3, v2, Lvu;->b:LHS;

    iget-object v4, v3, LHS;->c:Ljava/lang/Object;

    check-cast v4, Lvu;

    iget-object v4, v4, Lvu;->a:Luu;

    iget-object v5, v4, Luu;->a:LcR;

    iget-object v4, v4, Luu;->b:LbJ0;

    invoke-virtual {v3}, LHS;->B()Ltu;

    move-result-object v3

    iget-object v2, v2, Lvu;->b:LHS;

    invoke-virtual {v2}, LHS;->G()J

    move-result-wide v6

    iget-object v8, v2, LHS;->b:Ljava/lang/Object;

    check-cast v8, Lri0;

    invoke-virtual {v2, p4}, LHS;->T(LcR;)V

    invoke-virtual {v2, v1}, LHS;->U(LbJ0;)V

    invoke-virtual {v2, p1}, LHS;->S(Ltu;)V

    invoke-virtual {v2, p2, p3}, LHS;->V(J)V

    iput-object p6, v2, LHS;->b:Ljava/lang/Object;

    invoke-interface {p1}, Ltu;->n()V

    :try_start_0
    invoke-interface {p5, p0}, LHW;->draw(LKE;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {p1}, Ltu;->h()V

    invoke-virtual {v2, v5}, LHS;->T(LcR;)V

    invoke-virtual {v2, v4}, LHS;->U(LbJ0;)V

    invoke-virtual {v2, v3}, LHS;->S(Ltu;)V

    invoke-virtual {v2, v6, v7}, LHS;->V(J)V

    iput-object v8, v2, LHS;->b:Ljava/lang/Object;

    iput-object v0, p0, LwJ0;->b:LHW;

    return-void

    :catchall_0
    move-exception p2

    invoke-interface {p1}, Ltu;->h()V

    invoke-virtual {v2, v5}, LHS;->T(LcR;)V

    invoke-virtual {v2, v4}, LHS;->U(LbJ0;)V

    invoke-virtual {v2, v3}, LHS;->S(Ltu;)V

    invoke-virtual {v2, v6, v7}, LHS;->V(J)V

    iput-object v8, v2, LHS;->b:Ljava/lang/Object;

    throw p2
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-virtual {v0}, Lvu;->d0()F

    move-result v0

    return v0
.end method

.method public final e0(JJJJ)V
    .locals 9

    iget-object v0, p0, LwJ0;->a:Lvu;

    move-wide v1, p1

    move-wide v3, p3

    move-wide v5, p5

    move-wide/from16 v7, p7

    invoke-virtual/range {v0 .. v8}, Lvu;->e0(JJJJ)V

    return-void
.end method

.method public final f(LRq;JJFLJW;)V
    .locals 10

    iget-object v0, p0, LwJ0;->a:Lvu;

    iget-object v1, v0, Lvu;->a:Luu;

    iget-object v7, v1, Luu;->c:Ltu;

    const/16 v1, 0x20

    shr-long v2, p2, v1

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    const-wide v3, 0xffffffffL

    and-long/2addr p2, v3

    long-to-int p2, p2

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    shr-long v5, p4, v1

    long-to-int v1, v5

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    add-float v9, v1, v2

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    and-long v1, p4, v3

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    add-float/2addr p2, v1

    const/4 v6, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x3

    move-object v1, p1

    move/from16 v3, p6

    move-object/from16 v2, p7

    invoke-virtual/range {v0 .. v6}, Lvu;->c(LRq;LJW;FLDz;II)Lfl1;

    move-result-object p1

    move-object/from16 p6, p1

    move p5, p2

    move-object p1, v7

    move p2, v8

    move p4, v9

    invoke-interface/range {p1 .. p6}, Ltu;->t(FFFFLfl1;)V

    return-void
.end method

.method public final f0(F)F
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-virtual {v0}, Lvu;->getDensity()F

    move-result v0

    mul-float/2addr v0, p1

    return v0
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-virtual {v0}, Lvu;->getDensity()F

    move-result v0

    return v0
.end method

.method public final getLayoutDirection()LbJ0;
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    iget-object v0, v0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->b:LbJ0;

    return-object v0
.end method

.method public final h(F)J
    .locals 2

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-interface {v0, p1}, LcR;->h(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final h0()LHS;
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    iget-object v0, v0, Lvu;->b:LHS;

    return-object v0
.end method

.method public final i(J)J
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-interface {v0, p1, p2}, LcR;->i(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final j(LRq;JJJFLJW;)V
    .locals 14

    iget-object v0, p0, LwJ0;->a:Lvu;

    iget-object v1, v0, Lvu;->a:Luu;

    iget-object v7, v1, Luu;->c:Ltu;

    const/16 v1, 0x20

    shr-long v2, p2, v1

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    const-wide v3, 0xffffffffL

    and-long v5, p2, v3

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    shr-long v10, p4, v1

    long-to-int v6, v10

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    add-float v10, v6, v2

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    and-long v5, p4, v3

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    add-float v11, v5, v2

    shr-long v1, p6, v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v12

    and-long v1, p6, v3

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v13

    const/4 v6, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x3

    move-object v1, p1

    move/from16 v3, p8

    move-object/from16 v2, p9

    invoke-virtual/range {v0 .. v6}, Lvu;->c(LRq;LJW;FLDz;II)Lfl1;

    move-result-object p1

    move-object/from16 p8, p1

    move-object p1, v7

    move/from16 p2, v8

    move/from16 p3, v9

    move/from16 p4, v10

    move/from16 p5, v11

    move/from16 p6, v12

    move/from16 p7, v13

    invoke-interface/range {p1 .. p8}, Ltu;->l(FFFFFFLfl1;)V

    return-void
.end method

.method public final k0()J
    .locals 2

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-interface {v0}, LIW;->k0()J

    move-result-wide v0

    return-wide v0
.end method

.method public final m0(J)J
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-interface {v0, p1, p2}, LcR;->m0(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final n(J)F
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-interface {v0, p1, p2}, LcR;->n(J)F

    move-result p1

    return p1
.end method

.method public final p(JJJFI)V
    .locals 9

    iget-object v0, p0, LwJ0;->a:Lvu;

    move-wide v1, p1

    move-wide v3, p3

    move-wide v5, p5

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-virtual/range {v0 .. v8}, Lvu;->p(JJJFI)V

    return-void
.end method

.method public final p0(JJJFI)V
    .locals 9

    iget-object v0, p0, LwJ0;->a:Lvu;

    move-wide v1, p1

    move-wide v3, p3

    move-wide v5, p5

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-virtual/range {v0 .. v8}, Lvu;->p0(JJJFI)V

    return-void
.end method

.method public final r(Lkm1;JLJW;)V
    .locals 1

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-virtual {v0, p1, p2, p3, p4}, Lvu;->r(Lkm1;JLJW;)V

    return-void
.end method

.method public final s(JFFZJJLJW;)V
    .locals 11

    iget-object v0, p0, LwJ0;->a:Lvu;

    move-wide v1, p1

    move v3, p3

    move v4, p4

    move/from16 v5, p5

    move-wide/from16 v6, p6

    move-wide/from16 v8, p8

    move-object/from16 v10, p10

    invoke-virtual/range {v0 .. v10}, Lvu;->s(JFFZJJLJW;)V

    return-void
.end method

.method public final u(F)J
    .locals 2

    iget-object v0, p0, LwJ0;->a:Lvu;

    invoke-interface {v0, p1}, LcR;->u(F)J

    move-result-wide v0

    return-wide v0
.end method
