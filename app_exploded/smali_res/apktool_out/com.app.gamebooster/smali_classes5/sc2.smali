.class public final Lsc2;
.super LK8;
.source "SourceFile"


# instance fields
.field public A:Z

.field public B:Z

.field public final C:Ljava/util/ArrayList;

.field public final D:LK82;

.field public final w:Lvc2;

.field public final x:Landroid/view/Window$Callback;

.field public final y:Lu62;

.field public z:Z


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/Toolbar;Ljava/lang/CharSequence;Ljf;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lsc2;->C:Ljava/util/ArrayList;

    new-instance v0, LK82;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, LK82;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lsc2;->D:LK82;

    new-instance v0, Lty2;

    invoke-direct {v0, p0}, Lty2;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lvc2;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Lvc2;-><init>(Landroidx/appcompat/widget/Toolbar;Z)V

    iput-object v1, p0, Lsc2;->w:Lvc2;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p3, p0, Lsc2;->x:Landroid/view/Window$Callback;

    iput-object p3, v1, Lvc2;->k:Landroid/view/Window$Callback;

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/Toolbar;->setOnMenuItemClickListener(Lqc2;)V

    iget-boolean p1, v1, Lvc2;->g:Z

    if-nez p1, :cond_0

    iput-object p2, v1, Lvc2;->h:Ljava/lang/CharSequence;

    iget p1, v1, Lvc2;->b:I

    and-int/lit8 p1, p1, 0x8

    if-eqz p1, :cond_0

    iget-object p1, v1, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1, p2}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    iget-boolean p3, v1, Lvc2;->g:Z

    if-eqz p3, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p1

    invoke-static {p1, p2}, Lxn2;->r(Landroid/view/View;Ljava/lang/CharSequence;)V

    :cond_0
    new-instance p1, Lu62;

    invoke-direct {p1, p0}, Lu62;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lsc2;->y:Lu62;

    return-void
.end method


# virtual methods
.method public final E()I
    .locals 1

    iget-object v0, p0, Lsc2;->w:Lvc2;

    iget v0, v0, Lvc2;->b:I

    return v0
.end method

.method public final G0()Landroid/view/Menu;
    .locals 4

    iget-boolean v0, p0, Lsc2;->A:Z

    iget-object v1, p0, Lsc2;->w:Lvc2;

    if-nez v0, :cond_1

    new-instance v0, LOp;

    const/16 v2, 0xa

    invoke-direct {v0, p0, v2}, LOp;-><init>(Ljava/lang/Object;I)V

    new-instance v2, Li62;

    invoke-direct {v2, p0}, Li62;-><init>(Ljava/lang/Object;)V

    iget-object v3, v1, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iput-object v0, v3, Landroidx/appcompat/widget/Toolbar;->N:LOp;

    iput-object v2, v3, Landroidx/appcompat/widget/Toolbar;->O:Li62;

    iget-object v3, v3, Landroidx/appcompat/widget/Toolbar;->a:Landroidx/appcompat/widget/ActionMenuView;

    if-eqz v3, :cond_0

    iput-object v0, v3, Landroidx/appcompat/widget/ActionMenuView;->u:LOp;

    iput-object v2, v3, Landroidx/appcompat/widget/ActionMenuView;->v:LnZ0;

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lsc2;->A:Z

    :cond_1
    iget-object v0, v1, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getMenu()Landroid/view/Menu;

    move-result-object v0

    return-object v0
.end method

.method public final O()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lsc2;->w:Lvc2;

    iget-object v0, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method

.method public final R()Z
    .locals 3

    iget-object v0, p0, Lsc2;->w:Lvc2;

    iget-object v1, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iget-object v2, p0, Lsc2;->D:LK82;

    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget-object v0, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v0, v2}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    const/4 v0, 0x1

    return v0
.end method

.method public final Y()V
    .locals 0

    return-void
.end method

.method public final Z()V
    .locals 2

    iget-object v0, p0, Lsc2;->w:Lvc2;

    iget-object v0, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iget-object v1, p0, Lsc2;->D:LK82;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final a0(ILandroid/view/KeyEvent;)Z
    .locals 4

    invoke-virtual {p0}, Lsc2;->G0()Landroid/view/Menu;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p2}, Landroid/view/KeyEvent;->getDeviceId()I

    move-result v2

    invoke-static {v2}, Landroid/view/KeyCharacterMap;->load(I)Landroid/view/KeyCharacterMap;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/KeyCharacterMap;->getKeyboardType()I

    move-result v2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_0

    goto :goto_0

    :cond_0
    move v3, v1

    :goto_0
    invoke-interface {v0, v3}, Landroid/view/Menu;->setQwertyMode(Z)V

    invoke-interface {v0, p1, p2, v1}, Landroid/view/Menu;->performShortcut(ILandroid/view/KeyEvent;I)Z

    move-result p1

    return p1

    :cond_1
    return v1
.end method

.method public final b0(Landroid/view/KeyEvent;)Z
    .locals 1

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    invoke-virtual {p0}, Lsc2;->c0()Z

    :cond_0
    return v0
.end method

.method public final c0()Z
    .locals 1

    iget-object v0, p0, Lsc2;->w:Lvc2;

    iget-object v0, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->u()Z

    move-result v0

    return v0
.end method

.method public final l0(Z)V
    .locals 0

    return-void
.end method

.method public final m0(Z)V
    .locals 3

    const/4 v0, 0x4

    if-eqz p1, :cond_0

    move p1, v0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v1, p0, Lsc2;->w:Lvc2;

    iget v2, v1, Lvc2;->b:I

    and-int/2addr p1, v0

    and-int/lit8 v0, v2, -0x5

    or-int/2addr p1, v0

    invoke-virtual {v1, p1}, Lvc2;->a(I)V

    return-void
.end method

.method public final o0(Landroid/graphics/drawable/Drawable;)V
    .locals 3

    iget-object v0, p0, Lsc2;->w:Lvc2;

    iput-object p1, v0, Lvc2;->f:Landroid/graphics/drawable/Drawable;

    iget-object v1, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iget v2, v0, Lvc2;->b:I

    and-int/lit8 v2, v2, 0x4

    if-eqz v2, :cond_1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, v0, Lvc2;->o:Landroid/graphics/drawable/Drawable;

    :goto_0
    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/Toolbar;->setNavigationIcon(Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_1
    const/4 p1, 0x0

    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/Toolbar;->setNavigationIcon(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public final r0(Z)V
    .locals 0

    return-void
.end method

.method public final t0(Ljava/lang/CharSequence;)V
    .locals 3

    const/4 v0, 0x1

    iget-object v1, p0, Lsc2;->w:Lvc2;

    iput-boolean v0, v1, Lvc2;->g:Z

    iget-object v0, v1, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iput-object p1, v1, Lvc2;->h:Ljava/lang/CharSequence;

    iget v2, v1, Lvc2;->b:I

    and-int/lit8 v2, v2, 0x8

    if-eqz v2, :cond_0

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    iget-boolean v1, v1, Lvc2;->g:Z

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p1}, Lxn2;->r(Landroid/view/View;Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public final v()Z
    .locals 1

    iget-object v0, p0, Lsc2;->w:Lvc2;

    iget-object v0, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iget-object v0, v0, Landroidx/appcompat/widget/Toolbar;->a:Landroidx/appcompat/widget/ActionMenuView;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/appcompat/widget/ActionMenuView;->t:LK3;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LK3;->l()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final v0(Ljava/lang/CharSequence;)V
    .locals 3

    iget-object v0, p0, Lsc2;->w:Lvc2;

    iget-boolean v1, v0, Lvc2;->g:Z

    if-nez v1, :cond_0

    iget-object v1, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iput-object p1, v0, Lvc2;->h:Ljava/lang/CharSequence;

    iget v2, v0, Lvc2;->b:I

    and-int/lit8 v2, v2, 0x8

    if-eqz v2, :cond_0

    invoke-virtual {v1, p1}, Landroidx/appcompat/widget/Toolbar;->setTitle(Ljava/lang/CharSequence;)V

    iget-boolean v0, v0, Lvc2;->g:Z

    if-eqz v0, :cond_0

    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p1}, Lxn2;->r(Landroid/view/View;Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public final w()Z
    .locals 2

    iget-object v0, p0, Lsc2;->w:Lvc2;

    iget-object v0, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    iget-object v0, v0, Landroidx/appcompat/widget/Toolbar;->M:Loc2;

    if-eqz v0, :cond_2

    iget-object v1, v0, Loc2;->b:LvZ0;

    if-eqz v1, :cond_2

    if-nez v0, :cond_0

    const/4 v1, 0x0

    :cond_0
    if-eqz v1, :cond_1

    invoke-virtual {v1}, LvZ0;->collapseActionView()Z

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public final z(Z)V
    .locals 1

    iget-boolean v0, p0, Lsc2;->B:Z

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean p1, p0, Lsc2;->B:Z

    iget-object p1, p0, Lsc2;->C:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-gtz v0, :cond_1

    :goto_0
    return-void

    :cond_1
    const/4 v0, 0x0

    invoke-static {v0, p1}, Lt92;->h(ILjava/util/ArrayList;)Ljava/lang/ClassCastException;

    move-result-object p1

    throw p1
.end method
