.class public final synthetic LlY1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/SplashScreen$OnExitAnimationListener;


# instance fields
.field public final synthetic a:LnY1;

.field public final synthetic b:LqU1;


# direct methods
.method public synthetic constructor <init>(LnY1;LqU1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlY1;->a:LnY1;

    iput-object p2, p0, LlY1;->b:LqU1;

    return-void
.end method


# virtual methods
.method public final onSplashScreenExit(Landroid/window/SplashScreenView;)V
    .locals 8

    iget-object v0, p0, LlY1;->a:LnY1;

    iget-object v1, p0, LlY1;->b:LqU1;

    iget-object v2, v0, LjG0;->b:Ljava/lang/Object;

    check-cast v2, Lcom/app/gamebooster/MainActivity;

    const-string v3, "splashScreenView"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x21

    if-ge v3, v4, :cond_4

    new-instance v3, Landroid/util/TypedValue;

    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v4

    invoke-virtual {v2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v5

    const v6, 0x1010451

    const/4 v7, 0x1

    invoke-virtual {v4, v6, v3, v7}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v6

    if-eqz v6, :cond_0

    iget v6, v3, Landroid/util/TypedValue;->data:I

    invoke-virtual {v5, v6}, Landroid/view/Window;->setStatusBarColor(I)V

    :cond_0
    const v6, 0x1010452

    invoke-virtual {v4, v6, v3, v7}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v6

    if-eqz v6, :cond_1

    iget v6, v3, Landroid/util/TypedValue;->data:I

    invoke-virtual {v5, v6}, Landroid/view/Window;->setNavigationBarColor(I)V

    :cond_1
    const v6, 0x1010450

    invoke-virtual {v4, v6, v3, v7}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v6

    if-eqz v6, :cond_3

    iget v6, v3, Landroid/util/TypedValue;->data:I

    const/high16 v7, -0x80000000

    if-eqz v6, :cond_2

    invoke-virtual {v5, v7}, Landroid/view/Window;->addFlags(I)V

    goto :goto_0

    :cond_2
    invoke-virtual {v5, v7}, Landroid/view/Window;->clearFlags(I)V

    :cond_3
    :goto_0
    invoke-virtual {v5}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v6

    const-string v7, "null cannot be cast to non-null type android.view.ViewGroup"

    invoke-static {v6, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Landroid/view/ViewGroup;

    invoke-static {v4, v6, v3}, LK8;->p(Landroid/content/res/Resources$Theme;Landroid/view/View;Landroid/util/TypedValue;)V

    const/4 v3, 0x0

    invoke-virtual {v6, v3}, Landroid/view/ViewGroup;->setOnHierarchyChangeListener(Landroid/view/ViewGroup$OnHierarchyChangeListener;)V

    iget-boolean v0, v0, LnY1;->g:Z

    invoke-static {v5, v0}, LwX1;->p(Landroid/view/Window;Z)V

    :cond_4
    new-instance v0, LQU1;

    invoke-direct {v0, v2}, LQU1;-><init>(Lcom/app/gamebooster/MainActivity;)V

    iget-object v2, v0, LQU1;->a:Ljava/lang/Object;

    check-cast v2, LhJ1;

    const-string v3, "null cannot be cast to non-null type androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl31"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LtY1;

    iput-object p1, v2, LtY1;->c:Landroid/window/SplashScreenView;

    invoke-virtual {v1, v0}, LqU1;->c(LQU1;)V

    return-void
.end method
