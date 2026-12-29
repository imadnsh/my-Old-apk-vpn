.class public final LKJ1;
.super Ljg0;
.source "SourceFile"


# instance fields
.field public L:LJJ1;

.field public M:D

.field public N:D

.field public O:F

.field public P:F

.field public final Q:LxZ1;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljg0;-><init>()V

    const/high16 v0, 0x7fc00000    # Float.NaN

    iput v0, p0, LKJ1;->O:F

    iput v0, p0, LKJ1;->P:F

    new-instance v0, LxZ1;

    const/16 v1, 0x1d

    invoke-direct {v0, p0, v1}, LxZ1;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LKJ1;->Q:LxZ1;

    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LKJ1;->N:D

    iput-wide v0, p0, LKJ1;->M:D

    return-void
.end method

.method public final a(Z)V
    .locals 2

    iget v0, p0, Ljg0;->f:I

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, LKJ1;->B()V

    :cond_0
    invoke-super {p0, p1}, Ljg0;->a(Z)V

    return-void
.end method

.method public final v(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 13

    const-string v0, "sourceEvent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Ljg0;->f:I

    if-nez v0, :cond_0

    invoke-virtual {p0}, LKJ1;->B()V

    new-instance v0, LJJ1;

    iget-object v1, p0, LKJ1;->Q:LxZ1;

    invoke-direct {v0, v1}, LJJ1;-><init>(LxZ1;)V

    iput-object v0, p0, LKJ1;->L:LJJ1;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iput v0, p0, LKJ1;->O:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    iput p1, p0, LKJ1;->P:F

    invoke-virtual {p0}, Ljg0;->d()V

    :cond_0
    iget-object p1, p0, LKJ1;->L:LJJ1;

    const/4 v0, 0x1

    const/4 v1, 0x2

    if-eqz p1, :cond_d

    iget-object v2, p1, LJJ1;->a:LxZ1;

    iget-object v3, p1, LJJ1;->i:[I

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v4

    const/4 v5, -0x1

    const/4 v6, 0x0

    if-eqz v4, :cond_c

    if-eq v4, v0, :cond_a

    if-eq v4, v1, :cond_8

    const/4 v2, 0x5

    if-eq v4, v2, :cond_5

    const/4 v2, 0x6

    if-eq v4, v2, :cond_1

    goto/16 :goto_0

    :cond_1
    iget-boolean v2, p1, LJJ1;->h:Z

    if-eqz v2, :cond_d

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v2

    invoke-virtual {p2, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v2

    aget v4, v3, v6

    if-ne v2, v4, :cond_3

    aget v2, v3, v0

    aput v2, v3, v6

    aput v5, v3, v0

    iget-boolean v2, p1, LJJ1;->j:Z

    if-eqz v2, :cond_2

    goto/16 :goto_0

    :cond_2
    iput-boolean v0, p1, LJJ1;->j:Z

    goto/16 :goto_0

    :cond_3
    aget v4, v3, v0

    if-ne v2, v4, :cond_d

    aput v5, v3, v0

    iget-boolean v2, p1, LJJ1;->j:Z

    if-eqz v2, :cond_4

    goto/16 :goto_0

    :cond_4
    iput-boolean v0, p1, LJJ1;->j:Z

    goto/16 :goto_0

    :cond_5
    iget-boolean v2, p1, LJJ1;->h:Z

    if-eqz v2, :cond_6

    iget-boolean v2, p1, LJJ1;->j:Z

    if-eqz v2, :cond_7

    :cond_6
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v2

    invoke-virtual {p2, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v2

    aput v2, v3, v0

    invoke-virtual {p1, p2}, LJJ1;->a(Landroid/view/MotionEvent;)V

    :cond_7
    iget-boolean v2, p1, LJJ1;->h:Z

    if-nez v2, :cond_d

    iput-boolean v0, p1, LJJ1;->h:Z

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v2

    iput-wide v2, p1, LJJ1;->c:J

    const-wide/high16 v2, 0x7ff8000000000000L    # Double.NaN

    iput-wide v2, p1, LJJ1;->d:D

    goto :goto_0

    :cond_8
    iget-boolean v3, p1, LJJ1;->h:Z

    if-eqz v3, :cond_d

    invoke-virtual {p1, p2}, LJJ1;->a(Landroid/view/MotionEvent;)V

    iget-boolean v3, p1, LJJ1;->j:Z

    if-nez v3, :cond_d

    if-eqz v2, :cond_d

    iget-object v2, v2, LxZ1;->b:Ljava/lang/Object;

    check-cast v2, LKJ1;

    iget-wide v3, v2, LKJ1;->M:D

    iget-wide v7, p1, LJJ1;->e:D

    add-double/2addr v7, v3

    iput-wide v7, v2, LKJ1;->M:D

    iget-wide v9, p1, LJJ1;->b:J

    iget-wide v11, p1, LJJ1;->c:J

    sub-long/2addr v9, v11

    const-wide/16 v11, 0x0

    cmp-long p1, v9, v11

    if-lez p1, :cond_9

    sub-double v3, v7, v3

    long-to-double v9, v9

    div-double/2addr v3, v9

    iput-wide v3, v2, LKJ1;->N:D

    :cond_9
    invoke-static {v7, v8}, Ljava/lang/Math;->abs(D)D

    move-result-wide v3

    const-wide v7, 0x3fb657184ae74487L    # 0.08726646259971647

    cmpl-double p1, v3, v7

    if-ltz p1, :cond_d

    iget p1, v2, Ljg0;->f:I

    if-ne p1, v1, :cond_d

    invoke-virtual {v2, v6}, LKJ1;->a(Z)V

    goto :goto_0

    :cond_a
    iget-boolean v3, p1, LJJ1;->h:Z

    if-eqz v3, :cond_d

    iput-boolean v6, p1, LJJ1;->j:Z

    iput-boolean v6, p1, LJJ1;->h:Z

    if-eqz v2, :cond_d

    iget-object p1, v2, LxZ1;->b:Ljava/lang/Object;

    check-cast p1, LKJ1;

    iget v2, p1, Ljg0;->f:I

    const/4 v3, 0x4

    if-ne v2, v3, :cond_b

    invoke-virtual {p1}, Ljg0;->k()V

    goto :goto_0

    :cond_b
    invoke-virtual {p1}, Ljg0;->m()V

    goto :goto_0

    :cond_c
    iput-boolean v6, p1, LJJ1;->h:Z

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result p1

    invoke-virtual {p2, p1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result p1

    aput p1, v3, v6

    aput v5, v3, v0

    :cond_d
    :goto_0
    iget-object p1, p0, LKJ1;->L:LJJ1;

    if-eqz p1, :cond_f

    new-instance v2, Landroid/graphics/PointF;

    iget v3, p1, LJJ1;->f:F

    iget p1, p1, LJJ1;->g:F

    invoke-direct {v2, v3, p1}, Landroid/graphics/PointF;-><init>(FF)V

    iget-object p1, p0, Ljg0;->z:Llg0;

    if-eqz p1, :cond_e

    iget-object v3, p0, Ljg0;->e:Landroid/view/View;

    invoke-virtual {p1, v3, v2}, Llg0;->k(Landroid/view/View;Landroid/graphics/PointF;)V

    goto :goto_1

    :cond_e
    const/high16 p1, 0x7fc00000    # Float.NaN

    iput p1, v2, Landroid/graphics/PointF;->x:F

    iput p1, v2, Landroid/graphics/PointF;->y:F

    :goto_1
    iget p1, v2, Landroid/graphics/PointF;->x:F

    iput p1, p0, LKJ1;->O:F

    iget p1, v2, Landroid/graphics/PointF;->y:F

    iput p1, p0, LKJ1;->P:F

    :cond_f
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    if-ne p1, v0, :cond_10

    iget p1, p0, Ljg0;->f:I

    if-ne p1, v1, :cond_10

    invoke-virtual {p0}, Ljg0;->m()V

    :cond_10
    return-void
.end method

.method public final y()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LKJ1;->L:LJJ1;

    const/high16 v0, 0x7fc00000    # Float.NaN

    iput v0, p0, LKJ1;->O:F

    iput v0, p0, LKJ1;->P:F

    invoke-virtual {p0}, LKJ1;->B()V

    return-void
.end method
