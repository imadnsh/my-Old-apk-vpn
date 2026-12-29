.class public abstract Lh71;
.super Landroid/view/ViewGroup;
.source "SourceFile"

# interfaces
.implements LLZ0;


# static fields
.field public static final W:[I

.field public static final a0:[I


# instance fields
.field public A:Z

.field public B:I

.field public C:I

.field public D:I

.field public E:I

.field public F:I

.field public G:I

.field public H:I

.field public I:LDS1;

.field public J:Z

.field public K:Landroid/content/res/ColorStateList;

.field public L:Lj71;

.field public M:Lf71;

.field public N:Z

.field public O:Z

.field public P:I

.field public Q:I

.field public R:Z

.field public S:Landroid/view/MenuItem;

.field public T:I

.field public U:Z

.field public final V:Landroid/graphics/Rect;

.field public final a:LFk;

.field public final b:Lu3;

.field public c:Luq1;

.field public final d:Landroid/util/SparseArray;

.field public e:I

.field public f:I

.field public g:[Lg71;

.field public h:I

.field public i:I

.field public j:Landroid/content/res/ColorStateList;

.field public k:I

.field public l:Landroid/content/res/ColorStateList;

.field public final m:Landroid/content/res/ColorStateList;

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public r:Z

.field public s:Landroid/graphics/drawable/Drawable;

.field public t:Landroid/content/res/ColorStateList;

.field public u:I

.field public final v:Landroid/util/SparseArray;

.field public w:I

.field public x:I

.field public y:I

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const v0, 0x10100a0

    filled-new-array {v0}, [I

    move-result-object v0

    sput-object v0, Lh71;->W:[I

    const v0, -0x101009e

    filled-new-array {v0}, [I

    move-result-object v0

    sput-object v0, Lh71;->a0:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lh71;->d:Landroid/util/SparseArray;

    const/4 p1, -0x1

    iput p1, p0, Lh71;->h:I

    iput p1, p0, Lh71;->i:I

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Lh71;->v:Landroid/util/SparseArray;

    iput p1, p0, Lh71;->w:I

    iput p1, p0, Lh71;->x:I

    iput p1, p0, Lh71;->y:I

    iput p1, p0, Lh71;->z:I

    const/16 p1, 0x31

    iput p1, p0, Lh71;->H:I

    const/4 p1, 0x0

    iput-boolean p1, p0, Lh71;->J:Z

    const/4 v0, 0x1

    iput v0, p0, Lh71;->P:I

    iput p1, p0, Lh71;->Q:I

    const/4 v1, 0x0

    iput-object v1, p0, Lh71;->S:Landroid/view/MenuItem;

    const/4 v2, 0x7

    iput v2, p0, Lh71;->T:I

    iput-boolean p1, p0, Lh71;->U:Z

    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    iput-object v2, p0, Lh71;->V:Landroid/graphics/Rect;

    invoke-virtual {p0}, Lh71;->c()Landroid/content/res/ColorStateList;

    move-result-object v2

    iput-object v2, p0, Lh71;->m:Landroid/content/res/ColorStateList;

    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v2

    if-eqz v2, :cond_0

    iput-object v1, p0, Lh71;->a:LFk;

    goto :goto_0

    :cond_0
    new-instance v1, LFk;

    invoke-direct {v1}, LFk;-><init>()V

    iput-object v1, p0, Lh71;->a:LFk;

    invoke-virtual {v1, p1}, Lle2;->S(I)V

    invoke-virtual {v1}, Lle2;->n()V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0b0031

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v2

    const v3, 0x7f0403fc

    invoke-static {p1, v3, v2}, LGa2;->d0(Landroid/content/Context;II)I

    move-result p1

    int-to-long v2, p1

    invoke-virtual {v1, v2, v3}, Lle2;->Q(J)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const v2, 0x7f040409

    sget-object v3, Lkd;->b:LP50;

    invoke-static {p1, v2, v3}, LGa2;->e0(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    invoke-virtual {v1, p1}, Lle2;->R(Landroid/animation/TimeInterpolator;)V

    new-instance p1, Ly92;

    invoke-direct {p1}, Lce2;-><init>()V

    invoke-virtual {v1, p1}, Lle2;->O(Lce2;)V

    :goto_0
    new-instance p1, Lu3;

    move-object v1, p0

    check-cast v1, LJp;

    const/4 v2, 0x3

    invoke-direct {p1, v1, v2}, Lu3;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Lh71;->b:Lu3;

    invoke-virtual {p0, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    return-void
.end method

.method private getCollapsedVisibleItemCount()I
    .locals 2

    iget v0, p0, Lh71;->T:I

    iget-object v1, p0, Lh71;->M:Lf71;

    iget v1, v1, Lf71;->e:I

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    return v0
.end method

.method private getNewItem()Ld71;
    .locals 2

    iget-object v0, p0, Lh71;->c:Luq1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Luq1;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld71;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, LIp;

    invoke-direct {v1, v0}, Ld71;-><init>(Landroid/content/Context;)V

    return-object v1

    :cond_1
    return-object v0
.end method

.method private setBadgeIfNeeded(Ld71;)V
    .locals 2

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    iget-object v1, p0, Lh71;->v:Landroid/util/SparseArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LOl;

    if-eqz v0, :cond_0

    invoke-virtual {p1, v0}, Ld71;->setBadge(LOl;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final a(LpZ0;)V
    .locals 1

    new-instance v0, Lf71;

    invoke-direct {v0, p1}, Lf71;-><init>(LpZ0;)V

    iput-object v0, p0, Lh71;->M:Lf71;

    return-void
.end method

.method public final b()V
    .locals 13

    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    iget-object v0, p0, Lh71;->g:[Lg71;

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    iget-object v3, p0, Lh71;->c:Luq1;

    if-eqz v3, :cond_1

    array-length v3, v0

    move v4, v2

    :goto_0
    if-ge v4, v3, :cond_1

    aget-object v5, v0, v4

    instance-of v6, v5, Ld71;

    if-eqz v6, :cond_0

    iget-object v6, p0, Lh71;->c:Luq1;

    check-cast v5, Ld71;

    invoke-virtual {v6, v5}, Luq1;->a(Ljava/lang/Object;)Z

    iget-object v6, v5, Ld71;->t:Landroid/widget/ImageView;

    invoke-virtual {v5, v6}, Ld71;->j(Landroid/view/View;)V

    iput-object v1, v5, Ld71;->I:LvZ0;

    const/4 v6, 0x0

    iput v6, v5, Ld71;->O:F

    iput-boolean v2, v5, Ld71;->a:Z

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lh71;->L:Lj71;

    const/4 v3, 0x1

    iput-boolean v3, v0, Lj71;->b:Z

    iget-object v0, p0, Lh71;->M:Lf71;

    invoke-virtual {v0}, Lf71;->b()V

    iget-object v0, p0, Lh71;->L:Lj71;

    iput-boolean v2, v0, Lj71;->b:Z

    iget-object v0, p0, Lh71;->M:Lf71;

    iget v0, v0, Lf71;->c:I

    if-nez v0, :cond_2

    iput v2, p0, Lh71;->h:I

    iput v2, p0, Lh71;->i:I

    iput-object v1, p0, Lh71;->g:[Lg71;

    iput-object v1, p0, Lh71;->c:Luq1;

    return-void

    :cond_2
    iget-object v1, p0, Lh71;->c:Luq1;

    if-eqz v1, :cond_3

    iget v1, p0, Lh71;->Q:I

    if-eq v1, v0, :cond_4

    :cond_3
    iput v0, p0, Lh71;->Q:I

    new-instance v1, Luq1;

    invoke-direct {v1, v0}, Luq1;-><init>(I)V

    iput-object v1, p0, Lh71;->c:Luq1;

    :cond_4
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    move v1, v2

    :goto_1
    iget-object v4, p0, Lh71;->M:Lf71;

    iget-object v4, v4, Lf71;->b:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ge v1, v4, :cond_5

    iget-object v4, p0, Lh71;->M:Lf71;

    invoke-virtual {v4, v1}, Lf71;->a(I)Landroid/view/MenuItem;

    move-result-object v4

    invoke-interface {v4}, Landroid/view/MenuItem;->getItemId()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_5
    move v1, v2

    :goto_2
    iget-object v4, p0, Lh71;->v:Landroid/util/SparseArray;

    invoke-virtual {v4}, Landroid/util/SparseArray;->size()I

    move-result v5

    if-ge v1, v5, :cond_7

    invoke-virtual {v4, v1}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v0, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_6

    invoke-virtual {v4, v5}, Landroid/util/SparseArray;->delete(I)V

    :cond_6
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_7
    iget-object v0, p0, Lh71;->M:Lf71;

    iget-object v0, v0, Lf71;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    new-array v1, v0, [Lg71;

    iput-object v1, p0, Lh71;->g:[Lg71;

    iget v1, p0, Lh71;->e:I

    invoke-virtual {p0}, Lh71;->getCurrentVisibleContentItemCount()I

    move-result v4

    const/4 v5, -0x1

    if-ne v1, v5, :cond_8

    const/4 v1, 0x3

    if-le v4, v1, :cond_9

    goto :goto_3

    :cond_8
    if-nez v1, :cond_9

    :goto_3
    move v1, v3

    goto :goto_4

    :cond_9
    move v1, v2

    :goto_4
    move v4, v2

    move v6, v4

    move v7, v6

    :goto_5
    if-ge v4, v0, :cond_11

    iget-object v8, p0, Lh71;->M:Lf71;

    invoke-virtual {v8, v4}, Lf71;->a(I)Landroid/view/MenuItem;

    move-result-object v8

    instance-of v9, v8, LbV;

    if-eqz v9, :cond_a

    new-instance v10, La71;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v11

    invoke-direct {v10, v11}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    invoke-static {v11}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v11

    const v12, 0x7f0d029a

    invoke-virtual {v11, v12, v10, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    invoke-virtual {v10}, La71;->a()V

    invoke-interface {v10, v3}, Lg71;->setOnlyShowWhenExpanded(Z)V

    iget-boolean v11, p0, Lh71;->U:Z

    invoke-virtual {v10, v11}, La71;->setDividersEnabled(Z)V

    goto :goto_8

    :cond_a
    invoke-interface {v8}, Landroid/view/MenuItem;->hasSubMenu()Z

    move-result v10

    if-eqz v10, :cond_d

    if-gtz v6, :cond_c

    new-instance v10, Lk71;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-direct {v10, v6}, Lk71;-><init>(Landroid/content/Context;)V

    iget v6, p0, Lh71;->q:I

    if-eqz v6, :cond_b

    goto :goto_6

    :cond_b
    iget v6, p0, Lh71;->o:I

    :goto_6
    invoke-virtual {v10, v6}, Lk71;->setTextAppearance(I)V

    iget-object v6, p0, Lh71;->l:Landroid/content/res/ColorStateList;

    invoke-virtual {v10, v6}, Lk71;->setTextColor(Landroid/content/res/ColorStateList;)V

    invoke-interface {v10, v3}, Lg71;->setOnlyShowWhenExpanded(Z)V

    move-object v6, v8

    check-cast v6, LvZ0;

    invoke-virtual {v10, v6}, Lk71;->b(LvZ0;)V

    invoke-interface {v8}, Landroid/view/MenuItem;->getSubMenu()Landroid/view/SubMenu;

    move-result-object v6

    invoke-interface {v6}, Landroid/view/Menu;->size()I

    move-result v6

    goto :goto_8

    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Only one layer of submenu is supported; a submenu inside a submenu is not supported by the Navigation Bar."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_d
    if-lez v6, :cond_e

    move-object v10, v8

    check-cast v10, LvZ0;

    invoke-virtual {p0, v4, v10, v1, v3}, Lh71;->e(ILvZ0;ZZ)Ld71;

    move-result-object v10

    add-int/lit8 v6, v6, -0x1

    goto :goto_8

    :cond_e
    move-object v10, v8

    check-cast v10, LvZ0;

    iget v11, p0, Lh71;->T:I

    if-lt v7, v11, :cond_f

    move v11, v3

    goto :goto_7

    :cond_f
    move v11, v2

    :goto_7
    invoke-virtual {p0, v4, v10, v1, v11}, Lh71;->e(ILvZ0;ZZ)Ld71;

    move-result-object v10

    add-int/lit8 v7, v7, 0x1

    :goto_8
    if-nez v9, :cond_10

    invoke-interface {v8}, Landroid/view/MenuItem;->isCheckable()Z

    move-result v8

    if-eqz v8, :cond_10

    iget v8, p0, Lh71;->i:I

    if-ne v8, v5, :cond_10

    iput v4, p0, Lh71;->i:I

    :cond_10
    iget-object v8, p0, Lh71;->g:[Lg71;

    aput-object v10, v8, v4

    invoke-virtual {p0, v10}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_5

    :cond_11
    sub-int/2addr v0, v3

    iget v1, p0, Lh71;->i:I

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    iput v0, p0, Lh71;->i:I

    iget-object v1, p0, Lh71;->g:[Lg71;

    aget-object v0, v1, v0

    invoke-interface {v0}, LKZ0;->getItemData()LvZ0;

    move-result-object v0

    invoke-virtual {p0, v0}, Lh71;->setCheckedItem(Landroid/view/MenuItem;)V

    return-void
.end method

.method public final c()Landroid/content/res/ColorStateList;
    .locals 7

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const v2, 0x1010038

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    iget v2, v0, Landroid/util/TypedValue;->resourceId:I

    invoke-static {v2, v1}, LeM;->I(ILandroid/content/Context;)Landroid/content/res/ColorStateList;

    move-result-object v1

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v2

    const v4, 0x7f04014c

    invoke-virtual {v2, v4, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v2

    if-nez v2, :cond_1

    :goto_0
    const/4 v0, 0x0

    return-object v0

    :cond_1
    iget v0, v0, Landroid/util/TypedValue;->data:I

    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v2

    new-instance v3, Landroid/content/res/ColorStateList;

    sget-object v4, Lh71;->W:[I

    sget-object v5, Landroid/view/ViewGroup;->EMPTY_STATE_SET:[I

    sget-object v6, Lh71;->a0:[I

    filled-new-array {v6, v4, v5}, [[I

    move-result-object v4

    invoke-virtual {v1, v6, v2}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v1

    filled-new-array {v1, v0, v2}, [I

    move-result-object v0

    invoke-direct {v3, v4, v0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    return-object v3
.end method

.method public final d()LRW0;
    .locals 2

    iget-object v0, p0, Lh71;->I:LDS1;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lh71;->K:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_0

    new-instance v0, LRW0;

    iget-object v1, p0, Lh71;->I:LDS1;

    invoke-direct {v0, v1}, LRW0;-><init>(LDS1;)V

    iget-object v1, p0, Lh71;->K:Landroid/content/res/ColorStateList;

    invoke-virtual {v0, v1}, LRW0;->q(Landroid/content/res/ColorStateList;)V

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final e(ILvZ0;ZZ)Ld71;
    .locals 2

    iget-object v0, p0, Lh71;->L:Lj71;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lj71;->b:Z

    invoke-virtual {p2, v1}, LvZ0;->setCheckable(Z)Landroid/view/MenuItem;

    iget-object v0, p0, Lh71;->L:Lj71;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lj71;->b:Z

    invoke-direct {p0}, Lh71;->getNewItem()Ld71;

    move-result-object v0

    invoke-virtual {v0, p3}, Ld71;->setShifting(Z)V

    iget p3, p0, Lh71;->P:I

    invoke-virtual {v0, p3}, Ld71;->setLabelMaxLines(I)V

    iget-object p3, p0, Lh71;->j:Landroid/content/res/ColorStateList;

    invoke-virtual {v0, p3}, Ld71;->setIconTintList(Landroid/content/res/ColorStateList;)V

    iget p3, p0, Lh71;->k:I

    invoke-virtual {v0, p3}, Ld71;->setIconSize(I)V

    iget-object p3, p0, Lh71;->m:Landroid/content/res/ColorStateList;

    invoke-virtual {v0, p3}, Ld71;->setTextColor(Landroid/content/res/ColorStateList;)V

    iget p3, p0, Lh71;->n:I

    invoke-virtual {v0, p3}, Ld71;->setTextAppearanceInactive(I)V

    iget p3, p0, Lh71;->o:I

    invoke-virtual {v0, p3}, Ld71;->setTextAppearanceActive(I)V

    iget p3, p0, Lh71;->p:I

    invoke-virtual {v0, p3}, Ld71;->setHorizontalTextAppearanceInactive(I)V

    iget p3, p0, Lh71;->q:I

    invoke-virtual {v0, p3}, Ld71;->setHorizontalTextAppearanceActive(I)V

    iget-boolean p3, p0, Lh71;->r:Z

    invoke-virtual {v0, p3}, Ld71;->setTextAppearanceActiveBoldEnabled(Z)V

    iget-object p3, p0, Lh71;->l:Landroid/content/res/ColorStateList;

    invoke-virtual {v0, p3}, Ld71;->setTextColor(Landroid/content/res/ColorStateList;)V

    iget p3, p0, Lh71;->w:I

    const/4 v1, -0x1

    if-eq p3, v1, :cond_0

    invoke-virtual {v0, p3}, Ld71;->setItemPaddingTop(I)V

    :cond_0
    iget p3, p0, Lh71;->x:I

    if-eq p3, v1, :cond_1

    invoke-virtual {v0, p3}, Ld71;->setItemPaddingBottom(I)V

    :cond_1
    iget-boolean p3, p0, Lh71;->N:Z

    invoke-virtual {v0, p3}, Ld71;->setMeasureBottomPaddingFromLabelBaseline(Z)V

    iget-boolean p3, p0, Lh71;->O:Z

    invoke-virtual {v0, p3}, Ld71;->setLabelFontScalingEnabled(Z)V

    iget p3, p0, Lh71;->y:I

    if-eq p3, v1, :cond_2

    invoke-virtual {v0, p3}, Ld71;->setActiveIndicatorLabelPadding(I)V

    :cond_2
    iget p3, p0, Lh71;->z:I

    if-eq p3, v1, :cond_3

    invoke-virtual {v0, p3}, Ld71;->setIconLabelHorizontalSpacing(I)V

    :cond_3
    iget p3, p0, Lh71;->B:I

    invoke-virtual {v0, p3}, Ld71;->setActiveIndicatorWidth(I)V

    iget p3, p0, Lh71;->C:I

    invoke-virtual {v0, p3}, Ld71;->setActiveIndicatorHeight(I)V

    iget p3, p0, Lh71;->D:I

    invoke-virtual {v0, p3}, Ld71;->setActiveIndicatorExpandedWidth(I)V

    iget p3, p0, Lh71;->E:I

    invoke-virtual {v0, p3}, Ld71;->setActiveIndicatorExpandedHeight(I)V

    iget p3, p0, Lh71;->F:I

    invoke-virtual {v0, p3}, Ld71;->setActiveIndicatorMarginHorizontal(I)V

    iget p3, p0, Lh71;->H:I

    invoke-virtual {v0, p3}, Ld71;->setItemGravity(I)V

    iget-object p3, p0, Lh71;->V:Landroid/graphics/Rect;

    invoke-virtual {v0, p3}, Ld71;->setActiveIndicatorExpandedPadding(Landroid/graphics/Rect;)V

    iget p3, p0, Lh71;->G:I

    invoke-virtual {v0, p3}, Ld71;->setActiveIndicatorExpandedMarginHorizontal(I)V

    invoke-virtual {p0}, Lh71;->d()LRW0;

    move-result-object p3

    invoke-virtual {v0, p3}, Ld71;->setActiveIndicatorDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-boolean p3, p0, Lh71;->J:Z

    invoke-virtual {v0, p3}, Ld71;->setActiveIndicatorResizeable(Z)V

    iget-boolean p3, p0, Lh71;->A:Z

    invoke-virtual {v0, p3}, Ld71;->setActiveIndicatorEnabled(Z)V

    iget-object p3, p0, Lh71;->s:Landroid/graphics/drawable/Drawable;

    if-eqz p3, :cond_4

    invoke-virtual {v0, p3}, Ld71;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    :cond_4
    iget p3, p0, Lh71;->u:I

    invoke-virtual {v0, p3}, Ld71;->setItemBackground(I)V

    :goto_0
    iget-object p3, p0, Lh71;->t:Landroid/content/res/ColorStateList;

    invoke-virtual {v0, p3}, Ld71;->setItemRippleColor(Landroid/content/res/ColorStateList;)V

    iget p3, p0, Lh71;->e:I

    invoke-virtual {v0, p3}, Ld71;->setLabelVisibilityMode(I)V

    iget p3, p0, Lh71;->f:I

    invoke-virtual {v0, p3}, Ld71;->setItemIconGravity(I)V

    invoke-virtual {v0, p4}, Ld71;->setOnlyShowWhenExpanded(Z)V

    iget-boolean p3, p0, Lh71;->R:Z

    invoke-virtual {v0, p3}, Ld71;->setExpanded(Z)V

    invoke-virtual {v0, p2}, Ld71;->b(LvZ0;)V

    invoke-virtual {v0, p1}, Ld71;->setItemPosition(I)V

    iget p2, p2, LvZ0;->a:I

    iget-object p3, p0, Lh71;->d:Landroid/util/SparseArray;

    invoke-virtual {p3, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroid/view/View$OnTouchListener;

    invoke-virtual {v0, p3}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    iget-object p3, p0, Lh71;->b:Lu3;

    invoke-virtual {v0, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget p3, p0, Lh71;->h:I

    if-eqz p3, :cond_5

    if-ne p2, p3, :cond_5

    iput p1, p0, Lh71;->i:I

    :cond_5
    invoke-direct {p0, v0}, Lh71;->setBadgeIfNeeded(Ld71;)V

    return-object v0
.end method

.method public getActiveIndicatorLabelPadding()I
    .locals 1

    iget v0, p0, Lh71;->y:I

    return v0
.end method

.method public getBadgeDrawables()Landroid/util/SparseArray;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/SparseArray<",
            "LOl;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lh71;->v:Landroid/util/SparseArray;

    return-object v0
.end method

.method public getCurrentVisibleContentItemCount()I
    .locals 1

    iget-boolean v0, p0, Lh71;->R:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lh71;->M:Lf71;

    iget v0, v0, Lf71;->d:I

    return v0

    :cond_0
    invoke-direct {p0}, Lh71;->getCollapsedVisibleItemCount()I

    move-result v0

    return v0
.end method

.method public getHorizontalItemTextAppearanceActive()I
    .locals 1

    iget v0, p0, Lh71;->q:I

    return v0
.end method

.method public getHorizontalItemTextAppearanceInactive()I
    .locals 1

    iget v0, p0, Lh71;->p:I

    return v0
.end method

.method public getIconLabelHorizontalSpacing()I
    .locals 1

    iget v0, p0, Lh71;->z:I

    return v0
.end method

.method public getIconTintList()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lh71;->j:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public getItemActiveIndicatorColor()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lh71;->K:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public getItemActiveIndicatorEnabled()Z
    .locals 1

    iget-boolean v0, p0, Lh71;->A:Z

    return v0
.end method

.method public getItemActiveIndicatorExpandedHeight()I
    .locals 1

    iget v0, p0, Lh71;->E:I

    return v0
.end method

.method public getItemActiveIndicatorExpandedMarginHorizontal()I
    .locals 1

    iget v0, p0, Lh71;->G:I

    return v0
.end method

.method public getItemActiveIndicatorExpandedWidth()I
    .locals 1

    iget v0, p0, Lh71;->D:I

    return v0
.end method

.method public getItemActiveIndicatorHeight()I
    .locals 1

    iget v0, p0, Lh71;->C:I

    return v0
.end method

.method public getItemActiveIndicatorMarginHorizontal()I
    .locals 1

    iget v0, p0, Lh71;->F:I

    return v0
.end method

.method public getItemActiveIndicatorShapeAppearance()LDS1;
    .locals 1

    iget-object v0, p0, Lh71;->I:LDS1;

    return-object v0
.end method

.method public getItemActiveIndicatorWidth()I
    .locals 1

    iget v0, p0, Lh71;->B:I

    return v0
.end method

.method public getItemBackground()Landroid/graphics/drawable/Drawable;
    .locals 5

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    if-lez v1, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lh71;->s:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public getItemBackgroundRes()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget v0, p0, Lh71;->u:I

    return v0
.end method

.method public getItemGravity()I
    .locals 1

    iget v0, p0, Lh71;->H:I

    return v0
.end method

.method public getItemIconGravity()I
    .locals 1

    iget v0, p0, Lh71;->f:I

    return v0
.end method

.method public getItemIconSize()I
    .locals 1

    iget v0, p0, Lh71;->k:I

    return v0
.end method

.method public getItemPaddingBottom()I
    .locals 1

    iget v0, p0, Lh71;->x:I

    return v0
.end method

.method public getItemPaddingTop()I
    .locals 1

    iget v0, p0, Lh71;->w:I

    return v0
.end method

.method public getItemRippleColor()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lh71;->t:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public getItemTextAppearanceActive()I
    .locals 1

    iget v0, p0, Lh71;->o:I

    return v0
.end method

.method public getItemTextAppearanceInactive()I
    .locals 1

    iget v0, p0, Lh71;->n:I

    return v0
.end method

.method public getItemTextColor()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lh71;->l:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public getLabelMaxLines()I
    .locals 1

    iget v0, p0, Lh71;->P:I

    return v0
.end method

.method public getLabelVisibilityMode()I
    .locals 1

    iget v0, p0, Lh71;->e:I

    return v0
.end method

.method public getMenu()Lf71;
    .locals 1

    iget-object v0, p0, Lh71;->M:Lf71;

    return-object v0
.end method

.method public getScaleLabelTextWithFont()Z
    .locals 1

    iget-boolean v0, p0, Lh71;->O:Z

    return v0
.end method

.method public getSelectedItemId()I
    .locals 1

    iget v0, p0, Lh71;->h:I

    return v0
.end method

.method public getSelectedItemPosition()I
    .locals 1

    iget v0, p0, Lh71;->i:I

    return v0
.end method

.method public getWindowAnimations()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 2

    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    const/4 v0, 0x1

    invoke-virtual {p0}, Lh71;->getCurrentVisibleContentItemCount()I

    move-result v1

    invoke-static {v0, v1, v0}, Lsr2;->Q(III)Lsr2;

    move-result-object v0

    iget-object v0, v0, Lsr2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    return-void
.end method

.method public setActiveIndicatorLabelPadding(I)V
    .locals 5

    iput p1, p0, Lh71;->y:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setActiveIndicatorLabelPadding(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setCheckedItem(Landroid/view/MenuItem;)V
    .locals 2

    iget-object v0, p0, Lh71;->S:Landroid/view/MenuItem;

    if-eq v0, p1, :cond_2

    invoke-interface {p1}, Landroid/view/MenuItem;->isCheckable()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lh71;->S:Landroid/view/MenuItem;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Landroid/view/MenuItem;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lh71;->S:Landroid/view/MenuItem;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    :cond_1
    const/4 v0, 0x1

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    iput-object p1, p0, Lh71;->S:Landroid/view/MenuItem;

    :cond_2
    :goto_0
    return-void
.end method

.method public setCollapsedMaxItemCount(I)V
    .locals 0

    iput p1, p0, Lh71;->T:I

    return-void
.end method

.method public setExpanded(Z)V
    .locals 4

    iput-boolean p1, p0, Lh71;->R:Z

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-interface {v3, p1}, Lg71;->setExpanded(Z)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public setHorizontalItemTextAppearanceActive(I)V
    .locals 5

    iput p1, p0, Lh71;->q:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setHorizontalTextAppearanceActive(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setHorizontalItemTextAppearanceInactive(I)V
    .locals 5

    iput p1, p0, Lh71;->p:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setHorizontalTextAppearanceInactive(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setIconLabelHorizontalSpacing(I)V
    .locals 5

    iput p1, p0, Lh71;->z:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setIconLabelHorizontalSpacing(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setIconTintList(Landroid/content/res/ColorStateList;)V
    .locals 5

    iput-object p1, p0, Lh71;->j:Landroid/content/res/ColorStateList;

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setIconTintList(Landroid/content/res/ColorStateList;)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V
    .locals 4

    iput-object p1, p0, Lh71;->K:Landroid/content/res/ColorStateList;

    iget-object p1, p0, Lh71;->g:[Lg71;

    if-eqz p1, :cond_1

    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    aget-object v2, p1, v1

    instance-of v3, v2, Ld71;

    if-eqz v3, :cond_0

    check-cast v2, Ld71;

    invoke-virtual {p0}, Lh71;->d()LRW0;

    move-result-object v3

    invoke-virtual {v2, v3}, Ld71;->setActiveIndicatorDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemActiveIndicatorEnabled(Z)V
    .locals 5

    iput-boolean p1, p0, Lh71;->A:Z

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setActiveIndicatorEnabled(Z)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemActiveIndicatorExpandedHeight(I)V
    .locals 5

    iput p1, p0, Lh71;->E:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setActiveIndicatorExpandedHeight(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemActiveIndicatorExpandedMarginHorizontal(I)V
    .locals 5

    iput p1, p0, Lh71;->G:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setActiveIndicatorExpandedMarginHorizontal(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemActiveIndicatorExpandedWidth(I)V
    .locals 5

    iput p1, p0, Lh71;->D:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setActiveIndicatorExpandedWidth(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemActiveIndicatorHeight(I)V
    .locals 5

    iput p1, p0, Lh71;->C:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setActiveIndicatorHeight(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemActiveIndicatorMarginHorizontal(I)V
    .locals 5

    iput p1, p0, Lh71;->F:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setActiveIndicatorMarginHorizontal(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemActiveIndicatorResizeable(Z)V
    .locals 5

    iput-boolean p1, p0, Lh71;->J:Z

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setActiveIndicatorResizeable(Z)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemActiveIndicatorShapeAppearance(LDS1;)V
    .locals 4

    iput-object p1, p0, Lh71;->I:LDS1;

    iget-object p1, p0, Lh71;->g:[Lg71;

    if-eqz p1, :cond_1

    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    aget-object v2, p1, v1

    instance-of v3, v2, Ld71;

    if-eqz v3, :cond_0

    check-cast v2, Ld71;

    invoke-virtual {p0}, Lh71;->d()LRW0;

    move-result-object v3

    invoke-virtual {v2, v3}, Ld71;->setActiveIndicatorDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemActiveIndicatorWidth(I)V
    .locals 5

    iput p1, p0, Lh71;->B:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setActiveIndicatorWidth(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 5

    iput-object p1, p0, Lh71;->s:Landroid/graphics/drawable/Drawable;

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemBackgroundRes(I)V
    .locals 5

    iput p1, p0, Lh71;->u:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setItemBackground(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemGravity(I)V
    .locals 5

    iput p1, p0, Lh71;->H:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setItemGravity(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemIconGravity(I)V
    .locals 5

    iput p1, p0, Lh71;->f:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setItemIconGravity(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemIconSize(I)V
    .locals 5

    iput p1, p0, Lh71;->k:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setIconSize(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemPaddingBottom(I)V
    .locals 4

    iput p1, p0, Lh71;->x:I

    iget-object p1, p0, Lh71;->g:[Lg71;

    if-eqz p1, :cond_1

    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    aget-object v2, p1, v1

    instance-of v3, v2, Ld71;

    if-eqz v3, :cond_0

    check-cast v2, Ld71;

    iget v3, p0, Lh71;->x:I

    invoke-virtual {v2, v3}, Ld71;->setItemPaddingBottom(I)V

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemPaddingTop(I)V
    .locals 5

    iput p1, p0, Lh71;->w:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setItemPaddingTop(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemRippleColor(Landroid/content/res/ColorStateList;)V
    .locals 5

    iput-object p1, p0, Lh71;->t:Landroid/content/res/ColorStateList;

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setItemRippleColor(Landroid/content/res/ColorStateList;)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemTextAppearanceActive(I)V
    .locals 5

    iput p1, p0, Lh71;->o:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setTextAppearanceActive(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemTextAppearanceActiveBoldEnabled(Z)V
    .locals 5

    iput-boolean p1, p0, Lh71;->r:Z

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setTextAppearanceActiveBoldEnabled(Z)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemTextAppearanceInactive(I)V
    .locals 5

    iput p1, p0, Lh71;->n:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setTextAppearanceInactive(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setItemTextColor(Landroid/content/res/ColorStateList;)V
    .locals 5

    iput-object p1, p0, Lh71;->l:Landroid/content/res/ColorStateList;

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setLabelFontScalingEnabled(Z)V
    .locals 5

    iput-boolean p1, p0, Lh71;->O:Z

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setLabelFontScalingEnabled(Z)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setLabelMaxLines(I)V
    .locals 5

    iput p1, p0, Lh71;->P:I

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setLabelMaxLines(I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setLabelVisibilityMode(I)V
    .locals 0

    iput p1, p0, Lh71;->e:I

    return-void
.end method

.method public setMeasurePaddingFromLabelBaseline(Z)V
    .locals 5

    iput-boolean p1, p0, Lh71;->N:Z

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    instance-of v4, v3, Ld71;

    if-eqz v4, :cond_0

    check-cast v3, Ld71;

    invoke-virtual {v3, p1}, Ld71;->setMeasureBottomPaddingFromLabelBaseline(Z)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public setPresenter(Lj71;)V
    .locals 0

    iput-object p1, p0, Lh71;->L:Lj71;

    return-void
.end method

.method public setSubmenuDividersEnabled(Z)V
    .locals 5

    iget-boolean v0, p0, Lh71;->U:Z

    if-ne v0, p1, :cond_0

    goto :goto_1

    :cond_0
    iput-boolean p1, p0, Lh71;->U:Z

    iget-object v0, p0, Lh71;->g:[Lg71;

    if-eqz v0, :cond_2

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    aget-object v3, v0, v2

    instance-of v4, v3, La71;

    if-eqz v4, :cond_1

    check-cast v3, La71;

    invoke-virtual {v3, p1}, La71;->setDividersEnabled(Z)V

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    return-void
.end method
