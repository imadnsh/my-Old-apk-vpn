.class public final Ljf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Window$Callback;


# instance fields
.field public final a:Landroid/view/Window$Callback;

.field public b:Lu62;

.field public c:Z

.field public d:Z

.field public e:Z

.field public final synthetic f:Lof;


# direct methods
.method public constructor <init>(Lof;Landroid/view/Window$Callback;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljf;->f:Lof;

    if-eqz p2, :cond_0

    iput-object p2, p0, Ljf;->a:Landroid/view/Window$Callback;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Window callback may not be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a(Landroid/view/Window$Callback;)V
    .locals 2

    const/4 v0, 0x1

    const/4 v1, 0x0

    :try_start_0
    iput-boolean v0, p0, Ljf;->c:Z

    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v1, p0, Ljf;->c:Z

    return-void

    :catchall_0
    move-exception p1

    iput-boolean v1, p0, Ljf;->c:Z

    throw p1
.end method

.method public final b(ILandroid/view/Menu;)Z
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public final c(ILandroid/view/Menu;)V
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    return-void
.end method

.method public final d(Ljava/util/List;Landroid/view/Menu;I)V
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-static {v0, p1, p2, p3}, Lct2;->a(Landroid/view/Window$Callback;Ljava/util/List;Landroid/view/Menu;I)V

    return-void
.end method

.method public final dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    iget-boolean v0, p0, Ljf;->d:Z

    iget-object v1, p0, Ljf;->a:Landroid/view/Window$Callback;

    if-eqz v0, :cond_0

    invoke-interface {v1, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1

    :cond_0
    iget-object v0, p0, Ljf;->f:Lof;

    invoke-virtual {v0, p1}, Lof;->v(Landroid/view/KeyEvent;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-interface {v1, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z
    .locals 5

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_3

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    iget-object v2, p0, Ljf;->f:Lof;

    invoke-virtual {v2}, Lof;->B()V

    iget-object v3, v2, Lof;->o:LK8;

    if-eqz v3, :cond_0

    invoke-virtual {v3, v0, p1}, LK8;->a0(ILandroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v2, Lof;->N:Lnf;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v3

    invoke-virtual {v2, v0, v3, p1}, Lof;->G(Lnf;ILandroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, v2, Lof;->N:Lnf;

    if-eqz p1, :cond_3

    iput-boolean v1, p1, Lnf;->l:Z

    return v1

    :cond_1
    iget-object v0, v2, Lof;->N:Lnf;

    const/4 v3, 0x0

    if-nez v0, :cond_2

    invoke-virtual {v2, v3}, Lof;->A(I)Lnf;

    move-result-object v0

    invoke-virtual {v2, v0, p1}, Lof;->H(Lnf;Landroid/view/KeyEvent;)Z

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v4

    invoke-virtual {v2, v0, v4, p1}, Lof;->G(Lnf;ILandroid/view/KeyEvent;)Z

    move-result p1

    iput-boolean v3, v0, Lnf;->k:Z

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    return v3

    :cond_3
    :goto_0
    return v1
.end method

.method public final dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z

    move-result p1

    return p1
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final dispatchTrackballEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchTrackballEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final onActionModeFinished(Landroid/view/ActionMode;)V
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onActionModeFinished(Landroid/view/ActionMode;)V

    return-void
.end method

.method public final onActionModeStarted(Landroid/view/ActionMode;)V
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onActionModeStarted(Landroid/view/ActionMode;)V

    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0}, Landroid/view/Window$Callback;->onAttachedToWindow()V

    return-void
.end method

.method public final onContentChanged()V
    .locals 1

    iget-boolean v0, p0, Ljf;->c:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0}, Landroid/view/Window$Callback;->onContentChanged()V

    :cond_0
    return-void
.end method

.method public final onCreatePanelMenu(ILandroid/view/Menu;)Z
    .locals 1

    if-nez p1, :cond_0

    instance-of v0, p2, LpZ0;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public final onCreatePanelView(I)Landroid/view/View;
    .locals 2

    iget-object v0, p0, Ljf;->b:Lu62;

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    new-instance v1, Landroid/view/View;

    iget-object v0, v0, Lu62;->a:Ljava/lang/Object;

    check-cast v0, Lsc2;

    iget-object v0, v0, Lsc2;->w:Lvc2;

    iget-object v0, v0, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {v1, v0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    return-object v1

    :cond_1
    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onCreatePanelView(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0}, Landroid/view/Window$Callback;->onDetachedFromWindow()V

    return-void
.end method

.method public final onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method

.method public final onMenuOpened(ILandroid/view/Menu;)Z
    .locals 2

    invoke-virtual {p0, p1, p2}, Ljf;->b(ILandroid/view/Menu;)Z

    const/16 p2, 0x6c

    const/4 v0, 0x1

    iget-object v1, p0, Ljf;->f:Lof;

    if-ne p1, p2, :cond_0

    invoke-virtual {v1}, Lof;->B()V

    iget-object p1, v1, Lof;->o:LK8;

    if-eqz p1, :cond_1

    invoke-virtual {p1, v0}, LK8;->z(Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    :goto_0
    return v0
.end method

.method public final onPanelClosed(ILandroid/view/Menu;)V
    .locals 2

    iget-boolean v0, p0, Ljf;->e:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Ljf;->c(ILandroid/view/Menu;)V

    const/16 p2, 0x6c

    iget-object v0, p0, Ljf;->f:Lof;

    const/4 v1, 0x0

    if-ne p1, p2, :cond_1

    invoke-virtual {v0}, Lof;->B()V

    iget-object p1, v0, Lof;->o:LK8;

    if-eqz p1, :cond_2

    invoke-virtual {p1, v1}, LK8;->z(Z)V

    return-void

    :cond_1
    if-nez p1, :cond_2

    invoke-virtual {v0, p1}, Lof;->A(I)Lnf;

    move-result-object p1

    iget-boolean p2, p1, Lnf;->m:Z

    if-eqz p2, :cond_2

    invoke-virtual {v0, p1, v1}, Lof;->t(Lnf;Z)V

    :cond_2
    return-void
.end method

.method public final onPointerCaptureChanged(Z)V
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-static {v0, p1}, Ldt2;->a(Landroid/view/Window$Callback;Z)V

    return-void
.end method

.method public final onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z
    .locals 5

    instance-of v0, p3, LpZ0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LpZ0;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-nez p1, :cond_1

    if-nez v0, :cond_1

    return v1

    :cond_1
    const/4 v2, 0x1

    if-eqz v0, :cond_2

    iput-boolean v2, v0, LpZ0;->x:Z

    :cond_2
    iget-object v3, p0, Ljf;->b:Lu62;

    if-eqz v3, :cond_3

    if-nez p1, :cond_3

    iget-object v3, v3, Lu62;->a:Ljava/lang/Object;

    check-cast v3, Lsc2;

    iget-boolean v4, v3, Lsc2;->z:Z

    if-nez v4, :cond_3

    iget-object v4, v3, Lsc2;->w:Lvc2;

    iput-boolean v2, v4, Lvc2;->l:Z

    iput-boolean v2, v3, Lsc2;->z:Z

    :cond_3
    iget-object v2, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v2, p1, p2, p3}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result p1

    if-eqz v0, :cond_4

    iput-boolean v1, v0, LpZ0;->x:Z

    :cond_4
    return p1
.end method

.method public final onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
    .locals 2

    iget-object v0, p0, Ljf;->f:Lof;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lof;->A(I)Lnf;

    move-result-object v0

    iget-object v0, v0, Lnf;->h:LpZ0;

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, v0, p3}, Ljf;->d(Ljava/util/List;Landroid/view/Menu;I)V

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Ljf;->d(Ljava/util/List;Landroid/view/Menu;I)V

    return-void
.end method

.method public final onSearchRequested()Z
    .locals 1

    .line 2
    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0}, Landroid/view/Window$Callback;->onSearchRequested()Z

    move-result v0

    return v0
.end method

.method public final onSearchRequested(Landroid/view/SearchEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-static {v0, p1}, Lbt2;->a(Landroid/view/Window$Callback;Landroid/view/SearchEvent;)Z

    move-result p1

    return p1
.end method

.method public final onWindowAttributesChanged(Landroid/view/WindowManager$LayoutParams;)V
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onWindowAttributesChanged(Landroid/view/WindowManager$LayoutParams;)V

    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 1

    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onWindowFocusChanged(Z)V

    return-void
.end method

.method public final onWindowStartingActionMode(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode;
    .locals 0

    .line 82
    const/4 p1, 0x0

    return-object p1
.end method

.method public final onWindowStartingActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
    .locals 8

    .line 1
    iget-object v0, p0, Ljf;->f:Lof;

    iget-boolean v1, v0, Lof;->z:Z

    if-eqz v1, :cond_11

    if-eqz p2, :cond_0

    goto/16 :goto_5

    .line 2
    :cond_0
    new-instance p2, LRQ1;

    iget-object v1, v0, Lof;->k:Landroid/content/Context;

    invoke-direct {p2, v1, p1}, LRQ1;-><init>(Landroid/content/Context;Landroid/view/ActionMode$Callback;)V

    .line 3
    iget-object p1, v0, Lof;->u:LO3;

    if-eqz p1, :cond_1

    .line 4
    invoke-virtual {p1}, LO3;->b()V

    .line 5
    :cond_1
    new-instance p1, LbA2;

    const/4 v2, 0x0

    invoke-direct {p1, v2, v0, p2}, LbA2;-><init>(ZLjava/lang/Object;Ljava/lang/Object;)V

    .line 6
    invoke-virtual {v0}, Lof;->B()V

    .line 7
    iget-object v3, v0, Lof;->o:LK8;

    if-eqz v3, :cond_2

    .line 8
    invoke-virtual {v3, p1}, LK8;->y0(LbA2;)LO3;

    move-result-object v3

    iput-object v3, v0, Lof;->u:LO3;

    .line 9
    :cond_2
    iget-object v3, v0, Lof;->u:LO3;

    const/4 v4, 0x0

    if-nez v3, :cond_f

    .line 10
    iget-object v3, v0, Lof;->y:LKo2;

    if-eqz v3, :cond_3

    .line 11
    invoke-virtual {v3}, LKo2;->b()V

    .line 12
    :cond_3
    iget-object v3, v0, Lof;->u:LO3;

    if-eqz v3, :cond_4

    .line 13
    invoke-virtual {v3}, LO3;->b()V

    .line 14
    :cond_4
    iget-object v3, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    const/4 v5, 0x1

    if-nez v3, :cond_9

    .line 15
    iget-boolean v3, v0, Lof;->J:Z

    if-eqz v3, :cond_6

    .line 16
    new-instance v3, Landroid/util/TypedValue;

    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 17
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v6

    const v7, 0x7f04000b

    .line 18
    invoke-virtual {v6, v7, v3, v5}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 19
    iget v7, v3, Landroid/util/TypedValue;->resourceId:I

    if-eqz v7, :cond_5

    .line 20
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    move-result-object v7

    .line 21
    invoke-virtual {v7, v6}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 22
    iget v6, v3, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {v7, v6, v5}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 23
    new-instance v6, LvF;

    invoke-direct {v6, v1, v2}, LvF;-><init>(Landroid/content/Context;I)V

    .line 24
    invoke-virtual {v6}, LvF;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    invoke-virtual {v1, v7}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    move-object v1, v6

    .line 25
    :cond_5
    new-instance v6, Landroidx/appcompat/widget/ActionBarContextView;

    .line 26
    invoke-direct {v6, v1, v4}, Landroidx/appcompat/widget/ActionBarContextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 27
    iput-object v6, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    .line 28
    new-instance v6, Landroid/widget/PopupWindow;

    const v7, 0x7f04001a

    invoke-direct {v6, v1, v4, v7}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    iput-object v6, v0, Lof;->w:Landroid/widget/PopupWindow;

    const/4 v7, 0x2

    .line 29
    invoke-virtual {v6, v7}, Landroid/widget/PopupWindow;->setWindowLayoutType(I)V

    .line 30
    iget-object v6, v0, Lof;->w:Landroid/widget/PopupWindow;

    iget-object v7, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v6, v7}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    .line 31
    iget-object v6, v0, Lof;->w:Landroid/widget/PopupWindow;

    const/4 v7, -0x1

    invoke-virtual {v6, v7}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 32
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v6

    const v7, 0x7f040005

    invoke-virtual {v6, v7, v3, v5}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 33
    iget v3, v3, Landroid/util/TypedValue;->data:I

    .line 34
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    .line 35
    invoke-static {v3, v1}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    move-result v1

    .line 36
    iget-object v3, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v3, v1}, Landroidx/appcompat/widget/ActionBarContextView;->setContentHeight(I)V

    .line 37
    iget-object v1, v0, Lof;->w:Landroid/widget/PopupWindow;

    const/4 v3, -0x2

    invoke-virtual {v1, v3}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 38
    new-instance v1, Lcf;

    invoke-direct {v1, v0, v5}, Lcf;-><init>(Lof;I)V

    iput-object v1, v0, Lof;->x:Lcf;

    goto :goto_2

    .line 39
    :cond_6
    iget-object v3, v0, Lof;->B:Landroid/view/ViewGroup;

    const v6, 0x7f0a0050

    invoke-virtual {v3, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroidx/appcompat/widget/ViewStubCompat;

    if-eqz v3, :cond_9

    .line 40
    invoke-virtual {v0}, Lof;->B()V

    .line 41
    iget-object v6, v0, Lof;->o:LK8;

    if-eqz v6, :cond_7

    .line 42
    invoke-virtual {v6}, LK8;->O()Landroid/content/Context;

    move-result-object v6

    goto :goto_0

    :cond_7
    move-object v6, v4

    :goto_0
    if-nez v6, :cond_8

    goto :goto_1

    :cond_8
    move-object v1, v6

    .line 43
    :goto_1
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    invoke-virtual {v3, v1}, Landroidx/appcompat/widget/ViewStubCompat;->setLayoutInflater(Landroid/view/LayoutInflater;)V

    .line 44
    invoke-virtual {v3}, Landroidx/appcompat/widget/ViewStubCompat;->a()Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroidx/appcompat/widget/ActionBarContextView;

    iput-object v1, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    .line 45
    :cond_9
    :goto_2
    iget-object v1, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    if-eqz v1, :cond_e

    .line 46
    iget-object v1, v0, Lof;->y:LKo2;

    if-eqz v1, :cond_a

    .line 47
    invoke-virtual {v1}, LKo2;->b()V

    .line 48
    :cond_a
    iget-object v1, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v1}, Landroidx/appcompat/widget/ActionBarContextView;->e()V

    .line 49
    new-instance v1, LyZ1;

    iget-object v3, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    iget-object v6, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    .line 50
    invoke-direct {v1}, LO3;-><init>()V

    .line 51
    iput-object v3, v1, LyZ1;->d:Landroid/content/Context;

    .line 52
    iput-object v6, v1, LyZ1;->e:Landroidx/appcompat/widget/ActionBarContextView;

    .line 53
    iput-object p1, v1, LyZ1;->f:LbA2;

    .line 54
    new-instance v3, LpZ0;

    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-direct {v3, v6}, LpZ0;-><init>(Landroid/content/Context;)V

    .line 55
    iput v5, v3, LpZ0;->l:I

    .line 56
    iput-object v3, v1, LyZ1;->i:LpZ0;

    .line 57
    iput-object v1, v3, LpZ0;->e:LnZ0;

    .line 58
    iget-object p1, p1, LbA2;->a:Ljava/lang/Object;

    check-cast p1, LRQ1;

    .line 59
    invoke-virtual {p1, v1, v3}, LRQ1;->r(LO3;Landroid/view/Menu;)Z

    move-result p1

    if-eqz p1, :cond_d

    .line 60
    invoke-virtual {v1}, LyZ1;->k()V

    .line 61
    iget-object p1, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v1}, Landroidx/appcompat/widget/ActionBarContextView;->c(LO3;)V

    .line 62
    iput-object v1, v0, Lof;->u:LO3;

    .line 63
    iget-boolean p1, v0, Lof;->A:Z

    const/high16 v1, 0x3f800000    # 1.0f

    if-eqz p1, :cond_b

    iget-object p1, v0, Lof;->B:Landroid/view/ViewGroup;

    if-eqz p1, :cond_b

    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    move-result p1

    if-eqz p1, :cond_b

    .line 64
    iget-object p1, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    const/4 v2, 0x0

    invoke-virtual {p1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 65
    iget-object p1, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-static {p1}, Lxn2;->b(Landroid/view/View;)LKo2;

    move-result-object p1

    invoke-virtual {p1, v1}, LKo2;->a(F)V

    iput-object p1, v0, Lof;->y:LKo2;

    .line 66
    new-instance v1, Ldf;

    invoke-direct {v1, v0, v5}, Ldf;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v1}, LKo2;->d(LMo2;)V

    goto :goto_3

    .line 67
    :cond_b
    iget-object p1, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v1}, Landroid/view/View;->setAlpha(F)V

    .line 68
    iget-object p1, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v2}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    .line 69
    iget-object p1, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of p1, p1, Landroid/view/View;

    if-eqz p1, :cond_c

    .line 70
    iget-object p1, v0, Lof;->v:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    .line 71
    invoke-static {p1}, Lnn2;->c(Landroid/view/View;)V

    .line 72
    :cond_c
    :goto_3
    iget-object p1, v0, Lof;->w:Landroid/widget/PopupWindow;

    if-eqz p1, :cond_e

    .line 73
    iget-object p1, v0, Lof;->l:Landroid/view/Window;

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    iget-object v1, v0, Lof;->x:Lcf;

    invoke-virtual {p1, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_4

    .line 74
    :cond_d
    iput-object v4, v0, Lof;->u:LO3;

    .line 75
    :cond_e
    :goto_4
    invoke-virtual {v0}, Lof;->J()V

    .line 76
    iget-object p1, v0, Lof;->u:LO3;

    .line 77
    iput-object p1, v0, Lof;->u:LO3;

    .line 78
    :cond_f
    invoke-virtual {v0}, Lof;->J()V

    .line 79
    iget-object p1, v0, Lof;->u:LO3;

    if-eqz p1, :cond_10

    .line 80
    invoke-virtual {p2, p1}, LRQ1;->e(LO3;)Lq32;

    move-result-object p1

    return-object p1

    :cond_10
    return-object v4

    .line 81
    :cond_11
    :goto_5
    iget-object v0, p0, Ljf;->a:Landroid/view/Window$Callback;

    invoke-static {v0, p1, p2}, Lbt2;->b(Landroid/view/Window$Callback;Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    move-result-object p1

    return-object p1
.end method
