.class public final Lcom/horcrux/svg/i;
.super Lcom/horcrux/svg/RenderableView;
.source "SourceFile"


# instance fields
.field public a:LCK1;

.field public b:LCK1;

.field public c:LCK1;

.field public d:LCK1;

.field public e:Ljava/lang/String;

.field public f:I

.field public g:I

.field public h:Ljava/lang/String;

.field public i:I

.field public final j:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 1

    invoke-direct {p0, p1}, Lcom/horcrux/svg/RenderableView;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/horcrux/svg/i;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;Landroid/graphics/Paint;F)V
    .locals 8

    iget-object v0, p0, Lcom/horcrux/svg/i;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_6

    sget-object v0, LAr0;->p:LAr0;

    const-string v1, "ImagePipelineFactory was not initialized!"

    invoke-static {v0, v1}, LGa2;->n(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LAr0;->e()Lxr0;

    move-result-object v2

    iget-object v0, p0, Lcom/horcrux/svg/VirtualView;->mContext:Lcom/facebook/react/bridge/ReactContext;

    iget-object v1, p0, Lcom/horcrux/svg/i;->e:Ljava/lang/String;

    const-string v3, "context"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v3, 0x1c

    and-int/lit8 v3, v3, 0x10

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    sget-object v3, LZq0;->a:LZq0;

    goto :goto_0

    :cond_0
    move-object v3, v4

    :goto_0
    const-string v5, "cacheControl"

    invoke-static {v3, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-virtual {v3}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_1

    invoke-static {v0, v1}, LRH1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    invoke-static {v0, v1}, LRH1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    :cond_1
    :goto_1
    invoke-static {v3}, LJr0;->d(Landroid/net/Uri;)LJr0;

    move-result-object v0

    invoke-virtual {v0}, LJr0;->a()LIr0;

    move-result-object v3

    iget-object v0, v2, Lxr0;->h:LwN;

    invoke-virtual {v0, v3, v4}, LwN;->E(LIr0;Ljava/lang/Object;)LEo;

    move-result-object v0

    iget-object v1, v2, Lxr0;->f:LdZ0;

    invoke-interface {v1, v0}, LdZ0;->get(Ljava/lang/Object;)LAN;

    move-result-object v1

    :try_start_1
    invoke-static {v1}, LAN;->C(LAN;)Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    invoke-static {v1}, LAN;->h(LAN;)V

    if-eqz v0, :cond_5

    iget v0, p0, Lcom/horcrux/svg/VirtualView;->mOpacity:F

    mul-float/2addr p3, v0

    iget-object v4, p0, Lcom/horcrux/svg/VirtualView;->mContext:Lcom/facebook/react/bridge/ReactContext;

    sget-object v5, LHr0;->d:LHr0;

    sget-object v0, Lxr0;->k:Ljava/util/concurrent/CancellationException;

    const/4 v7, 0x0

    const/4 v6, 0x0

    invoke-virtual/range {v2 .. v7}, Lxr0;->a(LIr0;Ljava/lang/Object;LHr0;LsH1;Ljava/lang/String;)Lt0;

    move-result-object v1

    :try_start_2
    invoke-interface {v1}, LNJ;->getResult()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, LAN;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v2, :cond_2

    invoke-interface {v1}, LNJ;->close()Z

    return-void

    :cond_2
    :try_start_3
    invoke-virtual {v2}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVy;

    instance-of v3, v0, LYy;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-nez v3, :cond_3

    :try_start_4
    invoke-virtual {v2}, LAN;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-interface {v1}, LNJ;->close()Z

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_4

    :catch_1
    move-exception v0

    move-object p1, v0

    goto :goto_3

    :cond_3
    :try_start_5
    check-cast v0, LYy;

    check-cast v0, LBN;

    iget-object v0, v0, LBN;->e:Landroid/graphics/Bitmap;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    if-nez v0, :cond_4

    :try_start_6
    invoke-virtual {v2}, LAN;->close()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    invoke-interface {v1}, LNJ;->close()Z

    return-void

    :cond_4
    :try_start_7
    invoke-virtual {p0, p1, p2, v0, p3}, Lcom/horcrux/svg/i;->i(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Bitmap;F)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :try_start_8
    invoke-virtual {v2}, LAN;->close()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    invoke-interface {v1}, LNJ;->close()Z

    return-void

    :catchall_1
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :catch_2
    move-exception v0

    move-object p1, v0

    :try_start_9
    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw p2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :goto_2
    :try_start_a
    invoke-virtual {v2}, LAN;->close()V

    throw p1
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :goto_3
    :try_start_b
    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw p2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    :goto_4
    invoke-interface {v1}, LNJ;->close()Z

    throw p1

    :cond_5
    iget-object p1, p0, Lcom/horcrux/svg/i;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v4, p0, Lcom/horcrux/svg/VirtualView;->mContext:Lcom/facebook/react/bridge/ReactContext;

    const/4 v7, 0x0

    const/4 v6, 0x0

    const/4 v5, 0x0

    invoke-virtual/range {v2 .. v7}, Lxr0;->a(LIr0;Ljava/lang/Object;LHr0;LsH1;Ljava/lang/String;)Lt0;

    move-result-object p1

    new-instance p2, Lcom/horcrux/svg/h;

    invoke-direct {p2, p0}, Lcom/horcrux/svg/h;-><init>(Lcom/horcrux/svg/i;)V

    invoke-static {}, Lxi2;->e()Lxi2;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lt0;->k(LHK;Ljava/util/concurrent/Executor;)V

    return-void

    :catchall_2
    move-exception v0

    move-object p1, v0

    invoke-static {v1}, LAN;->h(LAN;)V

    throw p1

    :cond_6
    return-void
.end method

.method public final getPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;
    .locals 1

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/horcrux/svg/VirtualView;->mPath:Landroid/graphics/Path;

    invoke-virtual {p0}, Lcom/horcrux/svg/i;->k()Landroid/graphics/RectF;

    move-result-object p2

    sget-object v0, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {p1, p2, v0}, Landroid/graphics/Path;->addRect(Landroid/graphics/RectF;Landroid/graphics/Path$Direction;)V

    iget-object p1, p0, Lcom/horcrux/svg/VirtualView;->mPath:Landroid/graphics/Path;

    return-object p1
.end method

.method public final i(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Bitmap;F)V
    .locals 5

    iget v0, p0, Lcom/horcrux/svg/i;->f:I

    if-eqz v0, :cond_0

    iget v0, p0, Lcom/horcrux/svg/i;->g:I

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {p3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    iput v0, p0, Lcom/horcrux/svg/i;->f:I

    invoke-virtual {p3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v0

    iput v0, p0, Lcom/horcrux/svg/i;->g:I

    :cond_1
    invoke-virtual {p0}, Lcom/horcrux/svg/i;->k()Landroid/graphics/RectF;

    move-result-object v0

    new-instance v1, Landroid/graphics/RectF;

    iget v2, p0, Lcom/horcrux/svg/i;->f:I

    int-to-float v2, v2

    iget v3, p0, Lcom/horcrux/svg/i;->g:I

    int-to-float v3, v3

    const/4 v4, 0x0

    invoke-direct {v1, v4, v4, v2, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object v2, p0, Lcom/horcrux/svg/i;->h:Ljava/lang/String;

    iget v3, p0, Lcom/horcrux/svg/i;->i:I

    invoke-static {v1, v0, v2, v3}, LCg2;->V(Landroid/graphics/RectF;Landroid/graphics/RectF;Ljava/lang/String;I)Landroid/graphics/Matrix;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    invoke-virtual {p0, p1, p2}, Lcom/horcrux/svg/i;->getPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    invoke-virtual {p0, p1, p2}, Lcom/horcrux/svg/VirtualView;->getClipPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p1, p2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    :cond_2
    new-instance p2, Landroid/graphics/Paint;

    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    const/high16 v0, 0x437f0000    # 255.0f

    mul-float/2addr p4, v0

    float-to-int p4, p4

    invoke-virtual {p2, p4}, Landroid/graphics/Paint;->setAlpha(I)V

    const/4 p4, 0x0

    invoke-virtual {p1, p3, p4, v1, p2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    iget-object p1, p0, Lcom/horcrux/svg/VirtualView;->mCTM:Landroid/graphics/Matrix;

    invoke-virtual {p1, v1}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    invoke-virtual {p0, v1}, Lcom/horcrux/svg/VirtualView;->setClientRect(Landroid/graphics/RectF;)V

    return-void
.end method

.method public final k()Landroid/graphics/RectF;
    .locals 11

    iget-object v0, p0, Lcom/horcrux/svg/i;->a:LCK1;

    invoke-virtual {p0, v0}, Lcom/horcrux/svg/VirtualView;->relativeOnWidth(LCK1;)D

    move-result-wide v0

    iget-object v2, p0, Lcom/horcrux/svg/i;->b:LCK1;

    invoke-virtual {p0, v2}, Lcom/horcrux/svg/VirtualView;->relativeOnHeight(LCK1;)D

    move-result-wide v2

    iget-object v4, p0, Lcom/horcrux/svg/i;->c:LCK1;

    invoke-virtual {p0, v4}, Lcom/horcrux/svg/VirtualView;->relativeOnWidth(LCK1;)D

    move-result-wide v4

    iget-object v6, p0, Lcom/horcrux/svg/i;->d:LCK1;

    invoke-virtual {p0, v6}, Lcom/horcrux/svg/VirtualView;->relativeOnHeight(LCK1;)D

    move-result-wide v6

    const-wide/16 v8, 0x0

    cmpl-double v10, v4, v8

    if-nez v10, :cond_0

    iget v4, p0, Lcom/horcrux/svg/i;->f:I

    int-to-float v4, v4

    iget v5, p0, Lcom/horcrux/svg/VirtualView;->mScale:F

    mul-float/2addr v4, v5

    float-to-double v4, v4

    :cond_0
    cmpl-double v8, v6, v8

    if-nez v8, :cond_1

    iget v6, p0, Lcom/horcrux/svg/i;->g:I

    int-to-float v6, v6

    iget v7, p0, Lcom/horcrux/svg/VirtualView;->mScale:F

    mul-float/2addr v6, v7

    float-to-double v6, v6

    :cond_1
    new-instance v8, Landroid/graphics/RectF;

    double-to-float v9, v0

    double-to-float v10, v2

    add-double/2addr v0, v4

    double-to-float v0, v0

    add-double/2addr v2, v6

    double-to-float v1, v2

    invoke-direct {v8, v9, v10, v0, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    return-object v8
.end method
