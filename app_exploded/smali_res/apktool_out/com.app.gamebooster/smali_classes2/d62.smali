.class public final Ld62;
.super Ljg0;
.source "SourceFile"


# instance fields
.field public L:F

.field public M:F

.field public N:F

.field public O:J

.field public P:J

.field public Q:I

.field public R:I

.field public S:I

.field public T:F

.field public U:F

.field public V:F

.field public W:F

.field public X:F

.field public Y:F

.field public Z:Landroid/os/Handler;

.field public a0:I

.field public final b0:LeA1;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljg0;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Ld62;->L:F

    iput v0, p0, Ld62;->M:F

    iput v0, p0, Ld62;->N:F

    const-wide/16 v0, 0x1f4

    iput-wide v0, p0, Ld62;->O:J

    const-wide/16 v0, 0xc8

    iput-wide v0, p0, Ld62;->P:J

    const/4 v0, 0x1

    iput v0, p0, Ld62;->Q:I

    iput v0, p0, Ld62;->R:I

    iput v0, p0, Ld62;->S:I

    new-instance v1, LeA1;

    const/16 v2, 0x15

    invoke-direct {v1, p0, v2}, LeA1;-><init>(Ljava/lang/Object;I)V

    iput-object v1, p0, Ld62;->b0:LeA1;

    iput-boolean v0, p0, Ljg0;->y:Z

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    invoke-super {p0}, Ljg0;->A()V

    const/4 v0, 0x1

    iput v0, p0, Ld62;->L:F

    iput v0, p0, Ld62;->M:F

    iput v0, p0, Ld62;->N:F

    const-wide/16 v0, 0x1f4

    iput-wide v0, p0, Ld62;->O:J

    const-wide/16 v0, 0xc8

    iput-wide v0, p0, Ld62;->P:J

    const/4 v0, 0x1

    iput v0, p0, Ld62;->Q:I

    iput v0, p0, Ld62;->R:I

    iput-boolean v0, p0, Ljg0;->y:Z

    return-void
.end method

.method public final J()V
    .locals 4

    iget-object v0, p0, Ld62;->Z:Landroid/os/Handler;

    if-nez v0, :cond_0

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Ld62;->Z:Landroid/os/Handler;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :goto_0
    iget-object v0, p0, Ld62;->Z:Landroid/os/Handler;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, p0, Ld62;->b0:LeA1;

    iget-wide v2, p0, Ld62;->O:J

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public final a(Z)V
    .locals 0

    invoke-super {p0, p1}, Ljg0;->a(Z)V

    invoke-virtual {p0}, Ljg0;->k()V

    return-void
.end method

.method public final t()V
    .locals 2

    iget-object v0, p0, Ld62;->Z:Landroid/os/Handler;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final v(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 6

    const-string p1, "sourceEvent"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p2}, Ljg0;->G(Landroid/view/MotionEvent;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto/16 :goto_7

    :cond_0
    iget p1, p0, Ljg0;->f:I

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x1

    if-nez p1, :cond_1

    const/4 v2, 0x0

    iput v2, p0, Ld62;->V:F

    iput v2, p0, Ld62;->W:F

    invoke-static {p2, v1}, LyB2;->y(Landroid/view/MotionEvent;Z)F

    move-result v2

    iput v2, p0, Ld62;->T:F

    invoke-static {p2, v1}, LyB2;->z(Landroid/view/MotionEvent;Z)F

    move-result v2

    iput v2, p0, Ld62;->U:F

    :cond_1
    const/4 v2, 0x5

    if-eq v0, v2, :cond_2

    const/4 v2, 0x6

    if-eq v0, v2, :cond_2

    invoke-static {p2, v1}, LyB2;->y(Landroid/view/MotionEvent;Z)F

    move-result v2

    iput v2, p0, Ld62;->X:F

    invoke-static {p2, v1}, LyB2;->z(Landroid/view/MotionEvent;Z)F

    move-result v2

    iput v2, p0, Ld62;->Y:F

    goto :goto_0

    :cond_2
    iget v2, p0, Ld62;->V:F

    iget v3, p0, Ld62;->X:F

    iget v4, p0, Ld62;->T:F

    sub-float/2addr v3, v4

    add-float/2addr v3, v2

    iput v3, p0, Ld62;->V:F

    iget v2, p0, Ld62;->W:F

    iget v3, p0, Ld62;->Y:F

    iget v4, p0, Ld62;->U:F

    sub-float/2addr v3, v4

    add-float/2addr v3, v2

    iput v3, p0, Ld62;->W:F

    invoke-static {p2, v1}, LyB2;->y(Landroid/view/MotionEvent;Z)F

    move-result v2

    iput v2, p0, Ld62;->X:F

    invoke-static {p2, v1}, LyB2;->z(Landroid/view/MotionEvent;Z)F

    move-result v2

    iput v2, p0, Ld62;->Y:F

    iget v3, p0, Ld62;->X:F

    iput v3, p0, Ld62;->T:F

    iput v2, p0, Ld62;->U:F

    :goto_0
    iget v2, p0, Ld62;->S:I

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v3

    if-ge v2, v3, :cond_3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result p2

    iput p2, p0, Ld62;->S:I

    :cond_3
    iget p2, p0, Ld62;->X:F

    iget v2, p0, Ld62;->T:F

    sub-float/2addr p2, v2

    iget v2, p0, Ld62;->V:F

    add-float/2addr p2, v2

    iget v2, p0, Ld62;->L:F

    const/4 v3, 0x1

    cmpg-float v2, v2, v3

    if-nez v2, :cond_4

    goto :goto_1

    :cond_4
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v2

    iget v4, p0, Ld62;->L:F

    cmpl-float v2, v2, v4

    if-lez v2, :cond_5

    goto :goto_3

    :cond_5
    :goto_1
    iget v2, p0, Ld62;->Y:F

    iget v4, p0, Ld62;->U:F

    sub-float/2addr v2, v4

    iget v4, p0, Ld62;->W:F

    add-float/2addr v2, v4

    iget v4, p0, Ld62;->M:F

    cmpg-float v4, v4, v3

    if-nez v4, :cond_6

    goto :goto_2

    :cond_6
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v4

    iget v5, p0, Ld62;->M:F

    cmpl-float v4, v4, v5

    if-lez v4, :cond_7

    goto :goto_3

    :cond_7
    :goto_2
    mul-float/2addr v2, v2

    mul-float/2addr p2, p2

    add-float/2addr p2, v2

    iget v2, p0, Ld62;->N:F

    cmpg-float v3, v2, v3

    if-nez v3, :cond_8

    goto :goto_4

    :cond_8
    mul-float/2addr v2, v2

    cmpl-float p2, p2, v2

    if-lez p2, :cond_9

    :goto_3
    invoke-virtual {p0}, Ljg0;->m()V

    return-void

    :cond_9
    :goto_4
    const/16 p2, 0xb

    if-nez p1, :cond_b

    if-eqz v0, :cond_a

    if-eq v0, p2, :cond_a

    goto :goto_5

    :cond_a
    invoke-virtual {p0}, Ljg0;->d()V

    :goto_5
    invoke-virtual {p0}, Ld62;->J()V

    return-void

    :cond_b
    const/4 v2, 0x2

    if-ne p1, v2, :cond_10

    if-eqz v0, :cond_f

    if-eq v0, v1, :cond_c

    if-eq v0, p2, :cond_f

    const/16 p1, 0xc

    if-eq v0, p1, :cond_c

    goto :goto_7

    :cond_c
    iget-object p1, p0, Ld62;->Z:Landroid/os/Handler;

    if-nez p1, :cond_d

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Ld62;->Z:Landroid/os/Handler;

    goto :goto_6

    :cond_d
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :goto_6
    iget p1, p0, Ld62;->a0:I

    add-int/2addr p1, v1

    iput p1, p0, Ld62;->a0:I

    iget p2, p0, Ld62;->Q:I

    if-ne p1, p2, :cond_e

    iget p1, p0, Ld62;->S:I

    iget p2, p0, Ld62;->R:I

    if-lt p1, p2, :cond_e

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Ld62;->a(Z)V

    return-void

    :cond_e
    iget-object p1, p0, Ld62;->Z:Landroid/os/Handler;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object p2, p0, Ld62;->b0:LeA1;

    iget-wide v0, p0, Ld62;->P:J

    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :cond_f
    invoke-virtual {p0}, Ld62;->J()V

    :cond_10
    :goto_7
    return-void
.end method

.method public final y()V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, Ld62;->a0:I

    iput v0, p0, Ld62;->S:I

    iget-object v0, p0, Ld62;->Z:Landroid/os/Handler;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
