.class public final LDz1;
.super Landroid/widget/HorizontalScrollView;
.source "SourceFile"

# interfaces
.implements Laz1;
.implements Landroid/view/ViewGroup$OnHierarchyChangeListener;
.implements Landroid/view/View$OnLayoutChangeListener;
.implements Lwy1;
.implements LlB1;
.implements LTB1;
.implements LVB1;
.implements LRB1;
.implements LSB1;
.implements LUB1;


# static fields
.field public static K:Ljava/lang/reflect/Field;

.field public static L:Z


# instance fields
.field public final A:LYB1;

.field public final B:Landroid/animation/ObjectAnimator;

.field public C:LOp1;

.field public D:J

.field public E:I

.field public F:Landroid/view/View;

.field public G:LqV0;

.field public H:I

.field public I:I

.field public final J:Landroid/graphics/Rect;

.field public a:I

.field public final b:Lie1;

.field public final c:Landroid/widget/OverScroller;

.field public final d:Lum2;

.field public final e:Landroid/graphics/Rect;

.field public f:Z

.field public g:Landroid/graphics/Rect;

.field public h:LUh1;

.field public i:Z

.field public j:Z

.field public k:LCz1;

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:Landroid/graphics/drawable/ColorDrawable;

.field public p:I

.field public q:Z

.field public r:I

.field public s:Ljava/util/List;

.field public t:Z

.field public u:Z

.field public v:I

.field public w:Z

.field public x:I

.field public y:I

.field public z:Lt02;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 2

    invoke-direct {p0, p1}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    const/high16 p1, -0x80000000

    iput p1, p0, LDz1;->a:I

    new-instance p1, Lie1;

    invoke-direct {p1}, Lie1;-><init>()V

    iput-object p1, p0, LDz1;->b:Lie1;

    new-instance p1, Lum2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDz1;->d:Lum2;

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, LDz1;->e:Landroid/graphics/Rect;

    sget-object p1, LUh1;->d:LUh1;

    iput-object p1, p0, LDz1;->h:LUh1;

    const/4 p1, 0x0

    iput-boolean p1, p0, LDz1;->j:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, LDz1;->m:Z

    iput p1, p0, LDz1;->p:I

    iput-boolean p1, p0, LDz1;->q:Z

    iput p1, p0, LDz1;->r:I

    iput-boolean v0, p0, LDz1;->t:Z

    iput-boolean v0, p0, LDz1;->u:Z

    iput p1, p0, LDz1;->v:I

    iput-boolean p1, p0, LDz1;->w:Z

    const/4 v0, -0x1

    iput v0, p0, LDz1;->x:I

    iput v0, p0, LDz1;->y:I

    const/4 v0, 0x0

    iput-object v0, p0, LDz1;->z:Lt02;

    const-string v0, "scrollX"

    filled-new-array {p1, p1}, [I

    move-result-object v1

    invoke-static {p0, v0, v1}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Ljava/lang/String;[I)Landroid/animation/ObjectAnimator;

    move-result-object v0

    iput-object v0, p0, LDz1;->B:Landroid/animation/ObjectAnimator;

    sget-object v0, LOp1;->e:LOp1;

    iput-object v0, p0, LDz1;->C:LOp1;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LDz1;->D:J

    iput p1, p0, LDz1;->E:I

    iput p1, p0, LDz1;->H:I

    iput p1, p0, LDz1;->I:I

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, LDz1;->J:Landroid/graphics/Rect;

    new-instance v0, LLB1;

    invoke-direct {v0}, LLB1;-><init>()V

    invoke-static {p0, v0}, Lxn2;->q(Landroid/view/View;LC2;)V

    invoke-direct {p0}, LDz1;->getOverScrollerFromParent()Landroid/widget/OverScroller;

    move-result-object v0

    iput-object v0, p0, LDz1;->c:Landroid/widget/OverScroller;

    new-instance v0, LYB1;

    invoke-direct {v0}, LYB1;-><init>()V

    iput-object v0, p0, LDz1;->A:LYB1;

    invoke-virtual {p0, p0}, Landroid/view/ViewGroup;->setOnHierarchyChangeListener(Landroid/view/ViewGroup$OnHierarchyChangeListener;)V

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    return-void
.end method

.method public static e(Landroid/view/View;Landroid/view/MotionEvent;Z)Landroid/widget/HorizontalScrollView;
    .locals 3

    if-nez p0, :cond_0

    goto :goto_1

    :cond_0
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p0, v0}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v1

    float-to-int v1, v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v2

    float-to-int v2, v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/Rect;->contains(II)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    if-nez p2, :cond_2

    instance-of p2, p0, Landroid/widget/HorizontalScrollView;

    if-eqz p2, :cond_2

    sget-object p2, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p0}, Lpn2;->h(Landroid/view/View;)Z

    move-result p2

    if-eqz p2, :cond_2

    instance-of p2, p0, LDz1;

    if-eqz p2, :cond_2

    move-object p2, p0

    check-cast p2, LDz1;

    iget-boolean p2, p2, LDz1;->m:Z

    if-eqz p2, :cond_2

    check-cast p0, Landroid/widget/HorizontalScrollView;

    return-object p0

    :cond_2
    instance-of p2, p0, Landroid/view/ViewGroup;

    if-eqz p2, :cond_4

    const/4 p2, 0x0

    move v0, p2

    :goto_0
    move-object v1, p0

    check-cast v1, Landroid/view/ViewGroup;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    if-ge v0, v2, :cond_4

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-static {v1, p1, p2}, LDz1;->e(Landroid/view/View;Landroid/view/MotionEvent;Z)Landroid/widget/HorizontalScrollView;

    move-result-object v1

    if-eqz v1, :cond_3

    return-object v1

    :cond_3
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_4
    :goto_1
    const/4 p0, 0x0

    return-object p0
.end method

.method private getContentView()Landroid/view/View;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    return-object v0
.end method

.method private getOverScrollerFromParent()Landroid/widget/OverScroller;
    .locals 4

    sget-boolean v0, LDz1;->L:Z

    const-string v1, "Dz1"

    if-nez v0, :cond_0

    const/4 v0, 0x1

    sput-boolean v0, LDz1;->L:Z

    :try_start_0
    const-class v2, Landroid/widget/HorizontalScrollView;

    const-string v3, "mScroller"

    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    sput-object v2, LDz1;->K:Ljava/lang/reflect/Field;

    invoke-virtual {v2, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string v0, "Failed to get mScroller field for HorizontalScrollView! This app will exhibit the bounce-back scrolling bug :("

    invoke-static {v1, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    :goto_0
    sget-object v0, LDz1;->K:Ljava/lang/reflect/Field;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    :try_start_1
    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v3, v0, Landroid/widget/OverScroller;

    if-eqz v3, :cond_1

    move-object v2, v0

    check-cast v2, Landroid/widget/OverScroller;

    goto :goto_2

    :catch_1
    move-exception v0

    goto :goto_1

    :cond_1
    const-string v0, "Failed to cast mScroller field in HorizontalScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :("

    invoke-static {v1, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :goto_1
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Failed to get mScroller from HorizontalScrollView!"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :cond_2
    :goto_2
    return-object v2
.end method

.method private getSnapInterval()I
    .locals 1

    iget v0, p0, LDz1;->r:I

    if-eqz v0, :cond_0

    return v0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    return v0
.end method


# virtual methods
.method public final a(II)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LDz1;->scrollTo(II)V

    const p2, 0x7fffffff

    invoke-virtual {p0, p1, p2}, LDz1;->l(II)V

    return-void
.end method

.method public final addFocusables(Ljava/util/ArrayList;II)V
    .locals 1

    iget-boolean v0, p0, LDz1;->j:Z

    if-eqz v0, :cond_4

    iget-boolean v0, p0, LDz1;->w:Z

    if-nez v0, :cond_4

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-super {p0, v0, p2, p3}, Landroid/view/View;->addFocusables(Ljava/util/ArrayList;II)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_3

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroid/view/View;

    invoke-virtual {p0, p3}, LDz1;->i(Landroid/view/View;)I

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0, p3}, LDz1;->c(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p3}, Landroid/view/View;->isFocused()Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_2
    :goto_1
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    return-void

    :cond_4
    invoke-super {p0, p1, p2, p3}, Landroid/view/View;->addFocusables(Ljava/util/ArrayList;II)V

    return-void
.end method

.method public final arrowScroll(I)Z
    .locals 5

    iget-boolean v0, p0, LDz1;->j:Z

    if-eqz v0, :cond_4

    const/4 v0, 0x1

    iput-boolean v0, p0, LDz1;->w:Z

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    const/4 v2, 0x0

    if-lez v1, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->findFocus()Landroid/view/View;

    move-result-object v1

    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    move-result-object v3

    invoke-virtual {v3, p0, v1, p1}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    move-result-object v1

    invoke-direct {p0}, LDz1;->getContentView()Landroid/view/View;

    move-result-object v3

    if-eqz v3, :cond_2

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    if-ne v4, v3, :cond_2

    invoke-virtual {p0, v1}, LDz1;->i(Landroid/view/View;)I

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v1}, LDz1;->i(Landroid/view/View;)I

    move-result v3

    iget-object v4, p0, LDz1;->J:Landroid/graphics/Rect;

    invoke-virtual {v1, v4}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    if-eqz v3, :cond_1

    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    move-result v3

    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    move-result v4

    div-int/lit8 v4, v4, 0x2

    if-ge v3, v4, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p1}, LDz1;->m(I)V

    :goto_0
    invoke-virtual {v1}, Landroid/view/View;->requestFocus()Z

    goto :goto_1

    :cond_2
    invoke-virtual {p0, p1}, LDz1;->m(I)V

    goto :goto_1

    :cond_3
    move v0, v2

    :goto_1
    iput-boolean v2, p0, LDz1;->w:Z

    return v0

    :cond_4
    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->arrowScroll(I)Z

    move-result p1

    return p1
.end method

.method public final b(II)V
    .locals 2

    invoke-static {p0, p1, p2}, LbC1;->k(Landroid/widget/FrameLayout;II)V

    invoke-direct {p0}, LDz1;->getContentView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, -0x1

    iput p1, p0, LDz1;->x:I

    iput p1, p0, LDz1;->y:I

    return-void

    :cond_0
    iput p1, p0, LDz1;->x:I

    iput p2, p0, LDz1;->y:I

    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    invoke-virtual {p0, p1}, LDz1;->i(Landroid/view/View;)I

    move-result v0

    iget-object v1, p0, LDz1;->J:Landroid/graphics/Rect;

    invoke-virtual {p1, v1}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    if-eqz v0, :cond_0

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result p1

    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    move-result v0

    if-ge p1, v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final canScrollHorizontally(I)Z
    .locals 1

    iget-boolean v0, p0, LDz1;->m:Z

    if-eqz v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->canScrollHorizontally(I)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final d(II)V
    .locals 4

    iget-object v0, p0, LDz1;->B:Landroid/animation/ObjectAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LbC1;->f(Landroid/content/Context;)I

    move-result v1

    int-to-long v2, v1

    invoke-virtual {v0, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    move-result-object v2

    filled-new-array {p1, p2}, [I

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/animation/ValueAnimator;->setIntValues([I)V

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    iget-boolean v0, p0, LDz1;->n:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    if-lez v1, :cond_0

    sub-int/2addr p2, p1

    div-int/2addr p2, v1

    goto :goto_0

    :cond_0
    move p2, v0

    :goto_0
    sget-object p1, LvN1;->e:LvN1;

    int-to-float p2, p2

    int-to-float v0, v0

    invoke-static {p0, p1, p2, v0}, LbC1;->c(Landroid/view/ViewGroup;LvN1;FF)V

    invoke-interface {p0}, LRB1;->getFlingAnimator()Landroid/animation/ValueAnimator;

    move-result-object p1

    new-instance p2, LaC1;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, LaC1;-><init>(Landroid/view/View;I)V

    invoke-virtual {p1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    :cond_1
    return-void
.end method

.method public final dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    iget-object v0, p0, LDz1;->C:LOp1;

    sget-object v1, LOp1;->a:Lxh1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lxh1;->b(LOp1;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 5

    iget v0, p0, LDz1;->p:I

    if-eqz v0, :cond_0

    invoke-direct {p0}, LDz1;->getContentView()Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, LDz1;->o:Landroid/graphics/drawable/ColorDrawable;

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    if-ge v1, v2, :cond_0

    iget-object v1, p0, LDz1;->o:Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {v1, v0, v4, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object v0, p0, LDz1;->o:Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    :cond_0
    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->draw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public final executeKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    iget-boolean v1, p0, LDz1;->m:Z

    if-nez v1, :cond_1

    const/16 v1, 0x15

    if-eq v0, v1, :cond_0

    const/16 v1, 0x16

    if-ne v0, v1, :cond_1

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->executeKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public final f()V
    .locals 0

    invoke-virtual {p0}, Landroid/view/View;->awakenScrollBars()Z

    return-void
.end method

.method public final fling(I)V
    .locals 11

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-ne v0, v1, :cond_0

    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    int-to-float p1, p1

    iget-object v0, p0, LDz1;->b:Lie1;

    iget v0, v0, Lie1;->c:F

    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    move-result v0

    mul-float/2addr v0, p1

    float-to-int p1, v0

    :cond_0
    move v3, p1

    iget-boolean p1, p0, LDz1;->j:Z

    if-eqz p1, :cond_1

    invoke-virtual {p0, v3}, LDz1;->g(I)V

    goto :goto_0

    :cond_1
    iget-object p1, p0, LDz1;->c:Landroid/widget/OverScroller;

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    move-result v0

    sub-int/2addr p1, v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    move-result v0

    sub-int/2addr p1, v0

    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    move-result v2

    div-int/lit8 v9, p1, 0x2

    const/4 v10, 0x0

    iget-object v0, p0, LDz1;->c:Landroid/widget/OverScroller;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const v6, 0x7fffffff

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-virtual/range {v0 .. v10}, Landroid/widget/OverScroller;->fling(IIIIIIIIII)V

    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    goto :goto_0

    :cond_2
    invoke-super {p0, v3}, Landroid/widget/HorizontalScrollView;->fling(I)V

    :goto_0
    const/4 p1, 0x0

    invoke-virtual {p0, v3, p1}, LDz1;->j(II)V

    return-void
.end method

.method public final focusSearch(Landroid/view/View;I)Landroid/view/View;
    .locals 2

    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->focusSearch(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    sget-object v1, LZI;->f:LIA1;

    check-cast v1, LJA1;

    invoke-virtual {v1}, LJA1;->enableCustomFocusSearchOnClippedElementsAndroid()Z

    move-result v1

    if-eqz v1, :cond_1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_0
    invoke-static {p0, p1, p2}, LbC1;->d(Landroid/widget/FrameLayout;Landroid/view/View;I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_1

    return-object p1

    :cond_1
    return-object v0
.end method

.method public final g(I)V
    .locals 19

    move-object/from16 v0, p0

    move/from16 v1, p1

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    if-gtz v2, :cond_0

    goto/16 :goto_2

    :cond_0
    iget v2, v0, LDz1;->r:I

    const/4 v3, 0x1

    if-nez v2, :cond_6

    iget-object v2, v0, LDz1;->s:Ljava/util/List;

    if-nez v2, :cond_6

    iget v2, v0, LDz1;->v:I

    if-nez v2, :cond_6

    invoke-direct {v0}, LDz1;->getSnapInterval()I

    move-result v2

    int-to-double v4, v2

    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    move-result v2

    invoke-virtual {v0}, LDz1;->getReactScrollViewScrollState()LYB1;

    move-result-object v6

    iget-object v6, v6, LYB1;->a:Landroid/graphics/Point;

    iget v6, v6, Landroid/graphics/Point;->x:I

    invoke-static {v0, v2, v6, v1}, LbC1;->g(Landroid/widget/FrameLayout;III)I

    move-result v2

    int-to-double v6, v2

    invoke-virtual/range {p0 .. p1}, LDz1;->k(I)I

    move-result v2

    int-to-double v8, v2

    div-double v10, v6, v4

    invoke-static {v10, v11}, Ljava/lang/Math;->floor(D)D

    move-result-wide v12

    double-to-int v2, v12

    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v12

    double-to-int v12, v12

    invoke-static {v10, v11}, Ljava/lang/Math;->round(D)J

    move-result-wide v10

    long-to-int v10, v10

    div-double/2addr v8, v4

    invoke-static {v8, v9}, Ljava/lang/Math;->round(D)J

    move-result-wide v8

    long-to-int v8, v8

    if-lez v1, :cond_1

    if-ne v12, v2, :cond_1

    add-int/lit8 v12, v12, 0x1

    goto :goto_0

    :cond_1
    if-gez v1, :cond_2

    if-ne v2, v12, :cond_2

    add-int/lit8 v2, v2, -0x1

    :cond_2
    :goto_0
    if-lez v1, :cond_3

    if-ge v10, v12, :cond_3

    if-le v8, v2, :cond_3

    move v10, v12

    goto :goto_1

    :cond_3
    if-gez v1, :cond_4

    if-le v10, v2, :cond_4

    if-ge v8, v12, :cond_4

    move v10, v2

    :cond_4
    :goto_1
    int-to-double v1, v10

    mul-double/2addr v1, v4

    cmpl-double v4, v1, v6

    if-eqz v4, :cond_5

    iput-boolean v3, v0, LDz1;->f:Z

    double-to-int v1, v1

    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    move-result v2

    invoke-virtual {v0, v1, v2}, LDz1;->b(II)V

    :cond_5
    :goto_2
    return-void

    :cond_6
    invoke-virtual {v0}, LDz1;->getFlingAnimator()Landroid/animation/ValueAnimator;

    move-result-object v2

    iget-object v4, v0, LDz1;->B:Landroid/animation/ObjectAnimator;

    const/4 v5, 0x0

    if-eq v2, v4, :cond_7

    move v2, v3

    goto :goto_3

    :cond_7
    move v2, v5

    :goto_3
    invoke-virtual {v0}, Landroid/view/View;->computeHorizontalScrollRange()I

    move-result v4

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v6

    sub-int/2addr v4, v6

    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-virtual/range {p0 .. p1}, LDz1;->k(I)I

    move-result v6

    iget-boolean v7, v0, LDz1;->q:Z

    if-eqz v7, :cond_8

    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    move-result v6

    :cond_8
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v7

    sget-object v8, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    move-result v8

    sub-int/2addr v7, v8

    invoke-virtual {v0}, Landroid/view/View;->getPaddingEnd()I

    move-result v8

    sub-int/2addr v7, v8

    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    move-result v8

    if-ne v8, v3, :cond_9

    sub-int v6, v4, v6

    neg-int v1, v1

    :cond_9
    iget-object v8, v0, LDz1;->s:Ljava/util/List;

    if-eqz v8, :cond_c

    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_c

    iget-object v8, v0, LDz1;->s:Ljava/util/List;

    invoke-interface {v8, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    iget-object v9, v0, LDz1;->s:Ljava/util/List;

    invoke-static {v3, v9}, Lvk;->h(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    move v12, v4

    move v10, v5

    move v11, v10

    :goto_4
    iget-object v13, v0, LDz1;->s:Ljava/util/List;

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v13

    if-ge v10, v13, :cond_12

    iget-object v13, v0, LDz1;->s:Ljava/util/List;

    invoke-interface {v13, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Integer;

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    if-gt v13, v6, :cond_a

    sub-int v14, v6, v13

    sub-int v15, v6, v11

    if-ge v14, v15, :cond_a

    move v11, v13

    :cond_a
    if-lt v13, v6, :cond_b

    sub-int v14, v13, v6

    sub-int v15, v12, v6

    if-ge v14, v15, :cond_b

    move v12, v13

    :cond_b
    add-int/lit8 v10, v10, 0x1

    goto :goto_4

    :cond_c
    iget v8, v0, LDz1;->v:I

    if-eqz v8, :cond_11

    iget v9, v0, LDz1;->r:I

    if-lez v9, :cond_d

    int-to-double v10, v6

    int-to-double v12, v9

    div-double/2addr v10, v12

    invoke-static {v10, v11}, Ljava/lang/Math;->floor(D)D

    move-result-wide v12

    iget v9, v0, LDz1;->r:I

    int-to-double v14, v9

    mul-double/2addr v12, v14

    double-to-int v12, v12

    invoke-virtual {v0, v8, v12, v9, v7}, LDz1;->h(IIII)I

    move-result v8

    invoke-static {v8, v5}, Ljava/lang/Math;->max(II)I

    move-result v8

    iget v9, v0, LDz1;->v:I

    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v10

    iget v12, v0, LDz1;->r:I

    int-to-double v13, v12

    mul-double/2addr v10, v13

    double-to-int v10, v10

    invoke-virtual {v0, v9, v10, v12, v7}, LDz1;->h(IIII)I

    move-result v9

    invoke-static {v9, v4}, Ljava/lang/Math;->min(II)I

    move-result v12

    move v9, v4

    move v11, v8

    move v8, v5

    goto/16 :goto_7

    :cond_d
    invoke-direct {v0}, LDz1;->getContentView()Landroid/view/View;

    move-result-object v8

    check-cast v8, Landroid/view/ViewGroup;

    move v11, v4

    move v12, v11

    move v9, v5

    move v10, v9

    move v13, v10

    :goto_5
    invoke-virtual {v8}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v14

    if-ge v9, v14, :cond_10

    invoke-virtual {v8, v9}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v14

    iget v15, v0, LDz1;->v:I

    invoke-virtual {v14}, Landroid/view/View;->getLeft()I

    move-result v5

    invoke-virtual {v14}, Landroid/view/View;->getWidth()I

    move-result v14

    invoke-virtual {v0, v15, v5, v14, v7}, LDz1;->h(IIII)I

    move-result v5

    if-gt v5, v6, :cond_e

    sub-int v14, v6, v5

    sub-int v15, v6, v10

    if-ge v14, v15, :cond_e

    move v10, v5

    :cond_e
    if-lt v5, v6, :cond_f

    sub-int v14, v5, v6

    sub-int v15, v12, v6

    if-ge v14, v15, :cond_f

    move v12, v5

    :cond_f
    invoke-static {v11, v5}, Ljava/lang/Math;->min(II)I

    move-result v11

    invoke-static {v13, v5}, Ljava/lang/Math;->max(II)I

    move-result v13

    add-int/lit8 v9, v9, 0x1

    const/4 v5, 0x0

    goto :goto_5

    :cond_10
    invoke-static {v10, v11}, Ljava/lang/Math;->max(II)I

    move-result v11

    invoke-static {v12, v13}, Ljava/lang/Math;->min(II)I

    move-result v12

    move v9, v4

    :goto_6
    const/4 v8, 0x0

    goto :goto_7

    :cond_11
    invoke-direct {v0}, LDz1;->getSnapInterval()I

    move-result v5

    int-to-double v8, v5

    int-to-double v10, v6

    div-double/2addr v10, v8

    invoke-static {v10, v11}, Ljava/lang/Math;->floor(D)D

    move-result-wide v12

    mul-double/2addr v12, v8

    double-to-int v5, v12

    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v10

    mul-double/2addr v10, v8

    double-to-int v8, v10

    invoke-static {v8, v4}, Ljava/lang/Math;->min(II)I

    move-result v12

    move v9, v4

    move v11, v5

    goto :goto_6

    :cond_12
    :goto_7
    sub-int v5, v6, v11

    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    move-result v10

    sub-int v13, v12, v6

    invoke-static {v13}, Ljava/lang/Math;->abs(I)I

    move-result v14

    if-ge v10, v14, :cond_13

    move v10, v11

    goto :goto_8

    :cond_13
    move v10, v12

    :goto_8
    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    move-result v14

    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    move-result v15

    if-ne v15, v3, :cond_14

    sub-int v14, v4, v14

    :cond_14
    iget-boolean v15, v0, LDz1;->u:Z

    if-nez v15, :cond_16

    if-lt v6, v9, :cond_16

    if-lt v14, v9, :cond_15

    goto :goto_a

    :cond_15
    move v6, v9

    :goto_9
    const/4 v5, 0x0

    goto :goto_b

    :cond_16
    iget-boolean v9, v0, LDz1;->t:Z

    if-nez v9, :cond_18

    if-gt v6, v8, :cond_18

    if-gt v14, v8, :cond_17

    :goto_a
    goto :goto_9

    :cond_17
    move v6, v8

    goto :goto_9

    :cond_18
    const-wide/high16 v8, 0x4024000000000000L    # 10.0

    if-lez v1, :cond_1a

    if-nez v2, :cond_19

    int-to-double v5, v13

    mul-double/2addr v5, v8

    double-to-int v5, v5

    add-int/2addr v1, v5

    :cond_19
    move v6, v12

    goto :goto_9

    :cond_1a
    if-gez v1, :cond_1c

    if-nez v2, :cond_1b

    int-to-double v5, v5

    mul-double/2addr v5, v8

    double-to-int v5, v5

    sub-int/2addr v1, v5

    :cond_1b
    move v6, v11

    goto :goto_9

    :cond_1c
    move v6, v10

    goto :goto_9

    :goto_b
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    move-result v6

    invoke-static {v6, v4}, Ljava/lang/Math;->min(II)I

    move-result v6

    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    move-result v8

    if-ne v8, v3, :cond_1d

    sub-int v6, v4, v6

    neg-int v1, v1

    :cond_1d
    move v13, v6

    if-nez v2, :cond_22

    iget-object v8, v0, LDz1;->c:Landroid/widget/OverScroller;

    if-nez v8, :cond_1e

    goto :goto_11

    :cond_1e
    iput-boolean v3, v0, LDz1;->f:Z

    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    move-result v9

    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    move-result v10

    if-eqz v1, :cond_1f

    :goto_c
    move v11, v1

    goto :goto_d

    :cond_1f
    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    move-result v1

    sub-int v1, v13, v1

    goto :goto_c

    :goto_d
    if-eqz v13, :cond_21

    if-ne v13, v4, :cond_20

    goto :goto_f

    :cond_20
    :goto_e
    move/from16 v17, v5

    goto :goto_10

    :cond_21
    :goto_f
    div-int/lit8 v5, v7, 0x2

    goto :goto_e

    :goto_10
    const/16 v18, 0x0

    const/4 v12, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    move v14, v13

    invoke-virtual/range {v8 .. v18}, Landroid/widget/OverScroller;->fling(IIIIIIIIII)V

    invoke-virtual {v0}, Landroid/view/View;->postInvalidateOnAnimation()V

    return-void

    :cond_22
    :goto_11
    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    move-result v1

    invoke-virtual {v0, v13, v1}, LDz1;->b(II)V

    return-void
.end method

.method public final getClippingRect(Landroid/graphics/Rect;)V
    .locals 1

    iget-object v0, p0, LDz1;->g:Landroid/graphics/Rect;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    return-void
.end method

.method public getFadingEdgeLengthEnd()I
    .locals 1

    iget v0, p0, LDz1;->I:I

    return v0
.end method

.method public getFadingEdgeLengthStart()I
    .locals 1

    iget v0, p0, LDz1;->H:I

    return v0
.end method

.method public getFlingAnimator()Landroid/animation/ValueAnimator;
    .locals 1

    iget-object v0, p0, LDz1;->B:Landroid/animation/ObjectAnimator;

    return-object v0
.end method

.method public getLastScrollDispatchTime()J
    .locals 2

    iget-wide v0, p0, LDz1;->D:J

    return-wide v0
.end method

.method public getLeftFadingEdgeStrength()F
    .locals 3

    iget v0, p0, LDz1;->H:I

    iget v1, p0, LDz1;->I:I

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    iget v1, p0, LDz1;->I:I

    goto :goto_0

    :cond_0
    iget v1, p0, LDz1;->H:I

    :goto_0
    int-to-float v1, v1

    div-float/2addr v1, v0

    return v1
.end method

.method public getOverflow()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, LDz1;->h:LUh1;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    const-string v0, "scroll"

    return-object v0

    :cond_1
    const-string v0, "hidden"

    return-object v0

    :cond_2
    const-string v0, "visible"

    return-object v0
.end method

.method public getOverflowInset()Landroid/graphics/Rect;
    .locals 1

    iget-object v0, p0, LDz1;->e:Landroid/graphics/Rect;

    return-object v0
.end method

.method public getPointerEvents()LOp1;
    .locals 1

    iget-object v0, p0, LDz1;->C:LOp1;

    return-object v0
.end method

.method public getReactScrollViewScrollState()LYB1;
    .locals 1

    iget-object v0, p0, LDz1;->A:LYB1;

    return-object v0
.end method

.method public getRemoveClippedSubviews()Z
    .locals 1

    iget-boolean v0, p0, LDz1;->l:Z

    return v0
.end method

.method public getRightFadingEdgeStrength()F
    .locals 3

    iget v0, p0, LDz1;->H:I

    iget v1, p0, LDz1;->I:I

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    iget v1, p0, LDz1;->H:I

    goto :goto_0

    :cond_0
    iget v1, p0, LDz1;->I:I

    :goto_0
    int-to-float v1, v1

    div-float/2addr v1, v0

    return v1
.end method

.method public getScrollEnabled()Z
    .locals 1

    iget-boolean v0, p0, LDz1;->m:Z

    return v0
.end method

.method public getScrollEventThrottle()I
    .locals 1

    iget v0, p0, LDz1;->E:I

    return v0
.end method

.method public getStateWrapper()Lt02;
    .locals 1

    iget-object v0, p0, LDz1;->z:Lt02;

    return-object v0
.end method

.method public final h(IIII)I
    .locals 1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-ne p1, v0, :cond_0

    sub-int/2addr p4, p3

    :goto_0
    sub-int/2addr p2, p4

    return p2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Invalid SnapToAlignment value: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p3, p0, LDz1;->v:I

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    sub-int/2addr p4, p3

    div-int/2addr p4, v0

    goto :goto_0

    :cond_2
    return p2
.end method

.method public final i(Landroid/view/View;)I
    .locals 1

    iget-object v0, p0, LDz1;->J:Landroid/graphics/Rect;

    invoke-virtual {p1, v0}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    invoke-virtual {p0, p1, v0}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    invoke-virtual {p0, v0}, Landroid/widget/HorizontalScrollView;->computeScrollDeltaToGetChildRectOnScreen(Landroid/graphics/Rect;)I

    move-result p1

    return p1
.end method

.method public final j(II)V
    .locals 2

    iget-object v0, p0, LDz1;->k:LCz1;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-boolean v0, p0, LDz1;->n:Z

    if-eqz v0, :cond_1

    sget-object v0, LbC1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    sget-object v0, LvN1;->e:LvN1;

    int-to-float p1, p1

    int-to-float p2, p2

    invoke-static {p0, v0, p1, p2}, LbC1;->c(Landroid/view/ViewGroup;LvN1;FF)V

    :cond_1
    const/4 p1, 0x0

    iput-boolean p1, p0, LDz1;->f:Z

    new-instance p2, LCz1;

    invoke-direct {p2, p0, p1}, LCz1;-><init>(Landroid/widget/FrameLayout;I)V

    iput-object p2, p0, LDz1;->k:LCz1;

    sget-object p1, Lxn2;->a:Ljava/util/WeakHashMap;

    const-wide/16 v0, 0x14

    invoke-virtual {p0, p2, v0, v1}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    return-void
.end method

.method public final k(I)I
    .locals 4

    invoke-virtual {p0}, Landroid/view/View;->computeHorizontalScrollRange()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    sub-int/2addr v0, v1

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-virtual {p0}, LDz1;->getFlingAnimator()Landroid/animation/ValueAnimator;

    move-result-object v2

    iget-object v3, p0, LDz1;->B:Landroid/animation/ObjectAnimator;

    if-ne v2, v3, :cond_0

    invoke-static {p0, p1, v1, v0, v1}, LbC1;->j(Landroid/widget/FrameLayout;IIII)Landroid/graphics/Point;

    move-result-object p1

    iget p1, p1, Landroid/graphics/Point;->x:I

    return p1

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    move-result v0

    invoke-virtual {p0}, LDz1;->getReactScrollViewScrollState()LYB1;

    move-result-object v2

    iget-object v2, v2, LYB1;->a:Landroid/graphics/Point;

    iget v2, v2, Landroid/graphics/Point;->x:I

    invoke-static {p0, v0, v2, p1}, LbC1;->g(Landroid/widget/FrameLayout;III)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->computeHorizontalScrollRange()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v3

    sub-int/2addr v2, v3

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    invoke-static {p0, p1, v1, v2, v1}, LbC1;->j(Landroid/widget/FrameLayout;IIII)Landroid/graphics/Point;

    move-result-object p1

    iget p1, p1, Landroid/graphics/Point;->x:I

    add-int/2addr v0, p1

    return v0
.end method

.method public final l(II)V
    .locals 10

    invoke-virtual {p0}, LDz1;->getFlingAnimator()Landroid/animation/ValueAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LDz1;->getFlingAnimator()Landroid/animation/ValueAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_0
    iget-object v0, p0, LDz1;->c:Landroid/widget/OverScroller;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/widget/OverScroller;->isFinished()Z

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrX()I

    move-result v1

    invoke-virtual {v0}, Landroid/widget/OverScroller;->computeScrollOffset()Z

    move-result v2

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, Landroid/widget/OverScroller;->forceFinished(Z)V

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Landroid/widget/OverScroller;->getFinalX()I

    move-result v1

    invoke-virtual {v0}, Landroid/widget/OverScroller;->getStartX()I

    move-result v2

    sub-int/2addr v1, v2

    int-to-float v1, v1

    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    move-result v1

    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrVelocity()F

    move-result v0

    mul-float/2addr v0, v1

    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    move-result v3

    float-to-int v4, v0

    const/4 v8, 0x0

    const/4 v9, 0x0

    iget-object v1, p0, LDz1;->c:Landroid/widget/OverScroller;

    const/4 v5, 0x0

    const/4 v6, 0x0

    move v2, p1

    move v7, p2

    invoke-virtual/range {v1 .. v9}, Landroid/widget/OverScroller;->fling(IIIIIIII)V

    return-void

    :cond_1
    move v2, p1

    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrX()I

    move-result p1

    sub-int/2addr p1, v1

    add-int/2addr p1, v2

    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    move-result p2

    invoke-virtual {p0, p1, p2}, LDz1;->scrollTo(II)V

    :cond_2
    return-void
.end method

.method public final m(I)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    move-result v1

    div-int v2, v1, v0

    rem-int/2addr v1, v0

    if-eqz v1, :cond_0

    add-int/lit8 v2, v2, 0x1

    :cond_0
    const/16 v1, 0x11

    if-ne p1, v1, :cond_1

    add-int/lit8 v2, v2, -0x1

    goto :goto_0

    :cond_1
    add-int/lit8 v2, v2, 0x1

    :goto_0
    const/4 p1, 0x0

    if-gez v2, :cond_2

    move v2, p1

    :cond_2
    mul-int/2addr v2, v0

    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    move-result v0

    invoke-virtual {p0, v2, v0}, LDz1;->b(II)V

    invoke-virtual {p0, p1, p1}, LDz1;->j(II)V

    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    iget-boolean v0, p0, LDz1;->l:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LDz1;->updateClippingRect(Ljava/util/Set;)V

    :cond_0
    iget-object v0, p0, LDz1;->G:LqV0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LqV0;->c()V

    :cond_1
    return-void
.end method

.method public final onChildViewAdded(Landroid/view/View;Landroid/view/View;)V
    .locals 0

    iput-object p2, p0, LDz1;->F:Landroid/view/View;

    invoke-virtual {p2, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    return-void
.end method

.method public final onChildViewRemoved(Landroid/view/View;Landroid/view/View;)V
    .locals 0

    iget-object p1, p0, LDz1;->F:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    :cond_0
    const/4 p1, 0x0

    iput-object p1, p0, LDz1;->F:Landroid/view/View;

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    iget-object v0, p0, LDz1;->G:LqV0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LqV0;->d()V

    :cond_0
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    iget-object v0, p0, LDz1;->h:LUh1;

    sget-object v1, LUh1;->b:LUh1;

    if-eq v0, v1, :cond_0

    invoke-static {p0, p1}, LGa2;->p(Landroid/view/View;Landroid/graphics/Canvas;)V

    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    const v0, 0x7f0a029a

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setViewIdResourceName(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    iget-boolean v0, p0, LDz1;->m:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    invoke-static {p0, p1, v2}, LDz1;->e(Landroid/view/View;Landroid/view/MotionEvent;Z)Landroid/widget/HorizontalScrollView;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, LDz1;->C:LOp1;

    sget-object v3, LOp1;->a:Lxh1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lxh1;->b(LOp1;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    :cond_2
    :try_start_0
    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p0, p1}, LUv2;->X(Landroid/view/ViewGroup;Landroid/view/MotionEvent;)V

    sget-object p1, LbC1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    sget-object p1, LvN1;->b:LvN1;

    const/4 v0, 0x0

    invoke-static {p0, p1, v0, v0}, LbC1;->c(Landroid/view/ViewGroup;LvN1;FF)V

    iput-boolean v2, p0, LDz1;->i:Z

    invoke-virtual {p0}, LDz1;->getFlingAnimator()Landroid/animation/ValueAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    return v2

    :cond_3
    :goto_0
    return v1

    :catch_0
    move-exception p1

    const-string v0, "ReactNative"

    const-string v2, "Error intercepting touch event."

    invoke-static {v0, v2, p1}, Lv50;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return v1
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    iget p1, p0, LDz1;->a:I

    const/high16 p2, -0x80000000

    if-eq p1, p2, :cond_0

    iget-object p3, p0, LDz1;->c:Landroid/widget/OverScroller;

    if-eqz p3, :cond_0

    invoke-virtual {p3}, Landroid/widget/OverScroller;->getFinalX()I

    move-result p4

    if-eq p1, p4, :cond_0

    invoke-virtual {p3}, Landroid/widget/OverScroller;->isFinished()Z

    move-result p1

    if-nez p1, :cond_0

    iget p1, p0, LDz1;->a:I

    invoke-virtual {p3}, Landroid/widget/OverScroller;->getFinalY()I

    move-result p4

    const/4 p5, 0x0

    invoke-virtual {p3, p1, p4, p5, p5}, Landroid/widget/OverScroller;->startScroll(IIII)V

    const/4 p1, 0x1

    invoke-virtual {p3, p1}, Landroid/widget/OverScroller;->forceFinished(Z)V

    iput p2, p0, LDz1;->a:I

    :cond_0
    invoke-direct {p0}, LDz1;->getContentView()Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p2

    if-eqz p2, :cond_3

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    if-eqz p1, :cond_3

    iget p1, p0, LDz1;->x:I

    const/4 p2, -0x1

    if-eq p1, p2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    move-result p1

    :goto_0
    iget p3, p0, LDz1;->y:I

    if-eq p3, p2, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    move-result p3

    :goto_1
    invoke-virtual {p0, p1, p3}, LDz1;->scrollTo(II)V

    :cond_3
    invoke-static {p0}, LbC1;->b(Landroid/widget/FrameLayout;)V

    return-void
.end method

.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    iget-object p3, p0, LDz1;->F:Landroid/view/View;

    if-nez p3, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    move-result p1

    const/4 p3, 0x1

    if-ne p1, p3, :cond_2

    invoke-virtual {p0}, LDz1;->getFlingAnimator()Landroid/animation/ValueAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, LDz1;->getFlingAnimator()Landroid/animation/ValueAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->end()V

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    move-result p1

    sub-int/2addr p8, p1

    sub-int/2addr p4, p2

    sub-int p1, p4, p8

    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    move-result p2

    invoke-virtual {p0, p1, p2}, LDz1;->scrollTo(II)V

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p2

    sub-int/2addr p4, p2

    invoke-virtual {p0, p1, p4}, LDz1;->l(II)V

    goto :goto_0

    :cond_2
    iget-object p1, p0, LDz1;->G:LqV0;

    if-eqz p1, :cond_4

    iget-object p2, p1, LqV0;->a:Landroid/widget/FrameLayout;

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p2

    invoke-static {p2}, Lbp2;->a(I)I

    move-result p2

    const/4 p3, 0x2

    if-ne p2, p3, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, LqV0;->e()V

    :cond_4
    :goto_0
    invoke-static {p0}, LbC1;->a(Landroid/widget/FrameLayout;)V

    return-void
.end method

.method public final onMeasure(II)V
    .locals 1

    invoke-static {p1, p2}, Lsh0;->o(II)V

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v0

    if-eq v0, p2, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    if-eqz v0, :cond_1

    iget-object p1, p0, LDz1;->c:Landroid/widget/OverScroller;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/widget/OverScroller;->getCurrX()I

    move-result p1

    iput p1, p0, LDz1;->a:I

    :cond_1
    return-void
.end method

.method public final onOverScrolled(IIZZ)V
    .locals 3

    iget-object v0, p0, LDz1;->c:Landroid/widget/OverScroller;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/widget/OverScroller;->isFinished()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrX()I

    move-result v1

    invoke-virtual {v0}, Landroid/widget/OverScroller;->getFinalX()I

    move-result v2

    if-eq v1, v2, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->computeHorizontalScrollRange()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    sub-int/2addr v1, v2

    const/4 v2, 0x0

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    if-lt p1, v1, :cond_0

    invoke-virtual {v0}, Landroid/widget/OverScroller;->abortAnimation()V

    move p1, v1

    :cond_0
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/HorizontalScrollView;->onOverScrolled(IIZZ)V

    return-void
.end method

.method public final onScrollChanged(IIII)V
    .locals 2

    iget-object v0, p0, LDz1;->b:Lie1;

    const-string v1, "ReactHorizontalScrollView.onScrollChanged"

    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onScrollChanged(IIII)V

    const/4 p3, 0x1

    iput-boolean p3, p0, LDz1;->f:Z

    invoke-virtual {v0, p1, p2}, Lie1;->a(II)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-boolean p1, p0, LDz1;->l:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LDz1;->updateClippingRect(Ljava/util/Set;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    iget p1, v0, Lie1;->c:F

    iget p2, v0, Lie1;->d:F

    sget-object p3, LbC1;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    move-result p3

    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    move-result p4

    invoke-static {p0, p3, p4}, LbC1;->m(Landroid/view/ViewGroup;II)V

    sget-object p3, LvN1;->d:LvN1;

    invoke-static {p0, p3, p1, p2}, LbC1;->c(Landroid/view/ViewGroup;LvN1;FF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/HorizontalScrollView;->onSizeChanged(IIII)V

    iget-boolean p1, p0, LDz1;->l:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LDz1;->updateClippingRect(Ljava/util/Set;)V

    :cond_0
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    iget-boolean v0, p0, LDz1;->m:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LDz1;->C:LOp1;

    sget-object v2, LOp1;->a:Lxh1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lxh1;->a(LOp1;)Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    return v1

    :cond_1
    iget-object v0, p0, LDz1;->d:Lum2;

    invoke-virtual {v0, p1}, Lum2;->a(Landroid/view/MotionEvent;)V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_2

    iget-boolean v3, p0, LDz1;->i:Z

    if-eqz v3, :cond_2

    invoke-static {p0}, LbC1;->l(Landroid/view/ViewGroup;)V

    iget v3, v0, Lum2;->b:F

    iget v0, v0, Lum2;->c:F

    sget-object v4, LvN1;->c:LvN1;

    invoke-static {p0, v4, v3, v0}, LbC1;->c(Landroid/view/ViewGroup;LvN1;FF)V

    invoke-static {p0, p1}, LUv2;->W(Landroid/view/ViewGroup;Landroid/view/MotionEvent;)V

    iput-boolean v1, p0, LDz1;->i:Z

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-virtual {p0, v1, v0}, LDz1;->j(II)V

    :cond_2
    if-nez v2, :cond_3

    iget-object v0, p0, LDz1;->k:LCz1;

    if-eqz v0, :cond_3

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    const/4 v0, 0x0

    iput-object v0, p0, LDz1;->k:LCz1;

    invoke-virtual {p0}, LDz1;->getFlingAnimator()Landroid/animation/ValueAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_3
    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final pageScroll(I)Z
    .locals 1

    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->pageScroll(I)Z

    move-result p1

    iget-boolean v0, p0, LDz1;->j:Z

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0, v0}, LDz1;->j(II)V

    :cond_0
    return p1
.end method

.method public final requestChildFocus(Landroid/view/View;Landroid/view/View;)V
    .locals 2

    if-eqz p2, :cond_0

    iget-boolean v0, p0, LDz1;->j:Z

    if-nez v0, :cond_0

    invoke-virtual {p0, p2}, LDz1;->i(Landroid/view/View;)I

    move-result v0

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/view/View;->scrollBy(II)V

    :cond_0
    invoke-super {p0, p1, p2}, Landroid/widget/HorizontalScrollView;->requestChildFocus(Landroid/view/View;Landroid/view/View;)V

    return-void
.end method

.method public final scrollTo(II)V
    .locals 2

    invoke-super {p0, p1, p2}, Landroid/widget/HorizontalScrollView;->scrollTo(II)V

    invoke-static {p0}, LbC1;->l(Landroid/view/ViewGroup;)V

    invoke-direct {p0}, LDz1;->getContentView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, -0x1

    iput p1, p0, LDz1;->x:I

    iput p1, p0, LDz1;->y:I

    return-void

    :cond_0
    iput p1, p0, LDz1;->x:I

    iput p2, p0, LDz1;->y:I

    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p0, p1}, LGa2;->h0(Landroid/view/View;Ljava/lang/Integer;)V

    return-void
.end method

.method public setBorderRadius(F)V
    .locals 2

    sget-object v0, LDp;->a:LDp;

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, LhN0;

    invoke-static {p1}, Lth0;->W(F)F

    move-result p1

    sget-object v1, LiN0;->a:LiN0;

    invoke-direct {v0, p1, v1}, LhN0;-><init>(FLiN0;)V

    move-object p1, v0

    :goto_0
    invoke-static {}, LDp;->values()[LDp;

    move-result-object v0

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-static {p0, v0, p1}, LGa2;->k0(Landroid/view/View;LDp;LhN0;)V

    return-void
.end method

.method public setBorderStyle(Ljava/lang/String;)V
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    sget-object v0, LGp;->a:LW81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LW81;->l(Ljava/lang/String;)LGp;

    move-result-object p1

    :goto_0
    invoke-static {p0, p1}, LGa2;->l0(Landroid/view/View;LGp;)V

    return-void
.end method

.method public setDecelerationRate(F)V
    .locals 2

    invoke-virtual {p0}, LDz1;->getReactScrollViewScrollState()LYB1;

    move-result-object v0

    iput p1, v0, LYB1;->f:F

    iget-object v0, p0, LDz1;->c:Landroid/widget/OverScroller;

    if-eqz v0, :cond_0

    const/high16 v1, 0x3f800000    # 1.0f

    sub-float/2addr v1, p1

    invoke-virtual {v0, v1}, Landroid/widget/OverScroller;->setFriction(F)V

    :cond_0
    return-void
.end method

.method public setDisableIntervalMomentum(Z)V
    .locals 0

    iput-boolean p1, p0, LDz1;->q:Z

    return-void
.end method

.method public setEndFillColor(I)V
    .locals 1

    iget v0, p0, LDz1;->p:I

    if-eq p1, v0, :cond_0

    iput p1, p0, LDz1;->p:I

    new-instance p1, Landroid/graphics/drawable/ColorDrawable;

    iget v0, p0, LDz1;->p:I

    invoke-direct {p1, v0}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    iput-object p1, p0, LDz1;->o:Landroid/graphics/drawable/ColorDrawable;

    :cond_0
    return-void
.end method

.method public setFadingEdgeLengthEnd(I)V
    .locals 0

    iput p1, p0, LDz1;->I:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setFadingEdgeLengthStart(I)V
    .locals 0

    iput p1, p0, LDz1;->H:I

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setLastScrollDispatchTime(J)V
    .locals 0

    iput-wide p1, p0, LDz1;->D:J

    return-void
.end method

.method public setMaintainVisibleContentPosition(LpV0;)V
    .locals 2

    if-eqz p1, :cond_0

    iget-object v0, p0, LDz1;->G:LqV0;

    if-nez v0, :cond_0

    new-instance v0, LqV0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LqV0;-><init>(Landroid/widget/FrameLayout;Z)V

    iput-object v0, p0, LDz1;->G:LqV0;

    invoke-virtual {v0}, LqV0;->c()V

    goto :goto_0

    :cond_0
    if-nez p1, :cond_1

    iget-object v0, p0, LDz1;->G:LqV0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LqV0;->d()V

    const/4 v0, 0x0

    iput-object v0, p0, LDz1;->G:LqV0;

    :cond_1
    :goto_0
    iget-object v0, p0, LDz1;->G:LqV0;

    if-eqz v0, :cond_2

    iput-object p1, v0, LqV0;->c:LpV0;

    :cond_2
    return-void
.end method

.method public setOverflow(Ljava/lang/String;)V
    .locals 1

    if-nez p1, :cond_0

    sget-object p1, LUh1;->d:LUh1;

    iput-object p1, p0, LDz1;->h:LUh1;

    goto :goto_0

    :cond_0
    sget-object v0, LUh1;->a:LTh1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LTh1;->d(Ljava/lang/String;)LUh1;

    move-result-object p1

    if-nez p1, :cond_1

    sget-object p1, LUh1;->d:LUh1;

    :cond_1
    iput-object p1, p0, LDz1;->h:LUh1;

    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public final setOverflowInset(IIII)V
    .locals 1

    iget-object v0, p0, LDz1;->e:Landroid/graphics/Rect;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    return-void
.end method

.method public setPagingEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, LDz1;->j:Z

    return-void
.end method

.method public setPointerEvents(LOp1;)V
    .locals 0

    iput-object p1, p0, LDz1;->C:LOp1;

    return-void
.end method

.method public setRemoveClippedSubviews(Z)V
    .locals 1

    if-eqz p1, :cond_0

    iget-object v0, p0, LDz1;->g:Landroid/graphics/Rect;

    if-nez v0, :cond_0

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, LDz1;->g:Landroid/graphics/Rect;

    :cond_0
    iput-boolean p1, p0, LDz1;->l:Z

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LDz1;->updateClippingRect(Ljava/util/Set;)V

    return-void
.end method

.method public setScrollEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, LDz1;->m:Z

    return-void
.end method

.method public setScrollEventThrottle(I)V
    .locals 0

    iput p1, p0, LDz1;->E:I

    return-void
.end method

.method public setScrollPerfTag(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public setSendMomentumEvents(Z)V
    .locals 0

    iput-boolean p1, p0, LDz1;->n:Z

    return-void
.end method

.method public setSnapInterval(I)V
    .locals 0

    iput p1, p0, LDz1;->r:I

    return-void
.end method

.method public setSnapOffsets(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, LDz1;->s:Ljava/util/List;

    return-void
.end method

.method public setSnapToAlignment(I)V
    .locals 0

    iput p1, p0, LDz1;->v:I

    return-void
.end method

.method public setSnapToEnd(Z)V
    .locals 0

    iput-boolean p1, p0, LDz1;->u:Z

    return-void
.end method

.method public setSnapToStart(Z)V
    .locals 0

    iput-boolean p1, p0, LDz1;->t:Z

    return-void
.end method

.method public setStateWrapper(Lt02;)V
    .locals 0

    iput-object p1, p0, LDz1;->z:Lt02;

    return-void
.end method

.method public final updateClippingRect(Ljava/util/Set;)V
    .locals 2

    iget-boolean v0, p0, LDz1;->l:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const-string v0, "ReactHorizontalScrollView.updateClippingRect"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, LDz1;->g:Landroid/graphics/Rect;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    iget-object v0, p0, LDz1;->g:Landroid/graphics/Rect;

    invoke-static {p0, v0}, Lbz1;->a(Landroid/view/ViewGroup;Landroid/graphics/Rect;)V

    invoke-direct {p0}, LDz1;->getContentView()Landroid/view/View;

    move-result-object v0

    instance-of v1, v0, Laz1;

    if-eqz v1, :cond_1

    check-cast v0, Laz1;

    invoke-interface {v0, p1}, Laz1;->updateClippingRect(Ljava/util/Set;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method
