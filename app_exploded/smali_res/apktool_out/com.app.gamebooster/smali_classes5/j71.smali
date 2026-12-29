.class public final Lj71;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LIZ0;


# instance fields
.field public a:LJp;

.field public b:Z

.field public c:I


# virtual methods
.method public final b(LT12;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final c(LpZ0;Z)V
    .locals 0

    return-void
.end method

.method public final d(LvZ0;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final e(Landroid/os/Parcelable;)V
    .locals 7

    instance-of v0, p1, Li71;

    if-eqz v0, :cond_7

    iget-object v0, p0, Lj71;->a:LJp;

    check-cast p1, Li71;

    iget v1, p1, Li71;->a:I

    iget-object v2, v0, Lh71;->M:Lf71;

    iget-object v2, v2, Lf71;->b:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v2, :cond_1

    iget-object v5, v0, Lh71;->M:Lf71;

    invoke-virtual {v5, v4}, Lf71;->a(I)Landroid/view/MenuItem;

    move-result-object v5

    invoke-interface {v5}, Landroid/view/MenuItem;->getItemId()I

    move-result v6

    if-ne v1, v6, :cond_0

    iput v1, v0, Lh71;->h:I

    iput v4, v0, Lh71;->i:I

    invoke-virtual {v0, v5}, Lh71;->setCheckedItem(Landroid/view/MenuItem;)V

    goto :goto_1

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    iget-object v0, p0, Lj71;->a:LJp;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    iget-object p1, p1, Li71;->b:LPl1;

    new-instance v1, Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v2

    invoke-direct {v1, v2}, Landroid/util/SparseArray;-><init>(I)V

    move v2, v3

    :goto_2
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v4

    if-ge v2, v4, :cond_3

    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v4

    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LPl;

    if-eqz v5, :cond_2

    new-instance v6, LOl;

    invoke-direct {v6, v0, v5}, LOl;-><init>(Landroid/content/Context;LPl;)V

    goto :goto_3

    :cond_2
    const/4 v6, 0x0

    :goto_3
    invoke-virtual {v1, v4, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_3
    iget-object p1, p0, Lj71;->a:LJp;

    iget-object v0, p1, Lh71;->v:Landroid/util/SparseArray;

    move v2, v3

    :goto_4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v4

    if-ge v2, v4, :cond_5

    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v4

    invoke-virtual {v0, v4}, Landroid/util/SparseArray;->indexOfKey(I)I

    move-result v5

    if-gez v5, :cond_4

    invoke-virtual {v1, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LOl;

    invoke-virtual {v0, v4, v5}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_5
    iget-object p1, p1, Lh71;->g:[Lg71;

    if-eqz p1, :cond_7

    array-length v1, p1

    :goto_5
    if-ge v3, v1, :cond_7

    aget-object v2, p1, v3

    instance-of v4, v2, Ld71;

    if-eqz v4, :cond_6

    check-cast v2, Ld71;

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v4

    invoke-virtual {v0, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LOl;

    if-eqz v4, :cond_6

    invoke-virtual {v2, v4}, Ld71;->setBadge(LOl;)V

    :cond_6
    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    :cond_7
    return-void
.end method

.method public final g()Landroid/os/Parcelable;
    .locals 6

    new-instance v0, Li71;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, Lj71;->a:LJp;

    invoke-virtual {v1}, Lh71;->getSelectedItemId()I

    move-result v1

    iput v1, v0, Li71;->a:I

    iget-object v1, p0, Lj71;->a:LJp;

    invoke-virtual {v1}, Lh71;->getBadgeDrawables()Landroid/util/SparseArray;

    move-result-object v1

    new-instance v2, LPl1;

    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    const/4 v3, 0x0

    :goto_0
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v4

    if-ge v3, v4, :cond_1

    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v4

    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LOl;

    if-eqz v5, :cond_0

    iget-object v5, v5, LOl;->e:LQl;

    iget-object v5, v5, LQl;->a:LPl;

    goto :goto_1

    :cond_0
    const/4 v5, 0x0

    :goto_1
    invoke-virtual {v2, v4, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    iput-object v2, v0, Li71;->b:LPl1;

    return-object v0
.end method

.method public final getId()I
    .locals 1

    iget v0, p0, Lj71;->c:I

    return v0
.end method

.method public final h(Z)V
    .locals 7

    iget-boolean v0, p0, Lj71;->b:Z

    if-eqz v0, :cond_0

    goto/16 :goto_8

    :cond_0
    if-eqz p1, :cond_1

    iget-object p1, p0, Lj71;->a:LJp;

    invoke-virtual {p1}, Lh71;->b()V

    return-void

    :cond_1
    iget-object p1, p0, Lj71;->a:LJp;

    iget-object v0, p1, Lh71;->M:Lf71;

    if-eqz v0, :cond_11

    iget-object v1, p1, Lh71;->g:[Lg71;

    if-nez v1, :cond_2

    goto/16 :goto_8

    :cond_2
    iget-object v1, p1, Lh71;->L:Lj71;

    const/4 v2, 0x1

    iput-boolean v2, v1, Lj71;->b:Z

    invoke-virtual {v0}, Lf71;->b()V

    iget-object v0, p1, Lh71;->L:Lj71;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lj71;->b:Z

    iget-object v0, p1, Lh71;->g:[Lg71;

    if-eqz v0, :cond_10

    iget-object v0, p1, Lh71;->M:Lf71;

    if-eqz v0, :cond_10

    iget-object v0, v0, Lf71;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    iget-object v3, p1, Lh71;->g:[Lg71;

    array-length v3, v3

    if-eq v0, v3, :cond_3

    goto/16 :goto_7

    :cond_3
    move v0, v1

    :goto_0
    iget-object v3, p1, Lh71;->g:[Lg71;

    array-length v3, v3

    if-ge v0, v3, :cond_8

    iget-object v3, p1, Lh71;->M:Lf71;

    invoke-virtual {v3, v0}, Lf71;->a(I)Landroid/view/MenuItem;

    move-result-object v3

    instance-of v3, v3, LbV;

    if-eqz v3, :cond_4

    iget-object v3, p1, Lh71;->g:[Lg71;

    aget-object v3, v3, v0

    instance-of v3, v3, La71;

    if-nez v3, :cond_4

    goto/16 :goto_7

    :cond_4
    iget-object v3, p1, Lh71;->M:Lf71;

    invoke-virtual {v3, v0}, Lf71;->a(I)Landroid/view/MenuItem;

    move-result-object v3

    invoke-interface {v3}, Landroid/view/MenuItem;->hasSubMenu()Z

    move-result v3

    if-eqz v3, :cond_5

    iget-object v3, p1, Lh71;->g:[Lg71;

    aget-object v3, v3, v0

    instance-of v3, v3, Lk71;

    if-nez v3, :cond_5

    move v3, v2

    goto :goto_1

    :cond_5
    move v3, v1

    :goto_1
    iget-object v4, p1, Lh71;->M:Lf71;

    invoke-virtual {v4, v0}, Lf71;->a(I)Landroid/view/MenuItem;

    move-result-object v4

    invoke-interface {v4}, Landroid/view/MenuItem;->hasSubMenu()Z

    move-result v4

    if-nez v4, :cond_6

    iget-object v4, p1, Lh71;->g:[Lg71;

    aget-object v4, v4, v0

    instance-of v4, v4, Ld71;

    if-nez v4, :cond_6

    move v4, v2

    goto :goto_2

    :cond_6
    move v4, v1

    :goto_2
    iget-object v5, p1, Lh71;->M:Lf71;

    invoke-virtual {v5, v0}, Lf71;->a(I)Landroid/view/MenuItem;

    move-result-object v5

    instance-of v5, v5, LbV;

    if-nez v5, :cond_7

    if-nez v3, :cond_10

    if-eqz v4, :cond_7

    goto/16 :goto_7

    :cond_7
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_8
    iget v0, p1, Lh71;->h:I

    iget-object v3, p1, Lh71;->M:Lf71;

    iget-object v3, v3, Lf71;->b:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    move v4, v1

    :goto_3
    if-ge v4, v3, :cond_a

    iget-object v5, p1, Lh71;->M:Lf71;

    invoke-virtual {v5, v4}, Lf71;->a(I)Landroid/view/MenuItem;

    move-result-object v5

    invoke-interface {v5}, Landroid/view/MenuItem;->isChecked()Z

    move-result v6

    if-eqz v6, :cond_9

    invoke-virtual {p1, v5}, Lh71;->setCheckedItem(Landroid/view/MenuItem;)V

    invoke-interface {v5}, Landroid/view/MenuItem;->getItemId()I

    move-result v5

    iput v5, p1, Lh71;->h:I

    iput v4, p1, Lh71;->i:I

    :cond_9
    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_a
    iget v4, p1, Lh71;->h:I

    if-eq v0, v4, :cond_b

    iget-object v0, p1, Lh71;->a:LFk;

    if-eqz v0, :cond_b

    invoke-static {p1, v0}, Lje2;->a(Landroid/view/ViewGroup;Lce2;)V

    :cond_b
    iget v0, p1, Lh71;->e:I

    invoke-virtual {p1}, Lh71;->getCurrentVisibleContentItemCount()I

    move-result v4

    const/4 v5, -0x1

    if-ne v0, v5, :cond_c

    const/4 v0, 0x3

    if-le v4, v0, :cond_d

    goto :goto_4

    :cond_c
    if-nez v0, :cond_d

    :goto_4
    move v0, v2

    goto :goto_5

    :cond_d
    move v0, v1

    :goto_5
    move v4, v1

    :goto_6
    if-ge v4, v3, :cond_11

    iget-object v5, p1, Lh71;->L:Lj71;

    iput-boolean v2, v5, Lj71;->b:Z

    iget-object v5, p1, Lh71;->g:[Lg71;

    aget-object v5, v5, v4

    iget-boolean v6, p1, Lh71;->R:Z

    invoke-interface {v5, v6}, Lg71;->setExpanded(Z)V

    iget-object v5, p1, Lh71;->g:[Lg71;

    aget-object v5, v5, v4

    instance-of v6, v5, Ld71;

    if-eqz v6, :cond_e

    check-cast v5, Ld71;

    iget v6, p1, Lh71;->e:I

    invoke-virtual {v5, v6}, Ld71;->setLabelVisibilityMode(I)V

    iget v6, p1, Lh71;->f:I

    invoke-virtual {v5, v6}, Ld71;->setItemIconGravity(I)V

    iget v6, p1, Lh71;->H:I

    invoke-virtual {v5, v6}, Ld71;->setItemGravity(I)V

    invoke-virtual {v5, v0}, Ld71;->setShifting(Z)V

    :cond_e
    iget-object v5, p1, Lh71;->M:Lf71;

    invoke-virtual {v5, v4}, Lf71;->a(I)Landroid/view/MenuItem;

    move-result-object v5

    instance-of v5, v5, LvZ0;

    if-eqz v5, :cond_f

    iget-object v5, p1, Lh71;->g:[Lg71;

    aget-object v5, v5, v4

    iget-object v6, p1, Lh71;->M:Lf71;

    invoke-virtual {v6, v4}, Lf71;->a(I)Landroid/view/MenuItem;

    move-result-object v6

    check-cast v6, LvZ0;

    invoke-interface {v5, v6}, LKZ0;->b(LvZ0;)V

    :cond_f
    iget-object v5, p1, Lh71;->L:Lj71;

    iput-boolean v1, v5, Lj71;->b:Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_6

    :cond_10
    :goto_7
    invoke-virtual {p1}, Lh71;->b()V

    :cond_11
    :goto_8
    return-void
.end method

.method public final i()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final j(LvZ0;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final k(Landroid/content/Context;LpZ0;)V
    .locals 0

    iget-object p1, p0, Lj71;->a:LJp;

    invoke-virtual {p1, p2}, Lh71;->a(LpZ0;)V

    return-void
.end method
