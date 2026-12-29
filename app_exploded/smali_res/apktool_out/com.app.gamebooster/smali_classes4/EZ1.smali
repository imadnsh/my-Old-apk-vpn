.class public final LEZ1;
.super LAZ0;
.source "SourceFile"

# interfaces
.implements Landroid/widget/PopupWindow$OnDismissListener;
.implements Landroid/view/View$OnKeyListener;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:LpZ0;

.field public final d:LmZ0;

.field public final e:Z

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:LGZ0;

.field public final j:LEf;

.field public final k:LE9;

.field public l:Landroid/widget/PopupWindow$OnDismissListener;

.field public m:Landroid/view/View;

.field public n:Landroid/view/View;

.field public o:LHZ0;

.field public p:Landroid/view/ViewTreeObserver;

.field public q:Z

.field public r:Z

.field public s:I

.field public t:I

.field public u:Z


# direct methods
.method public constructor <init>(IILpZ0;Landroid/content/Context;Landroid/view/View;Z)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LEf;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LEf;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LEZ1;->j:LEf;

    new-instance v0, LE9;

    const/4 v1, 0x7

    invoke-direct {v0, p0, v1}, LE9;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LEZ1;->k:LE9;

    const/4 v0, 0x0

    iput v0, p0, LEZ1;->t:I

    iput-object p4, p0, LEZ1;->b:Landroid/content/Context;

    iput-object p3, p0, LEZ1;->c:LpZ0;

    iput-boolean p6, p0, LEZ1;->e:Z

    invoke-static {p4}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    new-instance v1, LmZ0;

    const v2, 0x7f0d0013

    invoke-direct {v1, p3, v0, p6, v2}, LmZ0;-><init>(LpZ0;Landroid/view/LayoutInflater;ZI)V

    iput-object v1, p0, LEZ1;->d:LmZ0;

    iput p1, p0, LEZ1;->g:I

    iput p2, p0, LEZ1;->h:I

    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p6

    invoke-virtual {p6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    div-int/lit8 v0, v0, 0x2

    const v1, 0x7f070017

    invoke-virtual {p6, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p6

    invoke-static {v0, p6}, Ljava/lang/Math;->max(II)I

    move-result p6

    iput p6, p0, LEZ1;->f:I

    iput-object p5, p0, LEZ1;->m:Landroid/view/View;

    new-instance p5, LGZ0;

    const/4 p6, 0x0

    invoke-direct {p5, p4, p6, p1, p2}, LrP0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    iput-object p5, p0, LEZ1;->i:LGZ0;

    invoke-virtual {p3, p0, p4}, LpZ0;->b(LIZ0;Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-boolean v0, p0, LEZ1;->q:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LEZ1;->i:LGZ0;

    iget-object v0, v0, LrP0;->z:Lxf;

    invoke-virtual {v0}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final b(LT12;)Z
    .locals 9

    invoke-virtual {p1}, LpZ0;->hasVisibleItems()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_8

    new-instance v2, LCZ0;

    iget-object v7, p0, LEZ1;->n:Landroid/view/View;

    iget v3, p0, LEZ1;->g:I

    iget v4, p0, LEZ1;->h:I

    iget-object v6, p0, LEZ1;->b:Landroid/content/Context;

    iget-boolean v8, p0, LEZ1;->e:Z

    move-object v5, p1

    invoke-direct/range {v2 .. v8}, LCZ0;-><init>(IILpZ0;Landroid/content/Context;Landroid/view/View;Z)V

    iget-object p1, p0, LEZ1;->o:LHZ0;

    iput-object p1, v2, LCZ0;->i:LHZ0;

    iget-object v0, v2, LCZ0;->j:LAZ0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, LIZ0;->f(LHZ0;)V

    :cond_0
    iget-object p1, v5, LpZ0;->f:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    move v0, v1

    :goto_0
    const/4 v3, 0x1

    if-ge v0, p1, :cond_2

    invoke-virtual {v5, v0}, LpZ0;->getItem(I)Landroid/view/MenuItem;

    move-result-object v4

    invoke-interface {v4}, Landroid/view/MenuItem;->isVisible()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v4}, Landroid/view/MenuItem;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    if-eqz v4, :cond_1

    move p1, v3

    goto :goto_1

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    move p1, v1

    :goto_1
    iput-boolean p1, v2, LCZ0;->h:Z

    iget-object v0, v2, LCZ0;->j:LAZ0;

    if-eqz v0, :cond_3

    invoke-virtual {v0, p1}, LAZ0;->p(Z)V

    :cond_3
    iget-object p1, p0, LEZ1;->l:Landroid/widget/PopupWindow$OnDismissListener;

    iput-object p1, v2, LCZ0;->k:Landroid/widget/PopupWindow$OnDismissListener;

    const/4 p1, 0x0

    iput-object p1, p0, LEZ1;->l:Landroid/widget/PopupWindow$OnDismissListener;

    iget-object p1, p0, LEZ1;->c:LpZ0;

    invoke-virtual {p1, v1}, LpZ0;->c(Z)V

    iget-object p1, p0, LEZ1;->i:LGZ0;

    iget v0, p1, LrP0;->f:I

    invoke-virtual {p1}, LrP0;->k()I

    move-result p1

    iget v4, p0, LEZ1;->t:I

    iget-object v6, p0, LEZ1;->m:Landroid/view/View;

    invoke-virtual {v6}, Landroid/view/View;->getLayoutDirection()I

    move-result v6

    invoke-static {v4, v6}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    move-result v4

    and-int/lit8 v4, v4, 0x7

    const/4 v6, 0x5

    if-ne v4, v6, :cond_4

    iget-object v4, p0, LEZ1;->m:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    move-result v4

    add-int/2addr v0, v4

    :cond_4
    invoke-virtual {v2}, LCZ0;->b()Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_2

    :cond_5
    iget-object v4, v2, LCZ0;->f:Landroid/view/View;

    if-nez v4, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {v2, v0, p1, v3, v3}, LCZ0;->d(IIZZ)V

    :goto_2
    iget-object p1, p0, LEZ1;->o:LHZ0;

    if-eqz p1, :cond_7

    invoke-interface {p1, v5}, LHZ0;->x(LpZ0;)Z

    :cond_7
    return v3

    :cond_8
    :goto_3
    return v1
.end method

.method public final c(LpZ0;Z)V
    .locals 1

    iget-object v0, p0, LEZ1;->c:LpZ0;

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LEZ1;->dismiss()V

    iget-object v0, p0, LEZ1;->o:LHZ0;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, LHZ0;->c(LpZ0;Z)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final dismiss()V
    .locals 1

    invoke-virtual {p0}, LEZ1;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LEZ1;->i:LGZ0;

    invoke-virtual {v0}, LrP0;->dismiss()V

    :cond_0
    return-void
.end method

.method public final e(Landroid/os/Parcelable;)V
    .locals 0

    return-void
.end method

.method public final f(LHZ0;)V
    .locals 0

    iput-object p1, p0, LEZ1;->o:LHZ0;

    return-void
.end method

.method public final g()Landroid/os/Parcelable;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final h(Z)V
    .locals 0

    const/4 p1, 0x0

    iput-boolean p1, p0, LEZ1;->r:Z

    iget-object p1, p0, LEZ1;->d:LmZ0;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LmZ0;->notifyDataSetChanged()V

    :cond_0
    return-void
.end method

.method public final i()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final l(LpZ0;)V
    .locals 0

    return-void
.end method

.method public final m()LEX;
    .locals 1

    iget-object v0, p0, LEZ1;->i:LGZ0;

    iget-object v0, v0, LrP0;->c:LEX;

    return-object v0
.end method

.method public final o(Landroid/view/View;)V
    .locals 0

    iput-object p1, p0, LEZ1;->m:Landroid/view/View;

    return-void
.end method

.method public final onDismiss()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, LEZ1;->q:Z

    iget-object v1, p0, LEZ1;->c:LpZ0;

    invoke-virtual {v1, v0}, LpZ0;->c(Z)V

    iget-object v0, p0, LEZ1;->p:Landroid/view/ViewTreeObserver;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LEZ1;->n:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iput-object v0, p0, LEZ1;->p:Landroid/view/ViewTreeObserver;

    :cond_0
    iget-object v0, p0, LEZ1;->p:Landroid/view/ViewTreeObserver;

    iget-object v1, p0, LEZ1;->j:LEf;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeGlobalOnLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    const/4 v0, 0x0

    iput-object v0, p0, LEZ1;->p:Landroid/view/ViewTreeObserver;

    :cond_1
    iget-object v0, p0, LEZ1;->n:Landroid/view/View;

    iget-object v1, p0, LEZ1;->k:LE9;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iget-object v0, p0, LEZ1;->l:Landroid/widget/PopupWindow$OnDismissListener;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Landroid/widget/PopupWindow$OnDismissListener;->onDismiss()V

    :cond_2
    return-void
.end method

.method public final onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 0

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result p1

    const/4 p3, 0x1

    if-ne p1, p3, :cond_0

    const/16 p1, 0x52

    if-ne p2, p1, :cond_0

    invoke-virtual {p0}, LEZ1;->dismiss()V

    return p3

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final p(Z)V
    .locals 1

    iget-object v0, p0, LEZ1;->d:LmZ0;

    iput-boolean p1, v0, LmZ0;->c:Z

    return-void
.end method

.method public final q(I)V
    .locals 0

    iput p1, p0, LEZ1;->t:I

    return-void
.end method

.method public final r(I)V
    .locals 1

    iget-object v0, p0, LEZ1;->i:LGZ0;

    iput p1, v0, LrP0;->f:I

    return-void
.end method

.method public final s(Landroid/widget/PopupWindow$OnDismissListener;)V
    .locals 0

    iput-object p1, p0, LEZ1;->l:Landroid/widget/PopupWindow$OnDismissListener;

    return-void
.end method

.method public final show()V
    .locals 8

    invoke-virtual {p0}, LEZ1;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-boolean v0, p0, LEZ1;->q:Z

    if-nez v0, :cond_7

    iget-object v0, p0, LEZ1;->m:Landroid/view/View;

    if-eqz v0, :cond_7

    iput-object v0, p0, LEZ1;->n:Landroid/view/View;

    iget-object v0, p0, LEZ1;->i:LGZ0;

    iget-object v1, v0, LrP0;->z:Lxf;

    invoke-virtual {v1, p0}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    iput-object p0, v0, LrP0;->p:Landroid/widget/AdapterView$OnItemClickListener;

    const/4 v1, 0x1

    iput-boolean v1, v0, LrP0;->y:Z

    iget-object v2, v0, LrP0;->z:Lxf;

    invoke-virtual {v2, v1}, Landroid/widget/PopupWindow;->setFocusable(Z)V

    iget-object v2, p0, LEZ1;->n:Landroid/view/View;

    iget-object v3, p0, LEZ1;->p:Landroid/view/ViewTreeObserver;

    const/4 v4, 0x0

    if-nez v3, :cond_1

    move v3, v1

    goto :goto_0

    :cond_1
    move v3, v4

    :goto_0
    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v5

    iput-object v5, p0, LEZ1;->p:Landroid/view/ViewTreeObserver;

    if-eqz v3, :cond_2

    iget-object v3, p0, LEZ1;->j:LEf;

    invoke-virtual {v5, v3}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    :cond_2
    iget-object v3, p0, LEZ1;->k:LE9;

    invoke-virtual {v2, v3}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iput-object v2, v0, LrP0;->o:Landroid/view/View;

    iget v2, p0, LEZ1;->t:I

    iput v2, v0, LrP0;->l:I

    iget-boolean v2, p0, LEZ1;->r:Z

    iget-object v3, p0, LEZ1;->b:Landroid/content/Context;

    iget-object v5, p0, LEZ1;->d:LmZ0;

    if-nez v2, :cond_3

    iget v2, p0, LEZ1;->f:I

    invoke-static {v5, v3, v2}, LAZ0;->n(Landroid/widget/ListAdapter;Landroid/content/Context;I)I

    move-result v2

    iput v2, p0, LEZ1;->s:I

    iput-boolean v1, p0, LEZ1;->r:Z

    :cond_3
    iget v1, p0, LEZ1;->s:I

    invoke-virtual {v0, v1}, LrP0;->q(I)V

    const/4 v1, 0x2

    iget-object v2, v0, LrP0;->z:Lxf;

    invoke-virtual {v2, v1}, Landroid/widget/PopupWindow;->setInputMethodMode(I)V

    iget-object v1, p0, LAZ0;->a:Landroid/graphics/Rect;

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    new-instance v6, Landroid/graphics/Rect;

    invoke-direct {v6, v1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    goto :goto_1

    :cond_4
    move-object v6, v2

    :goto_1
    iput-object v6, v0, LrP0;->x:Landroid/graphics/Rect;

    invoke-virtual {v0}, LrP0;->show()V

    iget-object v1, v0, LrP0;->c:LEX;

    invoke-virtual {v1, p0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    iget-boolean v6, p0, LEZ1;->u:Z

    if-eqz v6, :cond_6

    iget-object v6, p0, LEZ1;->c:LpZ0;

    iget-object v7, v6, LpZ0;->m:Ljava/lang/CharSequence;

    if-eqz v7, :cond_6

    invoke-static {v3}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v3

    const v7, 0x7f0d0012

    invoke-virtual {v3, v7, v1, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/FrameLayout;

    const v7, 0x1020016

    invoke-virtual {v3, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/TextView;

    if-eqz v7, :cond_5

    iget-object v6, v6, LpZ0;->m:Ljava/lang/CharSequence;

    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_5
    invoke-virtual {v3, v4}, Landroid/view/View;->setEnabled(Z)V

    invoke-virtual {v1, v3, v2, v4}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;Ljava/lang/Object;Z)V

    :cond_6
    invoke-virtual {v0, v5}, LrP0;->l(Landroid/widget/ListAdapter;)V

    invoke-virtual {v0}, LrP0;->show()V

    return-void

    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "StandardMenuPopup cannot be used without an anchor"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final t(Z)V
    .locals 0

    iput-boolean p1, p0, LEZ1;->u:Z

    return-void
.end method

.method public final u(I)V
    .locals 1

    iget-object v0, p0, LEZ1;->i:LGZ0;

    invoke-virtual {v0, p1}, LrP0;->h(I)V

    return-void
.end method
