.class public final LNw1;
.super Ljg0;
.source "SourceFile"


# instance fields
.field public final synthetic L:LOw1;


# direct methods
.method public constructor <init>(LOw1;I)V
    .locals 0

    iput-object p1, p0, LNw1;->L:LOw1;

    invoke-direct {p0}, Ljg0;-><init>()V

    iput p2, p0, Ljg0;->d:I

    return-void
.end method


# virtual methods
.method public final J(Landroid/view/MotionEvent;)V
    .locals 4

    iget v0, p0, Ljg0;->f:I

    if-nez v0, :cond_3

    iget-object v0, p0, LNw1;->L:LOw1;

    iget-boolean v1, v0, LOw1;->e:Z

    if-eqz v1, :cond_2

    iget-object v1, p0, Ljg0;->z:Llg0;

    if-eqz v1, :cond_2

    iget-object v1, v1, Llg0;->e:Ljava/util/ArrayList;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljg0;

    iget v2, v2, Ljg0;->f:I

    const/4 v3, 0x4

    if-ne v2, v3, :cond_1

    goto :goto_1

    :cond_2
    :goto_0
    invoke-virtual {p0}, Ljg0;->d()V

    const/4 v1, 0x0

    iput-boolean v1, v0, LOw1;->e:Z

    :cond_3
    :goto_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    const/16 v0, 0xa

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    return-void

    :cond_5
    :goto_2
    invoke-virtual {p0}, Ljg0;->k()V

    return-void
.end method

.method public final t()V
    .locals 10

    const/4 v0, 0x1

    iget-object v1, p0, LNw1;->L:LOw1;

    iput-boolean v0, v1, LOw1;->e:Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v6, 0x3

    const/4 v7, 0x0

    move-wide v4, v2

    invoke-static/range {v2 .. v9}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    const/4 v2, 0x3

    invoke-virtual {v0, v2}, Landroid/view/MotionEvent;->setAction(I)V

    iget-object v1, v1, LOw1;->d:Landroid/view/ViewGroup;

    instance-of v2, v1, LDJ1;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, LDJ1;

    invoke-interface {v2, v1, v0}, LDJ1;->a(Landroid/view/View;Landroid/view/MotionEvent;)V

    :cond_0
    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    return-void
.end method

.method public final v(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 1

    const-string v0, "sourceEvent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LNw1;->J(Landroid/view/MotionEvent;)V

    return-void
.end method

.method public final w(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 1

    const-string v0, "sourceEvent"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LNw1;->J(Landroid/view/MotionEvent;)V

    return-void
.end method
