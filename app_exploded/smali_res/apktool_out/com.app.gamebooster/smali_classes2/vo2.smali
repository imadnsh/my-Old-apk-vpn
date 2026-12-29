.class public abstract Lvo2;
.super LMF;
.source "SourceFile"


# instance fields
.field public a:LOw;

.field public b:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lvo2;->b:I

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 4
    iput p1, p0, Lvo2;->b:I

    return-void
.end method


# virtual methods
.method public h(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Lvo2;->t(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)V

    iget-object p1, p0, Lvo2;->a:LOw;

    if-nez p1, :cond_0

    new-instance p1, LOw;

    const/4 p3, 0x4

    invoke-direct {p1, p2, p3}, LOw;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Lvo2;->a:LOw;

    :cond_0
    iget-object p1, p0, Lvo2;->a:LOw;

    iget-object p2, p1, LOw;->e:Ljava/lang/Object;

    check-cast p2, Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    move-result p3

    iput p3, p1, LOw;->b:I

    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    move-result p2

    iput p2, p1, LOw;->c:I

    iget-object p1, p0, Lvo2;->a:LOw;

    invoke-virtual {p1}, LOw;->c()V

    iget p1, p0, Lvo2;->b:I

    if-eqz p1, :cond_2

    iget-object p2, p0, Lvo2;->a:LOw;

    iget p3, p2, LOw;->d:I

    if-eq p3, p1, :cond_1

    iput p1, p2, LOw;->d:I

    invoke-virtual {p2}, LOw;->c()V

    :cond_1
    const/4 p1, 0x0

    iput p1, p0, Lvo2;->b:I

    :cond_2
    const/4 p1, 0x1

    return p1
.end method

.method public final s()I
    .locals 1

    iget-object v0, p0, Lvo2;->a:LOw;

    if-eqz v0, :cond_0

    iget v0, v0, LOw;->d:I

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public t(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)V
    .locals 0

    invoke-virtual {p1, p3, p2}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->q(ILandroid/view/View;)V

    return-void
.end method
