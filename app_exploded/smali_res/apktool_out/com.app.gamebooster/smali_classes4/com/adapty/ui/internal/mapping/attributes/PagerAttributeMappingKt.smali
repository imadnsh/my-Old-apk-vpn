.class public final Lcom/adapty/ui/internal/mapping/attributes/PagerAttributeMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u0002H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0007H\u0000\u001a\u0014\u0010\u0008\u001a\u00020\t*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0007H\u0000\u00a8\u0006\n"
    }
    d2 = {
        "toInteractionBehavior",
        "Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;",
        "",
        "toPageSize",
        "Lcom/adapty/ui/internal/ui/attributes/PageSize;",
        "toPagerAnimation",
        "Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;",
        "",
        "toPagerIndicator",
        "Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;",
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
.method public static final toInteractionBehavior(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;
    .locals 1

    const-string v0, "none"

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;->NONE:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    return-object p0

    :cond_0
    const-string v0, "cancel_animation"

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;->CANCEL_ANIMATION:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    return-object p0

    :cond_1
    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;->PAUSE_ANIMATION:Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;

    return-object p0
.end method

.method public static final toPageSize(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/PageSize;
    .locals 2

    instance-of v0, p0, Ljava/util/Map;

    if-eqz v0, :cond_2

    move-object v0, p0

    check-cast v0, Ljava/util/Map;

    const-string v1, "parent"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/Number;

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/Number;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    new-instance p0, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;-><init>(F)V

    return-object p0

    :cond_1
    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toDimUnit(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)V

    return-object v0

    :cond_2
    if-eqz p0, :cond_3

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toDimUnit(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    if-eqz p0, :cond_3

    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)V

    return-object v0

    :cond_3
    new-instance p0, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;-><init>(F)V

    return-object p0
.end method

.method public static final toPagerAnimation(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "start_delay"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/Number;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/Number;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    :goto_1
    move-wide v4, v0

    goto :goto_2

    :cond_1
    const-wide/16 v0, 0x0

    goto :goto_1

    :goto_2
    const-string v0, "after_interaction_delay"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/Number;

    if-eqz v1, :cond_2

    check-cast v0, Ljava/lang/Number;

    goto :goto_3

    :cond_2
    move-object v0, v2

    :goto_3
    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    :goto_4
    move-wide v6, v0

    goto :goto_5

    :cond_3
    const-wide/16 v0, 0xbb8

    goto :goto_4

    :goto_5
    const-string v0, "page_transition"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/util/Map;

    if-eqz v1, :cond_4

    check-cast v0, Ljava/util/Map;

    goto :goto_6

    :cond_4
    move-object v0, v2

    :goto_6
    if-eqz v0, :cond_6

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toTransition(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/attributes/Transition;

    move-result-object v0

    if-nez v0, :cond_5

    goto :goto_8

    :cond_5
    :goto_7
    move-object v8, v0

    goto :goto_9

    :cond_6
    :goto_8
    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/Transition;

    new-instance v1, Lcom/adapty/ui/internal/ui/attributes/Interpolator$Named;

    const-string v3, "ease_in_out"

    invoke-direct {v1, v3}, Lcom/adapty/ui/internal/ui/attributes/Interpolator$Named;-><init>(Ljava/lang/String;)V

    const/high16 v3, 0x43960000    # 300.0f

    const/4 v8, 0x0

    invoke-direct {v0, v3, v8, v1}, Lcom/adapty/ui/internal/ui/attributes/Transition;-><init>(FFLcom/adapty/ui/internal/ui/attributes/Interpolator;)V

    goto :goto_7

    :goto_9
    const-string v0, "repeat_transition"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Ljava/util/Map;

    if-eqz v0, :cond_7

    check-cast p0, Ljava/util/Map;

    goto :goto_a

    :cond_7
    move-object p0, v2

    :goto_a
    if-eqz p0, :cond_8

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toTransition(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/attributes/Transition;

    move-result-object v2

    :cond_8
    move-object v9, v2

    new-instance v3, Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;

    invoke-direct/range {v3 .. v9}, Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;-><init>(JJLcom/adapty/ui/internal/ui/attributes/Transition;Lcom/adapty/ui/internal/ui/attributes/Transition;)V

    return-object v3
.end method

.method public static final toPagerIndicator(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "layout"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    const-string v1, "overlaid"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;->OVERLAID:Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;

    :goto_1
    move-object v4, v0

    goto :goto_2

    :cond_1
    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;->STACKED:Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;

    goto :goto_1

    :goto_2
    const-string v0, "v_align"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;->BOTTOM:Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVerticalAlign(Ljava/lang/Object;Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;)Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;

    move-result-object v5

    const-string v0, "dot_size"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/Number;

    if-eqz v1, :cond_2

    check-cast v0, Ljava/lang/Number;

    goto :goto_3

    :cond_2
    move-object v0, v2

    :goto_3
    const/high16 v1, 0x40c00000    # 6.0f

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    move v7, v0

    goto :goto_4

    :cond_3
    move v7, v1

    :goto_4
    const-string v0, "spacing"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v3, v0, Ljava/lang/Number;

    if-eqz v3, :cond_4

    move-object v2, v0

    check-cast v2, Ljava/lang/Number;

    :cond_4
    if-eqz v2, :cond_5

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v0

    move v8, v0

    goto :goto_5

    :cond_5
    move v8, v1

    :goto_5
    const-string v0, "padding"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toEdgeEntities(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    move-result-object v0

    if-nez v0, :cond_6

    goto :goto_7

    :cond_6
    :goto_6
    move-object v6, v0

    goto :goto_8

    :cond_7
    :goto_7
    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;-><init>(F)V

    goto :goto_6

    :goto_8
    const-string v0, "color"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_9

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v0

    if-nez v0, :cond_8

    goto :goto_a

    :cond_8
    :goto_9
    move-object v9, v0

    goto :goto_b

    :cond_9
    :goto_a
    sget-object v0, Lcom/adapty/ui/internal/utils/VisualValue;->Companion:Lcom/adapty/ui/internal/utils/VisualValue$Companion;

    new-instance v1, Lcom/adapty/ui/internal/utils/StringSource$Value;

    const-string v2, "#FFFFFFFF"

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/utils/StringSource$Value;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/utils/VisualValue$Companion;->any(Lcom/adapty/ui/internal/utils/StringSource;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v0

    goto :goto_9

    :goto_b
    const-string v0, "selected_color"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_b

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object p0

    if-nez p0, :cond_a

    goto :goto_d

    :cond_a
    :goto_c
    move-object v10, p0

    goto :goto_e

    :cond_b
    :goto_d
    sget-object p0, Lcom/adapty/ui/internal/utils/VisualValue;->Companion:Lcom/adapty/ui/internal/utils/VisualValue$Companion;

    new-instance v0, Lcom/adapty/ui/internal/utils/StringSource$Value;

    const-string v1, "#D3D3D3FF"

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/utils/StringSource$Value;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/adapty/ui/internal/utils/VisualValue$Companion;->any(Lcom/adapty/ui/internal/utils/StringSource;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object p0

    goto :goto_c

    :goto_e
    new-instance v3, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;

    invoke-direct/range {v3 .. v10}, Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;-><init>(Lcom/adapty/ui/internal/ui/attributes/PagerIndicator$Layout;Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;FFLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;)V

    return-object v3
.end method
