.class public final Lcom/adapty/ui/internal/mapping/element/TextFieldElementMappingKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0002\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002H\u0002\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0007H\u0002\u001a\u0014\u0010\u0008\u001a\u00020\t*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0007H\u0002\u001a\u000e\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\u0002H\u0002\u001a\u0014\u0010\u000c\u001a\u00020\r*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u0007H\u0002\u001a\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u0002H\u0002\u001a,\u0010\u0010\u001a\u00020\u0011*\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00072\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u0007j\u0002`\u0014H\u0000\u00a8\u0006\u0015"
    }
    d2 = {
        "toAutoCapitalization",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;",
        "",
        "toContentType",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;",
        "toInputConstraints",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;",
        "",
        "toKeyboardOptions",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;",
        "toKeyboardType",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;",
        "toPlaceholder",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;",
        "toSubmitButton",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;",
        "toTextFieldElement",
        "Lcom/adapty/ui/internal/ui/element/UIElement;",
        "assets",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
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
.method private static final toAutoCapitalization(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "characters"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->CHARACTERS:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    return-object p0

    :sswitch_1
    const-string v0, "sentences"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->SENTENCES:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    return-object p0

    :sswitch_2
    const-string v0, "words"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->WORDS:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    return-object p0

    :sswitch_3
    const-string v0, "never"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    :goto_0
    const/4 p0, 0x0

    return-object p0

    :cond_3
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->NEVER:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        0x63dca8c -> :sswitch_3
        0x6c11aa9 -> :sswitch_2
        0x1d36f670 -> :sswitch_1
        0x4a3baa6a -> :sswitch_0
    .end sparse-switch
.end method

.method private static final toContentType(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "birthdate_month"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto/16 :goto_0

    :cond_0
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->BIRTHDATE_MONTH:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_1
    const-string v0, "credit_card_expiration_month"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto/16 :goto_0

    :cond_1
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->CREDIT_CARD_EXPIRATION_MONTH:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_2
    const-string v0, "credit_card_security_code"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto/16 :goto_0

    :cond_2
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->CREDIT_CARD_SECURITY_CODE:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_3
    const-string v0, "birthdate_year"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto/16 :goto_0

    :cond_3
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->BIRTHDATE_YEAR:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_4
    const-string v0, "password"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto/16 :goto_0

    :cond_4
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->PASSWORD:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_5
    const-string v0, "country"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    goto/16 :goto_0

    :cond_5
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->COUNTRY:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_6
    const-string v0, "one_time_code"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    goto/16 :goto_0

    :cond_6
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->ONE_TIME_CODE:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_7
    const-string v0, "birthdate_day"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_7

    goto/16 :goto_0

    :cond_7
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->BIRTHDATE_DAY:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_8
    const-string v0, "middle_name"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_8

    goto/16 :goto_0

    :cond_8
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->MIDDLE_NAME:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_9
    const-string v0, "credit_card_expiration_year"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_9

    goto/16 :goto_0

    :cond_9
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->CREDIT_CARD_EXPIRATION_YEAR:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_a
    const-string v0, "name_suffix"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_a

    goto/16 :goto_0

    :cond_a
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->NAME_SUFFIX:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_b
    const-string v0, "name_prefix"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_b

    goto/16 :goto_0

    :cond_b
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->NAME_PREFIX:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_c
    const-string v0, "state"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_c

    goto/16 :goto_0

    :cond_c
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->STATE:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_d
    const-string v0, "phone"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_d

    goto/16 :goto_0

    :cond_d
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->PHONE:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_e
    const-string v0, "email"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_e

    goto/16 :goto_0

    :cond_e
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->EMAIL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_f
    const-string v0, "name"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_f

    goto/16 :goto_0

    :cond_f
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->NAME:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_10
    const-string v0, "city"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_10

    goto/16 :goto_0

    :cond_10
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->CITY:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_11
    const-string v0, "username"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_11

    goto :goto_0

    :cond_11
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->USERNAME:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_12
    const-string v0, "new_password"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_12

    goto :goto_0

    :cond_12
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->NEW_PASSWORD:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_13
    const-string v0, "credit_card_expiration"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_13

    goto :goto_0

    :cond_13
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->CREDIT_CARD_EXPIRATION:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_14
    const-string v0, "family_name"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_14

    goto :goto_0

    :cond_14
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->FAMILY_NAME:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_15
    const-string v0, "credit_card_number"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_15

    goto :goto_0

    :cond_15
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->CREDIT_CARD_NUMBER:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_16
    const-string v0, "birthdate"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_16

    goto :goto_0

    :cond_16
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->BIRTHDATE:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_17
    const-string v0, "given_name"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_17

    goto :goto_0

    :cond_17
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->GIVEN_NAME:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_18
    const-string v0, "street_address"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_18

    goto :goto_0

    :cond_18
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->STREET_ADDRESS:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    :sswitch_19
    const-string v0, "postal_code"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_19

    :goto_0
    const/4 p0, 0x0

    return-object p0

    :cond_19
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;->POSTAL_CODE:Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7a624f1f -> :sswitch_19
        -0x72862048 -> :sswitch_18
        -0x649e9df3 -> :sswitch_17
        -0x48111313 -> :sswitch_16
        -0x42eed8ee -> :sswitch_15
        -0x3b84a97a -> :sswitch_14
        -0x273f7608 -> :sswitch_13
        -0x175de9a6 -> :sswitch_12
        -0xfd6772a -> :sswitch_11
        0x2e996b -> :sswitch_10
        0x337a8b -> :sswitch_f
        0x5c24b9c -> :sswitch_e
        0x65b3d6e -> :sswitch_d
        0x68ac491 -> :sswitch_c
        0xe1752c6 -> :sswitch_b
        0x13609785 -> :sswitch_a
        0x13d23224 -> :sswitch_9
        0x19190ef5 -> :sswitch_8
        0x1bd1614a -> :sswitch_7
        0x20c82d86 -> :sswitch_6
        0x39175796 -> :sswitch_5
        0x4889ba9b -> :sswitch_4
        0x5e64604f -> :sswitch_3
        0x643907a3 -> :sswitch_2
        0x65cfb579 -> :sswitch_1
        0x6d834cae -> :sswitch_0
    .end sparse-switch
.end method

.method private static final toInputConstraints(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;"
        }
    .end annotation

    const-string v0, "regex"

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
    if-eqz v0, :cond_1

    new-instance v1, LcG1;

    invoke-direct {v1, v0}, LcG1;-><init>(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    const-string v0, "max_length"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Ljava/lang/Number;

    if-eqz v0, :cond_2

    check-cast p0, Ljava/lang/Number;

    goto :goto_2

    :cond_2
    move-object p0, v2

    :goto_2
    if-eqz p0, :cond_3

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    if-lez p0, :cond_3

    move-object v2, v0

    :cond_3
    new-instance p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;

    invoke-direct {p0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;-><init>(LcG1;Ljava/lang/Integer;)V

    return-object p0
.end method

.method private static final toKeyboardOptions(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;

    const-string v1, "keyboard"

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    check-cast v1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_1

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/TextFieldElementMappingKt;->toKeyboardType(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v3

    :goto_1
    const-string v2, "content_type"

    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v4, v2, Ljava/lang/String;

    if-eqz v4, :cond_2

    check-cast v2, Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object v2, v3

    :goto_2
    if-eqz v2, :cond_3

    invoke-static {v2}, Lcom/adapty/ui/internal/mapping/element/TextFieldElementMappingKt;->toContentType(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;

    move-result-object v2

    goto :goto_3

    :cond_3
    move-object v2, v3

    :goto_3
    const-string v4, "auto_capitalization"

    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Ljava/lang/String;

    if-eqz v5, :cond_4

    check-cast v4, Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object v4, v3

    :goto_4
    if-eqz v4, :cond_5

    invoke-static {v4}, Lcom/adapty/ui/internal/mapping/element/TextFieldElementMappingKt;->toAutoCapitalization(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    move-result-object v4

    goto :goto_5

    :cond_5
    move-object v4, v3

    :goto_5
    const-string v5, "submit_button"

    invoke-interface {p0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of v5, p0, Ljava/lang/String;

    if-eqz v5, :cond_6

    check-cast p0, Ljava/lang/String;

    goto :goto_6

    :cond_6
    move-object p0, v3

    :goto_6
    if-eqz p0, :cond_7

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/TextFieldElementMappingKt;->toSubmitButton(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;

    move-result-object v3

    :cond_7
    invoke-direct {v0, v1, v2, v4, v3}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;-><init>(Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;)V

    return-object v0
.end method

.method private static final toKeyboardType(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "default"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->DEFAULT:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    return-object p0

    :sswitch_1
    const-string v0, "decimal"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->DECIMAL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    return-object p0

    :sswitch_2
    const-string v0, "phone"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->PHONE:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    return-object p0

    :sswitch_3
    const-string v0, "email"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->EMAIL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    return-object p0

    :sswitch_4
    const-string v0, "ascii"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto :goto_0

    :cond_4
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->ASCII:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    return-object p0

    :sswitch_5
    const-string v0, "url"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    goto :goto_0

    :cond_5
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->URL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    return-object p0

    :sswitch_6
    const-string v0, "number"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    :goto_0
    const/4 p0, 0x0

    return-object p0

    :cond_6
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->NUMBER:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x3da724b7 -> :sswitch_6
        0x1c56f -> :sswitch_5
        0x58caf51 -> :sswitch_4
        0x5c24b9c -> :sswitch_3
        0x65b3d6e -> :sswitch_2
        0x5bed1351 -> :sswitch_1
        0x5c13d641 -> :sswitch_0
    .end sparse-switch
.end method

.method private static final toPlaceholder(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;"
        }
    .end annotation

    const-string v0, "string_id"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lcom/adapty/ui/internal/text/StringIdKt;->toStringId(Ljava/lang/Object;)Lcom/adapty/ui/internal/text/StringId;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toTextAttributes(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v2

    invoke-static {p0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toOnOverflowMode(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    move-result-object p0

    invoke-direct {v1, v0, v2, p0}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;-><init>(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;)V

    return-object v1

    :cond_0
    sget-object p0, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v0, 0x1

    const/4 v1, 0x0

    const-string v2, "string_id in placeholder must not be null"

    invoke-static {v1, v2, p0, v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0
.end method

.method private static final toSubmitButton(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "send"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;->SEND:Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;

    return-object p0

    :sswitch_1
    const-string v0, "next"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;->NEXT:Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;

    return-object p0

    :sswitch_2
    const-string v0, "done"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;->DONE:Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;

    return-object p0

    :sswitch_3
    const-string v0, "go"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;->GO:Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;

    return-object p0

    :sswitch_4
    const-string v0, "search"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto :goto_0

    :cond_4
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;->SEARCH:Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;

    return-object p0

    :sswitch_5
    const-string v0, "return"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    :goto_0
    const/4 p0, 0x0

    return-object p0

    :cond_5
    sget-object p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;->RETURN:Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x37b1c2d0 -> :sswitch_5
        -0x36059a58 -> :sswitch_4
        0xce8 -> :sswitch_3
        0x2f2382 -> :sswitch_2
        0x338af3 -> :sswitch_1
        0x35cf88 -> :sswitch_0
    .end sparse-switch
.end method

.method public static final toTextFieldElement(Ljava/util/Map;Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/UIElement;
    .locals 18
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

    move-object/from16 v0, p0

    const-string v1, "<this>"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "assets"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "type"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, "text_editor"

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v16

    const-string v1, "value"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_18

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toTwoWayBinding(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v4

    if-eqz v4, :cond_18

    const-string v1, "align"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v3, v2, v3}, Lcom/adapty/ui/internal/mapping/attributes/TextAttributeMappingKt;->toTextAlign$default(Ljava/lang/Object;Lcom/adapty/ui/internal/ui/attributes/TextAlign;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    move-result-object v5

    const-string v1, "max_rows"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/lang/Number;

    if-eqz v2, :cond_0

    check-cast v1, Ljava/lang/Number;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v16, :cond_1

    if-lez v1, :cond_1

    move-object v6, v2

    goto :goto_1

    :cond_1
    move-object v6, v3

    :goto_1
    const-string v1, "min_rows"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/lang/Number;

    if-eqz v2, :cond_2

    check-cast v1, Ljava/lang/Number;

    goto :goto_2

    :cond_2
    move-object v1, v3

    :goto_2
    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v16, :cond_3

    if-lez v1, :cond_3

    move-object v7, v2

    goto :goto_3

    :cond_3
    move-object v7, v3

    :goto_3
    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toTextAttributes(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v8

    const-string v1, "placeholder"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/util/Map;

    if-eqz v2, :cond_4

    check-cast v1, Ljava/util/Map;

    goto :goto_4

    :cond_4
    move-object v1, v3

    :goto_4
    if-eqz v1, :cond_5

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/TextFieldElementMappingKt;->toPlaceholder(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;

    move-result-object v1

    move-object v9, v1

    goto :goto_5

    :cond_5
    move-object v9, v3

    :goto_5
    const-string v1, "secure_entry"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/lang/Boolean;

    if-eqz v2, :cond_6

    check-cast v1, Ljava/lang/Boolean;

    goto :goto_6

    :cond_6
    move-object v1, v3

    :goto_6
    if-eqz v1, :cond_7

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_7
    move v10, v1

    goto :goto_8

    :cond_7
    const/4 v1, 0x0

    goto :goto_7

    :goto_8
    const-string v1, "keyboard_options"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/util/Map;

    if-eqz v2, :cond_8

    check-cast v1, Ljava/util/Map;

    goto :goto_9

    :cond_8
    move-object v1, v3

    :goto_9
    if-eqz v1, :cond_9

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/TextFieldElementMappingKt;->toKeyboardOptions(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;

    move-result-object v1

    move-object v11, v1

    goto :goto_a

    :cond_9
    move-object v11, v3

    :goto_a
    const-string v1, "input_constraints"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/util/Map;

    if-eqz v2, :cond_a

    check-cast v1, Ljava/util/Map;

    goto :goto_b

    :cond_a
    move-object v1, v3

    :goto_b
    if-eqz v1, :cond_b

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/TextFieldElementMappingKt;->toInputConstraints(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;

    move-result-object v1

    move-object v12, v1

    goto :goto_c

    :cond_b
    move-object v12, v3

    :goto_c
    const-string v1, "validation"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_c

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/CommonAttributeMappingKt;->toOneWayBinding(Ljava/lang/Object;)Lcom/adapty/ui/internal/utils/OneWayBinding;

    move-result-object v1

    move-object v13, v1

    goto :goto_d

    :cond_c
    move-object v13, v3

    :goto_d
    const-string v1, "invalid_attributes"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/util/Map;

    if-eqz v2, :cond_d

    check-cast v1, Ljava/util/Map;

    goto :goto_e

    :cond_d
    move-object v1, v3

    :goto_e
    if-eqz v1, :cond_e

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->toTextAttributes(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    move-result-object v1

    move-object v14, v1

    goto :goto_f

    :cond_e
    move-object v14, v3

    :goto_f
    const-string v1, "submit_action"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v15, v2, Ljava/lang/Iterable;

    if-eqz v15, :cond_f

    check-cast v2, Ljava/lang/Iterable;

    goto :goto_10

    :cond_f
    move-object v2, v3

    :goto_10
    if-eqz v2, :cond_14

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_11
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_13

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    instance-of v3, v15, Ljava/util/Map;

    if-eqz v3, :cond_10

    check-cast v15, Ljava/util/Map;

    goto :goto_12

    :cond_10
    const/4 v15, 0x0

    :goto_12
    if-eqz v15, :cond_11

    invoke-static {v15}, Lcom/adapty/ui/internal/mapping/attributes/InteractiveAttributeMappingKt;->toAction(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/Action;

    move-result-object v3

    goto :goto_13

    :cond_11
    const/4 v3, 0x0

    :goto_13
    if-eqz v3, :cond_12

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_12
    const/4 v3, 0x0

    goto :goto_11

    :cond_13
    :goto_14
    move-object v15, v1

    goto :goto_17

    :cond_14
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/util/Map;

    if-eqz v2, :cond_15

    check-cast v1, Ljava/util/Map;

    goto :goto_15

    :cond_15
    const/4 v1, 0x0

    :goto_15
    if-eqz v1, :cond_16

    invoke-static {v1}, Lcom/adapty/ui/internal/mapping/attributes/InteractiveAttributeMappingKt;->toAction(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/Action;

    move-result-object v1

    if-eqz v1, :cond_16

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    goto :goto_16

    :cond_16
    const/4 v3, 0x0

    :goto_16
    if-nez v3, :cond_17

    sget-object v1, Ls00;->a:Ls00;

    goto :goto_14

    :cond_17
    move-object v15, v3

    :goto_17
    invoke-static {v0}, Lcom/adapty/ui/internal/mapping/element/BaseUIElementMappingKt;->extractBaseProps(Ljava/util/Map;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object v17

    new-instance v3, Lcom/adapty/ui/internal/ui/element/TextFieldElement;

    invoke-direct/range {v3 .. v17}, Lcom/adapty/ui/internal/ui/element/TextFieldElement;-><init>(Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;ZLcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;Lcom/adapty/ui/internal/utils/OneWayBinding;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/List;ZLcom/adapty/ui/internal/ui/element/BaseProps;)V

    return-object v3

    :cond_18
    const-string v0, "value in TextField must not be null"

    sget-object v1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v3, 0x0

    invoke-static {v3, v0, v1, v2, v3}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    throw v0
.end method
