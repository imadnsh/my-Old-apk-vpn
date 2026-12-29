.class public interface abstract LJ61;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract a()Z
.end method

.method public abstract b(Landroid/view/MotionEvent;)Z
.end method

.method public abstract c()Z
.end method

.method public abstract d()Z
.end method

.method public e(Landroid/view/View;)Z
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/View;->isPressed()Z

    move-result p1

    return p1
.end method

.method public abstract f(Ljg0;)Ljava/lang/Boolean;
.end method

.method public abstract g(Landroid/view/View;Landroid/view/MotionEvent;)Ljava/lang/Boolean;
.end method

.method public abstract h(Landroid/view/MotionEvent;)V
.end method

.method public abstract i(Landroid/view/MotionEvent;)V
.end method
