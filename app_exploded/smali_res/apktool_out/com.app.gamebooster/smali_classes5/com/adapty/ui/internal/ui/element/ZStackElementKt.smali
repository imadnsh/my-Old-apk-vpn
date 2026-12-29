.class public final Lcom/adapty/ui/internal/ui/element/ZStackElementKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "isHeightGreedy",
        "",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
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
.method public static final synthetic access$isHeightGreedy(Lcom/adapty/ui/internal/ui/element/UIElement;)Z
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/ZStackElementKt;->isHeightGreedy(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result p0

    return p0
.end method

.method private static final isHeightGreedy(Lcom/adapty/ui/internal/ui/element/UIElement;)Z
    .locals 4

    invoke-interface {p0}, Lcom/adapty/ui/internal/ui/element/UIElement;->getBaseProps()Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/BaseProps;->getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    move-result-object v0

    instance-of v1, v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Specified;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    instance-of v1, v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Shrink;

    :goto_0
    const/4 v3, 0x0

    if-eqz v1, :cond_1

    return v3

    :cond_1
    instance-of v1, v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$FillMax;

    if-eqz v1, :cond_2

    return v2

    :cond_2
    instance-of v1, v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Min;

    if-eqz v1, :cond_4

    check-cast v0, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Min;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/attributes/DimSpec$Min;->getMaxValue$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimUnit;

    move-result-object p0

    if-nez p0, :cond_3

    return v2

    :cond_3
    return v3

    :cond_4
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement;

    if-eqz v0, :cond_5

    check-cast p0, Lcom/adapty/ui/internal/ui/element/PagerElement;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/PagerElement;->getPageHeight$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/PageSize;

    move-result-object p0

    instance-of p0, p0, Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;

    return p0

    :cond_5
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/element/ColumnElement;

    if-eqz v0, :cond_8

    check-cast p0, Lcom/adapty/ui/internal/ui/element/ColumnElement;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/ColumnElement;->getHeight$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;

    move-result-object p0

    if-nez p0, :cond_6

    sget-object p0, Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;->FILL:Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;

    :cond_6
    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;->FILL:Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;

    if-ne p0, v0, :cond_7

    return v2

    :cond_7
    return v3

    :cond_8
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/element/RowElement;

    if-eqz v0, :cond_9

    return v3

    :cond_9
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/element/ImageElement;

    if-eqz v0, :cond_b

    check-cast p0, Lcom/adapty/ui/internal/ui/element/ImageElement;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/ImageElement;->getAspectRatio$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    move-result-object p0

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AspectRatio;->FIT:Lcom/adapty/ui/internal/ui/attributes/AspectRatio;

    if-eq p0, v0, :cond_a

    return v2

    :cond_a
    return v3

    :cond_b
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/element/SingleContainer;

    if-eqz v0, :cond_c

    check-cast p0, Lcom/adapty/ui/internal/ui/element/SingleContainer;

    invoke-interface {p0}, Lcom/adapty/ui/internal/ui/element/Container;->getContent()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/ui/element/UIElement;

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/ZStackElementKt;->isHeightGreedy(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result p0

    return p0

    :cond_c
    instance-of v0, p0, Lcom/adapty/ui/internal/ui/element/MultiContainer;

    if-eqz v0, :cond_f

    check-cast p0, Lcom/adapty/ui/internal/ui/element/MultiContainer;

    invoke-interface {p0}, Lcom/adapty/ui/internal/ui/element/Container;->getContent()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    instance-of v0, p0, Ljava/util/Collection;

    if-eqz v0, :cond_d

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_d

    return v3

    :cond_d
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_e
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/element/UIElement;

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/element/ZStackElementKt;->isHeightGreedy(Lcom/adapty/ui/internal/ui/element/UIElement;)Z

    move-result v0

    if-eqz v0, :cond_e

    return v2

    :cond_f
    return v3
.end method
