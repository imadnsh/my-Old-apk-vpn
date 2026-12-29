.class public final LOB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ScrollCaptureCallback;


# instance fields
.field public final a:LQP1;

.field public final b:LCx0;

.field public final c:Lty2;

.field public final d:Landroidx/compose/ui/platform/AndroidComposeView;

.field public final e:LuF;

.field public final f:LYk0;


# direct methods
.method public constructor <init>(LQP1;LCx0;LuF;Lty2;Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOB;->a:LQP1;

    iput-object p2, p0, LOB;->b:LCx0;

    iput-object p4, p0, LOB;->c:Lty2;

    iput-object p5, p0, LOB;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    sget-object p1, LdU;->b:LdU;

    invoke-static {p3, p1}, LZI;->M(LSG;LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, LOB;->e:LuF;

    new-instance p1, LYk0;

    iget p3, p2, LCx0;->d:I

    iget p2, p2, LCx0;->b:I

    sub-int/2addr p3, p2

    new-instance p2, LNB;

    const/4 p4, 0x0

    invoke-direct {p2, p0, p4}, LNB;-><init>(LOB;LyF;)V

    invoke-direct {p1, p3, p2}, LYk0;-><init>(ILNB;)V

    iput-object p1, p0, LOB;->f:LYk0;

    return-void
.end method

.method public static final a(LOB;Landroid/view/ScrollCaptureSession;LCx0;LAF;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p3, LMB;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LMB;

    iget v1, v0, LMB;->l:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LMB;->l:I

    goto :goto_0

    :cond_0
    new-instance v0, LMB;

    invoke-direct {v0, p0, p3}, LMB;-><init>(LOB;LAF;)V

    :goto_0
    iget-object p3, v0, LMB;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LMB;->l:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget p1, v0, LMB;->i:I

    iget p2, v0, LMB;->h:I

    iget-object v1, v0, LMB;->g:LCx0;

    iget-object v0, v0, LMB;->f:Ljava/lang/Object;

    invoke-static {v0}, Li8;->h(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    move-result-object v0

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget p1, v0, LMB;->i:I

    iget p2, v0, LMB;->h:I

    iget-object v2, v0, LMB;->g:LCx0;

    iget-object v4, v0, LMB;->f:Ljava/lang/Object;

    invoke-static {v4}, Li8;->h(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    move-result-object v4

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_4

    :cond_3
    iget p1, v0, LMB;->i:I

    iget p2, v0, LMB;->h:I

    iget-object v2, v0, LMB;->g:LCx0;

    iget-object v4, v0, LMB;->f:Ljava/lang/Object;

    invoke-static {v4}, Li8;->h(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    move-result-object v4

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move p3, p2

    move-object p2, v2

    move v2, p1

    move-object p1, v4

    goto :goto_3

    :cond_4
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget p3, p2, LCx0;->b:I

    iget v2, p2, LCx0;->d:I

    iget-object v6, p0, LOB;->f:LYk0;

    iput-object p1, v0, LMB;->f:Ljava/lang/Object;

    iput-object p2, v0, LMB;->g:LCx0;

    iput p3, v0, LMB;->h:I

    iput v2, v0, LMB;->i:I

    iput v5, v0, LMB;->l:I

    iget v5, v6, LYk0;->a:I

    if-gt p3, v2, :cond_c

    sub-int v7, v2, p3

    if-gt v7, v5, :cond_b

    int-to-float v8, p3

    iget v9, v6, LYk0;->b:F

    cmpl-float v8, v8, v9

    sget-object v10, LTi2;->a:LTi2;

    if-ltz v8, :cond_5

    int-to-float v8, v2

    int-to-float v11, v5

    add-float/2addr v11, v9

    cmpg-float v8, v8, v11

    if-gtz v8, :cond_5

    goto :goto_2

    :cond_5
    div-int/2addr v7, v4

    add-int/2addr v7, p3

    div-int/2addr v5, v4

    sub-int/2addr v7, v5

    int-to-float v4, v7

    sub-float/2addr v4, v9

    invoke-virtual {v6, v4, v0}, LYk0;->b(FLAF;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v1, :cond_6

    goto :goto_1

    :cond_6
    move-object v4, v10

    :goto_1
    if-ne v4, v1, :cond_7

    move-object v10, v4

    :cond_7
    :goto_2
    if-ne v10, v1, :cond_8

    goto :goto_5

    :cond_8
    :goto_3
    move-object v4, p1

    move p1, v2

    move-object v2, p2

    move p2, p3

    :goto_4
    sget-object p3, Li3;->F:Li3;

    iput-object v4, v0, LMB;->f:Ljava/lang/Object;

    iput-object v2, v0, LMB;->g:LCx0;

    iput p2, v0, LMB;->h:I

    iput p1, v0, LMB;->i:I

    iput v3, v0, LMB;->l:I

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v3

    invoke-static {v3}, LIK1;->e0(LHG;)LN11;

    move-result-object v3

    invoke-interface {v3, p3, v0}, LN11;->i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_9

    :goto_5
    return-object v1

    :cond_9
    move-object v1, v2

    move-object v0, v4

    :goto_6
    iget-object p3, p0, LOB;->f:LYk0;

    iget v2, p3, LYk0;->b:F

    invoke-static {v2}, Lfk0;->l0(F)I

    move-result v2

    sub-int/2addr p2, v2

    iget p3, p3, LYk0;->a:I

    const/4 v2, 0x0

    invoke-static {p2, v2, p3}, Lfk0;->r(III)I

    move-result p2

    iget-object p3, p0, LOB;->f:LYk0;

    iget v3, p3, LYk0;->b:F

    invoke-static {v3}, Lfk0;->l0(F)I

    move-result v3

    sub-int/2addr p1, v3

    iget p3, p3, LYk0;->a:I

    invoke-static {p1, v2, p3}, Lfk0;->r(III)I

    move-result p1

    iget p3, v1, LCx0;->a:I

    iget v1, v1, LCx0;->c:I

    if-ne p2, p1, :cond_a

    sget-object p0, LCx0;->e:LCx0;

    return-object p0

    :cond_a
    invoke-static {v0}, Li8;->i(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/Surface;->lockHardwareCanvas()Landroid/graphics/Canvas;

    move-result-object v2

    :try_start_0
    invoke-virtual {v2}, Landroid/graphics/Canvas;->save()I

    int-to-float v3, p3

    neg-float v3, v3

    int-to-float v4, p2

    neg-float v4, v4

    invoke-virtual {v2, v3, v4}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v3, p0, LOB;->b:LCx0;

    iget v4, v3, LCx0;->a:I

    int-to-float v4, v4

    neg-float v4, v4

    iget v3, v3, LCx0;->b:I

    int-to-float v3, v3

    neg-float v3, v3

    invoke-virtual {v2, v4, v3}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v3, p0, LOB;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v3}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0}, Li8;->i(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    iget-object p0, p0, LOB;->f:LYk0;

    iget p0, p0, LYk0;->b:F

    invoke-static {p0}, Lfk0;->l0(F)I

    move-result p0

    new-instance v0, LCx0;

    add-int/2addr p2, p0

    add-int/2addr p1, p0

    invoke-direct {v0, p3, p2, v1, p1}, LCx0;-><init>(IIII)V

    return-object v0

    :catchall_0
    move-exception p0

    invoke-static {v0}, Li8;->i(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    move-result-object p1

    invoke-virtual {p1, v2}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    throw p0

    :cond_b
    const-string p0, "Expected range ("

    const-string p1, ") to be \u2264 viewportSize="

    invoke-static {v7, p0, v5, p1}, LGD0;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    const-string p0, "Expected min="

    const-string p1, " \u2264 max="

    invoke-static {p3, p0, v2, p1}, LGD0;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final onScrollCaptureEnd(Ljava/lang/Runnable;)V
    .locals 4

    sget-object v0, Lr91;->a:Lr91;

    new-instance v1, LKB;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, LKB;-><init>(LOB;Ljava/lang/Runnable;LyF;)V

    const/4 p1, 0x2

    iget-object v3, p0, LOB;->e:LuF;

    invoke-static {v3, v0, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public final onScrollCaptureImageRequest(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Landroid/graphics/Rect;Ljava/util/function/Consumer;)V
    .locals 6

    new-instance v0, LLB;

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, LLB;-><init>(LOB;Landroid/view/ScrollCaptureSession;Landroid/graphics/Rect;Ljava/util/function/Consumer;LyF;)V

    const/4 p1, 0x0

    const/4 p3, 0x3

    iget-object p4, v1, LOB;->e:LuF;

    invoke-static {p4, p1, p1, v0, p3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    new-instance p3, Lt7;

    const/16 p4, 0xd

    invoke-direct {p3, p2, p4}, Lt7;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p3}, LnB0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    new-instance p3, LPB;

    const/4 p4, 0x0

    invoke-direct {p3, p1, p4}, LPB;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, p3}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    return-void
.end method

.method public final onScrollCaptureSearch(Landroid/os/CancellationSignal;Ljava/util/function/Consumer;)V
    .locals 0

    iget-object p1, p0, LOB;->b:LCx0;

    invoke-static {p1}, Lbv2;->L(LCx0;)Landroid/graphics/Rect;

    move-result-object p1

    invoke-interface {p2, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    return-void
.end method

.method public final onScrollCaptureStart(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Ljava/lang/Runnable;)V
    .locals 0

    iget-object p1, p0, LOB;->f:LYk0;

    const/4 p2, 0x0

    iput p2, p1, LYk0;->b:F

    iget-object p1, p0, LOB;->c:Lty2;

    iget-object p1, p1, Lty2;->a:Ljava/lang/Object;

    check-cast p1, LOl1;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, p2}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-interface {p3}, Ljava/lang/Runnable;->run()V

    return-void
.end method
