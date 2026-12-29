.class public final Lcom/adapty/ui/internal/ui/GradientProvidersKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/GradientProvidersKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u001f\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0007\u001a!\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003\u00a2\u0006\u0004\u0008\t\u0010\n\u001a7\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000e2\u0010\u0010\r\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u000c0\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a3\u0010\u0017\u001a\u00020\u00082\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00112\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "baseProps",
        "Lcom/adapty/ui/internal/ui/element/BrushProvider;",
        "rememberGradientProvider",
        "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/BrushProvider;",
        "Lcom/adapty/ui/internal/ui/attributes/Animation$Role;",
        "role",
        "(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Lcom/adapty/ui/internal/ui/element/BrushProvider;",
        "LRq;",
        "pendingAppearStartBrush",
        "(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)LRq;",
        "",
        "Lcom/adapty/ui/internal/ui/attributes/Animation;",
        "animations",
        "Ld02;",
        "rememberAssetBasedGradientAnimation",
        "(Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Ld02;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;",
        "startGradient",
        "endGradient",
        "",
        "progress",
        "createInterpolatedGradientFromAssets",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;F)LRq;",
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
.method public static final synthetic access$createInterpolatedGradientFromAssets(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;F)LRq;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/GradientProvidersKt;->createInterpolatedGradientFromAssets(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;F)LRq;

    move-result-object p0

    return-object p0
.end method

.method private static final createInterpolatedGradientFromAssets(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;F)LRq;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;",
            ">;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;",
            ">;F)",
            "LRq;"
        }
    .end annotation

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getType$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;

    move-result-object v2

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getType$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;

    move-result-object v3

    if-ne v2, v3, :cond_3

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getValues$adapty_ui_release()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getValues$adapty_ui_release()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ne v2, v3, :cond_3

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getValues$adapty_ui_release()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    const/4 p1, 0x2

    if-ge p0, p1, :cond_2

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getValues$adapty_ui_release()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;->getColor()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    move-result-object p0

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;->getValue$adapty_ui_release()I

    move-result p0

    invoke-static {p0}, LyB2;->e(I)J

    move-result-wide p0

    goto :goto_0

    :cond_0
    sget p0, Lzz;->h:I

    sget-wide p0, Lzz;->f:J

    :goto_0
    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;->getValues$adapty_ui_release()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;->getColor()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;->getValue$adapty_ui_release()I

    move-result v0

    invoke-static {v0}, LyB2;->e(I)J

    move-result-wide v0

    goto :goto_1

    :cond_1
    sget v0, Lzz;->h:I

    sget-wide v0, Lzz;->f:J

    :goto_1
    sget-object v2, LRq;->Companion:LPq;

    invoke-static {p0, p1, v0, v1, p2}, LyB2;->L(JJF)J

    move-result-wide p0

    invoke-static {v2, p0, p1}, Lcom/adapty/ui/internal/utils/ColorKt;->color-4WTKRHQ(LPq;J)LRq;

    move-result-object p0

    return-object p0

    :cond_2
    new-instance p0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;

    invoke-direct {p0, v0, v1, p2}, Lcom/adapty/ui/internal/ui/GradientProvidersKt$createInterpolatedGradientFromAssets$1;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;F)V

    return-object p0

    :cond_3
    new-instance v0, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;

    invoke-direct {v0, p0, p1, p2}, Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;F)V

    return-object v0
.end method

.method private static final pendingAppearStartBrush(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)LRq;
    .locals 5

    check-cast p2, LfC;

    const v0, -0x611f98ae

    invoke-virtual {p2, v0}, LfC;->Z(I)V

    and-int/lit8 p3, p3, 0x70

    or-int/lit8 p3, p3, 0x8

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->pendingAppearAnimationsFor(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Ljava/util/List;

    move-result-object p0

    const/4 p3, 0x0

    const/4 v0, 0x0

    if-eqz p0, :cond_1a

    invoke-static {p0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/Animation;

    if-nez p0, :cond_0

    goto/16 :goto_d

    :cond_0
    sget-object v1, Lcom/adapty/ui/internal/ui/GradientProvidersKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v1, p1

    const/4 v1, 0x1

    const/4 v2, 0x2

    if-eq p1, v1, :cond_4

    if-eq p1, v2, :cond_2

    :cond_1
    move-object p0, v0

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object p0

    instance-of p1, p0, Lcom/adapty/ui/internal/ui/attributes/Border;

    if-eqz p1, :cond_3

    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/Border;

    goto :goto_0

    :cond_3
    move-object p0, v0

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Border;->getColor()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object p0

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object p0

    instance-of p1, p0, Lcom/adapty/ui/internal/utils/VisualValue;

    if-eqz p1, :cond_1

    check-cast p0, Lcom/adapty/ui/internal/utils/VisualValue;

    :goto_1
    if-nez p0, :cond_5

    move-object p1, v0

    goto/16 :goto_a

    :cond_5
    const p1, 0x35dd10f2

    invoke-static {p2, p1, p0, p2, p3}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_6

    :goto_2
    move-object p1, v0

    goto/16 :goto_9

    :cond_6
    invoke-virtual {p0}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v4

    invoke-interface {v4, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_7

    goto :goto_3

    :cond_8
    move-object v3, v0

    :goto_3
    check-cast v3, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v3, :cond_9

    const/4 p0, -0x1

    goto :goto_4

    :cond_9
    sget-object p0, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget p0, p0, v3

    :goto_4
    if-eq p0, v1, :cond_11

    if-eq p0, v2, :cond_a

    const p0, -0x60dd23f5

    invoke-virtual {p2, p0}, LfC;->Z(I)V

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    goto :goto_2

    :cond_a
    const p0, 0x2e6c7a8f

    const v3, -0x4792b755

    invoke-static {p2, p0, p2, p3, v3}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object p0

    const/16 v3, 0x188

    invoke-static {p0, p1, v1, p2, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v1

    if-eqz v1, :cond_c

    instance-of v4, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v4, :cond_b

    move-object v1, v0

    :cond_b
    check-cast v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_5

    :cond_c
    move-object v1, v0

    :goto_5
    invoke-static {p0, p1, p3, p2, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p0

    if-eqz p0, :cond_e

    instance-of p1, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez p1, :cond_d

    move-object p0, v0

    :cond_d
    check-cast p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_6

    :cond_e
    move-object p0, v0

    :goto_6
    if-eqz v1, :cond_f

    if-eqz p0, :cond_f

    new-instance p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {p1, v1, p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_7

    :cond_f
    if-eqz p0, :cond_10

    new-instance p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {p1, p0, v0, v2, v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_7

    :cond_10
    move-object p1, v0

    :goto_7
    invoke-virtual {p2, p3}, LfC;->p(Z)V

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    goto :goto_9

    :cond_11
    const p0, 0x2e6c79e3

    invoke-virtual {p2, p0}, LfC;->Z(I)V

    invoke-virtual {p2, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez p0, :cond_12

    sget-object p0, LWB;->a:LZ81;

    if-ne v1, p0, :cond_14

    :cond_12
    new-instance p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {p1}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result p1

    invoke-direct {v1, p1, v0, v2, v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, v1, v0, v2, v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p1

    instance-of p1, p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-eqz p1, :cond_13

    move-object v1, p0

    goto :goto_8

    :cond_13
    move-object v1, v0

    :goto_8
    invoke-virtual {p2, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_14
    move-object p1, v1

    check-cast p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    :goto_9
    invoke-virtual {p2, p3}, LfC;->p(Z)V

    :goto_a
    if-nez p1, :cond_15

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object v0

    :cond_15
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p0

    instance-of p0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    if-eqz p0, :cond_16

    move-object p0, p1

    goto :goto_b

    :cond_16
    move-object p0, v0

    :goto_b
    if-eqz p0, :cond_17

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;

    move-result-object p0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Gradient;->getShader()LRq;

    move-result-object p0

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object p0

    :cond_17
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p0

    instance-of p0, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz p0, :cond_18

    goto :goto_c

    :cond_18
    move-object p1, v0

    :goto_c
    if-eqz p1, :cond_19

    sget-object p0, LRq;->Companion:LPq;

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;->getColor-0d7_KjU()J

    move-result-wide v0

    invoke-static {p0, v0, v1}, Lcom/adapty/ui/internal/utils/ColorKt;->color-4WTKRHQ(LPq;J)LRq;

    move-result-object p0

    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object p0

    :cond_19
    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object v0

    :cond_1a
    :goto_d
    invoke-virtual {p2, p3}, LfC;->p(Z)V

    return-object v0
.end method

.method private static final rememberAssetBasedGradientAnimation(Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Ld02;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            "Lcom/adapty/ui/internal/ui/attributes/Animation$Role;",
            "LXB;",
            "I)",
            "Ld02;"
        }
    .end annotation

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    move-object/from16 v0, p3

    check-cast v0, LfC;

    const v1, -0x3d14f02d

    invoke-virtual {v0, v1}, LfC;->Z(I)V

    const/4 v12, 0x0

    invoke-static {v0, v12}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveAssets(LXB;I)Ljava/util/Map;

    move-object/from16 v1, p0

    check-cast v1, Ljava/lang/Iterable;

    new-instance v13, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v13, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :goto_0
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/attributes/Animation;

    move-object v3, v1

    new-instance v1, Lcom/adapty/ui/internal/ui/attributes/Animation;

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    move-object v5, v3

    move-object v3, v4

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v4

    move-object v6, v5

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v5

    move-object v7, v6

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatDelayMillis()I

    move-result v6

    move-object v8, v7

    invoke-virtual {v8}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getPingPongDelayMillis()I

    move-result v7

    move-object v9, v8

    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getInterpolator$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    move-result-object v8

    move-object v10, v9

    invoke-virtual {v10}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMode()Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    move-result-object v9

    move-object v11, v10

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMaxCount()I

    move-result v10

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v11

    invoke-direct/range {v1 .. v11}, Lcom/adapty/ui/internal/ui/attributes/Animation;-><init>(Ljava/lang/Object;Ljava/lang/Object;IIIILcom/adapty/ui/internal/ui/attributes/Interpolator;Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;ILcom/adapty/ui/internal/ui/attributes/Animation$Role;)V

    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Lcom/adapty/ui/internal/ui/attributes/Animation;

    if-eqz v5, :cond_1

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    new-instance v3, Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Animated;

    invoke-direct {v3, v1, v2}, Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Animated;-><init>(Ljava/util/List;Ljava/lang/Object;)V

    sget-object v1, Lsh0;->b:Lnf2;

    const/16 v2, 0x48

    invoke-static {v3, v1, v0, v2}, Lcom/adapty/ui/internal/ui/PropProvidersKt;->rememberAnimatedValue(Lcom/adapty/ui/internal/ui/element/AnimationBehavior;Lmf2;LXB;I)Ld02;

    move-result-object v1

    invoke-static/range {p0 .. p0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/ui/attributes/Animation;

    sget-object v3, Lcom/adapty/ui/internal/ui/GradientProvidersKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v3, v3, v4

    const/4 v4, 0x1

    const/4 v5, 0x2

    const/4 v6, 0x0

    if-eq v3, v4, :cond_a

    if-eq v3, v5, :cond_3

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v6, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_d

    :cond_3
    if-eqz v2, :cond_4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v3

    goto :goto_2

    :cond_4
    move-object v3, v6

    :goto_2
    instance-of v7, v3, Lcom/adapty/ui/internal/ui/attributes/Border;

    if-eqz v7, :cond_5

    check-cast v3, Lcom/adapty/ui/internal/ui/attributes/Border;

    goto :goto_3

    :cond_5
    move-object v3, v6

    :goto_3
    if-eqz v2, :cond_6

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getEnd()Ljava/lang/Object;

    move-result-object v2

    goto :goto_4

    :cond_6
    move-object v2, v6

    :goto_4
    instance-of v7, v2, Lcom/adapty/ui/internal/ui/attributes/Border;

    if-eqz v7, :cond_7

    check-cast v2, Lcom/adapty/ui/internal/ui/attributes/Border;

    goto :goto_5

    :cond_7
    move-object v2, v6

    :goto_5
    if-eqz v3, :cond_8

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Border;->getColor()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v3

    goto :goto_6

    :cond_8
    move-object v3, v6

    :goto_6
    if-eqz v2, :cond_9

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Border;->getColor()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v2

    goto :goto_7

    :cond_9
    move-object v2, v6

    :goto_7
    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_8
    move-object v2, v7

    goto :goto_d

    :cond_a
    if-eqz v2, :cond_b

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object v3

    goto :goto_9

    :cond_b
    move-object v3, v6

    :goto_9
    instance-of v7, v3, Lcom/adapty/ui/internal/utils/VisualValue;

    if-eqz v7, :cond_c

    check-cast v3, Lcom/adapty/ui/internal/utils/VisualValue;

    goto :goto_a

    :cond_c
    move-object v3, v6

    :goto_a
    if-eqz v2, :cond_d

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getEnd()Ljava/lang/Object;

    move-result-object v2

    goto :goto_b

    :cond_d
    move-object v2, v6

    :goto_b
    instance-of v7, v2, Lcom/adapty/ui/internal/utils/VisualValue;

    if-eqz v7, :cond_e

    check-cast v2, Lcom/adapty/ui/internal/utils/VisualValue;

    goto :goto_c

    :cond_e
    move-object v2, v6

    :goto_c
    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_8

    :goto_d
    iget-object v3, v2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/utils/VisualValue;

    iget-object v2, v2, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/utils/VisualValue;

    const v7, -0xb0c9eb

    invoke-virtual {v0, v7}, LfC;->Z(I)V

    const v7, 0x2e6c79e3

    const/16 v8, 0x188

    const v9, -0x4792b755

    const v10, 0x2e6c7a8f

    const v11, -0x60dd23f5

    const v14, 0x35dd10f2

    sget-object v15, LWB;->a:LZ81;

    if-nez v3, :cond_f

    move-object v9, v6

    goto/16 :goto_17

    :cond_f
    invoke-static {v0, v14, v3, v0, v12}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v13

    if-nez v13, :cond_10

    :goto_e
    move-object v9, v6

    goto/16 :goto_16

    :cond_10
    invoke-virtual {v3}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_12

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v17, v16

    check-cast v17, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual/range {v17 .. v17}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v14

    invoke-interface {v14, v13}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Boolean;

    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    if-eqz v14, :cond_11

    goto :goto_10

    :cond_11
    const v14, 0x35dd10f2

    goto :goto_f

    :cond_12
    move-object/from16 v16, v6

    :goto_10
    check-cast v16, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v16, :cond_13

    const/4 v3, -0x1

    goto :goto_11

    :cond_13
    sget-object v3, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Enum;->ordinal()I

    move-result v14

    aget v3, v3, v14

    :goto_11
    if-eq v3, v4, :cond_1b

    if-eq v3, v5, :cond_14

    invoke-virtual {v0, v11}, LfC;->Z(I)V

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    goto :goto_e

    :cond_14
    invoke-static {v0, v10, v0, v12, v9}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v3

    invoke-static {v3, v13, v4, v0, v8}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v14

    if-eqz v14, :cond_16

    instance-of v9, v14, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v9, :cond_15

    move-object v14, v6

    :cond_15
    check-cast v14, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_12

    :cond_16
    move-object v14, v6

    :goto_12
    invoke-static {v3, v13, v12, v0, v8}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v3

    if-eqz v3, :cond_18

    instance-of v9, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v9, :cond_17

    move-object v3, v6

    :cond_17
    check-cast v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_13

    :cond_18
    move-object v3, v6

    :goto_13
    if-eqz v14, :cond_19

    if-eqz v3, :cond_19

    new-instance v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v9, v14, v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_14

    :cond_19
    if-eqz v3, :cond_1a

    new-instance v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v9, v3, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_14

    :cond_1a
    move-object v9, v6

    :goto_14
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    goto :goto_16

    :cond_1b
    invoke-virtual {v0, v7}, LfC;->Z(I)V

    invoke-virtual {v0, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v3, :cond_1c

    if-ne v9, v15, :cond_1e

    :cond_1c
    new-instance v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v13}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v13

    invoke-direct {v9, v13, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v3, v9, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v9

    instance-of v9, v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-eqz v9, :cond_1d

    move-object v9, v3

    goto :goto_15

    :cond_1d
    move-object v9, v6

    :goto_15
    invoke-virtual {v0, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1e
    check-cast v9, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    :goto_16
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    :goto_17
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    const v3, -0xb0c997

    invoke-virtual {v0, v3}, LfC;->Z(I)V

    if-nez v2, :cond_1f

    move-object v13, v6

    goto/16 :goto_20

    :cond_1f
    const v3, 0x35dd10f2

    invoke-static {v0, v3, v2, v0, v12}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v13

    if-nez v13, :cond_20

    :goto_18
    move-object v13, v6

    goto/16 :goto_1f

    :cond_20
    invoke-virtual {v2}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_21
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_22

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v14, v3

    check-cast v14, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual {v14}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v14

    invoke-interface {v14, v13}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Boolean;

    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    if-eqz v14, :cond_21

    goto :goto_19

    :cond_22
    move-object v3, v6

    :goto_19
    check-cast v3, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v3, :cond_23

    const/4 v2, -0x1

    goto :goto_1a

    :cond_23
    sget-object v2, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v2, v2, v3

    :goto_1a
    if-eq v2, v4, :cond_2b

    if-eq v2, v5, :cond_24

    invoke-virtual {v0, v11}, LfC;->Z(I)V

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    goto :goto_18

    :cond_24
    const v2, -0x4792b755

    invoke-static {v0, v10, v0, v12, v2}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v3

    invoke-static {v3, v13, v4, v0, v8}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v2

    if-eqz v2, :cond_26

    instance-of v14, v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v14, :cond_25

    move-object v2, v6

    :cond_25
    check-cast v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_1b

    :cond_26
    move-object v2, v6

    :goto_1b
    invoke-static {v3, v13, v12, v0, v8}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v3

    if-eqz v3, :cond_28

    instance-of v13, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v13, :cond_27

    move-object v3, v6

    :cond_27
    check-cast v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_1c

    :cond_28
    move-object v3, v6

    :goto_1c
    if-eqz v2, :cond_29

    if-eqz v3, :cond_29

    new-instance v13, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v13, v2, v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_1d

    :cond_29
    if-eqz v3, :cond_2a

    new-instance v13, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v13, v3, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_1d

    :cond_2a
    move-object v13, v6

    :goto_1d
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    goto :goto_1f

    :cond_2b
    invoke-virtual {v0, v7}, LfC;->Z(I)V

    invoke-virtual {v0, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_2c

    if-ne v3, v15, :cond_2e

    :cond_2c
    new-instance v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v13}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v13

    invoke-direct {v3, v13, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v2, v3, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v3

    instance-of v3, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-eqz v3, :cond_2d

    move-object v3, v2

    goto :goto_1e

    :cond_2d
    move-object v3, v6

    :goto_1e
    invoke-virtual {v0, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2e
    move-object v13, v3

    check-cast v13, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    :goto_1f
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    :goto_20
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    if-eqz v9, :cond_2f

    invoke-virtual {v9}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v2

    instance-of v2, v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    if-eqz v2, :cond_2f

    move-object v2, v9

    goto :goto_21

    :cond_2f
    move-object v2, v6

    :goto_21
    if-eqz v9, :cond_30

    invoke-virtual {v9}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v3

    instance-of v3, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz v3, :cond_30

    goto :goto_22

    :cond_30
    move-object v9, v6

    :goto_22
    if-eqz v13, :cond_31

    invoke-virtual {v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v3

    instance-of v3, v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    if-eqz v3, :cond_31

    move-object v3, v13

    goto :goto_23

    :cond_31
    move-object v3, v6

    :goto_23
    if-eqz v13, :cond_32

    invoke-virtual {v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v14

    instance-of v14, v14, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz v14, :cond_32

    goto :goto_24

    :cond_32
    move-object v13, v6

    :goto_24
    if-nez v2, :cond_34

    if-eqz v9, :cond_33

    if-eqz v3, :cond_33

    invoke-static {v9, v3}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toGradientAsset(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    move-result-object v9

    goto :goto_25

    :cond_33
    move-object v9, v6

    goto :goto_25

    :cond_34
    move-object v9, v2

    :goto_25
    if-nez v3, :cond_36

    if-eqz v13, :cond_35

    if-eqz v2, :cond_35

    invoke-static {v13, v2}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toGradientAsset(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    move-result-object v3

    goto :goto_26

    :cond_35
    move-object v3, v6

    :cond_36
    :goto_26
    sget-object v2, Lcom/adapty/ui/internal/ui/GradientProvidersKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Enum;->ordinal()I

    move-result v13

    aget v2, v2, v13

    if-eq v2, v4, :cond_4a

    if-eq v2, v5, :cond_37

    const v2, -0x1567e053

    invoke-virtual {v0, v2}, LfC;->Z(I)V

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    goto/16 :goto_3c

    :cond_37
    const v2, -0xb0c559

    invoke-virtual {v0, v2}, LfC;->Z(I)V

    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getShape$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape;

    move-result-object v2

    if-eqz v2, :cond_38

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Shape;->getBorder$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape$Border;

    move-result-object v2

    if-eqz v2, :cond_38

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Shape$Border;->getColor()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v2

    goto :goto_27

    :cond_38
    move-object v2, v6

    :goto_27
    if-nez v2, :cond_39

    move-object v5, v6

    goto/16 :goto_31

    :cond_39
    const v13, 0x35dd10f2

    invoke-static {v0, v13, v2, v0, v12}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v13

    if-nez v13, :cond_3a

    :goto_28
    move-object v5, v6

    goto/16 :goto_30

    :cond_3a
    invoke-virtual {v2}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_29
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_3c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v16, v14

    check-cast v16, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual/range {v16 .. v16}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v7

    invoke-interface {v7, v13}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    if-eqz v7, :cond_3b

    goto :goto_2a

    :cond_3b
    const v7, 0x2e6c79e3

    goto :goto_29

    :cond_3c
    move-object v14, v6

    :goto_2a
    check-cast v14, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v14, :cond_3d

    const/4 v2, -0x1

    goto :goto_2b

    :cond_3d
    sget-object v2, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget v2, v2, v7

    :goto_2b
    if-eq v2, v4, :cond_45

    if-eq v2, v5, :cond_3e

    invoke-virtual {v0, v11}, LfC;->Z(I)V

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    goto :goto_28

    :cond_3e
    const v2, -0x4792b755

    invoke-static {v0, v10, v0, v12, v2}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v2

    invoke-static {v2, v13, v4, v0, v8}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v4

    if-eqz v4, :cond_40

    instance-of v7, v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v7, :cond_3f

    move-object v4, v6

    :cond_3f
    check-cast v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_2c

    :cond_40
    move-object v4, v6

    :goto_2c
    invoke-static {v2, v13, v12, v0, v8}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v2

    if-eqz v2, :cond_42

    instance-of v7, v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v7, :cond_41

    move-object v2, v6

    :cond_41
    check-cast v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_2d

    :cond_42
    move-object v2, v6

    :goto_2d
    if-eqz v4, :cond_43

    if-eqz v2, :cond_43

    new-instance v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v5, v4, v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_2e

    :cond_43
    if-eqz v2, :cond_44

    new-instance v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v4, v2, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v5, v4

    goto :goto_2e

    :cond_44
    move-object v5, v6

    :goto_2e
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    goto :goto_30

    :cond_45
    const v2, 0x2e6c79e3

    invoke-virtual {v0, v2}, LfC;->Z(I)V

    invoke-virtual {v0, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_46

    if-ne v4, v15, :cond_48

    :cond_46
    new-instance v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v13}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v7

    invoke-direct {v4, v7, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v2, v4, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v4

    instance-of v4, v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-eqz v4, :cond_47

    move-object v4, v2

    goto :goto_2f

    :cond_47
    move-object v4, v6

    :goto_2f
    invoke-virtual {v0, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_48
    move-object v5, v4

    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    :goto_30
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    :goto_31
    if-eqz v5, :cond_49

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v2

    instance-of v2, v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    if-eqz v2, :cond_49

    move-object v6, v5

    :cond_49
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    goto/16 :goto_3c

    :cond_4a
    const v2, -0xb0c5dc

    invoke-virtual {v0, v2}, LfC;->Z(I)V

    invoke-virtual/range {p1 .. p1}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getShape$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape;

    move-result-object v2

    if-eqz v2, :cond_4b

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Shape;->getFill$adapty_ui_release()Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v2

    goto :goto_32

    :cond_4b
    move-object v2, v6

    :goto_32
    if-nez v2, :cond_4c

    move-object v5, v6

    goto/16 :goto_3b

    :cond_4c
    const v13, 0x35dd10f2

    invoke-static {v0, v13, v2, v0, v12}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_4d

    :goto_33
    move-object v5, v6

    goto/16 :goto_3a

    :cond_4d
    invoke-virtual {v2}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_4f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual {v14}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v14

    invoke-interface {v14, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Boolean;

    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    if-eqz v14, :cond_4e

    goto :goto_34

    :cond_4f
    move-object v13, v6

    :goto_34
    check-cast v13, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v13, :cond_50

    const/4 v13, -0x1

    goto :goto_35

    :cond_50
    sget-object v2, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    move-result v13

    aget v13, v2, v13

    :goto_35
    if-eq v13, v4, :cond_58

    if-eq v13, v5, :cond_51

    invoke-virtual {v0, v11}, LfC;->Z(I)V

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    goto :goto_33

    :cond_51
    const v2, -0x4792b755

    invoke-static {v0, v10, v0, v12, v2}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object v2

    invoke-static {v2, v7, v4, v0, v8}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v4

    if-eqz v4, :cond_53

    instance-of v10, v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v10, :cond_52

    move-object v4, v6

    :cond_52
    check-cast v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_36

    :cond_53
    move-object v4, v6

    :goto_36
    invoke-static {v2, v7, v12, v0, v8}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v2

    if-eqz v2, :cond_55

    instance-of v7, v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-nez v7, :cond_54

    move-object v2, v6

    :cond_54
    check-cast v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    goto :goto_37

    :cond_55
    move-object v2, v6

    :goto_37
    if-eqz v4, :cond_56

    if-eqz v2, :cond_56

    new-instance v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v5, v4, v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_38

    :cond_56
    if-eqz v2, :cond_57

    new-instance v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v4, v2, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v5, v4

    goto :goto_38

    :cond_57
    move-object v5, v6

    :goto_38
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    goto :goto_3a

    :cond_58
    const v2, 0x2e6c79e3

    invoke-virtual {v0, v2}, LfC;->Z(I)V

    invoke-virtual {v0, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_59

    if-ne v4, v15, :cond_5b

    :cond_59
    new-instance v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v7}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v7

    invoke-direct {v4, v7, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {v2, v4, v6, v5, v6}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v4

    instance-of v4, v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;

    if-eqz v4, :cond_5a

    move-object v4, v2

    goto :goto_39

    :cond_5a
    move-object v4, v6

    :goto_39
    invoke-virtual {v0, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5b
    move-object v5, v4

    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    :goto_3a
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    :goto_3b
    if-eqz v5, :cond_5c

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v2

    instance-of v2, v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    if-eqz v2, :cond_5c

    move-object v6, v5

    :cond_5c
    invoke-virtual {v0, v12}, LfC;->p(Z)V

    :goto_3c
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v15, :cond_5d

    new-instance v2, Lcom/adapty/ui/internal/ui/GradientProvidersKt$rememberAssetBasedGradientAnimation$1$1;

    invoke-direct {v2, v1, v9, v3, v6}, Lcom/adapty/ui/internal/ui/GradientProvidersKt$rememberAssetBasedGradientAnimation$1$1;-><init>(Ld02;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)V

    invoke-static {v2}, Lje0;->t(Lte0;)LrR;

    move-result-object v2

    invoke-virtual {v0, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5d
    check-cast v2, Ld02;

    invoke-virtual {v0, v12}, LfC;->p(Z)V

    return-object v2
.end method

.method public static final rememberGradientProvider(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/BrushProvider;
    .locals 1

    const-string p2, "baseProps"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LfC;

    const p2, 0x2e73c381

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    .line 1
    sget-object p2, Lcom/adapty/ui/internal/ui/attributes/Animation$Role;->Background:Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    const/16 v0, 0x38

    invoke-static {p0, p2, p1, v0}, Lcom/adapty/ui/internal/ui/GradientProvidersKt;->rememberGradientProvider(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Lcom/adapty/ui/internal/ui/element/BrushProvider;

    move-result-object p0

    const/4 p2, 0x0

    .line 2
    invoke-virtual {p1, p2}, LfC;->p(Z)V

    return-object p0
.end method

.method public static final rememberGradientProvider(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Lcom/adapty/ui/internal/ui/element/BrushProvider;
    .locals 5

    const-string v0, "baseProps"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "role"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LfC;

    const v0, 0x61ca3e7d

    invoke-virtual {p2, v0}, LfC;->Z(I)V

    .line 3
    invoke-static {}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->getLocalActiveAnimations()Ldv1;

    move-result-object v0

    .line 4
    invoke-virtual {p2, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    .line 5
    check-cast v0, Ld02;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/event/AnimationPlayback;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/event/AnimationPlayback;->getAnimations()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_3

    check-cast v0, Ljava/lang/Iterable;

    .line 6
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 7
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lcom/adapty/ui/internal/ui/attributes/Animation;

    .line 8
    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v4

    if-ne v4, p1, :cond_0

    .line 9
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 10
    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    move-object v2, v1

    :goto_1
    if-eqz v2, :cond_3

    .line 11
    new-instance v0, Lcom/adapty/ui/internal/ui/GradientProvidersKt$rememberGradientProvider$$inlined$sortedBy$1;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/GradientProvidersKt$rememberGradientProvider$$inlined$sortedBy$1;-><init>()V

    invoke-static {v0, v2}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    .line 12
    :cond_3
    move-object v0, v1

    check-cast v0, Ljava/util/Collection;

    const/4 v2, 0x0

    if-eqz v0, :cond_5

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    const v0, -0x3c0cf788

    invoke-virtual {p2, v0}, LfC;->Z(I)V

    shl-int/lit8 p3, p3, 0x3

    and-int/lit16 p3, p3, 0x380

    or-int/lit8 p3, p3, 0x48

    .line 13
    invoke-static {v1, p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/GradientProvidersKt;->rememberAssetBasedGradientAnimation(Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Ld02;

    move-result-object p0

    .line 14
    new-instance p1, Lcom/adapty/ui/internal/ui/element/BrushProvider;

    invoke-direct {p1, p0}, Lcom/adapty/ui/internal/ui/element/BrushProvider;-><init>(Ld02;)V

    .line 15
    invoke-virtual {p2, v2}, LfC;->p(Z)V

    goto/16 :goto_5

    :cond_5
    :goto_2
    const v0, -0x3c0cf709

    .line 16
    invoke-virtual {p2, v0}, LfC;->Z(I)V

    and-int/lit8 p3, p3, 0x70

    const/16 v0, 0x8

    or-int/2addr p3, v0

    .line 17
    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/GradientProvidersKt;->pendingAppearStartBrush(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)LRq;

    move-result-object p3

    const v1, -0x3c0cf6d5

    invoke-virtual {p2, v1}, LfC;->Z(I)V

    if-nez p3, :cond_9

    .line 18
    invoke-virtual {p2, v2}, LfC;->p(Z)V

    .line 19
    sget-object p3, Lcom/adapty/ui/internal/ui/GradientProvidersKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p3, p1

    const/4 p3, 0x1

    if-eq p1, p3, :cond_7

    const/4 p3, 0x2

    if-eq p1, p3, :cond_6

    const p0, -0x3c0cf593

    .line 20
    invoke-virtual {p2, p0}, LfC;->Z(I)V

    .line 21
    invoke-virtual {p2, v2}, LfC;->p(Z)V

    .line 22
    new-instance p0, Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Static;

    sget-object p1, LRq;->Companion:LPq;

    .line 23
    sget-wide v0, Lzz;->f:J

    .line 24
    invoke-static {p1, v0, v1}, Lcom/adapty/ui/internal/utils/ColorKt;->color-4WTKRHQ(LPq;J)LRq;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Static;-><init>(Ljava/lang/Object;)V

    goto :goto_3

    :cond_6
    const p1, -0x3c0cf5d3

    .line 25
    invoke-virtual {p2, p1}, LfC;->Z(I)V

    invoke-static {p0, p2, v0}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->borderGradientBehaviour(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/AnimationBehavior;

    move-result-object p0

    .line 26
    invoke-virtual {p2, v2}, LfC;->p(Z)V

    goto :goto_3

    :cond_7
    const p1, -0x3c0cf616

    .line 27
    invoke-virtual {p2, p1}, LfC;->Z(I)V

    invoke-static {p0, p2, v0}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->gradientBehaviour(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/AnimationBehavior;

    move-result-object p0

    .line 28
    invoke-virtual {p2, v2}, LfC;->p(Z)V

    .line 29
    :goto_3
    instance-of p1, p0, Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Static;

    if-eqz p1, :cond_8

    const p1, -0x3c0cf517

    invoke-virtual {p2, p1}, LfC;->Z(I)V

    .line 30
    check-cast p0, Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Static;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/AnimationBehavior$Static;->getValue()Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0, p2}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object p0

    .line 31
    new-instance p1, Lcom/adapty/ui/internal/ui/element/BrushProvider;

    invoke-direct {p1, p0}, Lcom/adapty/ui/internal/ui/element/BrushProvider;-><init>(Ld02;)V

    .line 32
    invoke-virtual {p2, v2}, LfC;->p(Z)V

    goto :goto_4

    :cond_8
    const p0, -0x3c0cf487

    .line 33
    invoke-virtual {p2, p0}, LfC;->Z(I)V

    .line 34
    sget-object p0, LRq;->Companion:LPq;

    .line 35
    sget-wide v0, Lzz;->f:J

    .line 36
    invoke-static {p0, v0, v1}, Lcom/adapty/ui/internal/utils/ColorKt;->color-4WTKRHQ(LPq;J)LRq;

    move-result-object p0

    invoke-static {p0, p2}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object p0

    .line 37
    new-instance p1, Lcom/adapty/ui/internal/ui/element/BrushProvider;

    invoke-direct {p1, p0}, Lcom/adapty/ui/internal/ui/element/BrushProvider;-><init>(Ld02;)V

    .line 38
    invoke-virtual {p2, v2}, LfC;->p(Z)V

    .line 39
    :goto_4
    invoke-virtual {p2, v2}, LfC;->p(Z)V

    .line 40
    :goto_5
    invoke-virtual {p2, v2}, LfC;->p(Z)V

    return-object p1

    .line 41
    :cond_9
    new-instance p0, Lcom/adapty/ui/internal/ui/element/BrushProvider;

    invoke-static {p3, p2}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/ui/element/BrushProvider;-><init>(Ld02;)V

    .line 42
    invoke-virtual {p2, v2}, LfC;->p(Z)V

    invoke-virtual {p2, v2}, LfC;->p(Z)V

    invoke-virtual {p2, v2}, LfC;->p(Z)V

    return-object p0
.end method
