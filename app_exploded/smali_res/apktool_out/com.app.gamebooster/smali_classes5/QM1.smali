.class public final LQM1;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# virtual methods
.method public final clearFocus()V
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    invoke-super {p0}, Landroid/view/View;->clearFocus()V

    :cond_0
    return-void
.end method
