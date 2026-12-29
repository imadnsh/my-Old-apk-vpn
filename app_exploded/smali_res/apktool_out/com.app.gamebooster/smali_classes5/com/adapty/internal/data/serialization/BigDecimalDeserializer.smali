.class public final Lcom/adapty/internal/data/serialization/BigDecimalDeserializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMB0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LMB0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/BigDecimalDeserializer;",
        "LMB0;",
        "Ljava/math/BigDecimal;",
        "<init>",
        "()V",
        "LPB0;",
        "jsonElement",
        "Ljava/lang/reflect/Type;",
        "type",
        "LLB0;",
        "jsonDeserializationContext",
        "deserialize",
        "(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/math/BigDecimal;",
        "adapty_release"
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
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/data/serialization/BigDecimalDeserializer;->deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/math/BigDecimal;

    move-result-object p1

    return-object p1
.end method

.method public deserialize(LPB0;Ljava/lang/reflect/Type;LLB0;)Ljava/math/BigDecimal;
    .locals 1

    const-string p2, "jsonElement"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    :try_start_0
    invoke-virtual {p1}, LPB0;->a()Ljava/math/BigDecimal;

    move-result-object p2

    .line 3
    const-string p3, "{\n            jsonElement.asBigDecimal\n        }"

    invoke-static {p2, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p2

    .line 4
    :catch_0
    :try_start_1
    new-instance p2, LlC0;

    .line 5
    invoke-virtual {p1}, LPB0;->n()Ljava/lang/String;

    move-result-object p1

    const-string p3, "jsonElement.asString"

    invoke-static {p1, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, ","

    const-string v0, "."

    invoke-static {p1, p3, v0}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p3, "[^0-9.]"

    .line 6
    invoke-static {p3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object p3

    const-string v0, "compile(...)"

    invoke-static {p3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    const-string v0, ""

    .line 8
    invoke-virtual {p3, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p3, "replaceAll(...)"

    invoke-static {p1, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-direct {p2, p1}, LlC0;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {p2}, LlC0;->a()Ljava/math/BigDecimal;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    .line 11
    :catch_1
    sget-object p1, Ljava/math/BigDecimal;->ZERO:Ljava/math/BigDecimal;

    .line 12
    :goto_0
    const-string p2, "{\n            try {\n    \u2026O\n            }\n        }"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
