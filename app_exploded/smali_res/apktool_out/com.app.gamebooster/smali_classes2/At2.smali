.class public LAt2;
.super LEt2;
.source "SourceFile"


# instance fields
.field public final c:Landroid/view/WindowInsets$Builder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LEt2;-><init>()V

    .line 2
    invoke-static {}, LBB1;->m()Landroid/view/WindowInsets$Builder;

    move-result-object v0

    iput-object v0, p0, LAt2;->c:Landroid/view/WindowInsets$Builder;

    return-void
.end method

.method public constructor <init>(LQt2;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LEt2;-><init>(LQt2;)V

    .line 4
    invoke-virtual {p1}, LQt2;->f()Landroid/view/WindowInsets;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 5
    invoke-static {p1}, Lzt2;->f(Landroid/view/WindowInsets;)Landroid/view/WindowInsets$Builder;

    move-result-object p1

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, LBB1;->m()Landroid/view/WindowInsets$Builder;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LAt2;->c:Landroid/view/WindowInsets$Builder;

    return-void
.end method


# virtual methods
.method public b()LQt2;
    .locals 3

    invoke-virtual {p0}, LEt2;->a()V

    iget-object v0, p0, LAt2;->c:Landroid/view/WindowInsets$Builder;

    invoke-static {v0}, LBB1;->n(Landroid/view/WindowInsets$Builder;)Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, LQt2;->g(Landroid/view/View;Landroid/view/WindowInsets;)LQt2;

    move-result-object v0

    iget-object v1, p0, LEt2;->b:[LSw0;

    iget-object v2, v0, LQt2;->a:LMt2;

    invoke-virtual {v2, v1}, LMt2;->r([LSw0;)V

    return-object v0
.end method

.method public d(LSw0;)V
    .locals 1

    iget-object v0, p0, LAt2;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LSw0;->e()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, Lzt2;->A(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method

.method public e(LSw0;)V
    .locals 1

    iget-object v0, p0, LAt2;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LSw0;->e()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, Lzt2;->p(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method

.method public f(LSw0;)V
    .locals 1

    iget-object v0, p0, LAt2;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LSw0;->e()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, Lzt2;->y(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method

.method public g(LSw0;)V
    .locals 1

    iget-object v0, p0, LAt2;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LSw0;->e()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, LBB1;->A(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method

.method public h(LSw0;)V
    .locals 1

    iget-object v0, p0, LAt2;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LSw0;->e()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, Lzt2;->B(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method
