.class final Lcom/adapty/internal/crossplatform/SerializationHelper$gson$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/SerializationHelper;-><init>(Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V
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
.field final synthetic this$0:Lcom/adapty/internal/crossplatform/SerializationHelper;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/SerializationHelper;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/SerializationHelper$gson$2;->this$0:Lcom/adapty/internal/crossplatform/SerializationHelper;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()LTi0;
    .locals 6

    .line 2
    const-string v0, "com.adapty.ui.AdaptyUI"

    invoke-static {v0}, Lcom/adapty/internal/crossplatform/UtilsKt;->getClassForNameOrNull(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 3
    :goto_0
    new-instance v1, LUi0;

    invoke-direct {v1}, LUi0;-><init>()V

    .line 4
    sget-object v2, LG60;->b:LD60;

    .line 5
    iput-object v2, v1, LUi0;->c:LH60;

    .line 6
    new-instance v2, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;

    if-eqz v0, :cond_1

    new-instance v3, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;

    invoke-direct {v3}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;-><init>()V

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    :goto_1
    invoke-direct {v2, v3}, Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategy;-><init>(Lcom/adapty/internal/crossplatform/SerializationFieldNamingStrategyUiHelper;)V

    .line 7
    iput-object v2, v1, LUi0;->c:LH60;

    .line 8
    new-instance v2, Lcom/adapty/internal/crossplatform/SerializationExclusionStrategy;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/SerializationExclusionStrategy;-><init>()V

    .line 9
    iget-object v3, v1, LUi0;->a:LM20;

    .line 10
    invoke-virtual {v3}, LM20;->a()LM20;

    move-result-object v4

    .line 11
    new-instance v5, Ljava/util/ArrayList;

    iget-object v3, v3, LM20;->a:Ljava/util/List;

    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v5, v4, LM20;->a:Ljava/util/List;

    .line 12
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    iput-object v4, v1, LUi0;->a:LM20;

    .line 14
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyPaywallProductTypeAdapterFactory;-><init>()V

    .line 15
    iget-object v3, v1, LUi0;->e:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyProfileTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyProfileTypeAdapterFactory;-><init>()V

    .line 17
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyProductSubscriptionDetailsTypeAdapterFactory;-><init>()V

    .line 19
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyImmutableMapTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyImmutableMapTypeAdapterFactory;-><init>()V

    .line 21
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory;-><init>()V

    .line 23
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory;-><init>()V

    .line 25
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyResultTypeAdapterFactory;-><init>()V

    .line 27
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyPurchaseResultTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyPurchaseResultTypeAdapterFactory;-><init>()V

    .line 29
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyProductTypeTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyProductTypeTypeAdapterFactory;-><init>()V

    .line 31
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    new-instance v2, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;

    invoke-direct {v2, v0}, Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;-><init>(Z)V

    .line 33
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    new-instance v2, Lcom/adapty/internal/crossplatform/IdentifyArgsTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/IdentifyArgsTypeAdapterFactory;-><init>()V

    .line 35
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    new-instance v2, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory;-><init>()V

    .line 37
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    new-instance v2, Lcom/adapty/internal/crossplatform/UpdateAttributionArgsTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/UpdateAttributionArgsTypeAdapterFactory;-><init>()V

    .line 39
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    new-instance v2, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/WebPurchaseArgsTypeAdapterFactory;-><init>()V

    .line 41
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyWebPresentationTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyWebPresentationTypeAdapterFactory;-><init>()V

    .line 43
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyInstallationStatusTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyInstallationStatusTypeAdapterFactory;-><init>()V

    .line 45
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;

    iget-object v4, p0, Lcom/adapty/internal/crossplatform/SerializationHelper$gson$2;->this$0:Lcom/adapty/internal/crossplatform/SerializationHelper;

    invoke-static {v4}, Lcom/adapty/internal/crossplatform/SerializationHelper;->access$getTransformFileLocation$p(Lcom/adapty/internal/crossplatform/SerializationHelper;)Lcom/adapty/internal/crossplatform/FileLocationTransformer;

    move-result-object v4

    invoke-direct {v2, v4}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetTypeAdapterFactory;-><init>(Lcom/adapty/internal/crossplatform/FileLocationTransformer;)V

    .line 47
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    new-instance v2, Lcom/adapty/internal/crossplatform/FileLocationArgsDeserializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/FileLocationArgsDeserializer;-><init>()V

    .line 49
    const-class v4, Lcom/adapty/internal/crossplatform/FileLocationArgs;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 50
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyAttributionSourceSerializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyAttributionSourceSerializer;-><init>()V

    .line 51
    const-class v4, Lcom/adapty/models/AdaptyAttributionSource;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 52
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyPeriodUnitSerializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyPeriodUnitSerializer;-><init>()V

    .line 53
    const-class v4, Lcom/adapty/models/AdaptyPeriodUnit;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 54
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyPaymentModeSerializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyPaymentModeSerializer;-><init>()V

    .line 55
    const-class v4, Lcom/adapty/models/AdaptyProductDiscountPhase$PaymentMode;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 56
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyEligibilityAdapter;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyEligibilityAdapter;-><init>()V

    .line 57
    const-class v4, Lcom/adapty/models/AdaptyEligibility;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 58
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyRenewalTypeAdapter;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyRenewalTypeAdapter;-><init>()V

    .line 59
    const-class v4, Lcom/adapty/models/AdaptyProductSubscriptionDetails$RenewalType;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 60
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyPlacementFetchPolicyDeserializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyPlacementFetchPolicyDeserializer;-><init>()V

    .line 61
    const-class v4, Lcom/adapty/models/AdaptyPlacementFetchPolicy;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 62
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptySubscriptionUpdateParametersDeserializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptySubscriptionUpdateParametersDeserializer;-><init>()V

    .line 63
    const-class v4, Lcom/adapty/models/AdaptySubscriptionUpdateParameters;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 64
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyReplacementModeDeserializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyReplacementModeDeserializer;-><init>()V

    .line 65
    const-class v4, Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 66
    new-instance v2, Lcom/adapty/internal/crossplatform/TimeIntervalDeserializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/TimeIntervalDeserializer;-><init>()V

    .line 67
    const-class v4, Lcom/adapty/utils/TimeInterval;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 68
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetsDeserializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyCustomAssetsDeserializer;-><init>()V

    .line 69
    const-class v4, Lcom/adapty/ui/AdaptyCustomAssets;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 70
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyInstallationDetailsPayloadSerializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyInstallationDetailsPayloadSerializer;-><init>()V

    .line 71
    const-class v4, Lcom/adapty/models/AdaptyInstallationDetails$Payload;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 72
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyConfigServerClusterDeserializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyConfigServerClusterDeserializer;-><init>()V

    .line 73
    const-class v4, Lcom/adapty/models/AdaptyConfig$ServerCluster;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 74
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyImmutableListSerializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyImmutableListSerializer;-><init>()V

    .line 75
    const-class v4, Lcom/adapty/utils/ImmutableList;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 76
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyLogLevelDeserializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyLogLevelDeserializer;-><init>()V

    .line 77
    const-class v4, Lcom/adapty/utils/AdaptyLogLevel;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 78
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyErrorTypeAdapterFactory;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyErrorTypeAdapterFactory;-><init>()V

    .line 79
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyErrorCodeSerializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyErrorCodeSerializer;-><init>()V

    .line 81
    const-class v4, Lcom/adapty/errors/AdaptyErrorCode;

    invoke-virtual {v1, v4, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    if-eqz v0, :cond_2

    .line 82
    :try_start_0
    new-instance v0, Lcom/adapty/internal/crossplatform/AdaptyUIActionTypeAdapterFactory;

    invoke-direct {v0}, Lcom/adapty/internal/crossplatform/AdaptyUIActionTypeAdapterFactory;-><init>()V

    .line 83
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 84
    new-instance v0, Lcom/adapty/internal/crossplatform/CreateFlowViewArgsTypeAdapterFactory;

    invoke-direct {v0}, Lcom/adapty/internal/crossplatform/CreateFlowViewArgsTypeAdapterFactory;-><init>()V

    .line 85
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    new-instance v0, Lcom/adapty/internal/crossplatform/AndroidUriAdapter;

    invoke-direct {v0}, Lcom/adapty/internal/crossplatform/AndroidUriAdapter;-><init>()V

    invoke-virtual {v1, v0}, LUi0;->c(Lcom/adapty/internal/crossplatform/AndroidUriAdapter;)V

    const-class v0, Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;

    .line 87
    new-instance v2, Lcom/adapty/internal/crossplatform/AdaptyUIMediaCacheConfigurationDeserializer;

    invoke-direct {v2}, Lcom/adapty/internal/crossplatform/AdaptyUIMediaCacheConfigurationDeserializer;-><init>()V

    .line 88
    invoke-virtual {v1, v0, v2}, LUi0;->b(Ljava/lang/reflect/Type;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    :catchall_0
    :cond_2
    invoke-virtual {v1}, LUi0;->a()LTi0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/crossplatform/SerializationHelper$gson$2;->invoke()LTi0;

    move-result-object v0

    return-object v0
.end method
