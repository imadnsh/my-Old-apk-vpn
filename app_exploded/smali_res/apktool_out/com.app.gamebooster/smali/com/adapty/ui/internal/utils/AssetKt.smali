.class public final Lcom/adapty/ui/internal/utils/AssetKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\u001a(\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\n\u0008\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u0002H\u0081\u0008\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0002H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\n*\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;",
        "T",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;",
        "resolveAsset",
        "(Lcom/adapty/ui/internal/utils/VisualValue;LXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;",
        "LDz;",
        "resolveColorFilter",
        "(Lcom/adapty/ui/internal/utils/VisualValue;LXB;I)LDz;",
        "Lcom/adapty/ui/internal/utils/StringSource;",
        "",
        "resolve",
        "(Lcom/adapty/ui/internal/utils/StringSource;LXB;I)Ljava/lang/String;",
        "",
        "toBindingString",
        "(Ljava/lang/Object;)Ljava/lang/String;",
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
.method public static final resolve(Lcom/adapty/ui/internal/utils/StringSource;LXB;I)Ljava/lang/String;
    .locals 1
    .annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
    .end annotation

    const-string p2, "<this>"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LfC;

    const p2, -0x37fcb3c1

    invoke-virtual {p1, p2}, LfC;->Z(I)V

    instance-of p2, p0, Lcom/adapty/ui/internal/utils/StringSource$Value;

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    check-cast p0, Lcom/adapty/ui/internal/utils/StringSource$Value;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/utils/StringSource$Value;->getValue()Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_0
    instance-of p2, p0, Lcom/adapty/ui/internal/utils/StringSource$Binding;

    if-eqz p2, :cond_2

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->resolveState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;

    move-result-object p2

    check-cast p0, Lcom/adapty/ui/internal/utils/Binding;

    invoke-static {p2, p0, p1, v0}, Lcom/adapty/ui/internal/script/StateHandlerKt;->get(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-static {p0}, Lcom/adapty/ui/internal/utils/AssetKt;->toBindingString(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    :goto_0
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    return-object p0

    :cond_2
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static final resolveAsset(Lcom/adapty/ui/internal/utils/VisualValue;LXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;
    .locals 4
    .annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;",
            ">(",
            "Lcom/adapty/ui/internal/utils/VisualValue;",
            "LXB;",
            "I)",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "TT;>;"
        }
    .end annotation

    const-string p2, "<this>"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LfC;

    const p2, 0x35dd10f2

    const/4 v0, 0x0

    invoke-static {p1, p2, p0, p1, v0}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object p2

    const/4 v1, 0x0

    if-nez p2, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v3

    invoke-interface {v3, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_2
    move-object v2, v1

    :goto_0
    check-cast v2, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v2, :cond_3

    const/4 p0, -0x1

    goto :goto_1

    :cond_3
    sget-object p0, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget p0, p0, v2

    :goto_1
    const/4 v2, 0x1

    const/4 v3, 0x2

    if-eq p0, v2, :cond_7

    if-eq p0, v3, :cond_4

    const p0, -0x60dd23f5

    invoke-virtual {p1, p0}, LfC;->Z(I)V

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    goto :goto_2

    :cond_4
    const p0, 0x2e6c7a8f

    const v3, -0x4792b755

    invoke-static {p1, p0, p1, v0, v3}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object p0

    const/16 v3, 0x188

    invoke-static {p0, p2, v2, p1, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v2

    if-nez v2, :cond_6

    invoke-static {p0, p2, v0, p1, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p0

    if-nez p0, :cond_5

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    goto :goto_2

    :cond_5
    invoke-static {}, Lbz0;->c0()V

    throw v1

    :cond_6
    invoke-static {}, Lbz0;->c0()V

    throw v1

    :cond_7
    const p0, 0x2e6c79e3

    invoke-virtual {p1, p0}, LfC;->Z(I)V

    invoke-virtual {p1, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p0, :cond_8

    sget-object p0, LWB;->a:LZ81;

    if-eq v2, p0, :cond_8

    move-object v1, v2

    check-cast v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    :goto_2
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    return-object v1

    :cond_8
    new-instance p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {p2}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result p2

    invoke-direct {p1, p2, v1, v3, v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, p1, v1, v3, v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    invoke-static {}, Lbz0;->c0()V

    throw v1
.end method

.method public static final resolveColorFilter(Lcom/adapty/ui/internal/utils/VisualValue;LXB;I)LDz;
    .locals 10

    const-string p2, "<this>"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LfC;

    const p2, -0x6e10fb7

    const/4 v0, 0x0

    invoke-static {p1, p2, p0, p1, v0}, LLz;->h(LfC;ILcom/adapty/ui/internal/utils/VisualValue;LfC;I)Ljava/lang/String;

    move-result-object p2

    const/4 v1, 0x0

    if-nez p2, :cond_0

    goto/16 :goto_a

    :cond_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v4

    invoke-interface {v4, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_0

    :cond_2
    move-object v3, v1

    :goto_0
    check-cast v3, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    const/4 v2, -0x1

    if-nez v3, :cond_3

    move v3, v2

    goto :goto_1

    :cond_3
    sget-object v4, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v3, v4, v3

    :goto_1
    const/4 v4, 0x5

    sget-object v5, LWB;->a:LZ81;

    const/4 v6, 0x1

    if-eq v3, v6, :cond_17

    const/4 p2, 0x2

    if-eq v3, p2, :cond_4

    const p0, -0x484db79c

    invoke-virtual {p1, p0}, LfC;->Z(I)V

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    goto/16 :goto_a

    :cond_4
    const v3, 0x58819dcf

    invoke-virtual {p1, v3}, LfC;->Z(I)V

    invoke-static {p1}, Lbz0;->L(LXB;)Z

    move-result v3

    const v7, 0x35dd10f2

    invoke-virtual {p1, v7}, LfC;->Z(I)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/utils/VisualValue;->getSource()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object v7

    invoke-static {v7, p1, v0}, Lcom/adapty/ui/internal/utils/AssetKt;->resolve(Lcom/adapty/ui/internal/utils/StringSource;LXB;I)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_5

    :goto_2
    move-object p2, v1

    goto/16 :goto_9

    :cond_5
    invoke-virtual {p0}, Lcom/adapty/ui/internal/utils/VisualValue;->getOrderedTypes()Ljava/util/Set;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual {v9}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->getCondition()Lkotlin/jvm/functions/Function1;

    move-result-object v9

    invoke-interface {v9, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    if-eqz v9, :cond_6

    goto :goto_3

    :cond_7
    move-object v8, v1

    :goto_3
    check-cast v8, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    if-nez v8, :cond_8

    goto :goto_4

    :cond_8
    sget-object p0, Lcom/adapty/ui/internal/utils/AssetKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, p0, v2

    :goto_4
    if-eq v2, v6, :cond_10

    if-eq v2, p2, :cond_9

    const p0, -0x60dd23f5

    invoke-virtual {p1, p0}, LfC;->Z(I)V

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    goto :goto_2

    :cond_9
    const p0, 0x2e6c7a8f

    const v2, -0x4792b755

    invoke-static {p1, p0, p1, v0, v2}, LLz;->o(LfC;ILfC;II)Ljava/util/Map;

    move-result-object p0

    const/16 v2, 0x188

    invoke-static {p0, v7, v6, p1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v6

    if-eqz v6, :cond_b

    instance-of v8, v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-nez v8, :cond_a

    move-object v6, v1

    :cond_a
    check-cast v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    goto :goto_5

    :cond_b
    move-object v6, v1

    :goto_5
    invoke-static {p0, v7, v0, p1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p0

    if-eqz p0, :cond_d

    instance-of v2, p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-nez v2, :cond_c

    move-object p0, v1

    :cond_c
    check-cast p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    goto :goto_6

    :cond_d
    move-object p0, v1

    :goto_6
    if-eqz v6, :cond_e

    if-eqz p0, :cond_e

    new-instance p2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {p2, v6, p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V

    goto :goto_7

    :cond_e
    if-eqz p0, :cond_f

    new-instance v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-direct {v2, p0, v1, p2, v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object p2, v2

    goto :goto_7

    :cond_f
    move-object p2, v1

    :goto_7
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    goto :goto_9

    :cond_10
    const p0, 0x2e6c79e3

    invoke-virtual {p1, p0}, LfC;->Z(I)V

    invoke-virtual {p1, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p0, :cond_11

    if-ne v2, v5, :cond_13

    :cond_11
    new-instance p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    new-instance v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    invoke-static {v7}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result v6

    invoke-direct {v2, v6, v1, p2, v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;-><init>(ILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, v2, v1, p2, v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;->getMain()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p2

    instance-of p2, p2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz p2, :cond_12

    move-object v2, p0

    goto :goto_8

    :cond_12
    move-object v2, v1

    :goto_8
    invoke-virtual {p1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_13
    move-object p2, v2

    check-cast p2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    :goto_9
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    invoke-virtual {p1, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p0, :cond_14

    if-ne v2, v5, :cond_16

    :cond_14
    if-eqz p2, :cond_15

    invoke-static {p2}, Lcom/adapty/ui/internal/ui/attributes/ShapeKt;->toComposeFill(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;

    move-result-object p0

    if-eqz p0, :cond_15

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;->getColor-0d7_KjU()J

    move-result-wide v1

    new-instance p0, LPo;

    invoke-direct {p0, v1, v2, v4}, LPo;-><init>(JI)V

    move-object v1, p0

    :cond_15
    invoke-virtual {p1, v1}, LfC;->j0(Ljava/lang/Object;)V

    move-object v2, v1

    :cond_16
    move-object v1, v2

    check-cast v1, LDz;

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    goto :goto_a

    :cond_17
    const p0, 0x58819d48

    invoke-virtual {p1, p0}, LfC;->Z(I)V

    invoke-virtual {p1, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez p0, :cond_18

    if-ne v1, v5, :cond_19

    :cond_18
    invoke-static {p2}, Lcom/adapty/ui/internal/utils/ColorKt;->parseColorInt(Ljava/lang/String;)I

    move-result p0

    invoke-static {p0}, LyB2;->e(I)J

    move-result-wide v1

    new-instance p0, LPo;

    invoke-direct {p0, v1, v2, v4}, LPo;-><init>(JI)V

    invoke-virtual {p1, p0}, LfC;->j0(Ljava/lang/Object;)V

    move-object v1, p0

    :cond_19
    check-cast v1, LDz;

    invoke-virtual {p1, v0}, LfC;->p(Z)V

    :goto_a
    invoke-virtual {p1, v0}, LfC;->p(Z)V

    return-object v1
.end method

.method private static final toBindingString(Ljava/lang/Object;)Ljava/lang/String;
    .locals 6

    instance-of v0, p0, Ljava/lang/String;

    if-eqz v0, :cond_0

    check-cast p0, Ljava/lang/String;

    return-object p0

    :cond_0
    instance-of v0, p0, Ljava/lang/Number;

    if-eqz v0, :cond_2

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    double-to-long v2, v0

    long-to-double v4, v2

    cmpg-double p0, v0, v4

    if-nez p0, :cond_1

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    instance-of v0, p0, Ljava/lang/Boolean;

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_3
    const/4 p0, 0x0

    return-object p0
.end method
