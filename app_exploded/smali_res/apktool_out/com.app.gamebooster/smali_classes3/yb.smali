.class public abstract Lyb;
.super Landroid/view/ViewGroup;
.source "SourceFile"

# interfaces
.implements LG71;
.implements LHB;
.implements LKj1;
.implements LLd1;


# instance fields
.field public final a:Lv71;

.field public final b:Landroid/view/View;

.field public final c:LJj1;

.field public d:Lte0;

.field public e:Z

.field public f:Lte0;

.field public g:Lte0;

.field public h:Lh11;

.field public i:Lkotlin/jvm/functions/Function1;

.field public j:LcR;

.field public k:Lkotlin/jvm/functions/Function1;

.field public l:LXN0;

.field public m:LHL1;

.field public final n:[I

.field public o:J

.field public p:LQt2;

.field public q:Lkotlin/jvm/functions/Function1;

.field public final r:Lxb;

.field public final s:Lxb;

.field public t:Lkotlin/jvm/functions/Function1;

.field public final u:[I

.field public v:I

.field public w:I

.field public final x:Lti;

.field public y:Z

.field public final z:Landroidx/compose/ui/node/LayoutNode;


# direct methods
.method public constructor <init>(Landroid/content/Context;LdC;ILv71;Landroid/view/View;LJj1;)V
    .locals 4

    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    iput-object p4, p0, Lyb;->a:Lv71;

    iput-object p5, p0, Lyb;->b:Landroid/view/View;

    iput-object p6, p0, Lyb;->c:LJj1;

    sget-object p1, Lmu2;->a:Ljava/util/LinkedHashMap;

    const p1, 0x7f0a0067

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    invoke-virtual {p0, p5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance p2, Lrb;

    move-object p3, p0

    check-cast p3, LEn2;

    invoke-direct {p2, p3, p1}, Lrb;-><init>(Landroid/view/ViewGroup;I)V

    invoke-static {p0, p2}, Lxn2;->s(Landroid/view/View;Lnt2;)V

    invoke-static {p0, p0}, Lpn2;->m(Landroid/view/View;LLd1;)V

    sget-object p2, LQ4;->w:LQ4;

    iput-object p2, p0, Lyb;->d:Lte0;

    sget-object p2, LQ4;->v:LQ4;

    iput-object p2, p0, Lyb;->f:Lte0;

    sget-object p2, LQ4;->u:LQ4;

    iput-object p2, p0, Lyb;->g:Lte0;

    sget-object p2, Le11;->a:Le11;

    iput-object p2, p0, Lyb;->h:Lh11;

    invoke-static {}, LGa2;->b()LdR;

    move-result-object p5

    iput-object p5, p0, Lyb;->j:LcR;

    const/4 p5, 0x2

    new-array p6, p5, [I

    iput-object p6, p0, Lyb;->n:[I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lyb;->o:J

    new-instance p6, Lxb;

    const/4 v0, 0x1

    invoke-direct {p6, p3, v0}, Lxb;-><init>(LEn2;I)V

    iput-object p6, p0, Lyb;->r:Lxb;

    new-instance p6, Lxb;

    invoke-direct {p6, p3, p1}, Lxb;-><init>(LEn2;I)V

    iput-object p6, p0, Lyb;->s:Lxb;

    new-array p6, p5, [I

    iput-object p6, p0, Lyb;->u:[I

    const/high16 p6, -0x80000000

    iput p6, p0, Lyb;->v:I

    iput p6, p0, Lyb;->w:I

    new-instance p6, Lti;

    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    iput-object p6, p0, Lyb;->x:Lti;

    new-instance p6, Landroidx/compose/ui/node/LayoutNode;

    const/4 v1, 0x3

    invoke-direct {p6, v1}, Landroidx/compose/ui/node/LayoutNode;-><init>(I)V

    iput-object p3, p6, Landroidx/compose/ui/node/LayoutNode;->p:LEn2;

    sget-object v1, Lje0;->c:LY81;

    invoke-static {p2, v1, p4}, LU51;->z(Lh11;Ls71;Lv71;)Lh11;

    move-result-object p2

    sget-object p4, Li3;->v:Li3;

    invoke-static {p2, v0, p4}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p2

    new-instance p4, Lbq1;

    invoke-direct {p4}, Lbq1;-><init>()V

    new-instance v1, Ltb;

    invoke-direct {v1, p3, p5}, Ltb;-><init>(LEn2;I)V

    iput-object v1, p4, Lbq1;->a:Ltb;

    new-instance v1, LH;

    invoke-direct {v1}, LH;-><init>()V

    iget-object v2, p4, Lbq1;->b:LH;

    if-eqz v2, :cond_0

    const/4 v3, 0x0

    iput-object v3, v2, LH;->b:Ljava/lang/Object;

    :cond_0
    iput-object v1, p4, Lbq1;->b:LH;

    iput-object p4, v1, LH;->b:Ljava/lang/Object;

    invoke-virtual {p0, v1}, Lyb;->setOnRequestDisallowInterceptTouchEvent$ui(Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p2, p4}, Lh11;->then(Lh11;)Lh11;

    move-result-object p2

    new-instance p4, Lc3;

    invoke-direct {p4, p3, p6, p3, v0}, Lc3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {p2, p4}, Luh0;->r(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p2

    new-instance p4, Lsb;

    invoke-direct {p4, p3, p6, p5}, Lsb;-><init>(LEn2;Landroidx/compose/ui/node/LayoutNode;I)V

    invoke-static {p2, p4}, LR81;->N(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object p2

    new-instance p4, Ltq;

    new-instance p5, Ltb;

    invoke-direct {p5, p3, v0}, Ltb;-><init>(LEn2;I)V

    invoke-direct {p4, p5}, Ltq;-><init>(Ltb;)V

    invoke-interface {p2, p4}, Lh11;->then(Lh11;)Lh11;

    move-result-object p2

    iget-object p4, p0, Lyb;->h:Lh11;

    invoke-interface {p4, p2}, Lh11;->then(Lh11;)Lh11;

    move-result-object p4

    invoke-virtual {p6, p4}, Landroidx/compose/ui/node/LayoutNode;->g0(Lh11;)V

    new-instance p4, Le3;

    const/16 p5, 0x8

    invoke-direct {p4, p5, p6, p2}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput-object p4, p0, Lyb;->i:Lkotlin/jvm/functions/Function1;

    iget-object p2, p0, Lyb;->j:LcR;

    invoke-virtual {p6, p2}, Landroidx/compose/ui/node/LayoutNode;->c0(LcR;)V

    new-instance p2, Lt7;

    const/4 p4, 0x6

    invoke-direct {p2, p6, p4}, Lt7;-><init>(Ljava/lang/Object;I)V

    iput-object p2, p0, Lyb;->k:Lkotlin/jvm/functions/Function1;

    new-instance p2, Lsb;

    invoke-direct {p2, p3, p6, p1}, Lsb;-><init>(LEn2;Landroidx/compose/ui/node/LayoutNode;I)V

    iput-object p2, p6, Landroidx/compose/ui/node/LayoutNode;->N:Lsb;

    new-instance p2, Ltb;

    invoke-direct {p2, p3, p1}, Ltb;-><init>(LEn2;I)V

    iput-object p2, p6, Landroidx/compose/ui/node/LayoutNode;->O:Ltb;

    new-instance p1, Lub;

    invoke-direct {p1, p3, p6}, Lub;-><init>(LEn2;Landroidx/compose/ui/node/LayoutNode;)V

    invoke-virtual {p6, p1}, Landroidx/compose/ui/node/LayoutNode;->f0(LnX0;)V

    iput-object p6, p0, Lyb;->z:Landroidx/compose/ui/node/LayoutNode;

    return-void
.end method

.method private final getSnapshotObserver()LMj1;
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Expected AndroidViewHolder to be attached when observing reads."

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Lyb;->c:LJj1;

    invoke-interface {v0}, LJj1;->getSnapshotObserver()LMj1;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic k(LEn2;)LMj1;
    .locals 0

    invoke-direct {p0}, Lyb;->getSnapshotObserver()LMj1;

    move-result-object p0

    return-object p0
.end method

.method public static final l(LEn2;III)I
    .locals 1

    const/high16 p0, 0x40000000    # 2.0f

    if-gez p3, :cond_3

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, -0x2

    const v0, 0x7fffffff

    if-ne p3, p1, :cond_1

    if-eq p2, v0, :cond_1

    const/high16 p0, -0x80000000

    invoke-static {p2, p0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p0

    return p0

    :cond_1
    const/4 p1, -0x1

    if-ne p3, p1, :cond_2

    if-eq p2, v0, :cond_2

    invoke-static {p2, p0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p0

    return p0

    :cond_2
    const/4 p0, 0x0

    invoke-static {p0, p0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p0

    return p0

    :cond_3
    :goto_0
    invoke-static {p3, p1, p2}, Lfk0;->r(III)I

    move-result p1

    invoke-static {p1, p0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p0

    return p0
.end method

.method public static m(LSw0;IIII)LSw0;
    .locals 2

    iget v0, p0, LSw0;->a:I

    sub-int/2addr v0, p1

    const/4 p1, 0x0

    if-gez v0, :cond_0

    move v0, p1

    :cond_0
    iget v1, p0, LSw0;->b:I

    sub-int/2addr v1, p2

    if-gez v1, :cond_1

    move v1, p1

    :cond_1
    iget p2, p0, LSw0;->c:I

    sub-int/2addr p2, p3

    if-gez p2, :cond_2

    move p2, p1

    :cond_2
    iget p0, p0, LSw0;->d:I

    sub-int/2addr p0, p4

    if-gez p0, :cond_3

    goto :goto_0

    :cond_3
    move p1, p0

    :goto_0
    invoke-static {v0, v1, p2, p1}, LSw0;->c(IIII)LSw0;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final Q()Z
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    return v0
.end method

.method public final a()V
    .locals 1

    iget-object v0, p0, Lyb;->f:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    return-void
.end method

.method public final b(ILandroid/view/View;)V
    .locals 2

    const/4 p2, 0x1

    iget-object v0, p0, Lyb;->x:Lti;

    const/4 v1, 0x0

    if-ne p1, p2, :cond_0

    iput v1, v0, Lti;->b:I

    return-void

    :cond_0
    iput v1, v0, Lti;->a:I

    return-void
.end method

.method public final c(Landroid/view/View;Landroid/view/View;II)V
    .locals 0

    const/4 p1, 0x1

    iget-object p2, p0, Lyb;->x:Lti;

    if-ne p4, p1, :cond_0

    iput p3, p2, Lti;->b:I

    return-void

    :cond_0
    iput p3, p2, Lti;->a:I

    return-void
.end method

.method public final d(Landroid/view/View;II[II)V
    .locals 19

    move-object/from16 v0, p0

    iget-object v1, v0, Lyb;->b:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->isNestedScrollingEnabled()Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    move/from16 v1, p2

    int-to-float v1, v1

    const/4 v2, -0x1

    int-to-float v3, v2

    mul-float/2addr v1, v3

    move/from16 v4, p3

    int-to-float v4, v4

    mul-float/2addr v4, v3

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v5, v1

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v3, v1

    const/16 v1, 0x20

    shl-long/2addr v5, v1

    const-wide v7, 0xffffffffL

    and-long/2addr v3, v7

    or-long/2addr v3, v5

    const/4 v5, 0x1

    if-nez p5, :cond_1

    move v6, v5

    goto :goto_0

    :cond_1
    const/4 v6, 0x2

    :goto_0
    iget-object v9, v0, Lyb;->a:Lv71;

    iget-object v9, v9, Lv71;->a:Lz71;

    const/4 v10, 0x0

    const/4 v11, 0x0

    if-eqz v9, :cond_f

    invoke-virtual {v9}, Lg11;->isAttached()Z

    move-result v12

    if-eqz v12, :cond_f

    invoke-interface {v9}, LJQ;->getNode()Lg11;

    move-result-object v12

    invoke-virtual {v12}, Lg11;->isAttached()Z

    move-result v12

    if-nez v12, :cond_2

    const-string v12, "visitAncestors called on an unattached node"

    invoke-static {v12}, Lsw0;->b(Ljava/lang/String;)V

    :cond_2
    invoke-interface {v9}, LJQ;->getNode()Lg11;

    move-result-object v12

    invoke-virtual {v12}, Lg11;->getParent$ui()Lg11;

    move-result-object v12

    invoke-static {v9}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v13

    :goto_1
    if-eqz v13, :cond_e

    iget-object v14, v13, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v14, v14, LqN;->g:Ljava/lang/Object;

    check-cast v14, Lg11;

    invoke-virtual {v14}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v14

    const/high16 v15, 0x40000

    and-int/2addr v14, v15

    if-eqz v14, :cond_c

    :goto_2
    if-eqz v12, :cond_c

    invoke-virtual {v12}, Lg11;->getKindSet$ui()I

    move-result v14

    and-int/2addr v14, v15

    if-eqz v14, :cond_b

    move-object/from16 v16, v11

    move-object v14, v12

    :goto_3
    if-eqz v14, :cond_b

    move/from16 p1, v1

    instance-of v1, v14, Lze2;

    if-eqz v1, :cond_4

    check-cast v14, Lze2;

    iget-object v1, v9, Lz71;->d:Ljava/lang/String;

    move/from16 p2, v2

    invoke-interface {v14}, Lze2;->c()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const-class v1, Lz71;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    if-ne v1, v2, :cond_3

    move-object v11, v14

    :goto_4
    move-wide/from16 v17, v7

    goto/16 :goto_b

    :cond_3
    move-wide/from16 v17, v7

    goto :goto_9

    :cond_4
    move/from16 p2, v2

    invoke-virtual {v14}, Lg11;->getKindSet$ui()I

    move-result v1

    and-int/2addr v1, v15

    if-eqz v1, :cond_3

    instance-of v1, v14, LLQ;

    if-eqz v1, :cond_3

    move-object v1, v14

    check-cast v1, LLQ;

    iget-object v1, v1, LLQ;->b:Lg11;

    move v2, v10

    :goto_5
    if-eqz v1, :cond_9

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v17

    and-int v17, v17, v15

    if-eqz v17, :cond_5

    add-int/lit8 v2, v2, 0x1

    if-ne v2, v5, :cond_6

    move-object v14, v1

    :cond_5
    move-wide/from16 v17, v7

    goto :goto_7

    :cond_6
    move-wide/from16 v17, v7

    if-nez v16, :cond_7

    new-instance v7, LX31;

    const/16 v8, 0x10

    new-array v8, v8, [Lg11;

    invoke-direct {v7, v8}, LX31;-><init>([Ljava/lang/Object;)V

    goto :goto_6

    :cond_7
    move-object/from16 v7, v16

    :goto_6
    if-eqz v14, :cond_8

    invoke-virtual {v7, v14}, LX31;->b(Ljava/lang/Object;)V

    move-object v14, v11

    :cond_8
    invoke-virtual {v7, v1}, LX31;->b(Ljava/lang/Object;)V

    move-object/from16 v16, v7

    :goto_7
    invoke-virtual {v1}, Lg11;->getChild$ui()Lg11;

    move-result-object v1

    move-wide/from16 v7, v17

    goto :goto_5

    :cond_9
    move-wide/from16 v17, v7

    if-ne v2, v5, :cond_a

    :goto_8
    move/from16 v1, p1

    move/from16 v2, p2

    move-wide/from16 v7, v17

    goto :goto_3

    :cond_a
    :goto_9
    invoke-static/range {v16 .. v16}, LIK1;->M(LX31;)Lg11;

    move-result-object v14

    goto :goto_8

    :cond_b
    move/from16 p1, v1

    move/from16 p2, v2

    move-wide/from16 v17, v7

    invoke-virtual {v12}, Lg11;->getParent$ui()Lg11;

    move-result-object v12

    move/from16 v1, p1

    move/from16 v2, p2

    move-wide/from16 v7, v17

    goto/16 :goto_2

    :cond_c
    move/from16 p1, v1

    move/from16 p2, v2

    move-wide/from16 v17, v7

    invoke-virtual {v13}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v13

    if-eqz v13, :cond_d

    iget-object v1, v13, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v1, :cond_d

    iget-object v1, v1, LqN;->f:Ljava/lang/Object;

    check-cast v1, Lw52;

    move-object v12, v1

    goto :goto_a

    :cond_d
    move-object v12, v11

    :goto_a
    move/from16 v1, p1

    move/from16 v2, p2

    move-wide/from16 v7, v17

    goto/16 :goto_1

    :cond_e
    move/from16 p1, v1

    move/from16 p2, v2

    goto/16 :goto_4

    :goto_b
    check-cast v11, Lz71;

    goto :goto_c

    :cond_f
    move/from16 p1, v1

    move/from16 p2, v2

    move-wide/from16 v17, v7

    :goto_c
    if-eqz v11, :cond_10

    invoke-virtual {v11, v6, v3, v4}, Lz71;->v(IJ)J

    move-result-wide v1

    goto :goto_d

    :cond_10
    const-wide/16 v1, 0x0

    :goto_d
    shr-long v3, v1, p1

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    invoke-static {v3}, Lfk0;->l0(F)I

    move-result v3

    mul-int/lit8 v3, v3, -0x1

    aput v3, p4, v10

    and-long v1, v1, v17

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-static {v1}, Lfk0;->l0(F)I

    move-result v1

    mul-int/lit8 v1, v1, -0x1

    aput v1, p4, v5

    return-void
.end method

.method public final e()V
    .locals 2

    iget-object v0, p0, Lyb;->b:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    if-eq v1, p0, :cond_0

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void

    :cond_0
    iget-object v0, p0, Lyb;->f:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public final f()V
    .locals 1

    iget-object v0, p0, Lyb;->g:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public final g(Landroid/view/View;IIIII[I)V
    .locals 23

    move-object/from16 v0, p0

    iget-object v1, v0, Lyb;->b:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->isNestedScrollingEnabled()Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    move/from16 v1, p2

    int-to-float v1, v1

    const/4 v2, -0x1

    int-to-float v3, v2

    mul-float/2addr v1, v3

    move/from16 v4, p3

    int-to-float v4, v4

    mul-float/2addr v4, v3

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v5, v1

    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v7, v1

    const/16 v1, 0x20

    shl-long v4, v5, v1

    const-wide v9, 0xffffffffL

    and-long v6, v7, v9

    or-long/2addr v4, v6

    move/from16 v6, p4

    int-to-float v6, v6

    mul-float/2addr v6, v3

    move/from16 v7, p5

    int-to-float v7, v7

    mul-float/2addr v7, v3

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v11, v3

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v6, v3

    shl-long/2addr v11, v1

    and-long/2addr v6, v9

    or-long/2addr v6, v11

    const/4 v3, 0x1

    if-nez p6, :cond_1

    move v8, v3

    goto :goto_0

    :cond_1
    const/4 v8, 0x2

    :goto_0
    iget-object v11, v0, Lyb;->a:Lv71;

    iget-object v11, v11, Lv71;->a:Lz71;

    const/4 v13, 0x0

    if-eqz v11, :cond_f

    invoke-virtual {v11}, Lg11;->isAttached()Z

    move-result v14

    if-eqz v14, :cond_f

    invoke-interface {v11}, LJQ;->getNode()Lg11;

    move-result-object v14

    invoke-virtual {v14}, Lg11;->isAttached()Z

    move-result v14

    if-nez v14, :cond_2

    const-string v14, "visitAncestors called on an unattached node"

    invoke-static {v14}, Lsw0;->b(Ljava/lang/String;)V

    :cond_2
    invoke-interface {v11}, LJQ;->getNode()Lg11;

    move-result-object v14

    invoke-virtual {v14}, Lg11;->getParent$ui()Lg11;

    move-result-object v14

    invoke-static {v11}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v15

    :goto_1
    if-eqz v15, :cond_e

    move/from16 v16, v1

    iget-object v1, v15, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v1, LqN;->g:Ljava/lang/Object;

    check-cast v1, Lg11;

    invoke-virtual {v1}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v1

    const/high16 v17, 0x40000

    and-int v1, v1, v17

    if-eqz v1, :cond_c

    :goto_2
    if-eqz v14, :cond_c

    invoke-virtual {v14}, Lg11;->getKindSet$ui()I

    move-result v1

    and-int v1, v1, v17

    if-eqz v1, :cond_b

    move-object/from16 v18, v13

    move-object v1, v14

    :goto_3
    if-eqz v1, :cond_b

    move/from16 v19, v2

    instance-of v2, v1, Lze2;

    if-eqz v2, :cond_4

    check-cast v1, Lze2;

    iget-object v2, v11, Lz71;->d:Ljava/lang/String;

    move-wide/from16 v20, v9

    invoke-interface {v1}, Lze2;->c()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v2, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const-class v2, Lz71;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v9

    if-ne v2, v9, :cond_3

    move-object v13, v1

    :goto_4
    const/16 v22, 0x0

    goto/16 :goto_b

    :cond_3
    const/16 v22, 0x0

    goto :goto_9

    :cond_4
    move-wide/from16 v20, v9

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v2

    and-int v2, v2, v17

    if-eqz v2, :cond_3

    instance-of v2, v1, LLQ;

    if-eqz v2, :cond_3

    move-object v2, v1

    check-cast v2, LLQ;

    iget-object v2, v2, LLQ;->b:Lg11;

    const/4 v9, 0x0

    :goto_5
    if-eqz v2, :cond_9

    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int v10, v10, v17

    if-eqz v10, :cond_5

    add-int/lit8 v9, v9, 0x1

    if-ne v9, v3, :cond_6

    move-object v1, v2

    :cond_5
    const/16 v22, 0x0

    goto :goto_7

    :cond_6
    if-nez v18, :cond_7

    new-instance v10, LX31;

    const/16 v22, 0x0

    const/16 v12, 0x10

    new-array v12, v12, [Lg11;

    invoke-direct {v10, v12}, LX31;-><init>([Ljava/lang/Object;)V

    goto :goto_6

    :cond_7
    const/16 v22, 0x0

    move-object/from16 v10, v18

    :goto_6
    if-eqz v1, :cond_8

    invoke-virtual {v10, v1}, LX31;->b(Ljava/lang/Object;)V

    move-object v1, v13

    :cond_8
    invoke-virtual {v10, v2}, LX31;->b(Ljava/lang/Object;)V

    move-object/from16 v18, v10

    :goto_7
    invoke-virtual {v2}, Lg11;->getChild$ui()Lg11;

    move-result-object v2

    goto :goto_5

    :cond_9
    const/16 v22, 0x0

    if-ne v9, v3, :cond_a

    :goto_8
    move/from16 v2, v19

    move-wide/from16 v9, v20

    goto :goto_3

    :cond_a
    :goto_9
    invoke-static/range {v18 .. v18}, LIK1;->M(LX31;)Lg11;

    move-result-object v1

    goto :goto_8

    :cond_b
    move/from16 v19, v2

    move-wide/from16 v20, v9

    const/16 v22, 0x0

    invoke-virtual {v14}, Lg11;->getParent$ui()Lg11;

    move-result-object v14

    move/from16 v2, v19

    move-wide/from16 v9, v20

    goto/16 :goto_2

    :cond_c
    move/from16 v19, v2

    move-wide/from16 v20, v9

    const/16 v22, 0x0

    invoke-virtual {v15}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v15

    if-eqz v15, :cond_d

    iget-object v1, v15, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v1, :cond_d

    iget-object v1, v1, LqN;->f:Ljava/lang/Object;

    check-cast v1, Lw52;

    move-object v14, v1

    goto :goto_a

    :cond_d
    move-object v14, v13

    :goto_a
    move/from16 v1, v16

    move/from16 v2, v19

    move-wide/from16 v9, v20

    goto/16 :goto_1

    :cond_e
    move/from16 v16, v1

    move/from16 v19, v2

    move-wide/from16 v20, v9

    goto/16 :goto_4

    :goto_b
    check-cast v13, Lz71;

    goto :goto_c

    :cond_f
    move/from16 v16, v1

    move/from16 v19, v2

    move-wide/from16 v20, v9

    const/16 v22, 0x0

    :goto_c
    if-eqz v13, :cond_10

    move-wide/from16 p3, v4

    move-wide/from16 p5, v6

    move/from16 p2, v8

    move-object/from16 p1, v13

    invoke-virtual/range {p1 .. p6}, Lz71;->F(IJJ)J

    move-result-wide v1

    goto :goto_d

    :cond_10
    const-wide/16 v1, 0x0

    :goto_d
    shr-long v4, v1, v16

    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    invoke-static {v4}, Lfk0;->l0(F)I

    move-result v4

    mul-int/lit8 v4, v4, -0x1

    aput v4, p7, v22

    and-long v1, v1, v20

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-static {v1}, Lfk0;->l0(F)I

    move-result v1

    mul-int/lit8 v1, v1, -0x1

    aput v1, p7, v3

    return-void
.end method

.method public final gatherTransparentRegion(Landroid/graphics/Region;)Z
    .locals 9

    const/4 v0, 0x1

    if-nez p1, :cond_0

    return v0

    :cond_0
    iget-object v1, p0, Lyb;->u:[I

    invoke-virtual {p0, v1}, Landroid/view/View;->getLocationInWindow([I)V

    const/4 v2, 0x0

    aget v4, v1, v2

    aget v5, v1, v0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    add-int v6, v2, v4

    aget v1, v1, v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    add-int v7, v2, v1

    sget-object v8, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    move-object v3, p1

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Region;->op(IIIILandroid/graphics/Region$Op;)Z

    return v0
.end method

.method public getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getDensity()LcR;
    .locals 1

    iget-object v0, p0, Lyb;->j:LcR;

    return-object v0
.end method

.method public final getInteropView()Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lyb;->b:Landroid/view/View;

    return-object v0
.end method

.method public final getLayoutNode()Landroidx/compose/ui/node/LayoutNode;
    .locals 1

    iget-object v0, p0, Lyb;->z:Landroidx/compose/ui/node/LayoutNode;

    return-object v0
.end method

.method public getLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 2

    iget-object v0, p0, Lyb;->b:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x1

    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    :cond_0
    return-object v0
.end method

.method public final getLifecycleOwner()LXN0;
    .locals 1

    iget-object v0, p0, Lyb;->l:LXN0;

    return-object v0
.end method

.method public final getModifier()Lh11;
    .locals 1

    iget-object v0, p0, Lyb;->h:Lh11;

    return-object v0
.end method

.method public getNestedScrollAxes()I
    .locals 2

    iget-object v0, p0, Lyb;->x:Lti;

    iget v1, v0, Lti;->a:I

    iget v0, v0, Lti;->b:I

    or-int/2addr v0, v1

    return v0
.end method

.method public final getOnDensityChanged$ui()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lyb;->k:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final getOnModifierChanged$ui()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lyb;->i:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final getOnRequestDisallowInterceptTouchEvent$ui()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lyb;->t:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final getRelease()Lte0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lte0;"
        }
    .end annotation

    iget-object v0, p0, Lyb;->g:Lte0;

    return-object v0
.end method

.method public final getReset()Lte0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lte0;"
        }
    .end annotation

    iget-object v0, p0, Lyb;->f:Lte0;

    return-object v0
.end method

.method public final getSavedStateRegistryOwner()LHL1;
    .locals 1

    iget-object v0, p0, Lyb;->m:LHL1;

    return-object v0
.end method

.method public final getUpdate()Lte0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lte0;"
        }
    .end annotation

    iget-object v0, p0, Lyb;->d:Lte0;

    return-object v0
.end method

.method public final getView()Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lyb;->b:Landroid/view/View;

    return-object v0
.end method

.method public final h(Landroid/view/View;IIIII)V
    .locals 17

    move-object/from16 v0, p0

    iget-object v1, v0, Lyb;->b:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->isNestedScrollingEnabled()Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    move/from16 v1, p2

    int-to-float v1, v1

    const/4 v2, -0x1

    int-to-float v2, v2

    mul-float/2addr v1, v2

    move/from16 v3, p3

    int-to-float v3, v3

    mul-float/2addr v3, v2

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v4, v1

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v6, v1

    const/16 v1, 0x20

    shl-long v3, v4, v1

    const-wide v8, 0xffffffffL

    and-long v5, v6, v8

    or-long/2addr v3, v5

    move/from16 v5, p4

    int-to-float v5, v5

    mul-float/2addr v5, v2

    move/from16 v6, p5

    int-to-float v6, v6

    mul-float/2addr v6, v2

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v10, v2

    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v5, v2

    shl-long v1, v10, v1

    and-long/2addr v5, v8

    or-long/2addr v1, v5

    const/4 v5, 0x1

    if-nez p6, :cond_1

    move v6, v5

    goto :goto_0

    :cond_1
    const/4 v6, 0x2

    :goto_0
    iget-object v7, v0, Lyb;->a:Lv71;

    iget-object v7, v7, Lv71;->a:Lz71;

    if-eqz v7, :cond_e

    invoke-virtual {v7}, Lg11;->isAttached()Z

    move-result v9

    if-eqz v9, :cond_e

    invoke-interface {v7}, LJQ;->getNode()Lg11;

    move-result-object v9

    invoke-virtual {v9}, Lg11;->isAttached()Z

    move-result v9

    if-nez v9, :cond_2

    const-string v9, "visitAncestors called on an unattached node"

    invoke-static {v9}, Lsw0;->b(Ljava/lang/String;)V

    :cond_2
    invoke-interface {v7}, LJQ;->getNode()Lg11;

    move-result-object v9

    invoke-virtual {v9}, Lg11;->getParent$ui()Lg11;

    move-result-object v9

    invoke-static {v7}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v10

    :goto_1
    if-eqz v10, :cond_d

    iget-object v11, v10, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v11, v11, LqN;->g:Ljava/lang/Object;

    check-cast v11, Lg11;

    invoke-virtual {v11}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v11

    const/high16 v12, 0x40000

    and-int/2addr v11, v12

    if-eqz v11, :cond_b

    :goto_2
    if-eqz v9, :cond_b

    invoke-virtual {v9}, Lg11;->getKindSet$ui()I

    move-result v11

    and-int/2addr v11, v12

    if-eqz v11, :cond_a

    move-object v11, v9

    const/4 v13, 0x0

    :goto_3
    if-eqz v11, :cond_a

    instance-of v14, v11, Lze2;

    if-eqz v14, :cond_3

    check-cast v11, Lze2;

    iget-object v14, v7, Lz71;->d:Ljava/lang/String;

    invoke-interface {v11}, Lze2;->c()Ljava/lang/Object;

    move-result-object v15

    invoke-static {v14, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_9

    const-class v14, Lz71;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v15

    if-ne v14, v15, :cond_9

    move-object v8, v11

    goto :goto_6

    :cond_3
    invoke-virtual {v11}, Lg11;->getKindSet$ui()I

    move-result v14

    and-int/2addr v14, v12

    if-eqz v14, :cond_9

    instance-of v14, v11, LLQ;

    if-eqz v14, :cond_9

    move-object v14, v11

    check-cast v14, LLQ;

    iget-object v14, v14, LLQ;->b:Lg11;

    const/4 v15, 0x0

    :goto_4
    if-eqz v14, :cond_8

    invoke-virtual {v14}, Lg11;->getKindSet$ui()I

    move-result v16

    and-int v16, v16, v12

    if-eqz v16, :cond_7

    add-int/lit8 v15, v15, 0x1

    if-ne v15, v5, :cond_4

    move-object v11, v14

    goto :goto_5

    :cond_4
    if-nez v13, :cond_5

    new-instance v13, LX31;

    const/16 v8, 0x10

    new-array v8, v8, [Lg11;

    invoke-direct {v13, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_5
    if-eqz v11, :cond_6

    invoke-virtual {v13, v11}, LX31;->b(Ljava/lang/Object;)V

    const/4 v11, 0x0

    :cond_6
    invoke-virtual {v13, v14}, LX31;->b(Ljava/lang/Object;)V

    :cond_7
    :goto_5
    invoke-virtual {v14}, Lg11;->getChild$ui()Lg11;

    move-result-object v14

    goto :goto_4

    :cond_8
    if-ne v15, v5, :cond_9

    goto :goto_3

    :cond_9
    invoke-static {v13}, LIK1;->M(LX31;)Lg11;

    move-result-object v11

    goto :goto_3

    :cond_a
    invoke-virtual {v9}, Lg11;->getParent$ui()Lg11;

    move-result-object v9

    goto :goto_2

    :cond_b
    invoke-virtual {v10}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v10

    if-eqz v10, :cond_c

    iget-object v8, v10, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v8, :cond_c

    iget-object v8, v8, LqN;->f:Ljava/lang/Object;

    check-cast v8, Lw52;

    move-object v9, v8

    goto/16 :goto_1

    :cond_c
    const/4 v9, 0x0

    goto/16 :goto_1

    :cond_d
    const/4 v8, 0x0

    :goto_6
    check-cast v8, Lz71;

    goto :goto_7

    :cond_e
    const/4 v8, 0x0

    :goto_7
    if-eqz v8, :cond_f

    move-wide/from16 p5, v1

    move-wide/from16 p3, v3

    move/from16 p2, v6

    move-object/from16 p1, v8

    invoke-virtual/range {p1 .. p6}, Lz71;->F(IJJ)J

    :cond_f
    return-void
.end method

.method public final i(Landroid/view/View;Landroid/view/View;II)Z
    .locals 0

    and-int/lit8 p1, p3, 0x2

    const/4 p2, 0x1

    if-nez p1, :cond_1

    and-int/lit8 p1, p3, 0x1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    return p2
.end method

.method public final invalidateChildInParent([ILandroid/graphics/Rect;)Landroid/view/ViewParent;
    .locals 1

    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->invalidateChildInParent([ILandroid/graphics/Rect;)Landroid/view/ViewParent;

    iget-boolean p1, p0, Lyb;->y:Z

    if-eqz p1, :cond_0

    new-instance p1, Lj;

    const/4 p2, 0x4

    iget-object v0, p0, Lyb;->s:Lxb;

    invoke-direct {p1, v0, p2}, Lj;-><init>(Lte0;I)V

    iget-object p2, p0, Lyb;->b:Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lyb;->z:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->E()V

    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final isNestedScrollingEnabled()Z
    .locals 1

    iget-object v0, p0, Lyb;->b:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->isNestedScrollingEnabled()Z

    move-result v0

    return v0
.end method

.method public final j(Landroid/view/View;LQt2;)LQt2;
    .locals 0

    new-instance p1, LQt2;

    invoke-direct {p1, p2}, LQt2;-><init>(LQt2;)V

    iput-object p1, p0, Lyb;->p:LQt2;

    invoke-virtual {p0, p2}, Lyb;->n(LQt2;)LQt2;

    move-result-object p1

    return-object p1
.end method

.method public final n(LQt2;)LQt2;
    .locals 14

    iget-object v0, p1, LQt2;->a:LMt2;

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, LMt2;->g(I)LSw0;

    move-result-object v1

    sget-object v2, LSw0;->e:LSw0;

    invoke-virtual {v1, v2}, LSw0;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, -0x9

    invoke-virtual {v0, v1}, LMt2;->h(I)LSw0;

    move-result-object v1

    invoke-virtual {v1, v2}, LSw0;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, LMt2;->f()LKU;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    return-object p1

    :cond_1
    :goto_0
    iget-object v0, p0, Lyb;->z:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, v0, LqN;->d:Ljava/lang/Object;

    check-cast v0, LCw0;

    invoke-virtual {v0}, Lk91;->k()Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    const-wide/16 v1, 0x0

    invoke-interface {v0, v1, v2}, LYI0;->W(J)J

    move-result-wide v1

    invoke-static {v1, v2}, LFB1;->A0(J)J

    move-result-wide v1

    const/16 v3, 0x20

    shr-long v4, v1, v3

    long-to-int v4, v4

    const/4 v5, 0x0

    if-gez v4, :cond_3

    move v4, v5

    :cond_3
    const-wide v6, 0xffffffffL

    and-long/2addr v1, v6

    long-to-int v1, v1

    if-gez v1, :cond_4

    move v1, v5

    :cond_4
    invoke-static {v0}, Lth0;->v(LYI0;)LYI0;

    move-result-object v2

    invoke-interface {v2}, LYI0;->o()J

    move-result-wide v8

    shr-long v10, v8, v3

    long-to-int v2, v10

    and-long/2addr v8, v6

    long-to-int v8, v8

    iget-wide v9, v0, Leo1;->c:J

    shr-long v11, v9, v3

    long-to-int v11, v11

    and-long/2addr v9, v6

    long-to-int v9, v9

    int-to-float v10, v11

    int-to-float v9, v9

    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v10

    int-to-long v10, v10

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v9

    int-to-long v12, v9

    shl-long v9, v10, v3

    and-long v11, v12, v6

    or-long/2addr v9, v11

    invoke-virtual {v0, v9, v10}, Lk91;->W(J)J

    move-result-wide v9

    invoke-static {v9, v10}, LFB1;->A0(J)J

    move-result-wide v9

    shr-long v11, v9, v3

    long-to-int v0, v11

    sub-int/2addr v2, v0

    if-gez v2, :cond_5

    move v2, v5

    :cond_5
    and-long/2addr v6, v9

    long-to-int v0, v6

    sub-int/2addr v8, v0

    if-gez v8, :cond_6

    goto :goto_1

    :cond_6
    move v5, v8

    :goto_1
    if-nez v4, :cond_7

    if-nez v1, :cond_7

    if-nez v2, :cond_7

    if-nez v5, :cond_7

    :goto_2
    return-object p1

    :cond_7
    iget-object p1, p1, LQt2;->a:LMt2;

    invoke-virtual {p1, v4, v1, v2, v5}, LMt2;->n(IIII)LQt2;

    move-result-object p1

    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    iget-object v0, p0, Lyb;->r:Lxb;

    invoke-virtual {v0}, Lxb;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public final onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V
    .locals 1

    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V

    iget-boolean p1, p0, Lyb;->y:Z

    if-eqz p1, :cond_0

    new-instance p1, Lj;

    const/4 p2, 0x4

    iget-object v0, p0, Lyb;->s:Lxb;

    invoke-direct {p1, v0, p2}, Lj;-><init>(Lte0;I)V

    iget-object p2, p0, Lyb;->b:Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    iget-object p1, p0, Lyb;->z:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->E()V

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 22

    move-object/from16 v1, p0

    invoke-super {v1}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    invoke-direct {v1}, Lyb;->getSnapshotObserver()LMj1;

    move-result-object v0

    iget-object v0, v0, LMj1;->a:LnX1;

    iget-object v2, v0, LnX1;->g:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v0, v0, LnX1;->f:LX31;

    iget v3, v0, LX31;->c:I

    const/4 v5, 0x0

    const/4 v6, 0x0

    :goto_0
    if-ge v5, v3, :cond_8

    iget-object v7, v0, LX31;->a:[Ljava/lang/Object;

    aget-object v7, v7, v5

    check-cast v7, LmX1;

    iget-object v8, v7, LmX1;->f:LO31;

    invoke-virtual {v8, v1}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LA31;

    if-nez v8, :cond_1

    :cond_0
    move/from16 v16, v5

    goto :goto_4

    :cond_1
    iget-object v9, v8, LA31;->b:[Ljava/lang/Object;

    iget-object v10, v8, LA31;->c:[I

    iget-object v8, v8, LA31;->a:[J

    array-length v11, v8

    add-int/lit8 v11, v11, -0x2

    if-ltz v11, :cond_0

    const/4 v12, 0x0

    :goto_1
    aget-wide v13, v8, v12

    move/from16 v16, v5

    not-long v4, v13

    const/16 v17, 0x7

    shl-long v4, v4, v17

    and-long/2addr v4, v13

    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long v4, v4, v17

    cmp-long v4, v4, v17

    if-eqz v4, :cond_4

    sub-int v4, v12, v11

    not-int v4, v4

    ushr-int/lit8 v4, v4, 0x1f

    const/16 v5, 0x8

    rsub-int/lit8 v4, v4, 0x8

    const/4 v15, 0x0

    :goto_2
    if-ge v15, v4, :cond_3

    const-wide/16 v18, 0xff

    and-long v18, v13, v18

    const-wide/16 v20, 0x80

    cmp-long v18, v18, v20

    if-gez v18, :cond_2

    shl-int/lit8 v18, v12, 0x3

    add-int v18, v18, v15

    move/from16 v19, v5

    aget-object v5, v9, v18

    aget v18, v10, v18

    invoke-virtual {v7, v1, v5}, LmX1;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_3

    :cond_2
    move/from16 v19, v5

    :goto_3
    shr-long v13, v13, v19

    add-int/lit8 v15, v15, 0x1

    move/from16 v5, v19

    goto :goto_2

    :cond_3
    if-ne v4, v5, :cond_5

    :cond_4
    if-eq v12, v11, :cond_5

    add-int/lit8 v12, v12, 0x1

    move/from16 v5, v16

    goto :goto_1

    :cond_5
    :goto_4
    iget-object v4, v7, LmX1;->f:LO31;

    invoke-virtual {v4}, LO31;->j()Z

    move-result v4

    if-nez v4, :cond_6

    add-int/lit8 v6, v6, 0x1

    goto :goto_5

    :cond_6
    if-lez v6, :cond_7

    iget-object v4, v0, LX31;->a:[Ljava/lang/Object;

    sub-int v5, v16, v6

    aget-object v7, v4, v16

    aput-object v7, v4, v5

    goto :goto_5

    :catchall_0
    move-exception v0

    goto :goto_6

    :cond_7
    :goto_5
    add-int/lit8 v5, v16, 0x1

    goto/16 :goto_0

    :cond_8
    iget-object v4, v0, LX31;->a:[Ljava/lang/Object;

    sub-int v5, v3, v6

    const/4 v6, 0x0

    invoke-static {v5, v3, v6, v4}, Lli;->q0(IILjava/lang/Object;[Ljava/lang/Object;)V

    iput v5, v0, LX31;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    return-void

    :goto_6
    monitor-exit v2

    throw v0
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    sub-int/2addr p4, p2

    sub-int/2addr p5, p3

    iget-object p1, p0, Lyb;->b:Landroid/view/View;

    const/4 p2, 0x0

    invoke-virtual {p1, p2, p2, p4, p5}, Landroid/view/View;->layout(IIII)V

    return-void
.end method

.method public final onMeasure(II)V
    .locals 3

    iget-object v0, p0, Lyb;->b:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    if-eq v1, p0, :cond_0

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v1

    const/16 v2, 0x8

    if-ne v1, v2, :cond_1

    const/4 p1, 0x0

    invoke-virtual {p0, p1, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void

    :cond_1
    invoke-virtual {v0, p1, p2}, Landroid/view/View;->measure(II)V

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v0

    invoke-virtual {p0, v1, v0}, Landroid/view/View;->setMeasuredDimension(II)V

    iput p1, p0, Lyb;->v:I

    iput p2, p0, Lyb;->w:I

    return-void
.end method

.method public final onNestedFling(Landroid/view/View;FFZ)Z
    .locals 7

    iget-object p1, p0, Lyb;->b:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->isNestedScrollingEnabled()Z

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    const/high16 p1, -0x40800000    # -1.0f

    mul-float/2addr p2, p1

    mul-float/2addr p3, p1

    invoke-static {p2, p3}, LIK1;->J(FF)J

    move-result-wide v4

    iget-object p1, p0, Lyb;->a:Lv71;

    invoke-virtual {p1}, Lv71;->c()LSG;

    move-result-object p1

    new-instance v1, Lvb;

    const/4 v6, 0x0

    move-object v3, p0

    move v2, p4

    invoke-direct/range {v1 .. v6}, Lvb;-><init>(ZLyb;JLyF;)V

    const/4 p2, 0x3

    const/4 p3, 0x0

    invoke-static {p1, p3, p3, v1, p2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return v0
.end method

.method public final onNestedPreFling(Landroid/view/View;FF)Z
    .locals 3

    iget-object p1, p0, Lyb;->b:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->isNestedScrollingEnabled()Z

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    const/high16 p1, -0x40800000    # -1.0f

    mul-float/2addr p2, p1

    mul-float/2addr p3, p1

    invoke-static {p2, p3}, LIK1;->J(FF)J

    move-result-wide p1

    iget-object p3, p0, Lyb;->a:Lv71;

    invoke-virtual {p3}, Lv71;->c()LSG;

    move-result-object p3

    new-instance v1, Lwb;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, p2, v2}, Lwb;-><init>(Lyb;JLyF;)V

    const/4 p1, 0x3

    invoke-static {p3, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return v0
.end method

.method public final onWindowVisibilityChanged(I)V
    .locals 0

    invoke-super {p0, p1}, Landroid/view/View;->onWindowVisibilityChanged(I)V

    return-void
.end method

.method public final requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z
    .locals 0

    iget-object p1, p0, Lyb;->q:Lkotlin/jvm/functions/Function1;

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    invoke-static {p2}, Lbv2;->N(Landroid/graphics/Rect;)LiE1;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    const/4 p1, 0x1

    return p1
.end method

.method public final requestDisallowInterceptTouchEvent(Z)V
    .locals 2

    iget-object v0, p0, Lyb;->t:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    return-void
.end method

.method public final setDensity(LcR;)V
    .locals 1

    iget-object v0, p0, Lyb;->j:LcR;

    if-eq p1, v0, :cond_0

    iput-object p1, p0, Lyb;->j:LcR;

    iget-object v0, p0, Lyb;->k:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public final setLifecycleOwner(LXN0;)V
    .locals 1

    iget-object v0, p0, Lyb;->l:LXN0;

    if-eq p1, v0, :cond_0

    iput-object p1, p0, Lyb;->l:LXN0;

    invoke-static {p0, p1}, LYo2;->g(Landroid/view/View;LXN0;)V

    :cond_0
    return-void
.end method

.method public final setModifier(Lh11;)V
    .locals 1

    iget-object v0, p0, Lyb;->h:Lh11;

    if-eq p1, v0, :cond_0

    iput-object p1, p0, Lyb;->h:Lh11;

    iget-object v0, p0, Lyb;->i:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public final setOnDensityChanged$ui(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lyb;->k:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public final setOnModifierChanged$ui(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lyb;->i:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public final setOnRequestDisallowInterceptTouchEvent$ui(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lyb;->t:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public final setRelease(Lte0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lyb;->g:Lte0;

    return-void
.end method

.method public final setReset(Lte0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lyb;->f:Lte0;

    return-void
.end method

.method public final setSavedStateRegistryOwner(LHL1;)V
    .locals 1

    iget-object v0, p0, Lyb;->m:LHL1;

    if-eq p1, v0, :cond_0

    iput-object p1, p0, Lyb;->m:LHL1;

    invoke-static {p0, p1}, LZo2;->c(Landroid/view/View;LHL1;)V

    :cond_0
    return-void
.end method

.method public final setUpdate(Lte0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lyb;->d:Lte0;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lyb;->e:Z

    iget-object p1, p0, Lyb;->r:Lxb;

    invoke-virtual {p1}, Lxb;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public final shouldDelayChildPressedState()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
