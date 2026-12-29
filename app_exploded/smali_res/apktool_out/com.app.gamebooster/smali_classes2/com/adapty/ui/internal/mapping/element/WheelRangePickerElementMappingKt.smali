.class public final Lcom/adapty/ui/internal/mapping/element/WheelRangePickerElementMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u00a8\u0006\u0007"
    }
    d2 = {
        "toWheelRangePickerElement",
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
.method public static final toWheelRangePickerElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 14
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

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assets"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "value"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p1, :cond_1a

    invoke-static {p1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toTwoWayBinding(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v3

    if-eqz v3, :cond_1a

    const-string p1, "min"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v2, p1, Ljava/lang/Number;

    if-eqz v2, :cond_0

    check-cast p1, Ljava/lang/Number;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_19

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v5

    const-string p1, "max"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v2, p1, Ljava/lang/Number;

    if-eqz v2, :cond_1

    check-cast p1, Ljava/lang/Number;

    goto :goto_1

    :cond_1
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_18

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v7

    const-string p1, "step"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v2, p1, Ljava/lang/Number;

    if-eqz v2, :cond_2

    check-cast p1, Ljava/lang/Number;

    goto :goto_2

    :cond_2
    move-object p1, v1

    :goto_2
    if-eqz p1, :cond_4

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v9

    const-wide/16 v11, 0x0

    cmpl-double v2, v9, v11

    if-lez v2, :cond_3

    goto :goto_3

    :cond_3
    move-object p1, v1

    :goto_3
    if-eqz p1, :cond_4

    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v9

    goto :goto_4

    :cond_4
    const-wide/high16 v9, 0x3ff0000000000000L    # 1.0

    :goto_4
    const-string p1, "format"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-static {v2}, Lcom/adapty/ui/internal/text/StringIdKt;->toStringId(Ljava/lang/Object;)Lcom/adapty/ui/internal/text/StringId;

    move-result-object v2

    if-eqz v2, :cond_5

    new-instance p1, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;

    const-wide/high16 v11, -0x10000000000000L    # Double.NEGATIVE_INFINITY

    invoke-direct {p1, v11, v12, v2}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;-><init>(DLcom/adapty/ui/internal/text/StringId;)V

    invoke-static {p1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    :goto_5
    move-object v11, p1

    goto/16 :goto_b

    :cond_5
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v2, p1, Ljava/lang/Iterable;

    if-eqz v2, :cond_6

    check-cast p1, Ljava/lang/Iterable;

    goto :goto_6

    :cond_6
    move-object p1, v1

    :goto_6
    if-eqz p1, :cond_d

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_7
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    instance-of v11, v4, Ljava/util/Map;

    if-nez v11, :cond_8

    move-object v4, v1

    goto :goto_9

    :cond_8
    check-cast v4, Ljava/util/Map;

    const-string v11, "string_id"

    invoke-interface {v4, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    if-eqz v11, :cond_b

    invoke-static {v11}, Lcom/adapty/ui/internal/text/StringIdKt;->toStringId(Ljava/lang/Object;)Lcom/adapty/ui/internal/text/StringId;

    move-result-object v11

    if-eqz v11, :cond_b

    const-string v12, "from"

    invoke-interface {v4, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v12, v4, Ljava/lang/Number;

    if-eqz v12, :cond_9

    check-cast v4, Ljava/lang/Number;

    goto :goto_8

    :cond_9
    move-object v4, v1

    :goto_8
    if-eqz v4, :cond_a

    invoke-virtual {v4}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v12

    new-instance v4, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;

    invoke-direct {v4, v12, v13, v11}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;-><init>(DLcom/adapty/ui/internal/text/StringId;)V

    :goto_9
    if-eqz v4, :cond_7

    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_a
    const-string p0, "from in WheelRangePicker format item must not be null"

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v1, p0, p1, v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_b
    const-string p0, "Missing key \"string_id\""

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v1, p0, p1, v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_c
    new-instance p1, Lcom/adapty/ui/internal/mapping/element/WheelRangePickerElementMappingKt$toWheelRangePickerElement$$inlined$sortedByDescending$1;

    invoke-direct {p1}, Lcom/adapty/ui/internal/mapping/element/WheelRangePickerElementMappingKt$toWheelRangePickerElement$$inlined$sortedByDescending$1;-><init>()V

    invoke-static {p1, v2}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    move-object v2, p1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_d

    goto :goto_a

    :cond_d
    move-object p1, v1

    :goto_a
    if-eqz p1, :cond_17

    goto/16 :goto_5

    :goto_b
    const-string p1, "item_height"

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Ljava/lang/Number;

    if-eqz v0, :cond_e

    check-cast p1, Ljava/lang/Number;

    goto :goto_c

    :cond_e
    move-object p1, v1

    :goto_c
    if-eqz p1, :cond_f

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    goto :goto_d

    :cond_f
    const/high16 p1, 0x42200000    # 40.0f

    :goto_d
    const-string v0, "visible_items"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/Number;

    if-eqz v2, :cond_10

    check-cast v0, Ljava/lang/Number;

    goto :goto_e

    :cond_10
    move-object v0, v1

    :goto_e
    if-eqz v0, :cond_11

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    goto :goto_f

    :cond_11
    const/4 v0, 0x5

    :goto_f
    rem-int/lit8 v2, v0, 0x2

    if-nez v2, :cond_12

    add-int/lit8 v0, v0, 0x1

    :cond_12
    const-string v2, "indicator"

    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v4, v2, Ljava/util/Map;

    if-eqz v4, :cond_13

    check-cast v2, Ljava/util/Map;

    goto :goto_10

    :cond_13
    move-object v2, v1

    :goto_10
    new-instance v12, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;

    new-instance v4, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;

    invoke-direct/range {v4 .. v11}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;-><init>(DDDLjava/util/List;)V

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toTextAttributes(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v7

    const-string v5, "selected_color"

    invoke-interface {p0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_14

    invoke-static {v5}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v5

    move-object v8, v5

    goto :goto_11

    :cond_14
    move-object v8, v1

    :goto_11
    if-eqz v2, :cond_15

    const-string v5, "color"

    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_15

    invoke-static {v5}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v5

    move-object v9, v5

    goto :goto_12

    :cond_15
    move-object v9, v1

    :goto_12
    if-eqz v2, :cond_16

    const-string v5, "rect_corner_radius"

    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_16

    invoke-static {v2}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toCornerRadius(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;

    move-result-object v1

    :cond_16
    move-object v10, v1

    const/4 v11, 0x0

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p0

    move v5, p1

    move v6, v0

    move-object v2, v12

    move-object v12, p0

    invoke-direct/range {v2 .. v12}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;-><init>(Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;FILcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    return-object v2

    :cond_17
    const-string p0, "format in WheelRangePicker must not be empty"

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v1, p0, p1, v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_18
    const-string p0, "max in WheelRangePicker must not be null"

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v1, p0, p1, v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_19
    const-string p0, "min in WheelRangePicker must not be null"

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v1, p0, p1, v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_1a
    const-string p0, "value in WheelRangePicker must not be null"

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v1, p0, p1, v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0
.end method
