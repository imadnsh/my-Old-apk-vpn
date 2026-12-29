.class public final Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a\u001b\u0010\u0002\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0000H\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u001b\u0010\n\u001a\u00020\t*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0000H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\r*\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u000f\u001a\u001d\u0010\u0011\u001a\u0004\u0018\u00010\r*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0000H\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0000H\u0000\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\'\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a/\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001d2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001f0\u0000j\u0002` H\u0000\u00a2\u0006\u0004\u0008#\u0010$\u001a\u0015\u0010&\u001a\u00020\u001a*\u0004\u0018\u00010%H\u0002\u00a2\u0006\u0004\u0008&\u0010\'\u001a\u0015\u0010&\u001a\u00020\u001a*\u0004\u0018\u00010(H\u0002\u00a2\u0006\u0004\u0008&\u0010)\u00a8\u0006*"
    }
    d2 = {
        "",
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "extractBaseProps",
        "(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "",
        "Lcom/adapty/ui/internal/ui/event/EventHandler;",
        "Lcom/adapty/ui/internal/mapping/element/OnAppearAnimationStarts;",
        "deriveOnAppearAnimationStarts",
        "(Ljava/util/List;)Lcom/adapty/ui/internal/mapping/element/OnAppearAnimationStarts;",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "toTextAttributes",
        "(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "",
        "",
        "toFloatOrNull",
        "(Ljava/lang/Object;)Ljava/lang/Float;",
        "toWeightOrNull",
        "extractSpacingOrNull",
        "(Ljava/util/Map;)Ljava/lang/Float;",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;",
        "toOnOverflowMode",
        "(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;",
        "",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "content",
        "baseProps",
        "",
        "shouldSkipContainer",
        "(Ljava/util/Collection;Lcom/adapty/ui/internal/ui/element/BaseProps;)Z",
        "",
        "assetId",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "assets",
        "LTi2;",
        "checkAsset",
        "(Ljava/lang/String;Ljava/util/Map;)V",
        "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;",
        "isNullOrEmpty",
        "(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;)Z",
        "Lcom/adapty/ui/internal/ui/attributes/DimSpec;",
        "(Lcom/adapty/ui/internal/ui/attributes/DimSpec;)Z",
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
.method public static final checkAsset(Ljava/lang/String;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;)V"
        }
    .end annotation

    const-string v0, "assetId"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assets"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    return-void

    :cond_0
    const-string p1, "asset_id ("

    const-string v0, ") does not exist"

    invoke-static {p1, p0, v0}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-static {v1, p0, p1, v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0
.end method

.method private static final deriveOnAppearAnimationStarts(Ljava/util/List;)Lcom/adapty/ui/internal/mapping/element/OnAppearAnimationStarts;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/EventHandler;",
            ">;)",
            "Lcom/adapty/ui/internal/mapping/element/OnAppearAnimationStarts;"
        }
    .end annotation

    const/4 v0, 0x3

    const/4 v1, 0x0

    invoke-static {p0, v1, v1, v0, v1}, Lcom/adapty/ui/internal/ui/event/EventHandlerKt;->appearAnimations$default(Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/List;

    move-result-object p0

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    if-nez p0, :cond_1

    return-object v1

    :cond_1
    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRole()Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    move-result-object v3

    sget-object v4, Lcom/adapty/ui/internal/ui/attributes/Animation$Role;->Box:Lcom/adapty/ui/internal/ui/attributes/Animation$Role;

    if-ne v3, v4, :cond_2

    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_4

    move-object v0, v1

    goto :goto_2

    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_5

    goto :goto_2

    :cond_5
    move-object v2, v0

    check-cast v2, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v2

    :cond_6
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v4

    if-le v2, v4, :cond_7

    move-object v0, v3

    move v2, v4

    :cond_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_6

    :goto_2
    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/Animation;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object p0

    goto :goto_3

    :cond_8
    move-object p0, v1

    :goto_3
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/attributes/Box;

    if-eqz v0, :cond_9

    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/Box;

    goto :goto_4

    :cond_9
    move-object p0, v1

    :goto_4
    if-eqz p0, :cond_a

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Box;->getWidth()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v0

    goto :goto_5

    :cond_a
    move-object v0, v1

    :goto_5
    if-eqz p0, :cond_b

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/Box;->getHeight()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    goto :goto_6

    :cond_b
    move-object p0, v1

    :goto_6
    if-nez v0, :cond_c

    if-nez p0, :cond_c

    return-object v1

    :cond_c
    new-instance v1, Lcom/adapty/ui/internal/mapping/element/OnAppearAnimationStarts;

    invoke-direct {v1, v0, p0}, Lcom/adapty/ui/internal/mapping/element/OnAppearAnimationStarts;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimUnit;)V

    return-object v1
.end method

.method public static final extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 14
    .annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "box"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/EventHandlerMappingKt;->extractEventHandlers(Ljava/util/Map;)Ljava/util/List;

    move-result-object v13

    const/4 v1, 0x0

    if-eqz v13, :cond_0

    invoke-static {v13}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->deriveOnAppearAnimationStarts(Ljava/util/List;)Lcom/adapty/ui/internal/mapping/element/OnAppearAnimationStarts;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-eqz v0, :cond_1

    const-string v3, "width"

    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_1

    sget-object v4, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v3, v4}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toDimSpec(Ljava/lang/Object;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;)Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v3

    goto :goto_1

    :cond_1
    move-object v3, v1

    :goto_1
    if-eqz v0, :cond_2

    const-string v0, "height"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_2

    sget-object v4, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-static {v0, v4}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toDimSpec(Ljava/lang/Object;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;)Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v0

    goto :goto_2

    :cond_2
    move-object v0, v1

    :goto_2
    instance-of v4, v3, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    if-eqz v4, :cond_4

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/mapping/element/OnAppearAnimationStarts;->getWidthStart()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v4

    if-eqz v4, :cond_3

    new-instance v3, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    sget-object v5, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->X:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-direct {v3, v4, v5}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;)V

    goto :goto_3

    :cond_3
    check-cast v3, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    :cond_4
    :goto_3
    instance-of v4, v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    if-eqz v4, :cond_6

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Lcom/adapty/ui/internal/mapping/element/OnAppearAnimationStarts;->getHeightStart()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v2

    if-eqz v2, :cond_5

    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    sget-object v4, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;->Y:Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;

    invoke-direct {v0, v2, v4}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;)V

    goto :goto_4

    :cond_5
    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    :cond_6
    :goto_4
    move-object v2, v1

    new-instance v1, Lcom/adapty/ui/internal/ui/element/BaseProps;

    const-string v4, "weight"

    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_7

    invoke-static {v4}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toWeightOrNull(Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object v4

    goto :goto_5

    :cond_7
    move-object v4, v2

    :goto_5
    const-string v5, "decorator"

    invoke-interface {p0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_8

    invoke-static {v5}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toShape(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/Shape;

    move-result-object v5

    goto :goto_6

    :cond_8
    move-object v5, v2

    :goto_6
    const-string v6, "padding"

    invoke-interface {p0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :cond_9

    invoke-static {v6}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toEdgeEntities(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    move-result-object v6

    goto :goto_7

    :cond_9
    move-object v6, v2

    :goto_7
    const-string v7, "offset"

    invoke-interface {p0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_a

    invoke-static {v7}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toOffset(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/Offset;

    move-result-object v7

    goto :goto_8

    :cond_a
    move-object v7, v2

    :goto_8
    const-string v8, "opacity"

    invoke-interface {p0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    instance-of v9, v8, Ljava/lang/Number;

    if-eqz v9, :cond_b

    check-cast v8, Ljava/lang/Number;

    goto :goto_9

    :cond_b
    move-object v8, v2

    :goto_9
    if-eqz v8, :cond_c

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    goto :goto_a

    :cond_c
    const/high16 v8, 0x3f800000    # 1.0f

    :goto_a
    const-string v9, "focus_id"

    invoke-interface {p0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    instance-of v10, v9, Ljava/lang/String;

    if-eqz v10, :cond_d

    check-cast v9, Ljava/lang/String;

    goto :goto_b

    :cond_d
    move-object v9, v2

    :goto_b
    const-string v10, "rotation"

    invoke-interface {p0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-eqz v10, :cond_e

    invoke-static {v10}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toStaticRotation(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/Rotation;

    move-result-object v10

    goto :goto_c

    :cond_e
    move-object v10, v2

    :goto_c
    const-string v11, "scale"

    invoke-interface {p0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    if-eqz v11, :cond_f

    invoke-static {v11}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toStaticScale(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/Scale;

    move-result-object v11

    goto :goto_d

    :cond_f
    move-object v11, v2

    :goto_d
    const-string v12, "ui_enabled"

    invoke-interface {p0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_10

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toOneWayBinding(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object p0

    move-object v12, p0

    :goto_e
    move-object v2, v3

    move-object v3, v0

    goto :goto_f

    :cond_10
    move-object v12, v2

    goto :goto_e

    :goto_f
    invoke-direct/range {v1 .. v13}, Lcom/adapty/ui/internal/ui/element/BaseProps;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;)V

    return-object v1
.end method

.method public static final extractSpacingOrNull(Ljava/util/Map;)Ljava/lang/Float;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Ljava/lang/Float;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "spacing"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toFloatOrNull(Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    move-result v1

    const/4 v2, 0x0

    cmpg-float v1, v1, v2

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_1

    return-object p0

    :cond_1
    return-object v0
.end method

.method private static final isNullOrEmpty(Lcom/adapty/ui/internal/ui/attributes/DimSpec;)Z
    .locals 2

    .line 5
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    if-nez v0, :cond_0

    const/4 p0, 0x1

    return p0

    .line 6
    :cond_0
    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;->getValue$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    instance-of v0, p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    check-cast p0, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    goto :goto_0

    :cond_1
    move-object p0, v1

    :goto_0
    if-eqz p0, :cond_2

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;->getValue$adapty_ui_release()F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    :cond_2
    const/4 p0, 0x0

    invoke-static {p0, v1}, Lbz0;->j(FLjava/lang/Float;)Z

    move-result p0

    return p0
.end method

.method private static final isNullOrEmpty(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;)Z
    .locals 4

    const/4 v0, 0x1

    if-nez p0, :cond_0

    return v0

    .line 1
    :cond_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getStart()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v1

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getTop()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v2

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getEnd()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object v3

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->getBottom()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    filled-new-array {v1, v2, v3, p0}, [Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    invoke-static {p0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    .line 2
    instance-of v1, p0, Ljava/util/Collection;

    if-eqz v1, :cond_1

    move-object v1, p0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    return v0

    .line 3
    :cond_1
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    .line 4
    instance-of v2, v1, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    const/4 v3, 0x0

    if-eqz v2, :cond_3

    check-cast v1, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;

    goto :goto_0

    :cond_3
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_4

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/DimUnit$Exact;->getValue$adapty_ui_release()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    :cond_4
    const/4 v1, 0x0

    invoke-static {v1, v3}, Lbz0;->j(FLjava/lang/Float;)Z

    move-result v1

    if-nez v1, :cond_2

    const/4 p0, 0x0

    return p0

    :cond_5
    return v0
.end method

.method public static final shouldSkipContainer(Ljava/util/Collection;Lcom/adapty/ui/internal/ui/element/BaseProps;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Lcom/adapty/ui/internal/ui/element/UIElement;",
            ">;",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;",
            ")Z"
        }
    .end annotation

    const-string v0, "baseProps"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p0, :cond_0

    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_1

    :cond_0
    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getPadding$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    move-result-object p0

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->isNullOrEmpty(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;)Z

    move-result p0

    if-eqz p0, :cond_1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object p0

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->isNullOrEmpty(Lcom/adapty/ui/internal/ui/attributes/DimSpec;)Z

    move-result p0

    if-eqz p0, :cond_1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object p0

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->isNullOrEmpty(Lcom/adapty/ui/internal/ui/attributes/DimSpec;)Z

    move-result p0

    if-eqz p0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static final toFloatOrNull(Ljava/lang/Object;)Ljava/lang/Float;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Ljava/lang/Number;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p0, Ljava/lang/Number;

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    :cond_1
    return-object v1
.end method

.method public static final toOnOverflowMode(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "on_overflow"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Ljava/util/List;

    const/4 v1, 0x0

    const-string v2, "scale"

    if-eqz v0, :cond_1

    check-cast p0, Ljava/util/List;

    invoke-interface {p0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    sget-object p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;->SCALE:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    return-object p0

    :cond_0
    return-object v1

    :cond_1
    invoke-static {p0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    sget-object p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;->SCALE:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    return-object p0

    :cond_2
    return-object v1
.end method

.method public static final toTextAttributes(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    const-string v0, "font"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toAssetVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    const-string v3, "size"

    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-static {v3}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toFloatOrNull(Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object v3

    goto :goto_1

    :cond_1
    move-object v3, v2

    :goto_1
    const-string v4, "strike"

    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/Boolean;

    if-eqz v5, :cond_2

    check-cast v4, Ljava/lang/Boolean;

    goto :goto_2

    :cond_2
    move-object v4, v2

    :goto_2
    const/4 v5, 0x0

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    goto :goto_3

    :cond_3
    move v4, v5

    :goto_3
    const-string v6, "underline"

    invoke-interface {p0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    instance-of v7, v6, Ljava/lang/Boolean;

    if-eqz v7, :cond_4

    check-cast v6, Ljava/lang/Boolean;

    goto :goto_4

    :cond_4
    move-object v6, v2

    :goto_4
    if-eqz v6, :cond_5

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    :cond_5
    const-string v6, "text_color"

    invoke-interface {p0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :cond_6

    invoke-static {v6}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v6

    if-nez v6, :cond_8

    :cond_6
    const-string v6, "color"

    invoke-interface {p0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :cond_7

    invoke-static {v6}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v6

    goto :goto_5

    :cond_7
    move-object v6, v2

    :cond_8
    :goto_5
    const-string v7, "text_background"

    invoke-interface {p0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_9

    invoke-static {v7}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v7

    if-nez v7, :cond_b

    :cond_9
    const-string v7, "background"

    invoke-interface {p0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_a

    invoke-static {v7}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v7

    goto :goto_6

    :cond_a
    move-object v7, v2

    :cond_b
    :goto_6
    const-string v8, "tint"

    invoke-interface {p0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    if-eqz v8, :cond_c

    invoke-static {v8}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v8

    goto :goto_7

    :cond_c
    move-object v8, v2

    :goto_7
    const-string v9, "letter_spacing"

    invoke-interface {p0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-eqz v9, :cond_d

    invoke-static {v9}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toFloatOrNull(Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object v9

    goto :goto_8

    :cond_d
    move-object v9, v2

    :goto_8
    const-string v10, "line_height"

    invoke-interface {p0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_e

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toFloatOrNull(Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object v2

    :cond_e
    move-object v10, v2

    move-object v2, v0

    invoke-direct/range {v1 .. v10}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;-><init>(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;Ljava/lang/Float;)V

    return-object v1
.end method

.method public static final toWeightOrNull(Ljava/lang/Object;)Ljava/lang/Float;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toFloatOrNull(Ljava/lang/Object;)Ljava/lang/Float;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    move-result v1

    const/4 v2, 0x0

    cmpg-float v2, v1, v2

    if-lez v2, :cond_0

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    const-string v2, "weight ("

    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ") must be greater than 0"

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v2, 0x1

    invoke-static {v0, p0, v1, v2, v0}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_1
    return-object v0
.end method
