.class public final Lcom/adapty/ui/internal/text/TagResolver;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/text/TagResolver$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008\u0000\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\u001e\u0008\u0002\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ#\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016JO\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00172\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00172\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0017H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ!\u0010 \u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008 \u0010!J#\u0010$\u001a\u0004\u0018\u00010\u000b2\u0008\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010(\u001a\u00020\'2\u0006\u0010&\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0002\u00a2\u0006\u0004\u0008.\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010\u000b2\u0006\u0010+\u001a\u00020*H\u0002\u00a2\u0006\u0004\u0008/\u0010-Ja\u0010:\u001a\u0004\u0018\u0001092\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u000200\u0018\u00010\u00172\u0008\u00103\u001a\u0004\u0018\u0001022\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002040\u0017j\u0002`52\u0006\u0010\t\u001a\u00020\u00082\u0006\u00108\u001a\u000207H\u0007\u00a2\u0006\u0004\u0008:\u0010;J]\u0010?\u001a\u0004\u0018\u0001092\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010<\u001a\u0004\u0018\u00010\u000b2\u0008\u00103\u001a\u0004\u0018\u0001022\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002040\u0017j\u0002`52\u0016\u0010>\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\u0017j\u0002`=H\u0007\u00a2\u0006\u0004\u0008?\u0010@J;\u0010A\u001a\u0004\u0018\u0001092\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u00103\u001a\u0004\u0018\u0001022\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002040\u0017j\u0002`5H\u0007\u00a2\u0006\u0004\u0008A\u0010BJA\u0010D\u001a\u0002092\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u00103\u001a\u0004\u0018\u0001022\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002040\u0017j\u0002`52\u0006\u0010C\u001a\u000207H\u0007\u00a2\u0006\u0004\u0008D\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010GR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010H\u001a\u0004\u0008I\u0010J\"\u0004\u0008K\u0010LR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010MR*\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010N\u00a8\u0006O"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/TagResolver;",
        "",
        "Lcom/adapty/internal/utils/PriceFormatter;",
        "priceFormatter",
        "Lcom/adapty/ui/internal/text/PriceConverter;",
        "priceConverter",
        "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
        "customTagResolver",
        "Ljava/util/Locale;",
        "locale",
        "Lkotlin/Function2;",
        "",
        "Lcom/adapty/ui/internal/text/MissingTagKind;",
        "missingTagHandler",
        "<init>",
        "(Lcom/adapty/internal/utils/PriceFormatter;Lcom/adapty/ui/internal/text/PriceConverter;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Ljava/util/Locale;Lkotlin/jvm/functions/Function2;)V",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;",
        "item",
        "Lcom/adapty/ui/internal/text/ConverterSpec;",
        "defaultConverter",
        "Lcom/adapty/ui/internal/text/TagConverter;",
        "resolveConverter",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Lcom/adapty/ui/internal/text/ConverterSpec;)Lcom/adapty/ui/internal/text/TagConverter;",
        "",
        "base",
        "override",
        "mergeParams",
        "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "product",
        "Lcom/adapty/models/AdaptyPeriodUnit;",
        "targetUnit",
        "createPricePerPeriodText",
        "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;",
        "Lcom/adapty/models/AdaptyProductDiscountPhase;",
        "offer",
        "createOfferPricePerPeriodText",
        "(Lcom/adapty/models/AdaptyProductDiscountPhase;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;",
        "currencyCode",
        "",
        "fractionDigitsForCurrency",
        "(Ljava/lang/String;)I",
        "Lcom/adapty/models/AdaptyPaywallProduct$Price;",
        "price",
        "formatPriceAmount",
        "(Lcom/adapty/models/AdaptyPaywallProduct$Price;)Ljava/lang/String;",
        "formatPriceAmountInteger",
        "formatPriceAmountFraction",
        "Lcom/adapty/ui/internal/text/TagValueSource;",
        "tagValues",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "textElementAttrs",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "assets",
        "",
        "literalOnly",
        "Lcom/adapty/ui/internal/text/StringWrapper$Str;",
        "tryResolveInlineTag",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Ljava/util/Map;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Locale;ZLXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;",
        "productId",
        "Lcom/adapty/ui/internal/mapping/element/Products;",
        "products",
        "tryResolveProductTag",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Ljava/lang/String;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;",
        "tryResolveCustomTagOrNull",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;",
        "ignoreMissingCustomTag",
        "tryResolveMissingTag",
        "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;ZLXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;",
        "Lcom/adapty/internal/utils/PriceFormatter;",
        "Lcom/adapty/ui/internal/text/PriceConverter;",
        "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
        "getCustomTagResolver",
        "()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
        "setCustomTagResolver",
        "(Lcom/adapty/ui/listeners/AdaptyUiTagResolver;)V",
        "Ljava/util/Locale;",
        "Lkotlin/jvm/functions/Function2;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private customTagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

.field private final locale:Ljava/util/Locale;

.field private final missingTagHandler:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation
.end field

.field private final priceConverter:Lcom/adapty/ui/internal/text/PriceConverter;

.field private final priceFormatter:Lcom/adapty/internal/utils/PriceFormatter;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/utils/PriceFormatter;Lcom/adapty/ui/internal/text/PriceConverter;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Ljava/util/Locale;Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/utils/PriceFormatter;",
            "Lcom/adapty/ui/internal/text/PriceConverter;",
            "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
            "Ljava/util/Locale;",
            "Lkotlin/jvm/functions/Function2;",
            ")V"
        }
    .end annotation

    const-string v0, "priceFormatter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "priceConverter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "customTagResolver"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceFormatter:Lcom/adapty/internal/utils/PriceFormatter;

    .line 3
    iput-object p2, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceConverter:Lcom/adapty/ui/internal/text/PriceConverter;

    .line 4
    iput-object p3, p0, Lcom/adapty/ui/internal/text/TagResolver;->customTagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    .line 5
    iput-object p4, p0, Lcom/adapty/ui/internal/text/TagResolver;->locale:Ljava/util/Locale;

    .line 6
    iput-object p5, p0, Lcom/adapty/ui/internal/text/TagResolver;->missingTagHandler:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/internal/utils/PriceFormatter;Lcom/adapty/ui/internal/text/PriceConverter;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Ljava/util/Locale;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_0

    .line 7
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object p4

    const-string p7, "getDefault()"

    invoke-static {p4, p7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p6, 0x10

    if-eqz p4, :cond_1

    const/4 p5, 0x0

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p5

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/text/TagResolver;-><init>(Lcom/adapty/internal/utils/PriceFormatter;Lcom/adapty/ui/internal/text/PriceConverter;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Ljava/util/Locale;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method private final createOfferPricePerPeriodText(Lcom/adapty/models/AdaptyProductDiscountPhase;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;
    .locals 9

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p1}, Lcom/adapty/models/AdaptyProductDiscountPhase;->getSubscriptionPeriod()Lcom/adapty/models/AdaptyProductSubscriptionPeriod;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/models/AdaptyProductSubscriptionPeriod;->getUnit()Lcom/adapty/models/AdaptyPeriodUnit;

    move-result-object v2

    sget-object v3, Lcom/adapty/models/AdaptyPeriodUnit;->DAY:Lcom/adapty/models/AdaptyPeriodUnit;

    sget-object v4, Lcom/adapty/models/AdaptyPeriodUnit;->WEEK:Lcom/adapty/models/AdaptyPeriodUnit;

    sget-object v5, Lcom/adapty/models/AdaptyPeriodUnit;->MONTH:Lcom/adapty/models/AdaptyPeriodUnit;

    sget-object v6, Lcom/adapty/models/AdaptyPeriodUnit;->YEAR:Lcom/adapty/models/AdaptyPeriodUnit;

    filled-new-array {v3, v4, v5, v6}, [Lcom/adapty/models/AdaptyPeriodUnit;

    move-result-object v3

    invoke-static {v3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    move-object v2, v0

    :goto_0
    if-nez v2, :cond_2

    return-object v0

    :cond_2
    invoke-virtual {v1}, Lcom/adapty/models/AdaptyProductSubscriptionPeriod;->getNumberOfUnits()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v3

    if-lez v3, :cond_3

    goto :goto_1

    :cond_3
    move-object v1, v0

    :goto_1
    if-eqz v1, :cond_c

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyProductDiscountPhase;->getPaymentMode()Lcom/adapty/models/AdaptyProductDiscountPhase$PaymentMode;

    move-result-object v1

    sget-object v3, Lcom/adapty/ui/internal/text/TagResolver$WhenMappings;->$EnumSwitchMapping$1:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v3, v1

    const-string v3, "ZERO"

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eq v1, v5, :cond_5

    if-eq v1, v4, :cond_4

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyProductDiscountPhase;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getAmount()Ljava/math/BigDecimal;

    move-result-object v1

    :goto_2
    move v6, v5

    goto :goto_3

    :cond_4
    invoke-virtual {p1}, Lcom/adapty/models/AdaptyProductDiscountPhase;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getAmount()Ljava/math/BigDecimal;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyProductDiscountPhase;->getNumberOfPeriods()I

    move-result v6

    goto :goto_3

    :cond_5
    sget-object v1, Ljava/math/BigDecimal;->ZERO:Ljava/math/BigDecimal;

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_2

    :goto_3
    sget-object v7, Ljava/math/BigDecimal;->ZERO:Ljava/math/BigDecimal;

    invoke-virtual {v1, v7}, Ljava/math/BigDecimal;->compareTo(Ljava/math/BigDecimal;)I

    move-result v8

    if-nez v8, :cond_6

    iget-object p2, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceFormatter:Lcom/adapty/internal/utils/PriceFormatter;

    invoke-static {v7, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyProductDiscountPhase;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getLocalizedString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, v7, p1}, Lcom/adapty/internal/utils/PriceFormatter;->format(Ljava/math/BigDecimal;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_6
    sget-object v3, Lcom/adapty/ui/internal/text/TagResolver$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget v3, v3, v7

    const/4 v7, 0x4

    const-string v8, "valueOf(...)"

    if-ne p2, v2, :cond_7

    int-to-long v2, v0

    invoke-static {v2, v3}, Ljava/math/BigDecimal;->valueOf(J)Ljava/math/BigDecimal;

    move-result-object p2

    invoke-static {p2, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Ljava/math/RoundingMode;->CEILING:Ljava/math/RoundingMode;

    invoke-virtual {v1, p2, v7, v0}, Ljava/math/BigDecimal;->divide(Ljava/math/BigDecimal;ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    move-result-object p2

    goto :goto_4

    :cond_7
    if-ne v3, v5, :cond_8

    iget-object p2, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceConverter:Lcom/adapty/ui/internal/text/PriceConverter;

    invoke-virtual {p2, v1, v2, v0}, Lcom/adapty/ui/internal/text/PriceConverter;->toDaily(Ljava/math/BigDecimal;Lcom/adapty/models/AdaptyPeriodUnit;I)Ljava/math/BigDecimal;

    move-result-object p2

    goto :goto_4

    :cond_8
    if-ne v3, v4, :cond_9

    iget-object p2, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceConverter:Lcom/adapty/ui/internal/text/PriceConverter;

    invoke-virtual {p2, v1, v2, v0}, Lcom/adapty/ui/internal/text/PriceConverter;->toWeekly(Ljava/math/BigDecimal;Lcom/adapty/models/AdaptyPeriodUnit;I)Ljava/math/BigDecimal;

    move-result-object p2

    goto :goto_4

    :cond_9
    const/4 p2, 0x3

    if-ne v3, p2, :cond_a

    iget-object p2, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceConverter:Lcom/adapty/ui/internal/text/PriceConverter;

    invoke-virtual {p2, v1, v2, v0}, Lcom/adapty/ui/internal/text/PriceConverter;->toMonthly(Ljava/math/BigDecimal;Lcom/adapty/models/AdaptyPeriodUnit;I)Ljava/math/BigDecimal;

    move-result-object p2

    goto :goto_4

    :cond_a
    iget-object p2, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceConverter:Lcom/adapty/ui/internal/text/PriceConverter;

    invoke-virtual {p2, v1, v2, v0}, Lcom/adapty/ui/internal/text/PriceConverter;->toYearly(Ljava/math/BigDecimal;Lcom/adapty/models/AdaptyPeriodUnit;I)Ljava/math/BigDecimal;

    move-result-object p2

    :goto_4
    if-le v6, v5, :cond_b

    int-to-long v0, v6

    invoke-static {v0, v1}, Ljava/math/BigDecimal;->valueOf(J)Ljava/math/BigDecimal;

    move-result-object v0

    invoke-static {v0, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Ljava/math/RoundingMode;->CEILING:Ljava/math/RoundingMode;

    invoke-virtual {p2, v0, v7, v1}, Ljava/math/BigDecimal;->divide(Ljava/math/BigDecimal;ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    move-result-object p2

    :cond_b
    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceFormatter:Lcom/adapty/internal/utils/PriceFormatter;

    const-string v1, "pricePerPeriod"

    invoke-static {p2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyProductDiscountPhase;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getLocalizedString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p2, p1}, Lcom/adapty/internal/utils/PriceFormatter;->format(Ljava/math/BigDecimal;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_c
    return-object v0
.end method

.method private final createPricePerPeriodText(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;
    .locals 7

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct;->getSubscriptionDetails()Lcom/adapty/models/AdaptyProductSubscriptionDetails;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/models/AdaptyProductSubscriptionDetails;->getSubscriptionPeriod()Lcom/adapty/models/AdaptyProductSubscriptionPeriod;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object p1

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lcom/adapty/models/AdaptyProductSubscriptionPeriod;->getUnit()Lcom/adapty/models/AdaptyPeriodUnit;

    move-result-object v2

    if-eqz v2, :cond_9

    sget-object v3, Lcom/adapty/models/AdaptyPeriodUnit;->DAY:Lcom/adapty/models/AdaptyPeriodUnit;

    sget-object v4, Lcom/adapty/models/AdaptyPeriodUnit;->WEEK:Lcom/adapty/models/AdaptyPeriodUnit;

    sget-object v5, Lcom/adapty/models/AdaptyPeriodUnit;->MONTH:Lcom/adapty/models/AdaptyPeriodUnit;

    sget-object v6, Lcom/adapty/models/AdaptyPeriodUnit;->YEAR:Lcom/adapty/models/AdaptyPeriodUnit;

    filled-new-array {v3, v4, v5, v6}, [Lcom/adapty/models/AdaptyPeriodUnit;

    move-result-object v3

    invoke-static {v3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_1

    :cond_1
    move-object v2, v1

    :goto_1
    if-nez v2, :cond_2

    goto/16 :goto_4

    :cond_2
    invoke-virtual {v0}, Lcom/adapty/models/AdaptyProductSubscriptionPeriod;->getNumberOfUnits()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v3

    if-lez v3, :cond_3

    goto :goto_2

    :cond_3
    move-object v0, v1

    :goto_2
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getLocalizedString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x1

    if-ne v2, p2, :cond_4

    if-ne v0, v3, :cond_4

    return-object v1

    :cond_4
    sget-object v4, Lcom/adapty/ui/internal/text/TagResolver$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v4, v4, v5

    if-ne p2, v2, :cond_5

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getAmount()Ljava/math/BigDecimal;

    move-result-object p1

    int-to-long v2, v0

    invoke-static {v2, v3}, Ljava/math/BigDecimal;->valueOf(J)Ljava/math/BigDecimal;

    move-result-object p2

    const-string v0, "valueOf(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x4

    sget-object v2, Ljava/math/RoundingMode;->CEILING:Ljava/math/RoundingMode;

    invoke-virtual {p1, p2, v0, v2}, Ljava/math/BigDecimal;->divide(Ljava/math/BigDecimal;ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    move-result-object p1

    goto :goto_3

    :cond_5
    if-ne v4, v3, :cond_6

    iget-object p2, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceConverter:Lcom/adapty/ui/internal/text/PriceConverter;

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getAmount()Ljava/math/BigDecimal;

    move-result-object p1

    invoke-virtual {p2, p1, v2, v0}, Lcom/adapty/ui/internal/text/PriceConverter;->toDaily(Ljava/math/BigDecimal;Lcom/adapty/models/AdaptyPeriodUnit;I)Ljava/math/BigDecimal;

    move-result-object p1

    goto :goto_3

    :cond_6
    const/4 p2, 0x2

    if-ne v4, p2, :cond_7

    iget-object p2, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceConverter:Lcom/adapty/ui/internal/text/PriceConverter;

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getAmount()Ljava/math/BigDecimal;

    move-result-object p1

    invoke-virtual {p2, p1, v2, v0}, Lcom/adapty/ui/internal/text/PriceConverter;->toWeekly(Ljava/math/BigDecimal;Lcom/adapty/models/AdaptyPeriodUnit;I)Ljava/math/BigDecimal;

    move-result-object p1

    goto :goto_3

    :cond_7
    const/4 p2, 0x3

    if-ne v4, p2, :cond_8

    iget-object p2, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceConverter:Lcom/adapty/ui/internal/text/PriceConverter;

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getAmount()Ljava/math/BigDecimal;

    move-result-object p1

    invoke-virtual {p2, p1, v2, v0}, Lcom/adapty/ui/internal/text/PriceConverter;->toMonthly(Ljava/math/BigDecimal;Lcom/adapty/models/AdaptyPeriodUnit;I)Ljava/math/BigDecimal;

    move-result-object p1

    goto :goto_3

    :cond_8
    iget-object p2, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceConverter:Lcom/adapty/ui/internal/text/PriceConverter;

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getAmount()Ljava/math/BigDecimal;

    move-result-object p1

    invoke-virtual {p2, p1, v2, v0}, Lcom/adapty/ui/internal/text/PriceConverter;->toYearly(Ljava/math/BigDecimal;Lcom/adapty/models/AdaptyPeriodUnit;I)Ljava/math/BigDecimal;

    move-result-object p1

    :goto_3
    iget-object p2, p0, Lcom/adapty/ui/internal/text/TagResolver;->priceFormatter:Lcom/adapty/internal/utils/PriceFormatter;

    const-string v0, "pricePerPeriod"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, p1, v1}, Lcom/adapty/internal/utils/PriceFormatter;->format(Ljava/math/BigDecimal;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_9
    :goto_4
    return-object v1
.end method

.method private final formatPriceAmount(Lcom/adapty/models/AdaptyPaywallProduct$Price;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getCurrencyCode()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/text/TagResolver;->fractionDigitsForCurrency(Ljava/lang/String;)I

    move-result v0

    iget-object v1, p0, Lcom/adapty/ui/internal/text/TagResolver;->locale:Ljava/util/Locale;

    invoke-static {v1}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/text/NumberFormat;->setMinimumFractionDigits(I)V

    invoke-virtual {v1, v0}, Ljava/text/NumberFormat;->setMaximumFractionDigits(I)V

    const/4 v0, 0x1

    invoke-virtual {v1, v0}, Ljava/text/NumberFormat;->setGroupingUsed(Z)V

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getAmount()Ljava/math/BigDecimal;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "formatter.format(price.amount)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method private final formatPriceAmountFraction(Lcom/adapty/models/AdaptyPaywallProduct$Price;)Ljava/lang/String;
    .locals 4

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getCurrencyCode()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/text/TagResolver;->fractionDigitsForCurrency(Ljava/lang/String;)I

    move-result v0

    if-gtz v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    sget-object v1, Ljava/math/BigDecimal;->TEN:Ljava/math/BigDecimal;

    invoke-virtual {v1, v0}, Ljava/math/BigDecimal;->pow(I)Ljava/math/BigDecimal;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getAmount()Ljava/math/BigDecimal;

    move-result-object p1

    invoke-virtual {p1, v1}, Ljava/math/BigDecimal;->multiply(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    move-result-object p1

    const/4 v2, 0x0

    sget-object v3, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    invoke-virtual {p1, v2, v3}, Ljava/math/BigDecimal;->setScale(ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    move-result-object p1

    invoke-virtual {p1}, Ljava/math/BigDecimal;->toBigInteger()Ljava/math/BigInteger;

    move-result-object p1

    invoke-virtual {p1}, Ljava/math/BigInteger;->abs()Ljava/math/BigInteger;

    move-result-object p1

    invoke-virtual {v1}, Ljava/math/BigDecimal;->toBigInteger()Ljava/math/BigInteger;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/math/BigInteger;->mod(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object p1

    invoke-virtual {p1}, Ljava/math/BigInteger;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "fraction.toString()"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p1}, Lx12;->P0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final formatPriceAmountInteger(Lcom/adapty/models/AdaptyPaywallProduct$Price;)Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagResolver;->locale:Ljava/util/Locale;

    invoke-static {v0}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/text/NumberFormat;->setMaximumFractionDigits(I)V

    sget-object v1, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    invoke-virtual {v0, v1}, Ljava/text/NumberFormat;->setRoundingMode(Ljava/math/RoundingMode;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/text/NumberFormat;->setGroupingUsed(Z)V

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getAmount()Ljava/math/BigDecimal;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "formatter.format(price.amount)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method private final fractionDigitsForCurrency(Ljava/lang/String;)I
    .locals 0

    :try_start_0
    invoke-static {p1}, Ljava/util/Currency;->getInstance(Ljava/lang/String;)Ljava/util/Currency;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/Currency;->getDefaultFractionDigits()I

    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    const/4 p1, 0x2

    return p1
.end method

.method private final mergeParams(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    if-eqz p1, :cond_3

    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    if-eqz p2, :cond_2

    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p1, p2}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object p1

    :cond_2
    :goto_0
    return-object p1

    :cond_3
    :goto_1
    return-object p2
.end method

.method private final resolveConverter(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Lcom/adapty/ui/internal/text/ConverterSpec;)Lcom/adapty/ui/internal/text/TagConverter;
    .locals 3

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getConverterName$adapty_ui_release()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Lcom/adapty/ui/internal/text/ConverterSpec;->getName()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-nez v0, :cond_1

    return-object v1

    :cond_1
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getConverterName$adapty_ui_release()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getConverterParams$adapty_ui_release()Ljava/util/Map;

    move-result-object p1

    goto :goto_1

    :cond_2
    if-eqz p2, :cond_3

    invoke-virtual {p2}, Lcom/adapty/ui/internal/text/ConverterSpec;->getParams()Ljava/util/Map;

    move-result-object v1

    :cond_3
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getConverterParams$adapty_ui_release()Ljava/util/Map;

    move-result-object p1

    invoke-direct {p0, v1, p1}, Lcom/adapty/ui/internal/text/TagResolver;->mergeParams(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    :goto_1
    sget-object p2, Lcom/adapty/ui/internal/text/TagConverter;->Companion:Lcom/adapty/ui/internal/text/TagConverter$Companion;

    new-instance v1, Lcom/adapty/ui/internal/text/ConverterSpec;

    invoke-direct {v1, v0, p1}, Lcom/adapty/ui/internal/text/ConverterSpec;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {p2, v1}, Lcom/adapty/ui/internal/text/TagConverter$Companion;->fromJson(Lcom/adapty/ui/internal/text/ConverterSpec;)Lcom/adapty/ui/internal/text/TagConverter;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public final getCustomTagResolver()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/text/TagResolver;->customTagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    return-object v0
.end method

.method public final setCustomTagResolver(Lcom/adapty/ui/listeners/AdaptyUiTagResolver;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/ui/internal/text/TagResolver;->customTagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    return-void
.end method

.method public final tryResolveCustomTagOrNull(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "LXB;",
            "I)",
            "Lcom/adapty/ui/internal/text/StringWrapper$Str;"
        }
    .end annotation

    const-string p5, "item"

    invoke-static {p1, p5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p5, "assets"

    invoke-static {p3, p5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v4, p4

    check-cast v4, LfC;

    const p4, -0x4899e738

    invoke-virtual {v4, p4}, LfC;->Z(I)V

    iget-object p4, p0, Lcom/adapty/ui/internal/text/TagResolver;->customTagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getTag$adapty_ui_release()Ljava/lang/String;

    move-result-object p5

    invoke-interface {p4, p5}, Lcom/adapty/ui/listeners/AdaptyUiTagResolver;->replacement(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    const/4 p5, 0x0

    const/4 v6, 0x0

    if-nez p4, :cond_0

    invoke-virtual {v4, v6}, LfC;->p(Z)V

    return-object p5

    :cond_0
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->getAttrs$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    sget-object v0, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->Companion:Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;

    const/16 v5, 0xe48

    move-object v2, p2

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->from(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object p5

    :goto_0
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->getActions$adapty_ui_release()Ljava/util/List;

    move-result-object p1

    new-instance p2, Lcom/adapty/ui/internal/text/StringWrapper$Str;

    invoke-direct {p2, p4, p5, p1}, Lcom/adapty/ui/internal/text/StringWrapper$Str;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/text/ComposeTextAttrs;Ljava/util/List;)V

    invoke-virtual {v4, v6}, LfC;->p(Z)V

    return-object p2
.end method

.method public final tryResolveInlineTag(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Ljava/util/Map;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Locale;ZLXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/internal/text/TagValueSource;",
            ">;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "Ljava/util/Locale;",
            "Z",
            "LXB;",
            "I)",
            "Lcom/adapty/ui/internal/text/StringWrapper$Str;"
        }
    .end annotation

    const-string p8, "item"

    invoke-static {p1, p8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p8, "assets"

    invoke-static {p4, p8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p8, "locale"

    invoke-static {p5, p8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p7, LfC;

    const p8, 0x306d27ce

    invoke-virtual {p7, p8}, LfC;->Z(I)V

    const/4 p8, 0x0

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getTag$adapty_ui_release()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/internal/text/TagValueSource;

    if-nez p2, :cond_1

    :cond_0
    move-object p6, p7

    goto/16 :goto_8

    :cond_1
    instance-of v1, p2, Lcom/adapty/ui/internal/text/TagValueSource$Literal;

    if-eq v1, p6, :cond_2

    invoke-virtual {p7, p8}, LfC;->p(Z)V

    return-object v0

    :cond_2
    invoke-static {p2, p7, p8}, Lcom/adapty/ui/internal/text/TagValueSourceKt;->resolve(Lcom/adapty/ui/internal/text/TagValueSource;LXB;I)Ljava/lang/Object;

    move-result-object p6

    if-eqz p6, :cond_6

    instance-of v1, p2, Lcom/adapty/ui/internal/text/TagValueSource$Binding;

    if-eqz v1, :cond_3

    instance-of v1, p6, Ljava/lang/String;

    if-eqz v1, :cond_3

    move-object v1, v0

    goto :goto_0

    :cond_3
    invoke-virtual {p2}, Lcom/adapty/ui/internal/text/TagValueSource;->getDefaultConverter()Lcom/adapty/ui/internal/text/ConverterSpec;

    move-result-object v1

    invoke-direct {p0, p1, v1}, Lcom/adapty/ui/internal/text/TagResolver;->resolveConverter(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Lcom/adapty/ui/internal/text/ConverterSpec;)Lcom/adapty/ui/internal/text/TagConverter;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_4

    invoke-virtual {v1, p6, p5}, Lcom/adapty/ui/internal/text/TagConverter;->format(Ljava/lang/Object;Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p5

    goto :goto_1

    :cond_4
    invoke-static {p6}, Lcom/adapty/ui/internal/text/TagResolverKt;->access$toTagString(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p5

    :goto_1
    if-nez p5, :cond_5

    goto :goto_3

    :cond_5
    :goto_2
    move-object v1, p5

    move-object p5, p4

    move-object p4, p3

    goto :goto_6

    :cond_6
    :goto_3
    instance-of p2, p2, Lcom/adapty/ui/internal/text/TagValueSource$Binding;

    if-eqz p2, :cond_7

    sget-object p2, Lcom/adapty/ui/internal/text/MissingTagKind;->EMPTY_VARIABLE:Lcom/adapty/ui/internal/text/MissingTagKind;

    goto :goto_4

    :cond_7
    sget-object p2, Lcom/adapty/ui/internal/text/MissingTagKind;->UNKNOWN_TAG:Lcom/adapty/ui/internal/text/MissingTagKind;

    :goto_4
    iget-object p5, p0, Lcom/adapty/ui/internal/text/TagResolver;->missingTagHandler:Lkotlin/jvm/functions/Function2;

    if-eqz p5, :cond_8

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getTag$adapty_ui_release()Ljava/lang/String;

    move-result-object p6

    invoke-interface {p5, p6, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    move-object p5, p2

    goto :goto_5

    :cond_8
    move-object p5, v0

    :goto_5
    if-nez p5, :cond_5

    const-string p5, ""

    goto :goto_2

    :goto_6
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->getAttrs$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;

    move-result-object p3

    if-nez p3, :cond_9

    move-object p6, p7

    goto :goto_7

    :cond_9
    sget-object p2, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->Companion:Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;

    move-object p6, p7

    const/16 p7, 0xe48

    invoke-virtual/range {p2 .. p7}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->from(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v0

    :goto_7
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->getActions$adapty_ui_release()Ljava/util/List;

    move-result-object p1

    new-instance p2, Lcom/adapty/ui/internal/text/StringWrapper$Str;

    invoke-direct {p2, v1, v0, p1}, Lcom/adapty/ui/internal/text/StringWrapper$Str;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/text/ComposeTextAttrs;Ljava/util/List;)V

    invoke-virtual {p6, p8}, LfC;->p(Z)V

    return-object p2

    :goto_8
    invoke-virtual {p6, p8}, LfC;->p(Z)V

    return-object v0
.end method

.method public final tryResolveMissingTag(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;ZLXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;Z",
            "LXB;",
            "I)",
            "Lcom/adapty/ui/internal/text/StringWrapper$Str;"
        }
    .end annotation

    const-string p6, "item"

    invoke-static {p1, p6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p6, "assets"

    invoke-static {p3, p6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v4, p5

    check-cast v4, LfC;

    const p5, 0x4eb60f25

    invoke-virtual {v4, p5}, LfC;->Z(I)V

    const/4 p5, 0x0

    if-nez p4, :cond_0

    sget-object p1, Lcom/adapty/ui/internal/text/StringWrapper;->Companion:Lcom/adapty/ui/internal/text/StringWrapper$Companion;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/StringWrapper$Companion;->getCUSTOM_TAG_NOT_FOUND()Lcom/adapty/ui/internal/text/StringWrapper$Str;

    move-result-object p1

    invoke-virtual {v4, p5}, LfC;->p(Z)V

    return-object p1

    :cond_0
    iget-object p4, p0, Lcom/adapty/ui/internal/text/TagResolver;->missingTagHandler:Lkotlin/jvm/functions/Function2;

    const/4 p6, 0x0

    if-eqz p4, :cond_1

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getTag$adapty_ui_release()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lcom/adapty/ui/internal/text/MissingTagKind;->UNKNOWN_TAG:Lcom/adapty/ui/internal/text/MissingTagKind;

    invoke-interface {p4, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/String;

    goto :goto_0

    :cond_1
    move-object p4, p6

    :goto_0
    if-nez p4, :cond_2

    sget-object p1, Lcom/adapty/ui/internal/text/StringWrapper;->Companion:Lcom/adapty/ui/internal/text/StringWrapper$Companion;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/StringWrapper$Companion;->getEMPTY()Lcom/adapty/ui/internal/text/StringWrapper$Str;

    move-result-object p1

    invoke-virtual {v4, p5}, LfC;->p(Z)V

    return-object p1

    :cond_2
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->getAttrs$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;

    move-result-object v1

    if-nez v1, :cond_3

    goto :goto_1

    :cond_3
    sget-object v0, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->Companion:Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;

    const/16 v5, 0xe48

    move-object v2, p2

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->from(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object p6

    :goto_1
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->getActions$adapty_ui_release()Ljava/util/List;

    move-result-object p1

    new-instance p2, Lcom/adapty/ui/internal/text/StringWrapper$Str;

    invoke-direct {p2, p4, p6, p1}, Lcom/adapty/ui/internal/text/StringWrapper$Str;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/text/ComposeTextAttrs;Ljava/util/List;)V

    invoke-virtual {v4, p5}, LfC;->p(Z)V

    return-object p2
.end method

.method public final tryResolveProductTag(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Ljava/lang/String;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "LXB;",
            "I)",
            "Lcom/adapty/ui/internal/text/StringWrapper$Str;"
        }
    .end annotation

    const-string p7, "item"

    invoke-static {p1, p7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p7, "assets"

    invoke-static {p4, p7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p7, "products"

    invoke-static {p5, p7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v4, p6

    check-cast v4, LfC;

    const p6, 0x99a94dd

    invoke-virtual {v4, p6}, LfC;->Z(I)V

    sget-object p6, Lcom/adapty/ui/internal/text/ProductTags;->INSTANCE:Lcom/adapty/ui/internal/text/ProductTags;

    invoke-virtual {p6}, Lcom/adapty/ui/internal/text/ProductTags;->getAll()Ljava/util/Set;

    move-result-object p6

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getTag$adapty_ui_release()Ljava/lang/String;

    move-result-object p7

    invoke-interface {p6, p7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p6

    const/4 p7, 0x0

    const/4 v0, 0x0

    if-nez p6, :cond_0

    invoke-virtual {v4, p7}, LfC;->p(Z)V

    return-object v0

    :cond_0
    const-string p6, ""

    if-nez p2, :cond_1

    move-object p2, p6

    :cond_1
    invoke-interface {p5, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/models/AdaptyPaywallProduct;

    if-nez p2, :cond_2

    sget-object p1, Lcom/adapty/ui/internal/text/StringWrapper;->Companion:Lcom/adapty/ui/internal/text/StringWrapper$Companion;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/StringWrapper$Companion;->getPRODUCT_NOT_FOUND()Lcom/adapty/ui/internal/text/StringWrapper$Str;

    move-result-object p1

    invoke-virtual {v4, p7}, LfC;->p(Z)V

    return-object p1

    :cond_2
    invoke-static {p2}, Lcom/adapty/ui/internal/utils/UtilsKt;->firstDiscountOfferOrNull(Lcom/adapty/models/AdaptyPaywallProduct;)Lcom/adapty/models/AdaptyProductDiscountPhase;

    move-result-object p5

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;->getTag$adapty_ui_release()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    sparse-switch v2, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string p2, "OFFER_NUMBER_OF_PERIOD"

    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    goto/16 :goto_0

    :cond_3
    if-eqz p5, :cond_4

    invoke-virtual {p5}, Lcom/adapty/models/AdaptyProductDiscountPhase;->getLocalizedNumberOfPeriods()Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :cond_4
    move-object p2, v0

    goto/16 :goto_1

    :sswitch_1
    const-string p2, "OFFER_PERIOD"

    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_5

    goto/16 :goto_0

    :cond_5
    if-eqz p5, :cond_4

    invoke-virtual {p5}, Lcom/adapty/models/AdaptyProductDiscountPhase;->getLocalizedSubscriptionPeriod()Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_2
    const-string p5, "PRICE_PER_YEAR"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_6

    goto/16 :goto_0

    :cond_6
    sget-object p5, Lcom/adapty/models/AdaptyPeriodUnit;->YEAR:Lcom/adapty/models/AdaptyPeriodUnit;

    invoke-direct {p0, p2, p5}, Lcom/adapty/ui/internal/text/TagResolver;->createPricePerPeriodText(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_3
    const-string p5, "PRICE_PER_WEEK"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_7

    goto/16 :goto_0

    :cond_7
    sget-object p5, Lcom/adapty/models/AdaptyPeriodUnit;->WEEK:Lcom/adapty/models/AdaptyPeriodUnit;

    invoke-direct {p0, p2, p5}, Lcom/adapty/ui/internal/text/TagResolver;->createPricePerPeriodText(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_4
    const-string p5, "SUBSCRIPTION_PERIOD"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_8

    goto/16 :goto_0

    :cond_8
    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct;->getSubscriptionDetails()Lcom/adapty/models/AdaptyProductSubscriptionDetails;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Lcom/adapty/models/AdaptyProductSubscriptionDetails;->getLocalizedSubscriptionPeriod()Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_5
    const-string p5, "PRICE_PER_MONTH"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_9

    goto/16 :goto_0

    :cond_9
    sget-object p5, Lcom/adapty/models/AdaptyPeriodUnit;->MONTH:Lcom/adapty/models/AdaptyPeriodUnit;

    invoke-direct {p0, p2, p5}, Lcom/adapty/ui/internal/text/TagResolver;->createPricePerPeriodText(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_6
    const-string p2, "OFFER_PRICE_PER_MONTH"

    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_a

    goto/16 :goto_0

    :cond_a
    sget-object p2, Lcom/adapty/models/AdaptyPeriodUnit;->MONTH:Lcom/adapty/models/AdaptyPeriodUnit;

    invoke-direct {p0, p5, p2}, Lcom/adapty/ui/internal/text/TagResolver;->createOfferPricePerPeriodText(Lcom/adapty/models/AdaptyProductDiscountPhase;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_7
    const-string p2, "OFFER_PRICE_PER_YEAR"

    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_b

    goto/16 :goto_0

    :cond_b
    sget-object p2, Lcom/adapty/models/AdaptyPeriodUnit;->YEAR:Lcom/adapty/models/AdaptyPeriodUnit;

    invoke-direct {p0, p5, p2}, Lcom/adapty/ui/internal/text/TagResolver;->createOfferPricePerPeriodText(Lcom/adapty/models/AdaptyProductDiscountPhase;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_8
    const-string p2, "OFFER_PRICE_PER_WEEK"

    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_c

    goto/16 :goto_0

    :cond_c
    sget-object p2, Lcom/adapty/models/AdaptyPeriodUnit;->WEEK:Lcom/adapty/models/AdaptyPeriodUnit;

    invoke-direct {p0, p5, p2}, Lcom/adapty/ui/internal/text/TagResolver;->createOfferPricePerPeriodText(Lcom/adapty/models/AdaptyProductDiscountPhase;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_9
    const-string p5, "DESCRIPTION"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_d

    goto/16 :goto_0

    :cond_d
    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct;->getLocalizedDescription()Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_a
    const-string p5, "CURRENCY_SYMBOL"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_e

    goto/16 :goto_0

    :cond_e
    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getCurrencySymbol()Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_b
    const-string p5, "TITLE"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_f

    goto/16 :goto_0

    :cond_f
    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct;->getLocalizedTitle()Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_c
    const-string p5, "PRICE"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_10

    goto/16 :goto_0

    :cond_10
    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getLocalizedString()Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_d
    const-string p5, "CURRENCY_CODE"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_11

    goto/16 :goto_0

    :cond_11
    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getCurrencyCode()Ljava/lang/String;

    move-result-object p2

    goto/16 :goto_1

    :sswitch_e
    const-string p5, "PRICE_AMOUNT_FRACTION"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_12

    goto :goto_0

    :cond_12
    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object p2

    invoke-direct {p0, p2}, Lcom/adapty/ui/internal/text/TagResolver;->formatPriceAmountFraction(Lcom/adapty/models/AdaptyPaywallProduct$Price;)Ljava/lang/String;

    move-result-object p2

    goto :goto_1

    :sswitch_f
    const-string p5, "PRICE_PER_DAY"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_13

    goto :goto_0

    :cond_13
    sget-object p5, Lcom/adapty/models/AdaptyPeriodUnit;->DAY:Lcom/adapty/models/AdaptyPeriodUnit;

    invoke-direct {p0, p2, p5}, Lcom/adapty/ui/internal/text/TagResolver;->createPricePerPeriodText(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;

    move-result-object p2

    goto :goto_1

    :sswitch_10
    const-string p2, "OFFER_PRICE"

    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_14

    goto :goto_0

    :cond_14
    if-eqz p5, :cond_4

    invoke-virtual {p5}, Lcom/adapty/models/AdaptyProductDiscountPhase;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct$Price;->getLocalizedString()Ljava/lang/String;

    move-result-object p2

    goto :goto_1

    :sswitch_11
    const-string p5, "PRICE_AMOUNT_INTEGER"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_15

    goto :goto_0

    :cond_15
    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object p2

    invoke-direct {p0, p2}, Lcom/adapty/ui/internal/text/TagResolver;->formatPriceAmountInteger(Lcom/adapty/models/AdaptyPaywallProduct$Price;)Ljava/lang/String;

    move-result-object p2

    goto :goto_1

    :sswitch_12
    const-string p5, "PRICE_AMOUNT"

    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_16

    goto :goto_0

    :cond_16
    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct;->getPrice()Lcom/adapty/models/AdaptyPaywallProduct$Price;

    move-result-object p2

    invoke-direct {p0, p2}, Lcom/adapty/ui/internal/text/TagResolver;->formatPriceAmount(Lcom/adapty/models/AdaptyPaywallProduct$Price;)Ljava/lang/String;

    move-result-object p2

    goto :goto_1

    :sswitch_13
    const-string p2, "OFFER_PRICE_PER_DAY"

    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_17

    :goto_0
    move-object p2, p6

    goto :goto_1

    :cond_17
    sget-object p2, Lcom/adapty/models/AdaptyPeriodUnit;->DAY:Lcom/adapty/models/AdaptyPeriodUnit;

    invoke-direct {p0, p5, p2}, Lcom/adapty/ui/internal/text/TagResolver;->createOfferPricePerPeriodText(Lcom/adapty/models/AdaptyProductDiscountPhase;Lcom/adapty/models/AdaptyPeriodUnit;)Ljava/lang/String;

    move-result-object p2

    :goto_1
    if-nez p2, :cond_18

    goto :goto_2

    :cond_18
    move-object p6, p2

    :goto_2
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->getAttrs$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;

    move-result-object v1

    if-nez v1, :cond_19

    goto :goto_3

    :cond_19
    sget-object v0, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->Companion:Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;

    const/16 v5, 0xe48

    move-object v2, p3

    move-object v3, p4

    invoke-virtual/range {v0 .. v5}, Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;->from(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v0

    :goto_3
    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;->getActions$adapty_ui_release()Ljava/util/List;

    move-result-object p1

    new-instance p2, Lcom/adapty/ui/internal/text/StringWrapper$Str;

    invoke-direct {p2, p6, v0, p1}, Lcom/adapty/ui/internal/text/StringWrapper$Str;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/text/ComposeTextAttrs;Ljava/util/List;)V

    invoke-virtual {v4, p7}, LfC;->p(Z)V

    return-object p2

    nop

    :sswitch_data_0
    .sparse-switch
        -0x6a83d89f -> :sswitch_13
        -0x5bf267d2 -> :sswitch_12
        -0x46adc1f3 -> :sswitch_11
        -0x1e875e9a -> :sswitch_10
        -0x165533dc -> :sswitch_f
        -0x1397610d -> :sswitch_e
        -0x2691ea5 -> :sswitch_d
        0x48db929 -> :sswitch_c
        0x4c22a38 -> :sswitch_b
        0xf428186 -> :sswitch_a
        0x198917dc -> :sswitch_9
        0x1a1174af -> :sswitch_8
        0x1a125cf8 -> :sswitch_7
        0x2794e505 -> :sswitch_6
        0x2aad6508 -> :sswitch_5
        0x42b81b23 -> :sswitch_4
        0x4bb7684c -> :sswitch_3
        0x4bb85095 -> :sswitch_2
        0x4ce88924 -> :sswitch_1
        0x5fcc6f56 -> :sswitch_0
    .end sparse-switch
.end method
