.class public final LXA1;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# static fields
.field public static final A:Z


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:F

.field public d:Z

.field public e:F

.field public f:F

.field public g:F

.field public h:F

.field public i:F

.field public j:Landroid/graphics/RenderNode;

.field public k:Landroid/graphics/RuntimeShader;

.field public l:Z

.field public m:F

.field public n:Landroid/view/ViewGroup;

.field public o:Z

.field public p:J

.field public q:I

.field public r:I

.field public s:LeA1;

.field public t:Landroid/view/ViewTreeObserver;

.field public final u:Lhm;

.field public final v:Z

.field public final w:Landroid/graphics/Paint;

.field public final x:[I

.field public final y:[I

.field public final z:LW3;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    sput-boolean v0, LXA1;->A:Z

    return-void
.end method

.method public constructor <init>(LS92;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    const-string p1, "clear"

    iput-object p1, p0, LXA1;->a:Ljava/lang/String;

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, LXA1;->c:F

    const/4 p1, 0x1

    iput-boolean p1, p0, LXA1;->d:Z

    const/high16 v0, -0x40800000    # -1.0f

    iput v0, p0, LXA1;->f:F

    iput v0, p0, LXA1;->g:F

    iput v0, p0, LXA1;->h:F

    iput v0, p0, LXA1;->i:F

    iput-boolean p1, p0, LXA1;->o:Z

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LXA1;->p:J

    const/high16 v0, -0x80000000

    iput v0, p0, LXA1;->q:I

    iput v0, p0, LXA1;->r:I

    new-instance v0, Lhm;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lhm;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LXA1;->u:Lhm;

    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, LXA1;->w:Landroid/graphics/Paint;

    new-array v0, v1, [I

    iput-object v0, p0, LXA1;->x:[I

    new-array v0, v1, [I

    iput-object v0, p0, LXA1;->y:[I

    new-instance v0, LW3;

    const/16 v1, 0x19

    invoke-direct {v0, p0, v1}, LW3;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LXA1;->z:LW3;

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setClipToOutline(Z)V

    iput-boolean p1, p0, LXA1;->v:Z

    return-void
.end method

.method public static a(LXA1;)V
    .locals 1

    invoke-direct {p0}, LXA1;->getCanRefreshBackdrop()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LXA1;->i()Z

    :cond_0
    return-void
.end method

.method public static final synthetic b(LXA1;)Z
    .locals 0

    invoke-direct {p0}, LXA1;->getCanRefreshBackdrop()Z

    move-result p0

    return p0
.end method

.method private final getCanRefreshBackdrop()Z
    .locals 1

    sget-boolean v0, LXA1;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getWindowVisibility()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method


# virtual methods
.method public final c()V
    .locals 5

    iget-object v0, p0, LXA1;->s:LeA1;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LXA1;->s:LeA1;

    iget-object v1, p0, LXA1;->z:LW3;

    invoke-virtual {p0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget-object v1, p0, LXA1;->n:Landroid/view/ViewGroup;

    if-eqz v1, :cond_3

    sget-object v2, LkT1;->a:Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LjT1;

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    iget v4, v3, LjT1;->d:I

    add-int/lit8 v4, v4, -0x1

    iput v4, v3, LjT1;->d:I

    if-gtz v4, :cond_3

    iget-object v3, v3, LjT1;->a:Landroid/graphics/Bitmap;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    :cond_2
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    :goto_0
    iput-object v0, p0, LXA1;->n:Landroid/view/ViewGroup;

    iget-object v1, p0, LXA1;->t:Landroid/view/ViewTreeObserver;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v2

    if-eqz v2, :cond_4

    iget-object v2, p0, LXA1;->u:Lhm;

    invoke-virtual {v1, v2}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    :cond_4
    iput-object v0, p0, LXA1;->t:Landroid/view/ViewTreeObserver;

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LXA1;->p:J

    sget-boolean v0, LXA1;->A:Z

    if-eqz v0, :cond_5

    iget-object v0, p0, LXA1;->j:Landroid/graphics/RenderNode;

    if-eqz v0, :cond_5

    invoke-static {v0}, LxD;->h(Landroid/graphics/RenderNode;)V

    :cond_5
    return-void
.end method

.method public final d(F)F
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

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 1

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-boolean v0, LkT1;->b:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    sget-boolean v0, LXA1;->A:Z

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LXA1;->i()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LXA1;->j:Landroid/graphics/RenderNode;

    if-eqz v0, :cond_1

    invoke-static {p1, v0}, LBB1;->s(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    :cond_1
    invoke-super {p0, p1}, Landroid/view/View;->dispatchDraw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 1

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LkT1;->a:Ljava/util/HashMap;

    sget-boolean v0, LkT1;->b:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public final e()Ljava/lang/String;
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f12000b

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    move-result-object v0

    const-string v1, "openRawResource(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lfw;->a:Ljava/nio/charset/Charset;

    new-instance v2, Ljava/io/InputStreamReader;

    invoke-direct {v2, v0, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    new-instance v0, Ljava/io/BufferedReader;

    const/16 v1, 0x2000

    invoke-direct {v0, v2, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V

    :try_start_0
    invoke-static {v0}, LUv2;->c0(Ljava/io/Reader;)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    return-object v1

    :catchall_0
    move-exception v1

    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v2

    invoke-static {v0, v1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2
.end method

.method public final f()V
    .locals 4

    invoke-direct {p0}, LXA1;->getCanRefreshBackdrop()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    if-lez v0, :cond_8

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    if-gtz v0, :cond_0

    goto :goto_2

    :cond_0
    iget-object v0, p0, LXA1;->n:Landroid/view/ViewGroup;

    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v1

    if-lez v1, :cond_8

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v1

    if-gtz v1, :cond_2

    goto :goto_2

    :cond_2
    iget-object v1, p0, LXA1;->j:Landroid/graphics/RenderNode;

    if-eqz v1, :cond_3

    goto :goto_0

    :cond_3
    invoke-static {}, LOj1;->d()Landroid/graphics/RenderNode;

    move-result-object v1

    iput-object v1, p0, LXA1;->j:Landroid/graphics/RenderNode;

    :try_start_0
    invoke-static {}, LZH;->n()V

    invoke-virtual {p0}, LXA1;->e()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LZH;->b(Ljava/lang/String;)Landroid/graphics/RuntimeShader;

    move-result-object v1

    iput-object v1, p0, LXA1;->k:Landroid/graphics/RuntimeShader;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    const-string v2, "Failed to create liquid glass shader"

    const-string v3, "RNLiquidGlassView"

    invoke-static {v3, v2, v1}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 v1, 0x0

    iput-object v1, p0, LXA1;->k:Landroid/graphics/RuntimeShader;

    const/4 v1, 0x1

    iput-boolean v1, p0, LXA1;->l:Z

    :goto_0
    iget-boolean v1, p0, LXA1;->l:Z

    if-eqz v1, :cond_4

    goto :goto_2

    :cond_4
    const-wide/16 v1, 0x64

    invoke-static {v0, v1, v2}, LkT1;->a(Landroid/view/View;J)Landroid/graphics/Bitmap;

    move-result-object v1

    if-nez v1, :cond_5

    goto :goto_2

    :cond_5
    sget-object v1, LkT1;->a:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LjT1;

    if-eqz v0, :cond_6

    iget-wide v0, v0, LjT1;->e:J

    goto :goto_1

    :cond_6
    const-wide/16 v0, 0x0

    :goto_1
    iget-wide v2, p0, LXA1;->p:J

    cmp-long v0, v0, v2

    if-nez v0, :cond_7

    iget-boolean v0, p0, LXA1;->o:Z

    if-eqz v0, :cond_8

    :cond_7
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_8
    :goto_2
    return-void
.end method

.method public final g()V
    .locals 3

    iget-boolean v0, p0, LXA1;->v:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LXA1;->z:LW3;

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    invoke-direct {p0}, LXA1;->getCanRefreshBackdrop()Z

    move-result v1

    if-eqz v1, :cond_1

    const-wide/16 v1, 0x21

    invoke-virtual {p0, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    :goto_0
    return-void
.end method

.method public final h()V
    .locals 9

    iget v0, p0, LXA1;->e:F

    invoke-virtual {p0, v0}, LXA1;->d(F)F

    move-result v0

    iget v1, p0, LXA1;->f:F

    const/4 v2, 0x0

    cmpl-float v3, v1, v2

    if-ltz v3, :cond_0

    invoke-virtual {p0, v1}, LXA1;->d(F)F

    move-result v1

    move v4, v1

    goto :goto_0

    :cond_0
    move v4, v0

    :goto_0
    iget v1, p0, LXA1;->g:F

    cmpl-float v3, v1, v2

    if-ltz v3, :cond_1

    invoke-virtual {p0, v1}, LXA1;->d(F)F

    move-result v1

    move v5, v1

    goto :goto_1

    :cond_1
    move v5, v0

    :goto_1
    iget v1, p0, LXA1;->h:F

    cmpl-float v3, v1, v2

    if-ltz v3, :cond_2

    invoke-virtual {p0, v1}, LXA1;->d(F)F

    move-result v1

    move v7, v1

    goto :goto_2

    :cond_2
    move v7, v0

    :goto_2
    iget v1, p0, LXA1;->i:F

    cmpl-float v2, v1, v2

    if-ltz v2, :cond_3

    invoke-virtual {p0, v1}, LXA1;->d(F)F

    move-result v1

    move v6, v1

    goto :goto_3

    :cond_3
    move v6, v0

    :goto_3
    cmpg-float v1, v4, v5

    const/4 v2, 0x1

    if-nez v1, :cond_4

    cmpg-float v1, v5, v7

    if-nez v1, :cond_4

    cmpg-float v1, v7, v6

    if-nez v1, :cond_4

    move v1, v2

    goto :goto_4

    :cond_4
    const/4 v1, 0x0

    :goto_4
    if-eqz v1, :cond_5

    move v0, v4

    :cond_5
    iput v0, p0, LXA1;->m:F

    if-eqz v1, :cond_6

    new-instance v0, LCA1;

    const/4 v1, 0x1

    invoke-direct {v0, v4, v1}, LCA1;-><init>(FI)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    goto :goto_5

    :cond_6
    new-instance v3, LDA1;

    const/4 v8, 0x1

    invoke-direct/range {v3 .. v8}, LDA1;-><init>(FFFFI)V

    invoke-virtual {p0, v3}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    :goto_5
    invoke-virtual {p0, v2}, Landroid/view/View;->setClipToOutline(Z)V

    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    iput-boolean v2, p0, LXA1;->o:Z

    return-void
.end method

.method public final i()Z
    .locals 10

    iget-boolean v0, p0, LXA1;->l:Z

    const/4 v1, 0x0

    if-nez v0, :cond_d

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    if-lez v0, :cond_d

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    if-gtz v0, :cond_0

    goto/16 :goto_4

    :cond_0
    iget-object v0, p0, LXA1;->j:Landroid/graphics/RenderNode;

    if-nez v0, :cond_1

    goto/16 :goto_4

    :cond_1
    iget-object v2, p0, LXA1;->n:Landroid/view/ViewGroup;

    if-nez v2, :cond_2

    goto/16 :goto_4

    :cond_2
    iget-object v3, p0, LXA1;->x:[I

    invoke-virtual {v2, v3}, Landroid/view/View;->getLocationInWindow([I)V

    iget-object v4, p0, LXA1;->y:[I

    invoke-virtual {p0, v4}, Landroid/view/View;->getLocationInWindow([I)V

    aget v5, v4, v1

    aget v6, v3, v1

    sub-int/2addr v5, v6

    const/4 v6, 0x1

    aget v4, v4, v6

    aget v3, v3, v6

    sub-int/2addr v4, v3

    iget v3, p0, LXA1;->q:I

    if-ne v5, v3, :cond_3

    iget v3, p0, LXA1;->r:I

    if-eq v4, v3, :cond_4

    :cond_3
    const-wide/16 v7, 0x21

    invoke-static {v2, v7, v8}, LkT1;->a(Landroid/view/View;J)Landroid/graphics/Bitmap;

    :cond_4
    sget-object v3, LkT1;->a:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LjT1;

    if-eqz v7, :cond_5

    iget-object v7, v7, LjT1;->a:Landroid/graphics/Bitmap;

    goto :goto_0

    :cond_5
    const/4 v7, 0x0

    :goto_0
    if-nez v7, :cond_6

    goto/16 :goto_4

    :cond_6
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LjT1;

    if-eqz v2, :cond_7

    iget-wide v2, v2, LjT1;->e:J

    goto :goto_1

    :cond_7
    const-wide/16 v2, 0x0

    :goto_1
    iget-wide v8, p0, LXA1;->p:J

    cmp-long v8, v2, v8

    if-nez v8, :cond_8

    iget v8, p0, LXA1;->q:I

    if-ne v5, v8, :cond_8

    iget v8, p0, LXA1;->r:I

    if-ne v4, v8, :cond_8

    iget-boolean v8, p0, LXA1;->o:Z

    if-nez v8, :cond_8

    invoke-static {v0}, LxD;->u(Landroid/graphics/RenderNode;)Z

    move-result v8

    if-eqz v8, :cond_8

    goto/16 :goto_3

    :cond_8
    iput-wide v2, p0, LXA1;->p:J

    iput v5, p0, LXA1;->q:I

    iput v4, p0, LXA1;->r:I

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v3

    invoke-static {v0, v2, v3}, LBB1;->u(Landroid/graphics/RenderNode;II)V

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v3

    invoke-static {v0, v2, v3}, LOX0;->h(Landroid/graphics/RenderNode;II)Landroid/graphics/RecordingCanvas;

    move-result-object v2

    const-string v3, "beginRecording(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-static {v2}, LOj1;->s(Landroid/graphics/RecordingCanvas;)V

    neg-int v3, v5

    int-to-float v3, v3

    const/high16 v5, 0x40400000    # 3.0f

    div-float/2addr v3, v5

    neg-int v4, v4

    int-to-float v4, v4

    div-float/2addr v4, v5

    iget-object v5, p0, LXA1;->w:Landroid/graphics/Paint;

    invoke-static {v2, v7, v3, v4, v5}, LOj1;->t(Landroid/graphics/RecordingCanvas;Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0}, LBB1;->t(Landroid/graphics/RenderNode;)V

    iget-boolean v2, p0, LXA1;->o:Z

    if-eqz v2, :cond_c

    iget-object v2, p0, LXA1;->k:Landroid/graphics/RuntimeShader;

    if-nez v2, :cond_9

    goto/16 :goto_3

    :cond_9
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v4

    int-to-float v4, v4

    const/4 v5, 0x0

    cmpg-float v7, v3, v5

    if-lez v7, :cond_c

    cmpg-float v7, v4, v5

    if-gtz v7, :cond_a

    goto/16 :goto_3

    :cond_a
    iget v7, p0, LXA1;->m:F

    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    move-result v8

    const/high16 v9, 0x40000000    # 2.0f

    div-float/2addr v8, v9

    invoke-static {v7, v5, v8}, Lfk0;->q(FFF)F

    move-result v5

    const/4 v7, 0x2

    new-array v8, v7, [F

    aput v3, v8, v1

    aput v4, v8, v6

    invoke-static {v2, v8}, LZH;->A(Landroid/graphics/RuntimeShader;[F)V

    new-array v3, v7, [F

    fill-array-data v3, :array_0

    invoke-static {v2, v3}, LZH;->q(Landroid/graphics/RuntimeShader;[F)V

    const/4 v3, 0x4

    new-array v3, v3, [F

    aput v5, v3, v1

    aput v5, v3, v6

    aput v5, v3, v7

    const/4 v4, 0x3

    aput v5, v3, v4

    invoke-static {v2, v3}, LZH;->x(Landroid/graphics/RuntimeShader;[F)V

    const/high16 v3, 0x41800000    # 16.0f

    invoke-virtual {p0, v3}, LXA1;->d(F)F

    move-result v3

    invoke-static {v2, v3}, LZH;->p(Landroid/graphics/RuntimeShader;F)V

    const/high16 v3, 0x42200000    # 40.0f

    invoke-virtual {p0, v3}, LXA1;->d(F)F

    move-result v3

    neg-float v3, v3

    invoke-static {v2, v3}, LZH;->w(Landroid/graphics/RuntimeShader;F)V

    invoke-static {v2}, LZH;->o(Landroid/graphics/RuntimeShader;)V

    invoke-static {v2}, LZH;->v(Landroid/graphics/RuntimeShader;)V

    invoke-static {v2}, LZH;->y(Landroid/graphics/RuntimeShader;)V

    invoke-static {v2}, LZH;->B(Landroid/graphics/RuntimeShader;)V

    invoke-static {v2}, LZH;->D(Landroid/graphics/RuntimeShader;)V

    iget v3, p0, LXA1;->b:I

    invoke-static {v3}, Landroid/graphics/Color;->red(I)I

    move-result v3

    int-to-float v3, v3

    const/high16 v5, 0x437f0000    # 255.0f

    div-float/2addr v3, v5

    iget v8, p0, LXA1;->b:I

    invoke-static {v8}, Landroid/graphics/Color;->green(I)I

    move-result v8

    int-to-float v8, v8

    div-float/2addr v8, v5

    iget v9, p0, LXA1;->b:I

    invoke-static {v9}, Landroid/graphics/Color;->blue(I)I

    move-result v9

    int-to-float v9, v9

    div-float/2addr v9, v5

    new-array v4, v4, [F

    aput v3, v4, v1

    aput v8, v4, v6

    aput v9, v4, v7

    invoke-static {v2, v4}, LZH;->C(Landroid/graphics/RuntimeShader;[F)V

    iget v3, p0, LXA1;->b:I

    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    move-result v3

    int-to-float v3, v3

    div-float/2addr v3, v5

    iget v4, p0, LXA1;->c:F

    mul-float/2addr v3, v4

    invoke-static {v2, v3}, LZH;->z(Landroid/graphics/RuntimeShader;F)V

    invoke-static {v2}, LZH;->a(Landroid/graphics/RuntimeShader;)Landroid/graphics/RenderEffect;

    move-result-object v2

    const-string v3, "createRuntimeShaderEffect(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, LXA1;->a:Ljava/lang/String;

    const-string v4, "regular"

    invoke-static {v3, v4, v6}, LE12;->m0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_b

    const/high16 v3, 0x41900000    # 18.0f

    goto :goto_2

    :cond_b
    const/high16 v3, 0x40800000    # 4.0f

    :goto_2
    sget-object v4, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    invoke-static {v3, v3}, LLo1;->f(FF)Landroid/graphics/RenderEffect;

    move-result-object v3

    invoke-static {v2, v3}, LLo1;->g(Landroid/graphics/RenderEffect;Landroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object v2

    const-string v3, "createChainEffect(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v2}, Li8;->v(Landroid/graphics/RenderNode;Landroid/graphics/RenderEffect;)V

    iput-boolean v1, p0, LXA1;->o:Z

    :cond_c
    :goto_3
    return v6

    :catchall_0
    move-exception v1

    invoke-static {v0}, LBB1;->t(Landroid/graphics/RenderNode;)V

    throw v1

    :cond_d
    :goto_4
    return v1

    :array_0
    .array-data 4
        0x0
        0x0
    .end array-data
.end method

.method public final onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    sget-boolean v0, LXA1;->A:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, LeA1;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, LeA1;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LXA1;->s:LeA1;

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v1, p0, LXA1;->u:Lhm;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    iput-object v0, p0, LXA1;->t:Landroid/view/ViewTreeObserver;

    invoke-virtual {p0}, LXA1;->g()V

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 0

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    invoke-virtual {p0}, LXA1;->c()V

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

.method public final onSizeChanged(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    if-lez p1, :cond_0

    if-lez p2, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, LXA1;->o:Z

    invoke-virtual {p0}, LXA1;->f()V

    :cond_0
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LXA1;->d:Z

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const-wide/16 v1, 0xa0

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const v0, 0x3f828f5c    # 1.02f

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    const-wide/16 v2, 0x78

    invoke-virtual {p1, v2, v3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    return v1
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 1

    const-string v0, "changedView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2}, Landroid/view/View;->onVisibilityChanged(Landroid/view/View;I)V

    invoke-virtual {p0}, LXA1;->g()V

    return-void
.end method

.method public final onWindowVisibilityChanged(I)V
    .locals 0

    invoke-super {p0, p1}, Landroid/view/View;->onWindowVisibilityChanged(I)V

    invoke-virtual {p0}, LXA1;->g()V

    return-void
.end method

.method public final setBorderBottomLeftRadius(F)V
    .locals 0

    iput p1, p0, LXA1;->h:F

    invoke-virtual {p0}, LXA1;->h()V

    return-void
.end method

.method public final setBorderBottomRightRadius(F)V
    .locals 0

    iput p1, p0, LXA1;->i:F

    invoke-virtual {p0}, LXA1;->h()V

    return-void
.end method

.method public final setBorderRadius(F)V
    .locals 0

    iput p1, p0, LXA1;->e:F

    invoke-virtual {p0}, LXA1;->h()V

    return-void
.end method

.method public final setBorderTopLeftRadius(F)V
    .locals 0

    iput p1, p0, LXA1;->f:F

    invoke-virtual {p0}, LXA1;->h()V

    return-void
.end method

.method public final setBorderTopRightRadius(F)V
    .locals 0

    iput p1, p0, LXA1;->g:F

    invoke-virtual {p0}, LXA1;->h()V

    return-void
.end method

.method public final setGlassOpacity(F)V
    .locals 2

    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {p1, v0, v1}, Lfk0;->q(FFF)F

    move-result p1

    iput p1, p0, LXA1;->c:F

    const/4 p1, 0x1

    iput-boolean p1, p0, LXA1;->o:Z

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
    iput p1, p0, LXA1;->b:I

    const/4 p1, 0x1

    iput-boolean p1, p0, LXA1;->o:Z

    return-void
.end method

.method public final setGlassType(Ljava/lang/String;)V
    .locals 1

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LXA1;->a:Ljava/lang/String;

    const/4 p1, 0x1

    iput-boolean p1, p0, LXA1;->o:Z

    return-void
.end method

.method public final setIsInteractive(Z)V
    .locals 0

    iput-boolean p1, p0, LXA1;->d:Z

    if-nez p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    const/high16 p1, 0x3f800000    # 1.0f

    invoke-virtual {p0, p1}, Landroid/view/View;->setScaleX(F)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setScaleY(F)V

    :cond_0
    return-void
.end method
