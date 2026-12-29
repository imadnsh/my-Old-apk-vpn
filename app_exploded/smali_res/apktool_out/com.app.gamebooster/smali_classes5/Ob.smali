.class public final LOb;
.super LA;
.source "SourceFile"


# virtual methods
.method public final F0()Ls90;
    .locals 2

    new-instance v0, Ls90;

    iget-object v1, p0, LA;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    invoke-direct {v0, v1}, Lxm;-><init>(Ljava/util/List;)V

    return-object v0
.end method

.method public final bridge synthetic l0()Lxm;
    .locals 1

    invoke-virtual {p0}, LOb;->F0()Ls90;

    move-result-object v0

    return-object v0
.end method
