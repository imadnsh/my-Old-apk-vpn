.class public final LR12;
.super Lhl0;
.source "SourceFile"


# virtual methods
.method public final bridge synthetic c()Ljava/lang/Object;
    .locals 1

    const-string v0, "androidx.compose.ui.input.pointer.StylusHoverIcon"

    return-object v0
.end method

.method public final s0(LSp1;)V
    .locals 1

    sget-object v0, LTC;->u:LD02;

    invoke-static {p0, v0}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTp1;

    if-eqz v0, :cond_0

    check-cast v0, Ls8;

    iput-object p1, v0, Ls8;->a:LSp1;

    :cond_0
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
    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method
