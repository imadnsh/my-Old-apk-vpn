.class public final Lcom/adapty/ui/internal/mapping/element/PagerElementMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a{\u0010\u000f\u001a\u00020\u000c*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u0002`\u00032\u0016\u0010\u0008\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\t2&\u0010\u000e\u001a\"\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0000\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u000bj\u0002`\rH\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "assets",
        "",
        "",
        "Lcom/adapty/ui/internal/mapping/element/StateMap;",
        "stateMap",
        "",
        "inheritShrink",
        "Lkotlin/Function2;",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "Lcom/adapty/ui/internal/mapping/element/ChildMapperShrinkable;",
        "childMapper",
        "toPagerElement",
        "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;",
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
.method public static final toPagerElement(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;I",
            "Lkotlin/jvm/functions/Function2;",
            ")",
            "Lcom/adapty/ui/internal/ui/element/UIElement;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assets"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "stateMap"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "childMapper"

    invoke-static {p4, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v10

    const-string p1, "page_width"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/adapty/ui/internal/mapping/attributes/PagerAttributeMappingKt;->toPageSize(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/PageSize;

    move-result-object v1

    const-string p1, "page_height"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/adapty/ui/internal/mapping/attributes/PagerAttributeMappingKt;->toPageSize(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/PageSize;

    move-result-object v2

    const-string p1, "page_padding"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    invoke-static {p1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toEdgeEntities(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    move-result-object p1

    move-object v3, p1

    goto :goto_0

    :cond_0
    move-object v3, p2

    :goto_0
    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractSpacingOrNull(Ljava/util/Map;)Ljava/lang/Float;

    move-result-object v4

    const-string p1, "content"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Ljava/util/List;

    if-eqz v0, :cond_1

    check-cast p1, Ljava/util/List;

    goto :goto_1

    :cond_1
    move-object p1, p2

    :goto_1
    if-eqz p1, :cond_5

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    instance-of v6, v5, Ljava/util/Map;

    if-eqz v6, :cond_3

    check-cast v5, Ljava/util/Map;

    goto :goto_3

    :cond_3
    move-object v5, p2

    :goto_3
    if-eqz v5, :cond_4

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {p4, v5, v6}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/ui/internal/ui/element/UIElement;

    goto :goto_4

    :cond_4
    move-object v5, p2

    :goto_4
    if-eqz v5, :cond_2

    invoke-interface {v0, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    move-object v0, p2

    :cond_6
    invoke-static {v0, v10}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->shouldSkipContainer(Ljava/util/Collection;Lcom/adapty/ui/internal/ui/element/BaseProps;)Z

    move-result p1

    if-eqz p1, :cond_7

    sget-object p0, Lcom/adapty/ui/internal/ui/element/SkippedElement;->INSTANCE:Lcom/adapty/ui/internal/ui/element/SkippedElement;

    return-object p0

    :cond_7
    if-nez v0, :cond_8

    sget-object v0, Ls00;->a:Ls00;

    :cond_8
    move-object v5, v0

    const-string p1, "page_control"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p3, p1, Ljava/util/Map;

    if-eqz p3, :cond_9

    check-cast p1, Ljava/util/Map;

    goto :goto_5

    :cond_9
    move-object p1, p2

    :goto_5
    if-eqz p1, :cond_a

    invoke-static {p1}, Lcom/adapty/ui/internal/mapping/attributes/PagerAttributeMappingKt;->toPagerIndicator(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    move-result-object p1

    move-object v6, p1

    goto :goto_6

    :cond_a
    move-object v6, p2

    :goto_6
    const-string p1, "animation"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p3, p1, Ljava/util/Map;

    if-eqz p3, :cond_b

    check-cast p1, Ljava/util/Map;

    goto :goto_7

    :cond_b
    move-object p1, p2

    :goto_7
    if-eqz p1, :cond_c

    invoke-static {p1}, Lcom/adapty/ui/internal/mapping/attributes/PagerAttributeMappingKt;->toPagerAnimation(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;

    move-result-object p1

    move-object v7, p1

    goto :goto_8

    :cond_c
    move-object v7, p2

    :goto_8
    const-string p1, "interaction"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/adapty/ui/internal/mapping/attributes/PagerAttributeMappingKt;->toInteractionBehavior(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    move-result-object v8

    const-string p1, "page_index"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_d

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toTwoWayBinding(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object p2

    :cond_d
    move-object v9, p2

    new-instance v0, Lcom/adapty/ui/internal/ui/element/PagerElement;

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/element/PagerElement;-><init>(Lcom/adapty/ui/internal/ui/attributes/PageSize;Lcom/adapty/ui/internal/ui/attributes/PageSize;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Ljava/lang/Float;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    return-object v0
.end method
