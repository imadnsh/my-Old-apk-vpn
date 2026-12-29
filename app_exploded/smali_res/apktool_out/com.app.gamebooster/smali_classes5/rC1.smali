.class public final LrC1;
.super LYJ0;
.source "SourceFile"

# interfaces
.implements Law2;


# instance fields
.field public A:I

.field public B:Z

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method


# virtual methods
.method public final g(Lcom/facebook/yoga/YogaNodeJNIBase;FLbw2;FLbw2;)J
    .locals 0

    iget-boolean p1, p0, LrC1;->B:Z

    if-nez p1, :cond_0

    new-instance p1, LoC1;

    iget-object p2, p0, LfC1;->d:LS92;

    invoke-static {p2}, LR81;->m(Ljava/lang/Object;)V

    invoke-direct {p1, p2}, LoC1;-><init>(Landroid/content/Context;)V

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Lm42;->setShowText(Z)V

    invoke-static {p2, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    invoke-virtual {p1, p2, p2}, Landroid/view/View;->measure(II)V

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result p2

    iput p2, p0, LrC1;->z:I

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    move-result p1

    iput p1, p0, LrC1;->A:I

    const/4 p1, 0x1

    iput-boolean p1, p0, LrC1;->B:Z

    :cond_0
    iget p1, p0, LrC1;->z:I

    iget p2, p0, LrC1;->A:I

    int-to-float p1, p1

    int-to-float p2, p2

    invoke-static {p1, p2}, Lhp2;->b(FF)J

    move-result-wide p1

    return-wide p1
.end method
