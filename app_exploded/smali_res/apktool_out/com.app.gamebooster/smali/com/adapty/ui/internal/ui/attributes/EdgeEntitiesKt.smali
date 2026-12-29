.class public final Lcom/adapty/ui/internal/ui/attributes/EdgeEntitiesKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\"\u001b\u0010\u000c\u001a\u00020\t*\u00020\u00008AX\u0080\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000b\"\u001b\u0010\u000e\u001a\u00020\t*\u00020\u00008AX\u0080\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u000b\"\u001d\u0010\u0010\u001a\u00020\t*\u0004\u0018\u00010\u00008AX\u0080\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u000b\"\u001d\u0010\u0012\u001a\u00020\t*\u0004\u0018\u00010\u00008AX\u0080\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u000b\"\u0018\u0010\u0015\u001a\u00020\u0006*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;",
        "Lrk1;",
        "toPaddingValues",
        "(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)Lrk1;",
        "toPositivePaddingValues",
        "Lcom/adapty/ui/internal/ui/attributes/DimUnit;",
        "",
        "isNegative",
        "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)Z",
        "LGV;",
        "getHorizontalSum",
        "(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)F",
        "horizontalSum",
        "getVerticalSum",
        "verticalSum",
        "getHorizontalSumOrDefault",
        "horizontalSumOrDefault",
        "getVerticalSumOrDefault",
        "verticalSumOrDefault",
        "getHasAnyNegative",
        "(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;)Z",
        "hasAnyNegative",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final getHasAnyNegative(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getStart()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntitiesKt;->isNegative(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getTop()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntitiesKt;->isNegative(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getEnd()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntitiesKt;->isNegative(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getBottom()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntitiesKt;->isNegative(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public static final getHorizontalSum(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)F
    .locals 2

    const-string p2, "<this>"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LfC;

    const p2, 0x565dd2ad

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getStart()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p2

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    const/16 v1, 0x30

    invoke-static {p2, v0, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result p2

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getEnd()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    invoke-static {p0, v0, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result p0

    add-float/2addr p0, p2

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LfC;->p(Z)V

    return p0
.end method

.method public static final getHorizontalSumOrDefault(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)F
    .locals 1

    check-cast p1, LfC;

    const v0, 0x7ce12f61

    invoke-virtual {p1, v0}, LfC;->Z(I)V

    if-nez p0, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    :cond_0
    and-int/lit8 p2, p2, 0xe

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntitiesKt;->getHorizontalSum(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)F

    move-result p0

    new-instance p2, LGV;

    invoke-direct {p2, p0}, LGV;-><init>(F)V

    move-object p0, p2

    :goto_0
    const/4 p2, 0x0

    if-eqz p0, :cond_1

    iget p0, p0, LGV;->a:F

    goto :goto_1

    :cond_1
    int-to-float p0, p2

    :goto_1
    invoke-virtual {p1, p2}, LfC;->p(Z)V

    return p0
.end method

.method public static final getVerticalSum(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)F
    .locals 2

    const-string p2, "<this>"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LfC;

    const p2, -0x2d59eb93

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getTop()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p2

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    const/16 v1, 0x30

    invoke-static {p2, v0, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result p2

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getBottom()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    invoke-static {p0, v0, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result p0

    add-float/2addr p0, p2

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LfC;->p(Z)V

    return p0
.end method

.method public static final getVerticalSumOrDefault(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)F
    .locals 1

    check-cast p1, LfC;

    const v0, 0x63533785

    invoke-virtual {p1, v0}, LfC;->Z(I)V

    if-nez p0, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    :cond_0
    and-int/lit8 p2, p2, 0xe

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntitiesKt;->getVerticalSum(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)F

    move-result p0

    new-instance p2, LGV;

    invoke-direct {p2, p0}, LGV;-><init>(F)V

    move-object p0, p2

    :goto_0
    const/4 p2, 0x0

    if-eqz p0, :cond_1

    iget p0, p0, LGV;->a:F

    goto :goto_1

    :cond_1
    int-to-float p0, p2

    :goto_1
    invoke-virtual {p1, p2}, LfC;->p(Z)V

    return p0
.end method

.method private static final isNegative(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)Z
    .locals 4

    instance-of v0, p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;->getValue$adapty_ui_release()F

    move-result p0

    cmpg-float p0, p0, v2

    if-gez p0, :cond_0

    return v1

    :cond_0
    return v3

    :cond_1
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$ScreenFraction;

    if-eqz v0, :cond_3

    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$ScreenFraction;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$ScreenFraction;->getFraction$adapty_ui_release()F

    move-result p0

    cmpg-float p0, p0, v2

    if-gez p0, :cond_2

    return v1

    :cond_2
    return v3

    :cond_3
    instance-of p0, p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$SafeArea;

    if-eqz p0, :cond_4

    return v3

    :cond_4
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static final toPaddingValues(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)Lrk1;
    .locals 5

    const-string p2, "<this>"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LfC;

    const p2, 0x4fbca233

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getStart()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p2

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    const/16 v1, 0x30

    invoke-static {p2, v0, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result p2

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getTop()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v2

    sget-object v3, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v2, v3, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v2

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getEnd()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v4

    invoke-static {v4, v0, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getBottom()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    invoke-static {p0, v3, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result p0

    new-instance v1, Ltk1;

    invoke-direct {v1, p2, v2, v0, p0}, Ltk1;-><init>(FFFF)V

    const/4 p0, 0x0

    invoke-virtual {p1, p0}, LfC;->p(Z)V

    return-object v1
.end method

.method public static final toPositivePaddingValues(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)Lrk1;
    .locals 7

    const-string p2, "<this>"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LfC;

    const p2, 0x70f90e0c    # 6.1663E29f

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getStart()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p2

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    const/16 v1, 0x30

    invoke-static {p2, v0, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result p2

    new-instance v2, LGV;

    invoke-direct {v2, p2}, LGV;-><init>(F)V

    const/4 p2, 0x0

    int-to-float v3, p2

    invoke-static {v3, v2}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v2

    check-cast v2, LGV;

    iget v2, v2, LGV;->a:F

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getTop()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v4

    sget-object v5, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v4, v5, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v4

    new-instance v6, LGV;

    invoke-direct {v6, v4}, LGV;-><init>(F)V

    invoke-static {v3, v6}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v4

    check-cast v4, LGV;

    iget v4, v4, LGV;->a:F

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getEnd()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v6

    invoke-static {v6, v0, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result v0

    new-instance v6, LGV;

    invoke-direct {v6, v0}, LGV;-><init>(F)V

    invoke-static {v3, v6}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, LGV;

    iget v0, v0, LGV;->a:F

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getBottom()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    invoke-static {p0, v5, p1, v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;->toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F

    move-result p0

    new-instance v1, LGV;

    invoke-direct {v1, p0}, LGV;-><init>(F)V

    invoke-static {v3, v1}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object p0

    check-cast p0, LGV;

    iget p0, p0, LGV;->a:F

    new-instance v1, Ltk1;

    invoke-direct {v1, v2, v4, v0, p0}, Ltk1;-><init>(FFFF)V

    invoke-virtual {p1, p2}, LfC;->p(Z)V

    return-object v1
.end method
