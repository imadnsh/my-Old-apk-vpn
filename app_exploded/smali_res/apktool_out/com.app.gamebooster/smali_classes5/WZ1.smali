.class public final LWZ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGT1;


# virtual methods
.method public final a(Lp22;)Ly90;
    .locals 7

    new-instance v1, LUZ1;

    const/4 v6, 0x0

    invoke-direct {v1, p0, v6}, LUZ1;-><init>(LWZ1;LyF;)V

    sget v0, Lea0;->a:I

    new-instance v0, LIv;

    const/4 v4, -0x2

    sget-object v5, Lcr;->a:Lcr;

    sget-object v3, Lp00;->a:Lp00;

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, LIv;-><init>(LHe0;Ly90;LHG;ILcr;)V

    new-instance p1, LVZ1;

    const/4 v1, 0x2

    invoke-direct {p1, v1, v6}, LP32;-><init>(ILyF;)V

    new-instance v1, LJ90;

    const/4 v2, 0x3

    invoke-direct {v1, v0, p1, v2}, LJ90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    invoke-static {v1}, LC90;->u(Ly90;)Ly90;

    move-result-object p1

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LWZ1;

    if-eqz v0, :cond_0

    check-cast p1, LWZ1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 3

    const-wide/16 v0, 0x0

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    const-wide v1, 0x7fffffffffffffffL

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 8

    new-instance v0, LXO0;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LXO0;-><init>(I)V

    invoke-static {v0}, LUv2;->n(LXO0;)LXO0;

    move-result-object v2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SharingStarted.WhileSubscribed("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v6, 0x0

    const/16 v7, 0x3f

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
