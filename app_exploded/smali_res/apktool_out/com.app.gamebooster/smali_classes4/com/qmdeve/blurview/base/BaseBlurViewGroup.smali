.class public Lcom/qmdeve/blurview/base/BaseBlurViewGroup;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mBitmapToBlur:Landroid/graphics/Bitmap;

.field private final mBlur:Lcom/qmdeve/blurview/Blur;

.field private mBlurRadius:F

.field private mBlurredBitmap:Landroid/graphics/Bitmap;

.field private mBlurringCanvas:Landroid/graphics/Canvas;

.field private mBottomLeftCornerRadius:F

.field private mBottomRightCornerRadius:F

.field private final mClipRect:Landroid/graphics/RectF;

.field private mCornerRadius:F

.field private mDecorView:Landroid/view/View;

.field private mDifferentRoot:Z

.field private mDirty:Z

.field private mDownsampleFactor:F

.field private mFirstDraw:Z

.field private mForceRedraw:Z

.field private final mG3Path:Landroid/graphics/Path;

.field private final mHandler:Landroid/os/Handler;

.field private mHostView:Landroid/view/View;

.field private mIsPixelCopyPending:Z

.field private mIsRendering:Z

.field private mOverlayColor:I

.field private mPixelCopyHandler:Landroid/os/Handler;

.field private mPixelCopyThread:Landroid/os/HandlerThread;

.field private mPixelCopyTraceCookie:I

.field private mSkipNextPreDraw:Z

.field private mTopLeftCornerRadius:F

.field private mTopRightCornerRadius:F

.field private final preDrawListener:Landroid/view/ViewTreeObserver$OnPreDrawListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDownsampleFactor:F

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDirty:Z

    iget v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mCornerRadius:F

    iput v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopLeftCornerRadius:F

    iput v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopRightCornerRadius:F

    iput v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomLeftCornerRadius:F

    iput v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomRightCornerRadius:F

    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mG3Path:Landroid/graphics/Path;

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mFirstDraw:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mSkipNextPreDraw:Z

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mIsPixelCopyPending:Z

    iput v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mPixelCopyTraceCookie:I

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHandler:Landroid/os/Handler;

    new-instance v0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup$1;

    invoke-direct {v0, p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup$1;-><init>(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)V

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->preDrawListener:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    new-instance v0, Lcom/qmdeve/blurview/BlurNative;

    invoke-direct {v0}, Lcom/qmdeve/blurview/BlurNative;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlur:Lcom/qmdeve/blurview/Blur;

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->initPixelCopyThread()V

    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->initAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public static synthetic a(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->lambda$performPixelCopyBlur$1(II)V

    return-void
.end method

.method public static synthetic b(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;I)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->lambda$performPixelCopyBlur$0(I)V

    return-void
.end method

.method private blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V
    .locals 3

    :try_start_0
    invoke-static {p1}, Lcom/qmdeve/blurview/util/Utils;->ensureSoftwareBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlur:Lcom/qmdeve/blurview/Blur;

    invoke-interface {v1, v0, p2}, Lcom/qmdeve/blurview/Blur;->blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Software rendering doesn\'t support hardware bitmaps"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "BaseBlurView"

    const-string v2, "Hardware bitmap error detected, converting and retrying"

    invoke-static {v1, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object p1

    invoke-virtual {p2, v1, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object p2

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlur:Lcom/qmdeve/blurview/Blur;

    invoke-interface {v0, p1, p2}, Lcom/qmdeve/blurview/Blur;->blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Failed to convert hardware bitmaps for blur processing"

    invoke-direct {p1, p2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :cond_1
    throw v0
.end method

.method public static bridge synthetic c(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)Landroid/view/View;
    .locals 0

    iget-object p0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    return-object p0
.end method

.method public static bridge synthetic d(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)Z
    .locals 0

    iget-boolean p0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mSkipNextPreDraw:Z

    return p0
.end method

.method public static bridge synthetic e(Lcom/qmdeve/blurview/base/BaseBlurViewGroup;)V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mSkipNextPreDraw:Z

    return-void
.end method

.method private getActivityDecorView()Landroid/view/View;
    .locals 4

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/4 v2, 0x0

    :goto_0
    const/4 v3, 0x4

    if-ge v2, v3, :cond_1

    instance-of v3, v0, Landroid/app/Activity;

    if-nez v3, :cond_1

    instance-of v3, v0, Landroid/content/ContextWrapper;

    if-eqz v3, :cond_1

    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    instance-of v2, v0, Landroid/app/Activity;

    if-eqz v2, :cond_2

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    return-object v0

    :cond_2
    return-object v1
.end method

.method private getActivityWindow()Landroid/view/Window;
    .locals 4

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/4 v2, 0x0

    :goto_0
    const/4 v3, 0x4

    if-ge v2, v3, :cond_1

    instance-of v3, v0, Landroid/app/Activity;

    if-nez v3, :cond_1

    instance-of v3, v0, Landroid/content/ContextWrapper;

    if-eqz v3, :cond_1

    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    instance-of v2, v0, Landroid/app/Activity;

    if-eqz v2, :cond_2

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    return-object v0

    :cond_2
    return-object v1
.end method

.method private hasCornerRadius()Z
    .locals 2

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopLeftCornerRadius:F

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopRightCornerRadius:F

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomLeftCornerRadius:F

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomRightCornerRadius:F

    cmpl-float v0, v0, v1

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method private initAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    sget-object v0, Lcom/qmdeve/blurview/R$styleable;->BlurView:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    sget v0, Lcom/qmdeve/blurview/R$styleable;->BlurView_blurRadius:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    const/4 v1, 0x1

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {v1, v2, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p1

    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurRadius:F

    sget p1, Lcom/qmdeve/blurview/R$styleable;->BlurView_overlayColor:I

    const v0, -0x55000001

    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mOverlayColor:I

    sget p1, Lcom/qmdeve/blurview/R$styleable;->BlurView_cornerRadius:I

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mCornerRadius:F

    sget v1, Lcom/qmdeve/blurview/R$styleable;->BlurView_topLeftCornerRadius:I

    invoke-virtual {p2, v1, p1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopLeftCornerRadius:F

    sget p1, Lcom/qmdeve/blurview/R$styleable;->BlurView_topRightCornerRadius:I

    iget v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mCornerRadius:F

    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopRightCornerRadius:F

    sget p1, Lcom/qmdeve/blurview/R$styleable;->BlurView_bottomLeftCornerRadius:I

    iget v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mCornerRadius:F

    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomLeftCornerRadius:F

    sget p1, Lcom/qmdeve/blurview/R$styleable;->BlurView_bottomRightCornerRadius:I

    iget v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mCornerRadius:F

    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomRightCornerRadius:F

    sget p1, Lcom/qmdeve/blurview/R$styleable;->BlurView_downsampleFactor:I

    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p1

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDownsampleFactor:F

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method private initPixelCopyThread()V
    .locals 2

    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "BlurViewGroupPixelCopy"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mPixelCopyThread:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    new-instance v0, Landroid/os/Handler;

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mPixelCopyThread:Landroid/os/HandlerThread;

    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mPixelCopyHandler:Landroid/os/Handler;

    return-void
.end method

.method private lambda$performPixelCopyBlur$0(I)V
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mIsPixelCopyPending:Z

    if-nez p1, :cond_1

    const-string p1, "BlurViewGroup.pixelCopyBlur"

    invoke-static {p1}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-direct {p0, p1, v0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PixelCopy fallback failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "BaseBlurView"

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method private synthetic lambda$performPixelCopyBlur$1(II)V
    .locals 2

    const-string v0, "BlurViewGroup.pixelCopyAsync"

    invoke-static {v0, p1}, Lth0;->r(Ljava/lang/String;I)V

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHandler:Landroid/os/Handler;

    new-instance v0, LAe;

    const/4 v1, 0x4

    invoke-direct {v0, p0, p2, v1}, LAe;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private performPixelCopyBlur(II)V
    .locals 8

    const-string v0, "BlurViewGroup.pixelCopyAsync"

    const-string v1, "PixelCopy fallback exception: "

    iget-boolean v2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mIsPixelCopyPending:Z

    if-nez v2, :cond_2

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getActivityWindow()Landroid/view/Window;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_3

    :cond_0
    const-string v3, "BlurViewGroup.pixelCopyRequest"

    invoke-static {v3}, Lth0;->h(Ljava/lang/String;)V

    const/4 v3, 0x2

    :try_start_0
    new-array v3, v3, [I

    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    invoke-virtual {v4, v3}, Landroid/view/View;->getLocationInWindow([I)V

    new-instance v4, Landroid/graphics/Rect;

    const/4 v5, 0x0

    aget v6, v3, v5

    const/4 v7, 0x1

    aget v3, v3, v7

    add-int/2addr p1, v6

    add-int/2addr p2, v3

    invoke-direct {v4, v6, v3, p1, p2}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-boolean v7, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mIsPixelCopyPending:Z

    iget p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mPixelCopyTraceCookie:I

    add-int/2addr p1, v7

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mPixelCopyTraceCookie:I

    invoke-static {v0, p1}, Lth0;->g(Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mPixelCopyHandler:Landroid/os/Handler;

    if-eqz p2, :cond_1

    goto :goto_0

    :cond_1
    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHandler:Landroid/os/Handler;

    :goto_0
    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    new-instance v6, Lfm;

    const/4 v7, 0x1

    invoke-direct {v6, p0, p1, v7}, Lfm;-><init>(Ljava/lang/Object;II)V

    invoke-static {v2, v4, v3, v6, p2}, Landroid/view/PixelCopy;->request(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    move-exception p2

    :try_start_2
    iput-boolean v5, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mIsPixelCopyPending:Z

    invoke-static {v0, p1}, Lth0;->r(Ljava/lang/String;I)V

    const-string p1, "BaseBlurView"

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_2
    :goto_3
    return-void
.end method

.method private prepare(II)Z
    .locals 6

    const-string v0, "BlurViewGroup.prepare"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurRadius:F

    const/4 v1, 0x0

    cmpg-float v2, v0, v1

    const/4 v3, 0x0

    if-gtz v2, :cond_0

    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v3

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :cond_0
    :try_start_1
    iget v2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDownsampleFactor:F

    cmpl-float v4, v2, v1

    if-lez v4, :cond_1

    move v4, v2

    goto :goto_0

    :cond_1
    const v4, 0x402147ae    # 2.52f

    :goto_0
    div-float/2addr v0, v4

    cmpg-float v1, v2, v1

    if-gtz v1, :cond_2

    const/high16 v1, 0x41c80000    # 25.0f

    cmpl-float v2, v0, v1

    if-lez v2, :cond_2

    div-float/2addr v0, v1

    mul-float/2addr v4, v0

    move v0, v1

    :cond_2
    if-eqz p1, :cond_7

    if-nez p2, :cond_3

    goto :goto_1

    :cond_3
    int-to-float p1, p1

    div-float/2addr p1, v4

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    const/4 v1, 0x1

    invoke-static {v1, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    int-to-float p2, p2

    div-float/2addr p2, v4

    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p2

    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    iget-boolean v2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDirty:Z

    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    if-ne v4, p1, :cond_4

    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    if-eq v4, p2, :cond_5

    :cond_4
    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->releaseBitmap()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p1, p2, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v4

    iput-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    new-instance v4, Landroid/graphics/Canvas;

    iget-object v5, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-direct {v4, v5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    iput-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-static {p1, p2, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-static {p1}, Lcom/qmdeve/blurview/util/Utils;->ensureSoftwareBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-static {p1}, Lcom/qmdeve/blurview/util/Utils;->ensureSoftwareBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move v2, v1

    :cond_5
    if-eqz v2, :cond_6

    :try_start_3
    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlur:Lcom/qmdeve/blurview/Blur;

    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-interface {p1, p2, v0}, Lcom/qmdeve/blurview/Blur;->prepare(Landroid/graphics/Bitmap;F)Z

    move-result p1

    if-eqz p1, :cond_6

    iput-boolean v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDirty:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v1

    :catch_0
    :try_start_4
    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->release()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v3

    :cond_7
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v3

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method private releaseBitmap()V
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    :cond_0
    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    :cond_1
    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    return-void
.end method

.method private updatePath(Landroid/graphics/RectF;)V
    .locals 6

    iget v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopLeftCornerRadius:F

    iget v2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopRightCornerRadius:F

    iget v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomLeftCornerRadius:F

    iget v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomRightCornerRadius:F

    iget-object v5, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mG3Path:Landroid/graphics/Path;

    move-object v0, p1

    invoke-static/range {v0 .. v5}, Lcom/qmdeve/blurview/util/Utils;->roundedRectPath(Landroid/graphics/RectF;FFFFLandroid/graphics/Path;)V

    return-void
.end method


# virtual methods
.method public clipCanvasWithRoundedCorner(Landroid/graphics/Canvas;II)V
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    int-to-float p2, p2

    int-to-float p3, p3

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v1, p2, p3}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    invoke-direct {p0, p2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->updatePath(Landroid/graphics/RectF;)V

    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mG3Path:Landroid/graphics/Path;

    invoke-virtual {p1, p2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    return-void
.end method

.method public drawBlurredBitmap(Landroid/graphics/Canvas;II)V
    .locals 5

    invoke-virtual {p0, p2, p3}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->ensureBlurReady(II)V

    const-string v0, "BlurViewGroup.drawResult"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    new-instance v0, Landroid/graphics/Rect;

    iget-object v2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    invoke-direct {v0, v1, v1, v2, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2, v1, v1, p2, p3}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->hasCornerRadius()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    invoke-virtual {v3, v2}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    invoke-direct {p0, v3}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->updatePath(Landroid/graphics/RectF;)V

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mG3Path:Landroid/graphics/Path;

    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {p1, v3, v0, v2, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {p1, v3, v0, v2, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    :cond_1
    :goto_0
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iget v2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mOverlayColor:I

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2, v1, v1, p2, p3}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->hasCornerRadius()Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    invoke-virtual {p2, v2}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    invoke-direct {p0, p2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->updatePath(Landroid/graphics/RectF;)V

    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mG3Path:Landroid/graphics/Path;

    invoke-virtual {p1, p2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    invoke-virtual {p1, v2, v0}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    goto :goto_1

    :cond_2
    invoke-virtual {p1, v2, v0}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public drawPreviewBackground(Landroid/graphics/Canvas;II)V
    .locals 6

    if-eqz p2, :cond_2

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    new-instance v5, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {v5, v0}, Landroid/graphics/Paint;-><init>(I)V

    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mOverlayColor:I

    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setColor(I)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->hasCornerRadius()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    int-to-float p2, p2

    int-to-float p3, p3

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v1, p2, p3}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mClipRect:Landroid/graphics/RectF;

    invoke-direct {p0, p2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->updatePath(Landroid/graphics/RectF;)V

    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mG3Path:Landroid/graphics/Path;

    invoke-virtual {p1, p2, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void

    :cond_1
    int-to-float v3, p2

    int-to-float v4, p3

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public ensureBlurReady(II)V
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mFirstDraw:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    invoke-virtual {p0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->performBlurSync(II)Z

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mFirstDraw:Z

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    return-void
.end method

.method public getBlurRounds()I
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlur:Lcom/qmdeve/blurview/Blur;

    instance-of v1, v0, Lcom/qmdeve/blurview/BlurNative;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/qmdeve/blurview/BlurNative;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/BlurNative;->getBlurRounds()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, -0x1

    return v0
.end method

.method public getBlurredBitmap()Landroid/graphics/Bitmap;
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    return-object v0
.end method

.method public getBottomLeftCornerRadius()F
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomLeftCornerRadius:F

    return v0
.end method

.method public getBottomRightCornerRadius()F
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomRightCornerRadius:F

    return v0
.end method

.method public getCornerRadius()F
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mCornerRadius:F

    return v0
.end method

.method public getOverlayColor()I
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mOverlayColor:I

    return v0
.end method

.method public getTopLeftCornerRadius()F
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopLeftCornerRadius:F

    return v0
.end method

.method public getTopRightCornerRadius()F
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopRightCornerRadius:F

    return v0
.end method

.method public isRendering()Z
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mIsRendering:Z

    return v0
.end method

.method public onAttachedToWindow(Landroid/view/View;)V
    .locals 2

    iput-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->getActivityDecorView()Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDecorView:Landroid/view/View;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->preDrawListener:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDecorView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p1

    const/4 v1, 0x1

    if-eq v0, p1, :cond_0

    move p1, v1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDifferentRoot:Z

    iput-boolean v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mFirstDraw:Z

    iput-boolean v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    :cond_1
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 3

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDecorView:Landroid/view/View;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->preDrawListener:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    invoke-virtual {v0, v2}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDecorView:Landroid/view/View;

    :cond_0
    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->release()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    return-void
.end method

.method public performBlurSync(II)Z
    .locals 13

    const-string v0, "BaseBlurView"

    const-string v1, "error: "

    const-string v2, "Retry after hardware bitmap conversion failed: "

    const-string v3, "View hierarchy changed during blur operation: "

    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    const/4 v5, 0x0

    if-eqz v4, :cond_b

    invoke-virtual {v4}, Landroid/view/View;->isShown()Z

    move-result v4

    if-eqz v4, :cond_b

    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDecorView:Landroid/view/View;

    if-nez v4, :cond_0

    goto/16 :goto_c

    :cond_0
    const-string v4, "BlurViewGroup.performBlurSync"

    invoke-static {v4}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->prepare(II)Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-nez v4, :cond_1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v5

    :cond_1
    :try_start_1
    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    if-eqz v4, :cond_a

    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    if-eqz v4, :cond_a

    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    if-nez v4, :cond_2

    goto/16 :goto_a

    :cond_2
    const/4 v4, 0x2

    new-array v6, v4, [I

    new-array v4, v4, [I

    iget-object v7, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDecorView:Landroid/view/View;

    invoke-virtual {v7, v6}, Landroid/view/View;->getLocationOnScreen([I)V

    iget-object v7, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    invoke-virtual {v7, v4}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v7, v4, v5

    aget v8, v6, v5

    sub-int/2addr v7, v8

    const/4 v8, 0x1

    aget v4, v4, v8

    aget v6, v6, v8

    sub-int/2addr v4, v6

    iget-object v6, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-virtual {v6, v5}, Landroid/graphics/Bitmap;->eraseColor(I)V

    iget-object v6, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v6}, Landroid/graphics/Canvas;->save()I

    move-result v6

    iput-boolean v8, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mIsRendering:Z

    sput-boolean v8, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    iget-object v9, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v9

    int-to-float v9, v9

    const/high16 v10, 0x3f800000    # 1.0f

    mul-float/2addr v9, v10

    int-to-float v11, p1

    div-float/2addr v9, v11

    iget-object v11, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v11

    int-to-float v11, v11

    mul-float/2addr v11, v10

    int-to-float v10, p2

    div-float/2addr v11, v10

    iget-object v10, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v10, v9, v11}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v10, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    neg-int v7, v7

    int-to-float v7, v7

    neg-int v4, v4

    int-to-float v4, v4

    invoke-virtual {v10, v7, v4}, Landroid/graphics/Canvas;->translate(FF)V

    const-string v10, "BlurViewGroup.captureDecorView"

    invoke-static {v10}, Lth0;->h(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v10, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDecorView:Landroid/view/View;

    iget-object v12, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v10, v12}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_0
    :try_start_4
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto/16 :goto_4

    :catchall_0
    move-exception p1

    goto/16 :goto_8

    :catchall_1
    move-exception p1

    goto/16 :goto_7

    :catch_0
    move-exception v2

    goto :goto_1

    :catch_1
    move-exception v3

    goto :goto_3

    :goto_1
    :try_start_5
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->performPixelCopyBlur(II)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :try_start_7
    iput-boolean v5, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mIsRendering:Z

    sput-boolean v5, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :try_start_8
    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    if-eqz p1, :cond_3

    if-ltz v6, :cond_3

    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception p1

    goto/16 :goto_b

    :catch_2
    move-exception p1

    :try_start_9
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    :cond_3
    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v5

    :goto_3
    :try_start_a
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_8

    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v10

    const-string v12, "Software rendering doesn\'t support hardware bitmaps"

    invoke-virtual {v10, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_8

    const-string v3, "Hardware bitmap detected during draw, converting and retrying"

    invoke-static {v0, v3}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDecorView:Landroid/view/View;

    invoke-static {v3}, Lcom/qmdeve/blurview/util/Utils;->disableHardwareBitmapsInView(Landroid/view/View;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    :try_start_b
    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v3, v6}, Landroid/graphics/Canvas;->restoreToCount(I)V

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    move-result v6

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v3, v9, v11}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v3, v7, v4}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDecorView:Landroid/view/View;

    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v3, v4}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_4
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    goto/16 :goto_0

    :goto_4
    :try_start_c
    iput-boolean v5, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mIsRendering:Z

    sput-boolean v5, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    :try_start_d
    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    if-eqz p1, :cond_4

    if-ltz v6, :cond_4

    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_3
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    goto :goto_5

    :catch_3
    move-exception p1

    :try_start_e
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_4
    :goto_5
    const-string p1, "BlurViewGroup.blur"

    invoke-static {p1}, Lth0;->h(Ljava/lang/String;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    :try_start_f
    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBitmapToBlur:Landroid/graphics/Bitmap;

    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    :try_start_10
    invoke-static {}, Landroid/os/Trace;->endSection()V

    iget-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDifferentRoot:Z

    if-nez p1, :cond_5

    iget-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    if-eqz p1, :cond_6

    :cond_5
    move v5, v8

    :cond_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v5

    :catchall_3
    move-exception p1

    :try_start_11
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_2

    :catch_4
    move-exception v3

    :try_start_12
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ". Switching to PixelCopy fallback."

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->performPixelCopyBlur(II)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    :try_start_13
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_0

    :try_start_14
    iput-boolean v5, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mIsRendering:Z

    sput-boolean v5, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_2

    :try_start_15
    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    if-eqz p1, :cond_7

    if-ltz v6, :cond_7

    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_5
    .catchall {:try_start_15 .. :try_end_15} :catchall_2

    goto :goto_6

    :catch_5
    move-exception p1

    :try_start_16
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_2

    :cond_7
    :goto_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v5

    :cond_8
    :try_start_17
    throw v3
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_1

    :goto_7
    :try_start_18
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_0

    :goto_8
    :try_start_19
    iput-boolean v5, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mIsRendering:Z

    sput-boolean v5, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_2

    :try_start_1a
    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurringCanvas:Landroid/graphics/Canvas;

    if-eqz p2, :cond_9

    if-ltz v6, :cond_9

    invoke-virtual {p2, v6}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_6
    .catchall {:try_start_1a .. :try_end_1a} :catchall_2

    goto :goto_9

    :catch_6
    move-exception p2

    :try_start_1b
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v0, p2}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_9
    :goto_9
    throw p1
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_2

    :cond_a
    :goto_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v5

    :goto_b
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_b
    :goto_c
    return v5
.end method

.method public release()V
    .locals 1

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->releaseBitmap()V

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlur:Lcom/qmdeve/blurview/Blur;

    invoke-interface {v0}, Lcom/qmdeve/blurview/Blur;->release()V

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mPixelCopyThread:Landroid/os/HandlerThread;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/os/HandlerThread;->quitSafely()Z

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mPixelCopyThread:Landroid/os/HandlerThread;

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mPixelCopyHandler:Landroid/os/Handler;

    :cond_0
    return-void
.end method

.method public setBlurRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlurRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDirty:Z

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setBlurRounds(I)V
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBlur:Lcom/qmdeve/blurview/Blur;

    instance-of v1, v0, Lcom/qmdeve/blurview/BlurNative;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/qmdeve/blurview/BlurNative;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/BlurNative;->setBlurRounds(I)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDirty:Z

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setBottomLeftCornerRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomLeftCornerRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomLeftCornerRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setBottomRightCornerRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomRightCornerRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomRightCornerRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setCornerRadius(F)V
    .locals 1

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mCornerRadius:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopLeftCornerRadius:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopRightCornerRadius:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomLeftCornerRadius:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomRightCornerRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_1

    :cond_0
    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mCornerRadius:F

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopLeftCornerRadius:F

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopRightCornerRadius:F

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomLeftCornerRadius:F

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mBottomRightCornerRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    :cond_1
    return-void
.end method

.method public setDownsampleFactor(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDownsampleFactor:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDownsampleFactor:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mDirty:Z

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setOverlayColor(I)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mOverlayColor:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mOverlayColor:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setTopLeftCornerRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopLeftCornerRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopLeftCornerRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setTopRightCornerRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopRightCornerRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mTopRightCornerRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public updateBlurImmediately()V
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mHostView:Landroid/view/View;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mForceRedraw:Z

    iput-boolean v1, p0, Lcom/qmdeve/blurview/base/BaseBlurViewGroup;->mSkipNextPreDraw:Z

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method
