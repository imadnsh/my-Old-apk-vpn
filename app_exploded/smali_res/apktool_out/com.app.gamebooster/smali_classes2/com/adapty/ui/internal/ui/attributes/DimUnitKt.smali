.class public final Lcom/adapty/ui/internal/ui/attributes/DimUnitKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/attributes/DimUnitKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u001e\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a6\u0010\u000c\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\nH\u0000\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/DimUnit;",
        "Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;",
        "axis",
        "LGV;",
        "toExactDp",
        "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F",
        "Lcom/adapty/ui/internal/utils/SafeAreaInsets;",
        "safeAreaInsets",
        "Lcom/adapty/ui/internal/utils/ScreenDimensions;",
        "screenDimensions",
        "LbJ0;",
        "layoutDirection",
        "toExactDpInLayout",
        "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;Lcom/adapty/ui/internal/utils/SafeAreaInsets;Lcom/adapty/ui/internal/utils/ScreenDimensions;LbJ0;)F",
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
.method public static final toExactDp(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F
    .locals 5

    const-string p3, "<this>"

    invoke-static {p0, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "axis"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LfC;

    const p3, 0xf2c7401

    invoke-virtual {p2, p3}, LfC;->Z(I)V

    instance-of p3, p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    const/4 v0, 0x0

    if-eqz p3, :cond_0

    const p1, -0x6446d0a9

    invoke-virtual {p2, p1}, LfC;->Z(I)V

    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;->getValue$adapty_ui_release()F

    move-result p0

    invoke-virtual {p2, v0}, LfC;->p(Z)V

    invoke-virtual {p2, v0}, LfC;->p(Z)V

    return p0

    :cond_0
    instance-of p3, p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$SafeArea;

    if-eqz p3, :cond_7

    const p3, -0x6446d087

    invoke-virtual {p2, p3}, LfC;->Z(I)V

    sget-object p3, LTC;->h:LD02;

    invoke-virtual {p2, p3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LcR;

    sget-object v1, LTC;->n:LD02;

    invoke-virtual {p2, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LbJ0;

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->getInsets(LXB;I)Lcom/adapty/ui/internal/utils/InsetWrapper;

    move-result-object v2

    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$SafeArea;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$SafeArea;->getSide$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimUnit$SafeArea$Side;

    move-result-object p0

    sget-object v3, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt$WhenMappings;->$EnumSwitchMapping$1:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v3, p0

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eq p0, v4, :cond_4

    if-ne p0, v3, :cond_3

    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p0, p0, p1

    if-eq p0, v4, :cond_2

    if-ne p0, v3, :cond_1

    invoke-virtual {v2, p3}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getBottom(LcR;)I

    move-result p0

    goto :goto_0

    :cond_1
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_2
    invoke-virtual {v2, p3, v1}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getRight(LcR;LbJ0;)I

    move-result p0

    goto :goto_0

    :cond_3
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_4
    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p0, p0, p1

    if-eq p0, v4, :cond_6

    if-ne p0, v3, :cond_5

    invoke-virtual {v2, p3}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getTop(LcR;)I

    move-result p0

    goto :goto_0

    :cond_5
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_6
    invoke-virtual {v2, p3, v1}, Lcom/adapty/ui/internal/utils/InsetWrapper;->getLeft(LcR;LbJ0;)I

    move-result p0

    :goto_0
    invoke-interface {p3, p0}, LcR;->X(I)F

    move-result p0

    invoke-virtual {p2, v0}, LfC;->p(Z)V

    invoke-virtual {p2, v0}, LfC;->p(Z)V

    return p0

    :cond_7
    instance-of p3, p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$ScreenFraction;

    if-eqz p3, :cond_9

    const p3, -0x6446cd5b

    invoke-virtual {p2, p3}, LfC;->Z(I)V

    invoke-static {}, Lcom/adapty/ui/internal/utils/InsetWrapperKt;->getLocalScreenDimensions()Ldv1;

    move-result-object p3

    invoke-virtual {p2, p3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/adapty/ui/internal/utils/ScreenDimensions;

    sget-object v1, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    if-ne p1, v1, :cond_8

    invoke-virtual {p3}, Lcom/adapty/ui/internal/utils/ScreenDimensions;->getHeightDp()F

    move-result p1

    goto :goto_1

    :cond_8
    invoke-virtual {p3}, Lcom/adapty/ui/internal/utils/ScreenDimensions;->getWidthDp()F

    move-result p1

    :goto_1
    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$ScreenFraction;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$ScreenFraction;->getFraction$adapty_ui_release()F

    move-result p0

    mul-float/2addr p0, p1

    invoke-virtual {p2, v0}, LfC;->p(Z)V

    invoke-virtual {p2, v0}, LfC;->p(Z)V

    return p0

    :cond_9
    const p0, -0x6446d393

    invoke-virtual {p2, p0}, LfC;->Z(I)V

    invoke-virtual {p2, v0}, LfC;->p(Z)V

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static final toExactDpInLayout(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;Lcom/adapty/ui/internal/utils/SafeAreaInsets;Lcom/adapty/ui/internal/utils/ScreenDimensions;LbJ0;)F
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "axis"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "safeAreaInsets"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "screenDimensions"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "layoutDirection"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;->getValue$adapty_ui_release()F

    move-result p0

    return p0

    :cond_0
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$SafeArea;

    if-eqz v0, :cond_9

    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$SafeArea;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$SafeArea;->getSide$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimUnit$SafeArea$Side;

    move-result-object p0

    sget-object p3, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt$WhenMappings;->$EnumSwitchMapping$1:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, p3, p0

    const/4 p3, 0x2

    const/4 v0, 0x1

    if-eq p0, v0, :cond_5

    if-ne p0, p3, :cond_4

    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p0, p0, p1

    if-eq p0, v0, :cond_2

    if-ne p0, p3, :cond_1

    invoke-virtual {p2}, Lcom/adapty/ui/internal/utils/SafeAreaInsets;->getBottom-D9Ej5fM()F

    move-result p0

    return p0

    :cond_1
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_2
    sget-object p0, LbJ0;->b:LbJ0;

    if-ne p4, p0, :cond_3

    invoke-virtual {p2}, Lcom/adapty/ui/internal/utils/SafeAreaInsets;->getStart-D9Ej5fM()F

    move-result p0

    return p0

    :cond_3
    invoke-virtual {p2}, Lcom/adapty/ui/internal/utils/SafeAreaInsets;->getEnd-D9Ej5fM()F

    move-result p0

    return p0

    :cond_4
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_5
    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/DimUnitKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p0, p0, p1

    if-eq p0, v0, :cond_7

    if-ne p0, p3, :cond_6

    invoke-virtual {p2}, Lcom/adapty/ui/internal/utils/SafeAreaInsets;->getTop-D9Ej5fM()F

    move-result p0

    return p0

    :cond_6
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_7
    sget-object p0, LbJ0;->b:LbJ0;

    if-ne p4, p0, :cond_8

    invoke-virtual {p2}, Lcom/adapty/ui/internal/utils/SafeAreaInsets;->getEnd-D9Ej5fM()F

    move-result p0

    return p0

    :cond_8
    invoke-virtual {p2}, Lcom/adapty/ui/internal/utils/SafeAreaInsets;->getStart-D9Ej5fM()F

    move-result p0

    return p0

    :cond_9
    instance-of p2, p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$ScreenFraction;

    if-eqz p2, :cond_b

    sget-object p2, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    if-ne p1, p2, :cond_a

    invoke-virtual {p3}, Lcom/adapty/ui/internal/utils/ScreenDimensions;->getHeightDp()F

    move-result p1

    goto :goto_0

    :cond_a
    invoke-virtual {p3}, Lcom/adapty/ui/internal/utils/ScreenDimensions;->getWidthDp()F

    move-result p1

    :goto_0
    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$ScreenFraction;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$ScreenFraction;->getFraction$adapty_ui_release()F

    move-result p0

    mul-float/2addr p0, p1

    return p0

    :cond_b
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method
