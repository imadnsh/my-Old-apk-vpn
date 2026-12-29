.class public final LAz1;
.super LTC1;
.source "SourceFile"


# instance fields
.field public final a:Z


# direct methods
.method public constructor <init>(LS92;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    invoke-static {p1}, LY51;->J(Landroid/content/Context;)Z

    move-result p1

    iput-boolean p1, p0, LAz1;->a:Z

    return-void
.end method


# virtual methods
.method public getRemoveClippedSubviews()Z
    .locals 1

    invoke-super {p0}, LTC1;->getRemoveClippedSubviews()Z

    move-result v0

    return v0
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    iget-boolean p1, p0, LAz1;->a:Z

    if-eqz p1, :cond_0

    sub-int/2addr p4, p2

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setLeft(I)V

    invoke-virtual {p0, p3}, Landroid/view/View;->setTop(I)V

    invoke-virtual {p0, p4}, Landroid/view/View;->setRight(I)V

    invoke-virtual {p0, p5}, Landroid/view/View;->setBottom(I)V

    :cond_0
    return-void
.end method

.method public setRemoveClippedSubviews(Z)V
    .locals 1

    iget-boolean v0, p0, LAz1;->a:Z

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    invoke-super {p0, p1}, LTC1;->setRemoveClippedSubviews(Z)V

    return-void

    :cond_0
    invoke-super {p0, p1}, LTC1;->setRemoveClippedSubviews(Z)V

    return-void
.end method
