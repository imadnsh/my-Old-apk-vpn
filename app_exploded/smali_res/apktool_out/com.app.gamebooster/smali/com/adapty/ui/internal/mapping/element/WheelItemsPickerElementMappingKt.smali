.class public final Lcom/adapty/ui/internal/mapping/element/WheelItemsPickerElementMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u00a8\u0006\u0007"
    }
    d2 = {
        "toWheelItemsPickerElement",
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
.method public static final toWheelItemsPickerElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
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

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_b

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toTwoWayBinding(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v4

    if-eqz v4, :cond_b

    const-string v0, "items"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v3, v0, Ljava/lang/Iterable;

    if-eqz v3, :cond_0

    check-cast v0, Ljava/lang/Iterable;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_a

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    instance-of v6, v5, Ljava/util/Map;

    if-eqz v6, :cond_2

    check-cast v5, Ljava/util/Map;

    goto :goto_2

    :cond_2
    move-object v5, v2

    :goto_2
    if-nez v5, :cond_3

    move-object v7, v2

    goto :goto_4

    :cond_3
    invoke-interface {v5, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :cond_7

    instance-of v7, v6, Ljava/lang/String;

    if-nez v7, :cond_5

    instance-of v7, v6, Ljava/lang/Number;

    if-nez v7, :cond_5

    instance-of v7, v6, Ljava/lang/Boolean;

    if-eqz v7, :cond_4

    goto :goto_3

    :cond_4
    move-object v6, v2

    :cond_5
    :goto_3
    if-eqz v6, :cond_7

    const-string v7, "string_id"

    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_6

    invoke-static {v5}, Lcom/adapty/ui/internal/text/StringIdKt;->toStringId(Ljava/lang/Object;)Lcom/adapty/ui/internal/text/StringId;

    move-result-object v5

    if-eqz v5, :cond_6

    new-instance v7, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;

    invoke-direct {v7, v6, v5}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;-><init>(Ljava/lang/Object;Lcom/adapty/ui/internal/text/StringId;)V

    :goto_4
    if-eqz v7, :cond_1

    invoke-interface {v3, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_6
    const-string p0, "Missing key \"string_id\""

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v2, p0, p1, v1, v2}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_7
    const-string p0, "Missing or non-primitive key \"value\""

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v2, p0, p1, v1, v2}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_8
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_9

    goto :goto_5

    :cond_9
    move-object v3, v2

    :goto_5
    if-eqz v3, :cond_a

    move-object p1, v3

    new-instance v3, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;

    new-instance v5, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items;

    invoke-direct {v5, p1}, Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items;-><init>(Ljava/util/List;)V

    const/4 v12, 0x0

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v13

    const/high16 v6, 0x42200000    # 40.0f

    const/4 v7, 0x5

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v3 .. v13}, Lcom/adapty/ui/internal/ui/element/WheelPickerElement;-><init>(Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;FILcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    return-object v3

    :cond_a
    const-string p0, "items in WheelItemsPicker must not be empty"

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v2, p0, p1, v1, v2}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_b
    const-string p0, "value in WheelItemsPicker must not be null"

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v2, p0, p1, v1, v2}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0
.end method
