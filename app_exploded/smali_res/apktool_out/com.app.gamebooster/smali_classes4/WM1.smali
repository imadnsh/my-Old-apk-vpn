.class public final LWM1;
.super LHM1;
.source "SourceFile"


# instance fields
.field public final h:Ljava/util/ArrayList;

.field public final i:Ljava/util/HashSet;

.field public j:Ljava/util/List;

.field public final k:Ljava/util/ArrayList;

.field public l:Ljava/util/ArrayList;

.field public m:LbN1;

.field public n:Z

.field public o:LSM1;

.field public p:Lkw;

.field public final q:Ljava/util/ArrayList;

.field public r:Z


# direct methods
.method public constructor <init>(LS92;)V
    .locals 0

    invoke-direct {p0, p1}, LHM1;-><init>(Landroid/content/Context;)V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LWM1;->h:Ljava/util/ArrayList;

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, LWM1;->i:Ljava/util/HashSet;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LWM1;->j:Ljava/util/List;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LWM1;->k:Ljava/util/ArrayList;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LWM1;->l:Ljava/util/ArrayList;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LWM1;->q:Ljava/util/ArrayList;

    return-void
.end method

.method public static j(LDM1;Z)V
    .locals 2

    if-eqz p1, :cond_0

    const/high16 v0, 0x40000

    goto :goto_0

    :cond_0
    const/high16 v0, 0x60000

    :goto_0
    if-eqz p1, :cond_1

    const/16 p1, 0x10

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusable(I)V

    invoke-virtual {p0}, LDM1;->getHeaderConfig()LcN1;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, LcN1;->getToolbar()LTI;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1, p1}, Landroid/view/View;->setFocusable(I)V

    :cond_2
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    invoke-virtual {p0}, LDM1;->getHeaderConfig()LcN1;

    move-result-object p0

    if-eqz p0, :cond_3

    invoke-virtual {p0}, LcN1;->getToolbar()LTI;

    move-result-object p0

    if-eqz p0, :cond_3

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    :cond_3
    return-void
.end method


# virtual methods
.method public final a(LDM1;)LSM1;
    .locals 2

    const-string v0, "screen"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LDM1;->getStackPresentation()LBM1;

    move-result-object v0

    sget-object v1, LVM1;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    new-instance v0, LaN1;

    invoke-direct {v0, p1}, LRM1;-><init>(LDM1;)V

    return-object v0

    :cond_0
    new-instance v0, LaN1;

    invoke-direct {v0, p1}, LRM1;-><init>(LDM1;)V

    return-object v0
.end method

.method public final c(LSM1;)Z
    .locals 1

    iget-object v0, p0, LHM1;->a:Ljava/util/ArrayList;

    invoke-static {v0, p1}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LWM1;->i:Ljava/util/HashSet;

    invoke-static {v0, p1}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, LWM1;->h:Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LbN1;

    check-cast v1, LaN1;

    invoke-virtual {v1}, LaN1;->b()V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 6

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/view/View;->dispatchDraw(Landroid/graphics/Canvas;)V

    iget-object p1, p0, LWM1;->p:Lkw;

    if-eqz p1, :cond_0

    iget-object v0, p0, LWM1;->l:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Lkw;->a(Ljava/util/ArrayList;)V

    :cond_0
    iget-object p1, p0, LWM1;->l:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LWM1;->l:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LUM1;

    iget-object v1, v0, LUM1;->d:LWM1;

    iget-object v2, v0, LUM1;->a:Landroid/graphics/Canvas;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, v0, LUM1;->b:Landroid/view/View;

    iget-wide v4, v0, LUM1;->c:J

    invoke-super {v1, v2, v3, v4, v5}, Landroid/view/ViewGroup;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    const/4 v1, 0x0

    iput-object v1, v0, LUM1;->a:Landroid/graphics/Canvas;

    iput-object v1, v0, LUM1;->b:Landroid/view/View;

    const-wide/16 v1, 0x0

    iput-wide v1, v0, LUM1;->c:J

    iget-object v1, p0, LWM1;->k:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z
    .locals 3

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "child"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LWM1;->l:Ljava/util/ArrayList;

    iget-object v1, p0, LWM1;->k:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, LUM1;

    invoke-direct {v1, p0}, LUM1;-><init>(LWM1;)V

    goto :goto_0

    :cond_0
    invoke-static {v1}, LUv2;->H(Ljava/util/List;)I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUM1;

    :goto_0
    iput-object p1, v1, LUM1;->a:Landroid/graphics/Canvas;

    iput-object p2, v1, LUM1;->b:Landroid/view/View;

    iput-wide p3, v1, LUM1;->c:J

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 p1, 0x1

    return p1
.end method

.method public final endViewTransition(Landroid/view/View;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    iget-object v0, p0, LWM1;->q:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object p1, p0, LWM1;->p:Lkw;

    if-eqz p1, :cond_0

    iput-boolean v0, p1, Lkw;->a:Z

    :cond_0
    iget-boolean p1, p0, LWM1;->n:Z

    if-eqz p1, :cond_1

    iput-boolean v0, p0, LWM1;->n:Z

    invoke-virtual {p0}, LWM1;->k()V

    :cond_1
    return-void
.end method

.method public final f()V
    .locals 16

    move-object/from16 v0, p0

    new-instance v1, LYE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, LYE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    const/4 v3, 0x0

    iput-object v3, v0, LWM1;->p:Lkw;

    iget-object v4, v0, LHM1;->a:Ljava/util/ArrayList;

    invoke-static {v4}, Ltz;->H0(Ljava/util/List;)LHI1;

    move-result-object v5

    invoke-static {v5}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v5

    new-instance v6, LTM1;

    const/4 v7, 0x0

    invoke-direct {v6, v0, v7}, LTM1;-><init>(LWM1;I)V

    invoke-static {v5, v6}, LuQ1;->i0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v5

    invoke-static {v5}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object v6

    iput-object v6, v1, LYE1;->a:Ljava/lang/Object;

    new-instance v6, LNL1;

    const/16 v7, 0x9

    invoke-direct {v6, v7}, LNL1;-><init>(I)V

    new-instance v7, LNX;

    const/4 v8, 0x0

    invoke-direct {v7, v5, v6, v8}, LNX;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;I)V

    invoke-static {v7}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LSM1;

    if-eqz v5, :cond_0

    iget-object v6, v1, LYE1;->a:Ljava/lang/Object;

    if-ne v5, v6, :cond_1

    :cond_0
    move-object v5, v3

    :cond_1
    iput-object v5, v2, LYE1;->a:Ljava/lang/Object;

    iput-object v5, v0, LWM1;->o:LSM1;

    iget-object v5, v1, LYE1;->a:Ljava/lang/Object;

    iget-object v6, v0, LWM1;->h:Ljava/util/ArrayList;

    invoke-static {v6, v5}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v5

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-eqz v5, :cond_2

    iget-object v5, v0, LWM1;->j:Ljava/util/List;

    check-cast v5, Ljava/lang/Iterable;

    iget-object v9, v1, LYE1;->a:Ljava/lang/Object;

    invoke-static {v5, v9}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    move v5, v8

    goto :goto_0

    :cond_2
    move v5, v7

    :goto_0
    iget-object v9, v1, LYE1;->a:Ljava/lang/Object;

    iget-object v10, v0, LWM1;->m:LbN1;

    if-eq v9, v10, :cond_3

    move v11, v8

    goto :goto_1

    :cond_3
    move v11, v7

    :goto_1
    if-eqz v9, :cond_b

    if-nez v5, :cond_b

    if-eqz v10, :cond_a

    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-ne v9, v8, :cond_4

    move v9, v8

    goto :goto_2

    :cond_4
    move v9, v7

    :goto_2
    iget-object v10, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v10, LSM1;

    invoke-interface {v10}, LSM1;->getScreen()LDM1;

    move-result-object v10

    invoke-virtual {v10}, LDM1;->getReplaceAnimation()LzM1;

    move-result-object v10

    sget-object v11, LzM1;->a:LzM1;

    if-ne v10, v11, :cond_5

    move v10, v8

    goto :goto_3

    :cond_5
    move v10, v7

    :goto_3
    if-nez v9, :cond_7

    if-eqz v10, :cond_6

    goto :goto_4

    :cond_6
    move v9, v7

    goto :goto_5

    :cond_7
    :goto_4
    move v9, v8

    :goto_5
    if-eqz v9, :cond_8

    iget-object v10, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v10, LSM1;

    invoke-interface {v10}, LSM1;->getScreen()LDM1;

    move-result-object v10

    :goto_6
    invoke-virtual {v10}, LDM1;->getStackAnimation()LAM1;

    move-result-object v10

    goto :goto_9

    :cond_8
    iget-object v10, v0, LWM1;->m:LbN1;

    if-eqz v10, :cond_9

    invoke-interface {v10}, LbN1;->getScreen()LDM1;

    move-result-object v10

    if-eqz v10, :cond_9

    goto :goto_6

    :cond_9
    move-object v10, v3

    goto :goto_9

    :cond_a
    sget-object v10, LAM1;->b:LAM1;

    iput-boolean v8, v0, LWM1;->r:Z

    :goto_7
    move v9, v8

    goto :goto_9

    :cond_b
    if-eqz v9, :cond_d

    if-eqz v10, :cond_d

    if-eqz v11, :cond_d

    invoke-interface {v10}, LbN1;->getScreen()LDM1;

    move-result-object v9

    if-eqz v9, :cond_c

    invoke-virtual {v9}, LDM1;->getStackAnimation()LAM1;

    move-result-object v9

    move-object v10, v9

    goto :goto_8

    :cond_c
    move-object v10, v3

    :goto_8
    move v9, v7

    goto :goto_9

    :cond_d
    move-object v10, v3

    goto :goto_7

    :goto_9
    iput-boolean v9, v0, LWM1;->r:Z

    if-eqz v9, :cond_10

    iget-object v11, v1, LYE1;->a:Ljava/lang/Object;

    if-eqz v11, :cond_10

    check-cast v11, LSM1;

    if-nez v10, :cond_e

    invoke-interface {v11}, LSM1;->getScreen()LDM1;

    move-result-object v11

    invoke-virtual {v11}, LDM1;->getStackAnimation()LAM1;

    move-result-object v11

    goto :goto_a

    :cond_e
    move-object v11, v10

    :goto_a
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v13, 0x21

    if-ge v12, v13, :cond_f

    sget-object v12, LAM1;->d:LAM1;

    if-eq v11, v12, :cond_f

    sget-object v12, LAM1;->g:LAM1;

    if-eq v11, v12, :cond_f

    sget-object v12, LAM1;->h:LAM1;

    if-eq v11, v12, :cond_f

    sget-object v12, LAM1;->i:LAM1;

    if-ne v11, v12, :cond_10

    :cond_f
    sget-object v12, LAM1;->b:LAM1;

    if-eq v11, v12, :cond_10

    iget-object v11, v2, LYE1;->a:Ljava/lang/Object;

    if-nez v11, :cond_10

    new-instance v5, LEI1;

    invoke-direct {v5}, Lkw;-><init>()V

    iput-object v5, v0, LWM1;->p:Lkw;

    goto :goto_b

    :cond_10
    iget-object v11, v1, LYE1;->a:Ljava/lang/Object;

    if-eqz v11, :cond_11

    if-eqz v5, :cond_11

    iget-object v5, v0, LWM1;->m:LbN1;

    if-eqz v5, :cond_11

    check-cast v5, LaN1;

    invoke-virtual {v5}, LaN1;->a()Z

    move-result v5

    if-ne v5, v8, :cond_11

    iget-object v5, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v5, LSM1;

    invoke-interface {v5}, LSM1;->a()Z

    move-result v5

    if-nez v5, :cond_11

    invoke-static {v6}, Ltz;->H0(Ljava/util/List;)LHI1;

    move-result-object v5

    invoke-static {v5}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v5

    new-instance v11, Lor1;

    const/4 v12, 0x1

    invoke-direct {v11, v1, v12}, Lor1;-><init>(LYE1;I)V

    new-instance v12, LNX;

    const/4 v13, 0x1

    invoke-direct {v12, v5, v11, v13}, LNX;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;I)V

    invoke-static {v12}, LuQ1;->g0(LpQ1;)I

    move-result v5

    if-le v5, v8, :cond_11

    new-instance v11, LDI1;

    invoke-static {v6}, LUv2;->H(Ljava/util/List;)I

    move-result v12

    sub-int/2addr v12, v5

    add-int/2addr v12, v8

    invoke-static {v12, v7}, Ljava/lang/Math;->max(II)I

    move-result v5

    invoke-direct {v11, v5}, LDI1;-><init>(I)V

    iput-object v11, v0, LWM1;->p:Lkw;

    :cond_11
    :goto_b
    invoke-virtual {v0}, LHM1;->b()Landroidx/fragment/app/a;

    move-result-object v5

    if-eqz v10, :cond_13

    const v11, 0x7f01004b

    const v12, 0x7f01004a

    const v13, 0x7f01005d

    const v14, 0x7f01005b

    const v15, 0x7f01005e

    const v7, 0x7f01005a

    const v3, 0x7f010058

    const v8, 0x7f010055

    if-eqz v9, :cond_12

    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v9

    packed-switch v9, :pswitch_data_0

    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :pswitch_0
    const v3, 0x7f010050

    const v7, 0x7f01004e

    invoke-virtual {v5, v3, v7}, Lxd0;->e(II)V

    goto/16 :goto_c

    :pswitch_1
    const v3, 0x7f010054

    const v7, 0x7f010052

    invoke-virtual {v5, v3, v7}, Lxd0;->e(II)V

    goto/16 :goto_c

    :pswitch_2
    const v3, 0x7f010049

    const v7, 0x7f010057

    invoke-virtual {v5, v3, v7}, Lxd0;->e(II)V

    goto/16 :goto_c

    :pswitch_3
    invoke-virtual {v5, v7, v15}, Lxd0;->e(II)V

    goto/16 :goto_c

    :pswitch_4
    invoke-virtual {v5, v14, v13}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_5
    const v7, 0x7f010059

    invoke-virtual {v5, v7, v3}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_6
    invoke-virtual {v5, v12, v11}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_7
    invoke-virtual {v5, v8, v8}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_8
    const v3, 0x7f010045

    const v7, 0x7f010046

    invoke-virtual {v5, v3, v7}, Lxd0;->e(II)V

    goto :goto_c

    :cond_12
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v9

    packed-switch v9, :pswitch_data_1

    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :pswitch_9
    const v3, 0x7f01004d

    const v7, 0x7f01004f

    invoke-virtual {v5, v3, v7}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_a
    const v3, 0x7f010051

    const v7, 0x7f010053

    invoke-virtual {v5, v3, v7}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_b
    const v3, 0x7f010056

    const v7, 0x7f01004c

    invoke-virtual {v5, v3, v7}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_c
    invoke-virtual {v5, v14, v13}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_d
    invoke-virtual {v5, v7, v15}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_e
    const v7, 0x7f01005c

    invoke-virtual {v5, v3, v7}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_f
    invoke-virtual {v5, v12, v11}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_10
    invoke-virtual {v5, v8, v8}, Lxd0;->e(II)V

    goto :goto_c

    :pswitch_11
    const v3, 0x7f010047

    const v7, 0x7f010048

    invoke-virtual {v5, v3, v7}, Lxd0;->e(II)V

    :cond_13
    :goto_c
    invoke-static {v6}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v3

    new-instance v7, LTM1;

    const/4 v8, 0x1

    invoke-direct {v7, v0, v8}, LTM1;-><init>(LWM1;I)V

    invoke-static {v3, v7}, LuQ1;->i0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v3

    new-instance v7, LMX;

    invoke-direct {v7, v3}, LMX;-><init>(LU70;)V

    :goto_d
    invoke-virtual {v7}, LMX;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_14

    invoke-virtual {v7}, LMX;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LbN1;

    check-cast v3, LRM1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5, v3}, Landroidx/fragment/app/a;->k(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    goto :goto_d

    :cond_14
    invoke-static {v4}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v3

    new-instance v7, Lor1;

    const/4 v8, 0x2

    invoke-direct {v7, v2, v8}, Lor1;-><init>(LYE1;I)V

    new-instance v8, LNX;

    const/4 v9, 0x1

    invoke-direct {v8, v3, v7, v9}, LNX;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;I)V

    new-instance v3, LS;

    const/16 v7, 0x1d

    invoke-direct {v3, v7, v1, v0}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v8, v3}, LuQ1;->i0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v3

    new-instance v7, LMX;

    invoke-direct {v7, v3}, LMX;-><init>(LU70;)V

    :goto_e
    invoke-virtual {v7}, LMX;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_15

    invoke-virtual {v7}, LMX;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LSM1;

    check-cast v3, LRM1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5, v3}, Landroidx/fragment/app/a;->k(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    goto :goto_e

    :cond_15
    iget-object v3, v2, LYE1;->a:Ljava/lang/Object;

    if-eqz v3, :cond_17

    check-cast v3, LSM1;

    check-cast v3, LRM1;

    invoke-virtual {v3}, Landroidx/fragment/app/o;->isAdded()Z

    move-result v3

    if-nez v3, :cond_17

    iget-object v3, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v3, LSM1;

    invoke-static {v4}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v7

    new-instance v8, Lor1;

    const/4 v9, 0x3

    invoke-direct {v8, v2, v9}, Lor1;-><init>(LYE1;I)V

    new-instance v2, LNX;

    const/4 v9, 0x0

    invoke-direct {v2, v7, v8, v9}, LNX;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;I)V

    new-instance v7, LMX;

    invoke-direct {v7, v2}, LMX;-><init>(LNX;)V

    :goto_f
    invoke-virtual {v7}, LMX;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_16

    invoke-virtual {v7}, LMX;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSM1;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v8

    check-cast v2, LRM1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v9, 0x1

    const/4 v10, 0x0

    invoke-virtual {v5, v8, v2, v10, v9}, Landroidx/fragment/app/a;->c(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    new-instance v2, LeA1;

    const/16 v8, 0xb

    invoke-direct {v2, v3, v8}, LeA1;-><init>(Ljava/lang/Object;I)V

    const/4 v8, 0x0

    invoke-virtual {v5, v8, v2}, Lxd0;->d(ZLjava/lang/Runnable;)V

    goto :goto_f

    :cond_16
    const/4 v10, 0x0

    goto :goto_10

    :cond_17
    iget-object v2, v1, LYE1;->a:Ljava/lang/Object;

    if-eqz v2, :cond_16

    check-cast v2, LSM1;

    check-cast v2, LRM1;

    invoke-virtual {v2}, Landroidx/fragment/app/o;->isAdded()Z

    move-result v2

    if-nez v2, :cond_16

    iget-object v2, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v2, LSM1;

    invoke-interface {v2}, LSM1;->getScreen()LDM1;

    move-result-object v2

    const-string v3, "<this>"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, LDM1;->getSheetShouldOverflowTopInset()Z

    move-result v3

    if-nez v3, :cond_18

    invoke-static {v2}, LCg2;->s0(LDM1;)Z

    move-result v2

    if-eqz v2, :cond_18

    iget-object v2, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v2, LSM1;

    check-cast v2, LRM1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Landroidx/fragment/app/o;->postponeEnterTransition()V

    :cond_18
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v2

    iget-object v3, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v3, LSM1;

    check-cast v3, LRM1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v9, 0x1

    const/4 v10, 0x0

    invoke-virtual {v5, v2, v3, v10, v9}, Landroidx/fragment/app/a;->c(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    :goto_10
    iget-object v1, v1, LYE1;->a:Ljava/lang/Object;

    instance-of v2, v1, LbN1;

    if-eqz v2, :cond_19

    move-object v3, v1

    check-cast v3, LbN1;

    goto :goto_11

    :cond_19
    move-object v3, v10

    :goto_11
    iput-object v3, v0, LWM1;->m:LbN1;

    invoke-virtual {v6}, Ljava/util/ArrayList;->clear()V

    invoke-static {v4}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v1

    new-instance v2, LNL1;

    const/16 v3, 0xa

    invoke-direct {v2, v3}, LNL1;-><init>(I)V

    invoke-static {v1, v2}, LuQ1;->o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;

    move-result-object v1

    iget-object v2, v1, LPd2;->a:LpQ1;

    invoke-interface {v2}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_12
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1a

    iget-object v3, v1, LPd2;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v3, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_1a
    invoke-static {v4}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v1

    new-instance v2, LNL1;

    const/16 v3, 0xb

    invoke-direct {v2, v3}, LNL1;-><init>(I)V

    invoke-static {v1, v2}, LuQ1;->i0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v1

    invoke-static {v1}, LuQ1;->r0(LpQ1;)Ljava/util/List;

    move-result-object v1

    iput-object v1, v0, LWM1;->j:Ljava/util/List;

    invoke-virtual {v0}, LWM1;->l()V

    invoke-virtual {v5}, Landroidx/fragment/app/a;->i()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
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

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
    .end packed-switch
.end method

.method public final getFragments()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "LbN1;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, LWM1;->h:Ljava/util/ArrayList;

    return-object v0
.end method

.method public final getGoingForward()Z
    .locals 1

    iget-boolean v0, p0, LWM1;->r:Z

    return v0
.end method

.method public final getRootScreen()LDM1;
    .locals 4

    iget-object v0, p0, LHM1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, LSM1;

    iget-object v3, p0, LWM1;->i:Ljava/util/HashSet;

    invoke-static {v3, v2}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    check-cast v1, LSM1;

    if-eqz v1, :cond_2

    invoke-interface {v1}, LSM1;->getScreen()LDM1;

    move-result-object v0

    if-eqz v0, :cond_2

    return-object v0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "[RNScreens] Stack has no root screen set"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final getScreenIds()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    iget-object v2, p0, LHM1;->a:Ljava/util/ArrayList;

    invoke-static {v2, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LSM1;

    invoke-interface {v2}, LSM1;->getScreen()LDM1;

    move-result-object v2

    invoke-virtual {v2}, LDM1;->getScreenId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public getTopScreen()LDM1;
    .locals 1

    iget-object v0, p0, LWM1;->m:LbN1;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LbN1;->getScreen()LDM1;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final h()V
    .locals 1

    iget-object v0, p0, LWM1;->i:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    invoke-super {p0}, LHM1;->h()V

    return-void
.end method

.method public final i(I)V
    .locals 2

    iget-object v0, p0, LHM1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "get(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LSM1;

    iget-object v1, p0, LWM1;->i:Ljava/util/HashSet;

    invoke-static {v1}, LCg2;->k(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    invoke-super {p0, p1}, LHM1;->i(I)V

    return-void
.end method

.method public final k()V
    .locals 5

    invoke-static {p0}, LLV1;->F(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v2

    invoke-static {v1, v2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v1

    if-eqz v1, :cond_0

    new-instance v2, Lr52;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v3

    const/16 v4, 0x19

    invoke-direct {v2, v0, v3, v4}, Lr52;-><init>(III)V

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void
.end method

.method public final l()V
    .locals 7

    iget-object v0, p0, LHM1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-le v1, v3, :cond_6

    iget-object v1, p0, LWM1;->o:LSM1;

    if-eqz v1, :cond_6

    iget-object v1, p0, LWM1;->m:LbN1;

    if-eqz v1, :cond_6

    invoke-interface {v1}, LbN1;->getScreen()LDM1;

    move-result-object v4

    invoke-static {v4}, LCg2;->s0(LDM1;)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v1}, LbN1;->getScreen()LDM1;

    move-result-object v1

    const-string v4, "<this>"

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, LDM1;->getFragment()Landroidx/fragment/app/o;

    move-result-object v4

    if-eqz v4, :cond_0

    check-cast v4, LaN1;

    iget-object v4, v4, LaN1;->r:LKT1;

    if-eqz v4, :cond_0

    iget v4, v4, LKT1;->g:I

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LDM1;->getSheetInitialDetentIndex()I

    move-result v4

    :goto_0
    invoke-virtual {v1}, LDM1;->getSheetLargestUndimmedDetentIndex()I

    move-result v1

    if-le v4, v1, :cond_1

    move v1, v3

    goto :goto_1

    :cond_1
    move v1, v2

    goto :goto_1

    :cond_2
    check-cast v1, LaN1;

    invoke-virtual {v1}, LaN1;->a()Z

    move-result v1

    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v4

    sub-int/2addr v4, v3

    invoke-static {v2, v4}, Lfk0;->w0(II)LBx0;

    move-result-object v4

    invoke-static {v0, v4}, Ltz;->m1(Ljava/util/List;LBx0;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->G0(Ljava/util/List;)LqW0;

    move-result-object v0

    invoke-virtual {v0}, LqW0;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    move-object v4, v0

    check-cast v4, LGI1;

    iget-object v4, v4, LGI1;->b:Ljava/lang/Object;

    check-cast v4, Ljava/util/ListIterator;

    invoke-interface {v4}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v4}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LSM1;

    if-eqz v1, :cond_4

    const/4 v5, 0x4

    goto :goto_2

    :cond_4
    move v5, v2

    :goto_2
    invoke-interface {v4}, LSM1;->getScreen()LDM1;

    move-result-object v6

    invoke-virtual {v6, v5}, Landroid/view/View;->setImportantForAccessibility(I)V

    invoke-virtual {v6}, LDM1;->getHeaderConfig()LcN1;

    move-result-object v6

    if-eqz v6, :cond_5

    invoke-virtual {v6}, LcN1;->getToolbar()LTI;

    move-result-object v6

    if-eqz v6, :cond_5

    invoke-virtual {v6, v5}, Landroid/view/View;->setImportantForAccessibility(I)V

    :cond_5
    invoke-interface {v4}, LSM1;->getScreen()LDM1;

    move-result-object v5

    xor-int/lit8 v6, v1, 0x1

    invoke-static {v5, v6}, LWM1;->j(LDM1;Z)V

    iget-object v5, p0, LWM1;->o:LSM1;

    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    :cond_6
    invoke-virtual {p0}, LWM1;->getTopScreen()LDM1;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    invoke-virtual {v0}, LDM1;->getHeaderConfig()LcN1;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, LcN1;->getToolbar()LTI;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    :cond_7
    invoke-virtual {p0}, LWM1;->getTopScreen()LDM1;

    move-result-object v0

    if-eqz v0, :cond_8

    invoke-static {v0, v3}, LWM1;->j(LDM1;Z)V

    :cond_8
    return-void
.end method

.method public final setGoingForward(Z)V
    .locals 0

    iput-boolean p1, p0, LWM1;->r:Z

    return-void
.end method

.method public final startViewTransition(Landroid/view/View;)V
    .locals 2

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LmN1;

    if-eqz v0, :cond_2

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    move-object v0, p1

    check-cast v0, LmN1;

    invoke-virtual {v0}, LmN1;->getFragment$react_native_screens_release()LaN1;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/o;->isRemoving()Z

    move-result v0

    iget-object v1, p0, LWM1;->q:Ljava/util/ArrayList;

    if-eqz v0, :cond_0

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    const/4 v0, 0x1

    if-nez p1, :cond_1

    iget-object p1, p0, LWM1;->p:Lkw;

    if-eqz p1, :cond_1

    iput-boolean v0, p1, Lkw;->a:Z

    :cond_1
    iput-boolean v0, p0, LWM1;->n:Z

    return-void

    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    const-string v0, "[RNScreens] Unexpected type of ScreenStack direct subview "

    invoke-static {p1, v0}, LMm1;->p(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
