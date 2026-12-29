.class public final LIU0;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"

# interfaces
.implements Landroid/graphics/drawable/Drawable$Callback;
.implements Landroid/graphics/drawable/Animatable;


# static fields
.field public static final S:Ljava/util/List;

.field public static final T:Ljava/util/concurrent/ThreadPoolExecutor;


# instance fields
.field public A:Landroid/graphics/Bitmap;

.field public B:Landroid/graphics/Canvas;

.field public C:Landroid/graphics/Rect;

.field public D:Landroid/graphics/RectF;

.field public E:LCI0;

.field public F:Landroid/graphics/Rect;

.field public G:Landroid/graphics/Rect;

.field public H:Landroid/graphics/RectF;

.field public I:Landroid/graphics/RectF;

.field public J:Landroid/graphics/Matrix;

.field public final K:[F

.field public L:Landroid/graphics/Matrix;

.field public M:Z

.field public N:LNi;

.field public final O:Ljava/util/concurrent/Semaphore;

.field public final P:LPP;

.field public Q:F

.field public R:I

.field public a:LuU0;

.field public final b:LSU0;

.field public final c:Z

.field public d:Z

.field public e:Z

.field public final f:Ljava/util/ArrayList;

.field public g:LHS;

.field public h:Ljava/lang/String;

.field public i:LXx2;

.field public j:Ljava/util/Map;

.field public k:Ljava/lang/String;

.field public l:LCb0;

.field public m:Lx72;

.field public final n:LK71;

.field public o:Z

.field public p:Z

.field public q:LMC;

.field public r:I

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:LOG1;

.field public y:Z

.field public final z:Landroid/graphics/Matrix;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    const-string v0, "reduced-motion"

    const-string v1, "reducedmotion"

    const-string v2, "reduced motion"

    const-string v3, "reduced_motion"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LIU0;->S:Ljava/util/List;

    new-instance v1, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v7, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {v7}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    new-instance v8, LRU0;

    invoke-direct {v8}, LRU0;-><init>()V

    const/4 v2, 0x0

    const/4 v3, 0x2

    const-wide/16 v4, 0x23

    invoke-direct/range {v1 .. v8}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    sput-object v1, LIU0;->T:Ljava/util/concurrent/ThreadPoolExecutor;

    return-void
.end method

.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    new-instance v0, LSU0;

    invoke-direct {v0}, LSU0;-><init>()V

    iput-object v0, p0, LIU0;->b:LSU0;

    const/4 v1, 0x1

    iput-boolean v1, p0, LIU0;->c:Z

    const/4 v2, 0x0

    iput-boolean v2, p0, LIU0;->d:Z

    iput-boolean v2, p0, LIU0;->e:Z

    iput v1, p0, LIU0;->R:I

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, p0, LIU0;->f:Ljava/util/ArrayList;

    new-instance v3, LK71;

    const/16 v4, 0x14

    invoke-direct {v3, v4}, LK71;-><init>(I)V

    iput-object v3, p0, LIU0;->n:LK71;

    iput-boolean v2, p0, LIU0;->o:Z

    iput-boolean v1, p0, LIU0;->p:Z

    const/16 v3, 0xff

    iput v3, p0, LIU0;->r:I

    iput-boolean v2, p0, LIU0;->w:Z

    sget-object v3, LOG1;->a:LOG1;

    iput-object v3, p0, LIU0;->x:LOG1;

    iput-boolean v2, p0, LIU0;->y:Z

    new-instance v3, Landroid/graphics/Matrix;

    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    iput-object v3, p0, LIU0;->z:Landroid/graphics/Matrix;

    const/16 v3, 0x9

    new-array v3, v3, [F

    iput-object v3, p0, LIU0;->K:[F

    iput-boolean v2, p0, LIU0;->M:Z

    new-instance v2, LXP;

    const/4 v3, 0x3

    invoke-direct {v2, p0, v3}, LXP;-><init>(Ljava/lang/Object;I)V

    new-instance v3, Ljava/util/concurrent/Semaphore;

    invoke-direct {v3, v1}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    iput-object v3, p0, LIU0;->O:Ljava/util/concurrent/Semaphore;

    new-instance v1, LPP;

    const/16 v3, 0x1c

    invoke-direct {v1, p0, v3}, LPP;-><init>(Ljava/lang/Object;I)V

    iput-object v1, p0, LIU0;->P:LPP;

    const v1, -0x800001

    iput v1, p0, LIU0;->Q:F

    invoke-virtual {v0, v2}, LSU0;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-void
.end method

.method public static f(Landroid/graphics/Rect;Landroid/graphics/RectF;)V
    .locals 5

    iget v0, p1, Landroid/graphics/RectF;->left:F

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    move-result-wide v0

    double-to-int v0, v0

    iget v1, p1, Landroid/graphics/RectF;->top:F

    float-to-double v1, v1

    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    move-result-wide v1

    double-to-int v1, v1

    iget v2, p1, Landroid/graphics/RectF;->right:F

    float-to-double v2, v2

    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v2

    double-to-int v2, v2

    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    float-to-double v3, p1

    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v3

    double-to-int p1, v3

    invoke-virtual {p0, v0, v1, v2, p1}, Landroid/graphics/Rect;->set(IIII)V

    return-void
.end method

.method public static k(F)Z
    .locals 1

    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0}, Ljava/lang/Float;->isInfinite(F)Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final a(LXF0;Ljava/lang/Object;LHw0;)V
    .locals 6

    iget-object v0, p0, LIU0;->q:LMC;

    if-nez v0, :cond_0

    new-instance v0, LEU0;

    invoke-direct {v0, p0, p1, p2, p3}, LEU0;-><init>(LIU0;LXF0;Ljava/lang/Object;LHw0;)V

    iget-object p1, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    sget-object v1, LXF0;->c:LXF0;

    const/4 v2, 0x1

    if-ne p1, v1, :cond_1

    invoke-virtual {v0, p3, p2}, LMC;->g(LHw0;Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    iget-object v0, p1, LXF0;->b:LYF0;

    if-eqz v0, :cond_2

    invoke-interface {v0, p3, p2}, LYF0;->g(LHw0;Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LIU0;->q:LMC;

    new-instance v3, LXF0;

    const/4 v4, 0x0

    new-array v5, v4, [Ljava/lang/String;

    invoke-direct {v3, v5}, LXF0;-><init>([Ljava/lang/String;)V

    invoke-virtual {v1, p1, v4, v0, v3}, Lym;->c(LXF0;ILjava/util/ArrayList;LXF0;)V

    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p1

    if-ge v4, p1, :cond_3

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LXF0;

    iget-object p1, p1, LXF0;->b:LYF0;

    invoke-interface {p1, p3, p2}, LYF0;->g(LHw0;Ljava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result p1

    xor-int/2addr v2, p1

    :goto_1
    if-eqz v2, :cond_4

    invoke-virtual {p0}, LIU0;->invalidateSelf()V

    sget-object p1, LNU0;->C:Ljava/lang/Float;

    if-ne p2, p1, :cond_4

    iget-object p1, p0, LIU0;->b:LSU0;

    invoke-virtual {p1}, LSU0;->a()F

    move-result p1

    invoke-virtual {p0, p1}, LIU0;->w(F)V

    :cond_4
    return-void
.end method

.method public final b(Landroid/content/Context;)Z
    .locals 2

    iget-boolean v0, p0, LIU0;->d:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, LIU0;->c:Z

    if-eqz v0, :cond_2

    if-eqz p1, :cond_1

    sget-object v0, Ljl2;->a:Landroid/graphics/Matrix;

    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    const-string v0, "animator_duration_scale"

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {p1, v0, v1}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    move-result p1

    const/4 v0, 0x0

    cmpl-float p1, p1, v0

    if-eqz p1, :cond_2

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public final c()V
    .locals 31

    move-object/from16 v0, p0

    iget-object v3, v0, LIU0;->a:LuU0;

    if-nez v3, :cond_0

    return-void

    :cond_0
    new-instance v1, LMC;

    sget-object v2, LLI0;->a:LQz0;

    iget-object v2, v3, LuU0;->k:Landroid/graphics/Rect;

    move-object v4, v1

    new-instance v1, LKI0;

    move-object v5, v2

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    new-instance v12, LTb;

    invoke-direct {v12}, LTb;-><init>()V

    invoke-virtual {v5}, Landroid/graphics/Rect;->width()I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v5}, Landroid/graphics/Rect;->height()I

    move-result v5

    int-to-float v5, v5

    const/16 v27, 0x0

    const/16 v28, 0x1

    move-object v7, v4

    const-string v4, "__container"

    move/from16 v19, v5

    move/from16 v18, v6

    const-wide/16 v5, -0x1

    move-object v8, v7

    const/4 v7, 0x1

    move-object v10, v8

    const-wide/16 v8, -0x1

    move-object v11, v10

    const/4 v10, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x1

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    move-object/from16 v22, v11

    move-object v11, v2

    move-object/from16 v29, v22

    move-object/from16 v22, v2

    move-object/from16 v30, v29

    invoke-direct/range {v1 .. v28}, LKI0;-><init>(Ljava/util/List;LuU0;Ljava/lang/String;JIJLjava/lang/String;Ljava/util/List;LTb;IIIFFFFLNb;LbA2;Ljava/util/List;ILOb;ZLxZ1;LsN;I)V

    iget-object v2, v3, LuU0;->j:Ljava/util/ArrayList;

    move-object/from16 v4, v30

    invoke-direct {v4, v0, v1, v2, v3}, LMC;-><init>(LIU0;LKI0;Ljava/util/List;LuU0;)V

    iput-object v4, v0, LIU0;->q:LMC;

    iget-boolean v1, v0, LIU0;->t:Z

    if-eqz v1, :cond_1

    const/4 v1, 0x1

    invoke-virtual {v4, v1}, LMC;->q(Z)V

    :cond_1
    iget-object v1, v0, LIU0;->q:LMC;

    iget-boolean v2, v0, LIU0;->p:Z

    iput-boolean v2, v1, LMC;->L:Z

    return-void
.end method

.method public final d()V
    .locals 3

    iget-object v0, p0, LIU0;->b:LSU0;

    iget-boolean v1, v0, LSU0;->m:Z

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LSU0;->cancel()V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v1, 0x1

    iput v1, p0, LIU0;->R:I

    :cond_0
    const/4 v1, 0x0

    iput-object v1, p0, LIU0;->a:LuU0;

    iput-object v1, p0, LIU0;->q:LMC;

    iput-object v1, p0, LIU0;->g:LHS;

    const v2, -0x800001

    iput v2, p0, LIU0;->Q:F

    iput-object v1, v0, LSU0;->l:LuU0;

    const/high16 v1, -0x31000000

    iput v1, v0, LSU0;->j:F

    const/high16 v1, 0x4f000000

    iput v1, v0, LSU0;->k:F

    invoke-virtual {p0}, LIU0;->invalidateSelf()V

    return-void
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 10

    iget-object v0, p0, LIU0;->q:LMC;

    if-nez v0, :cond_0

    goto/16 :goto_7

    :cond_0
    iget-object v1, p0, LIU0;->N:LNi;

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    sget-object v1, LNi;->a:LNi;

    :goto_0
    sget-object v2, LNi;->b:LNi;

    const/4 v3, 0x0

    if-ne v1, v2, :cond_2

    const/4 v1, 0x1

    goto :goto_1

    :cond_2
    move v1, v3

    :goto_1
    iget-object v2, p0, LIU0;->P:LPP;

    sget-object v4, LIU0;->T:Ljava/util/concurrent/ThreadPoolExecutor;

    iget-object v5, p0, LIU0;->O:Ljava/util/concurrent/Semaphore;

    iget-object v6, p0, LIU0;->b:LSU0;

    if-eqz v1, :cond_3

    :try_start_0
    invoke-virtual {v5}, Ljava/util/concurrent/Semaphore;->acquire()V

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_6

    :cond_3
    :goto_2
    if-eqz v1, :cond_5

    iget-object v7, p0, LIU0;->a:LuU0;

    if-nez v7, :cond_4

    goto :goto_3

    :cond_4
    iget v8, p0, LIU0;->Q:F

    invoke-virtual {v6}, LSU0;->a()F

    move-result v9

    iput v9, p0, LIU0;->Q:F

    invoke-virtual {v7}, LuU0;->b()F

    move-result v7

    sub-float/2addr v9, v8

    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    move-result v8

    mul-float/2addr v8, v7

    const/high16 v7, 0x42480000    # 50.0f

    cmpl-float v7, v8, v7

    if-ltz v7, :cond_5

    invoke-virtual {v6}, LSU0;->a()F

    move-result v7

    invoke-virtual {p0, v7}, LIU0;->w(F)V

    :cond_5
    :goto_3
    iget-boolean v7, p0, LIU0;->e:Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v7, :cond_7

    :try_start_1
    iget-boolean v7, p0, LIU0;->y:Z

    if-eqz v7, :cond_6

    invoke-virtual {p0, p1, v0}, LIU0;->n(Landroid/graphics/Canvas;LMC;)V

    goto :goto_4

    :cond_6
    invoke-virtual {p0, p1}, LIU0;->g(Landroid/graphics/Canvas;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_4

    :catchall_1
    :try_start_2
    sget-object p1, LAS0;->a:LzS0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_4

    :cond_7
    iget-boolean v7, p0, LIU0;->y:Z

    if-eqz v7, :cond_8

    invoke-virtual {p0, p1, v0}, LIU0;->n(Landroid/graphics/Canvas;LMC;)V

    goto :goto_4

    :cond_8
    invoke-virtual {p0, p1}, LIU0;->g(Landroid/graphics/Canvas;)V

    :goto_4
    iput-boolean v3, p0, LIU0;->M:Z
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v1, :cond_a

    invoke-virtual {v5}, Ljava/util/concurrent/Semaphore;->release()V

    iget p1, v0, LMC;->K:F

    invoke-virtual {v6}, LSU0;->a()F

    move-result v0

    cmpl-float p1, p1, v0

    if-eqz p1, :cond_a

    :goto_5
    invoke-virtual {v4, v2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    goto :goto_7

    :goto_6
    if-eqz v1, :cond_9

    invoke-virtual {v5}, Ljava/util/concurrent/Semaphore;->release()V

    iget v0, v0, LMC;->K:F

    invoke-virtual {v6}, LSU0;->a()F

    move-result v1

    cmpl-float v0, v0, v1

    if-eqz v0, :cond_9

    invoke-virtual {v4, v2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    :cond_9
    throw p1

    :catch_0
    if-eqz v1, :cond_a

    invoke-virtual {v5}, Ljava/util/concurrent/Semaphore;->release()V

    iget p1, v0, LMC;->K:F

    invoke-virtual {v6}, LSU0;->a()F

    move-result v0

    cmpl-float p1, p1, v0

    if-eqz p1, :cond_a

    goto :goto_5

    :cond_a
    :goto_7
    return-void
.end method

.method public final e()V
    .locals 7

    iget-object v0, p0, LIU0;->a:LuU0;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, LIU0;->x:LOG1;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-boolean v3, v0, LuU0;->o:Z

    iget v0, v0, LuU0;->p:I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eq v1, v5, :cond_3

    const/4 v6, 0x2

    if-eq v1, v6, :cond_1

    if-eqz v3, :cond_2

    const/16 v1, 0x1c

    if-ge v2, v1, :cond_2

    :cond_1
    :goto_0
    move v4, v5

    goto :goto_1

    :cond_2
    const/4 v1, 0x4

    if-le v0, v1, :cond_3

    goto :goto_0

    :cond_3
    :goto_1
    iput-boolean v4, p0, LIU0;->y:Z

    return-void
.end method

.method public final g(Landroid/graphics/Canvas;)V
    .locals 6

    iget-object v0, p0, LIU0;->q:LMC;

    iget-object v1, p0, LIU0;->a:LuU0;

    if-eqz v0, :cond_2

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, p0, LIU0;->z:Landroid/graphics/Matrix;

    invoke-virtual {v2}, Landroid/graphics/Matrix;->reset()V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v3}, Landroid/graphics/Rect;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    move-result v4

    int-to-float v4, v4

    iget-object v5, v1, LuU0;->k:Landroid/graphics/Rect;

    invoke-virtual {v5}, Landroid/graphics/Rect;->width()I

    move-result v5

    int-to-float v5, v5

    div-float/2addr v4, v5

    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    move-result v5

    int-to-float v5, v5

    iget-object v1, v1, LuU0;->k:Landroid/graphics/Rect;

    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v5, v1

    iget v1, v3, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    iget v3, v3, Landroid/graphics/Rect;->top:I

    int-to-float v3, v3

    invoke-virtual {v2, v1, v3}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    invoke-virtual {v2, v4, v5}, Landroid/graphics/Matrix;->preScale(FF)Z

    :cond_1
    iget v1, p0, LIU0;->r:I

    const/4 v3, 0x0

    invoke-virtual {v0, p1, v2, v1, v3}, Lym;->h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final getAlpha()I
    .locals 1

    iget v0, p0, LIU0;->r:I

    return v0
.end method

.method public final getIntrinsicHeight()I
    .locals 1

    iget-object v0, p0, LIU0;->a:LuU0;

    if-nez v0, :cond_0

    const/4 v0, -0x1

    return v0

    :cond_0
    iget-object v0, v0, LuU0;->k:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    return v0
.end method

.method public final getIntrinsicWidth()I
    .locals 1

    iget-object v0, p0, LIU0;->a:LuU0;

    if-nez v0, :cond_0

    const/4 v0, -0x1

    return v0

    :cond_0
    iget-object v0, v0, LuU0;->k:Landroid/graphics/Rect;

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    return v0
.end method

.method public final getOpacity()I
    .locals 1

    const/4 v0, -0x3

    return v0
.end method

.method public final h()Landroid/content/Context;
    .locals 3

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    instance-of v2, v0, Landroid/view/View;

    if-eqz v2, :cond_1

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    return-object v0

    :cond_1
    return-object v1
.end method

.method public final i()LXx2;
    .locals 6

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    iget-object v0, p0, LIU0;->i:LXx2;

    if-nez v0, :cond_2

    new-instance v0, LXx2;

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v1

    iget-object v2, p0, LIU0;->l:LCb0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v3, LHw0;

    const/16 v4, 0x18

    const/4 v5, 0x0

    invoke-direct {v3, v4, v5}, LHw0;-><init>(IZ)V

    iput-object v3, v0, LXx2;->a:Ljava/lang/Object;

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    iput-object v3, v0, LXx2;->b:Ljava/lang/Object;

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    iput-object v3, v0, LXx2;->c:Ljava/lang/Object;

    const-string v3, ".ttf"

    iput-object v3, v0, LXx2;->f:Ljava/lang/Object;

    iput-object v2, v0, LXx2;->e:Ljava/lang/Object;

    instance-of v2, v1, Landroid/view/View;

    if-nez v2, :cond_1

    const-string v1, "LottieDrawable must be inside of a view for images to work."

    invoke-static {v1}, LAS0;->b(Ljava/lang/String;)V

    const/4 v1, 0x0

    iput-object v1, v0, LXx2;->d:Ljava/lang/Object;

    goto :goto_0

    :cond_1
    check-cast v1, Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v1

    iput-object v1, v0, LXx2;->d:Ljava/lang/Object;

    :goto_0
    iput-object v0, p0, LIU0;->i:LXx2;

    iget-object v1, p0, LIU0;->k:Ljava/lang/String;

    if-eqz v1, :cond_2

    iput-object v1, v0, LXx2;->f:Ljava/lang/Object;

    :cond_2
    iget-object v0, p0, LIU0;->i:LXx2;

    return-object v0
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-interface {p1, p0}, Landroid/graphics/drawable/Drawable$Callback;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public final invalidateSelf()V
    .locals 1

    iget-boolean v0, p0, LIU0;->M:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LIU0;->M:Z

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0, p0}, Landroid/graphics/drawable/Drawable$Callback;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final isRunning()Z
    .locals 1

    invoke-virtual {p0}, LIU0;->j()Z

    move-result v0

    return v0
.end method

.method public final j()Z
    .locals 1

    iget-object v0, p0, LIU0;->b:LSU0;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget-boolean v0, v0, LSU0;->m:Z

    return v0
.end method

.method public final l()V
    .locals 4

    iget-object v0, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, LIU0;->b:LSU0;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LSU0;->g(Z)V

    iget-object v2, v0, LSU0;->c:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/animation/Animator$AnimatorPauseListener;

    invoke-interface {v3, v0}, Landroid/animation/Animator$AnimatorPauseListener;->onAnimationPause(Landroid/animation/Animator;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    if-nez v0, :cond_1

    iput v1, p0, LIU0;->R:I

    :cond_1
    return-void
.end method

.method public final m()V
    .locals 5

    iget-object v0, p0, LIU0;->q:LMC;

    if-nez v0, :cond_0

    new-instance v0, LGU0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LGU0;-><init>(LIU0;I)V

    iget-object v1, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    invoke-virtual {p0}, LIU0;->e()V

    invoke-virtual {p0}, LIU0;->h()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0, v0}, LIU0;->b(Landroid/content/Context;)Z

    move-result v0

    const/4 v1, 0x1

    iget-object v2, p0, LIU0;->b:LSU0;

    if-nez v0, :cond_1

    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->getRepeatCount()I

    move-result v0

    if-nez v0, :cond_6

    :cond_1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    if-eqz v0, :cond_5

    iput-boolean v1, v2, LSU0;->m:Z

    invoke-virtual {v2}, LSU0;->d()Z

    move-result v0

    iget-object v3, v2, LSU0;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/animation/Animator$AnimatorListener;

    invoke-interface {v4, v2, v0}, Landroid/animation/Animator$AnimatorListener;->onAnimationStart(Landroid/animation/Animator;Z)V

    goto :goto_0

    :cond_2
    invoke-virtual {v2}, LSU0;->d()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v2}, LSU0;->b()F

    move-result v0

    goto :goto_1

    :cond_3
    invoke-virtual {v2}, LSU0;->c()F

    move-result v0

    :goto_1
    float-to-int v0, v0

    int-to-float v0, v0

    invoke-virtual {v2, v0}, LSU0;->h(F)V

    const-wide/16 v3, 0x0

    iput-wide v3, v2, LSU0;->f:J

    const/4 v0, 0x0

    iput v0, v2, LSU0;->i:I

    iget-boolean v3, v2, LSU0;->m:Z

    if-eqz v3, :cond_4

    invoke-virtual {v2, v0}, LSU0;->g(Z)V

    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    :cond_4
    iput v1, p0, LIU0;->R:I

    goto :goto_2

    :cond_5
    const/4 v0, 0x2

    iput v0, p0, LIU0;->R:I

    :cond_6
    :goto_2
    invoke-virtual {p0}, LIU0;->h()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0, v0}, LIU0;->b(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_b

    sget-object v0, LIU0;->S:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v3, 0x0

    :cond_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    iget-object v4, p0, LIU0;->a:LuU0;

    invoke-virtual {v4, v3}, LuU0;->d(Ljava/lang/String;)LhW0;

    move-result-object v3

    if-eqz v3, :cond_7

    :cond_8
    if-eqz v3, :cond_9

    iget v0, v3, LhW0;->b:F

    float-to-int v0, v0

    invoke-virtual {p0, v0}, LIU0;->p(I)V

    goto :goto_4

    :cond_9
    iget v0, v2, LSU0;->d:F

    const/4 v3, 0x0

    cmpg-float v0, v0, v3

    if-gez v0, :cond_a

    invoke-virtual {v2}, LSU0;->c()F

    move-result v0

    goto :goto_3

    :cond_a
    invoke-virtual {v2}, LSU0;->b()F

    move-result v0

    :goto_3
    float-to-int v0, v0

    invoke-virtual {p0, v0}, LIU0;->p(I)V

    :goto_4
    invoke-virtual {v2, v1}, LSU0;->g(Z)V

    invoke-virtual {v2}, LSU0;->d()Z

    move-result v0

    invoke-virtual {v2, v0}, LSU0;->e(Z)V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    if-nez v0, :cond_b

    iput v1, p0, LIU0;->R:I

    :cond_b
    return-void
.end method

.method public final n(Landroid/graphics/Canvas;LMC;)V
    .locals 11

    iget-object v0, p0, LIU0;->a:LuU0;

    if-eqz v0, :cond_10

    if-nez p2, :cond_0

    goto/16 :goto_7

    :cond_0
    iget-object v0, p0, LIU0;->B:Landroid/graphics/Canvas;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, Landroid/graphics/Canvas;

    invoke-direct {v0}, Landroid/graphics/Canvas;-><init>()V

    iput-object v0, p0, LIU0;->B:Landroid/graphics/Canvas;

    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, LIU0;->I:Landroid/graphics/RectF;

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, LIU0;->J:Landroid/graphics/Matrix;

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, LIU0;->L:Landroid/graphics/Matrix;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, LIU0;->C:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, LIU0;->D:Landroid/graphics/RectF;

    new-instance v0, LCI0;

    invoke-direct {v0}, LCI0;-><init>()V

    iput-object v0, p0, LIU0;->E:LCI0;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, LIU0;->F:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, LIU0;->G:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, LIU0;->H:Landroid/graphics/RectF;

    :goto_0
    iget-object v0, p0, LIU0;->J:Landroid/graphics/Matrix;

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->getMatrix(Landroid/graphics/Matrix;)V

    iget-object v0, p0, LIU0;->C:Landroid/graphics/Rect;

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    iget-object v0, p0, LIU0;->C:Landroid/graphics/Rect;

    iget-object v1, p0, LIU0;->D:Landroid/graphics/RectF;

    iget v2, v0, Landroid/graphics/Rect;->left:I

    int-to-float v2, v2

    iget v3, v0, Landroid/graphics/Rect;->top:I

    int-to-float v3, v3

    iget v4, v0, Landroid/graphics/Rect;->right:I

    int-to-float v4, v4

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    int-to-float v0, v0

    invoke-virtual {v1, v2, v3, v4, v0}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object v0, p0, LIU0;->J:Landroid/graphics/Matrix;

    iget-object v1, p0, LIU0;->D:Landroid/graphics/RectF;

    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    iget-object v0, p0, LIU0;->D:Landroid/graphics/RectF;

    iget-object v1, p0, LIU0;->C:Landroid/graphics/Rect;

    invoke-static {v1, v0}, LIU0;->f(Landroid/graphics/Rect;Landroid/graphics/RectF;)V

    iget-boolean v0, p0, LIU0;->p:Z

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    iget-object v0, p0, LIU0;->I:Landroid/graphics/RectF;

    invoke-virtual {p0}, LIU0;->getIntrinsicWidth()I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {p0}, LIU0;->getIntrinsicHeight()I

    move-result v4

    int-to-float v4, v4

    const/4 v5, 0x0

    invoke-virtual {v0, v5, v5, v3, v4}, Landroid/graphics/RectF;->set(FFFF)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, LIU0;->I:Landroid/graphics/RectF;

    invoke-virtual {p2, v0, v1, v2}, LMC;->e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    :goto_1
    iget-object v0, p0, LIU0;->J:Landroid/graphics/Matrix;

    iget-object v3, p0, LIU0;->I:Landroid/graphics/RectF;

    invoke-virtual {v0, v3}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {p0}, LIU0;->getIntrinsicWidth()I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v3, v4

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0}, LIU0;->getIntrinsicHeight()I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v0, v4

    iget-object v4, p0, LIU0;->I:Landroid/graphics/RectF;

    iget v5, v4, Landroid/graphics/RectF;->left:F

    mul-float/2addr v5, v3

    iget v6, v4, Landroid/graphics/RectF;->top:F

    mul-float/2addr v6, v0

    iget v7, v4, Landroid/graphics/RectF;->right:F

    mul-float/2addr v7, v3

    iget v8, v4, Landroid/graphics/RectF;->bottom:F

    mul-float/2addr v8, v0

    invoke-virtual {v4, v5, v6, v7, v8}, Landroid/graphics/RectF;->set(FFFF)V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v4

    instance-of v5, v4, Landroid/view/View;

    const/4 v6, 0x1

    if-nez v5, :cond_4

    :cond_3
    move v4, v2

    goto :goto_2

    :cond_4
    check-cast v4, Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    instance-of v5, v4, Landroid/view/ViewGroup;

    if-eqz v5, :cond_3

    check-cast v4, Landroid/view/ViewGroup;

    invoke-virtual {v4}, Landroid/view/ViewGroup;->getClipChildren()Z

    move-result v4

    xor-int/2addr v4, v6

    :goto_2
    if-nez v4, :cond_5

    iget-object v4, p0, LIU0;->I:Landroid/graphics/RectF;

    iget-object v5, p0, LIU0;->C:Landroid/graphics/Rect;

    iget v7, v5, Landroid/graphics/Rect;->left:I

    int-to-float v7, v7

    iget v8, v5, Landroid/graphics/Rect;->top:I

    int-to-float v8, v8

    iget v9, v5, Landroid/graphics/Rect;->right:I

    int-to-float v9, v9

    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    int-to-float v5, v5

    invoke-virtual {v4, v7, v8, v9, v5}, Landroid/graphics/RectF;->intersect(FFFF)Z

    :cond_5
    iget-object v4, p0, LIU0;->I:Landroid/graphics/RectF;

    iget v5, v4, Landroid/graphics/RectF;->left:F

    invoke-static {v5}, LIU0;->k(F)Z

    move-result v5

    if-eqz v5, :cond_6

    iget v5, v4, Landroid/graphics/RectF;->top:F

    invoke-static {v5}, LIU0;->k(F)Z

    move-result v5

    if-eqz v5, :cond_6

    iget v5, v4, Landroid/graphics/RectF;->right:F

    invoke-static {v5}, LIU0;->k(F)Z

    move-result v5

    if-eqz v5, :cond_6

    iget v4, v4, Landroid/graphics/RectF;->bottom:F

    invoke-static {v4}, LIU0;->k(F)Z

    move-result v4

    if-eqz v4, :cond_6

    move v4, v6

    goto :goto_3

    :cond_6
    move v4, v2

    :goto_3
    if-nez v4, :cond_7

    const-string p1, "Skipping software rendering: transformed bounds contain non-finite values."

    invoke-static {p1}, LAS0;->b(Ljava/lang/String;)V

    return-void

    :cond_7
    iget-object v4, p0, LIU0;->I:Landroid/graphics/RectF;

    invoke-virtual {v4}, Landroid/graphics/RectF;->width()F

    move-result v4

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v4

    double-to-int v4, v4

    iget-object v5, p0, LIU0;->I:Landroid/graphics/RectF;

    invoke-virtual {v5}, Landroid/graphics/RectF;->height()F

    move-result v5

    float-to-double v7, v5

    invoke-static {v7, v8}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v7

    double-to-int v5, v7

    if-lez v4, :cond_f

    if-gtz v5, :cond_8

    goto/16 :goto_6

    :cond_8
    int-to-long v7, v4

    int-to-long v9, v5

    mul-long/2addr v7, v9

    const-wide/32 v9, 0x2faf080

    cmp-long v9, v7, v9

    if-lez v9, :cond_9

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Skipping software rendering: bitmap request exceeds safe pixel count ("

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p2, ")"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LAS0;->b(Ljava/lang/String;)V

    return-void

    :cond_9
    iget-object v7, p0, LIU0;->A:Landroid/graphics/Bitmap;

    if-eqz v7, :cond_c

    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v7

    if-lt v7, v4, :cond_c

    iget-object v7, p0, LIU0;->A:Landroid/graphics/Bitmap;

    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v7

    if-ge v7, v5, :cond_a

    goto :goto_4

    :cond_a
    iget-object v7, p0, LIU0;->A:Landroid/graphics/Bitmap;

    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v7

    if-gt v7, v4, :cond_b

    iget-object v7, p0, LIU0;->A:Landroid/graphics/Bitmap;

    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v7

    if-le v7, v5, :cond_d

    :cond_b
    iget-object v7, p0, LIU0;->A:Landroid/graphics/Bitmap;

    invoke-static {v7, v2, v2, v4, v5}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    move-result-object v7

    iput-object v7, p0, LIU0;->A:Landroid/graphics/Bitmap;

    iget-object v8, p0, LIU0;->B:Landroid/graphics/Canvas;

    invoke-virtual {v8, v7}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    iput-boolean v6, p0, LIU0;->M:Z

    goto :goto_5

    :cond_c
    :goto_4
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v4, v5, v7}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v7

    iput-object v7, p0, LIU0;->A:Landroid/graphics/Bitmap;

    iget-object v8, p0, LIU0;->B:Landroid/graphics/Canvas;

    invoke-virtual {v8, v7}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    iput-boolean v6, p0, LIU0;->M:Z

    :cond_d
    :goto_5
    iget-boolean v6, p0, LIU0;->M:Z

    if-eqz v6, :cond_e

    iget-object v6, p0, LIU0;->J:Landroid/graphics/Matrix;

    iget-object v7, p0, LIU0;->K:[F

    invoke-virtual {v6, v7}, Landroid/graphics/Matrix;->getValues([F)V

    aget v6, v7, v2

    const/4 v8, 0x4

    aget v7, v7, v8

    iget-object v8, p0, LIU0;->J:Landroid/graphics/Matrix;

    iget-object v9, p0, LIU0;->z:Landroid/graphics/Matrix;

    invoke-virtual {v9, v8}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    invoke-virtual {v9, v3, v0}, Landroid/graphics/Matrix;->preScale(FF)Z

    iget-object v0, p0, LIU0;->I:Landroid/graphics/RectF;

    iget v3, v0, Landroid/graphics/RectF;->left:F

    neg-float v3, v3

    iget v0, v0, Landroid/graphics/RectF;->top:F

    neg-float v0, v0

    invoke-virtual {v9, v3, v0}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    const/high16 v0, 0x3f800000    # 1.0f

    div-float v3, v0, v6

    div-float/2addr v0, v7

    invoke-virtual {v9, v3, v0}, Landroid/graphics/Matrix;->postScale(FF)Z

    iget-object v0, p0, LIU0;->A:Landroid/graphics/Bitmap;

    invoke-virtual {v0, v2}, Landroid/graphics/Bitmap;->eraseColor(I)V

    iget-object v0, p0, LIU0;->B:Landroid/graphics/Canvas;

    sget-object v3, Ljl2;->a:Landroid/graphics/Matrix;

    invoke-virtual {v0, v3}, Landroid/graphics/Canvas;->setMatrix(Landroid/graphics/Matrix;)V

    iget-object v0, p0, LIU0;->B:Landroid/graphics/Canvas;

    invoke-virtual {v0, v6, v7}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v0, p0, LIU0;->B:Landroid/graphics/Canvas;

    iget v3, p0, LIU0;->r:I

    invoke-virtual {p2, v0, v9, v3, v1}, Lym;->h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V

    iget-object p2, p0, LIU0;->J:Landroid/graphics/Matrix;

    iget-object v0, p0, LIU0;->L:Landroid/graphics/Matrix;

    invoke-virtual {p2, v0}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    iget-object p2, p0, LIU0;->L:Landroid/graphics/Matrix;

    iget-object v0, p0, LIU0;->H:Landroid/graphics/RectF;

    iget-object v1, p0, LIU0;->I:Landroid/graphics/RectF;

    invoke-virtual {p2, v0, v1}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z

    iget-object p2, p0, LIU0;->H:Landroid/graphics/RectF;

    iget-object v0, p0, LIU0;->G:Landroid/graphics/Rect;

    invoke-static {v0, p2}, LIU0;->f(Landroid/graphics/Rect;Landroid/graphics/RectF;)V

    :cond_e
    iget-object p2, p0, LIU0;->F:Landroid/graphics/Rect;

    invoke-virtual {p2, v2, v2, v4, v5}, Landroid/graphics/Rect;->set(IIII)V

    iget-object p2, p0, LIU0;->A:Landroid/graphics/Bitmap;

    iget-object v0, p0, LIU0;->F:Landroid/graphics/Rect;

    iget-object v1, p0, LIU0;->G:Landroid/graphics/Rect;

    iget-object v2, p0, LIU0;->E:LCI0;

    invoke-virtual {p1, p2, v0, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    return-void

    :cond_f
    :goto_6
    const-string p1, "Skipping software rendering: transformed bounds have negative values."

    invoke-static {p1}, LAS0;->b(Ljava/lang/String;)V

    :cond_10
    :goto_7
    return-void
.end method

.method public final o()V
    .locals 5

    iget-object v0, p0, LIU0;->q:LMC;

    if-nez v0, :cond_0

    new-instance v0, LGU0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LGU0;-><init>(LIU0;I)V

    iget-object v1, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    invoke-virtual {p0}, LIU0;->e()V

    invoke-virtual {p0}, LIU0;->h()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0, v0}, LIU0;->b(Landroid/content/Context;)Z

    move-result v0

    const/4 v1, 0x1

    iget-object v2, p0, LIU0;->b:LSU0;

    if-nez v0, :cond_1

    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->getRepeatCount()I

    move-result v0

    if-nez v0, :cond_6

    :cond_1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    if-eqz v0, :cond_5

    iput-boolean v1, v2, LSU0;->m:Z

    const/4 v0, 0x0

    invoke-virtual {v2, v0}, LSU0;->g(Z)V

    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    const-wide/16 v3, 0x0

    iput-wide v3, v2, LSU0;->f:J

    invoke-virtual {v2}, LSU0;->d()Z

    move-result v0

    if-eqz v0, :cond_2

    iget v0, v2, LSU0;->h:F

    invoke-virtual {v2}, LSU0;->c()F

    move-result v3

    cmpl-float v0, v0, v3

    if-nez v0, :cond_2

    invoke-virtual {v2}, LSU0;->b()F

    move-result v0

    invoke-virtual {v2, v0}, LSU0;->h(F)V

    goto :goto_0

    :cond_2
    invoke-virtual {v2}, LSU0;->d()Z

    move-result v0

    if-nez v0, :cond_3

    iget v0, v2, LSU0;->h:F

    invoke-virtual {v2}, LSU0;->b()F

    move-result v3

    cmpl-float v0, v0, v3

    if-nez v0, :cond_3

    invoke-virtual {v2}, LSU0;->c()F

    move-result v0

    invoke-virtual {v2, v0}, LSU0;->h(F)V

    :cond_3
    :goto_0
    iget-object v0, v2, LSU0;->c:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/animation/Animator$AnimatorPauseListener;

    invoke-interface {v3, v2}, Landroid/animation/Animator$AnimatorPauseListener;->onAnimationResume(Landroid/animation/Animator;)V

    goto :goto_1

    :cond_4
    iput v1, p0, LIU0;->R:I

    goto :goto_2

    :cond_5
    const/4 v0, 0x3

    iput v0, p0, LIU0;->R:I

    :cond_6
    :goto_2
    invoke-virtual {p0}, LIU0;->h()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0, v0}, LIU0;->b(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_8

    iget v0, v2, LSU0;->d:F

    const/4 v3, 0x0

    cmpg-float v0, v0, v3

    if-gez v0, :cond_7

    invoke-virtual {v2}, LSU0;->c()F

    move-result v0

    goto :goto_3

    :cond_7
    invoke-virtual {v2}, LSU0;->b()F

    move-result v0

    :goto_3
    float-to-int v0, v0

    invoke-virtual {p0, v0}, LIU0;->p(I)V

    invoke-virtual {v2, v1}, LSU0;->g(Z)V

    invoke-virtual {v2}, LSU0;->d()Z

    move-result v0

    invoke-virtual {v2, v0}, LSU0;->e(Z)V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    if-nez v0, :cond_8

    iput v1, p0, LIU0;->R:I

    :cond_8
    return-void
.end method

.method public final p(I)V
    .locals 2

    iget-object v0, p0, LIU0;->a:LuU0;

    if-nez v0, :cond_0

    new-instance v0, LDU0;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p1, v1}, LDU0;-><init>(LIU0;II)V

    iget-object p1, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    iget-object v0, p0, LIU0;->b:LSU0;

    int-to-float p1, p1

    invoke-virtual {v0, p1}, LSU0;->h(F)V

    return-void
.end method

.method public final q(I)V
    .locals 2

    iget-object v0, p0, LIU0;->a:LuU0;

    if-nez v0, :cond_0

    new-instance v0, LDU0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LDU0;-><init>(LIU0;II)V

    iget-object p1, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    int-to-float p1, p1

    const v0, 0x3f7d70a4    # 0.99f

    add-float/2addr p1, v0

    iget-object v0, p0, LIU0;->b:LSU0;

    iget v1, v0, LSU0;->j:F

    invoke-virtual {v0, v1, p1}, LSU0;->i(FF)V

    return-void
.end method

.method public final r(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, LIU0;->a:LuU0;

    if-nez v0, :cond_0

    new-instance v0, LBU0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, LBU0;-><init>(LIU0;Ljava/lang/String;I)V

    iget-object p1, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    invoke-virtual {v0, p1}, LuU0;->d(Ljava/lang/String;)LhW0;

    move-result-object v0

    if-eqz v0, :cond_1

    iget p1, v0, LhW0;->b:F

    iget v0, v0, LhW0;->c:F

    add-float/2addr p1, v0

    float-to-int p1, p1

    invoke-virtual {p0, p1}, LIU0;->q(I)V

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Cannot find marker with name "

    const-string v2, "."

    invoke-static {v1, p1, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final s(II)V
    .locals 1

    iget-object v0, p0, LIU0;->a:LuU0;

    if-nez v0, :cond_0

    new-instance v0, LCU0;

    invoke-direct {v0, p0, p1, p2}, LCU0;-><init>(LIU0;II)V

    iget-object p1, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    int-to-float p1, p1

    int-to-float p2, p2

    const v0, 0x3f7d70a4    # 0.99f

    add-float/2addr p2, v0

    iget-object v0, p0, LIU0;->b:LSU0;

    invoke-virtual {v0, p1, p2}, LSU0;->i(FF)V

    return-void
.end method

.method public final scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V
    .locals 0

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-interface {p1, p0, p2, p3, p4}, Landroid/graphics/drawable/Drawable$Callback;->scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V

    return-void
.end method

.method public final setAlpha(I)V
    .locals 0

    iput p1, p0, LIU0;->r:I

    invoke-virtual {p0}, LIU0;->invalidateSelf()V

    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    const-string p1, "Use addColorFilter instead."

    invoke-static {p1}, LAS0;->b(Ljava/lang/String;)V

    return-void
.end method

.method public final setVisible(ZZ)Z
    .locals 2

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    invoke-super {p0, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    move-result p2

    const/4 v1, 0x3

    if-eqz p1, :cond_1

    iget p1, p0, LIU0;->R:I

    const/4 v0, 0x2

    if-ne p1, v0, :cond_0

    invoke-virtual {p0}, LIU0;->m()V

    return p2

    :cond_0
    if-ne p1, v1, :cond_3

    invoke-virtual {p0}, LIU0;->o()V

    return p2

    :cond_1
    iget-object p1, p0, LIU0;->b:LSU0;

    iget-boolean p1, p1, LSU0;->m:Z

    if-eqz p1, :cond_2

    invoke-virtual {p0}, LIU0;->l()V

    iput v1, p0, LIU0;->R:I

    return p2

    :cond_2
    if-eqz v0, :cond_3

    const/4 p1, 0x1

    iput p1, p0, LIU0;->R:I

    :cond_3
    return p2
.end method

.method public final start()V
    .locals 2

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v0

    instance-of v1, v0, Landroid/view/View;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, LIU0;->m()V

    return-void
.end method

.method public final stop()V
    .locals 3

    iget-object v0, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, LIU0;->b:LSU0;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LSU0;->g(Z)V

    invoke-virtual {v0}, LSU0;->d()Z

    move-result v2

    invoke-virtual {v0, v2}, LSU0;->e(Z)V

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    if-nez v0, :cond_0

    iput v1, p0, LIU0;->R:I

    :cond_0
    return-void
.end method

.method public final t(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, LIU0;->a:LuU0;

    if-nez v0, :cond_0

    new-instance v0, LBU0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LBU0;-><init>(LIU0;Ljava/lang/String;I)V

    iget-object p1, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    invoke-virtual {v0, p1}, LuU0;->d(Ljava/lang/String;)LhW0;

    move-result-object v0

    if-eqz v0, :cond_1

    iget p1, v0, LhW0;->b:F

    float-to-int p1, p1

    iget v0, v0, LhW0;->c:F

    float-to-int v0, v0

    add-int/2addr v0, p1

    invoke-virtual {p0, p1, v0}, LIU0;->s(II)V

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Cannot find marker with name "

    const-string v2, "."

    invoke-static {v1, p1, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final u(I)V
    .locals 2

    iget-object v0, p0, LIU0;->a:LuU0;

    if-nez v0, :cond_0

    new-instance v0, LDU0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, LDU0;-><init>(LIU0;II)V

    iget-object p1, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    int-to-float p1, p1

    iget-object v0, p0, LIU0;->b:LSU0;

    iget v1, v0, LSU0;->k:F

    float-to-int v1, v1

    int-to-float v1, v1

    invoke-virtual {v0, p1, v1}, LSU0;->i(FF)V

    return-void
.end method

.method public final unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V
    .locals 0

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-interface {p1, p0, p2}, Landroid/graphics/drawable/Drawable$Callback;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V

    return-void
.end method

.method public final v(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, LIU0;->a:LuU0;

    if-nez v0, :cond_0

    new-instance v0, LBU0;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p1, v1}, LBU0;-><init>(LIU0;Ljava/lang/String;I)V

    iget-object p1, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    invoke-virtual {v0, p1}, LuU0;->d(Ljava/lang/String;)LhW0;

    move-result-object v0

    if-eqz v0, :cond_1

    iget p1, v0, LhW0;->b:F

    float-to-int p1, p1

    invoke-virtual {p0, p1}, LIU0;->u(I)V

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Cannot find marker with name "

    const-string v2, "."

    invoke-static {v1, p1, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final w(F)V
    .locals 2

    iget-object v0, p0, LIU0;->a:LuU0;

    if-nez v0, :cond_0

    new-instance v0, LFU0;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p1, v1}, LFU0;-><init>(LIU0;FI)V

    iget-object p1, p0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    iget v1, v0, LuU0;->l:F

    iget v0, v0, LuU0;->m:F

    invoke-static {v1, v0, p1}, Lz01;->f(FFF)F

    move-result p1

    iget-object v0, p0, LIU0;->b:LSU0;

    invoke-virtual {v0, p1}, LSU0;->h(F)V

    return-void
.end method
