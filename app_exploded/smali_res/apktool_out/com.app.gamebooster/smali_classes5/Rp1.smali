.class public final LRp1;
.super Lhl0;
.source "SourceFile"


# virtual methods
.method public final bridge synthetic c()Ljava/lang/Object;
    .locals 1

    const-string v0, "androidx.compose.ui.input.pointer.PointerHoverIcon"

    return-object v0
.end method

.method public final s0(LSp1;)V
    .locals 2

    sget-object v0, LTC;->u:LD02;

    invoke-static {p0, v0}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTp1;

    if-eqz v0, :cond_1

    check-cast v0, Ls8;

    if-nez p1, :cond_0

    sget-object p1, LSp1;->a:LZ81;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, LyB2;->d:Lpa;

    :cond_0
    sget-object v1, LI8;->a:LI8;

    iget-object v0, v0, Ls8;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1, v0, p1}, LI8;->a(Landroid/view/View;LSp1;)V

    :cond_1
    return-void
.end method

.method public final u0(I)Z
    .locals 1

    const/4 v0, 0x3

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x4

    if-ne p1, v0, :cond_1

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_1
    const/4 p1, 0x1

    return p1
.end method
