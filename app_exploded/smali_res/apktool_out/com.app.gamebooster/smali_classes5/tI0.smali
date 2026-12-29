.class public abstract LtI0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lrd;
.implements LxI0;


# instance fields
.field public a:I


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, LtI0;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LtI0;->t0()Z

    move-result v0

    check-cast p1, LtI0;

    invoke-virtual {p1}, LtI0;->t0()Z

    move-result v1

    if-ne v0, v1, :cond_2

    invoke-virtual {p0}, LtI0;->v0()Llk2;

    move-result-object v0

    invoke-virtual {p1}, LtI0;->v0()Llk2;

    move-result-object p1

    sget-object v1, LvU1;->a:LvU1;

    invoke-static {v1, v0, p1}, Lgw2;->Y(Lyx;LxI0;LxI0;)Z

    move-result p1

    if-eqz p1, :cond_2

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final getAnnotations()LUd;
    .locals 1

    invoke-virtual {p0}, LtI0;->o0()Ldg2;

    move-result-object v0

    invoke-static {v0}, LYd;->a(Ldg2;)LUd;

    move-result-object v0

    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, LtI0;->a:I

    if-eqz v0, :cond_0

    return v0

    :cond_0
    invoke-static {p0}, Lpe0;->C(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    invoke-virtual {p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    invoke-virtual {p0}, LtI0;->t0()Z

    move-result v0

    add-int/2addr v0, v1

    :goto_0
    iput v0, p0, LtI0;->a:I

    return v0
.end method

.method public abstract l0()Ljava/util/List;
.end method

.method public abstract o0()Ldg2;
.end method

.method public abstract r0()Lig2;
.end method

.method public abstract t0()Z
.end method

.method public abstract u0(LzI0;)LtI0;
.end method

.method public abstract v0()Llk2;
.end method

.method public abstract y()LaZ0;
.end method
