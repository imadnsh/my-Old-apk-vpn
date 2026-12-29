.class public final Lq32;
.super Landroid/view/ActionMode;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LO3;


# direct methods
.method public constructor <init>(Landroid/content/Context;LO3;)V
    .locals 0

    invoke-direct {p0}, Landroid/view/ActionMode;-><init>()V

    iput-object p1, p0, Lq32;->a:Landroid/content/Context;

    iput-object p2, p0, Lq32;->b:LO3;

    return-void
.end method


# virtual methods
.method public final finish()V
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0}, LO3;->b()V

    return-void
.end method

.method public final getCustomView()Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0}, LO3;->c()Landroid/view/View;

    move-result-object v0

    return-object v0
.end method

.method public final getMenu()Landroid/view/Menu;
    .locals 3

    new-instance v0, LMZ0;

    iget-object v1, p0, Lq32;->b:LO3;

    invoke-virtual {v1}, LO3;->e()LpZ0;

    move-result-object v1

    iget-object v2, p0, Lq32;->a:Landroid/content/Context;

    invoke-direct {v0, v2, v1}, LMZ0;-><init>(Landroid/content/Context;LpZ0;)V

    return-object v0
.end method

.method public final getMenuInflater()Landroid/view/MenuInflater;
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0}, LO3;->f()Landroid/view/MenuInflater;

    move-result-object v0

    return-object v0
.end method

.method public final getSubtitle()Ljava/lang/CharSequence;
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0}, LO3;->g()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public final getTag()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    iget-object v0, v0, LO3;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public final getTitle()Ljava/lang/CharSequence;
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0}, LO3;->j()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public final getTitleOptionalHint()Z
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    iget-boolean v0, v0, LO3;->b:Z

    return v0
.end method

.method public final invalidate()V
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0}, LO3;->k()V

    return-void
.end method

.method public final isTitleOptional()Z
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0}, LO3;->l()Z

    move-result v0

    return v0
.end method

.method public final setCustomView(Landroid/view/View;)V
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0, p1}, LO3;->n(Landroid/view/View;)V

    return-void
.end method

.method public final setSubtitle(I)V
    .locals 1

    .line 2
    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0, p1}, LO3;->o(I)V

    return-void
.end method

.method public final setSubtitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0, p1}, LO3;->p(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final setTag(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    iput-object p1, v0, LO3;->c:Ljava/lang/Object;

    return-void
.end method

.method public final setTitle(I)V
    .locals 1

    .line 2
    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0, p1}, LO3;->q(I)V

    return-void
.end method

.method public final setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0, p1}, LO3;->r(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final setTitleOptionalHint(Z)V
    .locals 1

    iget-object v0, p0, Lq32;->b:LO3;

    invoke-virtual {v0, p1}, LO3;->s(Z)V

    return-void
.end method
