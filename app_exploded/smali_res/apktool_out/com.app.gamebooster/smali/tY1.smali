.class public final LtY1;
.super LhJ1;
.source "SourceFile"


# instance fields
.field public c:Landroid/window/SplashScreenView;


# virtual methods
.method public final d()V
    .locals 0

    return-void
.end method

.method public final i()Landroid/view/ViewGroup;
    .locals 1

    iget-object v0, p0, LtY1;->c:Landroid/window/SplashScreenView;

    if-eqz v0, :cond_0

    check-cast v0, Landroid/view/ViewGroup;

    return-object v0

    :cond_0
    const-string v0, "platformView"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final k()V
    .locals 3

    iget-object v0, p0, LhJ1;->a:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/MainActivity;

    iget-object v1, p0, LtY1;->c:Landroid/window/SplashScreenView;

    if-eqz v1, :cond_1

    invoke-static {v1}, LLo1;->A(Landroid/window/SplashScreenView;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x21

    if-ge v1, v2, :cond_0

    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const-string v2, "activity.theme"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const-string v2, "activity.window.decorView"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Landroid/util/TypedValue;

    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    invoke-static {v1, v0, v2}, LK8;->p(Landroid/content/res/Resources$Theme;Landroid/view/View;Landroid/util/TypedValue;)V

    :cond_0
    return-void

    :cond_1
    const-string v0, "platformView"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method
