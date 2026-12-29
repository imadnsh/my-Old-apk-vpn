.class public final LzG0;
.super LTC1;
.source "SourceFile"


# instance fields
.field public final a:LS92;

.field public b:Z

.field public c:F

.field public d:F

.field public e:I

.field public f:I

.field public g:I

.field public h:Lpz0;

.field public i:Z

.field public j:Z

.field public final k:Landroid/graphics/Rect;

.field public final l:LjG0;

.field public m:Landroid/view/VelocityTracker;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 1

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LzG0;->a:LS92;

    new-instance p1, Lpz0;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Lpz0;-><init>(I)V

    iput-object p1, p0, LzG0;->h:Lpz0;

    const/4 p1, 0x1

    iput-boolean p1, p0, LzG0;->j:Z

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, LzG0;->k:Landroid/graphics/Rect;

    new-instance p1, LjG0;

    invoke-direct {p1}, LjG0;-><init>()V

    iput-object p1, p0, LzG0;->l:LjG0;

    return-void
.end method

.method private final getWindowHeight()I
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_1

    iget-object v0, p0, LzG0;->a:LS92;

    iget-object v0, v0, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, LS2;->k(Landroid/view/WindowManager;)Landroid/view/WindowMetrics;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-static {v0}, LpA2;->d(Landroid/view/WindowMetrics;)Landroid/graphics/Rect;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method


# virtual methods
.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 14

    iget-object v0, p0, LzG0;->m:Landroid/view/VelocityTracker;

    if-nez v0, :cond_0

    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v0

    iput-object v0, p0, LzG0;->m:Landroid/view/VelocityTracker;

    :cond_0
    const/4 v0, 0x0

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_0

    :cond_1
    move-object v1, v0

    :goto_0
    iget-object v2, p0, LzG0;->k:Landroid/graphics/Rect;

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-nez v3, :cond_4

    iget-object v0, p0, LzG0;->m:Landroid/view/VelocityTracker;

    if-eqz v0, :cond_3

    invoke-virtual {v0, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iput v0, p0, LzG0;->c:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    iput v0, p0, LzG0;->d:F

    invoke-static {p0, v2}, Lth0;->m(LzG0;Landroid/graphics/Rect;)V

    iget v0, v2, Landroid/graphics/Rect;->top:I

    iput v0, p0, LzG0;->e:I

    goto/16 :goto_b

    :cond_4
    :goto_1
    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v5, p0, LzG0;->l:LjG0;

    const/4 v6, 0x1

    if-nez v1, :cond_5

    goto/16 :goto_6

    :cond_5
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v7

    const/4 v8, 0x2

    if-ne v7, v8, :cond_11

    invoke-static {p0, v2}, Lth0;->m(LzG0;Landroid/graphics/Rect;)V

    iget v1, v2, Landroid/graphics/Rect;->top:I

    iget v7, p0, LzG0;->e:I

    sub-int/2addr v1, v7

    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object v7

    int-to-float v1, v1

    invoke-virtual {v7, v3, v1}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    iget-object v1, p0, LzG0;->m:Landroid/view/VelocityTracker;

    if-eqz v1, :cond_6

    invoke-virtual {v1, v7}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    :cond_6
    invoke-virtual {v7}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    iget v8, p0, LzG0;->c:F

    sub-float/2addr v1, v8

    invoke-virtual {v7}, Landroid/view/MotionEvent;->getY()F

    move-result v7

    iget v8, p0, LzG0;->d:F

    sub-float/2addr v7, v8

    iget-boolean v8, p0, LzG0;->b:Z

    if-nez v8, :cond_8

    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    move-result v8

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    cmpl-float v1, v8, v1

    if-lez v1, :cond_7

    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    invoke-static {v8}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v8

    invoke-virtual {v8}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result v8

    int-to-float v8, v8

    cmpl-float v1, v1, v8

    if-ltz v1, :cond_7

    move v1, v6

    goto :goto_2

    :cond_7
    move v1, v4

    :goto_2
    iput-boolean v1, p0, LzG0;->b:Z

    :cond_8
    iget-boolean v1, p0, LzG0;->b:Z

    if-eqz v1, :cond_24

    iget-object v1, v5, LjG0;->b:Ljava/lang/Object;

    check-cast v1, Lxt2;

    if-eqz v1, :cond_b

    iget v0, p0, LzG0;->f:I

    if-nez v0, :cond_9

    invoke-virtual {v5}, LjG0;->t()I

    move-result v0

    iput v0, p0, LzG0;->f:I

    :cond_9
    iget-object v0, p0, LzG0;->h:Lpz0;

    invoke-static {v7}, Lfk0;->l0(F)I

    move-result v1

    invoke-direct {p0}, LzG0;->getWindowHeight()I

    move-result v3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v4

    float-to-int v4, v4

    sub-int/2addr v3, v4

    invoke-virtual {v5}, LjG0;->t()I

    move-result v4

    iget v7, p0, LzG0;->g:I

    invoke-virtual {v0, v1, v3, v4, v7}, Lpz0;->a(IIII)I

    move-result v0

    if-eqz v0, :cond_10

    iget-object v1, v5, LjG0;->b:Ljava/lang/Object;

    check-cast v1, Lxt2;

    if-eqz v1, :cond_a

    sput-boolean v6, LGa2;->k:Z

    invoke-virtual {v1}, Lxt2;->b()LSw0;

    move-result-object v1

    iget v1, v1, LSw0;->d:I

    sub-int/2addr v1, v0

    invoke-virtual {v5, v1}, LjG0;->v(I)I

    goto :goto_5

    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Current WindowInsetsAnimationController is null.This should only be called if isAnimationInProgress() returns true"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    iget-object v1, v5, LjG0;->c:Ljava/lang/Object;

    check-cast v1, Landroid/os/CancellationSignal;

    if-eqz v1, :cond_c

    goto :goto_5

    :cond_c
    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p0}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object v1

    iget-object v8, p0, LzG0;->h:Lpz0;

    invoke-static {v7}, Lfk0;->l0(F)I

    move-result v9

    invoke-direct {p0}, LzG0;->getWindowHeight()I

    move-result v10

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v11

    float-to-int v11, v11

    sub-int/2addr v10, v11

    const/16 v11, 0x8

    if-eqz v1, :cond_d

    iget-object v12, v1, LQt2;->a:LMt2;

    invoke-virtual {v12, v11}, LMt2;->g(I)LSw0;

    move-result-object v12

    if-eqz v12, :cond_d

    iget v12, v12, LSw0;->d:I

    goto :goto_3

    :cond_d
    move v12, v4

    :goto_3
    iget v13, p0, LzG0;->g:I

    invoke-virtual {v8, v9, v10, v12, v13}, Lpz0;->a(IIII)I

    move-result v8

    if-eqz v8, :cond_10

    if-eqz v1, :cond_e

    iget-object v1, v1, LQt2;->a:LMt2;

    invoke-virtual {v1, v11}, LMt2;->q(I)Z

    move-result v1

    if-ne v1, v6, :cond_e

    move v4, v6

    :cond_e
    cmpg-float v1, v7, v3

    if-gez v1, :cond_f

    if-nez v4, :cond_10

    iget-boolean v1, p0, LzG0;->i:Z

    if-eqz v1, :cond_10

    goto :goto_4

    :cond_f
    cmpl-float v1, v7, v3

    if-lez v1, :cond_10

    if-eqz v4, :cond_10

    iget-boolean v1, p0, LzG0;->j:Z

    if-eqz v1, :cond_10

    :goto_4
    invoke-virtual {v5, p0, v0}, LjG0;->G(Landroid/view/View;LqG0;)V

    :cond_10
    :goto_5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    iput v0, p0, LzG0;->d:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iput v0, p0, LzG0;->c:F

    iget v0, v2, Landroid/graphics/Rect;->top:I

    iput v0, p0, LzG0;->e:I

    goto/16 :goto_b

    :cond_11
    :goto_6
    if-nez v1, :cond_12

    goto/16 :goto_a

    :cond_12
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v2, v6, :cond_1f

    iget-object v1, p0, LzG0;->m:Landroid/view/VelocityTracker;

    if-eqz v1, :cond_13

    invoke-virtual {v1, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    :cond_13
    iget-object v1, p0, LzG0;->m:Landroid/view/VelocityTracker;

    if-eqz v1, :cond_14

    const/16 v2, 0x1f4

    invoke-virtual {v1, v2}, Landroid/view/VelocityTracker;->computeCurrentVelocity(I)V

    :cond_14
    iget-object v1, p0, LzG0;->m:Landroid/view/VelocityTracker;

    if-eqz v1, :cond_15

    invoke-virtual {v1}, Landroid/view/VelocityTracker;->getYVelocity()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    goto :goto_7

    :cond_15
    move-object v1, v0

    :goto_7
    iget-object v2, v5, LjG0;->b:Ljava/lang/Object;

    check-cast v2, Lxt2;

    if-eqz v2, :cond_17

    iget v2, p0, LzG0;->f:I

    invoke-virtual {v5}, LjG0;->t()I

    move-result v7

    if-eq v2, v7, :cond_16

    goto :goto_8

    :cond_16
    move-object v1, v0

    :cond_17
    :goto_8
    iget-object v2, v5, LjG0;->b:Ljava/lang/Object;

    check-cast v2, Lxt2;

    if-nez v2, :cond_18

    iget-object v0, v5, LjG0;->c:Ljava/lang/Object;

    check-cast v0, Landroid/os/CancellationSignal;

    if-eqz v0, :cond_1e

    invoke-virtual {v0}, Landroid/os/CancellationSignal;->cancel()V

    goto :goto_9

    :cond_18
    iget-object v7, v2, Lxt2;->a:LQ22;

    sput-boolean v4, LGa2;->k:Z

    invoke-virtual {v2}, Lxt2;->b()LSw0;

    move-result-object v8

    iget v8, v8, LSw0;->d:I

    iget-object v9, v7, LQ22;->a:Ljava/lang/Object;

    check-cast v9, Landroid/view/WindowInsetsAnimationController;

    invoke-static {v9}, LwX1;->g(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    move-result-object v9

    invoke-static {v9}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object v9

    iget v9, v9, LSw0;->d:I

    iget-object v10, v7, LQ22;->a:Ljava/lang/Object;

    check-cast v10, Landroid/view/WindowInsetsAnimationController;

    invoke-static {v10}, Lwt2;->e(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    move-result-object v10

    invoke-static {v10}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object v10

    iget v10, v10, LSw0;->d:I

    if-eqz v1, :cond_1a

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v0

    cmpg-float v0, v0, v3

    if-gez v0, :cond_19

    move v4, v6

    :cond_19
    invoke-virtual {v5, v4, v1}, LjG0;->m(ZLjava/lang/Float;)V

    goto :goto_9

    :cond_1a
    if-ne v8, v9, :cond_1b

    invoke-virtual {v2, v6}, Lxt2;->a(Z)V

    goto :goto_9

    :cond_1b
    if-ne v8, v10, :cond_1c

    invoke-virtual {v2, v4}, Lxt2;->a(Z)V

    goto :goto_9

    :cond_1c
    iget-object v1, v7, LQ22;->a:Ljava/lang/Object;

    check-cast v1, Landroid/view/WindowInsetsAnimationController;

    invoke-static {v1}, LwX1;->b(Landroid/view/WindowInsetsAnimationController;)F

    move-result v1

    const v2, 0x3e19999a    # 0.15f

    cmpl-float v1, v1, v2

    if-ltz v1, :cond_1d

    iget-boolean v1, v5, LjG0;->a:Z

    xor-int/2addr v1, v6

    invoke-virtual {v5, v1, v0}, LjG0;->m(ZLjava/lang/Float;)V

    goto :goto_9

    :cond_1d
    iget-boolean v1, v5, LjG0;->a:Z

    invoke-virtual {v5, v1, v0}, LjG0;->m(ZLjava/lang/Float;)V

    :cond_1e
    :goto_9
    invoke-virtual {p0}, LzG0;->i()V

    goto :goto_b

    :cond_1f
    :goto_a
    if-nez v1, :cond_20

    goto :goto_b

    :cond_20
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, 0x3

    if-ne v0, v1, :cond_24

    iget-object v0, v5, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lxt2;

    if-eqz v0, :cond_21

    iget-boolean v1, v5, LjG0;->a:Z

    invoke-virtual {v0, v1}, Lxt2;->a(Z)V

    :cond_21
    iget-object v0, v5, LjG0;->c:Ljava/lang/Object;

    check-cast v0, Landroid/os/CancellationSignal;

    if-eqz v0, :cond_22

    invoke-virtual {v0}, Landroid/os/CancellationSignal;->cancel()V

    :cond_22
    iget-object v0, v5, LjG0;->f:Ljava/lang/Object;

    check-cast v0, LJY1;

    if-eqz v0, :cond_23

    invoke-virtual {v0}, LJY1;->b()V

    :cond_23
    invoke-virtual {v5}, LjG0;->B()V

    invoke-virtual {p0}, LzG0;->i()V

    :cond_24
    :goto_b
    invoke-super {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final i()V
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, LzG0;->b:Z

    const/4 v1, 0x0

    iput v1, p0, LzG0;->c:F

    iput v1, p0, LzG0;->d:F

    iput v0, p0, LzG0;->e:I

    iput v0, p0, LzG0;->f:I

    iget-object v0, p0, LzG0;->k:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->setEmpty()V

    iget-object v0, p0, LzG0;->m:Landroid/view/VelocityTracker;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LzG0;->m:Landroid/view/VelocityTracker;

    return-void
.end method

.method public final setInterpolator(Ljava/lang/String;)V
    .locals 1

    const-string v0, "interpolator"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LAG0;->a:Ljava/lang/Object;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lpz0;

    if-nez p1, :cond_0

    new-instance p1, Lpz0;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Lpz0;-><init>(I)V

    :cond_0
    iput-object p1, p0, LzG0;->h:Lpz0;

    return-void
.end method

.method public final setOffset(D)V
    .locals 0

    double-to-float p1, p1

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, p2

    float-to-double p1, p1

    double-to-int p1, p1

    iput p1, p0, LzG0;->g:I

    return-void
.end method

.method public final setScrollKeyboardOffScreenWhenVisible(Z)V
    .locals 0

    iput-boolean p1, p0, LzG0;->j:Z

    return-void
.end method

.method public final setScrollKeyboardOnScreenWhenNotVisible(Z)V
    .locals 0

    iput-boolean p1, p0, LzG0;->i:Z

    return-void
.end method
