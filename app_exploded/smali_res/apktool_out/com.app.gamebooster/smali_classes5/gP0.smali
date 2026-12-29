.class public final LgP0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(JLjava/lang/Object;)Lly0;
    .locals 2

    sget-object v0, Lfk2;->c:Lck2;

    invoke-virtual {v0, p0, p1, p2}, Lck2;->h(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lly0;

    move-object v1, v0

    check-cast v1, LP1;

    iget-boolean v1, v1, LP1;->a:Z

    if-nez v1, :cond_1

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-nez v1, :cond_0

    const/16 v1, 0xa

    goto :goto_0

    :cond_0
    mul-int/lit8 v1, v1, 0x2

    :goto_0
    check-cast v0, Lcv1;

    invoke-virtual {v0, v1}, Lcv1;->d(I)Lcv1;

    move-result-object v0

    invoke-static {p2, p0, p1, v0}, Lfk2;->o(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_1
    return-object v0
.end method
