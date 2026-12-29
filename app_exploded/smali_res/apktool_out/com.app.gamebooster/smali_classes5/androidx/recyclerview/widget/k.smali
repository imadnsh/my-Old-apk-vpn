.class public abstract Landroidx/recyclerview/widget/k;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LwE1;

.field public b:Ljava/util/ArrayList;

.field public c:J

.field public d:J

.field public e:J

.field public f:J


# direct methods
.method public static b(Landroidx/recyclerview/widget/q;)V
    .locals 2

    iget v0, p0, Landroidx/recyclerview/widget/q;->mFlags:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/q;->isInvalid()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    and-int/lit8 v0, v0, 0x4

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/q;->getOldPosition()I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/q;->getAbsoluteAdapterPosition()I

    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public abstract a(Landroidx/recyclerview/widget/q;Landroidx/recyclerview/widget/q;LxE1;LxE1;)Z
.end method

.method public final c(Landroidx/recyclerview/widget/q;)V
    .locals 3

    iget-object v0, p0, Landroidx/recyclerview/widget/k;->a:LwE1;

    if-eqz v0, :cond_1

    check-cast v0, LQ71;

    iget-object v0, v0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    const/4 v1, 0x1

    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/q;->setIsRecyclable(Z)V

    iget-object v1, p1, Landroidx/recyclerview/widget/q;->mShadowedHolder:Landroidx/recyclerview/widget/q;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-object v1, p1, Landroidx/recyclerview/widget/q;->mShadowingHolder:Landroidx/recyclerview/widget/q;

    if-nez v1, :cond_0

    iput-object v2, p1, Landroidx/recyclerview/widget/q;->mShadowedHolder:Landroidx/recyclerview/widget/q;

    :cond_0
    iput-object v2, p1, Landroidx/recyclerview/widget/q;->mShadowingHolder:Landroidx/recyclerview/widget/q;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/q;->shouldBeKeptAsChild()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p1, Landroidx/recyclerview/widget/q;->itemView:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->removeAnimatingView(Landroid/view/View;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/q;->isTmpDetached()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object p1, p1, Landroidx/recyclerview/widget/q;->itemView:Landroid/view/View;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->removeDetachedView(Landroid/view/View;Z)V

    :cond_1
    return-void
.end method

.method public abstract d(Landroidx/recyclerview/widget/q;)V
.end method

.method public abstract e()V
.end method

.method public abstract f()Z
.end method
