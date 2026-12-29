.class public final Lkl1;
.super Ljg0;
.source "SourceFile"


# instance fields
.field public L:F

.field public M:F

.field public final N:F

.field public O:F

.field public P:F

.field public Q:F

.field public R:F

.field public S:F

.field public T:F

.field public U:F

.field public V:F

.field public W:F

.field public X:F

.field public Y:F

.field public Z:F

.field public a0:I

.field public b0:I

.field public c0:F

.field public d0:F

.field public e0:F

.field public f0:F

.field public g0:F

.field public h0:F

.field public i0:Landroid/view/VelocityTracker;

.field public j0:Z

.field public k0:J

.field public final l0:LoV0;

.field public m0:Landroid/os/Handler;

.field public n0:LK12;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    invoke-direct {p0}, Ljg0;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lkl1;->O:F

    const v1, 0x7f7fffff    # Float.MAX_VALUE

    iput v1, p0, Lkl1;->P:F

    iput v0, p0, Lkl1;->Q:F

    iput v0, p0, Lkl1;->R:F

    iput v1, p0, Lkl1;->S:F

    iput v1, p0, Lkl1;->T:F

    iput v0, p0, Lkl1;->U:F

    iput v0, p0, Lkl1;->V:F

    iput v1, p0, Lkl1;->W:F

    iput v1, p0, Lkl1;->X:F

    iput v1, p0, Lkl1;->Y:F

    iput v1, p0, Lkl1;->Z:F

    const/4 v0, 0x1

    iput v0, p0, Lkl1;->a0:I

    const/16 v0, 0xa

    iput v0, p0, Lkl1;->b0:I

    new-instance v0, LoV0;

    const/16 v1, 0x10

    invoke-direct {v0, p0, v1}, LoV0;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lkl1;->l0:LoV0;

    new-instance v0, LK12;

    invoke-direct {v0}, LK12;-><init>()V

    iput-object v0, p0, Lkl1;->n0:LK12;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, Lkl1;->N:F

    iput p1, p0, Lkl1;->O:F

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    invoke-super {p0}, Ljg0;->A()V

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    iput v0, p0, Lkl1;->P:F

    const/4 v1, 0x1

    iput v1, p0, Lkl1;->Q:F

    iput v1, p0, Lkl1;->R:F

    iput v0, p0, Lkl1;->S:F

    iput v0, p0, Lkl1;->T:F

    iput v1, p0, Lkl1;->U:F

    iput v1, p0, Lkl1;->V:F

    iput v0, p0, Lkl1;->W:F

    iput v0, p0, Lkl1;->X:F

    iput v0, p0, Lkl1;->Y:F

    iput v0, p0, Lkl1;->Z:F

    iget v0, p0, Lkl1;->N:F

    iput v0, p0, Lkl1;->O:F

    const/4 v0, 0x1

    iput v0, p0, Lkl1;->a0:I

    const/16 v0, 0xa

    iput v0, p0, Lkl1;->b0:I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lkl1;->k0:J

    const/4 v0, 0x0

    iput-boolean v0, p0, Lkl1;->j0:Z

    return-void
.end method

.method public final B()V
    .locals 1

    iget v0, p0, Lkl1;->g0:F

    iput v0, p0, Lkl1;->c0:F

    iget v0, p0, Lkl1;->h0:F

    iput v0, p0, Lkl1;->d0:F

    return-void
.end method

.method public final a(Z)V
    .locals 2

    iget v0, p0, Ljg0;->f:I

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, Lkl1;->B()V

    :cond_0
    invoke-super {p0, p1}, Ljg0;->a(Z)V

    return-void
.end method

.method public final t()V
    .locals 2

    iget-object v0, p0, Lkl1;->m0:Landroid/os/Handler;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final v(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 11

    const-string v0, "sourceEvent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p2}, Ljg0;->G(Landroid/view/MotionEvent;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_f

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-static {p1}, LLV1;->v(Landroid/view/MotionEvent;)LK12;

    move-result-object p1

    iput-object p1, p0, Lkl1;->n0:LK12;

    :cond_1
    iget p1, p0, Ljg0;->f:I

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const/4 v3, 0x6

    const/4 v4, 0x5

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_2

    iget-boolean v5, p0, Lkl1;->j0:Z

    invoke-static {p2, v5}, LyB2;->y(Landroid/view/MotionEvent;Z)F

    move-result v5

    iput v5, p0, Lkl1;->g0:F

    iget-boolean v5, p0, Lkl1;->j0:Z

    invoke-static {p2, v5}, LyB2;->z(Landroid/view/MotionEvent;Z)F

    move-result v5

    iput v5, p0, Lkl1;->h0:F

    goto :goto_0

    :cond_2
    iget v5, p0, Lkl1;->e0:F

    iget v6, p0, Lkl1;->g0:F

    iget v7, p0, Lkl1;->c0:F

    sub-float/2addr v6, v7

    add-float/2addr v6, v5

    iput v6, p0, Lkl1;->e0:F

    iget v5, p0, Lkl1;->f0:F

    iget v6, p0, Lkl1;->h0:F

    iget v7, p0, Lkl1;->d0:F

    sub-float/2addr v6, v7

    add-float/2addr v6, v5

    iput v6, p0, Lkl1;->f0:F

    iget-boolean v5, p0, Lkl1;->j0:Z

    invoke-static {p2, v5}, LyB2;->y(Landroid/view/MotionEvent;Z)F

    move-result v5

    iput v5, p0, Lkl1;->g0:F

    iget-boolean v5, p0, Lkl1;->j0:Z

    invoke-static {p2, v5}, LyB2;->z(Landroid/view/MotionEvent;Z)F

    move-result v5

    iput v5, p0, Lkl1;->h0:F

    iget v6, p0, Lkl1;->g0:F

    iput v6, p0, Lkl1;->c0:F

    iput v5, p0, Lkl1;->d0:F

    :goto_0
    const-wide/16 v5, 0x0

    if-nez p1, :cond_4

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v7

    iget v8, p0, Lkl1;->a0:I

    if-lt v7, v8, :cond_4

    invoke-virtual {p0}, Lkl1;->B()V

    const/4 v7, 0x0

    iput v7, p0, Lkl1;->e0:F

    iput v7, p0, Lkl1;->f0:F

    iput v7, p0, Lkl1;->L:F

    iput v7, p0, Lkl1;->M:F

    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v7

    iput-object v7, p0, Lkl1;->i0:Landroid/view/VelocityTracker;

    invoke-static {v7, p2}, La91;->c(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V

    invoke-virtual {p0}, Ljg0;->d()V

    iget-wide v7, p0, Lkl1;->k0:J

    cmp-long v7, v7, v5

    if-lez v7, :cond_5

    iget-object v7, p0, Lkl1;->m0:Landroid/os/Handler;

    if-nez v7, :cond_3

    new-instance v7, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v8

    invoke-direct {v7, v8}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v7, p0, Lkl1;->m0:Landroid/os/Handler;

    :cond_3
    iget-object v7, p0, Lkl1;->m0:Landroid/os/Handler;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v8, p0, Lkl1;->l0:LoV0;

    iget-wide v9, p0, Lkl1;->k0:J

    invoke-virtual {v7, v8, v9, v10}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_1

    :cond_4
    iget-object v7, p0, Lkl1;->i0:Landroid/view/VelocityTracker;

    if-eqz v7, :cond_5

    invoke-static {v7, p2}, La91;->c(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V

    iget-object v7, p0, Lkl1;->i0:Landroid/view/VelocityTracker;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    const/16 v8, 0x3e8

    invoke-virtual {v7, v8}, Landroid/view/VelocityTracker;->computeCurrentVelocity(I)V

    iget-object v7, p0, Lkl1;->i0:Landroid/view/VelocityTracker;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v7}, Landroid/view/VelocityTracker;->getXVelocity()F

    move-result v7

    iput v7, p0, Lkl1;->L:F

    iget-object v7, p0, Lkl1;->i0:Landroid/view/VelocityTracker;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v7}, Landroid/view/VelocityTracker;->getYVelocity()F

    move-result v7

    iput v7, p0, Lkl1;->M:F

    :cond_5
    :goto_1
    const/4 v7, 0x1

    const/4 v8, 0x4

    if-eq v1, v7, :cond_24

    const/16 v7, 0xc

    if-ne v1, v7, :cond_6

    goto/16 :goto_10

    :cond_6
    if-ne v1, v4, :cond_8

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v4

    iget v7, p0, Lkl1;->b0:I

    if-le v4, v7, :cond_8

    if-ne p1, v8, :cond_7

    invoke-virtual {p0}, Ljg0;->e()V

    return-void

    :cond_7
    invoke-virtual {p0}, Ljg0;->m()V

    return-void

    :cond_8
    if-ne v1, v3, :cond_9

    if-ne p1, v8, :cond_9

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result p2

    iget v1, p0, Lkl1;->a0:I

    if-ge p2, v1, :cond_9

    invoke-virtual {p0}, Ljg0;->m()V

    return-void

    :cond_9
    if-ne p1, v2, :cond_23

    iget p1, p0, Lkl1;->g0:F

    iget p2, p0, Lkl1;->c0:F

    sub-float/2addr p1, p2

    iget p2, p0, Lkl1;->e0:F

    add-float/2addr p1, p2

    iget p2, p0, Lkl1;->h0:F

    iget v1, p0, Lkl1;->d0:F

    sub-float/2addr p2, v1

    iget v1, p0, Lkl1;->f0:F

    add-float/2addr p2, v1

    iget-wide v1, p0, Lkl1;->k0:J

    cmp-long v1, v1, v5

    if-lez v1, :cond_a

    mul-float v1, p1, p1

    mul-float v2, p2, p2

    add-float/2addr v2, v1

    iget v1, p0, Lkl1;->N:F

    mul-float/2addr v1, v1

    cmpl-float v1, v2, v1

    if-lez v1, :cond_a

    iget-object p1, p0, Lkl1;->m0:Landroid/os/Handler;

    if-eqz p1, :cond_12

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    goto :goto_5

    :cond_a
    iget v1, p0, Lkl1;->R:F

    const/4 v2, 0x1

    cmpg-float v3, v1, v2

    if-nez v3, :cond_b

    goto :goto_2

    :cond_b
    cmpg-float v1, p1, v1

    if-gez v1, :cond_c

    goto :goto_5

    :cond_c
    :goto_2
    iget v1, p0, Lkl1;->S:F

    const v3, 0x7f7fffff    # Float.MAX_VALUE

    cmpg-float v4, v1, v3

    if-nez v4, :cond_d

    goto :goto_3

    :cond_d
    cmpl-float v1, p1, v1

    if-lez v1, :cond_e

    goto :goto_5

    :cond_e
    :goto_3
    iget v1, p0, Lkl1;->V:F

    cmpg-float v4, v1, v2

    if-nez v4, :cond_f

    goto :goto_4

    :cond_f
    cmpg-float v1, p2, v1

    if-gez v1, :cond_10

    goto :goto_5

    :cond_10
    :goto_4
    iget v1, p0, Lkl1;->W:F

    cmpg-float v4, v1, v3

    if-nez v4, :cond_11

    goto :goto_6

    :cond_11
    cmpl-float v1, p2, v1

    if-lez v1, :cond_13

    :cond_12
    :goto_5
    invoke-virtual {p0}, Ljg0;->m()V

    return-void

    :cond_13
    :goto_6
    iget v1, p0, Lkl1;->P:F

    cmpg-float v4, v1, v3

    if-nez v4, :cond_14

    goto :goto_7

    :cond_14
    cmpg-float v1, p1, v1

    if-gez v1, :cond_15

    goto/16 :goto_e

    :cond_15
    :goto_7
    iget v1, p0, Lkl1;->Q:F

    cmpg-float v4, v1, v2

    if-nez v4, :cond_16

    goto :goto_8

    :cond_16
    cmpl-float v1, p1, v1

    if-lez v1, :cond_17

    goto/16 :goto_e

    :cond_17
    :goto_8
    iget v1, p0, Lkl1;->T:F

    cmpg-float v4, v1, v3

    if-nez v4, :cond_18

    goto :goto_9

    :cond_18
    cmpg-float v1, p2, v1

    if-gez v1, :cond_19

    goto :goto_e

    :cond_19
    :goto_9
    iget v1, p0, Lkl1;->U:F

    cmpg-float v2, v1, v2

    if-nez v2, :cond_1a

    goto :goto_a

    :cond_1a
    cmpl-float v1, p2, v1

    if-lez v1, :cond_1b

    goto :goto_e

    :cond_1b
    :goto_a
    mul-float/2addr p1, p1

    mul-float/2addr p2, p2

    add-float/2addr p2, p1

    iget p1, p0, Lkl1;->O:F

    cmpg-float v1, p1, v3

    if-nez v1, :cond_1c

    goto :goto_b

    :cond_1c
    mul-float/2addr p1, p1

    cmpl-float p1, p2, p1

    if-ltz p1, :cond_1d

    goto :goto_e

    :cond_1d
    :goto_b
    iget p1, p0, Lkl1;->L:F

    iget p2, p0, Lkl1;->X:F

    cmpg-float p2, p2, v3

    if-nez p2, :cond_1e

    goto :goto_c

    :cond_1e
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p2

    iget v1, p0, Lkl1;->X:F

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    cmpl-float p2, p2, v1

    if-ltz p2, :cond_1f

    goto :goto_e

    :cond_1f
    :goto_c
    iget p2, p0, Lkl1;->M:F

    iget v1, p0, Lkl1;->Y:F

    cmpg-float v1, v1, v3

    if-nez v1, :cond_20

    goto :goto_d

    :cond_20
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v1

    iget v2, p0, Lkl1;->Y:F

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v2

    cmpl-float v1, v1, v2

    if-ltz v1, :cond_21

    goto :goto_e

    :cond_21
    :goto_d
    mul-float/2addr p1, p1

    mul-float/2addr p2, p2

    add-float/2addr p2, p1

    iget p1, p0, Lkl1;->Z:F

    cmpg-float v1, p1, v3

    if-nez v1, :cond_22

    goto :goto_f

    :cond_22
    mul-float/2addr p1, p1

    cmpl-float p1, p2, p1

    if-ltz p1, :cond_23

    :goto_e
    invoke-virtual {p0, v0}, Lkl1;->a(Z)V

    :cond_23
    :goto_f
    return-void

    :cond_24
    :goto_10
    if-ne p1, v8, :cond_25

    invoke-virtual {p0}, Ljg0;->k()V

    return-void

    :cond_25
    invoke-virtual {p0}, Ljg0;->m()V

    return-void
.end method

.method public final y()V
    .locals 2

    iget-object v0, p0, Lkl1;->m0:Landroid/os/Handler;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :cond_0
    iget-object v0, p0, Lkl1;->i0:Landroid/view/VelocityTracker;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    iput-object v1, p0, Lkl1;->i0:Landroid/view/VelocityTracker;

    :cond_1
    new-instance v0, LK12;

    invoke-direct {v0}, LK12;-><init>()V

    iput-object v0, p0, Lkl1;->n0:LK12;

    return-void
.end method
