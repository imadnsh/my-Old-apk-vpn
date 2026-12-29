.class public final Lcom/adapty/ui/internal/ui/element/TimerElementKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tH\u0002\u001a\u0018\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002\u001a$\u0010\u0010\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000c2\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tH\u0002\u001a\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082D\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082D\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"
    }
    d2 = {
        "DEFAULT_TIMER_TICK_RATE",
        "",
        "FALLBACK_BINDING_TICK_RATE",
        "TIMER_TAG",
        "",
        "computeUpdatesPerSecond",
        "format",
        "Lcom/adapty/ui/internal/ui/element/TimerElement$Format;",
        "texts",
        "",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
        "injectTimerTag",
        "Lcom/adapty/ui/internal/text/StringId;",
        "stringId",
        "secondsLeft",
        "",
        "inspectFormatItemUpdateRate",
        "inspectRichTextUpdateRate",
        "richText",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;",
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


# static fields
.field private static final DEFAULT_TIMER_TICK_RATE:I = 0x1

.field private static final FALLBACK_BINDING_TICK_RATE:I = 0x1

.field public static final TIMER_TAG:Ljava/lang/String; = "TIMER"


# direct methods
.method public static final synthetic access$computeUpdatesPerSecond(Lcom/adapty/ui/internal/ui/element/TimerElement$Format;Ljava/util/Map;)I
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->computeUpdatesPerSecond(Lcom/adapty/ui/internal/ui/element/TimerElement$Format;Ljava/util/Map;)I

    move-result p0

    return p0
.end method

.method public static final synthetic access$injectTimerTag(Lcom/adapty/ui/internal/text/StringId;D)Lcom/adapty/ui/internal/text/StringId;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->injectTimerTag(Lcom/adapty/ui/internal/text/StringId;D)Lcom/adapty/ui/internal/text/StringId;

    move-result-object p0

    return-object p0
.end method

.method private static final computeUpdatesPerSecond(Lcom/adapty/ui/internal/ui/element/TimerElement$Format;Ljava/util/Map;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/TimerElement$Format;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
            ">;)I"
        }
    .end annotation

    sget v0, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->DEFAULT_TIMER_TICK_RATE:I

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/TimerElement$Format;->getFormatItemsDesc()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/element/TimerElement$FormatItem;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/TimerElement$FormatItem;->getStringId()Lcom/adapty/ui/internal/text/StringId;

    move-result-object v1

    invoke-static {v1, p1}, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->inspectFormatItemUpdateRate(Lcom/adapty/ui/internal/text/StringId;Ljava/util/Map;)I

    move-result v1

    if-le v1, v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_1
    return v0
.end method

.method private static final injectTimerTag(Lcom/adapty/ui/internal/text/StringId;D)Lcom/adapty/ui/internal/text/StringId;
    .locals 3

    instance-of v0, p0, Lcom/adapty/ui/internal/text/StringId$Str;

    if-nez v0, :cond_0

    return-object p0

    :cond_0
    check-cast p0, Lcom/adapty/ui/internal/text/StringId$Str;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/text/StringId$Str;->getTagValues$adapty_ui_release()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    :goto_0
    new-instance v1, Lcom/adapty/ui/internal/text/TagValueSource$Literal;

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    const/4 p2, 0x2

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2, p2, v2}, Lcom/adapty/ui/internal/text/TagValueSource$Literal;-><init>(Ljava/lang/Object;Lcom/adapty/ui/internal/text/ConverterSpec;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const-string p1, "TIMER"

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, Lcom/adapty/ui/internal/text/StringId$Str;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/text/StringId$Str;->getSource$adapty_ui_release()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object p0

    invoke-direct {p1, p0, v0}, Lcom/adapty/ui/internal/text/StringId$Str;-><init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Map;)V

    return-object p1
.end method

.method private static final inspectFormatItemUpdateRate(Lcom/adapty/ui/internal/text/StringId;Ljava/util/Map;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/text/StringId;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
            ">;)I"
        }
    .end annotation

    instance-of v0, p0, Lcom/adapty/ui/internal/text/StringId$Str;

    if-nez v0, :cond_0

    sget p0, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->DEFAULT_TIMER_TICK_RATE:I

    return p0

    :cond_0
    check-cast p0, Lcom/adapty/ui/internal/text/StringId$Str;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/text/StringId$Str;->getSource$adapty_ui_release()Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object p0

    instance-of v0, p0, Lcom/adapty/ui/internal/utils/StringSource$Value;

    if-nez v0, :cond_1

    sget p0, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->FALLBACK_BINDING_TICK_RATE:I

    return p0

    :cond_1
    check-cast p0, Lcom/adapty/ui/internal/utils/StringSource$Value;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/utils/StringSource$Value;->getValue()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;

    if-nez p0, :cond_2

    sget p0, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->DEFAULT_TIMER_TICK_RATE:I

    return p0

    :cond_2
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;->getValue$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;

    move-result-object p1

    invoke-static {p1}, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->inspectRichTextUpdateRate(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;)I

    move-result p1

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;->getFallback$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;

    move-result-object p0

    if-eqz p0, :cond_3

    invoke-static {p0}, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->inspectRichTextUpdateRate(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;)I

    move-result p0

    goto :goto_0

    :cond_3
    sget p0, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->DEFAULT_TIMER_TICK_RATE:I

    :goto_0
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    return p0
.end method

.method private static final inspectRichTextUpdateRate(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;)I
    .locals 5

    sget v0, Lcom/adapty/ui/internal/ui/element/TimerElementKt;->DEFAULT_TIMER_TICK_RATE:I

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;->getItems$adapty_ui_release()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;

    instance-of v2, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;

    if-eqz v2, :cond_0

    check-cast v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getTag$adapty_ui_release()Ljava/lang/String;

    move-result-object v2

    const-string v3, "TIMER"

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getConverterName$adapty_ui_release()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    sget-object v3, Lcom/adapty/ui/internal/text/TagConverter;->Companion:Lcom/adapty/ui/internal/text/TagConverter$Companion;

    new-instance v4, Lcom/adapty/ui/internal/text/ConverterSpec;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getConverterParams$adapty_ui_release()Ljava/util/Map;

    move-result-object v1

    invoke-direct {v4, v2, v1}, Lcom/adapty/ui/internal/text/ConverterSpec;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {v3, v4}, Lcom/adapty/ui/internal/text/TagConverter$Companion;->fromJson(Lcom/adapty/ui/internal/text/ConverterSpec;)Lcom/adapty/ui/internal/text/TagConverter;

    move-result-object v1

    instance-of v2, v1, Lcom/adapty/ui/internal/text/TagConverter$Timer;

    if-eqz v2, :cond_2

    check-cast v1, Lcom/adapty/ui/internal/text/TagConverter$Timer;

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v1}, Lcom/adapty/ui/internal/text/TagConverter$Timer;->getUpdatesPerSecond()I

    move-result v2

    if-le v2, v0, :cond_0

    invoke-virtual {v1}, Lcom/adapty/ui/internal/text/TagConverter$Timer;->getUpdatesPerSecond()I

    move-result v0

    goto :goto_0

    :cond_4
    return v0
.end method
