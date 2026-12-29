.class public final Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LH60;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ!\u0010\u000c\u001a\n \u000b*\u0004\u0018\u00010\u00080\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\nJ\u0019\u0010\r\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\r\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;",
        "LH60;",
        "Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;",
        "uiHelper",
        "<init>",
        "(Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;)V",
        "Ljava/lang/reflect/Field;",
        "f",
        "",
        "translateNameInternal",
        "(Ljava/lang/reflect/Field;)Ljava/lang/String;",
        "kotlin.jvm.PlatformType",
        "translateDefault",
        "translateName",
        "Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;",
        "crossplatform_release"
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
.field private final uiHelper:Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->uiHelper:Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;

    return-void
.end method

.method private final translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;
    .locals 1

    sget-object v0, LG60;->b:LD60;

    invoke-virtual {v0, p1}, LD60;->translateName(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final translateNameInternal(Ljava/lang/reflect/Field;)Ljava/lang/String;
    .locals 9

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-class v1, Lcom/adapty/models/AdaptyFlow;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "response_created_at"

    const-string v3, "snapshotAt"

    const-string v4, "name"

    const-string v5, "id"

    const-string v6, "when (f.name) {\n        \u2026eDefault(f)\n            }"

    if-eqz v1, :cond_7

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v1, "paywalls"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    const-string v2, "variations"

    goto :goto_2

    :sswitch_1
    const-string v1, "viewConfigurationId"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    const-string v2, "flow_version_id"

    goto :goto_2

    :sswitch_2
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    const-string v2, "flow_name"

    goto :goto_2

    :sswitch_3
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    const-string v2, "flow_id"

    goto :goto_2

    :sswitch_4
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    :cond_5
    :goto_1
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object v2

    :cond_6
    :goto_2
    invoke-static {v2, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v2

    :cond_7
    const-class v1, Lcom/adapty/models/AdaptyFlowPaywall;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const-string v7, "web_purchase_url"

    const-string v8, "webPurchaseUrl"

    if-eqz v1, :cond_f

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, -0x6d0c2346

    if-eq v1, v2, :cond_c

    const/16 v2, 0xd1b

    if-eq v1, v2, :cond_a

    const v2, 0x337a8b

    if-eq v1, v2, :cond_8

    goto :goto_3

    :cond_8
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    goto :goto_3

    :cond_9
    const-string v7, "paywall_name"

    goto :goto_4

    :cond_a
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    goto :goto_3

    :cond_b
    const-string v7, "paywall_id"

    goto :goto_4

    :cond_c
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    :cond_d
    :goto_3
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object v7

    :cond_e
    :goto_4
    invoke-static {v7, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v7

    :cond_f
    const-class v1, Lcom/adapty/models/AdaptyPlacement;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_12

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_10

    const-string p1, "developer_id"

    goto :goto_5

    :cond_10
    const-string v1, "audienceVersionId"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    const-string p1, "placement_audience_version_id"

    goto :goto_5

    :cond_11
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object p1

    :goto_5
    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_12
    const-class v1, Lcom/adapty/models/AdaptyOnboarding;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_19

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_17

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_1

    goto :goto_6

    :sswitch_5
    const-string v1, "viewConfig"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    goto :goto_6

    :cond_13
    const-string v2, "onboarding_builder"

    goto :goto_7

    :sswitch_6
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_14

    goto :goto_6

    :cond_14
    const-string v2, "onboarding_name"

    goto :goto_7

    :sswitch_7
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    goto :goto_6

    :cond_15
    const-string v2, "onboarding_id"

    goto :goto_7

    :sswitch_8
    const-string v1, "requestedLocale"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16

    goto :goto_6

    :cond_16
    const-string v2, "request_locale"

    goto :goto_7

    :sswitch_9
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_18

    :cond_17
    :goto_6
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object v2

    :cond_18
    :goto_7
    invoke-static {v2, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v2

    :cond_19
    const-class v1, Lcom/adapty/internal/data/models/OnboardingBuilder;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "url"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1a

    const-string p1, "config_url"

    goto :goto_8

    :cond_1a
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object p1

    :goto_8
    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_1b
    const-class v1, Lcom/adapty/models/AdaptyRemoteConfig;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1e

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "jsonString"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1c

    const-string p1, "data"

    goto :goto_9

    :cond_1c
    const-string v1, "locale"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1d

    const-string p1, "lang"

    goto :goto_9

    :cond_1d
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object p1

    :goto_9
    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_1e
    const-class v1, Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_23

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_21

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_2

    goto :goto_a

    :sswitch_a
    const-string v1, "subscriptionDetails"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1f

    goto :goto_a

    :cond_1f
    const-string v7, "subscription"

    goto :goto_b

    :sswitch_b
    const-string v1, "variationId"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_20

    goto :goto_a

    :cond_20
    const-string v7, "paywall_variation_id"

    goto :goto_b

    :sswitch_c
    const-string v1, "paywallABTestName"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_21

    const-string v7, "paywall_ab_test_name"

    goto :goto_b

    :sswitch_d
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_22

    :cond_21
    :goto_a
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object v7

    :cond_22
    :goto_b
    invoke-static {v7, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v7

    :cond_23
    const-class v1, Lcom/adapty/models/AdaptyPaywallProduct$Price;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_25

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "localizedPrice"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_24

    const-string p1, "localized_string"

    goto :goto_c

    :cond_24
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object p1

    :goto_c
    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_25
    const-class v1, Lcom/adapty/models/AdaptyProductSubscriptionDetails;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_28

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "subscriptionPeriod"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_26

    const-string p1, "period"

    goto :goto_d

    :cond_26
    const-string v1, "localizedSubscriptionPeriod"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_27

    const-string p1, "localized_period"

    goto :goto_d

    :cond_27
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object p1

    :goto_d
    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_28
    const-class v1, Lcom/adapty/models/AdaptyProfile;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2a

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "accessLevels"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_29

    const-string p1, "paid_access_levels"

    goto :goto_e

    :cond_29
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object p1

    :goto_e
    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_2a
    const-class v1, Lcom/adapty/models/AdaptyInstallationDetails;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2d

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2b

    const-string p1, "install_id"

    goto :goto_f

    :cond_2b
    const-string v1, "installedAt"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2c

    const-string p1, "install_time"

    goto :goto_f

    :cond_2c
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object p1

    :goto_f
    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_2d
    const-class v1, Lcom/adapty/internal/domain/models/BackendProduct;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_30

    invoke-virtual {p1}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2e

    const-string p1, "adapty_product_id"

    goto :goto_10

    :cond_2e
    const-string v1, "declaredProductType"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2f

    const-string p1, "product_type"

    goto :goto_10

    :cond_2f
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object p1

    :goto_10
    invoke-static {p1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_30
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateDefault(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "translateDefault(f)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x426382e9 -> :sswitch_4
        0xd1b -> :sswitch_3
        0x337a8b -> :sswitch_2
        0x52ee574c -> :sswitch_1
        0x52f52041 -> :sswitch_0
    .end sparse-switch

    :sswitch_data_1
    .sparse-switch
        -0x426382e9 -> :sswitch_9
        -0x3bc83898 -> :sswitch_8
        0xd1b -> :sswitch_7
        0x337a8b -> :sswitch_6
        0x756c5a47 -> :sswitch_5
    .end sparse-switch

    :sswitch_data_2
    .sparse-switch
        -0x6d0c2346 -> :sswitch_d
        -0x57c1e290 -> :sswitch_c
        -0x55c28d72 -> :sswitch_b
        0x4c172665 -> :sswitch_a
    .end sparse-switch
.end method


# virtual methods
.method public translateName(Ljava/lang/reflect/Field;)Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->uiHelper:Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;->translateNameOrSkip(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;->translateNameInternal(Ljava/lang/reflect/Field;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
