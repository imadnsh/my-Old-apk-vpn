.class public final LcO1;
.super LnW;
.source "SourceFile"

# interfaces
.implements LTF0;
.implements LOP1;


# instance fields
.field public final A:LOp;

.field public final B:Ljb0;

.field public final C:LQE;

.field public D:Lca;

.field public E:LbO1;

.field public F:LcT;

.field public u:Ls9;

.field public v:La90;

.field public final w:Lv71;

.field public final x:LMN1;

.field public final y:LmO;

.field public final z:LlO1;


# direct methods
.method public constructor <init>(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZ)V
    .locals 10

    move/from16 v9, p7

    sget-object v0, LRN1;->a:LNL1;

    invoke-direct {p0, v0, v9, p4, p5}, LnW;-><init>(Lkotlin/jvm/functions/Function1;ZLs31;LFg1;)V

    iput-object p1, p0, LcO1;->u:Ls9;

    iput-object p3, p0, LcO1;->v:La90;

    new-instance v6, Lv71;

    invoke-direct {v6}, Lv71;-><init>()V

    iput-object v6, p0, LcO1;->w:Lv71;

    new-instance v0, LMN1;

    invoke-direct {v0}, Lg11;-><init>()V

    iput-boolean v9, v0, LMN1;->a:Z

    invoke-virtual {p0, v0}, LLQ;->r0(LJQ;)V

    iput-object v0, p0, LcO1;->x:LMN1;

    new-instance v0, LmO;

    sget-object v1, LRN1;->d:LYk1;

    new-instance v3, LCY1;

    invoke-direct {v3, v1}, LCY1;-><init>(LcR;)V

    new-instance v1, LkM;

    invoke-direct {v1, v3}, LkM;-><init>(Lr90;)V

    invoke-direct {v0, v1}, LmO;-><init>(LkM;)V

    iput-object v0, p0, LcO1;->y:LmO;

    iget-object v2, p0, LcO1;->u:Ls9;

    iget-object v1, p0, LcO1;->v:La90;

    if-nez v1, :cond_0

    move-object v3, v0

    goto :goto_0

    :cond_0
    move-object v3, v1

    :goto_0
    new-instance v0, LlO1;

    new-instance v8, LTN1;

    const/4 v1, 0x0

    invoke-direct {v8, p0, v1}, LTN1;-><init>(LcO1;I)V

    move-object v7, p0

    move-object v4, p5

    move-object/from16 v1, p6

    move/from16 v5, p8

    invoke-direct/range {v0 .. v8}, LlO1;-><init>(LdO1;Ls9;La90;LFg1;ZLv71;LcO1;LTN1;)V

    move-object v3, v0

    move-object v0, v6

    iput-object v3, p0, LcO1;->z:LlO1;

    new-instance v8, LOp;

    const/16 v1, 0x8

    invoke-direct {v8, v3, v9, v1}, LOp;-><init>(Ljava/lang/Object;ZI)V

    iput-object v8, p0, LcO1;->A:LOp;

    new-instance v1, Ljb0;

    const/16 v2, 0xa

    const/4 v4, 0x2

    const/4 v5, 0x0

    invoke-direct {v1, v4, v2, v5}, Ljb0;-><init>(IILkotlin/jvm/functions/Function2;)V

    invoke-virtual {p0, v1}, LLQ;->r0(LJQ;)V

    iput-object v1, p0, LcO1;->B:Ljb0;

    new-instance v1, LQE;

    new-instance v6, LTN1;

    const/4 v2, 0x1

    invoke-direct {v6, p0, v2}, LTN1;-><init>(LcO1;I)V

    move-object v5, p2

    move-object v2, p5

    move/from16 v4, p8

    invoke-direct/range {v1 .. v6}, LQE;-><init>(LFg1;LlO1;ZLJq;LTN1;)V

    invoke-virtual {p0, v1}, LLQ;->r0(LJQ;)V

    iput-object v1, p0, LcO1;->C:LQE;

    new-instance v2, Lz71;

    invoke-direct {v2, v8, v0}, Lz71;-><init>(Ls71;Lv71;)V

    invoke-virtual {p0, v2}, LLQ;->r0(LJQ;)V

    new-instance v0, LGq;

    invoke-direct {v0}, Lg11;-><init>()V

    iput-object v1, v0, LGq;->a:LQE;

    invoke-virtual {p0, v0}, LLQ;->r0(LJQ;)V

    return-void
.end method


# virtual methods
.method public final D0(J)V
    .locals 0

    return-void
.end method

.method public final E0(LXV;)V
    .locals 3

    iget-object v0, p0, LcO1;->w:Lv71;

    invoke-virtual {v0}, Lv71;->c()LSG;

    move-result-object v0

    new-instance v1, LWN1;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, v2}, LWN1;-><init>(LXV;LcO1;LyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final J(LYP1;)V
    .locals 4

    iget-boolean v0, p0, LnW;->e:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, LcO1;->D:Lca;

    if-eqz v0, :cond_0

    iget-object v0, p0, LcO1;->E:LbO1;

    if-nez v0, :cond_1

    :cond_0
    new-instance v0, Lca;

    const/16 v2, 0xb

    invoke-direct {v0, p0, v2}, Lca;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LcO1;->D:Lca;

    new-instance v0, LbO1;

    invoke-direct {v0, p0, v1}, LbO1;-><init>(LcO1;LyF;)V

    iput-object v0, p0, LcO1;->E:LbO1;

    :cond_1
    iget-object v0, p0, LcO1;->D:Lca;

    if-eqz v0, :cond_2

    sget-object v2, LWP1;->a:[LqF0;

    sget-object v2, LJP1;->d:LXP1;

    new-instance v3, Lz2;

    invoke-direct {v3, v1, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v2, v3}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_2
    iget-object v0, p0, LcO1;->E:LbO1;

    if-eqz v0, :cond_3

    sget-object v1, LWP1;->a:[LqF0;

    sget-object v1, LJP1;->e:LXP1;

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_3
    return-void
.end method

.method public final J0()Z
    .locals 5

    iget-object v0, p0, LcO1;->z:LlO1;

    iget-object v1, v0, LlO1;->a:LdO1;

    invoke-interface {v1}, LdO1;->a()Z

    move-result v1

    if-nez v1, :cond_8

    iget-object v0, v0, LlO1;->b:Ls9;

    if-eqz v0, :cond_7

    iget-object v0, v0, Ls9;->c:LTY;

    iget-object v1, v0, LTY;->d:Landroid/widget/EdgeEffect;

    const/16 v2, 0x1f

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v4, v2, :cond_0

    invoke-static {v1}, Lwe;->c(Landroid/widget/EdgeEffect;)F

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v3

    :goto_0
    cmpg-float v1, v1, v3

    if-nez v1, :cond_8

    :cond_1
    iget-object v1, v0, LTY;->e:Landroid/widget/EdgeEffect;

    if-eqz v1, :cond_3

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v4, v2, :cond_2

    invoke-static {v1}, Lwe;->c(Landroid/widget/EdgeEffect;)F

    move-result v1

    goto :goto_1

    :cond_2
    move v1, v3

    :goto_1
    cmpg-float v1, v1, v3

    if-nez v1, :cond_8

    :cond_3
    iget-object v1, v0, LTY;->f:Landroid/widget/EdgeEffect;

    if-eqz v1, :cond_5

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v4, v2, :cond_4

    invoke-static {v1}, Lwe;->c(Landroid/widget/EdgeEffect;)F

    move-result v1

    goto :goto_2

    :cond_4
    move v1, v3

    :goto_2
    cmpg-float v1, v1, v3

    if-nez v1, :cond_8

    :cond_5
    iget-object v0, v0, LTY;->g:Landroid/widget/EdgeEffect;

    if-eqz v0, :cond_7

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v1, v2, :cond_6

    invoke-static {v0}, Lwe;->c(Landroid/widget/EdgeEffect;)F

    move-result v0

    goto :goto_3

    :cond_6
    move v0, v3

    :goto_3
    cmpg-float v0, v0, v3

    if-nez v0, :cond_8

    :cond_7
    const/4 v0, 0x0

    return v0

    :cond_8
    const/4 v0, 0x1

    return v0
.end method

.method public final L(Landroid/view/KeyEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final M0(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZ)V
    .locals 11

    move-object/from16 v1, p5

    move-object/from16 v2, p6

    move/from16 v3, p7

    move/from16 v4, p8

    iget-boolean v5, p0, LnW;->e:Z

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eq v5, v3, :cond_0

    iget-object v5, p0, LcO1;->A:LOp;

    iput-boolean v3, v5, LOp;->b:Z

    iget-object v5, p0, LcO1;->x:LMN1;

    iput-boolean v3, v5, LMN1;->a:Z

    move v8, v6

    goto :goto_0

    :cond_0
    move v8, v7

    :goto_0
    if-nez p3, :cond_1

    iget-object v5, p0, LcO1;->y:LmO;

    goto :goto_1

    :cond_1
    move-object v5, p3

    :goto_1
    iget-object v9, p0, LcO1;->z:LlO1;

    iget-object v10, v9, LlO1;->a:LdO1;

    invoke-static {v10, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2

    iput-object v2, v9, LlO1;->a:LdO1;

    move v7, v6

    :cond_2
    iput-object p1, v9, LlO1;->b:Ls9;

    iget-object v2, v9, LlO1;->d:LFg1;

    if-eq v2, v1, :cond_3

    iput-object v1, v9, LlO1;->d:LFg1;

    move v7, v6

    :cond_3
    iget-boolean v2, v9, LlO1;->e:Z

    if-eq v2, v4, :cond_4

    iput-boolean v4, v9, LlO1;->e:Z

    goto :goto_2

    :cond_4
    move v6, v7

    :goto_2
    iput-object v5, v9, LlO1;->c:La90;

    iget-object v2, p0, LcO1;->w:Lv71;

    iput-object v2, v9, LlO1;->f:Lv71;

    iget-object v2, p0, LcO1;->C:LQE;

    iput-object v1, v2, LQE;->a:LFg1;

    iput-boolean v4, v2, LQE;->c:Z

    iput-object p2, v2, LQE;->d:LJq;

    iput-object p1, p0, LcO1;->u:Ls9;

    iput-object p3, p0, LcO1;->v:La90;

    sget-object v1, LRN1;->a:LNL1;

    iget-object p1, v9, LlO1;->d:LFg1;

    sget-object p2, LFg1;->a:LFg1;

    if-ne p1, p2, :cond_5

    :goto_3
    move-object v0, p0

    move-object v4, p2

    move v2, v3

    move v5, v6

    move-object v3, p4

    goto :goto_4

    :cond_5
    sget-object p2, LFg1;->b:LFg1;

    goto :goto_3

    :goto_4
    invoke-virtual/range {v0 .. v5}, LnW;->L0(Lkotlin/jvm/functions/Function1;ZLs31;LFg1;Z)V

    if-eqz v8, :cond_6

    const/4 p1, 0x0

    iput-object p1, p0, LcO1;->D:Lca;

    iput-object p1, p0, LcO1;->E:LbO1;

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_6
    return-void
.end method

.method public final T(Landroid/view/KeyEvent;)Z
    .locals 11

    iget-boolean v0, p0, LnW;->e:Z

    if-eqz v0, :cond_4

    invoke-static {p1}, LQF0;->D(Landroid/view/KeyEvent;)J

    move-result-wide v0

    sget-wide v2, LLF0;->D:J

    invoke-static {v0, v1, v2, v3}, LLF0;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    invoke-static {v0}, LK8;->i(I)J

    move-result-wide v0

    sget-wide v2, LLF0;->C:J

    invoke-static {v0, v1, v2, v3}, LLF0;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_0
    invoke-static {p1}, LQF0;->F(Landroid/view/KeyEvent;)I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_4

    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, LcO1;->z:LlO1;

    iget-object v0, v0, LlO1;->d:LFg1;

    sget-object v1, LFg1;->a:LFg1;

    const/4 v2, 0x0

    iget-object v3, p0, LcO1;->C:LQE;

    const/16 v4, 0x20

    const-wide v5, 0xffffffffL

    if-ne v0, v1, :cond_2

    iget-wide v0, v3, LQE;->h:J

    and-long/2addr v0, v5

    long-to-int v0, v0

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p1

    invoke-static {p1}, LK8;->i(I)J

    move-result-wide v7

    sget-wide v9, LLF0;->C:J

    invoke-static {v7, v8, v9, v10}, LLF0;->a(JJ)Z

    move-result p1

    if-eqz p1, :cond_1

    int-to-float p1, v0

    goto :goto_0

    :cond_1
    int-to-float p1, v0

    neg-float p1, p1

    :goto_0
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v0, v0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    :goto_1
    int-to-long v2, p1

    shl-long/2addr v0, v4

    and-long/2addr v2, v5

    or-long/2addr v0, v2

    goto :goto_3

    :cond_2
    iget-wide v0, v3, LQE;->h:J

    shr-long/2addr v0, v4

    long-to-int v0, v0

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p1

    invoke-static {p1}, LK8;->i(I)J

    move-result-wide v7

    sget-wide v9, LLF0;->C:J

    invoke-static {v7, v8, v9, v10}, LLF0;->a(JJ)Z

    move-result p1

    if-eqz p1, :cond_3

    int-to-float p1, v0

    goto :goto_2

    :cond_3
    int-to-float p1, v0

    neg-float p1, p1

    :goto_2
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v0, p1

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    goto :goto_1

    :goto_3
    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object p1

    new-instance v2, LYN1;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v0, v1, v3}, LYN1;-><init>(LcO1;JLyF;)V

    const/4 v0, 0x3

    invoke-static {p1, v3, v3, v2, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    const/4 p1, 0x1

    return p1

    :cond_4
    const/4 p1, 0x0

    return p1
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final m(LLp1;LNp1;J)V
    .locals 15

    move-object/from16 v8, p1

    move-object/from16 v9, p2

    iget-object v0, v8, LLp1;->a:Ljava/lang/Object;

    iget-object v10, v8, LLp1;->a:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v11, 0x0

    move v3, v11

    :goto_0
    if-ge v3, v1, :cond_1

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUp1;

    iget-object v5, p0, LnW;->d:Lkotlin/jvm/functions/Function1;

    iget v4, v4, LUp1;->i:I

    new-instance v6, Ldq1;

    invoke-direct {v6, v4}, Ldq1;-><init>(I)V

    invoke-interface {v5, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-super/range {p0 .. p4}, LnW;->m(LLp1;LNp1;J)V

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    iget-boolean v0, p0, LnW;->e:Z

    if-eqz v0, :cond_7

    sget-object v0, LNp1;->a:LNp1;

    const/4 v12, 0x6

    if-ne v9, v0, :cond_3

    iget v0, v8, LLp1;->f:I

    if-ne v0, v12, :cond_3

    iget-object v0, p0, LcO1;->F:LcT;

    if-nez v0, :cond_2

    new-instance v13, LcT;

    new-instance v14, LO5;

    invoke-static {p0}, LH02;->U(LJQ;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v0

    const/4 v1, 0x4

    invoke-direct {v14, v0, v1}, LO5;-><init>(Ljava/lang/Object;I)V

    new-instance v0, LvB;

    const/4 v6, 0x4

    const/4 v7, 0x1

    const/4 v1, 0x2

    const-class v3, LcO1;

    const-string v4, "onWheelScrollStopped"

    const-string v5, "onWheelScrollStopped-TH1AsA0(J)V"

    move-object v2, p0

    invoke-direct/range {v0 .. v7}, LvB;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    iget-object v3, p0, LcO1;->z:LlO1;

    invoke-direct {v13, v3, v14, v0, v1}, LcT;-><init>(LlO1;LO5;LvB;LcR;)V

    iput-object v13, p0, LcO1;->F:LcT;

    :cond_2
    iget-object v0, p0, LcO1;->F:LcT;

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v1

    iget-object v3, v0, LcT;->g:Ljava/lang/Object;

    check-cast v3, LzZ1;

    if-nez v3, :cond_3

    new-instance v3, Lp21;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v4}, Lp21;-><init>(LcT;LyF;)V

    const/4 v5, 0x3

    invoke-static {v1, v4, v4, v3, v5}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v1

    iput-object v1, v0, LcT;->g:Ljava/lang/Object;

    :cond_3
    iget-object v0, p0, LcO1;->F:LcT;

    if-eqz v0, :cond_7

    iget v1, v8, LLp1;->f:I

    if-ne v1, v12, :cond_7

    move-object v1, v10

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    move v3, v11

    :goto_2
    if-ge v3, v1, :cond_5

    invoke-interface {v10, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUp1;

    invoke-virtual {v4}, LUp1;->b()Z

    move-result v4

    if-eqz v4, :cond_4

    goto :goto_5

    :cond_4
    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_5
    sget-object v1, LNp1;->a:LNp1;

    if-ne v9, v1, :cond_6

    iget-boolean v1, v0, LcT;->a:Z

    if-eqz v1, :cond_6

    invoke-virtual {v0, v8}, LcT;->d(LLp1;)Z

    move-object v1, v10

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    move v3, v11

    :goto_3
    if-ge v3, v1, :cond_6

    invoke-interface {v10, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUp1;

    invoke-virtual {v4}, LUp1;->a()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :cond_6
    sget-object v1, LNp1;->b:LNp1;

    if-ne v9, v1, :cond_7

    iget-boolean v1, v0, LcT;->a:Z

    if-nez v1, :cond_7

    invoke-virtual {v0, v8}, LcT;->d(LLp1;)Z

    move-result v0

    if-eqz v0, :cond_7

    move-object v0, v10

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    :goto_4
    if-ge v11, v0, :cond_7

    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUp1;

    invoke-virtual {v1}, LUp1;->a()V

    add-int/lit8 v11, v11, 0x1

    goto :goto_4

    :cond_7
    :goto_5
    return-void
.end method

.method public final onAttach()V
    .locals 3

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    iget-object v1, p0, LcO1;->y:LmO;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LCY1;

    invoke-direct {v2, v0}, LCY1;-><init>(LcR;)V

    new-instance v0, LkM;

    invoke-direct {v0, v2}, LkM;-><init>(Lr90;)V

    iput-object v0, v1, LmO;->a:LkM;

    :goto_0
    iget-object v0, p0, LcO1;->F:LcT;

    if-eqz v0, :cond_1

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    iput-object v1, v0, LcT;->e:Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public final onDensityChange()V
    .locals 3

    invoke-virtual {p0}, LnW;->V()V

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    iget-object v1, p0, LcO1;->y:LmO;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LCY1;

    invoke-direct {v2, v0}, LCY1;-><init>(LcR;)V

    new-instance v0, LkM;

    invoke-direct {v0, v2}, LkM;-><init>(Lr90;)V

    iput-object v0, v1, LmO;->a:LkM;

    :goto_0
    iget-object v0, p0, LcO1;->F:LcT;

    if-eqz v0, :cond_1

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    iput-object v1, v0, LcT;->e:Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public final y0(LlW;LmW;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LZ31;->b:LZ31;

    new-instance v1, LVN1;

    const/4 v2, 0x0

    iget-object v3, p0, LcO1;->z:LlO1;

    invoke-direct {v1, p1, v3, v2}, LVN1;-><init>(LlW;LlO1;LyF;)V

    invoke-virtual {v3, v0, v1, p2}, LlO1;->f(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
