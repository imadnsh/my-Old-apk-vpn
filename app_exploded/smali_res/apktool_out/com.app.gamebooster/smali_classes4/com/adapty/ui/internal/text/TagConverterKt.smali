.class public final Lcom/adapty/ui/internal/text/TagConverterKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\"\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\"\u0014\u0010\u000c\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000b\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u000e\"\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u00048\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u00048\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\u00048\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u000e\u00a8\u0006\u0014"
    }
    d2 = {
        "",
        "",
        "coerceToDouble",
        "(Ljava/lang/Object;)Ljava/lang/Double;",
        "",
        "Ljava/util/Locale;",
        "locale",
        "applyDecimalSeparator",
        "(Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;",
        "LcG1;",
        "NUMBER_FORMAT_REGEX",
        "LcG1;",
        "INTEGER_FORMAT_REGEX",
        "DEFAULT_NUMBER_FORMAT",
        "Ljava/lang/String;",
        "DEFAULT_TIMER_COMPONENT_FORMAT",
        "DEFAULT_TIMER_TOTAL_FORMAT",
        "CONVERTER_PARAM_FORMAT",
        "CONVERTER_PARAM_DATE_STYLE",
        "CONVERTER_PARAM_TIME_STYLE",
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
.field public static final CONVERTER_PARAM_DATE_STYLE:Ljava/lang/String; = "date_style"

.field public static final CONVERTER_PARAM_FORMAT:Ljava/lang/String; = "format"

.field public static final CONVERTER_PARAM_TIME_STYLE:Ljava/lang/String; = "time_style"

.field private static final DEFAULT_NUMBER_FORMAT:Ljava/lang/String; = "%d"

.field private static final DEFAULT_TIMER_COMPONENT_FORMAT:Ljava/lang/String; = "%01d"

.field private static final DEFAULT_TIMER_TOTAL_FORMAT:Ljava/lang/String; = "%d"

.field private static final INTEGER_FORMAT_REGEX:LcG1;

.field private static final NUMBER_FORMAT_REGEX:LcG1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LcG1;

    const-string v1, "^%[+\\-0 ]*(\\d+)?(\\.\\d+)?[df]$"

    invoke-direct {v0, v1}, LcG1;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/adapty/ui/internal/text/TagConverterKt;->NUMBER_FORMAT_REGEX:LcG1;

    new-instance v0, LcG1;

    const-string v1, "^%[+\\-0 ]*\\d*d$"

    invoke-direct {v0, v1}, LcG1;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/adapty/ui/internal/text/TagConverterKt;->INTEGER_FORMAT_REGEX:LcG1;

    return-void
.end method

.method public static final synthetic access$applyDecimalSeparator(Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/text/TagConverterKt;->applyDecimalSeparator(Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$coerceToDouble(Ljava/lang/Object;)Ljava/lang/Double;
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/text/TagConverterKt;->coerceToDouble(Ljava/lang/Object;)Ljava/lang/Double;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getINTEGER_FORMAT_REGEX$p()LcG1;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/text/TagConverterKt;->INTEGER_FORMAT_REGEX:LcG1;

    return-object v0
.end method

.method public static final synthetic access$getNUMBER_FORMAT_REGEX$p()LcG1;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/text/TagConverterKt;->NUMBER_FORMAT_REGEX:LcG1;

    return-object v0
.end method

.method private static final applyDecimalSeparator(Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;
    .locals 1

    invoke-static {p1}, Ljava/text/DecimalFormatSymbols;->getInstance(Ljava/util/Locale;)Ljava/text/DecimalFormatSymbols;

    move-result-object p1

    invoke-virtual {p1}, Ljava/text/DecimalFormatSymbols;->getDecimalSeparator()C

    move-result p1

    const/16 v0, 0x2e

    if-ne p1, v0, :cond_0

    return-object p0

    :cond_0
    invoke-static {p0, v0, p1}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static final coerceToDouble(Ljava/lang/Object;)Ljava/lang/Double;
    .locals 2

    instance-of v0, p0, Ljava/lang/Number;

    if-eqz v0, :cond_0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    return-object p0

    :cond_0
    instance-of v0, p0, Ljava/lang/String;

    if-eqz v0, :cond_1

    check-cast p0, Ljava/lang/String;

    invoke-static {p0}, LD12;->h0(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method
