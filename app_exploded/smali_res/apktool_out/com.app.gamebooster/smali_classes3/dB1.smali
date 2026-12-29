.class public final LdB1;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# static fields
.field public static final q:[F

.field public static final r:[I


# instance fields
.field public a:Lcom/qmdeve/blurview/widget/BlurView;

.field public b:F

.field public c:F

.field public d:F

.field public e:F

.field public f:F

.field public final g:Landroid/graphics/Paint;

.field public h:F

.field public i:F

.field public j:I

.field public k:I

.field public l:Ljava/lang/String;

.field public m:F

.field public n:Z

.field public o:LcB1;

.field public p:LcB1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    const/4 v0, 0x7

    new-array v1, v0, [F

    fill-array-data v1, :array_0

    sput-object v1, LdB1;->q:[F

    new-array v1, v0, [F

    fill-array-data v1, :array_1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_0

    aget v4, v1, v3

    const/high16 v5, 0x437f0000    # 255.0f

    mul-float/2addr v4, v5

    invoke-static {v4}, Lfk0;->l0(F)I

    move-result v4

    const/16 v5, 0xff

    invoke-static {v4, v5, v5, v5}, Landroid/graphics/Color;->argb(IIII)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    invoke-static {v2}, Ltz;->t1(Ljava/util/ArrayList;)[I

    move-result-object v0

    sput-object v0, LdB1;->r:[I

    return-void

    nop

    :array_0
    .array-data 4
        0x0
        0x3e19999a    # 0.15f
        0x3e99999a    # 0.3f
        0x3ee66666    # 0.45f
        0x3f19999a    # 0.6f
        0x3f400000    # 0.75f
        0x3f800000    # 1.0f
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x3da3d70a    # 0.08f
        0x3e99999a    # 0.3f
        0x3f051eb8    # 0.52f
        0x3f400000    # 0.75f
        0x3f666666    # 0.9f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public constructor <init>(LS92;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    const/high16 p1, -0x40800000    # -1.0f

    iput p1, p0, LdB1;->c:F

    iput p1, p0, LdB1;->d:F

    iput p1, p0, LdB1;->e:F

    iput p1, p0, LdB1;->f:F

    new-instance p1, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, LdB1;->g:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/PorterDuffXfermode;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v0, v1}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    const/high16 v1, 0x41200000    # 10.0f

    iput v1, p0, LdB1;->h:F

    iput v1, p0, LdB1;->i:F

    const/4 v1, 0x5

    iput v1, p0, LdB1;->j:I

    const-string v1, "topToBottom"

    iput-object v1, p0, LdB1;->l:Ljava/lang/String;

    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setWillNotDraw(Z)V

    iget p1, p0, LdB1;->k:I

    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    invoke-virtual {p0}, LdB1;->d()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget v0, p0, LdB1;->h:F

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    const-string v2, "ReactNativeProgressiveBlur"

    if-nez v1, :cond_1

    invoke-static {v0}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    const/high16 v3, 0x42c80000    # 100.0f

    invoke-static {v0, v1, v3}, Lfk0;->q(FFF)F

    move-result v0

    div-float/2addr v0, v3

    mul-float/2addr v0, v3

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Invalid blur amount: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ", using default"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    const/high16 v0, 0x41200000    # 10.0f

    :goto_1
    iget-object v1, p0, LdB1;->l:Ljava/lang/String;

    const-string v3, "center"

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const v1, 0x3eb33333    # 0.35f

    mul-float/2addr v0, v1

    :cond_2
    iput v0, p0, LdB1;->i:F

    :try_start_0
    iget-object v1, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    if-eqz v1, :cond_3

    invoke-virtual {v1, v0}, Lcom/qmdeve/blurview/base/BaseBlurView;->setBlurRadius(F)V

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_3

    :cond_3
    :goto_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Failed to set blur radius: "

    invoke-static {v3, v1, v2, v0}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method

.method public final b()V
    .locals 5

    const/4 v0, 0x0

    iput-boolean v0, p0, LdB1;->n:Z

    iget-object v1, p0, LdB1;->o:LcB1;

    if-eqz v1, :cond_0

    invoke-virtual {p0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_0
    const/4 v1, 0x0

    iput-object v1, p0, LdB1;->o:LcB1;

    iget-object v2, p0, LdB1;->p:LcB1;

    if-eqz v2, :cond_1

    iget-object v3, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    if-eqz v3, :cond_1

    invoke-virtual {v3, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_1
    iput-object v1, p0, LdB1;->p:LcB1;

    iget-object v2, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    if-eqz v2, :cond_3

    iget-object v3, v2, Lcom/qmdeve/blurview/base/BaseBlurView;->preDrawListener:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    iget-object v4, v2, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    if-eqz v3, :cond_2

    if-eqz v4, :cond_2

    :try_start_0
    invoke-virtual {v4}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v4

    invoke-virtual {v4, v3}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v3

    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_2
    :goto_0
    iput-object v1, v2, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    iput-boolean v0, v2, Lcom/qmdeve/blurview/base/BaseBlurView;->mDifferentRoot:Z

    :cond_3
    return-void
.end method

.method public final c(F)F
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

.method public final d()V
    .locals 4

    iget-boolean v0, p0, LdB1;->n:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    :try_start_0
    iget-object v0, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    if-nez v0, :cond_1

    new-instance v0, Lcom/qmdeve/blurview/widget/BlurView;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/qmdeve/blurview/widget/BlurView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/high16 v1, 0x41000000    # 8.0f

    invoke-virtual {v0, v1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setDownsampleFactor(F)V

    iget v1, p0, LdB1;->j:I

    invoke-virtual {v0, v1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setBlurRounds(I)V

    iput-object v0, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    if-eqz v0, :cond_2

    iget v1, p0, LdB1;->i:F

    invoke-virtual {v0, v1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setBlurRadius(F)V

    iget v1, p0, LdB1;->k:I

    invoke-virtual {v0, v1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setOverlayColor(I)V

    iget v1, p0, LdB1;->k:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    :cond_2
    new-instance v0, LcB1;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LcB1;-><init>(LdB1;I)V

    iput-object v0, p0, LdB1;->p:LcB1;

    iget-object v1, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    if-eqz v1, :cond_3

    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_3
    const/4 v0, 0x1

    iput-boolean v0, p0, LdB1;->n:Z

    invoke-virtual {p0}, LdB1;->f()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to initialize progressive blur view: "

    const-string v3, "ReactNativeProgressiveBlur"

    invoke-static {v2, v1, v3, v0}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 8

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    if-lez v1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    if-lez v1, :cond_1

    if-nez v0, :cond_2

    :cond_1
    move-object v1, p1

    goto :goto_2

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v5, v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v6, v1

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p1

    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    move-result p1

    move-object v1, v2

    invoke-virtual {p0}, Landroid/view/View;->getDrawingTime()J

    move-result-wide v2

    invoke-virtual {p0, v1, v0, v2, v3}, Landroid/view/ViewGroup;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v4, v2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v5, v2

    iget-object v6, p0, LdB1;->g:Landroid/graphics/Paint;

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    invoke-virtual {v1, p1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, p1, :cond_4

    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    if-eq v3, v0, :cond_3

    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    move-result v4

    if-nez v4, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->getDrawingTime()J

    move-result-wide v4

    invoke-virtual {p0, v1, v3, v4, v5}, Landroid/view/ViewGroup;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_4
    :goto_1
    return-void

    :goto_2
    invoke-super {p0, v1}, Landroid/view/View;->dispatchDraw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public final e()V
    .locals 9

    iget v0, p0, LdB1;->b:F

    invoke-virtual {p0, v0}, LdB1;->c(F)F

    move-result v0

    iget v1, p0, LdB1;->c:F

    const/4 v2, 0x0

    cmpl-float v3, v1, v2

    if-ltz v3, :cond_0

    invoke-virtual {p0, v1}, LdB1;->c(F)F

    move-result v1

    move v4, v1

    goto :goto_0

    :cond_0
    move v4, v0

    :goto_0
    iget v1, p0, LdB1;->d:F

    cmpl-float v3, v1, v2

    if-ltz v3, :cond_1

    invoke-virtual {p0, v1}, LdB1;->c(F)F

    move-result v1

    move v5, v1

    goto :goto_1

    :cond_1
    move v5, v0

    :goto_1
    iget v1, p0, LdB1;->e:F

    cmpl-float v3, v1, v2

    if-ltz v3, :cond_2

    invoke-virtual {p0, v1}, LdB1;->c(F)F

    move-result v1

    move v7, v1

    goto :goto_2

    :cond_2
    move v7, v0

    :goto_2
    iget v1, p0, LdB1;->f:F

    cmpl-float v2, v1, v2

    if-ltz v2, :cond_3

    invoke-virtual {p0, v1}, LdB1;->c(F)F

    move-result v0

    :cond_3
    move v6, v0

    cmpg-float v0, v4, v5

    if-nez v0, :cond_4

    cmpg-float v0, v5, v7

    if-nez v0, :cond_4

    cmpg-float v0, v7, v6

    if-nez v0, :cond_4

    new-instance v0, LCA1;

    const/4 v1, 0x2

    invoke-direct {v0, v4, v1}, LCA1;-><init>(FI)V

    goto :goto_3

    :cond_4
    new-instance v3, LDA1;

    const/4 v8, 0x2

    invoke-direct/range {v3 .. v8}, LDA1;-><init>(FFFFI)V

    move-object v0, v3

    :goto_3
    invoke-virtual {p0, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/view/View;->setClipToOutline(Z)V

    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    return-void
.end method

.method public final f()V
    .locals 20

    move-object/from16 v1, p0

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v0

    if-lez v0, :cond_7

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v0

    if-gtz v0, :cond_0

    goto/16 :goto_4

    :cond_0
    :try_start_0
    iget-object v0, v1, LdB1;->l:Ljava/lang/String;

    const-string v2, "center"

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x4

    const/4 v3, 0x3

    const/4 v4, 0x1

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/high16 v7, 0x3f800000    # 1.0f

    const/4 v8, 0x0

    if-eqz v0, :cond_1

    iget v0, v1, LdB1;->m:F

    const v9, 0x3c23d70a    # 0.01f

    const v10, 0x3e99999a    # 0.3f

    invoke-static {v0, v9, v10}, Lfk0;->q(FFF)F

    move-result v0

    sub-float v9, v7, v0

    const v10, 0x3e4ccccd    # 0.2f

    add-float/2addr v10, v0

    const v11, 0x3f4ccccd    # 0.8f

    sub-float/2addr v11, v0

    new-instance v12, Landroid/graphics/LinearGradient;

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v13

    int-to-float v13, v13

    const/4 v14, 0x6

    new-array v15, v14, [I

    fill-array-data v15, :array_0

    new-array v14, v14, [F

    aput v8, v14, v6

    aput v0, v14, v4

    aput v10, v14, v5

    aput v11, v14, v3

    aput v9, v14, v2

    const/4 v0, 0x5

    aput v7, v14, v0

    sget-object v19, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    move/from16 v16, v13

    const/4 v13, 0x0

    move-object/from16 v18, v14

    const/4 v14, 0x0

    move-object/from16 v17, v15

    const/4 v15, 0x0

    invoke-direct/range {v12 .. v19}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    goto/16 :goto_2

    :catch_0
    move-exception v0

    goto/16 :goto_3

    :cond_1
    iget v0, v1, LdB1;->m:F

    cmpl-float v0, v0, v7

    if-ltz v0, :cond_2

    new-instance v9, Landroid/graphics/LinearGradient;

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v13, v0

    const/4 v0, -0x1

    filled-new-array {v0, v0}, [I

    move-result-object v14

    new-array v15, v5, [F

    fill-array-data v15, :array_1

    sget-object v16, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v9 .. v16}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object v12, v9

    goto/16 :goto_2

    :cond_2
    iget-object v0, v1, LdB1;->l:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v7, "leftToRight"

    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v0, v0

    iget v7, v1, LdB1;->m:F

    mul-float/2addr v0, v7

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v7

    int-to-float v7, v7

    new-array v2, v2, [F

    aput v7, v2, v6

    aput v8, v2, v4

    aput v0, v2, v5

    aput v8, v2, v3

    goto/16 :goto_1

    :sswitch_1
    const-string v7, "rightToLeft"

    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v0, v0

    iget v7, v1, LdB1;->m:F

    mul-float/2addr v0, v7

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v7

    int-to-float v7, v7

    sub-float/2addr v7, v0

    new-array v2, v2, [F

    aput v8, v2, v6

    aput v8, v2, v4

    aput v7, v2, v5

    aput v8, v2, v3

    goto :goto_1

    :sswitch_2
    const-string v7, "bottomToTop"

    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_0

    :cond_5
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v0, v0

    iget v7, v1, LdB1;->m:F

    mul-float/2addr v0, v7

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v7

    int-to-float v7, v7

    sub-float/2addr v7, v0

    new-array v2, v2, [F

    aput v8, v2, v6

    aput v8, v2, v4

    aput v8, v2, v5

    aput v7, v2, v3

    goto :goto_1

    :sswitch_3
    const-string v7, "topToBottom"

    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    :goto_0
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v0, v0

    new-array v2, v2, [F

    aput v8, v2, v6

    aput v8, v2, v4

    aput v8, v2, v5

    aput v0, v2, v3

    goto :goto_1

    :cond_6
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v0, v0

    iget v7, v1, LdB1;->m:F

    mul-float/2addr v0, v7

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v7

    int-to-float v7, v7

    new-array v2, v2, [F

    aput v8, v2, v6

    aput v7, v2, v4

    aput v8, v2, v5

    aput v0, v2, v3

    :goto_1
    aget v8, v2, v6

    aget v9, v2, v4

    aget v10, v2, v5

    aget v11, v2, v3

    new-instance v7, Landroid/graphics/LinearGradient;

    sget-object v12, LdB1;->r:[I

    sget-object v13, LdB1;->q:[F

    sget-object v14, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    invoke-direct/range {v7 .. v14}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    move-object v12, v7

    :goto_2
    iget-object v0, v1, LdB1;->g:Landroid/graphics/Paint;

    invoke-virtual {v0, v12}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    invoke-virtual {v1}, Landroid/view/View;->invalidate()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Failed to update gradient: "

    const-string v4, "ReactNativeProgressiveBlur"

    invoke-static {v3, v2, v4, v0}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_7
    :goto_4
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x41ed7305 -> :sswitch_3
        -0x24e98291 -> :sswitch_2
        -0x171be9a2 -> :sswitch_1
        0x746bca5a -> :sswitch_0
    .end sparse-switch

    :array_0
    .array-data 4
        0x0
        0x0
        -0x1
        -0x1
        0x0
        0x0
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    iget-boolean v0, p0, LdB1;->n:Z

    if-nez v0, :cond_0

    new-instance v0, LcB1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LcB1;-><init>(LdB1;I)V

    iput-object v0, p0, LdB1;->o:LcB1;

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 0

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    invoke-virtual {p0}, LdB1;->b()V

    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    sub-int/2addr p4, p2

    sub-int/2addr p5, p3

    iget-object p1, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    if-eqz p1, :cond_0

    const/4 p2, 0x0

    invoke-virtual {p1, p2, p2, p4, p5}, Landroid/view/View;->layout(IIII)V

    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 2

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    iget-object v0, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    if-eqz v0, :cond_0

    const/high16 v1, 0x40000000    # 2.0f

    invoke-static {p1, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    invoke-static {p2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    invoke-virtual {v0, p1, p2}, Landroid/view/View;->measure(II)V

    :cond_0
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    if-lez p1, :cond_0

    if-lez p2, :cond_0

    invoke-virtual {p0}, LdB1;->f()V

    :cond_0
    return-void
.end method

.method public final setBlurAmount(F)V
    .locals 0

    iput p1, p0, LdB1;->h:F

    invoke-virtual {p0}, LdB1;->a()V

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

    iput v0, p0, LdB1;->k:I

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    iget p1, p0, LdB1;->k:I

    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    :try_start_0
    iget-object p1, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    if-eqz p1, :cond_0

    iget v0, p0, LdB1;->k:I

    invoke-virtual {p1, v0}, Lcom/qmdeve/blurview/base/BaseBlurView;->setOverlayColor(I)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to set overlay color: "

    const-string v2, "ReactNativeProgressiveBlur"

    invoke-static {v1, v0, v2, p1}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method

.method public final setBorderBottomLeftRadius(F)V
    .locals 0

    iput p1, p0, LdB1;->e:F

    invoke-virtual {p0}, LdB1;->e()V

    return-void
.end method

.method public final setBorderBottomRightRadius(F)V
    .locals 0

    iput p1, p0, LdB1;->f:F

    invoke-virtual {p0}, LdB1;->e()V

    return-void
.end method

.method public final setBorderRadius(F)V
    .locals 0

    iput p1, p0, LdB1;->b:F

    invoke-virtual {p0}, LdB1;->e()V

    return-void
.end method

.method public final setBorderTopLeftRadius(F)V
    .locals 0

    iput p1, p0, LdB1;->c:F

    invoke-virtual {p0}, LdB1;->e()V

    return-void
.end method

.method public final setBorderTopRightRadius(F)V
    .locals 0

    iput p1, p0, LdB1;->d:F

    invoke-virtual {p0}, LdB1;->e()V

    return-void
.end method

.method public final setDirection(Ljava/lang/String;)V
    .locals 5

    const-string v0, "direction"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "toLowerCase(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const-string v2, "ReactNativeProgressiveBlur"

    const-string v3, "center"

    const-string v4, "topToBottom"

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v1, "blurredrighttoclearleft"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_1

    :sswitch_1
    const-string v1, "blurredlefttoclearright"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_1

    :sswitch_2
    const-string v1, "blurredcentercleartopandbottom"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto/16 :goto_1

    :sswitch_3
    const-string v1, "blurredbottomcleartop"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto/16 :goto_1

    :sswitch_4
    const-string v1, "righttoleft"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :sswitch_5
    const-string v1, "lefttoright"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :sswitch_6
    const-string v1, "right"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    const-string v3, "rightToLeft"

    goto :goto_2

    :sswitch_7
    const-string v1, "left"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    const-string v3, "leftToRight"

    goto :goto_2

    :sswitch_8
    const-string v1, "top"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :sswitch_9
    const-string v1, "blurredtopclearbottom"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :sswitch_a
    const-string v1, "toptobottom"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    :goto_0
    move-object v3, v4

    goto :goto_2

    :sswitch_b
    const-string v1, "bottomtotop"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_1

    :sswitch_c
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_1

    :sswitch_d
    const-string v1, "bottom"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unknown direction: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ", defaulting to topToBottom"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_3
    const-string v3, "bottomToTop"

    :cond_4
    :goto_2
    iput-object v3, p0, LdB1;->l:Ljava/lang/String;

    :try_start_0
    invoke-virtual {p0}, LdB1;->a()V

    invoke-virtual {p0}, LdB1;->f()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to set gradient direction: "

    invoke-static {v1, v0, v2, p1}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x527265d5 -> :sswitch_d
        -0x514d33ab -> :sswitch_c
        -0x23261a51 -> :sswitch_b
        -0xf2cc345 -> :sswitch_a
        -0xd952473 -> :sswitch_9
        0x1c155 -> :sswitch_8
        0x32a007 -> :sswitch_7
        0x677c21c -> :sswitch_6
        0x12f6229a -> :sswitch_5
        0x1f8db61e -> :sswitch_4
        0x287e3c5d -> :sswitch_3
        0x2e339a1b -> :sswitch_2
        0x4502b8fb -> :sswitch_1
        0x5cd60ee7 -> :sswitch_0
    .end sparse-switch
.end method

.method public final setRounds(I)V
    .locals 3

    const/4 v0, 0x1

    const/16 v1, 0xf

    invoke-static {p1, v0, v1}, Lfk0;->r(III)I

    move-result p1

    iput p1, p0, LdB1;->j:I

    :try_start_0
    iget-object v0, p0, LdB1;->a:Lcom/qmdeve/blurview/widget/BlurView;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->setBlurRounds(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    return-void

    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to set blur rounds: "

    const-string v2, "ReactNativeProgressiveBlur"

    invoke-static {v1, v0, v2, p1}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method

.method public final setStartOffset(F)V
    .locals 3

    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {p1, v0, v1}, Lfk0;->q(FFF)F

    move-result p1

    iput p1, p0, LdB1;->m:F

    :try_start_0
    invoke-virtual {p0}, LdB1;->f()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to update startOffset: "

    const-string v2, "ReactNativeProgressiveBlur"

    invoke-static {v1, v0, v2, p1}, LxM;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method
