.class public final Lcom/adapty/ui/internal/mapping/element/DateTimePickerElementMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u001a\u001c\u0010\u0007\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00022\u0006\u0010\u0008\u001a\u00020\tH\u0002\u001a,\u0010\n\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u001a,\u0010\u000b\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0000\u00a8\u0006\u000c"
    }
    d2 = {
        "toCompactDateTimePickerElement",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "",
        "assets",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "toDateTimePickerElement",
        "kind",
        "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;",
        "toGraphicalDateTimePickerElement",
        "toWheelDateTimePickerElement",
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
.method public static final toCompactDateTimePickerElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 1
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

    sget-object p1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;->Compact:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/mapping/element/DateTimePickerElementMappingKt;->toDateTimePickerElement(Ljava/util/Map;Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;)Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p0

    return-object p0
.end method

.method private static final toDateTimePickerElement(Ljava/util/Map;Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;",
            "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;",
            ")",
            "Lcom/adapty/ui/internal/ui/element/UIElement;"
        }
    .end annotation

    const-string v0, "value"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_e

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toTwoWayBinding(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v5

    if-eqz v5, :cond_e

    const-string v0, "components"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v3, v0, Ljava/lang/Iterable;

    if-eqz v3, :cond_0

    check-cast v0, Ljava/lang/Iterable;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_4

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    instance-of v6, v4, Ljava/lang/String;

    if-eqz v6, :cond_2

    check-cast v4, Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object v4, v2

    :goto_2
    if-eqz v4, :cond_1

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-static {v3}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    goto :goto_3

    :cond_4
    move-object v0, v2

    :goto_3
    if-nez v0, :cond_5

    sget-object v0, Ly00;->a:Ly00;

    :cond_5
    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v3, 0x0

    move v4, v3

    :cond_6
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    const-string v7, "date"

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7

    move v3, v1

    goto :goto_4

    :cond_7
    const-string v7, "hour_and_minute"

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    move v4, v1

    goto :goto_4

    :cond_8
    if-nez v3, :cond_9

    if-eqz v4, :cond_a

    :cond_9
    move v0, v3

    goto :goto_5

    :cond_a
    const-string p0, "components in DateTimePicker must contain at least one of \'date\'/\'hour_and_minute\'"

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v2, p0, p1, v1, v2}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :goto_5
    new-instance v3, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;

    new-instance v6, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;

    invoke-direct {v6, v0, v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;-><init>(ZZ)V

    const-string v0, "min"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_b

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/attributes/DateTimeMappingKt;->toDateTime(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/DateTime;

    move-result-object v0

    move-object v7, v0

    goto :goto_6

    :cond_b
    move-object v7, v2

    :goto_6
    const-string v0, "max"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_c

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/attributes/DateTimeMappingKt;->toDateTime(Ljava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/DateTime;

    move-result-object v0

    move-object v8, v0

    goto :goto_7

    :cond_c
    move-object v8, v2

    :goto_7
    const-string v0, "color"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_d

    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toVisualValue(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v2

    :cond_d
    move-object v9, v2

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v10

    move-object v4, p1

    invoke-direct/range {v3 .. v10}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;-><init>(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;Lcom/adapty/ui/internal/ui/attributes/DateTime;Lcom/adapty/ui/internal/ui/attributes/DateTime;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/element/BaseProps;)V

    return-object v3

    :cond_e
    const-string p0, "value in DateTimePicker must not be null"

    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v2, p0, p1, v1, v2}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0
.end method

.method public static final toGraphicalDateTimePickerElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 1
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

    sget-object p1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;->Graphical:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/mapping/element/DateTimePickerElementMappingKt;->toDateTimePickerElement(Ljava/util/Map;Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;)Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p0

    return-object p0
.end method

.method public static final toWheelDateTimePickerElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 1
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

    sget-object p1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;->Wheel:Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/mapping/element/DateTimePickerElementMappingKt;->toDateTimePickerElement(Ljava/util/Map;Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;)Lcom/adapty/ui/internal/ui/element/UIElement;

    move-result-object p0

    return-object p0
.end method
