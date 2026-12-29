.class public final Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/TagConverter$Timer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Factory"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0008\u0003\u0008\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J(\u0010\u0007\u001a\u0004\u0018\u00010\u00082\u0006\u0010\t\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000cJ\u0012\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;",
        "",
        "()V",
        "SECONDS_PER_DAY",
        "",
        "SECONDS_PER_HOUR",
        "SECONDS_PER_MINUTE",
        "fromParams",
        "Lcom/adapty/ui/internal/text/TagConverter$Timer;",
        "name",
        "",
        "params",
        "",
        "validateIntegerFormat",
        "format",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;-><init>()V

    return-void
.end method

.method private final validateIntegerFormat(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    invoke-static {}, Lcom/adapty/ui/internal/text/TagConverterKt;->access$getINTEGER_FORMAT_REGEX$p()LcG1;

    move-result-object v0

    invoke-virtual {v0, p1}, LcG1;->c(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory$validateIntegerFormat$1;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory$validateIntegerFormat$1;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    const/4 p1, 0x0

    return-object p1
.end method


# virtual methods
.method public final fromParams(Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/ui/internal/text/TagConverter$Timer;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/adapty/ui/internal/text/TagConverter$Timer;"
        }
    .end annotation

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    const-string v1, "format"

    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    goto :goto_0

    :cond_0
    move-object p2, v0

    :goto_0
    instance-of v1, p2, Ljava/lang/String;

    if-eqz v1, :cond_1

    check-cast p2, Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object p2, v0

    :goto_1
    if-eqz p2, :cond_2

    invoke-direct {p0, p2}, Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;->validateIntegerFormat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    goto :goto_2

    :cond_2
    move-object p2, v0

    :goto_2
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v1

    const-string v2, "%01d"

    const-string v3, "%d"

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_3

    :sswitch_0
    const-string v1, "seconds"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto/16 :goto_3

    :cond_3
    new-instance p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$Seconds;

    if-nez p2, :cond_4

    move-object p2, v2

    :cond_4
    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/text/TagConverter$Timer$Seconds;-><init>(Ljava/lang/String;)V

    return-object p1

    :sswitch_1
    const-string v1, "minutes"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto/16 :goto_3

    :cond_5
    new-instance p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$Minutes;

    if-nez p2, :cond_6

    move-object p2, v2

    :cond_6
    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/text/TagConverter$Timer$Minutes;-><init>(Ljava/lang/String;)V

    return-object p1

    :sswitch_2
    const-string v1, "total_milliseconds"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    goto/16 :goto_3

    :cond_7
    new-instance p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMilliseconds;

    if-nez p2, :cond_8

    move-object p2, v3

    :cond_8
    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMilliseconds;-><init>(Ljava/lang/String;)V

    return-object p1

    :sswitch_3
    const-string v1, "hours"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    goto/16 :goto_3

    :cond_9
    new-instance p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$Hours;

    if-nez p2, :cond_a

    move-object p2, v2

    :cond_a
    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/text/TagConverter$Timer$Hours;-><init>(Ljava/lang/String;)V

    return-object p1

    :sswitch_4
    const-string p2, "milliseconds"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_b

    goto/16 :goto_3

    :cond_b
    sget-object p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;->INSTANCE:Lcom/adapty/ui/internal/text/TagConverter$Timer$Milliseconds;

    return-object p1

    :sswitch_5
    const-string v1, "days"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_c

    goto :goto_3

    :cond_c
    new-instance p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$Days;

    if-nez p2, :cond_d

    move-object p2, v2

    :cond_d
    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/text/TagConverter$Timer$Days;-><init>(Ljava/lang/String;)V

    return-object p1

    :sswitch_6
    const-string v1, "total_seconds"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_e

    goto :goto_3

    :cond_e
    new-instance p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalSeconds;

    if-nez p2, :cond_f

    move-object p2, v3

    :cond_f
    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalSeconds;-><init>(Ljava/lang/String;)V

    return-object p1

    :sswitch_7
    const-string p2, "deciseconds"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_10

    goto :goto_3

    :cond_10
    sget-object p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$Deciseconds;->INSTANCE:Lcom/adapty/ui/internal/text/TagConverter$Timer$Deciseconds;

    return-object p1

    :sswitch_8
    const-string p2, "centiseconds"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_11

    goto :goto_3

    :cond_11
    sget-object p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$Centiseconds;->INSTANCE:Lcom/adapty/ui/internal/text/TagConverter$Timer$Centiseconds;

    return-object p1

    :sswitch_9
    const-string v1, "total_hours"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_12

    goto :goto_3

    :cond_12
    new-instance p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalHours;

    if-nez p2, :cond_13

    move-object p2, v3

    :cond_13
    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalHours;-><init>(Ljava/lang/String;)V

    return-object p1

    :sswitch_a
    const-string v1, "total_days"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_14

    goto :goto_3

    :cond_14
    new-instance p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalDays;

    if-nez p2, :cond_15

    move-object p2, v3

    :cond_15
    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalDays;-><init>(Ljava/lang/String;)V

    return-object p1

    :sswitch_b
    const-string v1, "total_minutes"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_16

    :goto_3
    return-object v0

    :cond_16
    new-instance p1, Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMinutes;

    if-nez p2, :cond_17

    move-object p2, v3

    :cond_17
    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/text/TagConverter$Timer$TotalMinutes;-><init>(Ljava/lang/String;)V

    return-object p1

    :sswitch_data_0
    .sparse-switch
        -0x363de51c -> :sswitch_b
        -0x2a12c78e -> :sswitch_a
        -0x18077dac -> :sswitch_9
        -0x10b8ec62 -> :sswitch_8
        -0xe70ec08 -> :sswitch_7
        -0x49b77c -> :sswitch_6
        0x2ef057 -> :sswitch_5
        0x513fa12 -> :sswitch_4
        0x5edc70f -> :sswitch_3
        0x1f41f72d -> :sswitch_2
        0x3f791cdf -> :sswitch_1
        0x756d4a7f -> :sswitch_0
    .end sparse-switch
.end method
