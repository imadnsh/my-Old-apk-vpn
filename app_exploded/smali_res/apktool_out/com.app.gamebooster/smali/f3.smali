.class public final Lf3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Lf3;->i:I

    iput-object p2, p0, Lf3;->j:Ljava/lang/Object;

    iput-object p3, p0, Lf3;->k:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    iget v0, p0, Lf3;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, Lo0;

    iget-object v1, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v1, Lyn2;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    const-string v1, "applicationContext"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v1, LXq1;

    iget-object v1, v1, LXq1;->a:Ljava/lang/String;

    invoke-static {v0, v1}, LUv2;->a0(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    sget-object v1, Lk91;->M:LBI1;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v0, Lk91;

    iget-object v2, v0, Lk91;->D:LAS1;

    iget-object v3, v1, LBI1;->m:LAS1;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eq v2, v3, :cond_0

    move v2, v5

    goto :goto_0

    :cond_0
    move v2, v4

    :goto_0
    iget-boolean v6, v0, Lk91;->E:Z

    iget-boolean v7, v1, LBI1;->n:Z

    if-eq v6, v7, :cond_1

    move v4, v5

    :cond_1
    if-nez v2, :cond_2

    if-eqz v4, :cond_4

    :cond_2
    iput-object v3, v0, Lk91;->D:LAS1;

    iput-boolean v7, v0, Lk91;->E:Z

    iget-boolean v3, v0, Lk91;->F:Z

    if-eqz v3, :cond_4

    if-nez v4, :cond_3

    if-eqz v7, :cond_4

    if-eqz v2, :cond_4

    :cond_3
    iget-object v2, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_4
    iput-boolean v5, v0, Lk91;->F:Z

    iget-object v0, v1, LBI1;->m:LAS1;

    iget-wide v2, v1, LBI1;->p:J

    iget-object v4, v1, LBI1;->r:LbJ0;

    iget-object v5, v1, LBI1;->q:LcR;

    invoke-interface {v0, v2, v3, v4, v5}, LAS1;->createOutline-Pq9zytI(JLbJ0;LcR;)Lvh1;

    move-result-object v0

    iput-object v0, v1, LBI1;->t:Lvh1;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v1, LYE1;

    iget-object v2, v0, LqN;->g:Ljava/lang/Object;

    check-cast v2, Lg11;

    invoke-virtual {v2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    and-int/lit8 v2, v2, 0x8

    if-eqz v2, :cond_f

    iget-object v0, v0, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    :goto_1
    if-eqz v0, :cond_f

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v2

    and-int/lit8 v2, v2, 0x8

    if-eqz v2, :cond_e

    const/4 v2, 0x0

    move-object v3, v0

    move-object v4, v2

    :goto_2
    if-eqz v3, :cond_e

    instance-of v5, v3, LOP1;

    const/4 v6, 0x1

    if-eqz v5, :cond_7

    check-cast v3, LOP1;

    invoke-interface {v3}, LOP1;->t()Z

    move-result v5

    if-eqz v5, :cond_5

    new-instance v5, LKP1;

    invoke-direct {v5}, LKP1;-><init>()V

    iput-object v5, v1, LYE1;->a:Ljava/lang/Object;

    iput-boolean v6, v5, LKP1;->d:Z

    :cond_5
    invoke-interface {v3}, LOP1;->q0()Z

    move-result v5

    if-eqz v5, :cond_6

    iget-object v5, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v5, LKP1;

    iput-boolean v6, v5, LKP1;->c:Z

    :cond_6
    iget-object v5, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v5, LYP1;

    invoke-interface {v3, v5}, LOP1;->J(LYP1;)V

    goto :goto_5

    :cond_7
    invoke-virtual {v3}, Lg11;->getKindSet$ui()I

    move-result v5

    and-int/lit8 v5, v5, 0x8

    if-eqz v5, :cond_d

    instance-of v5, v3, LLQ;

    if-eqz v5, :cond_d

    move-object v5, v3

    check-cast v5, LLQ;

    iget-object v5, v5, LLQ;->b:Lg11;

    const/4 v7, 0x0

    :goto_3
    if-eqz v5, :cond_c

    invoke-virtual {v5}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/lit8 v8, v8, 0x8

    if-eqz v8, :cond_b

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v6, :cond_8

    move-object v3, v5

    goto :goto_4

    :cond_8
    if-nez v4, :cond_9

    new-instance v4, LX31;

    const/16 v8, 0x10

    new-array v8, v8, [Lg11;

    invoke-direct {v4, v8}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_9
    if-eqz v3, :cond_a

    invoke-virtual {v4, v3}, LX31;->b(Ljava/lang/Object;)V

    move-object v3, v2

    :cond_a
    invoke-virtual {v4, v5}, LX31;->b(Ljava/lang/Object;)V

    :cond_b
    :goto_4
    invoke-virtual {v5}, Lg11;->getChild$ui()Lg11;

    move-result-object v5

    goto :goto_3

    :cond_c
    if-ne v7, v6, :cond_d

    goto :goto_2

    :cond_d
    :goto_5
    invoke-static {v4}, LIK1;->M(LX31;)Lg11;

    move-result-object v3

    goto :goto_2

    :cond_e
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto/16 :goto_1

    :cond_f
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_3
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, LSG;

    new-instance v1, LSq0;

    iget-object v2, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v2, LKR1;

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, LSq0;-><init>(LKR1;LyF;)V

    const/4 v2, 0x3

    invoke-static {v0, v3, v3, v1, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_4
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, Lhk0;

    iget-object v1, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v1, Lg11;

    invoke-virtual {v0, v1}, Lhk0;->d(Lg11;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_5
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, LYE1;

    iget-object v1, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v1, Ljb0;

    invoke-virtual {v1}, Ljb0;->t0()LXa0;

    move-result-object v1

    iput-object v1, v0, LYE1;->a:Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_6
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, LYE1;

    iget-object v1, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v1, Lhb0;

    sget-object v2, LZn1;->a:LYC;

    invoke-static {v1, v2}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v0, LYE1;->a:Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_7
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, LVD;

    iget-object v0, v0, LVD;->a:LjE;

    iget-object v1, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v1, LTD;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v0, LjE;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, v0, LjE;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashSet;

    invoke-virtual {v3, v1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_10

    iget-object v1, v0, LjE;->e:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashSet;

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_10

    invoke-virtual {v0}, LjE;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_6

    :catchall_0
    move-exception v0

    goto :goto_7

    :cond_10
    :goto_6
    monitor-exit v2

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_7
    monitor-exit v2

    throw v0

    :pswitch_8
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, LIs;

    iget-object v0, v0, LIs;->c:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v1, LJs;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_9
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, Lte0;

    if-eqz v0, :cond_11

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LiE1;

    if-nez v0, :cond_14

    :cond_11
    iget-object v0, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v0, Lk91;

    invoke-virtual {v0}, Lk91;->k()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_12

    goto :goto_8

    :cond_12
    move-object v0, v2

    :goto_8
    if-eqz v0, :cond_13

    iget-wide v0, v0, Leo1;->c:J

    invoke-static {v0, v1}, LH02;->c0(J)J

    move-result-wide v0

    const-wide/16 v2, 0x0

    invoke-static {v2, v3, v0, v1}, LUv2;->g(JJ)LiE1;

    move-result-object v0

    goto :goto_9

    :cond_13
    move-object v0, v2

    :cond_14
    :goto_9
    return-object v0

    :pswitch_a
    iget-object v0, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v0, LC8;

    iget-object v1, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v1, LEN1;

    iget-object v2, v1, LEN1;->e:LqN1;

    iget-object v3, v1, LEN1;->f:LqN1;

    iget-object v4, v1, LEN1;->c:Ljava/lang/Float;

    iget-object v5, v1, LEN1;->d:Ljava/lang/Float;

    const/4 v6, 0x0

    if-eqz v2, :cond_15

    if-eqz v4, :cond_15

    iget-object v7, v2, LqN1;->a:Lte0;

    invoke-interface {v7}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v4

    sub-float/2addr v7, v4

    goto :goto_a

    :cond_15
    move v7, v6

    :goto_a
    if-eqz v3, :cond_16

    if-eqz v5, :cond_16

    iget-object v4, v3, LqN1;->a:Lte0;

    invoke-interface {v4}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    sub-float/2addr v4, v5

    goto :goto_b

    :cond_16
    move v4, v6

    :goto_b
    cmpg-float v5, v7, v6

    if-nez v5, :cond_17

    cmpg-float v4, v4, v6

    if-nez v4, :cond_17

    goto :goto_c

    :cond_17
    iget v4, v1, LEN1;->a:I

    invoke-virtual {v0, v4}, LC8;->A(I)I

    move-result v4

    invoke-virtual {v0}, LC8;->s()Lwx0;

    move-result-object v5

    iget v6, v0, LC8;->l:I

    invoke-virtual {v5, v6}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LSP1;

    if-eqz v5, :cond_18

    :try_start_1
    iget-object v6, v0, LC8;->n:LY2;

    if-eqz v6, :cond_18

    invoke-virtual {v0, v5}, LC8;->k(LSP1;)Landroid/graphics/Rect;

    move-result-object v5

    invoke-virtual {v6, v5}, LY2;->l(Landroid/graphics/Rect;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    :cond_18
    invoke-virtual {v0}, LC8;->s()Lwx0;

    move-result-object v5

    iget v6, v0, LC8;->m:I

    invoke-virtual {v5, v6}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LSP1;

    if-eqz v5, :cond_19

    :try_start_2
    iget-object v6, v0, LC8;->o:LY2;

    if-eqz v6, :cond_19

    invoke-virtual {v0, v5}, LC8;->k(LSP1;)Landroid/graphics/Rect;

    move-result-object v5

    invoke-virtual {v6, v5}, LY2;->l(Landroid/graphics/Rect;)V
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_1

    :catch_1
    :cond_19
    iget-object v5, v0, LC8;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v5}, Landroid/view/View;->invalidate()V

    invoke-virtual {v0}, LC8;->s()Lwx0;

    move-result-object v5

    invoke-virtual {v5, v4}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LSP1;

    if-eqz v5, :cond_1c

    iget-object v5, v5, LSP1;->a:LQP1;

    if-eqz v5, :cond_1c

    iget-object v5, v5, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v5, :cond_1c

    if-eqz v2, :cond_1a

    iget-object v6, v0, LC8;->q:Lp31;

    invoke-virtual {v6, v4, v2}, Lp31;->i(ILjava/lang/Object;)V

    :cond_1a
    if-eqz v3, :cond_1b

    iget-object v6, v0, LC8;->r:Lp31;

    invoke-virtual {v6, v4, v3}, Lp31;->i(ILjava/lang/Object;)V

    :cond_1b
    invoke-virtual {v0, v5}, LC8;->w(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_1c
    :goto_c
    if-eqz v2, :cond_1d

    iget-object v0, v2, LqN1;->a:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    iput-object v0, v1, LEN1;->c:Ljava/lang/Float;

    :cond_1d
    if-eqz v3, :cond_1e

    iget-object v0, v3, LqN1;->a:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    iput-object v0, v1, LEN1;->d:Ljava/lang/Float;

    :cond_1e
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_b
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v1, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v1, Landroid/view/MotionEvent;

    invoke-static {v1, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->c(Landroid/view/MotionEvent;Landroidx/compose/ui/platform/AndroidComposeView;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_c
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v1, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v1, Landroid/view/KeyEvent;

    invoke-static {v0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->d(Landroidx/compose/ui/platform/AndroidComposeView;Landroid/view/KeyEvent;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_d
    iget-object v0, p0, Lf3;->j:Ljava/lang/Object;

    check-cast v0, LFP0;

    iget-object v1, p0, Lf3;->k:Ljava/lang/Object;

    check-cast v1, Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v0}, Landroid/view/accessibility/AccessibilityManager;->removeAccessibilityStateChangeListener(Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;)Z

    iget-object v2, v0, LFP0;->b:LEP0;

    if-eqz v2, :cond_1f

    invoke-virtual {v1, v2}, Landroid/view/accessibility/AccessibilityManager;->removeTouchExplorationStateChangeListener(Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;)Z

    :cond_1f
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x21

    if-lt v2, v3, :cond_20

    iget-object v0, v0, LFP0;->c:LDP0;

    if-eqz v0, :cond_20

    invoke-static {v0}, LZH;->e(Ljava/lang/Object;)Landroid/view/accessibility/AccessibilityManager$AccessibilityServicesStateChangeListener;

    move-result-object v0

    invoke-static {v1, v0}, LCP0;->b(Landroid/view/accessibility/AccessibilityManager;Landroid/view/accessibility/AccessibilityManager$AccessibilityServicesStateChangeListener;)V

    :cond_20
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
