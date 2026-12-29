.class public final LEA1;
.super Lcom/qmdeve/blurview/widget/BlurViewGroup;
.source "SourceFile"


# instance fields
.field public a:F

.field public b:I

.field public c:I

.field public d:F

.field public e:F

.field public f:F

.field public g:F

.field public h:F

.field public i:I

.field public j:F

.field public k:Ljava/lang/String;

.field public l:Z

.field public m:LeA1;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/high16 p1, 0x41200000    # 10.0f

    iput p1, p0, LEA1;->a:F

    const/4 p1, 0x5

    iput p1, p0, LEA1;->c:I

    const/high16 p1, -0x40800000    # -1.0f

    iput p1, p0, LEA1;->e:F

    iput p1, p0, LEA1;->f:F

    iput p1, p0, LEA1;->g:F

    iput p1, p0, LEA1;->h:F

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, LEA1;->j:F

    const-string p1, "blur"

    iput-object p1, p0, LEA1;->k:Ljava/lang/String;

    iget p1, p0, LEA1;->b:I

    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setClipToOutline(Z)V

    iget p1, p0, LEA1;->c:I

    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setBlurRounds(I)V

    const/high16 p1, 0x41000000    # 8.0f

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setDownsampleFactor(F)V

    return-void
.end method

.method public static a(LEA1;)V
    .locals 11

    const/4 v0, 0x0

    iput-object v0, p0, LEA1;->m:LeA1;

    const-string v1, ". Falling back to decor view."

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    :goto_0
    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "com.swmansion.rnscreens.Screen"

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    instance-of v3, v2, Landroid/view/ViewGroup;

    if-eqz v3, :cond_0

    check-cast v2, Landroid/view/ViewGroup;

    goto :goto_1

    :cond_0
    move-object v2, v0

    goto :goto_1

    :cond_1
    invoke-interface {v2}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    goto :goto_0

    :goto_1
    if-nez v2, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    :goto_2
    if-eqz v2, :cond_3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "com.facebook.react.ReactRootView"

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    instance-of v3, v2, Landroid/view/ViewGroup;

    if-eqz v3, :cond_3

    check-cast v2, Landroid/view/ViewGroup;

    goto :goto_3

    :cond_2
    invoke-interface {v2}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    goto :goto_2

    :cond_3
    move-object v2, v0

    :cond_4
    :goto_3
    const-string v3, "ReactNativeBlurView"

    const/4 v4, 0x1

    if-nez v2, :cond_5

    goto/16 :goto_8

    :cond_5
    :try_start_0
    const-class v5, Lcom/qmdeve/blurview/widget/BlurViewGroup;

    const-string v6, "mBaseBlurViewGroup"

    invoke-virtual {v5, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v5, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_6

    goto/16 :goto_8

    :cond_6
    const-class v6, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;

    const-string v7, "mDecorView"

    invoke-virtual {v6, v7}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    invoke-virtual {v7, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v7, v5}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    instance-of v9, v8, Landroid/view/View;

    if-eqz v9, :cond_7

    check-cast v8, Landroid/view/View;

    goto :goto_4

    :catch_0
    move-exception v0

    goto :goto_6

    :catch_1
    move-exception v0

    goto/16 :goto_7

    :cond_7
    move-object v8, v0

    :goto_4
    const-string v9, "preDrawListener"

    invoke-virtual {v6, v9}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    invoke-virtual {v9, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v9, v5}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    instance-of v10, v9, Landroid/view/ViewTreeObserver$OnPreDrawListener;

    if-eqz v10, :cond_8

    move-object v0, v9

    check-cast v0, Landroid/view/ViewTreeObserver$OnPreDrawListener;

    :cond_8
    if-nez v8, :cond_9

    const-string v9, "swapBlurRootToScreenAncestor: oldDecorView is null, skipping swap \u2013 falling back to decor view"

    invoke-static {v3, v9}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_9
    if-nez v0, :cond_a

    const-string v9, "swapBlurRootToScreenAncestor: preDrawListener is null, skipping swap \u2013 falling back to decor view"

    invoke-static {v3, v9}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_a
    if-eqz v0, :cond_b

    if-eqz v8, :cond_b

    :try_start_1
    invoke-virtual {v8}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v8

    invoke-virtual {v8, v0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_5

    :catch_2
    move-exception v8

    :try_start_2
    invoke-virtual {v8}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_5
    invoke-virtual {v7, v5, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v7

    invoke-virtual {v7, v0}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    const-string v0, "mDifferentRoot"

    invoke-virtual {v6, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v2}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v7

    invoke-static {v2, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    xor-int/2addr v2, v4

    invoke-virtual {v0, v5, v2}, Ljava/lang/reflect/Field;->setBoolean(Ljava/lang/Object;Z)V

    const-string v0, "mForceRedraw"

    invoke-virtual {v6, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v0, v5, v4}, Ljava/lang/reflect/Field;->setBoolean(Ljava/lang/Object;Z)V
    :try_end_2
    .catch Ljava/lang/NoSuchFieldException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_8

    :goto_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v5, "Failed to swap blur root: "

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_8

    :goto_7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v5, "Reflection failed - QmBlurView field not found: "

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_b
    :goto_8
    iget-boolean v0, p0, LEA1;->l:Z

    if-eqz v0, :cond_c

    goto :goto_9

    :cond_c
    :try_start_3
    iget v0, p0, LEA1;->a:F

    invoke-super {p0, v0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setBlurRadius(F)V

    iget v0, p0, LEA1;->b:I

    invoke-super {p0, v0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setOverlayColor(I)V

    invoke-virtual {p0}, LEA1;->c()V

    iput-boolean v4, p0, LEA1;->l:Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_9

    :catch_3
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to initialize blur view: "

    invoke-static {v1, v0, v3, p0}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :goto_9
    return-void
.end method


# virtual methods
.method public final b(F)F
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v1, p1, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p1

    return p1
.end method

.method public final c()V
    .locals 7

    :try_start_0
    iget v0, p0, LEA1;->d:F

    invoke-virtual {p0, v0}, LEA1;->b(F)F

    move-result v0

    iget v1, p0, LEA1;->e:F

    const/4 v2, 0x0

    cmpl-float v3, v1, v2

    if-ltz v3, :cond_0

    invoke-virtual {p0, v1}, LEA1;->b(F)F

    move-result v1

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_5

    :cond_0
    move v1, v0

    :goto_0
    iget v3, p0, LEA1;->f:F

    cmpl-float v4, v3, v2

    if-ltz v4, :cond_1

    invoke-virtual {p0, v3}, LEA1;->b(F)F

    move-result v3

    goto :goto_1

    :cond_1
    move v3, v0

    :goto_1
    iget v4, p0, LEA1;->g:F

    cmpl-float v5, v4, v2

    if-ltz v5, :cond_2

    invoke-virtual {p0, v4}, LEA1;->b(F)F

    move-result v4

    move v5, v4

    goto :goto_2

    :cond_2
    move v5, v0

    :goto_2
    iget v4, p0, LEA1;->h:F

    cmpl-float v2, v4, v2

    if-ltz v2, :cond_3

    invoke-virtual {p0, v4}, LEA1;->b(F)F

    move-result v2

    move v4, v2

    goto :goto_3

    :cond_3
    move v4, v0

    :goto_3
    invoke-super {p0, v0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setCornerRadius(F)V

    invoke-super {p0, v1}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setTopLeftCornerRadius(F)V

    invoke-super {p0, v3}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setTopRightCornerRadius(F)V

    invoke-super {p0, v5}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setBottomLeftCornerRadius(F)V

    invoke-super {p0, v4}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setBottomRightCornerRadius(F)V

    cmpg-float v0, v1, v3

    if-nez v0, :cond_4

    cmpg-float v0, v3, v5

    if-nez v0, :cond_4

    cmpg-float v0, v5, v4

    if-nez v0, :cond_4

    new-instance v0, LCA1;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LCA1;-><init>(FI)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    goto :goto_4

    :cond_4
    move v2, v1

    new-instance v1, LDA1;

    const/4 v6, 0x0

    invoke-direct/range {v1 .. v6}, LDA1;-><init>(FFFFI)V

    invoke-virtual {p0, v1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    :goto_4
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/view/View;->setClipToOutline(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to update corner radius: "

    const-string v3, "ReactNativeBlurView"

    invoke-static {v2, v1, v3, v0}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method

.method public final checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    instance-of p1, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    return p1
.end method

.method public final d()V
    .locals 4

    iget-object v0, p0, LEA1;->k:Ljava/lang/String;

    const-string v1, "liquidGlass"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :try_start_0
    iget v0, p0, LEA1;->j:F

    const/16 v1, 0xff

    int-to-float v1, v1

    mul-float/2addr v0, v1

    float-to-int v0, v0

    iget v1, p0, LEA1;->i:I

    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    move-result v1

    iget v2, p0, LEA1;->i:I

    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    move-result v2

    iget v3, p0, LEA1;->i:I

    invoke-static {v3}, Landroid/graphics/Color;->blue(I)I

    move-result v3

    invoke-static {v0, v1, v2, v3}, Landroid/graphics/Color;->argb(IIII)I

    move-result v0

    invoke-super {p0, v0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setOverlayColor(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to update glass effect: "

    const-string v3, "ReactNativeBlurView"

    invoke-static {v2, v1, v3, v0}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_0
    return-void
.end method

.method public final bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    invoke-virtual {p0}, LEA1;->generateDefaultLayoutParams()Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    move-result-object v0

    return-object v0
.end method

.method public final generateDefaultLayoutParams()Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;
    .locals 2

    .line 2
    new-instance v0, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    const/4 v1, -0x1

    invoke-direct {v0, v1, v1}, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;-><init>(II)V

    return-object v0
.end method

.method public final bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LEA1;->generateLayoutParams(Landroid/util/AttributeSet;)Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public final generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 3
    new-instance v0, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-direct {v0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public final generateLayoutParams(Landroid/util/AttributeSet;)Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;
    .locals 2

    .line 2
    new-instance v0, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public final onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->onAttachedToWindow()V

    iget-boolean v0, p0, LEA1;->l:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, LeA1;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LeA1;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LEA1;->m:LeA1;

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    invoke-super {p0}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->onDetachedFromWindow()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LEA1;->l:Z

    iget-object v0, p0, LEA1;->m:LeA1;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LEA1;->m:LeA1;

    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final onMeasure(II)V
    .locals 0

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void
.end method

.method public final setBlurAmount(F)V
    .locals 3

    const/4 v0, 0x0

    const/high16 v1, 0x42c80000    # 100.0f

    invoke-static {p1, v0, v1}, Lfk0;->q(FFF)F

    move-result p1

    div-float/2addr p1, v1

    mul-float/2addr p1, v1

    iput p1, p0, LEA1;->a:F

    :try_start_0
    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setBlurRadius(F)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to set blur radius: "

    const-string v2, "ReactNativeBlurView"

    invoke-static {v1, v0, v2, p1}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method

.method public final setBlurType(Ljava/lang/String;)V
    .locals 3

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lip;->b:LV81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LV81;->h(Ljava/lang/String;)Lip;

    move-result-object p1

    iget v0, p1, Lip;->a:I

    iput v0, p0, LEA1;->b:I

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    :try_start_0
    iget p1, p0, LEA1;->b:I

    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    iget p1, p0, LEA1;->b:I

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setOverlayColor(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to set overlay color: "

    const-string v2, "ReactNativeBlurView"

    invoke-static {v1, v0, v2, p1}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method

.method public final setBorderBottomLeftRadius(F)V
    .locals 0

    iput p1, p0, LEA1;->g:F

    invoke-virtual {p0}, LEA1;->c()V

    return-void
.end method

.method public final setBorderBottomRightRadius(F)V
    .locals 0

    iput p1, p0, LEA1;->h:F

    invoke-virtual {p0}, LEA1;->c()V

    return-void
.end method

.method public final setBorderRadius(F)V
    .locals 0

    iput p1, p0, LEA1;->d:F

    invoke-virtual {p0}, LEA1;->c()V

    return-void
.end method

.method public final setBorderTopLeftRadius(F)V
    .locals 0

    iput p1, p0, LEA1;->e:F

    invoke-virtual {p0}, LEA1;->c()V

    return-void
.end method

.method public final setBorderTopRightRadius(F)V
    .locals 0

    iput p1, p0, LEA1;->f:F

    invoke-virtual {p0}, LEA1;->c()V

    return-void
.end method

.method public final setGlassOpacity(F)V
    .locals 2

    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {p1, v0, v1}, Lfk0;->q(FFF)F

    move-result p1

    iput p1, p0, LEA1;->j:F

    invoke-virtual {p0}, LEA1;->d()V

    return-void
.end method

.method public final setGlassTintColor(Ljava/lang/Integer;)V
    .locals 0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput p1, p0, LEA1;->i:I

    invoke-virtual {p0}, LEA1;->d()V

    return-void
.end method

.method public final setGlassType(Ljava/lang/String;)V
    .locals 1

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LEA1;->d()V

    return-void
.end method

.method public final setIsInteractive(Z)V
    .locals 0

    return-void
.end method

.method public final setRounds(I)V
    .locals 3

    const/4 v0, 0x1

    const/16 v1, 0xf

    invoke-static {p1, v0, v1}, Lfk0;->r(III)I

    move-result p1

    iput p1, p0, LEA1;->c:I

    :try_start_0
    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setBlurRounds(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to set blur rounds: "

    const-string v2, "ReactNativeBlurView"

    invoke-static {v1, v0, v2, p1}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method

.method public final setType(Ljava/lang/String;)V
    .locals 3

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LEA1;->k:Ljava/lang/String;

    const-string v0, "liquidGlass"

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LEA1;->d()V

    return-void

    :cond_0
    const-string v0, "blur"

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    :try_start_0
    iget p1, p0, LEA1;->b:I

    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    iget p1, p0, LEA1;->b:I

    invoke-super {p0, p1}, Lcom/qmdeve/blurview/widget/BlurViewGroup;->setOverlayColor(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to restore blur overlay: "

    const-string v2, "ReactNativeBlurView"

    invoke-static {v1, v0, v2, p1}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_1
    return-void
.end method
