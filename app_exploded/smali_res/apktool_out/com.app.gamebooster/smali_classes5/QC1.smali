.class public final LQC1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public a:LTC1;


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    const-string p2, "v"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LQC1;->a:LTC1;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, LTC1;->getRemoveClippedSubviews()Z

    move-result p2

    const/4 p3, 0x1

    if-ne p2, p3, :cond_0

    iget-object p2, p0, LQC1;->a:LTC1;

    if-eqz p2, :cond_0

    invoke-static {p2, p1}, LTC1;->access$updateSubviewClipStatus(LTC1;Landroid/view/View;)V

    :cond_0
    return-void
.end method
