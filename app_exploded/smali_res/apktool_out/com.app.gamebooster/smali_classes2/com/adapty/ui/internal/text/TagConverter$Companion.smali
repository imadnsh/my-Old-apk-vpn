.class public final Lcom/adapty/ui/internal/text/TagConverter$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/text/TagConverter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0002J\u000e\u0010\n\u001a\u0004\u0018\u00010\u0008*\u00020\u0006H\u0002\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/TagConverter$Companion;",
        "",
        "()V",
        "fromJson",
        "Lcom/adapty/ui/internal/text/TagConverter;",
        "spec",
        "Lcom/adapty/ui/internal/text/ConverterSpec;",
        "validateNumberFormat",
        "",
        "format",
        "formatParam",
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
    invoke-direct {p0}, Lcom/adapty/ui/internal/text/TagConverter$Companion;-><init>()V

    return-void
.end method

.method private final formatParam(Lcom/adapty/ui/internal/text/ConverterSpec;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/ConverterSpec;->getParams()Ljava/util/Map;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const-string v1, "format"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    instance-of v1, p1, Ljava/lang/String;

    if-eqz v1, :cond_1

    check-cast p1, Ljava/lang/String;

    return-object p1

    :cond_1
    return-object v0
.end method

.method private final validateNumberFormat(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    invoke-static {}, Lcom/adapty/ui/internal/text/TagConverterKt;->access$getNUMBER_FORMAT_REGEX$p()LcG1;

    move-result-object v1

    invoke-virtual {v1, p1}, LcG1;->c(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    return-object p1

    :cond_1
    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/internal/text/TagConverter$Companion$validateNumberFormat$1;

    invoke-direct {v2, p1}, Lcom/adapty/ui/internal/text/TagConverter$Companion$validateNumberFormat$1;-><init>(Ljava/lang/String;)V

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v0
.end method


# virtual methods
.method public final fromJson(Lcom/adapty/ui/internal/text/ConverterSpec;)Lcom/adapty/ui/internal/text/TagConverter;
    .locals 4

    const-string v0, "spec"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/ui/internal/text/TagConverter$Timer;->Factory:Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/ConverterSpec;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/ConverterSpec;->getParams()Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/adapty/ui/internal/text/TagConverter$Timer$Factory;->fromParams(Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/ui/internal/text/TagConverter$Timer;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/ConverterSpec;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, -0x3da724b7

    const-string v3, "%d"

    if-eq v1, v2, :cond_5

    const v2, -0x28779bbb    # -2.99928471E14f

    if-eq v1, v2, :cond_3

    const v2, -0xed54742

    if-eq v1, v2, :cond_1

    goto :goto_1

    :cond_1
    const-string v1, "date_time"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    sget-object v0, Lcom/adapty/ui/internal/text/TagConverter$DateTime;->Factory:Lcom/adapty/ui/internal/text/TagConverter$DateTime$Factory;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/ConverterSpec;->getParams()Ljava/util/Map;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/text/TagConverter$DateTime$Factory;->fromParams(Ljava/util/Map;)Lcom/adapty/ui/internal/text/TagConverter$DateTime;

    move-result-object p1

    return-object p1

    :cond_3
    const-string v1, "percent"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    new-instance v0, Lcom/adapty/ui/internal/text/TagConverter$Percent;

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/text/TagConverter$Companion;->formatParam(Lcom/adapty/ui/internal/text/ConverterSpec;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/text/TagConverter$Companion;->validateNumberFormat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_4

    goto :goto_0

    :cond_4
    move-object v3, p1

    :goto_0
    invoke-direct {v0, v3}, Lcom/adapty/ui/internal/text/TagConverter$Percent;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_5
    const-string v1, "number"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_6
    :goto_1
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/text/TagConverter$Companion$fromJson$2;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/text/TagConverter$Companion$fromJson$2;-><init>(Lcom/adapty/ui/internal/text/ConverterSpec;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    const/4 p1, 0x0

    return-object p1

    :cond_7
    new-instance v0, Lcom/adapty/ui/internal/text/TagConverter$Number;

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/text/TagConverter$Companion;->formatParam(Lcom/adapty/ui/internal/text/ConverterSpec;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/adapty/ui/internal/text/TagConverter$Companion;->validateNumberFormat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_8

    goto :goto_2

    :cond_8
    move-object v3, p1

    :goto_2
    invoke-direct {v0, v3}, Lcom/adapty/ui/internal/text/TagConverter$Number;-><init>(Ljava/lang/String;)V

    return-object v0
.end method
