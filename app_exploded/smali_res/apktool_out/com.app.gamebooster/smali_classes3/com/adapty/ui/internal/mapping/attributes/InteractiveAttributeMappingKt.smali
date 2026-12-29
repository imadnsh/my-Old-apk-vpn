.class public final Lcom/adapty/ui/internal/mapping/attributes/InteractiveAttributeMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0002H\u0002\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0002H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0002H\u0000\u00a8\u0006\u0007"
    }
    d2 = {
        "extractGroupId",
        "",
        "",
        "toAction",
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "toCondition",
        "Lcom/adapty/ui/internal/ui/element/Condition;",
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
.method private static final extractGroupId(Ljava/util/Map;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    const-string v0, "group_id"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Ljava/lang/String;

    if-eqz v0, :cond_0

    check-cast p0, Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-nez p0, :cond_1

    const-string p0, "group_A"

    :cond_1
    return-object p0
.end method

.method public static final toAction(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/Action;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/ui/element/Action;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "func"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_3

    const-string v1, "params"

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v3, v1, Ljava/util/Map;

    if-eqz v3, :cond_1

    move-object v2, v1

    check-cast v2, Ljava/util/Map;

    :cond_1
    if-nez v2, :cond_2

    sget-object v2, Lt00;->a:Lt00;

    :cond_2
    const-string v1, "scope"

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    sget-object v1, Lcom/adapty/ui/internal/utils/Scope;->Screen:Lcom/adapty/ui/internal/utils/Scope;

    invoke-static {p0, v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toScope(Ljava/lang/Object;Lcom/adapty/ui/internal/utils/Scope;)Lcom/adapty/ui/internal/utils/Scope;

    move-result-object p0

    new-instance v1, Lcom/adapty/ui/internal/ui/element/Action;

    invoke-direct {v1, v0, v2, p0}, Lcom/adapty/ui/internal/ui/element/Action;-><init>(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;)V

    return-object v1

    :cond_3
    sget-object p0, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v0, 0x1

    const-string v1, "Couldn\'t find \'func\' for action"

    invoke-static {v2, v1, p0, v0, v2}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0
.end method

.method public static final toCondition(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/Condition;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/ui/element/Condition;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "selected_section"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_4

    const-string v0, "section_id"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v0, v3

    :goto_0
    if-eqz v0, :cond_3

    const-string v1, "index"

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v1, p0, Ljava/lang/Number;

    if-eqz v1, :cond_1

    check-cast p0, Ljava/lang/Number;

    goto :goto_1

    :cond_1
    move-object p0, v3

    :goto_1
    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    new-instance v1, Lcom/adapty/ui/internal/ui/element/Condition$SelectedSection;

    invoke-direct {v1, v0, p0}, Lcom/adapty/ui/internal/ui/element/Condition$SelectedSection;-><init>(Ljava/lang/String;I)V

    return-object v1

    :cond_2
    const-string p0, "Couldn\'t find \'index\' for a \'selected_section\' condition"

    sget-object v0, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v3, p0, v0, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_3
    const-string p0, "Couldn\'t find \'section_id\' for a \'selected_section\' condition"

    sget-object v0, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v3, p0, v0, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_4
    const-string v1, "selected_product"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    const-string v0, "product_id"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_5

    check-cast v0, Ljava/lang/String;

    goto :goto_2

    :cond_5
    move-object v0, v3

    :goto_2
    if-eqz v0, :cond_6

    new-instance v1, Lcom/adapty/ui/internal/ui/element/Condition$SelectedProduct;

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/attributes/InteractiveAttributeMappingKt;->extractGroupId(Ljava/util/Map;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, v0, p0}, Lcom/adapty/ui/internal/ui/element/Condition$SelectedProduct;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    :cond_6
    const-string p0, "Couldn\'t find \'product_id\' for a \'selected_product\' condition"

    sget-object v0, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v3, p0, v0, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0

    :cond_7
    sget-object p0, Lcom/adapty/ui/internal/ui/element/Condition$Unknown;->INSTANCE:Lcom/adapty/ui/internal/ui/element/Condition$Unknown;

    return-object p0
.end method
