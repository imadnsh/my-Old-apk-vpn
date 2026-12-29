.class public final LGo2;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# instance fields
.field public final a:Landroid/graphics/Rect;

.field public final b:Landroid/graphics/Rect;

.field public final c:Lyo2;

.field public d:I

.field public e:Z

.field public final f:Lxo2;

.field public final g:LAo2;

.field public h:I

.field public i:Landroid/os/Parcelable;

.field public final j:LEo2;

.field public final k:LDo2;

.field public final l:LuN1;

.field public final m:Lyo2;

.field public final n:LO5;

.field public final o:Lxk1;

.field public p:Landroidx/recyclerview/widget/k;

.field public q:Z

.field public r:Z

.field public s:I

.field public final t:LRQ1;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 12

    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, LGo2;->a:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, LGo2;->b:Landroid/graphics/Rect;

    new-instance v0, Lyo2;

    invoke-direct {v0}, Lyo2;-><init>()V

    iput-object v0, p0, LGo2;->c:Lyo2;

    const/4 v1, 0x0

    iput-boolean v1, p0, LGo2;->e:Z

    new-instance v2, Lxo2;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Lxo2;-><init>(Ljava/lang/Object;I)V

    iput-object v2, p0, LGo2;->f:Lxo2;

    const/4 v2, -0x1

    iput v2, p0, LGo2;->h:I

    const/4 v3, 0x0

    iput-object v3, p0, LGo2;->p:Landroidx/recyclerview/widget/k;

    iput-boolean v1, p0, LGo2;->q:Z

    const/4 v3, 0x1

    iput-boolean v3, p0, LGo2;->r:Z

    iput v2, p0, LGo2;->s:I

    new-instance v4, LRQ1;

    invoke-direct {v4, p0}, LRQ1;-><init>(LGo2;)V

    iput-object v4, p0, LGo2;->t:LRQ1;

    new-instance v4, LEo2;

    invoke-direct {v4, p0, p1}, LEo2;-><init>(LGo2;Landroid/content/Context;)V

    iput-object v4, p0, LGo2;->j:LEo2;

    invoke-static {}, Landroid/view/View;->generateViewId()I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/view/View;->setId(I)V

    iget-object v4, p0, LGo2;->j:LEo2;

    const/high16 v5, 0x20000

    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    new-instance v4, LAo2;

    invoke-direct {v4, p0}, LAo2;-><init>(LGo2;)V

    iput-object v4, p0, LGo2;->g:LAo2;

    iget-object v5, p0, LGo2;->j:LEo2;

    invoke-virtual {v5, v4}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/l;)V

    iget-object v4, p0, LGo2;->j:LEo2;

    invoke-virtual {v4, v3}, Landroidx/recyclerview/widget/RecyclerView;->setScrollingTouchSlop(I)V

    const/4 v8, 0x0

    sget-object v7, LPv1;->a:[I

    invoke-virtual {p1, v8, v7}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v9

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v5, p0

    move-object v6, p1

    invoke-static/range {v5 .. v11}, Lxn2;->p(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    :try_start_0
    invoke-virtual {v9, v1, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    invoke-virtual {p0, p1}, LGo2;->setOrientation(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v9}, Landroid/content/res/TypedArray;->recycle()V

    iget-object p1, v5, LGo2;->j:LEo2;

    new-instance v4, Landroid/view/ViewGroup$LayoutParams;

    invoke-direct {v4, v2, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p1, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, v5, LGo2;->j:LEo2;

    new-instance v2, Lzo2;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->addOnChildAttachStateChangeListener(LBE1;)V

    new-instance p1, LuN1;

    invoke-direct {p1, p0}, LuN1;-><init>(LGo2;)V

    iput-object p1, v5, LGo2;->l:LuN1;

    new-instance v2, LO5;

    const/16 v4, 0x10

    invoke-direct {v2, p1, v4}, LO5;-><init>(Ljava/lang/Object;I)V

    iput-object v2, v5, LGo2;->n:LO5;

    new-instance p1, LDo2;

    invoke-direct {p1, p0}, LDo2;-><init>(LGo2;)V

    iput-object p1, v5, LGo2;->k:LDo2;

    iget-object v2, v5, LGo2;->j:LEo2;

    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/u;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    iget-object p1, v5, LGo2;->j:LEo2;

    iget-object v2, v5, LGo2;->l:LuN1;

    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;)V

    new-instance p1, Lyo2;

    invoke-direct {p1}, Lyo2;-><init>()V

    iput-object p1, v5, LGo2;->m:Lyo2;

    iget-object v2, v5, LGo2;->l:LuN1;

    iput-object p1, v2, LuN1;->a:Lyo2;

    new-instance v2, Lyo2;

    const/4 v4, 0x0

    invoke-direct {v2, v4, p0}, Lyo2;-><init>(ILGo2;)V

    new-instance v4, Lyo2;

    const/4 v6, 0x1

    invoke-direct {v4, v6, p0}, Lyo2;-><init>(ILGo2;)V

    iget-object p1, p1, Lyo2;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, v5, LGo2;->m:Lyo2;

    iget-object p1, p1, Lyo2;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, v5, LGo2;->t:LRQ1;

    iget-object v2, v5, LGo2;->j:LEo2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v4, 0x2

    invoke-virtual {v2, v4}, Landroid/view/View;->setImportantForAccessibility(I)V

    new-instance v2, Lxo2;

    const/4 v4, 0x1

    invoke-direct {v2, p1, v4}, Lxo2;-><init>(Ljava/lang/Object;I)V

    iput-object v2, p1, LRQ1;->c:Ljava/lang/Object;

    iget-object p1, p1, LRQ1;->d:Ljava/lang/Object;

    check-cast p1, LGo2;

    invoke-virtual {p1}, Landroid/view/View;->getImportantForAccessibility()I

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {p1, v3}, Landroid/view/View;->setImportantForAccessibility(I)V

    :cond_0
    iget-object p1, v5, LGo2;->m:Lyo2;

    iget-object p1, p1, Lyo2;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p1, Lxk1;

    iget-object v0, v5, LGo2;->g:LAo2;

    invoke-direct {p1, v0}, Lxk1;-><init>(LAo2;)V

    iput-object p1, v5, LGo2;->o:Lxk1;

    iget-object v0, v5, LGo2;->m:Lyo2;

    iget-object v0, v0, Lyo2;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, v5, LGo2;->j:LEo2;

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    invoke-virtual {p0, p1, v1, v0}, Landroid/view/ViewGroup;->attachViewToParent(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-virtual {v9}, Landroid/content/res/TypedArray;->recycle()V

    throw p1
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget v0, p0, LGo2;->h:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v0

    if-nez v0, :cond_1

    :goto_0
    return-void

    :cond_1
    iget-object v2, p0, LGo2;->i:Landroid/os/Parcelable;

    if-eqz v2, :cond_2

    const/4 v2, 0x0

    iput-object v2, p0, LGo2;->i:Landroid/os/Parcelable;

    :cond_2
    iget v2, p0, LGo2;->h:I

    invoke-virtual {v0}, Landroidx/recyclerview/widget/j;->getItemCount()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    const/4 v2, 0x0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, p0, LGo2;->d:I

    iput v1, p0, LGo2;->h:I

    iget-object v1, p0, LGo2;->j:LEo2;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    iget-object v0, p0, LGo2;->t:LRQ1;

    invoke-virtual {v0}, LRQ1;->s()V

    return-void
.end method

.method public final b(IZ)V
    .locals 1

    iget-object v0, p0, LGo2;->n:LO5;

    iget-object v0, v0, LO5;->b:Ljava/lang/Object;

    invoke-virtual {p0, p1, p2}, LGo2;->c(IZ)V

    return-void
.end method

.method public final c(IZ)V
    .locals 9

    invoke-virtual {p0}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iget p2, p0, LGo2;->h:I

    const/4 v0, -0x1

    if-eq p2, v0, :cond_3

    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, LGo2;->h:I

    return-void

    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/j;->getItemCount()I

    move-result v2

    if-gtz v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/j;->getItemCount()I

    move-result v0

    const/4 v2, 0x1

    sub-int/2addr v0, v2

    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1

    iget v0, p0, LGo2;->d:I

    if-ne p1, v0, :cond_2

    iget-object v3, p0, LGo2;->l:LuN1;

    iget v3, v3, LuN1;->f:I

    if-nez v3, :cond_2

    return-void

    :cond_2
    if-ne p1, v0, :cond_4

    if-eqz p2, :cond_4

    :cond_3
    :goto_0
    return-void

    :cond_4
    int-to-double v3, v0

    iput p1, p0, LGo2;->d:I

    iget-object v0, p0, LGo2;->t:LRQ1;

    invoke-virtual {v0}, LRQ1;->s()V

    iget-object v0, p0, LGo2;->l:LuN1;

    iget v5, v0, LuN1;->f:I

    if-nez v5, :cond_5

    goto :goto_1

    :cond_5
    invoke-virtual {v0}, LuN1;->c()V

    iget-object v0, v0, LuN1;->g:LtN1;

    iget v3, v0, LtN1;->b:I

    int-to-double v3, v3

    iget v0, v0, LtN1;->a:F

    float-to-double v5, v0

    add-double/2addr v3, v5

    :goto_1
    iget-object v0, p0, LGo2;->l:LuN1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x2

    if-eqz p2, :cond_6

    move v6, v5

    goto :goto_2

    :cond_6
    const/4 v6, 0x3

    :goto_2
    iput v6, v0, LuN1;->e:I

    iget v6, v0, LuN1;->i:I

    if-eq v6, p1, :cond_7

    move v1, v2

    :cond_7
    iput p1, v0, LuN1;->i:I

    invoke-virtual {v0, v5}, LuN1;->a(I)V

    if-eqz v1, :cond_8

    iget-object v0, v0, LuN1;->a:Lyo2;

    if-eqz v0, :cond_8

    invoke-virtual {v0, p1}, Lyo2;->onPageSelected(I)V

    :cond_8
    if-nez p2, :cond_9

    iget-object p2, p0, LGo2;->j:LEo2;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    return-void

    :cond_9
    int-to-double v0, p1

    sub-double v5, v0, v3

    invoke-static {v5, v6}, Ljava/lang/Math;->abs(D)D

    move-result-wide v5

    const-wide/high16 v7, 0x4008000000000000L    # 3.0

    cmpl-double p2, v5, v7

    if-lez p2, :cond_b

    cmpl-double p2, v0, v3

    if-lez p2, :cond_a

    add-int/lit8 p2, p1, -0x3

    goto :goto_3

    :cond_a
    add-int/lit8 p2, p1, 0x3

    :goto_3
    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    new-instance p2, Lzt;

    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-direct {p2, p1, v0}, Lzt;-><init>(ILEo2;)V

    invoke-virtual {v0, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void

    :cond_b
    iget-object p2, p0, LGo2;->j:LEo2;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    return-void
.end method

.method public final canScrollHorizontally(I)Z
    .locals 1

    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {v0, p1}, Landroid/view/View;->canScrollHorizontally(I)Z

    move-result p1

    return p1
.end method

.method public final canScrollVertically(I)Z
    .locals 1

    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {v0, p1}, Landroid/view/View;->canScrollVertically(I)Z

    move-result p1

    return p1
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, LGo2;->k:LDo2;

    if-eqz v0, :cond_2

    iget-object v1, p0, LGo2;->g:LAo2;

    invoke-virtual {v0, v1}, LDo2;->c(Landroidx/recyclerview/widget/l;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, LGo2;->g:LAo2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Landroidx/recyclerview/widget/l;->H(Landroid/view/View;)I

    move-result v0

    iget v1, p0, LGo2;->d:I

    if-eq v0, v1, :cond_1

    invoke-virtual {p0}, LGo2;->getScrollState()I

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, LGo2;->m:Lyo2;

    invoke-virtual {v1, v0}, Lyo2;->onPageSelected(I)V

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, LGo2;->e:Z

    return-void

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Design assumption violated."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final dispatchRestoreInstanceState(Landroid/util/SparseArray;)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Parcelable;

    instance-of v1, v0, LFo2;

    if-eqz v1, :cond_0

    check-cast v0, LFo2;

    iget v0, v0, LFo2;->a:I

    iget-object v1, p0, LGo2;->j:LEo2;

    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Parcelable;

    invoke-virtual {p1, v1, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->remove(I)V

    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchRestoreInstanceState(Landroid/util/SparseArray;)V

    invoke-virtual {p0}, LGo2;->a()V

    return-void
.end method

.method public getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1

    iget-object v0, p0, LGo2;->t:LRQ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LGo2;->t:LRQ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "androidx.viewpager.widget.ViewPager"

    return-object v0
.end method

.method public getAdapter()Landroidx/recyclerview/widget/j;
    .locals 1

    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v0

    return-object v0
.end method

.method public getCurrentItem()I
    .locals 1

    iget v0, p0, LGo2;->d:I

    return v0
.end method

.method public getItemDecorationCount()I
    .locals 1

    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getItemDecorationCount()I

    move-result v0

    return v0
.end method

.method public getOffscreenPageLimit()I
    .locals 1

    iget v0, p0, LGo2;->s:I

    return v0
.end method

.method public getOrientation()I
    .locals 2

    iget-object v0, p0, LGo2;->g:LAo2;

    iget v0, v0, Landroidx/recyclerview/widget/LinearLayoutManager;->p:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public getPageSize()I
    .locals 3

    invoke-virtual {p0}, LGo2;->getOrientation()I

    move-result v0

    iget-object v1, p0, LGo2;->j:LEo2;

    if-nez v0, :cond_0

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    move-result v1

    :goto_0
    sub-int/2addr v0, v1

    return v0

    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v0

    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-virtual {v1}, Landroid/view/View;->getPaddingBottom()I

    move-result v1

    goto :goto_0
.end method

.method public getScrollState()I
    .locals 1

    iget-object v0, p0, LGo2;->l:LuN1;

    iget v0, v0, LuN1;->f:I

    return v0
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 5

    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    iget-object v0, p0, LGo2;->t:LRQ1;

    iget-object v0, v0, LRQ1;->d:Ljava/lang/Object;

    check-cast v0, LGo2;

    invoke-virtual {v0}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v0}, LGo2;->getOrientation()I

    move-result v1

    if-ne v1, v2, :cond_0

    invoke-virtual {v0}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/recyclerview/widget/j;->getItemCount()I

    move-result v1

    move v4, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/recyclerview/widget/j;->getItemCount()I

    move-result v1

    move v4, v1

    move v1, v2

    goto :goto_0

    :cond_1
    move v1, v3

    move v4, v1

    :goto_0
    invoke-static {v1, v4, v3}, Lsr2;->Q(III)Lsr2;

    move-result-object v1

    iget-object v1, v1, Lsr2;->b:Ljava/lang/Object;

    check-cast v1, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    invoke-virtual {v0}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Landroidx/recyclerview/widget/j;->getItemCount()I

    move-result v1

    if-eqz v1, :cond_6

    iget-boolean v3, v0, LGo2;->r:Z

    if-nez v3, :cond_3

    goto :goto_1

    :cond_3
    iget v3, v0, LGo2;->d:I

    if-lez v3, :cond_4

    const/16 v3, 0x2000

    invoke-virtual {p1, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    :cond_4
    iget v0, v0, LGo2;->d:I

    sub-int/2addr v1, v2

    if-ge v0, v1, :cond_5

    const/16 v0, 0x1000

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    :cond_5
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScrollable(Z)V

    :cond_6
    :goto_1
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 3

    iget-object p1, p0, LGo2;->j:LEo2;

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result p1

    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v1

    iget-object v2, p0, LGo2;->a:Landroid/graphics/Rect;

    iput v1, v2, Landroid/graphics/Rect;->left:I

    sub-int/2addr p4, p2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result p2

    sub-int/2addr p4, p2

    iput p4, v2, Landroid/graphics/Rect;->right:I

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result p2

    iput p2, v2, Landroid/graphics/Rect;->top:I

    sub-int/2addr p5, p3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result p2

    sub-int/2addr p5, p2

    iput p5, v2, Landroid/graphics/Rect;->bottom:I

    const p2, 0x800033

    iget-object p3, p0, LGo2;->b:Landroid/graphics/Rect;

    invoke-static {p2, p1, v0, v2, p3}, Landroid/view/Gravity;->apply(IIILandroid/graphics/Rect;Landroid/graphics/Rect;)V

    iget p1, p3, Landroid/graphics/Rect;->left:I

    iget p2, p3, Landroid/graphics/Rect;->top:I

    iget p4, p3, Landroid/graphics/Rect;->right:I

    iget p3, p3, Landroid/graphics/Rect;->bottom:I

    iget-object p5, p0, LGo2;->j:LEo2;

    invoke-virtual {p5, p1, p2, p4, p3}, Landroid/view/View;->layout(IIII)V

    iget-boolean p1, p0, LGo2;->e:Z

    if-eqz p1, :cond_0

    invoke-virtual {p0}, LGo2;->d()V

    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 5

    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {p0, v0, p1, p2}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v0

    iget-object v1, p0, LGo2;->j:LEo2;

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v1

    iget-object v2, p0, LGo2;->j:LEo2;

    invoke-virtual {v2}, Landroid/view/View;->getMeasuredState()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v4

    add-int/2addr v4, v3

    add-int/2addr v4, v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v3

    add-int/2addr v3, v0

    add-int/2addr v3, v1

    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    move-result v0

    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    move-result v1

    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static {v0, p1, v2}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result p1

    shl-int/lit8 v0, v2, 0x10

    invoke-static {v1, p2, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    instance-of v0, p1, LFo2;

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    return-void

    :cond_0
    check-cast p1, LFo2;

    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    move-result-object v0

    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    iget v0, p1, LFo2;->b:I

    iput v0, p0, LGo2;->h:I

    iget-object p1, p1, LFo2;->c:Landroid/os/Parcelable;

    iput-object p1, p0, LGo2;->i:Landroid/os/Parcelable;

    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 3

    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v0

    new-instance v1, LFo2;

    invoke-direct {v1, v0}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V

    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    iput v0, v1, LFo2;->a:I

    iget v0, p0, LGo2;->h:I

    const/4 v2, -0x1

    if-ne v0, v2, :cond_0

    iget v0, p0, LGo2;->d:I

    :cond_0
    iput v0, v1, LFo2;->b:I

    iget-object v0, p0, LGo2;->i:Landroid/os/Parcelable;

    if-eqz v0, :cond_1

    iput-object v0, v1, LFo2;->c:Landroid/os/Parcelable;

    return-object v1

    :cond_1
    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/j;

    return-object v1
.end method

.method public final onViewAdded(Landroid/view/View;)V
    .locals 2

    new-instance p1, Ljava/lang/IllegalStateException;

    const-class v0, LGo2;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v1, " does not support direct child views"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final performAccessibilityAction(ILandroid/os/Bundle;)Z
    .locals 3

    iget-object v0, p0, LGo2;->t:LRQ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v0, 0x1000

    const/16 v1, 0x2000

    if-eq p1, v1, :cond_1

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->performAccessibilityAction(ILandroid/os/Bundle;)Z

    move-result p1

    return p1

    :cond_1
    :goto_0
    iget-object p2, p0, LGo2;->t:LRQ1;

    iget-object v2, p2, LRQ1;->d:Ljava/lang/Object;

    check-cast v2, LGo2;

    if-eq p1, v1, :cond_3

    if-ne p1, v0, :cond_2

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_3
    :goto_1
    const/4 v0, 0x1

    if-ne p1, v1, :cond_4

    invoke-virtual {v2}, LGo2;->getCurrentItem()I

    move-result p1

    sub-int/2addr p1, v0

    goto :goto_2

    :cond_4
    invoke-virtual {v2}, LGo2;->getCurrentItem()I

    move-result p1

    add-int/2addr p1, v0

    :goto_2
    iget-object p2, p2, LRQ1;->d:Ljava/lang/Object;

    check-cast p2, LGo2;

    iget-boolean v1, p2, LGo2;->r:Z

    if-eqz v1, :cond_5

    invoke-virtual {p2, p1, v0}, LGo2;->c(IZ)V

    :cond_5
    return v0
.end method

.method public setAdapter(Landroidx/recyclerview/widget/j;)V
    .locals 2

    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v0

    iget-object v1, p0, LGo2;->t:LRQ1;

    if-eqz v0, :cond_0

    iget-object v1, v1, LRQ1;->c:Ljava/lang/Object;

    check-cast v1, Lxo2;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/j;->unregisterAdapterDataObserver(LtE1;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    iget-object v1, p0, LGo2;->f:Lxo2;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/j;->unregisterAdapterDataObserver(LtE1;)V

    :cond_1
    iget-object v0, p0, LGo2;->j:LEo2;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/j;)V

    const/4 v0, 0x0

    iput v0, p0, LGo2;->d:I

    invoke-virtual {p0}, LGo2;->a()V

    iget-object v0, p0, LGo2;->t:LRQ1;

    invoke-virtual {v0}, LRQ1;->s()V

    if-eqz p1, :cond_2

    iget-object v0, v0, LRQ1;->c:Ljava/lang/Object;

    check-cast v0, Lxo2;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/j;->registerAdapterDataObserver(LtE1;)V

    :cond_2
    if-eqz p1, :cond_3

    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/j;->registerAdapterDataObserver(LtE1;)V

    :cond_3
    return-void
.end method

.method public setCurrentItem(I)V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, LGo2;->b(IZ)V

    return-void
.end method

.method public setLayoutDirection(I)V
    .locals 0

    invoke-super {p0, p1}, Landroid/view/View;->setLayoutDirection(I)V

    iget-object p1, p0, LGo2;->t:LRQ1;

    invoke-virtual {p1}, LRQ1;->s()V

    return-void
.end method

.method public setOffscreenPageLimit(I)V
    .locals 1

    const/4 v0, 0x1

    if-ge p1, v0, :cond_1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iput p1, p0, LGo2;->s:I

    iget-object p1, p0, LGo2;->j:LEo2;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    return-void
.end method

.method public setOrientation(I)V
    .locals 1

    iget-object v0, p0, LGo2;->g:LAo2;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->d1(I)V

    iget-object p1, p0, LGo2;->t:LRQ1;

    invoke-virtual {p1}, LRQ1;->s()V

    return-void
.end method

.method public setPageTransformer(LCo2;)V
    .locals 4

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    iget-boolean v1, p0, LGo2;->q:Z

    if-nez v1, :cond_0

    iget-object v1, p0, LGo2;->j:LEo2;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/k;

    move-result-object v1

    iput-object v1, p0, LGo2;->p:Landroidx/recyclerview/widget/k;

    const/4 v1, 0x1

    iput-boolean v1, p0, LGo2;->q:Z

    :cond_0
    iget-object v1, p0, LGo2;->j:LEo2;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/k;)V

    goto :goto_0

    :cond_1
    iget-boolean v1, p0, LGo2;->q:Z

    if-eqz v1, :cond_2

    iget-object v1, p0, LGo2;->j:LEo2;

    iget-object v2, p0, LGo2;->p:Landroidx/recyclerview/widget/k;

    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/k;)V

    iput-object v0, p0, LGo2;->p:Landroidx/recyclerview/widget/k;

    const/4 v0, 0x0

    iput-boolean v0, p0, LGo2;->q:Z

    :cond_2
    :goto_0
    iget-object v0, p0, LGo2;->o:Lxk1;

    iget-object v1, v0, Lxk1;->c:Ljava/lang/Object;

    check-cast v1, LCo2;

    if-ne p1, v1, :cond_3

    goto :goto_1

    :cond_3
    iput-object p1, v0, Lxk1;->c:Ljava/lang/Object;

    if-nez p1, :cond_4

    :goto_1
    return-void

    :cond_4
    iget-object p1, p0, LGo2;->l:LuN1;

    invoke-virtual {p1}, LuN1;->c()V

    iget-object p1, p1, LuN1;->g:LtN1;

    iget v0, p1, LtN1;->b:I

    int-to-double v0, v0

    iget p1, p1, LtN1;->a:F

    float-to-double v2, p1

    add-double/2addr v0, v2

    double-to-int p1, v0

    int-to-double v2, p1

    sub-double/2addr v0, v2

    double-to-float v0, v0

    invoke-virtual {p0}, LGo2;->getPageSize()I

    move-result v1

    int-to-float v1, v1

    mul-float/2addr v1, v0

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    iget-object v2, p0, LGo2;->o:Lxk1;

    invoke-virtual {v2, p1, v0, v1}, Lxk1;->onPageScrolled(IFI)V

    return-void
.end method

.method public setUserInputEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, LGo2;->r:Z

    iget-object p1, p0, LGo2;->t:LRQ1;

    invoke-virtual {p1}, LRQ1;->s()V

    return-void
.end method
