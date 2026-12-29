.class public final LKe;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLd1;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LKe;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LKe;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LKe;->a:I

    iput-object p1, p0, LKe;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final j(Landroid/view/View;LQt2;)LQt2;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    iget v0, v1, LKe;->a:I

    const/4 v4, 0x1

    iget-object v6, v1, LKe;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    iget-object v0, v3, LQt2;->a:LMt2;

    check-cast v6, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    iget-object v2, v6, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->m:LQt2;

    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    iput-object v3, v6, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->m:LQt2;

    invoke-virtual {v3}, LQt2;->d()I

    move-result v2

    if-lez v2, :cond_0

    move v2, v4

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, v6, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->n:Z

    if-nez v2, :cond_1

    invoke-virtual {v6}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    :goto_1
    invoke-virtual {v6, v4}, Landroid/view/View;->setWillNotDraw(Z)V

    invoke-virtual {v0}, LMt2;->o()Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_3

    :cond_2
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    const/4 v5, 0x0

    :goto_2
    if-ge v5, v2, :cond_4

    invoke-virtual {v6, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    sget-object v7, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v4}, Landroid/view/View;->getFitsSystemWindows()Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    check-cast v4, LPF;

    iget-object v4, v4, LPF;->a:LMF;

    if-eqz v4, :cond_3

    invoke-virtual {v0}, LMt2;->o()Z

    move-result v4

    if-eqz v4, :cond_3

    goto :goto_3

    :cond_3
    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_4
    :goto_3
    invoke-virtual {v6}, Landroid/view/View;->requestLayout()V

    :cond_5
    return-object v3

    :pswitch_0
    const-string v0, "v"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LLd1;

    invoke-interface {v4, v2, v3}, LLd1;->j(Landroid/view/View;LQt2;)LQt2;

    goto :goto_4

    :cond_6
    return-object v3

    :pswitch_1
    invoke-virtual {v3}, LQt2;->d()I

    move-result v7

    check-cast v6, Lof;

    iget-object v8, v6, Lof;->k:Landroid/content/Context;

    invoke-virtual {v3}, LQt2;->d()I

    move-result v9

    iget-object v0, v6, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    const/16 v10, 0x1d

    if-eqz v0, :cond_18

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v0, :cond_18

    iget-object v0, v6, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    move-object v12, v0

    check-cast v12, Landroid/view/ViewGroup$MarginLayoutParams;

    iget-object v0, v6, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    move-result v0

    if-eqz v0, :cond_16

    iget-object v0, v6, Lof;->d0:Landroid/graphics/Rect;

    if-nez v0, :cond_7

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, v6, Lof;->d0:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, v6, Lof;->e0:Landroid/graphics/Rect;

    :cond_7
    iget-object v13, v6, Lof;->d0:Landroid/graphics/Rect;

    iget-object v0, v6, Lof;->e0:Landroid/graphics/Rect;

    invoke-virtual {v3}, LQt2;->b()I

    move-result v14

    invoke-virtual {v3}, LQt2;->d()I

    move-result v15

    invoke-virtual {v3}, LQt2;->c()I

    move-result v5

    invoke-virtual {v3}, LQt2;->a()I

    move-result v11

    invoke-virtual {v13, v14, v15, v5, v11}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v5, v6, Lof;->B:Landroid/view/ViewGroup;

    const-class v11, Landroid/graphics/Rect;

    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v14, v10, :cond_8

    invoke-static {v5, v13, v0}, Ldp2;->a(Landroid/view/View;Landroid/graphics/Rect;Landroid/graphics/Rect;)V

    goto :goto_6

    :cond_8
    sget-boolean v14, Ljp2;->a:Z

    const-string v15, "ViewUtils"

    if-nez v14, :cond_9

    sput-boolean v4, Ljp2;->a:Z

    :try_start_0
    const-class v14, Landroid/view/View;

    const-string v10, "computeFitSystemWindows"

    filled-new-array {v11, v11}, [Ljava/lang/Class;

    move-result-object v11

    invoke-virtual {v14, v10, v11}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v10

    sput-object v10, Ljp2;->b:Ljava/lang/reflect/Method;

    invoke-virtual {v10}, Ljava/lang/reflect/AccessibleObject;->isAccessible()Z

    move-result v10

    if-nez v10, :cond_9

    sget-object v10, Ljp2;->b:Ljava/lang/reflect/Method;

    invoke-virtual {v10, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    const-string v10, "Could not find method computeFitSystemWindows. Oh well."

    invoke-static {v15, v10}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_9
    :goto_5
    sget-object v10, Ljp2;->b:Ljava/lang/reflect/Method;

    if-eqz v10, :cond_a

    :try_start_1
    filled-new-array {v13, v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v10, v5, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_6

    :catch_1
    move-exception v0

    const-string v5, "Could not invoke computeFitSystemWindows"

    invoke-static {v15, v5, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_a
    :goto_6
    iget v0, v13, Landroid/graphics/Rect;->top:I

    iget v5, v13, Landroid/graphics/Rect;->left:I

    iget v10, v13, Landroid/graphics/Rect;->right:I

    iget-object v11, v6, Lof;->B:Landroid/view/ViewGroup;

    sget-object v13, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v11}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object v11

    if-nez v11, :cond_b

    const/4 v13, 0x0

    goto :goto_7

    :cond_b
    invoke-virtual {v11}, LQt2;->b()I

    move-result v13

    :goto_7
    if-nez v11, :cond_c

    const/4 v11, 0x0

    goto :goto_8

    :cond_c
    invoke-virtual {v11}, LQt2;->c()I

    move-result v11

    :goto_8
    iget v14, v12, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    if-ne v14, v0, :cond_e

    iget v14, v12, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    if-ne v14, v5, :cond_e

    iget v14, v12, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    if-eq v14, v10, :cond_d

    goto :goto_9

    :cond_d
    const/4 v5, 0x0

    goto :goto_a

    :cond_e
    :goto_9
    iput v0, v12, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iput v5, v12, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iput v10, v12, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    move v5, v4

    :goto_a
    if-lez v0, :cond_f

    iget-object v0, v6, Lof;->D:Landroid/view/View;

    if-nez v0, :cond_f

    new-instance v0, Landroid/view/View;

    invoke-direct {v0, v8}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object v0, v6, Lof;->D:Landroid/view/View;

    const/16 v10, 0x8

    invoke-virtual {v0, v10}, Landroid/view/View;->setVisibility(I)V

    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    iget v14, v12, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    const/16 v15, 0x33

    move/from16 v16, v4

    const/4 v4, -0x1

    invoke-direct {v0, v4, v14, v15}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    iput v13, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    iput v11, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    iget-object v11, v6, Lof;->B:Landroid/view/ViewGroup;

    iget-object v13, v6, Lof;->D:Landroid/view/View;

    invoke-virtual {v11, v13, v4, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    goto :goto_b

    :cond_f
    move/from16 v16, v4

    const/16 v10, 0x8

    iget-object v0, v6, Lof;->D:Landroid/view/View;

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    iget v4, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    iget v14, v12, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    if-ne v4, v14, :cond_10

    iget v4, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    if-ne v4, v13, :cond_10

    iget v4, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    if-eq v4, v11, :cond_11

    :cond_10
    iput v14, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    iput v13, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iput v11, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget-object v4, v6, Lof;->D:Landroid/view/View;

    invoke-virtual {v4, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_11
    :goto_b
    iget-object v0, v6, Lof;->D:Landroid/view/View;

    if-eqz v0, :cond_12

    move/from16 v4, v16

    goto :goto_c

    :cond_12
    const/4 v4, 0x0

    :goto_c
    if-eqz v4, :cond_14

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-eqz v0, :cond_14

    iget-object v0, v6, Lof;->D:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getWindowSystemUiVisibility()I

    move-result v11

    and-int/lit16 v11, v11, 0x2000

    if-eqz v11, :cond_13

    const v11, 0x7f060006

    invoke-virtual {v8, v11}, Landroid/content/Context;->getColor(I)I

    move-result v8

    goto :goto_d

    :cond_13
    const v11, 0x7f060005

    invoke-virtual {v8, v11}, Landroid/content/Context;->getColor(I)I

    move-result v8

    :goto_d
    invoke-virtual {v0, v8}, Landroid/view/View;->setBackgroundColor(I)V

    :cond_14
    iget-boolean v0, v6, Lof;->I:Z

    if-nez v0, :cond_15

    if-eqz v4, :cond_15

    const/4 v9, 0x0

    :cond_15
    move v0, v4

    move/from16 v16, v5

    const/4 v4, 0x0

    goto :goto_e

    :cond_16
    move/from16 v16, v4

    const/16 v10, 0x8

    iget v0, v12, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    const/4 v4, 0x0

    if-eqz v0, :cond_17

    iput v4, v12, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    move v0, v4

    goto :goto_e

    :cond_17
    move v0, v4

    move/from16 v16, v0

    :goto_e
    if-eqz v16, :cond_19

    iget-object v5, v6, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v5, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_f

    :cond_18
    const/4 v4, 0x0

    const/16 v10, 0x8

    move v0, v4

    :cond_19
    :goto_f
    iget-object v5, v6, Lof;->D:Landroid/view/View;

    if-eqz v5, :cond_1b

    if-eqz v0, :cond_1a

    goto :goto_10

    :cond_1a
    move v4, v10

    :goto_10
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    :cond_1b
    if-eq v7, v9, :cond_20

    invoke-virtual {v3}, LQt2;->b()I

    move-result v0

    invoke-virtual {v3}, LQt2;->c()I

    move-result v4

    invoke-virtual {v3}, LQt2;->a()I

    move-result v5

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x22

    if-lt v6, v7, :cond_1c

    new-instance v6, LDt2;

    invoke-direct {v6, v3}, LDt2;-><init>(LQt2;)V

    goto :goto_11

    :cond_1c
    const/16 v7, 0x1f

    if-lt v6, v7, :cond_1d

    new-instance v6, LCt2;

    invoke-direct {v6, v3}, LCt2;-><init>(LQt2;)V

    goto :goto_11

    :cond_1d
    const/16 v7, 0x1e

    if-lt v6, v7, :cond_1e

    new-instance v6, LBt2;

    invoke-direct {v6, v3}, LBt2;-><init>(LQt2;)V

    goto :goto_11

    :cond_1e
    const/16 v7, 0x1d

    if-lt v6, v7, :cond_1f

    new-instance v6, LAt2;

    invoke-direct {v6, v3}, LAt2;-><init>(LQt2;)V

    goto :goto_11

    :cond_1f
    new-instance v6, Lyt2;

    invoke-direct {v6, v3}, Lyt2;-><init>(LQt2;)V

    :goto_11
    invoke-static {v0, v9, v4, v5}, LSw0;->c(IIII)LSw0;

    move-result-object v0

    invoke-virtual {v6, v0}, LEt2;->g(LSw0;)V

    invoke-virtual {v6}, LEt2;->b()LQt2;

    move-result-object v0

    goto :goto_12

    :cond_20
    move-object v0, v3

    :goto_12
    invoke-static {v2, v0}, Lxn2;->k(Landroid/view/View;LQt2;)LQt2;

    move-result-object v0

    return-object v0

    :pswitch_2
    move/from16 v16, v4

    const/4 v4, 0x0

    check-cast v6, LOe;

    invoke-virtual {v6}, Landroid/view/View;->getFitsSystemWindows()Z

    move-result v0

    if-eqz v0, :cond_21

    move-object v0, v3

    goto :goto_13

    :cond_21
    const/4 v0, 0x0

    :goto_13
    iget-object v2, v6, LOe;->g:LQt2;

    invoke-static {v2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_23

    iput-object v0, v6, LOe;->g:LQt2;

    iget-object v0, v6, LOe;->w:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_22

    invoke-virtual {v6}, LOe;->getTopInset()I

    move-result v0

    if-lez v0, :cond_22

    move/from16 v5, v16

    goto :goto_14

    :cond_22
    move v5, v4

    :goto_14
    xor-int/lit8 v0, v5, 0x1

    invoke-virtual {v6, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    invoke-virtual {v6}, Landroid/view/View;->requestLayout()V

    :cond_23
    return-object v3

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
