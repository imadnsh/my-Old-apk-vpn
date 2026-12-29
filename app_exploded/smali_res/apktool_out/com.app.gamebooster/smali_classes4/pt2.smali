.class public final Lpt2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# instance fields
.field public final a:Lnt2;

.field public b:LQt2;


# direct methods
.method public constructor <init>(Landroid/view/View;Lnt2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lpt2;->a:Lnt2;

    sget-object p2, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p1}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object p1

    if-eqz p1, :cond_4

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x22

    if-lt p2, v0, :cond_0

    new-instance p2, LDt2;

    invoke-direct {p2, p1}, LDt2;-><init>(LQt2;)V

    goto :goto_0

    :cond_0
    const/16 v0, 0x1f

    if-lt p2, v0, :cond_1

    new-instance p2, LCt2;

    invoke-direct {p2, p1}, LCt2;-><init>(LQt2;)V

    goto :goto_0

    :cond_1
    const/16 v0, 0x1e

    if-lt p2, v0, :cond_2

    new-instance p2, LBt2;

    invoke-direct {p2, p1}, LBt2;-><init>(LQt2;)V

    goto :goto_0

    :cond_2
    const/16 v0, 0x1d

    if-lt p2, v0, :cond_3

    new-instance p2, LAt2;

    invoke-direct {p2, p1}, LAt2;-><init>(LQt2;)V

    goto :goto_0

    :cond_3
    new-instance p2, Lyt2;

    invoke-direct {p2, p1}, Lyt2;-><init>(LQt2;)V

    :goto_0
    invoke-virtual {p2}, LEt2;->b()LQt2;

    move-result-object p1

    goto :goto_1

    :cond_4
    const/4 p1, 0x0

    :goto_1
    iput-object p1, p0, Lpt2;->b:LQt2;

    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v3, p1

    invoke-virtual {v3}, Landroid/view/View;->isLaidOut()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static/range {p1 .. p2}, LQt2;->g(Landroid/view/View;Landroid/view/WindowInsets;)LQt2;

    move-result-object v1

    iput-object v1, v0, Lpt2;->b:LQt2;

    invoke-static/range {p1 .. p2}, Lqt2;->j(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object v1

    return-object v1

    :cond_0
    invoke-static/range {p1 .. p2}, LQt2;->g(Landroid/view/View;Landroid/view/WindowInsets;)LQt2;

    move-result-object v1

    iget-object v2, v1, LQt2;->a:LMt2;

    iget-object v4, v0, Lpt2;->b:LQt2;

    if-nez v4, :cond_1

    sget-object v4, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v3}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object v4

    iput-object v4, v0, Lpt2;->b:LQt2;

    :cond_1
    iget-object v4, v0, Lpt2;->b:LQt2;

    if-nez v4, :cond_2

    iput-object v1, v0, Lpt2;->b:LQt2;

    invoke-static/range {p1 .. p2}, Lqt2;->j(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object v1

    return-object v1

    :cond_2
    invoke-static {v3}, Lqt2;->k(Landroid/view/View;)Lnt2;

    move-result-object v4

    if-eqz v4, :cond_3

    iget-object v4, v4, Lnt2;->mDispachedInsets:LQt2;

    invoke-static {v4, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-static/range {p1 .. p2}, Lqt2;->j(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object v1

    return-object v1

    :cond_3
    const/4 v4, 0x1

    new-array v5, v4, [I

    new-array v6, v4, [I

    iget-object v7, v0, Lpt2;->b:LQt2;

    move v8, v4

    :goto_0
    const/16 v9, 0x200

    if-gt v8, v9, :cond_a

    invoke-virtual {v2, v8}, LMt2;->g(I)LSw0;

    move-result-object v9

    iget-object v11, v7, LQt2;->a:LMt2;

    invoke-virtual {v11, v8}, LMt2;->g(I)LSw0;

    move-result-object v11

    iget v12, v9, LSw0;->a:I

    iget v13, v9, LSw0;->d:I

    iget v14, v9, LSw0;->c:I

    iget v9, v9, LSw0;->b:I

    iget v15, v11, LSw0;->a:I

    iget v4, v11, LSw0;->d:I

    const/16 v16, 0x0

    iget v10, v11, LSw0;->c:I

    iget v11, v11, LSw0;->b:I

    if-gt v12, v15, :cond_5

    if-gt v9, v11, :cond_5

    if-gt v14, v10, :cond_5

    if-le v13, v4, :cond_4

    goto :goto_1

    :cond_4
    move-object/from16 v17, v5

    move/from16 v5, v16

    goto :goto_2

    :cond_5
    :goto_1
    move-object/from16 v17, v5

    const/4 v5, 0x1

    :goto_2
    if-lt v12, v15, :cond_7

    if-lt v9, v11, :cond_7

    if-lt v14, v10, :cond_7

    if-ge v13, v4, :cond_6

    goto :goto_3

    :cond_6
    move/from16 v4, v16

    goto :goto_4

    :cond_7
    :goto_3
    const/4 v4, 0x1

    :goto_4
    if-eq v5, v4, :cond_9

    if-eqz v5, :cond_8

    aget v4, v17, v16

    or-int/2addr v4, v8

    aput v4, v17, v16

    goto :goto_5

    :cond_8
    aget v4, v6, v16

    or-int/2addr v4, v8

    aput v4, v6, v16

    :cond_9
    :goto_5
    shl-int/lit8 v8, v8, 0x1

    move-object/from16 v5, v17

    const/4 v4, 0x1

    goto :goto_0

    :cond_a
    move-object/from16 v17, v5

    const/16 v16, 0x0

    aget v4, v17, v16

    aget v5, v6, v16

    or-int v6, v4, v5

    if-nez v6, :cond_b

    iput-object v1, v0, Lpt2;->b:LQt2;

    invoke-static/range {p1 .. p2}, Lqt2;->j(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object v1

    return-object v1

    :cond_b
    iget-object v7, v0, Lpt2;->b:LQt2;

    and-int/lit8 v8, v4, 0x8

    if-eqz v8, :cond_c

    sget-object v4, Lqt2;->e:Landroid/view/animation/PathInterpolator;

    goto :goto_6

    :cond_c
    and-int/lit8 v8, v5, 0x8

    if-eqz v8, :cond_d

    sget-object v4, Lqt2;->f:LP50;

    goto :goto_6

    :cond_d
    and-int/lit16 v4, v4, 0x207

    if-eqz v4, :cond_e

    sget-object v4, Lqt2;->g:Landroid/view/animation/DecelerateInterpolator;

    goto :goto_6

    :cond_e
    and-int/lit16 v4, v5, 0x207

    if-eqz v4, :cond_f

    sget-object v4, Lqt2;->h:Landroid/view/animation/AccelerateInterpolator;

    goto :goto_6

    :cond_f
    const/4 v4, 0x0

    :goto_6
    new-instance v5, Lut2;

    and-int/lit8 v8, v6, 0x8

    if-eqz v8, :cond_10

    const-wide/16 v8, 0xa0

    goto :goto_7

    :cond_10
    const-wide/16 v8, 0xfa

    :goto_7
    invoke-direct {v5, v6, v4, v8, v9}, Lut2;-><init>(ILandroid/view/animation/Interpolator;J)V

    iget-object v4, v5, Lut2;->a:Ltt2;

    const/4 v8, 0x0

    invoke-virtual {v4, v8}, Ltt2;->e(F)V

    const/4 v8, 0x2

    new-array v4, v8, [F

    fill-array-data v4, :array_0

    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v4

    iget-object v9, v5, Lut2;->a:Ltt2;

    invoke-virtual {v9}, Ltt2;->b()J

    move-result-wide v9

    invoke-virtual {v4, v9, v10}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    move-result-object v9

    invoke-virtual {v2, v6}, LMt2;->g(I)LSw0;

    move-result-object v2

    iget-object v4, v7, LQt2;->a:LMt2;

    invoke-virtual {v4, v6}, LMt2;->g(I)LSw0;

    move-result-object v4

    iget v10, v2, LSw0;->a:I

    iget v11, v4, LSw0;->a:I

    invoke-static {v10, v11}, Ljava/lang/Math;->min(II)I

    move-result v10

    iget v11, v2, LSw0;->b:I

    iget v12, v4, LSw0;->b:I

    invoke-static {v11, v12}, Ljava/lang/Math;->min(II)I

    move-result v13

    iget v14, v2, LSw0;->c:I

    iget v15, v4, LSw0;->c:I

    invoke-static {v14, v15}, Ljava/lang/Math;->min(II)I

    move-result v8

    move/from16 v17, v6

    iget v6, v2, LSw0;->d:I

    move-object/from16 v18, v7

    iget v7, v4, LSw0;->d:I

    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v10, v13, v8, v0}, LSw0;->c(IIII)LSw0;

    move-result-object v0

    iget v2, v2, LSw0;->a:I

    iget v4, v4, LSw0;->a:I

    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    invoke-static {v11, v12}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-static {v14, v15}, Ljava/lang/Math;->max(II)I

    move-result v8

    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    move-result v6

    invoke-static {v2, v4, v8, v6}, LSw0;->c(IIII)LSw0;

    move-result-object v2

    new-instance v7, Lmt2;

    invoke-direct {v7, v0, v2}, Lmt2;-><init>(LSw0;LSw0;)V

    move/from16 v0, v16

    invoke-static {v3, v5, v1, v0}, Lqt2;->g(Landroid/view/View;Lut2;LQt2;Z)V

    move-object v3, v1

    new-instance v1, Lot2;

    move-object/from16 v6, p1

    move-object v2, v5

    move/from16 v5, v17

    move-object/from16 v4, v18

    invoke-direct/range {v1 .. v6}, Lot2;-><init>(Lut2;LQt2;LQt2;ILandroid/view/View;)V

    move-object v0, v3

    move-object v3, v6

    invoke-virtual {v9, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    new-instance v1, LSd2;

    const/4 v4, 0x2

    invoke-direct {v1, v2, v3, v4}, LSd2;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    invoke-virtual {v9, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    new-instance v1, LMu;

    move-object v4, v2

    const/4 v2, 0x3

    move-object v5, v7

    const/4 v7, 0x0

    move-object v6, v9

    invoke-direct/range {v1 .. v7}, LMu;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    invoke-static {v3, v1}, Lqe1;->a(Landroid/view/View;Ljava/lang/Runnable;)V

    move-object/from16 v1, p0

    iput-object v0, v1, Lpt2;->b:LQt2;

    invoke-static/range {p1 .. p2}, Lqt2;->j(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object v0

    return-object v0

    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method
