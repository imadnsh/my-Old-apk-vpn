.class public LmB;
.super Landroid/app/Dialog;
.source "SourceFile"

# interfaces
.implements LXN0;
.implements LVd1;
.implements LHL1;


# instance fields
.field public a:LZN0;

.field public final b:LFL1;

.field public final c:LUd1;


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    new-instance p1, LGL1;

    new-instance p2, LfG;

    const/16 v0, 0x1d

    invoke-direct {p2, p0, v0}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p1, p0, p2}, LGL1;-><init>(LHL1;LfG;)V

    new-instance p2, LFL1;

    invoke-direct {p2, p1}, LFL1;-><init>(LGL1;)V

    iput-object p2, p0, LmB;->b:LFL1;

    new-instance p1, LUd1;

    new-instance p2, Lk5;

    const/16 v0, 0x11

    invoke-direct {p2, p0, v0}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p1, p2}, LUd1;-><init>(Ljava/lang/Runnable;)V

    iput-object p1, p0, LmB;->c:LUd1;

    return-void
.end method

.method public static a(LmB;)V
    .locals 0

    invoke-super {p0}, Landroid/app/Dialog;->onBackPressed()V

    return-void
.end method


# virtual methods
.method public addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LmB;->b()V

    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public final b()V
    .locals 3

    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const-string v1, "window!!.decorView"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p0}, LYo2;->g(Landroid/view/View;LXN0;)V

    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const v2, 0x7f0a035d

    invoke-virtual {v0, v2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p0}, LZo2;->c(Landroid/view/View;LHL1;)V

    return-void
.end method

.method public final getLifecycle()LHN0;
    .locals 2

    iget-object v0, p0, LmB;->a:LZN0;

    if-nez v0, :cond_0

    new-instance v0, LZN0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LZN0;-><init>(LXN0;Z)V

    iput-object v0, p0, LmB;->a:LZN0;

    :cond_0
    return-object v0
.end method

.method public final getOnBackPressedDispatcher()LUd1;
    .locals 1

    iget-object v0, p0, LmB;->c:LUd1;

    return-object v0
.end method

.method public final getSavedStateRegistry()LEL1;
    .locals 1

    iget-object v0, p0, LmB;->b:LFL1;

    iget-object v0, v0, LFL1;->b:LEL1;

    return-object v0
.end method

.method public final onBackPressed()V
    .locals 1

    iget-object v0, p0, LmB;->c:LUd1;

    invoke-virtual {v0}, LUd1;->d()V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-super {p0, p1}, Landroid/app/Dialog;->onCreate(Landroid/os/Bundle;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_0

    invoke-static {p0}, LR2;->m(LmB;)Landroid/window/OnBackInvokedDispatcher;

    move-result-object v0

    const-string v1, "onBackInvokedDispatcher"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, LmB;->c:LUd1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v0, v1, LUd1;->e:Landroid/window/OnBackInvokedDispatcher;

    iget-boolean v0, v1, LUd1;->g:Z

    invoke-virtual {v1, v0}, LUd1;->e(Z)V

    :cond_0
    iget-object v0, p0, LmB;->b:LFL1;

    invoke-virtual {v0, p1}, LFL1;->a(Landroid/os/Bundle;)V

    iget-object p1, p0, LmB;->a:LZN0;

    if-nez p1, :cond_1

    new-instance p1, LZN0;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LZN0;-><init>(LXN0;Z)V

    iput-object p1, p0, LmB;->a:LZN0;

    :cond_1
    sget-object v0, LEN0;->ON_CREATE:LEN0;

    invoke-virtual {p1, v0}, LZN0;->e(LEN0;)V

    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Bundle;
    .locals 2

    invoke-super {p0}, Landroid/app/Dialog;->onSaveInstanceState()Landroid/os/Bundle;

    move-result-object v0

    const-string v1, "super.onSaveInstanceState()"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, LmB;->b:LFL1;

    invoke-virtual {v1, v0}, LFL1;->b(Landroid/os/Bundle;)V

    return-object v0
.end method

.method public final onStart()V
    .locals 2

    invoke-super {p0}, Landroid/app/Dialog;->onStart()V

    iget-object v0, p0, LmB;->a:LZN0;

    if-nez v0, :cond_0

    new-instance v0, LZN0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LZN0;-><init>(LXN0;Z)V

    iput-object v0, p0, LmB;->a:LZN0;

    :cond_0
    sget-object v1, LEN0;->ON_RESUME:LEN0;

    invoke-virtual {v0, v1}, LZN0;->e(LEN0;)V

    return-void
.end method

.method public onStop()V
    .locals 2

    iget-object v0, p0, LmB;->a:LZN0;

    if-nez v0, :cond_0

    new-instance v0, LZN0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LZN0;-><init>(LXN0;Z)V

    iput-object v0, p0, LmB;->a:LZN0;

    :cond_0
    sget-object v1, LEN0;->ON_DESTROY:LEN0;

    invoke-virtual {v0, v1}, LZN0;->e(LEN0;)V

    const/4 v0, 0x0

    iput-object v0, p0, LmB;->a:LZN0;

    invoke-super {p0}, Landroid/app/Dialog;->onStop()V

    return-void
.end method

.method public setContentView(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LmB;->b()V

    .line 2
    invoke-super {p0, p1}, Landroid/app/Dialog;->setContentView(I)V

    return-void
.end method

.method public setContentView(Landroid/view/View;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, LmB;->b()V

    .line 4
    invoke-super {p0, p1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    return-void
.end method

.method public setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p0}, LmB;->b()V

    .line 6
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method
