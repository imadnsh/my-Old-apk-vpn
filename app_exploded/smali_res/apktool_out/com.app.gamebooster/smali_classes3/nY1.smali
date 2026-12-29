.class public final LnY1;
.super LjG0;
.source "SourceFile"


# instance fields
.field public g:Z

.field public final h:LmY1;


# direct methods
.method public constructor <init>(Lcom/app/gamebooster/MainActivity;)V
    .locals 1

    invoke-direct {p0, p1}, LjG0;-><init>(Lcom/app/gamebooster/MainActivity;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LnY1;->g:Z

    new-instance v0, LmY1;

    invoke-direct {v0, p0, p1}, LmY1;-><init>(LnY1;Lcom/app/gamebooster/MainActivity;)V

    iput-object v0, p0, LnY1;->h:LmY1;

    return-void
.end method


# virtual methods
.method public final D(LqU1;)V
    .locals 2

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/MainActivity;

    invoke-static {v0}, LLo1;->r(Lcom/app/gamebooster/MainActivity;)Landroid/window/SplashScreen;

    move-result-object v0

    new-instance v1, LlY1;

    invoke-direct {v1, p0, p1}, LlY1;-><init>(LnY1;LqU1;)V

    invoke-static {v0, v1}, LLo1;->z(Landroid/window/SplashScreen;LlY1;)V

    return-void
.end method

.method public final w()V
    .locals 3

    iget-object v0, p0, LjG0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/MainActivity;

    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const-string v2, "activity.theme"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Landroid/util/TypedValue;

    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0, v1, v2}, LjG0;->E(Landroid/content/res/Resources$Theme;Landroid/util/TypedValue;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x21

    if-ge v1, v2, :cond_0

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/ViewGroup;

    iget-object v1, p0, LnY1;->h:LmY1;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setOnHierarchyChangeListener(Landroid/view/ViewGroup$OnHierarchyChangeListener;)V

    :cond_0
    return-void
.end method
