.class public final Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ-\u0010\u0013\u001a\u00020\u0012*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u0010H\u0084\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0015\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;",
        "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;",
        "Lcom/adapty/internal/utils/SingleVariationExtractHelper;",
        "singleVariationExtractHelper",
        "<init>",
        "(Lcom/adapty/internal/utils/SingleVariationExtractHelper;)V",
        "LgC0;",
        "jsonObject",
        "LPB0;",
        "extractInternal",
        "(LgC0;)LPB0;",
        "jsonElement",
        "extract",
        "(LPB0;)LPB0;",
        "",
        "key",
        "Lkotlin/Function0;",
        "errorMessage",
        "LTi2;",
        "requires",
        "(LgC0;Ljava/lang/String;Lte0;)V",
        "Lcom/adapty/internal/utils/SingleVariationExtractHelper;",
        "Companion",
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


# static fields
.field private static final Companion:Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor$Companion;

.field public static final attributesKey:Ljava/lang/String; = "attributes"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final dataKey:Ljava/lang/String; = "data"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final flowPaywallsKey:Ljava/lang/String; = "variations"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final metaKey:Ljava/lang/String; = "meta"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final onboardingBuilderKey:Ljava/lang/String; = "onboarding_builder"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final placementKey:Ljava/lang/String; = "placement"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final responseCreatedAtKey:Ljava/lang/String; = "response_created_at"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;->Companion:Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/internal/utils/SingleVariationExtractHelper;)V
    .locals 1

    const-string v0, "singleVariationExtractHelper"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;->singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;

    return-void
.end method

.method private final extractInternal(LgC0;)LPB0;
    .locals 16

    move-object/from16 v1, p1

    :try_start_0
    const-string v0, "placement"

    invoke-virtual {v1, v0}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    instance-of v2, v0, LiI1;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    move-object v0, v3

    :cond_0
    check-cast v0, LgC0;

    if-eqz v0, :cond_22

    iget-object v0, v0, LgC0;->a:LRO0;

    const-string v2, "developer_id"

    invoke-virtual {v0, v2}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_21

    const-string v2, "placement_audience_version_id"

    invoke-virtual {v0, v2}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_20

    const-string v2, "audience_name"

    invoke-virtual {v0, v2}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1f

    const-string v2, "revision"

    invoke-virtual {v0, v2}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1e

    const-string v2, "ab_test_name"

    invoke-virtual {v0, v2}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1d

    iget-object v2, v1, LgC0;->a:LRO0;

    const-string v4, "variation_id"

    invoke-virtual {v2, v4}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1c

    const-string v4, "flow_id"

    invoke-virtual {v2, v4}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    const/4 v5, 0x0

    const-string v6, "products"

    const-string v7, "paywall_product_index"

    if-eqz v4, :cond_a

    const-string v0, "flow_name"

    invoke-virtual {v2, v0}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    const-string v0, "variations"

    invoke-virtual {v1, v0}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v0

    instance-of v2, v0, LzB0;

    if-eqz v2, :cond_1

    check-cast v0, LzB0;

    goto :goto_1

    :cond_1
    move-object v0, v3

    :goto_1
    if-eqz v0, :cond_16

    iget-object v0, v0, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_16

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LPB0;

    instance-of v4, v2, LgC0;

    if-eqz v4, :cond_3

    check-cast v2, LgC0;

    goto :goto_2

    :cond_3
    move-object v2, v3

    :goto_2
    if-eqz v2, :cond_4

    invoke-virtual {v2, v6}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v2

    goto :goto_3

    :cond_4
    move-object v2, v3

    :goto_3
    instance-of v4, v2, LzB0;

    if-eqz v4, :cond_5

    check-cast v2, LzB0;

    goto :goto_4

    :cond_5
    move-object v2, v3

    :goto_4
    if-eqz v2, :cond_2

    iget-object v2, v2, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move v4, v5

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    add-int/lit8 v9, v4, 0x1

    if-ltz v4, :cond_8

    check-cast v8, LPB0;

    instance-of v10, v8, LgC0;

    if-eqz v10, :cond_6

    check-cast v8, LgC0;

    goto :goto_6

    :cond_6
    move-object v8, v3

    :goto_6
    if-eqz v8, :cond_7

    iget-object v10, v8, LgC0;->a:LRO0;

    invoke-virtual {v10, v7}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_7

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v8, v4, v7}, LgC0;->q(Ljava/lang/Number;Ljava/lang/String;)V

    :cond_7
    move v4, v9

    goto :goto_5

    :cond_8
    invoke-static {}, LUv2;->p0()V

    throw v3

    :cond_9
    sget-object v13, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v10, Lcom/adapty/errors/AdaptyError;

    const/4 v11, 0x0

    const-string v12, "name in Flow should not be null"

    const/4 v14, 0x1

    const/4 v15, 0x0

    invoke-direct/range {v10 .. v15}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v10

    :cond_a
    const-string v4, "onboarding_id"

    invoke-virtual {v2, v4}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_11

    const-string v4, "onboarding_name"

    invoke-virtual {v2, v4}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    const-string v2, "is_tracking_purchases"

    invoke-virtual {v0, v2}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    :try_start_1
    const-string v0, "onboarding_builder"

    invoke-virtual {v1, v0}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_7

    :catchall_1
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_7
    instance-of v2, v0, LiI1;

    if-eqz v2, :cond_b

    move-object v0, v3

    :cond_b
    check-cast v0, LgC0;

    if-eqz v0, :cond_e

    iget-object v0, v0, LgC0;->a:LRO0;

    const-string v2, "config_url"

    invoke-virtual {v0, v2}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    const-string v2, "lang"

    invoke-virtual {v0, v2}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    goto/16 :goto_b

    :cond_c
    sget-object v7, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v4, Lcom/adapty/errors/AdaptyError;

    const/4 v5, 0x0

    const-string v6, "lang in OnboardingBuilder should not be null"

    const/4 v8, 0x1

    const/4 v9, 0x0

    invoke-direct/range {v4 .. v9}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v4

    :cond_d
    sget-object v8, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v5, Lcom/adapty/errors/AdaptyError;

    const/4 v6, 0x0

    const-string v7, "configUrl in OnboardingBuilder should not be null"

    const/4 v9, 0x1

    const/4 v10, 0x0

    invoke-direct/range {v5 .. v10}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v5

    :cond_e
    new-instance v6, Lcom/adapty/errors/AdaptyError;

    sget-object v9, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v7, 0x0

    const-string v8, "placement in Paywall should not be null"

    invoke-direct/range {v6 .. v11}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v6

    :cond_f
    sget-object v3, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v0, Lcom/adapty/errors/AdaptyError;

    const/4 v1, 0x0

    const-string v2, "isTrackingPurchases in Placement should not be null"

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v0

    :cond_10
    sget-object v4, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v1, Lcom/adapty/errors/AdaptyError;

    const/4 v2, 0x0

    const-string v3, "name in Onboarding should not be null"

    const/4 v5, 0x1

    const/4 v6, 0x0

    invoke-direct/range {v1 .. v6}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v1

    :cond_11
    const-string v0, "paywall_id"

    invoke-virtual {v2, v0}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    const-string v0, "paywall_name"

    invoke-virtual {v2, v0}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1a

    :try_start_2
    invoke-virtual {v1, v6}, LgC0;->u(Ljava/lang/String;)LzB0;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_8

    :catchall_2
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_8
    instance-of v2, v0, LiI1;

    if-eqz v2, :cond_12

    move-object v0, v3

    :cond_12
    check-cast v0, LzB0;

    if-eqz v0, :cond_19

    iget-object v0, v0, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_16

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    add-int/lit8 v4, v5, 0x1

    if-ltz v5, :cond_15

    check-cast v2, LPB0;

    instance-of v6, v2, LgC0;

    if-eqz v6, :cond_13

    check-cast v2, LgC0;

    goto :goto_a

    :cond_13
    move-object v2, v3

    :goto_a
    if-eqz v2, :cond_14

    iget-object v6, v2, LgC0;->a:LRO0;

    invoke-virtual {v6, v7}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_14

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v2, v5, v7}, LgC0;->q(Ljava/lang/Number;Ljava/lang/String;)V

    :cond_14
    move v5, v4

    goto :goto_9

    :cond_15
    invoke-static {}, LUv2;->p0()V

    throw v3

    :cond_16
    :goto_b
    :try_start_3
    const-string v0, "weight"

    invoke-virtual {v1, v0}, LgC0;->w(Ljava/lang/String;)LlC0;

    move-result-object v0

    invoke-virtual {v0}, LlC0;->d()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_c

    :catchall_3
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_c
    instance-of v2, v0, LiI1;

    if-eqz v2, :cond_17

    goto :goto_d

    :cond_17
    move-object v3, v0

    :goto_d
    check-cast v3, Ljava/lang/Integer;

    if-eqz v3, :cond_18

    new-instance v0, LBx0;

    const/16 v2, 0x64

    const/4 v4, 0x1

    invoke-direct {v0, v4, v2, v4}, Lzx0;-><init>(III)V

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v0, v2}, LBx0;->h(I)Z

    move-result v0

    if-eqz v0, :cond_18

    return-object v1

    :cond_18
    new-instance v4, Lcom/adapty/errors/AdaptyError;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "weight in Variation should be between 1 and 100. Currently, it is "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    sget-object v7, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v8, 0x1

    const/4 v9, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v4 .. v9}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v4

    :cond_19
    new-instance v5, Lcom/adapty/errors/AdaptyError;

    sget-object v8, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v9, 0x1

    const/4 v10, 0x0

    const/4 v6, 0x0

    const-string v7, "products in Paywall should not be null"

    invoke-direct/range {v5 .. v10}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v5

    :cond_1a
    sget-object v9, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v6, Lcom/adapty/errors/AdaptyError;

    const/4 v7, 0x0

    const-string v8, "name in Paywall should not be null"

    const/4 v10, 0x1

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v6

    :cond_1b
    sget-object v3, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v0, Lcom/adapty/errors/AdaptyError;

    const/4 v1, 0x0

    const-string v2, "paywallId in Paywall should not be null"

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v0

    :cond_1c
    sget-object v4, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v1, Lcom/adapty/errors/AdaptyError;

    const/4 v2, 0x0

    const-string v3, "variationId in Paywall should not be null"

    const/4 v5, 0x1

    const/4 v6, 0x0

    invoke-direct/range {v1 .. v6}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v1

    :cond_1d
    sget-object v5, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v2, Lcom/adapty/errors/AdaptyError;

    const/4 v3, 0x0

    const-string v4, "abTestName in Placement should not be null"

    const/4 v6, 0x1

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v2

    :cond_1e
    sget-object v6, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v3, Lcom/adapty/errors/AdaptyError;

    const/4 v4, 0x0

    const-string v5, "revision in Placement should not be null"

    const/4 v7, 0x1

    const/4 v8, 0x0

    invoke-direct/range {v3 .. v8}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v3

    :cond_1f
    sget-object v7, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v4, Lcom/adapty/errors/AdaptyError;

    const/4 v5, 0x0

    const-string v6, "audienceName in Placement should not be null"

    const/4 v8, 0x1

    const/4 v9, 0x0

    invoke-direct/range {v4 .. v9}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v4

    :cond_20
    sget-object v8, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v5, Lcom/adapty/errors/AdaptyError;

    const/4 v6, 0x0

    const-string v7, "audienceVersionId in Placement should not be null"

    const/4 v9, 0x1

    const/4 v10, 0x0

    invoke-direct/range {v5 .. v10}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v5

    :cond_21
    sget-object v9, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    new-instance v6, Lcom/adapty/errors/AdaptyError;

    const/4 v7, 0x0

    const-string v8, "id in Placement should not be null"

    const/4 v10, 0x1

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v6

    :cond_22
    new-instance v0, Lcom/adapty/errors/AdaptyError;

    sget-object v3, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v1, 0x0

    const-string v2, "placement in Paywall should not be null"

    invoke-direct/range {v0 .. v5}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v0
.end method


# virtual methods
.method public extract(LPB0;)LPB0;
    .locals 6

    const-string v0, "jsonElement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LPB0;->j()LgC0;

    move-result-object v0

    iget-object v1, v0, LgC0;->a:LRO0;

    const-string v2, "data"

    invoke-virtual {v1, v2}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    const-string v3, "meta"

    invoke-virtual {v1, v3}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_7

    :cond_0
    instance-of v1, p1, LgC0;

    const/4 v4, 0x0

    if-eqz v1, :cond_1

    check-cast p1, LgC0;

    goto :goto_0

    :cond_1
    move-object p1, v4

    :goto_0
    if-eqz p1, :cond_2

    invoke-virtual {p1, v3}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p1

    goto :goto_1

    :cond_2
    move-object p1, v4

    :goto_1
    instance-of v1, p1, LgC0;

    if-eqz v1, :cond_3

    check-cast p1, LgC0;

    goto :goto_2

    :cond_3
    move-object p1, v4

    :goto_2
    if-eqz p1, :cond_4

    const-string v1, "response_created_at"

    invoke-virtual {p1, v1}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object v1

    goto :goto_3

    :cond_4
    move-object v1, v4

    :goto_3
    instance-of v3, v1, LlC0;

    if-eqz v3, :cond_5

    check-cast v1, LlC0;

    goto :goto_4

    :cond_5
    move-object v1, v4

    :goto_4
    if-nez v1, :cond_6

    new-instance v1, LlC0;

    const/4 v3, 0x0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-direct {v1, v3}, LlC0;-><init>(Ljava/lang/Number;)V

    :cond_6
    if-eqz p1, :cond_7

    const-string v3, "placement"

    invoke-virtual {p1, v3}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p1

    goto :goto_5

    :cond_7
    move-object p1, v4

    :goto_5
    instance-of v3, p1, LgC0;

    if-eqz v3, :cond_8

    move-object v4, p1

    check-cast v4, LgC0;

    :cond_8
    if-eqz v4, :cond_a

    invoke-virtual {v0, v2}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object p1

    const-string v0, "attributes"

    invoke-virtual {p1, v0}, LgC0;->v(Ljava/lang/String;)LgC0;

    move-result-object v0

    if-nez v0, :cond_9

    goto :goto_6

    :cond_9
    move-object p1, v0

    :goto_6
    iget-object v0, p0, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;->singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;

    invoke-virtual {v0, p1, v1}, Lcom/adapty/internal/utils/SingleVariationExtractHelper;->addSnapshotAtIfMissing(LgC0;LlC0;)V

    iget-object v0, p0, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;->singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;

    invoke-virtual {v0, p1, v4}, Lcom/adapty/internal/utils/SingleVariationExtractHelper;->addPlacementIfMissing(LgC0;LgC0;)V

    invoke-direct {p0, p1}, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;->extractInternal(LgC0;)LPB0;

    move-result-object p1

    return-object p1

    :cond_a
    new-instance v0, Lcom/adapty/errors/AdaptyError;

    sget-object v3, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v1, 0x0

    const-string v2, "placement in meta should not be null"

    invoke-direct/range {v0 .. v5}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v0

    :cond_b
    :goto_7
    iget-object p1, p0, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;->singleVariationExtractHelper:Lcom/adapty/internal/utils/SingleVariationExtractHelper;

    invoke-virtual {p1, v0}, Lcom/adapty/internal/utils/SingleVariationExtractHelper;->extractPlacementForCompatIfMissing(LgC0;)V

    invoke-direct {p0, v0}, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;->extractInternal(LgC0;)LPB0;

    move-result-object p1

    return-object p1
.end method

.method public final requires(LgC0;Ljava/lang/String;Lte0;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LgC0;",
            "Ljava/lang/String;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "key"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorMessage"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LgC0;->a:LRO0;

    invoke-virtual {p1, p2}, LRO0;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance v0, Lcom/adapty/errors/AdaptyError;

    invoke-interface {p3}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    move-object v2, p1

    check-cast v2, Ljava/lang/String;

    sget-object v3, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v1, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v0
.end method
