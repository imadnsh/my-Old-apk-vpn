.class public LPk1;
.super Landroidx/recyclerview/widget/u;
.source "SourceFile"


# instance fields
.field public c:LGg1;

.field public d:LGg1;


# direct methods
.method public static e(Landroid/view/View;Ltm;)I
    .locals 1

    invoke-virtual {p1, p0}, Ltm;->e(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p1, p0}, Ltm;->c(Landroid/view/View;)I

    move-result p0

    div-int/lit8 p0, p0, 0x2

    add-int/2addr p0, v0

    invoke-virtual {p1}, Ltm;->k()I

    move-result v0

    invoke-virtual {p1}, Ltm;->l()I

    move-result p1

    div-int/lit8 p1, p1, 0x2

    add-int/2addr p1, v0

    sub-int/2addr p0, p1

    return p0
.end method

.method public static f(Landroidx/recyclerview/widget/l;Ltm;)Landroid/view/View;
    .locals 8

    invoke-virtual {p0}, Landroidx/recyclerview/widget/l;->v()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {p1}, Ltm;->k()I

    move-result v2

    invoke-virtual {p1}, Ltm;->l()I

    move-result v3

    div-int/lit8 v3, v3, 0x2

    add-int/2addr v3, v2

    const v2, 0x7fffffff

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v0, :cond_2

    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/l;->u(I)Landroid/view/View;

    move-result-object v5

    invoke-virtual {p1, v5}, Ltm;->e(Landroid/view/View;)I

    move-result v6

    invoke-virtual {p1, v5}, Ltm;->c(Landroid/view/View;)I

    move-result v7

    div-int/lit8 v7, v7, 0x2

    add-int/2addr v7, v6

    sub-int/2addr v7, v3

    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    move-result v6

    if-ge v6, v2, :cond_1

    move-object v1, v5

    move v2, v6

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    return-object v1
.end method


# virtual methods
.method public final b(Landroidx/recyclerview/widget/l;Landroid/view/View;)[I
    .locals 4

    const/4 v0, 0x2

    new-array v0, v0, [I

    invoke-virtual {p1}, Landroidx/recyclerview/widget/l;->d()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {p0, p1}, LPk1;->g(Landroidx/recyclerview/widget/l;)Ltm;

    move-result-object v1

    invoke-static {p2, v1}, LPk1;->e(Landroid/view/View;Ltm;)I

    move-result v1

    aput v1, v0, v2

    goto :goto_0

    :cond_0
    aput v2, v0, v2

    :goto_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/l;->e()Z

    move-result v1

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    invoke-virtual {p0, p1}, LPk1;->h(Landroidx/recyclerview/widget/l;)Ltm;

    move-result-object p1

    invoke-static {p2, p1}, LPk1;->e(Landroid/view/View;Ltm;)I

    move-result p1

    aput p1, v0, v3

    return-object v0

    :cond_1
    aput v2, v0, v3

    return-object v0
.end method

.method public c(Landroidx/recyclerview/widget/l;)Landroid/view/View;
    .locals 1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/l;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, LPk1;->h(Landroidx/recyclerview/widget/l;)Ltm;

    move-result-object v0

    invoke-static {p1, v0}, LPk1;->f(Landroidx/recyclerview/widget/l;Ltm;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/l;->d()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0, p1}, LPk1;->g(Landroidx/recyclerview/widget/l;)Ltm;

    move-result-object v0

    invoke-static {p1, v0}, LPk1;->f(Landroidx/recyclerview/widget/l;Ltm;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final g(Landroidx/recyclerview/widget/l;)Ltm;
    .locals 2

    iget-object v0, p0, LPk1;->d:LGg1;

    if-eqz v0, :cond_0

    iget-object v0, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/recyclerview/widget/l;

    if-eq v0, p1, :cond_1

    :cond_0
    new-instance v0, LGg1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LGg1;-><init>(Landroidx/recyclerview/widget/l;I)V

    iput-object v0, p0, LPk1;->d:LGg1;

    :cond_1
    iget-object p1, p0, LPk1;->d:LGg1;

    return-object p1
.end method

.method public final h(Landroidx/recyclerview/widget/l;)Ltm;
    .locals 2

    iget-object v0, p0, LPk1;->c:LGg1;

    if-eqz v0, :cond_0

    iget-object v0, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/recyclerview/widget/l;

    if-eq v0, p1, :cond_1

    :cond_0
    new-instance v0, LGg1;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LGg1;-><init>(Landroidx/recyclerview/widget/l;I)V

    iput-object v0, p0, LPk1;->c:LGg1;

    :cond_1
    iget-object p1, p0, LPk1;->c:LGg1;

    return-object p1
.end method
