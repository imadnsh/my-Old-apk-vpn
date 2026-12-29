.class public final Lcom/adapty/ui/internal/mapping/element/LinearProgressElementMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u001a,\u0010\u0007\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u00a8\u0006\u0008"
    }
    d2 = {
        "toHorizontalProgressElement",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "",
        "assets",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "toVerticalProgressElement",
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
.method public static final toHorizontalProgressElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;)",
            "Lcom/adapty/ui/internal/ui/element/UIElement;"
        }
    .end annotation

    move-object/from16 v0, p0

    const-string v1, "<this>"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "assets"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "asset_id"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_14

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v6

    if-eqz v6, :cond_14

    const-string v1, "value"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_13

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toOneWayBinding(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object v7

    if-eqz v7, :cond_13

    const-string v1, "duration"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v4, v1, Ljava/lang/Number;

    if-eqz v4, :cond_0

    check-cast v1, Ljava/lang/Number;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_12

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v8

    const-string v1, "action"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/Iterable;

    if-eqz v5, :cond_1

    check-cast v4, Ljava/lang/Iterable;

    goto :goto_1

    :cond_1
    move-object v4, v3

    :goto_1
    if-eqz v4, :cond_6

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    instance-of v9, v5, Ljava/util/Map;

    if-eqz v9, :cond_3

    check-cast v5, Ljava/util/Map;

    goto :goto_3

    :cond_3
    move-object v5, v3

    :goto_3
    if-eqz v5, :cond_4

    invoke-static {v5}, Lcom/adapty/ui/internal/mapping/attributes/InteractiveAttributeMappingKt;->toAction(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/Action;

    move-result-object v5

    goto :goto_4

    :cond_4
    move-object v5, v3

    :goto_4
    if-eqz v5, :cond_2

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    :goto_5
    move-object/from16 v16, v1

    goto :goto_8

    :cond_6
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v4, v1, Ljava/util/Map;

    if-eqz v4, :cond_7

    check-cast v1, Ljava/util/Map;

    goto :goto_6

    :cond_7
    move-object v1, v3

    :goto_6
    if-eqz v1, :cond_8

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/InteractiveAttributeMappingKt;->toAction(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/Action;

    move-result-object v1

    if-eqz v1, :cond_8

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto :goto_7

    :cond_8
    move-object v1, v3

    :goto_7
    if-nez v1, :cond_5

    sget-object v1, Ls00;->a:Ls00;

    goto :goto_5

    :goto_8
    new-instance v4, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    new-instance v5, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;

    const-string v1, "align"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    sget-object v9, Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;->START:Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    invoke-static {v1, v9}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toHorizontalAlign(Ljava/lang/Object;Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;

    move-result-object v1

    invoke-direct {v5, v1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Horizontal;-><init>(Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)V

    const-string v1, "min"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v9, v1, Ljava/lang/Number;

    if-eqz v9, :cond_9

    check-cast v1, Ljava/lang/Number;

    goto :goto_9

    :cond_9
    move-object v1, v3

    :goto_9
    if-eqz v1, :cond_a

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    :goto_a
    move v9, v1

    goto :goto_b

    :cond_a
    const/4 v1, 0x0

    goto :goto_a

    :goto_b
    const-string v1, "max"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v10, v1, Ljava/lang/Number;

    if-eqz v10, :cond_b

    check-cast v1, Ljava/lang/Number;

    goto :goto_c

    :cond_b
    move-object v1, v3

    :goto_c
    if-eqz v1, :cond_c

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    :goto_d
    move v10, v1

    goto :goto_e

    :cond_c
    const/high16 v1, 0x3f800000    # 1.0f

    goto :goto_d

    :goto_e
    const-string v1, "skip_animation_on_overflow"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v11, v1, Ljava/lang/Boolean;

    if-eqz v11, :cond_d

    check-cast v1, Ljava/lang/Boolean;

    goto :goto_f

    :cond_d
    move-object v1, v3

    :goto_f
    if-eqz v1, :cond_e

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_10
    move v11, v1

    goto :goto_11

    :cond_e
    const/4 v1, 0x0

    goto :goto_10

    :goto_11
    const-string v1, "corner_radius"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_f

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toCornerRadius(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    move-result-object v1

    move-object v12, v1

    goto :goto_12

    :cond_f
    move-object v12, v3

    :goto_12
    const-string v1, "image_aspect"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toAspectRatio(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v13

    const-string v1, "clip"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v14, v1, Ljava/lang/Boolean;

    if-eqz v14, :cond_10

    move-object v3, v1

    check-cast v3, Ljava/lang/Boolean;

    :cond_10
    if-eqz v3, :cond_11

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :cond_11
    move v14, v2

    const-string v1, "interpolator"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toInterpolator(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    move-result-object v15

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v17

    invoke-direct/range {v4 .. v17}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;-><init>(Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;Lcom/adapty/ui/internal/ui/attributes/AspectRatio;ZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    return-object v4

    :cond_12
    const-string v0, "duration in HorizontalProgress must not be null"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v3, v0, v1, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0

    :cond_13
    const-string v0, "value in HorizontalProgress must not be null"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v3, v0, v1, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0

    :cond_14
    const-string v0, "asset_id in HorizontalProgress must not be empty"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v3, v0, v1, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0
.end method

.method public static final toVerticalProgressElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;)",
            "Lcom/adapty/ui/internal/ui/element/UIElement;"
        }
    .end annotation

    move-object/from16 v0, p0

    const-string v1, "<this>"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "assets"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "asset_id"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_14

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v6

    if-eqz v6, :cond_14

    const-string v1, "value"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_13

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toOneWayBinding(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object v7

    if-eqz v7, :cond_13

    const-string v1, "duration"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v4, v1, Ljava/lang/Number;

    if-eqz v4, :cond_0

    check-cast v1, Ljava/lang/Number;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_12

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v8

    const-string v1, "action"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/Iterable;

    if-eqz v5, :cond_1

    check-cast v4, Ljava/lang/Iterable;

    goto :goto_1

    :cond_1
    move-object v4, v3

    :goto_1
    if-eqz v4, :cond_6

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    instance-of v9, v5, Ljava/util/Map;

    if-eqz v9, :cond_3

    check-cast v5, Ljava/util/Map;

    goto :goto_3

    :cond_3
    move-object v5, v3

    :goto_3
    if-eqz v5, :cond_4

    invoke-static {v5}, Lcom/adapty/ui/internal/mapping/attributes/InteractiveAttributeMappingKt;->toAction(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/Action;

    move-result-object v5

    goto :goto_4

    :cond_4
    move-object v5, v3

    :goto_4
    if-eqz v5, :cond_2

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    :goto_5
    move-object/from16 v16, v1

    goto :goto_8

    :cond_6
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v4, v1, Ljava/util/Map;

    if-eqz v4, :cond_7

    check-cast v1, Ljava/util/Map;

    goto :goto_6

    :cond_7
    move-object v1, v3

    :goto_6
    if-eqz v1, :cond_8

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/InteractiveAttributeMappingKt;->toAction(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/Action;

    move-result-object v1

    if-eqz v1, :cond_8

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto :goto_7

    :cond_8
    move-object v1, v3

    :goto_7
    if-nez v1, :cond_5

    sget-object v1, Ls00;->a:Ls00;

    goto :goto_5

    :goto_8
    new-instance v4, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;

    new-instance v5, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Vertical;

    const-string v1, "align"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    sget-object v9, Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;->BOTTOM:Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;

    invoke-static {v1, v9}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVerticalAlign(Ljava/lang/Object;Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;)Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;

    move-result-object v1

    invoke-direct {v5, v1}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation$Vertical;-><init>(Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;)V

    const-string v1, "min"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v9, v1, Ljava/lang/Number;

    if-eqz v9, :cond_9

    check-cast v1, Ljava/lang/Number;

    goto :goto_9

    :cond_9
    move-object v1, v3

    :goto_9
    if-eqz v1, :cond_a

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    :goto_a
    move v9, v1

    goto :goto_b

    :cond_a
    const/4 v1, 0x0

    goto :goto_a

    :goto_b
    const-string v1, "max"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v10, v1, Ljava/lang/Number;

    if-eqz v10, :cond_b

    check-cast v1, Ljava/lang/Number;

    goto :goto_c

    :cond_b
    move-object v1, v3

    :goto_c
    if-eqz v1, :cond_c

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    :goto_d
    move v10, v1

    goto :goto_e

    :cond_c
    const/high16 v1, 0x3f800000    # 1.0f

    goto :goto_d

    :goto_e
    const-string v1, "skip_animation_on_overflow"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v11, v1, Ljava/lang/Boolean;

    if-eqz v11, :cond_d

    check-cast v1, Ljava/lang/Boolean;

    goto :goto_f

    :cond_d
    move-object v1, v3

    :goto_f
    if-eqz v1, :cond_e

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_10
    move v11, v1

    goto :goto_11

    :cond_e
    const/4 v1, 0x0

    goto :goto_10

    :goto_11
    const-string v1, "corner_radius"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_f

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toCornerRadius(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    move-result-object v1

    move-object v12, v1

    goto :goto_12

    :cond_f
    move-object v12, v3

    :goto_12
    const-string v1, "image_aspect"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toAspectRatio(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object v13

    const-string v1, "clip"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v14, v1, Ljava/lang/Boolean;

    if-eqz v14, :cond_10

    move-object v3, v1

    check-cast v3, Ljava/lang/Boolean;

    :cond_10
    if-eqz v3, :cond_11

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    :cond_11
    move v14, v2

    const-string v1, "interpolator"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toInterpolator(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    move-result-object v15

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v17

    invoke-direct/range {v4 .. v17}, Lcom/adapty/ui/internal/ui/element/LinearProgressElement;-><init>(Lcom/adapty/ui/internal/ui/element/LinearProgressElement$Orientation;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;Lcom/adapty/ui/internal/ui/attributes/AspectRatio;ZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    return-object v4

    :cond_12
    const-string v0, "duration in VerticalProgress must not be null"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v3, v0, v1, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0

    :cond_13
    const-string v0, "value in VerticalProgress must not be null"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v3, v0, v1, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0

    :cond_14
    const-string v0, "asset_id in VerticalProgress must not be empty"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v3, v0, v1, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0
.end method
