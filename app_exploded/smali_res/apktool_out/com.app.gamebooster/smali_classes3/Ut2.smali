.class public final LUt2;
.super LTt2;
.source "SourceFile"


# virtual methods
.method public final k()Z
    .locals 1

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

.method public final n()V
    .locals 1

    iget-object v0, p0, LTt2;->a:Landroid/view/WindowInsetsController;

    invoke-static {v0}, Lwt2;->n(Landroid/view/WindowInsetsController;)V

    return-void
.end method
