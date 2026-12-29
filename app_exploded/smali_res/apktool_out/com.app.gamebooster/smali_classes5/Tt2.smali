.class public LTt2;
.super LVt2;
.source "SourceFile"


# instance fields
.field public final a:Landroid/view/WindowInsetsController;

.field public final b:LzX1;

.field public final c:Landroid/view/Window;


# direct methods
.method public constructor <init>(Landroid/view/Window;LzX1;)V
    .locals 1

    .line 4
    invoke-static {p1}, Lwt2;->h(Landroid/view/Window;)Landroid/view/WindowInsetsController;

    move-result-object v0

    invoke-direct {p0, v0, p2}, LTt2;-><init>(Landroid/view/WindowInsetsController;LzX1;)V

    .line 5
    iput-object p1, p0, LTt2;->c:Landroid/view/Window;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsetsController;LzX1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    .line 3
    iput-object p2, p0, LTt2;->b:LzX1;

    return-void
.end method


# virtual methods
.method public final c(Landroid/view/animation/LinearInterpolator;Landroid/os/CancellationSignal;LiG0;)V
    .locals 1

    new-instance v0, LSt2;

    invoke-direct {v0, p3}, LSt2;-><init>(LiG0;)V

    iget-object p3, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    invoke-static {p3, p1, p2, v0}, Lwt2;->o(Landroid/view/WindowInsetsController;Landroid/view/animation/Interpolator;Landroid/os/CancellationSignal;LSt2;)V

    return-void
.end method

.method public final i(I)V
    .locals 1

    and-int/lit8 v0, p1, 0x8

    if-eqz v0, :cond_0

    iget-object v0, p0, LTt2;->b:LzX1;

    iget-object v0, v0, LzX1;->a:Ljava/lang/Object;

    check-cast v0, LT41;

    invoke-virtual {v0}, LT41;->r()V

    :cond_0
    iget-object v0, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    and-int/lit8 p1, p1, -0x9

    invoke-static {v0, p1}, LwX1;->z(Landroid/view/WindowInsetsController;I)V

    return-void
.end method

.method public k()Z
    .locals 1

    iget-object v0, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    invoke-static {v0}, Lwt2;->B(Landroid/view/WindowInsetsController;)V

    iget-object v0, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    invoke-static {v0}, Lwt2;->c(Landroid/view/WindowInsetsController;)I

    move-result v0

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final l(Z)V
    .locals 2

    iget-object v0, p0, LTt2;->c:Landroid/view/Window;

    const/16 v1, 0x10

    if-eqz p1, :cond_1

    if-eqz v0, :cond_0

    invoke-virtual {p0, v1}, LTt2;->p(I)V

    :cond_0
    iget-object p1, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    invoke-static {p1}, Lwt2;->x(Landroid/view/WindowInsetsController;)V

    return-void

    :cond_1
    if-eqz v0, :cond_2

    invoke-virtual {p0, v1}, LTt2;->q(I)V

    :cond_2
    iget-object p1, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    invoke-static {p1}, Lwt2;->z(Landroid/view/WindowInsetsController;)V

    return-void
.end method

.method public final m(Z)V
    .locals 2

    const/16 v0, 0x2000

    iget-object v1, p0, LTt2;->c:Landroid/view/Window;

    if-eqz p1, :cond_1

    if-eqz v1, :cond_0

    invoke-virtual {p0, v0}, LTt2;->p(I)V

    :cond_0
    iget-object p1, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    invoke-static {p1}, Lwt2;->t(Landroid/view/WindowInsetsController;)V

    return-void

    :cond_1
    if-eqz v1, :cond_2

    invoke-virtual {p0, v0}, LTt2;->q(I)V

    :cond_2
    iget-object p1, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    invoke-static {p1}, Lwt2;->v(Landroid/view/WindowInsetsController;)V

    return-void
.end method

.method public n()V
    .locals 3

    iget-object v0, p0, LTt2;->c:Landroid/view/Window;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const v1, 0x1538b9a6

    const/4 v2, 0x2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    const/16 v0, 0x800

    invoke-virtual {p0, v0}, LTt2;->q(I)V

    const/16 v0, 0x1000

    invoke-virtual {p0, v0}, LTt2;->p(I)V

    return-void

    :cond_0
    iget-object v0, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    invoke-static {v0}, Lwt2;->n(Landroid/view/WindowInsetsController;)V

    return-void
.end method

.method public final o(I)V
    .locals 1

    and-int/lit8 v0, p1, 0x8

    if-eqz v0, :cond_0

    iget-object v0, p0, LTt2;->b:LzX1;

    iget-object v0, v0, LzX1;->a:Ljava/lang/Object;

    check-cast v0, LT41;

    invoke-virtual {v0}, LT41;->B()V

    :cond_0
    iget-object v0, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    and-int/lit8 p1, p1, -0x9

    invoke-static {v0, p1}, LwX1;->t(Landroid/view/WindowInsetsController;I)V

    return-void
.end method

.method public final p(I)V
    .locals 2

    iget-object v0, p0, LTt2;->c:Landroid/view/Window;

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v1

    or-int/2addr p1, v1

    invoke-virtual {v0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    return-void
.end method

.method public final q(I)V
    .locals 2

    iget-object v0, p0, LTt2;->c:Landroid/view/Window;

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v1

    not-int p1, p1

    and-int/2addr p1, v1

    invoke-virtual {v0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    return-void
.end method
