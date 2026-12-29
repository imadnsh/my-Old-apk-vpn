.class public final LwV0;
.super Ljg0;
.source "SourceFile"


# virtual methods
.method public final v(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 0

    const-string p1, "sourceEvent"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget p1, p0, Ljg0;->f:I

    if-nez p1, :cond_0

    invoke-virtual {p0}, Ljg0;->d()V

    :cond_0
    return-void
.end method
