.class public final Lxa0;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public final a(LSy0;LSy0;J)V
    .locals 3

    sget-object v0, LIJ0;->a:LIJ0;

    invoke-static {p3, p4, v0}, LU51;->o(JLIJ0;)J

    move-result-wide p3

    if-eqz p1, :cond_0

    invoke-static {p3, p4}, LqE;->g(J)I

    move-result v0

    invoke-interface {p1, v0}, LSy0;->L(I)I

    move-result v0

    invoke-interface {p1, v0}, LSy0;->E(I)I

    move-result v1

    invoke-static {v0, v1}, Ltx0;->a(II)J

    move-result-wide v0

    new-instance v2, Ltx0;

    invoke-direct {v2, v0, v1}, Ltx0;-><init>(J)V

    instance-of v0, p1, LiX0;

    if-eqz v0, :cond_0

    check-cast p1, LiX0;

    :cond_0
    if-eqz p2, :cond_1

    invoke-static {p3, p4}, LqE;->g(J)I

    move-result p1

    invoke-interface {p2, p1}, LSy0;->L(I)I

    move-result p1

    invoke-interface {p2, p1}, LSy0;->E(I)I

    move-result p3

    invoke-static {p1, p3}, Ltx0;->a(II)J

    move-result-wide p3

    new-instance p1, Ltx0;

    invoke-direct {p1, p3, p4}, Ltx0;-><init>(J)V

    instance-of p1, p2, LiX0;

    if-eqz p1, :cond_1

    check-cast p2, LiX0;

    :cond_1
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lxa0;

    if-nez v1, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, Lxa0;

    sget-object v1, Lva0;->a:Lva0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return v0
.end method

.method public final hashCode()I
    .locals 3

    sget-object v0, Lva0;->a:Lva0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    const/4 v2, 0x0

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    invoke-static {v2}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "FlowLayoutOverflowState(type="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v1, Lva0;->a:Lva0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
