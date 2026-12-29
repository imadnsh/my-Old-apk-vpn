.class public final Le90;
.super Ljg0;
.source "SourceFile"


# static fields
.field public static final T:D

.field public static final U:D


# instance fields
.field public L:I

.field public M:I

.field public final N:J

.field public final O:J

.field public P:Landroid/os/Handler;

.field public Q:I

.field public final R:LPP;

.field public S:Landroid/view/VelocityTracker;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const-wide/high16 v0, 0x403e000000000000L    # 30.0

    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    div-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    move-result-wide v0

    sput-wide v0, Le90;->T:D

    const-wide/high16 v0, 0x404e000000000000L    # 60.0

    div-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    move-result-wide v0

    sput-wide v0, Le90;->U:D

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljg0;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Le90;->L:I

    iput v0, p0, Le90;->M:I

    const-wide/16 v0, 0x320

    iput-wide v0, p0, Le90;->N:J

    const-wide/16 v0, 0x7d0

    iput-wide v0, p0, Le90;->O:J

    new-instance v0, LPP;

    const/16 v1, 0xd

    invoke-direct {v0, p0, v1}, LPP;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Le90;->R:LPP;

    return-void
.end method

.method public static final K(Le90;LUl2;ID)Z
    .locals 4

    iget p0, p0, Le90;->M:I

    and-int/2addr p0, p2

    if-ne p0, p2, :cond_0

    sget-object p0, LUl2;->d:LUl2;

    packed-switch p2, :pswitch_data_0

    :pswitch_0
    sget-object p0, LUl2;->l:LUl2;

    goto :goto_0

    :pswitch_1
    sget-object p0, LUl2;->k:LUl2;

    goto :goto_0

    :pswitch_2
    sget-object p0, LUl2;->i:LUl2;

    goto :goto_0

    :pswitch_3
    sget-object p0, LUl2;->g:LUl2;

    goto :goto_0

    :pswitch_4
    sget-object p0, LUl2;->j:LUl2;

    goto :goto_0

    :pswitch_5
    sget-object p0, LUl2;->h:LUl2;

    goto :goto_0

    :pswitch_6
    sget-object p0, LUl2;->f:LUl2;

    goto :goto_0

    :pswitch_7
    sget-object p0, LUl2;->d:LUl2;

    goto :goto_0

    :pswitch_8
    sget-object p0, LUl2;->e:LUl2;

    :goto_0
    const-string p2, "vector"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-wide v0, p1, LUl2;->a:D

    iget-wide v2, p0, LUl2;->a:D

    mul-double/2addr v0, v2

    iget-wide p1, p1, LUl2;->b:D

    iget-wide v2, p0, LUl2;->b:D

    mul-double/2addr p1, v2

    add-double/2addr p1, v0

    cmpl-double p0, p1, p3

    if-lez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method


# virtual methods
.method public final A()V
    .locals 1

    invoke-super {p0}, Ljg0;->A()V

    const/4 v0, 0x1

    iput v0, p0, Le90;->L:I

    iput v0, p0, Le90;->M:I

    return-void
.end method

.method public final J(Landroid/view/MotionEvent;)Z
    .locals 10

    iget-object v0, p0, Le90;->S:Landroid/view/VelocityTracker;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    sub-float/2addr v1, v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v3

    sub-float/2addr v2, v3

    invoke-virtual {p1, v1, v2}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    neg-float v0, v1

    neg-float v1, v2

    invoke-virtual {p1, v0, v1}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    sget-object p1, LUl2;->d:LUl2;

    iget-object p1, p0, Le90;->S:Landroid/view/VelocityTracker;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    const/16 v0, 0x3e8

    invoke-virtual {p1, v0}, Landroid/view/VelocityTracker;->computeCurrentVelocity(I)V

    invoke-virtual {p1}, Landroid/view/VelocityTracker;->getXVelocity()F

    move-result v0

    float-to-double v0, v0

    invoke-virtual {p1}, Landroid/view/VelocityTracker;->getYVelocity()F

    move-result p1

    float-to-double v2, p1

    new-instance p1, LUl2;

    invoke-direct {p1, v0, v1, v2, v3}, LUl2;-><init>(DD)V

    const/4 v0, 0x2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/16 v5, 0x8

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v0, v2, v4, v5}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v3, :cond_0

    aget-object v6, v0, v5

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    sget-wide v7, Le90;->T:D

    invoke-static {p0, p1, v6, v7, v8}, Le90;->K(Le90;LUl2;ID)Z

    move-result v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-interface {v2, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x5

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v5, 0x9

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 v6, 0x6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/16 v7, 0xa

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    filled-new-array {v0, v5, v6, v7}, [Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(I)V

    move v6, v4

    :goto_1
    if-ge v6, v3, :cond_1

    aget-object v7, v0, v6

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    sget-wide v8, Le90;->U:D

    invoke-static {p0, p1, v7, v8, v9}, Le90;->K(Le90;LUl2;ID)Z

    move-result v7

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    invoke-interface {v5, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_1
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    move v0, v4

    goto :goto_2

    :cond_3
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_4

    move v0, v1

    :goto_2
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_6

    :cond_5
    move v2, v4

    goto :goto_3

    :cond_6
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_7

    move v2, v1

    :goto_3
    or-int/2addr v0, v2

    iget-wide v2, p0, Le90;->O:J

    long-to-double v2, v2

    iget-wide v5, p1, LUl2;->c:D

    cmpl-double p1, v5, v2

    if-lez p1, :cond_8

    move p1, v1

    goto :goto_4

    :cond_8
    move p1, v4

    :goto_4
    iget v2, p0, Le90;->Q:I

    iget v3, p0, Le90;->L:I

    if-ne v2, v3, :cond_9

    if-eqz v0, :cond_9

    if-eqz p1, :cond_9

    iget-object p1, p0, Le90;->P:Landroid/os/Handler;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    invoke-virtual {p0, v4}, Le90;->a(Z)V

    return v1

    :cond_9
    return v4
.end method

.method public final a(Z)V
    .locals 0

    invoke-super {p0, p1}, Ljg0;->a(Z)V

    invoke-virtual {p0}, Ljg0;->k()V

    return-void
.end method

.method public final t()V
    .locals 2

    iget-object v0, p0, Le90;->P:Landroid/os/Handler;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final v(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 5

    const-string p1, "sourceEvent"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p2}, Ljg0;->G(Landroid/view/MotionEvent;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_1

    :cond_0
    iget p1, p0, Ljg0;->f:I

    const/4 v0, 0x1

    if-nez p1, :cond_2

    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v1

    iput-object v1, p0, Le90;->S:Landroid/view/VelocityTracker;

    invoke-virtual {p0}, Ljg0;->d()V

    iput v0, p0, Le90;->Q:I

    iget-object v1, p0, Le90;->P:Landroid/os/Handler;

    if-nez v1, :cond_1

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Le90;->P:Landroid/os/Handler;

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :goto_0
    iget-object v1, p0, Le90;->P:Landroid/os/Handler;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, p0, Le90;->R:LPP;

    iget-wide v3, p0, Le90;->N:J

    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_2
    const/4 v1, 0x2

    if-ne p1, v1, :cond_4

    invoke-virtual {p0, p2}, Le90;->J(Landroid/view/MotionEvent;)Z

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result p1

    iget v1, p0, Le90;->Q:I

    if-le p1, v1, :cond_3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result p1

    iput p1, p0, Le90;->Q:I

    :cond_3
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    if-ne p1, v0, :cond_4

    invoke-virtual {p0, p2}, Le90;->J(Landroid/view/MotionEvent;)Z

    move-result p1

    if-nez p1, :cond_4

    invoke-virtual {p0}, Ljg0;->m()V

    :cond_4
    :goto_1
    return-void
.end method

.method public final y()V
    .locals 2

    iget-object v0, p0, Le90;->S:Landroid/view/VelocityTracker;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Le90;->S:Landroid/view/VelocityTracker;

    iget-object v1, p0, Le90;->P:Landroid/os/Handler;

    if-eqz v1, :cond_1

    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method
