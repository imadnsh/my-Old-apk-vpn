.class final Lcom/adapty/internal/di/Dependencies$init$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/di/Dependencies;->init$adapty_release(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0010\u0004\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LTi0;",
        "kotlin.jvm.PlatformType",
        "invoke",
        "()LTi0;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $config:Lcom/adapty/models/AdaptyConfig;


# direct methods
.method public constructor <init>(Lcom/adapty/models/AdaptyConfig;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/di/Dependencies$init$2;->$config:Lcom/adapty/models/AdaptyConfig;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static synthetic a(LPB0;)LPB0;
    .locals 1

    const-string v0, "data"

    invoke-static {v0, p0}, Lcom/adapty/internal/di/Dependencies$init$2;->invoke$lambda$0(Ljava/lang/String;LPB0;)LPB0;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(LPB0;)LPB0;
    .locals 1

    const-string v0, "data"

    invoke-static {v0, p0}, Lcom/adapty/internal/di/Dependencies$init$2;->invoke$lambda$1(Ljava/lang/String;LPB0;)LPB0;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(LPB0;)LPB0;
    .locals 4

    const-string v0, "errors"

    const-string v1, "profile"

    const-string v2, "data"

    const-string v3, "attributes"

    invoke-static {v2, v3, v0, v1, p0}, Lcom/adapty/internal/di/Dependencies$init$2;->invoke$lambda$4(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LPB0;)LPB0;

    move-result-object p0

    return-object p0
.end method

.method private static final invoke$lambda$0(Ljava/lang/String;LPB0;)LPB0;
    .locals 2

    const-string v0, "$dataKey"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jsonElement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LgC0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, LgC0;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1, p0}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p0

    goto :goto_1

    :cond_1
    move-object p0, v1

    :goto_1
    instance-of p1, p0, LzB0;

    if-eqz p1, :cond_2

    check-cast p0, LzB0;

    return-object p0

    :cond_2
    return-object v1
.end method

.method private static final invoke$lambda$1(Ljava/lang/String;LPB0;)LPB0;
    .locals 2

    const-string v0, "$dataKey"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jsonElement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LgC0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, LgC0;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1, p0}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p0

    goto :goto_1

    :cond_1
    move-object p0, v1

    :goto_1
    instance-of p1, p0, LgC0;

    if-eqz p1, :cond_2

    check-cast p0, LgC0;

    return-object p0

    :cond_2
    return-object v1
.end method

.method private static final invoke$lambda$4(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LPB0;)LPB0;
    .locals 2

    const-string v0, "$dataKey"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$attributesKey"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$errorsKey"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$profileKey"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jsonElement"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p4, LgC0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p4, LgC0;

    goto :goto_0

    :cond_0
    move-object p4, v1

    :goto_0
    if-eqz p4, :cond_1

    invoke-virtual {p4, p0}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p0

    goto :goto_1

    :cond_1
    move-object p0, v1

    :goto_1
    instance-of p4, p0, LgC0;

    if-eqz p4, :cond_2

    check-cast p0, LgC0;

    goto :goto_2

    :cond_2
    move-object p0, v1

    :goto_2
    if-eqz p0, :cond_3

    invoke-virtual {p0, p1}, LgC0;->t(Ljava/lang/String;)LPB0;

    move-result-object p0

    goto :goto_3

    :cond_3
    move-object p0, v1

    :goto_3
    instance-of p1, p0, LgC0;

    if-eqz p1, :cond_4

    check-cast p0, LgC0;

    goto :goto_4

    :cond_4
    move-object p0, v1

    :goto_4
    if-eqz p0, :cond_7

    invoke-virtual {p0, p2}, LgC0;->x(Ljava/lang/String;)LPB0;

    move-result-object p1

    instance-of p4, p1, LzB0;

    if-eqz p4, :cond_5

    move-object v1, p1

    check-cast v1, LzB0;

    :cond_5
    if-nez v1, :cond_6

    new-instance v1, LzB0;

    invoke-direct {v1}, LzB0;-><init>()V

    :cond_6
    new-instance p1, LgC0;

    invoke-direct {p1}, LgC0;-><init>()V

    invoke-virtual {p1, p3, p0}, LgC0;->o(Ljava/lang/String;LPB0;)V

    invoke-virtual {p1, p2, v1}, LgC0;->o(Ljava/lang/String;LPB0;)V

    return-object p1

    :cond_7
    return-object v1
.end method


# virtual methods
.method public final invoke()LTi0;
    .locals 11

    .line 2
    new-instance v0, Lcom/adapty/internal/di/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/di/a;-><init>(I)V

    .line 3
    new-instance v1, Lcom/adapty/internal/di/a;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Lcom/adapty/internal/di/a;-><init>(I)V

    .line 4
    new-instance v2, Lcom/adapty/internal/di/a;

    const/4 v3, 0x2

    invoke-direct {v2, v3}, Lcom/adapty/internal/di/a;-><init>(I)V

    .line 5
    new-instance v3, Lcom/adapty/internal/utils/SingleVariationExtractHelper;

    invoke-direct {v3}, Lcom/adapty/internal/utils/SingleVariationExtractHelper;-><init>()V

    .line 6
    new-instance v4, Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor;

    invoke-direct {v4, v3}, Lcom/adapty/internal/data/serialization/extractors/VariationsExtractor;-><init>(Lcom/adapty/internal/utils/SingleVariationExtractHelper;)V

    .line 7
    new-instance v5, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;

    invoke-direct {v5, v3}, Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;-><init>(Lcom/adapty/internal/utils/SingleVariationExtractHelper;)V

    .line 8
    new-instance v6, LUi0;

    invoke-direct {v6}, LUi0;-><init>()V

    .line 9
    new-instance v7, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    const-class v8, Lcom/adapty/internal/data/models/Variations;

    .line 10
    invoke-static {v8}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v8

    const-string v9, "get(Variations::class.java)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {v7, v8, v4}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V

    .line 12
    iget-object v4, v6, LUi0;->e:Ljava/util/ArrayList;

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    new-instance v7, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    const-class v8, Lcom/adapty/internal/data/models/NetConfig;

    .line 14
    invoke-static {v8}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v8

    const-string v9, "get(NetConfig::class.java)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    new-instance v9, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;

    iget-object v10, p0, Lcom/adapty/internal/di/Dependencies$init$2;->$config:Lcom/adapty/models/AdaptyConfig;

    invoke-virtual {v10}, Lcom/adapty/models/AdaptyConfig;->getServerCluster$adapty_release()Lcom/adapty/models/AdaptyConfig$ServerCluster;

    move-result-object v10

    invoke-direct {v9, v10}, Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;-><init>(Lcom/adapty/models/AdaptyConfig$ServerCluster;)V

    .line 16
    invoke-direct {v7, v8, v9}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V

    .line 17
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    new-instance v7, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    const-class v8, Lcom/adapty/internal/data/models/ProfileDto;

    .line 19
    invoke-static {v8}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v8

    const-string v9, "get(ProfileDto::class.java)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    new-instance v9, Lcom/adapty/internal/data/serialization/extractors/ProfileExtractor;

    invoke-direct {v9}, Lcom/adapty/internal/data/serialization/extractors/ProfileExtractor;-><init>()V

    .line 21
    invoke-direct {v7, v8, v9}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V

    .line 22
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    new-instance v7, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    const-class v8, Lcom/adapty/internal/data/models/CrossPlacementInfo;

    .line 24
    invoke-static {v8}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v8

    const-string v9, "get(CrossPlacementInfo::class.java)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    invoke-direct {v7, v8, v1}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V

    .line 26
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    new-instance v7, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    const-class v8, Lcom/adapty/internal/data/models/InstallRegistrationResponseData;

    .line 28
    invoke-static {v8}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v8

    const-string v9, "get(InstallRegistrationResponseData::class.java)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    invoke-direct {v7, v8, v1}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V

    .line 30
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    new-instance v1, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    const-class v7, Lcom/adapty/internal/data/models/Variation;

    .line 32
    invoke-static {v7}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v7

    const-string v8, "get(Variation::class.java)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    new-instance v8, Lcom/adapty/internal/di/Dependencies$init$2$1;

    invoke-direct {v8, v5}, Lcom/adapty/internal/di/Dependencies$init$2$1;-><init>(Lcom/adapty/internal/data/serialization/extractors/SingleVariationExtractor;)V

    .line 34
    invoke-direct {v1, v7, v8}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;LHe0;)V

    .line 35
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    new-instance v1, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    .line 37
    new-instance v5, Lcom/adapty/internal/di/Dependencies$init$2$2;

    invoke-direct {v5}, Lcom/adapty/internal/di/Dependencies$init$2$2;-><init>()V

    .line 38
    invoke-direct {v1, v5, v0}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V

    .line 39
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    new-instance v1, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    .line 41
    new-instance v5, Lcom/adapty/internal/di/Dependencies$init$2$3;

    invoke-direct {v5}, Lcom/adapty/internal/di/Dependencies$init$2$3;-><init>()V

    .line 42
    invoke-direct {v1, v5, v0}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V

    .line 43
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    new-instance v0, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    const-class v1, Lcom/adapty/internal/data/models/FallbackVariations;

    .line 45
    invoke-static {v1}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v1

    const-string v5, "get(FallbackVariations::class.java)"

    invoke-static {v1, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    new-instance v5, Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor;

    invoke-direct {v5, v3}, Lcom/adapty/internal/data/serialization/extractors/FallbackVariationsExtractor;-><init>(Lcom/adapty/internal/utils/SingleVariationExtractHelper;)V

    .line 47
    invoke-direct {v0, v1, v5}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V

    .line 48
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    new-instance v0, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    const-class v1, Lcom/adapty/internal/data/models/ProductPALMappings;

    .line 50
    invoke-static {v1}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v1

    const-string v3, "get(ProductPALMappings::class.java)"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    new-instance v3, Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor;

    invoke-direct {v3}, Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor;-><init>()V

    .line 52
    invoke-direct {v0, v1, v3}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V

    .line 53
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    new-instance v0, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;

    const-class v1, Lcom/adapty/internal/data/models/ValidationResult;

    .line 55
    invoke-static {v1}, LRg2;->get(Ljava/lang/Class;)LRg2;

    move-result-object v1

    const-string v3, "get(ValidationResult::class.java)"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    invoke-direct {v0, v1, v2}, Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;-><init>(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V

    .line 57
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    new-instance v0, Lcom/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory;

    invoke-direct {v0}, Lcom/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory;-><init>()V

    .line 59
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    new-instance v0, Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory;

    invoke-direct {v0}, Lcom/adapty/internal/data/serialization/CreateOrUpdateProfileRequestTypeAdapterFactory;-><init>()V

    .line 61
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    new-instance v0, Lcom/adapty/internal/di/Dependencies$init$2$4;

    invoke-direct {v0}, Lcom/adapty/internal/di/Dependencies$init$2$4;-><init>()V

    invoke-virtual {v0}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v0

    .line 63
    new-instance v1, Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer;

    invoke-direct {v1}, Lcom/adapty/internal/data/serialization/BackendInternalErrorDeserializer;-><init>()V

    .line 64
    invoke-virtual {v6, v0, v1}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 65
    new-instance v0, Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer;

    invoke-direct {v0}, Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer;-><init>()V

    .line 66
    const-class v1, Lcom/adapty/internal/data/models/RemoteConfigDto;

    invoke-virtual {v6, v1, v0}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 67
    new-instance v0, Lcom/adapty/internal/data/serialization/SendEventRequestSerializer;

    invoke-direct {v0}, Lcom/adapty/internal/data/serialization/SendEventRequestSerializer;-><init>()V

    .line 68
    const-class v1, Lcom/adapty/internal/data/models/requests/SendEventRequest;

    invoke-virtual {v6, v1, v0}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 69
    new-instance v0, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;

    invoke-direct {v0}, Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;-><init>()V

    .line 70
    const-class v1, Lcom/adapty/internal/data/models/AnalyticsEvent;

    invoke-virtual {v6, v1, v0}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 71
    new-instance v0, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;

    invoke-direct {v0}, Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;-><init>()V

    .line 72
    const-class v1, Lcom/adapty/internal/data/models/AnalyticsData;

    invoke-virtual {v6, v1, v0}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 73
    new-instance v0, Lcom/adapty/internal/data/serialization/BigDecimalDeserializer;

    invoke-direct {v0}, Lcom/adapty/internal/data/serialization/BigDecimalDeserializer;-><init>()V

    .line 74
    const-class v1, Ljava/math/BigDecimal;

    invoke-virtual {v6, v1, v0}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 75
    invoke-virtual {v6}, LUi0;->a()LTi0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/di/Dependencies$init$2;->invoke()LTi0;

    move-result-object v0

    return-object v0
.end method
