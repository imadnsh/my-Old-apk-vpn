.class public final LAt0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lst0;

.field public final synthetic h:Landroid/widget/RelativeLayout$LayoutParams;

.field public final synthetic i:Landroid/widget/RelativeLayout$LayoutParams;

.field public final synthetic j:LAW$b;

.field public final synthetic k:LVr2$c;


# direct methods
.method public constructor <init>(Lst0;Landroid/widget/RelativeLayout$LayoutParams;Landroid/widget/RelativeLayout$LayoutParams;LAW$b;LVr2$c;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lst0;",
            "Landroid/widget/RelativeLayout$LayoutParams;",
            "Landroid/widget/RelativeLayout$LayoutParams;",
            "LAW$b;",
            "LVr2$c;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LAt0;->g:Lst0;

    iput-object p2, p0, LAt0;->h:Landroid/widget/RelativeLayout$LayoutParams;

    iput-object p3, p0, LAt0;->i:Landroid/widget/RelativeLayout$LayoutParams;

    iput-object p4, p0, LAt0;->j:LAW$b;

    iput-object p5, p0, LAt0;->k:LVr2$c;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LAt0;

    iget-object v4, p0, LAt0;->j:LAW$b;

    iget-object v5, p0, LAt0;->k:LVr2$c;

    iget-object v1, p0, LAt0;->g:Lst0;

    iget-object v2, p0, LAt0;->h:Landroid/widget/RelativeLayout$LayoutParams;

    iget-object v3, p0, LAt0;->i:Landroid/widget/RelativeLayout$LayoutParams;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LAt0;-><init>(Lst0;Landroid/widget/RelativeLayout$LayoutParams;Landroid/widget/RelativeLayout$LayoutParams;LAW$b;LVr2$c;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LAt0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LAt0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LAt0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LAt0;->f:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v4, :cond_0

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v0, LAt0;->g:Lst0;

    iget-object v5, v2, Lst0;->a:Landroid/webkit/WebView;

    iget-object v6, v2, Lst0;->l:LVr2$c;

    if-nez v5, :cond_2

    goto/16 :goto_c

    :cond_2
    iget-object v7, v0, LAt0;->h:Landroid/widget/RelativeLayout$LayoutParams;

    invoke-virtual {v5, v7}, Landroid/webkit/WebView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v5, v2, Lst0;->f:Landroid/app/Activity;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v7, LAW;

    invoke-direct {v7, v5}, LAW;-><init>(Landroid/content/Context;)V

    iput-object v7, v2, Lst0;->r:LAW;

    iget-object v8, v0, LAt0;->i:Landroid/widget/RelativeLayout$LayoutParams;

    if-eqz v8, :cond_3

    invoke-virtual {v7, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_3
    iget-object v7, v2, Lst0;->r:LAW;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v8, v0, LAt0;->j:LAW$b;

    invoke-virtual {v7, v8}, LAW;->setParams(LAW$b;)V

    iget-object v7, v2, Lst0;->r:LAW;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v8, Lzt0;

    invoke-direct {v8, v2}, Lzt0;-><init>(Lst0;)V

    invoke-virtual {v7, v8}, LAW;->setListener(LBW;)V

    iget-object v7, v2, Lst0;->a:Landroid/webkit/WebView;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v7

    if-eqz v7, :cond_4

    iget-object v7, v2, Lst0;->a:Landroid/webkit/WebView;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v7

    const-string v8, "null cannot be cast to non-null type android.view.ViewGroup"

    invoke-static {v7, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Landroid/view/ViewGroup;

    invoke-virtual {v7}, Landroid/view/ViewGroup;->removeAllViews()V

    :cond_4
    new-instance v7, LHu;

    invoke-direct {v7, v5}, LHu;-><init>(Landroid/content/Context;)V

    sget-object v8, LVr2$c;->FULL_SCREEN:LVr2$c;

    const/4 v10, -0x1

    if-ne v6, v8, :cond_5

    move v8, v10

    goto :goto_0

    :cond_5
    const/4 v8, -0x2

    :goto_0
    new-instance v11, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {v11, v10, v8}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    const/16 v8, 0xd

    invoke-virtual {v11, v8}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    invoke-virtual {v7, v11}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    sget-object v8, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v8, "com.onesignal.inAppMessageHideDropShadow"

    invoke-static {v5, v8}, Lcom/onesignal/common/AndroidUtils;->b(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v5

    const/4 v8, 0x0

    if-eqz v5, :cond_6

    invoke-virtual {v7, v8}, LHu;->setCardElevation(F)V

    goto :goto_1

    :cond_6
    sget-object v5, Lip2;->a:Lip2;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x5

    invoke-static {v5}, Lip2;->a(I)I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v7, v5}, LHu;->setCardElevation(F)V

    :goto_1
    sget-object v5, Lip2;->a:Lip2;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v5, 0x8

    invoke-static {v5}, Lip2;->a(I)I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v7, v5}, LHu;->setRadius(F)V

    const/4 v5, 0x0

    invoke-virtual {v7, v5}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    invoke-virtual {v7, v5}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    invoke-virtual {v7, v5}, LHu;->setPreventCornerOverlap(Z)V

    invoke-virtual {v7, v5}, LHu;->setCardBackgroundColor(I)V

    const-string v11, "IN_APP_MESSAGE_CARD_VIEW_TAG"

    invoke-virtual {v7, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object v12, v2, Lst0;->a:Landroid/webkit/WebView;

    invoke-virtual {v7, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-object v12, v2, Lst0;->r:LAW;

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    iget v13, v2, Lst0;->h:I

    iget v14, v2, Lst0;->j:I

    iget v15, v2, Lst0;->i:I

    iget v9, v2, Lst0;->k:I

    invoke-virtual {v12, v13, v14, v15, v9}, Landroid/view/View;->setPadding(IIII)V

    iget-object v9, v2, Lst0;->r:LAW;

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v9, v5}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    iget-object v9, v2, Lst0;->r:LAW;

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v9, v5}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    iget-object v9, v2, Lst0;->r:LAW;

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v9, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-object v7, v2, Lst0;->f:Landroid/app/Activity;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v9, Landroid/widget/RelativeLayout;

    invoke-direct {v9, v7}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    iput-object v9, v2, Lst0;->q:Landroid/widget/RelativeLayout;

    new-instance v7, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v7, v5}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v9, v7}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v7, v2, Lst0;->q:Landroid/widget/RelativeLayout;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v7, v5}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    iget-object v7, v2, Lst0;->q:Landroid/widget/RelativeLayout;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v7, v5}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    iget-object v7, v2, Lst0;->q:Landroid/widget/RelativeLayout;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v9, v2, Lst0;->r:LAW;

    invoke-virtual {v7, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-object v13, v2, Lst0;->q:Landroid/widget/RelativeLayout;

    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v12, LKc1;

    iget-boolean v7, v2, Lst0;->n:Z

    if-eqz v7, :cond_7

    move v15, v10

    goto :goto_2

    :cond_7
    const/4 v15, -0x2

    :goto_2
    const/16 v16, 0x0

    iget-object v9, v2, Lst0;->v:Lst0$b;

    const/4 v14, -0x1

    move-object/from16 v17, v9

    invoke-direct/range {v12 .. v17}, LKc1;-><init>(Landroid/view/View;IIZLJc1;)V

    iput-object v12, v2, Lst0;->e:LKc1;

    new-instance v9, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v9, v5}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v12, v9}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v9, v2, Lst0;->e:LKc1;

    if-nez v9, :cond_8

    goto :goto_3

    :cond_8
    invoke-virtual {v9, v4}, Landroid/widget/PopupWindow;->setTouchable(Z)V

    :goto_3
    iget-object v9, v2, Lst0;->e:LKc1;

    const/4 v10, 0x2

    if-nez v9, :cond_9

    goto :goto_5

    :cond_9
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, LWr2;->a:[I

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v13

    aget v12, v12, v13

    if-eq v12, v4, :cond_a

    if-eq v12, v10, :cond_a

    move v12, v5

    goto :goto_4

    :cond_a
    move v12, v4

    :goto_4
    xor-int/2addr v12, v4

    invoke-virtual {v9, v12}, Landroid/widget/PopupWindow;->setFocusable(Z)V

    :goto_5
    iget-object v9, v2, Lst0;->e:LKc1;

    if-nez v9, :cond_b

    goto :goto_6

    :cond_b
    invoke-virtual {v9, v5}, Landroid/widget/PopupWindow;->setClippingEnabled(Z)V

    :goto_6
    const/4 v9, 0x4

    const/4 v12, 0x3

    if-nez v7, :cond_10

    sget-object v7, Ltt0;->a:[I

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget v6, v7, v6

    if-eq v6, v4, :cond_f

    if-eq v6, v10, :cond_e

    if-eq v6, v12, :cond_d

    if-ne v6, v9, :cond_c

    goto :goto_7

    :cond_c
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_d
    :goto_7
    move v6, v4

    goto :goto_8

    :cond_e
    const/16 v6, 0x51

    goto :goto_8

    :cond_f
    const/16 v6, 0x31

    goto :goto_8

    :cond_10
    move v6, v5

    :goto_8
    iget-object v7, v2, Lst0;->b:Lct0;

    iget-boolean v7, v7, Lct0;->d:Z

    if-eqz v7, :cond_11

    const/16 v7, 0x3e8

    goto :goto_9

    :cond_11
    const/16 v7, 0x3eb

    :goto_9
    iget-object v14, v2, Lst0;->e:LKc1;

    invoke-static {v14}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v14, v7}, Landroid/widget/PopupWindow;->setWindowLayoutType(I)V

    iget-object v7, v2, Lst0;->e:LKc1;

    if-eqz v7, :cond_12

    iget-object v14, v2, Lst0;->f:Landroid/app/Activity;

    invoke-static {v14}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v14}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v14

    invoke-virtual {v14}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v14

    invoke-virtual {v14}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v14

    invoke-virtual {v7, v14, v6, v5, v5}, Landroid/widget/PopupWindow;->showAtLocation(Landroid/view/View;III)V

    :cond_12
    iget-object v6, v2, Lst0;->s:LZr2;

    if-eqz v6, :cond_17

    iget-object v6, v2, Lst0;->r:LAW;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v7, v2, Lst0;->q:Landroid/widget/RelativeLayout;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v6, v11}, Landroid/view/View;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    move-result-object v11

    check-cast v11, LHu;

    invoke-static {v11}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v14, Lvt0;

    invoke-direct {v14, v11, v2}, Lvt0;-><init>(LHu;Lst0;)V

    sget-object v15, Ltt0;->a:[I

    iget-object v8, v0, LAt0;->k:LVr2$c;

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    aget v8, v15, v8

    move-object/from16 v16, v6

    const-wide/high16 v5, 0x4020000000000000L    # 8.0

    move-object/from16 v18, v14

    const-wide v13, 0x3fb999999999999aL    # 0.1

    if-eq v8, v4, :cond_16

    if-eq v8, v10, :cond_15

    if-eq v8, v12, :cond_13

    if-eq v8, v9, :cond_13

    goto/16 :goto_b

    :cond_13
    sget-object v8, Lse1;->a:Lse1;

    new-instance v9, Lte1;

    invoke-direct {v9, v13, v14, v5, v6}, Lte1;-><init>(DD)V

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v19, Landroid/view/animation/ScaleAnimation;

    const/16 v26, 0x1

    const/high16 v27, 0x3f000000    # 0.5f

    const/16 v20, 0x0

    const/high16 v21, 0x3f800000    # 1.0f

    const/16 v22, 0x0

    const/high16 v23, 0x3f800000    # 1.0f

    const/16 v24, 0x1

    const/high16 v25, 0x3f000000    # 0.5f

    invoke-direct/range {v19 .. v27}, Landroid/view/animation/ScaleAnimation;-><init>(FFFFIFIF)V

    move-object/from16 v5, v19

    const/16 v6, 0x3e8

    int-to-long v10, v6

    invoke-virtual {v5, v10, v11}, Landroid/view/animation/Animation;->setDuration(J)V

    invoke-virtual {v5, v9}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    move-object/from16 v8, v18

    invoke-virtual {v5, v8}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    move-object/from16 v6, v16

    invoke-virtual {v6, v5}, Landroid/view/View;->setAnimation(Landroid/view/animation/Animation;)V

    iget-boolean v6, v2, Lst0;->d:Z

    if-eqz v6, :cond_14

    const/4 v6, 0x0

    goto :goto_a

    :cond_14
    sget v6, Lst0;->w:I

    :goto_a
    const/4 v8, 0x0

    const/4 v15, 0x0

    invoke-static {v7, v15, v6, v8}, Lst0;->b(Landroid/widget/RelativeLayout;IILut0;)Landroid/animation/ValueAnimator;

    move-result-object v6

    invoke-virtual {v5}, Landroid/view/animation/Animation;->start()V

    invoke-virtual {v6}, Landroid/animation/ValueAnimator;->start()V

    goto :goto_b

    :cond_15
    move-object/from16 v8, v18

    iget-object v7, v2, Lst0;->a:Landroid/webkit/WebView;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    move-result v7

    sget-object v9, Lse1;->a:Lse1;

    iget v10, v2, Lst0;->k:I

    add-int/2addr v7, v10

    int-to-float v7, v7

    new-instance v10, Lte1;

    invoke-direct {v10, v13, v14, v5, v6}, Lte1;-><init>(DD)V

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, Landroid/view/animation/TranslateAnimation;

    const/4 v6, 0x0

    invoke-direct {v5, v6, v6, v7, v6}, Landroid/view/animation/TranslateAnimation;-><init>(FFFF)V

    const/16 v6, 0x3e8

    int-to-long v6, v6

    invoke-virtual {v5, v6, v7}, Landroid/view/animation/Animation;->setDuration(J)V

    invoke-virtual {v5, v10}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    invoke-virtual {v5, v8}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    invoke-virtual {v11, v5}, Landroid/view/View;->setAnimation(Landroid/view/animation/Animation;)V

    invoke-virtual {v5}, Landroid/view/animation/Animation;->start()V

    goto :goto_b

    :cond_16
    move-object/from16 v8, v18

    iget-object v7, v2, Lst0;->a:Landroid/webkit/WebView;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    move-result v7

    sget-object v9, Lse1;->a:Lse1;

    neg-int v7, v7

    iget v10, v2, Lst0;->j:I

    sub-int/2addr v7, v10

    int-to-float v7, v7

    new-instance v10, Lte1;

    invoke-direct {v10, v13, v14, v5, v6}, Lte1;-><init>(DD)V

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, Landroid/view/animation/TranslateAnimation;

    const/4 v6, 0x0

    invoke-direct {v5, v6, v6, v7, v6}, Landroid/view/animation/TranslateAnimation;-><init>(FFFF)V

    const/16 v6, 0x3e8

    int-to-long v6, v6

    invoke-virtual {v5, v6, v7}, Landroid/view/animation/Animation;->setDuration(J)V

    invoke-virtual {v5, v10}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    invoke-virtual {v5, v8}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    invoke-virtual {v11, v5}, Landroid/view/View;->setAnimation(Landroid/view/animation/Animation;)V

    invoke-virtual {v5}, Landroid/view/animation/Animation;->start()V

    :cond_17
    :goto_b
    iput v4, v0, LAt0;->f:I

    invoke-static {v2, v0}, Lst0;->a(Lst0;LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_18

    return-object v1

    :cond_18
    :goto_c
    return-object v3
.end method
