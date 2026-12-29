.class public final Ltj1;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# instance fields
.field public a:I


# virtual methods
.method public final onMeasure(II)V
    .locals 1

    iget p1, p0, Ltj1;->a:I

    const/high16 v0, -0x80000000

    invoke-static {p1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    return-void
.end method
