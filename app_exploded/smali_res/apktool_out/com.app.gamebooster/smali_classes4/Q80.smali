.class public final LQ80;
.super LS80;
.source "SourceFile"


# virtual methods
.method public final bridge synthetic d(I)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final f(I)Ljava/lang/Boolean;
    .locals 2

    iget v0, p0, LS80;->b:I

    const/4 v1, 0x1

    shl-int v0, v1, v0

    and-int/2addr p1, v0

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
