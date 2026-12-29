.class public final Llb0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LYa0;


# virtual methods
.method public final o(LWa0;)V
    .locals 2

    invoke-static {p0}, Lrh0;->i(Lg11;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0}, Lg11;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p0}, Lrh0;->i(Lg11;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->hasFocusable()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-interface {p1, v1}, LWa0;->b(Z)V

    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {v1, v0}, LPa0;->a(Landroid/view/View;Landroid/view/View;)LiE1;

    move-result-object v0

    invoke-interface {p1, v0}, LWa0;->c(LiE1;)V

    :cond_1
    return-void
.end method
