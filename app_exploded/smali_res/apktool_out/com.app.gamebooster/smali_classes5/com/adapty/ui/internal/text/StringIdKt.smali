.class public final Lcom/adapty/ui/internal/text/StringIdKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u000e\u0010\u0002\u001a\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0008H\u0002\u001a\u0018\u0010\t\u001a\u00020\n2\u000e\u0010\u0002\u001a\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0008H\u0002\u001a\u000e\u0010\u000b\u001a\u0004\u0018\u00010\u000c*\u00020\u0003H\u0000\u00a8\u0006\r"
    }
    d2 = {
        "mapStringSource",
        "Lcom/adapty/ui/internal/utils/StringSource;",
        "item",
        "",
        "mapTagValueSource",
        "Lcom/adapty/ui/internal/text/TagValueSource;",
        "parseScope",
        "Lcom/adapty/ui/internal/utils/Scope;",
        "",
        "parseVariable",
        "",
        "toStringId",
        "Lcom/adapty/ui/internal/text/StringId;",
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
.method private static final mapStringSource(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/StringSource;
    .locals 6

    instance-of v0, p0, Ljava/lang/String;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lez v0, :cond_0

    new-instance v0, Lcom/adapty/ui/internal/utils/StringSource$Value;

    check-cast p0, Ljava/lang/String;

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/utils/StringSource$Value;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_0
    instance-of v0, p0, Ljava/util/Map;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    new-instance v0, Lcom/adapty/ui/internal/utils/StringSource$Binding;

    check-cast p0, Ljava/util/Map;

    invoke-static {p0}, Lcom/adapty/ui/internal/text/StringIdKt;->parseVariable(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    invoke-static {p0}, Lcom/adapty/ui/internal/text/StringIdKt;->parseScope(Ljava/util/Map;)Lcom/adapty/ui/internal/utils/Scope;

    move-result-object v3

    const-string v4, "converter"

    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/String;

    if-eqz v5, :cond_1

    move-object v1, v4

    check-cast v1, Ljava/lang/String;

    :cond_1
    const-string v4, "converter_params"

    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-direct {v0, v2, v3, v1, p0}, Lcom/adapty/ui/internal/utils/StringSource$Binding;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0

    :cond_2
    return-object v1
.end method

.method private static final mapTagValueSource(Ljava/lang/Object;)Lcom/adapty/ui/internal/text/TagValueSource;
    .locals 6

    instance-of v0, p0, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lez v0, :cond_0

    new-instance v0, Lcom/adapty/ui/internal/text/TagValueSource$Literal;

    const/4 v2, 0x2

    invoke-direct {v0, p0, v1, v2, v1}, Lcom/adapty/ui/internal/text/TagValueSource$Literal;-><init>(Ljava/lang/Object;Lcom/adapty/ui/internal/text/ConverterSpec;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0

    :cond_0
    instance-of v0, p0, Ljava/util/Map;

    if-eqz v0, :cond_2

    new-instance v0, Lcom/adapty/ui/internal/text/TagValueSource$Binding;

    check-cast p0, Ljava/util/Map;

    invoke-static {p0}, Lcom/adapty/ui/internal/text/StringIdKt;->parseVariable(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v2

    invoke-static {p0}, Lcom/adapty/ui/internal/text/StringIdKt;->parseScope(Ljava/util/Map;)Lcom/adapty/ui/internal/utils/Scope;

    move-result-object v3

    const-string v4, "converter"

    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/String;

    if-eqz v5, :cond_1

    move-object v1, v4

    check-cast v1, Ljava/lang/String;

    :cond_1
    const-string v4, "converter_params"

    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-direct {v0, v2, v3, v1, p0}, Lcom/adapty/ui/internal/text/TagValueSource$Binding;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0

    :cond_2
    return-object v1
.end method

.method private static final parseScope(Ljava/util/Map;)Lcom/adapty/ui/internal/utils/Scope;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/utils/Scope;"
        }
    .end annotation

    const-string v0, "scope"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Ljava/lang/String;

    if-eqz v0, :cond_0

    check-cast p0, Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    const-string v0, "global"

    invoke-static {p0, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    sget-object p0, Lcom/adapty/ui/internal/utils/Scope;->Global:Lcom/adapty/ui/internal/utils/Scope;

    return-object p0

    :cond_1
    sget-object p0, Lcom/adapty/ui/internal/utils/Scope;->Screen:Lcom/adapty/ui/internal/utils/Scope;

    return-object p0
.end method

.method private static final parseVariable(Ljava/util/Map;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    const-string v0, "var"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p0, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p0, v1

    :goto_0
    if-eqz p0, :cond_1

    return-object p0

    :cond_1
    sget-object p0, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v0, 0x1

    const-string v2, "Couldn\'t find \'var\' for data binding"

    invoke-static {v1, v2, p0, v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0
.end method

.method public static final toStringId(Ljava/lang/Object;)Lcom/adapty/ui/internal/text/StringId;
    .locals 7

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Ljava/util/Map;

    const/4 v1, 0x0

    if-eqz v0, :cond_a

    move-object v0, p0

    check-cast v0, Ljava/util/Map;

    const-string v2, "product"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-static {v2}, Lcom/adapty/ui/internal/text/StringIdKt;->mapStringSource(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-eqz v2, :cond_2

    const-string p0, "suffix"

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Ljava/lang/String;

    if-eqz v0, :cond_1

    move-object v1, p0

    check-cast v1, Ljava/lang/String;

    :cond_1
    new-instance p0, Lcom/adapty/ui/internal/text/StringId$Product;

    invoke-direct {p0, v2, v1}, Lcom/adapty/ui/internal/text/StringId$Product;-><init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/lang/String;)V

    return-object p0

    :cond_2
    const-string v2, "string_id"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_a

    invoke-static {v3}, Lcom/adapty/ui/internal/text/StringIdKt;->mapStringSource(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object p0

    if-nez p0, :cond_3

    goto :goto_4

    :cond_3
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    instance-of v6, v5, Ljava/lang/String;

    if-eqz v6, :cond_5

    check-cast v5, Ljava/lang/String;

    goto :goto_2

    :cond_5
    move-object v5, v1

    :goto_2
    if-nez v5, :cond_6

    goto :goto_1

    :cond_6
    invoke-virtual {v5, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4

    if-eqz v4, :cond_4

    invoke-static {v4}, Lcom/adapty/ui/internal/text/StringIdKt;->mapTagValueSource(Ljava/lang/Object;)Lcom/adapty/ui/internal/text/TagValueSource;

    move-result-object v4

    if-nez v4, :cond_7

    goto :goto_1

    :cond_7
    invoke-interface {v3, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_8
    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_9

    goto :goto_3

    :cond_9
    move-object v1, v3

    :goto_3
    new-instance v0, Lcom/adapty/ui/internal/text/StringId$Str;

    invoke-direct {v0, p0, v1}, Lcom/adapty/ui/internal/text/StringId$Str;-><init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Map;)V

    return-object v0

    :cond_a
    invoke-static {p0}, Lcom/adapty/ui/internal/text/StringIdKt;->mapStringSource(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/StringSource;

    move-result-object p0

    if-eqz p0, :cond_b

    new-instance v0, Lcom/adapty/ui/internal/text/StringId$Str;

    invoke-direct {v0, p0, v1}, Lcom/adapty/ui/internal/text/StringId$Str;-><init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Map;)V

    return-object v0

    :cond_b
    :goto_4
    return-object v1
.end method
