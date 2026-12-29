.class public final LCw0;
.super Lk91;
.source "SourceFile"


# static fields
.field public static final T:Laa;


# instance fields
.field public final R:Lw52;

.field public S:LBw0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, LH02;->e()Laa;

    move-result-object v0

    sget-wide v1, Lzz;->d:J

    invoke-virtual {v0, v1, v2}, Laa;->g(J)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, Laa;->m(F)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Laa;->n(I)V

    sput-object v0, LCw0;->T:Laa;

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 2

    invoke-direct {p0, p1}, Lk91;-><init>(Landroidx/compose/ui/node/LayoutNode;)V

    new-instance v0, Lw52;

    invoke-direct {v0}, Lg11;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lg11;->setAggregateChildKindSet$ui(I)V

    iput-object v0, p0, LCw0;->R:Lw52;

    invoke-virtual {v0, p0}, Lg11;->updateCoordinator$ui(Lk91;)V

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz p1, :cond_0

    new-instance p1, LBw0;

    invoke-direct {p1, p0}, LaU0;-><init>(Lk91;)V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, LCw0;->S:LBw0;

    return-void
.end method


# virtual methods
.method public final E(I)I
    .locals 3

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->v()LbA2;

    move-result-object v0

    invoke-virtual {v0}, LbA2;->L()LnX0;

    move-result-object v1

    iget-object v0, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->n()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, LnX0;->minIntrinsicHeight(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final L(I)I
    .locals 3

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->v()LbA2;

    move-result-object v0

    invoke-virtual {v0}, LbA2;->L()LnX0;

    move-result-object v1

    iget-object v0, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->n()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, LnX0;->minIntrinsicWidth(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final N(I)I
    .locals 3

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->v()LbA2;

    move-result-object v0

    invoke-virtual {v0}, LbA2;->L()LnX0;

    move-result-object v1

    iget-object v0, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->n()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, LnX0;->maxIntrinsicWidth(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final P(J)Leo1;
    .locals 6

    invoke-virtual {p0, p1, p2}, Leo1;->s0(J)V

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v1

    iget-object v2, v1, LX31;->a:[Ljava/lang/Object;

    iget v1, v1, LX31;->c:I

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v4, v2, v3

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    iget-object v4, v4, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v4, v4, LyJ0;->p:LmX0;

    sget-object v5, LtJ0;->c:LtJ0;

    iput-object v5, v4, LmX0;->l:LtJ0;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget-object v1, v0, Landroidx/compose/ui/node/LayoutNode;->x:LnX0;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->n()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, p0, v0, p1, p2}, LnX0;->measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lk91;->n1(LoX0;)V

    invoke-virtual {p0}, Lk91;->e1()V

    return-object p0
.end method

.method public final P0()V
    .locals 1

    iget-object v0, p0, LCw0;->S:LBw0;

    if-nez v0, :cond_0

    new-instance v0, LBw0;

    invoke-direct {v0, p0}, LaU0;-><init>(Lk91;)V

    iput-object v0, p0, LCw0;->S:LBw0;

    :cond_0
    return-void
.end method

.method public final S0()LaU0;
    .locals 1

    iget-object v0, p0, LCw0;->S:LBw0;

    return-object v0
.end method

.method public final U0()Lg11;
    .locals 1

    iget-object v0, p0, LCw0;->R:Lw52;

    return-object v0
.end method

.method public final a1(Lg91;JLkk0;IZ)V
    .locals 17

    move-object/from16 v0, p0

    move-wide/from16 v3, p2

    move-object/from16 v5, p4

    iget-object v1, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    move-object/from16 v2, p1

    invoke-interface {v2, v1}, Lg91;->k(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v6

    const/4 v8, 0x1

    const/4 v9, 0x0

    if-eqz v6, :cond_1

    invoke-virtual {v0, v3, v4}, Lk91;->u1(J)Z

    move-result v6

    if-eqz v6, :cond_0

    move/from16 v6, p5

    move/from16 v7, p6

    move v10, v8

    goto :goto_0

    :cond_0
    move/from16 v6, p5

    if-ne v6, v8, :cond_2

    invoke-virtual {v0}, Lk91;->T0()J

    move-result-wide v10

    invoke-virtual {v0, v3, v4, v10, v11}, Lk91;->M0(JJ)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v7

    const v10, 0x7fffffff

    and-int/2addr v7, v10

    const/high16 v10, 0x7f800000    # Float.POSITIVE_INFINITY

    if-ge v7, v10, :cond_2

    move v10, v8

    move v7, v9

    goto :goto_0

    :cond_1
    move/from16 v6, p5

    :cond_2
    move/from16 v7, p6

    move v10, v9

    :goto_0
    if-eqz v10, :cond_f

    iget v10, v5, Lkk0;->c:I

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->A()LX31;

    move-result-object v1

    iget-object v11, v1, LX31;->a:[Ljava/lang/Object;

    iget v1, v1, LX31;->c:I

    sub-int/2addr v1, v8

    move v12, v1

    :goto_1
    if-ltz v12, :cond_e

    aget-object v1, v11, v12

    check-cast v1, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v13

    if-eqz v13, :cond_d

    move-object/from16 v16, v2

    move-object v2, v1

    move-object/from16 v1, v16

    invoke-interface/range {v1 .. v7}, Lg91;->g(Landroidx/compose/ui/node/LayoutNode;JLkk0;IZ)V

    invoke-virtual {v5}, Lkk0;->a()J

    move-result-wide v3

    invoke-static {v3, v4}, LeM;->K(J)F

    move-result v1

    const/4 v6, 0x0

    cmpg-float v1, v1, v6

    if-gez v1, :cond_d

    invoke-static {v3, v4}, LeM;->X(J)Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-static {v3, v4}, LeM;->W(J)Z

    move-result v1

    if-nez v1, :cond_d

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v2, 0x10

    invoke-static {v2}, Lm91;->h(I)Z

    move-result v3

    invoke-virtual {v1, v3}, Lk91;->W0(Z)Lg11;

    move-result-object v1

    if-nez v1, :cond_3

    goto/16 :goto_7

    :cond_3
    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v3

    invoke-virtual {v3}, Lg11;->isAttached()Z

    move-result v3

    if-nez v3, :cond_4

    const-string v3, "visitLocalDescendants called on an unattached node"

    invoke-static {v3}, Lsw0;->b(Ljava/lang/String;)V

    :cond_4
    invoke-interface {v1}, LJQ;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v3

    and-int/2addr v3, v2

    if-eqz v3, :cond_e

    :goto_2
    if-eqz v1, :cond_e

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/2addr v3, v2

    if-eqz v3, :cond_c

    const/4 v3, 0x0

    move-object v4, v1

    move-object v6, v3

    :goto_3
    if-eqz v4, :cond_c

    instance-of v13, v4, LXp1;

    if-eqz v13, :cond_5

    check-cast v4, LXp1;

    invoke-interface {v4}, LXp1;->l0()Z

    move-result v4

    if-eqz v4, :cond_b

    iget-object v1, v5, Lkk0;->a:LE31;

    iget v1, v1, LE31;->b:I

    sub-int/2addr v1, v8

    iput v1, v5, Lkk0;->c:I

    goto :goto_6

    :cond_5
    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v13

    and-int/2addr v13, v2

    if-eqz v13, :cond_b

    instance-of v13, v4, LLQ;

    if-eqz v13, :cond_b

    move-object v13, v4

    check-cast v13, LLQ;

    iget-object v13, v13, LLQ;->b:Lg11;

    move v14, v9

    :goto_4
    if-eqz v13, :cond_a

    invoke-virtual {v13}, Lg11;->getKindSet$ui()I

    move-result v15

    and-int/2addr v15, v2

    if-eqz v15, :cond_9

    add-int/lit8 v14, v14, 0x1

    if-ne v14, v8, :cond_6

    move-object v4, v13

    goto :goto_5

    :cond_6
    if-nez v6, :cond_7

    new-instance v6, LX31;

    new-array v15, v2, [Lg11;

    invoke-direct {v6, v15}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_7
    if-eqz v4, :cond_8

    invoke-virtual {v6, v4}, LX31;->b(Ljava/lang/Object;)V

    move-object v4, v3

    :cond_8
    invoke-virtual {v6, v13}, LX31;->b(Ljava/lang/Object;)V

    :cond_9
    :goto_5
    invoke-virtual {v13}, Lg11;->getChild$ui()Lg11;

    move-result-object v13

    goto :goto_4

    :cond_a
    if-ne v14, v8, :cond_b

    goto :goto_3

    :cond_b
    invoke-static {v6}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_3

    :cond_c
    invoke-virtual {v1}, Lg11;->getChild$ui()Lg11;

    move-result-object v1

    goto :goto_2

    :cond_d
    :goto_6
    add-int/lit8 v12, v12, -0x1

    move-object/from16 v2, p1

    move-wide/from16 v3, p2

    move/from16 v6, p5

    goto/16 :goto_1

    :cond_e
    :goto_7
    iput v10, v5, Lkk0;->c:I

    :cond_f
    return-void
.end method

.method public final c(I)I
    .locals 3

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->v()LbA2;

    move-result-object v0

    invoke-virtual {v0}, LbA2;->L()LnX0;

    move-result-object v1

    iget-object v0, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->n()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, LnX0;->maxIntrinsicHeight(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final j1(Ltu;Lri0;)V
    .locals 9

    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {v0}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v1

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->A()LX31;

    move-result-object v0

    iget-object v2, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_1

    aget-object v4, v2, v3

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-virtual {v4, p1, p2}, Landroidx/compose/ui/node/LayoutNode;->j(Ltu;Lri0;)V

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-interface {v1}, LJj1;->getShowLayoutBounds()Z

    move-result p2

    if-eqz p2, :cond_2

    iget-wide v0, p0, Leo1;->c:J

    const/16 p2, 0x20

    shr-long v2, v0, p2

    long-to-int p2, v2

    int-to-float p2, p2

    const/high16 v2, 0x3f000000    # 0.5f

    sub-float v6, p2, v2

    const-wide v3, 0xffffffffL

    and-long/2addr v0, v3

    long-to-int p2, v0

    int-to-float p2, p2

    sub-float v7, p2, v2

    const/high16 v4, 0x3f000000    # 0.5f

    const/high16 v5, 0x3f000000    # 0.5f

    sget-object v8, LCw0;->T:Laa;

    move-object v3, p1

    invoke-interface/range {v3 .. v8}, Ltu;->t(FFFFLfl1;)V

    :cond_2
    return-void
.end method

.method public final q0(JFLkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-virtual {p0, p1, p2, p3, p4}, Lk91;->k1(JFLkotlin/jvm/functions/Function1;)V

    iget-boolean p1, p0, LYT0;->j:Z

    if-eqz p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object p1, p1, LyJ0;->p:LmX0;

    invoke-virtual {p1}, LmX0;->y0()V

    return-void
.end method

.method public final u0(LXk0;)I
    .locals 5

    iget-object v0, p0, LCw0;->S:LBw0;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LBw0;->u0(LXk0;)I

    move-result p1

    return p1

    :cond_0
    iget-object v0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget-object v1, v0, LmX0;->w:LvJ0;

    iget-object v2, v0, LmX0;->f:LyJ0;

    iget-object v2, v2, LyJ0;->d:LrJ0;

    sget-object v3, LrJ0;->a:LrJ0;

    const/4 v4, 0x1

    if-ne v2, v3, :cond_1

    iput-boolean v4, v1, LvJ0;->d:Z

    iget-boolean v2, v1, LvJ0;->b:Z

    if-eqz v2, :cond_2

    iput-boolean v4, v0, LmX0;->u:Z

    iput-boolean v4, v0, LmX0;->v:Z

    goto :goto_0

    :cond_1
    iput-boolean v4, v1, LvJ0;->e:Z

    :cond_2
    :goto_0
    invoke-virtual {v0}, LmX0;->J()LCw0;

    move-result-object v2

    iget-boolean v3, v2, LYT0;->k:Z

    iput-boolean v4, v2, LYT0;->k:Z

    invoke-virtual {v0}, LmX0;->w()V

    iput-boolean v3, v2, LYT0;->k:Z

    iget-object v0, v1, LvJ0;->g:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :cond_3
    const/high16 p1, -0x80000000

    return p1
.end method
