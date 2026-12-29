.class public final Lcom/adapty/ui/internal/mapping/element/RadialProgressElementMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u00a8\u0006\u0007"
    }
    d2 = {
        "toRadialProgressElement",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "",
        "assets",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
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
.method public static final toRadialProgressElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 20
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

    const/4 v3, 0x0

    if-eqz v1, :cond_1d

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v5

    if-eqz v5, :cond_1d

    const-string v1, "value"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_1c

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toOneWayBinding(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object v6

    if-eqz v6, :cond_1c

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
    if-eqz v1, :cond_1b

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v7

    const-string v1, "action"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v8, v4, Ljava/lang/Iterable;

    if-eqz v8, :cond_1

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

    move-result v8

    if-eqz v8, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    instance-of v9, v8, Ljava/util/Map;

    if-eqz v9, :cond_3

    check-cast v8, Ljava/util/Map;

    goto :goto_3

    :cond_3
    move-object v8, v3

    :goto_3
    if-eqz v8, :cond_4

    invoke-static {v8}, Lcom/adapty/ui/internal/mapping/attributes/InteractiveAttributeMappingKt;->toAction(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/Action;

    move-result-object v8

    goto :goto_4

    :cond_4
    move-object v8, v3

    :goto_4
    if-eqz v8, :cond_2

    invoke-interface {v1, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    :goto_5
    move-object/from16 v18, v1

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
    new-instance v4, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;

    const-string v1, "min"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v8, v1, Ljava/lang/Number;

    if-eqz v8, :cond_9

    check-cast v1, Ljava/lang/Number;

    goto :goto_9

    :cond_9
    move-object v1, v3

    :goto_9
    if-eqz v1, :cond_a

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    :goto_a
    move v8, v1

    goto :goto_b

    :cond_a
    const/4 v1, 0x0

    goto :goto_a

    :goto_b
    const-string v1, "max"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v9, v1, Ljava/lang/Number;

    if-eqz v9, :cond_b

    check-cast v1, Ljava/lang/Number;

    goto :goto_c

    :cond_b
    move-object v1, v3

    :goto_c
    if-eqz v1, :cond_c

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    :goto_d
    move v9, v1

    goto :goto_e

    :cond_c
    const/high16 v1, 0x3f800000    # 1.0f

    goto :goto_d

    :goto_e
    const-string v1, "skip_animation_on_overflow"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v10, v1, Ljava/lang/Boolean;

    if-eqz v10, :cond_d

    check-cast v1, Ljava/lang/Boolean;

    goto :goto_f

    :cond_d
    move-object v1, v3

    :goto_f
    if-eqz v1, :cond_e

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    goto :goto_10

    :cond_e
    const/4 v1, 0x0

    :goto_10
    const-string v11, "thickness"

    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    instance-of v12, v11, Ljava/lang/Number;

    if-eqz v12, :cond_f

    check-cast v11, Ljava/lang/Number;

    goto :goto_11

    :cond_f
    move-object v11, v3

    :goto_11
    if-eqz v11, :cond_10

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    goto :goto_12

    :cond_10
    move-object v11, v3

    :goto_12
    const-string v12, "sweep_angle"

    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    instance-of v13, v12, Ljava/lang/Number;

    if-eqz v13, :cond_11

    check-cast v12, Ljava/lang/Number;

    goto :goto_13

    :cond_11
    move-object v12, v3

    :goto_13
    if-eqz v12, :cond_12

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v12

    goto :goto_14

    :cond_12
    const/high16 v12, 0x43b40000    # 360.0f

    :goto_14
    const-string v13, "start_angle"

    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    instance-of v14, v13, Ljava/lang/Number;

    if-eqz v14, :cond_13

    check-cast v13, Ljava/lang/Number;

    goto :goto_15

    :cond_13
    move-object v13, v3

    :goto_15
    if-eqz v13, :cond_14

    invoke-virtual {v13}, Ljava/lang/Number;->floatValue()F

    move-result v13

    goto :goto_16

    :cond_14
    const/high16 v13, -0x3d4c0000    # -90.0f

    :goto_16
    const-string v14, "clockwise"

    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    instance-of v15, v14, Ljava/lang/Boolean;

    if-eqz v15, :cond_15

    check-cast v14, Ljava/lang/Boolean;

    goto :goto_17

    :cond_15
    move-object v14, v3

    :goto_17
    if-eqz v14, :cond_16

    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    goto :goto_18

    :cond_16
    const/4 v14, 0x1

    :goto_18
    const-string v15, "rounded_caps"

    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    instance-of v10, v15, Ljava/lang/Boolean;

    if-eqz v10, :cond_17

    check-cast v15, Ljava/lang/Boolean;

    goto :goto_19

    :cond_17
    move-object v15, v3

    :goto_19
    if-eqz v15, :cond_18

    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    move v15, v10

    goto :goto_1a

    :cond_18
    const/4 v15, 0x0

    :goto_1a
    const-string v10, "clip"

    invoke-interface {v0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    instance-of v2, v10, Ljava/lang/Boolean;

    if-eqz v2, :cond_19

    move-object v3, v10

    check-cast v3, Ljava/lang/Boolean;

    :cond_19
    if-eqz v3, :cond_1a

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    move/from16 v16, v2

    goto :goto_1b

    :cond_1a
    const/16 v16, 0x1

    :goto_1b
    const-string v2, "interpolator"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toInterpolator(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/Interpolator;

    move-result-object v17

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v19

    move v10, v1

    invoke-direct/range {v4 .. v19}, Lcom/adapty/ui/internal/ui/element/RadialProgressElement;-><init>(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLjava/lang/Float;FFZZZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    return-object v4

    :cond_1b
    const-string v0, "duration in RadialProgress must not be null"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v2, 0x1

    invoke-static {v3, v0, v1, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0

    :cond_1c
    const/4 v2, 0x1

    const-string v0, "value in RadialProgress must not be null"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v3, v0, v1, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0

    :cond_1d
    const/4 v2, 0x1

    const-string v0, "asset_id in RadialProgress must not be empty"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v3, v0, v1, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0
.end method
