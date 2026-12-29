.class public final Lcom/adapty/internal/data/cloud/CloudRepository;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/cloud/CloudRepository$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c6\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0013\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0013\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\n\u00a2\u0006\u0004\u0008\u000f\u0010\rJ3\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J;\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ+\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\"0\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f\u00a2\u0006\u0004\u0008#\u0010$J+\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008%\u0010&J3\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\'\u0010\u0018J+\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008(\u0010&J/\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010+0\n2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0010\u00a2\u0006\u0004\u0008,\u0010-J/\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010+0\n2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0010\u00a2\u0006\u0004\u0008.\u0010-J/\u00105\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0008\u00100\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u0002012\u0008\u00104\u001a\u0004\u0018\u000103\u00a2\u0006\u0004\u00085\u00106J%\u0010<\u001a\u0008\u0012\u0004\u0012\u00020;0\n2\u0006\u00108\u001a\u0002072\u0008\u0010:\u001a\u0004\u0018\u000109\u00a2\u0006\u0004\u0008<\u0010=J!\u0010A\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u000c\u0010@\u001a\u0008\u0012\u0004\u0012\u00020?0>\u00a2\u0006\u0004\u0008A\u0010BJ7\u0010D\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\n\u0008\u0002\u00104\u001a\u0004\u0018\u0001032\n\u0008\u0002\u00102\u001a\u0004\u0018\u0001012\n\u0008\u0002\u0010C\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008D\u0010EJ\u001b\u0010H\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010G\u001a\u00020F\u00a2\u0006\u0004\u0008H\u0010IJ!\u0010L\u001a\u00020K2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100+\u00a2\u0006\u0004\u0008L\u0010MJ\u001d\u0010O\u001a\u00020K2\u0006\u0010N\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010\u00a2\u0006\u0004\u0008O\u0010PJ\u001d\u0010S\u001a\u0008\u0012\u0004\u0012\u00020R0\n2\u0008\u0010Q\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008S\u0010TJ3\u0010W\u001a\u0008\u0012\u0004\u0012\u00020;0\n2\u0006\u0010N\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010:\u001a\u0002092\u0006\u0010V\u001a\u00020U\u00a2\u0006\u0004\u0008W\u0010XJ\u0013\u0010Z\u001a\u0008\u0012\u0004\u0012\u00020Y0\n\u00a2\u0006\u0004\u0008Z\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010[R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\\R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010]\u00a8\u0006^"
    }
    d2 = {
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "",
        "Lcom/adapty/internal/data/cloud/HttpClient;",
        "httpClient",
        "Lcom/adapty/internal/data/cloud/MainRequestFactory;",
        "mainRequestFactory",
        "Lcom/adapty/internal/data/cloud/AuxRequestFactory;",
        "auxRequestFactory",
        "<init>",
        "(Lcom/adapty/internal/data/cloud/HttpClient;Lcom/adapty/internal/data/cloud/MainRequestFactory;Lcom/adapty/internal/data/cloud/AuxRequestFactory;)V",
        "Lcom/adapty/internal/data/cloud/Response;",
        "Lcom/adapty/internal/data/models/ProfileDto;",
        "getProfile",
        "()Lcom/adapty/internal/data/cloud/Response;",
        "Lcom/adapty/internal/data/models/ProductPALMappings;",
        "getProducts",
        "",
        "id",
        "locale",
        "segmentId",
        "Lcom/adapty/internal/domain/VariationType;",
        "variationType",
        "Lcom/adapty/internal/data/models/Variations;",
        "getVariations",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;",
        "variationId",
        "Lcom/adapty/internal/data/models/Variation;",
        "getVariationById",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;",
        "Lcom/adapty/internal/data/models/InstallRegistrationData;",
        "installRegistrationData",
        "",
        "retryAttempt",
        "maxRetries",
        "Lcom/adapty/internal/data/models/InstallRegistrationResponseData;",
        "registerInstall",
        "(Lcom/adapty/internal/data/models/InstallRegistrationData;JJ)Lcom/adapty/internal/data/cloud/Response;",
        "getVariationsFallback",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;",
        "getVariationByIdFallback",
        "getVariationsUntargeted",
        "flowId",
        "viewConfigurationId",
        "",
        "getFlowViewConfiguration",
        "(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;",
        "getFlowViewConfigurationFallback",
        "Lcom/adapty/internal/domain/models/IdentityParams;",
        "identityParams",
        "Lcom/adapty/internal/data/models/InstallationMeta;",
        "installationMeta",
        "Lcom/adapty/models/AdaptyProfileParameters;",
        "params",
        "createProfile",
        "(Lcom/adapty/internal/domain/models/IdentityParams;Lcom/adapty/internal/data/models/InstallationMeta;Lcom/adapty/models/AdaptyProfileParameters;)Lcom/adapty/internal/data/cloud/Response;",
        "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;",
        "validateData",
        "Lcom/android/billingclient/api/Purchase;",
        "purchase",
        "Lcom/adapty/internal/data/models/ValidationResult;",
        "validatePurchase",
        "(Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;Lcom/android/billingclient/api/Purchase;)Lcom/adapty/internal/data/cloud/Response;",
        "",
        "Lcom/adapty/internal/data/models/RestoreProductInfo;",
        "purchases",
        "restorePurchases",
        "(Ljava/util/List;)Lcom/adapty/internal/data/cloud/Response;",
        "ipv4Address",
        "updateProfile",
        "(Lcom/adapty/models/AdaptyProfileParameters;Lcom/adapty/internal/data/models/InstallationMeta;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;",
        "Lcom/adapty/internal/data/models/AttributionData;",
        "attributionData",
        "updateAttribution",
        "(Lcom/adapty/internal/data/models/AttributionData;)Lcom/adapty/internal/data/cloud/Response;",
        "keyValues",
        "LTi2;",
        "setIntegrationIdentifiers",
        "(Ljava/util/Map;)V",
        "transactionId",
        "setVariationId",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "replacementProfileId",
        "Lcom/adapty/internal/data/models/CrossPlacementInfo;",
        "getCrossPlacementInfo",
        "(Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;",
        "Lcom/android/billingclient/api/ProductDetails;",
        "product",
        "reportTransactionWithVariation",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/Purchase;Lcom/android/billingclient/api/ProductDetails;)Lcom/adapty/internal/data/cloud/Response;",
        "Lcom/adapty/internal/data/models/IP;",
        "getIPv4Request",
        "Lcom/adapty/internal/data/cloud/HttpClient;",
        "Lcom/adapty/internal/data/cloud/MainRequestFactory;",
        "Lcom/adapty/internal/data/cloud/AuxRequestFactory;",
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


# instance fields
.field private final auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

.field private final httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

.field private final mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cloud/HttpClient;Lcom/adapty/internal/data/cloud/MainRequestFactory;Lcom/adapty/internal/data/cloud/AuxRequestFactory;)V
    .locals 1

    const-string v0, "httpClient"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mainRequestFactory"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auxRequestFactory"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    iput-object p3, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    return-void
.end method

.method public static synthetic updateProfile$default(Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/models/AdaptyProfileParameters;Lcom/adapty/internal/data/models/InstallationMeta;Ljava/lang/String;ILjava/lang/Object;)Lcom/adapty/internal/data/cloud/Response;
    .locals 1

    and-int/lit8 p5, p4, 0x1

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move-object p3, v0

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/data/cloud/CloudRepository;->updateProfile(Lcom/adapty/models/AdaptyProfileParameters;Lcom/adapty/internal/data/models/InstallationMeta;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final createProfile(Lcom/adapty/internal/domain/models/IdentityParams;Lcom/adapty/internal/data/models/InstallationMeta;Lcom/adapty/models/AdaptyProfileParameters;)Lcom/adapty/internal/data/cloud/Response;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/domain/models/IdentityParams;",
            "Lcom/adapty/internal/data/models/InstallationMeta;",
            "Lcom/adapty/models/AdaptyProfileParameters;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/ProfileDto;",
            ">;"
        }
    .end annotation

    const-string v0, "installationMeta"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v1, p1, p2, p3}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->createProfileRequest(Lcom/adapty/internal/domain/models/IdentityParams;Lcom/adapty/internal/data/models/InstallationMeta;Lcom/adapty/models/AdaptyProfileParameters;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    const-class p2, Lcom/adapty/internal/data/models/ProfileDto;

    invoke-interface {v0, p1, p2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1
.end method

.method public final getCrossPlacementInfo(Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/CrossPlacementInfo;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v1, p1}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->getCrossPlacementInfoRequest(Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    const-class v1, Lcom/adapty/internal/data/models/CrossPlacementInfo;

    invoke-interface {v0, p1, v1}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1
.end method

.method public final getFlowViewConfiguration(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    const-string v0, "flowId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewConfigurationId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v1, p1, p2}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->getFlowViewConfigurationRequest(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/data/cloud/CloudRepository$getFlowViewConfiguration$1;

    invoke-direct {p2}, Lcom/adapty/internal/data/cloud/CloudRepository$getFlowViewConfiguration$1;-><init>()V

    invoke-virtual {p2}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object p2

    const-string v1, "object : TypeToken<Map<String, Any>>() {}.type"

    invoke-static {p2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, p1, p2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1
.end method

.method public final getFlowViewConfigurationFallback(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    const-string v0, "flowId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewConfigurationId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    invoke-virtual {v1, p1, p2}, Lcom/adapty/internal/data/cloud/AuxRequestFactory;->getFlowViewConfigurationFallbackRequest(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/data/cloud/CloudRepository$getFlowViewConfigurationFallback$1;

    invoke-direct {p2}, Lcom/adapty/internal/data/cloud/CloudRepository$getFlowViewConfigurationFallback$1;-><init>()V

    invoke-virtual {p2}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object p2

    const-string v1, "object : TypeToken<Map<String, Any>>() {}.type"

    invoke-static {p2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, p1, p2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1
.end method

.method public final getIPv4Request()Lcom/adapty/internal/data/cloud/Response;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/IP;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cloud/AuxRequestFactory;->getIPv4Request()Lcom/adapty/internal/data/cloud/Request;

    move-result-object v1

    const-class v2, Lcom/adapty/internal/data/models/IP;

    invoke-interface {v0, v1, v2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object v0

    return-object v0
.end method

.method public final getProducts()Lcom/adapty/internal/data/cloud/Response;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/ProductPALMappings;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->getProductsRequest()Lcom/adapty/internal/data/cloud/Request;

    move-result-object v1

    new-instance v2, Lcom/adapty/internal/data/cloud/CloudRepository$getProducts$1;

    invoke-direct {v2}, Lcom/adapty/internal/data/cloud/CloudRepository$getProducts$1;-><init>()V

    invoke-virtual {v2}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v2

    const-string v3, "object : TypeToken<ProductPALMappings>() {}.type"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1, v2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object v0

    return-object v0
.end method

.method public final getProfile()Lcom/adapty/internal/data/cloud/Response;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/ProfileDto;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->getProfileRequest()Lcom/adapty/internal/data/cloud/Request;

    move-result-object v1

    const-class v2, Lcom/adapty/internal/data/models/ProfileDto;

    invoke-interface {v0, v1, v2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object v0

    return-object v0
.end method

.method public final getVariationById(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/VariationType;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/Variation;",
            ">;"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "segmentId"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationId"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationType"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    sget-object v1, Lcom/adapty/internal/data/cloud/CloudRepository$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p5}, Ljava/lang/Enum;->ordinal()I

    move-result p5

    aget p5, v1, p5

    const/4 v1, 0x1

    if-eq p5, v1, :cond_1

    const/4 p2, 0x2

    if-ne p5, p2, :cond_0

    iget-object p2, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {p2, p1, p4}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->getFlowByVariationIdRequest(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    iget-object p5, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {p5, p1, p2, p3, p4}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->getOnboardingByVariationIdRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    :goto_0
    const-class p2, Lcom/adapty/internal/data/models/Variation;

    invoke-interface {v0, p1, p2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1
.end method

.method public final getVariationByIdFallback(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/VariationType;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/Variation;",
            ">;"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationId"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationType"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    sget-object v1, Lcom/adapty/internal/data/cloud/CloudRepository$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    invoke-virtual {v1, p1, p3}, Lcom/adapty/internal/data/cloud/AuxRequestFactory;->getFlowByVariationIdFallbackRequest(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object v1

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_1
    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    invoke-virtual {v1, p1, p2, p3}, Lcom/adapty/internal/data/cloud/AuxRequestFactory;->getOnboardingByVariationIdFallbackRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object v1

    :goto_0
    const-class v2, Lcom/adapty/internal/data/models/Variation;

    invoke-interface {v0, v1, v2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1
    :try_end_0
    .catch Lcom/adapty/internal/data/cloud/Response$Error; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :goto_1
    invoke-virtual {v0}, Lcom/adapty/errors/AdaptyError;->getAdaptyErrorCode()Lcom/adapty/errors/AdaptyErrorCode;

    move-result-object v1

    sget-object v2, Lcom/adapty/errors/AdaptyErrorCode;->BAD_REQUEST:Lcom/adapty/errors/AdaptyErrorCode;

    if-ne v1, v2, :cond_2

    const-string v1, "en"

    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    invoke-virtual {p0, p1, v1, p3, p4}, Lcom/adapty/internal/data/cloud/CloudRepository;->getVariationByIdFallback(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1

    :cond_2
    throw v0
.end method

.method public final getVariations(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/VariationType;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/Variations;",
            ">;"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "segmentId"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationType"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    sget-object v1, Lcom/adapty/internal/data/cloud/CloudRepository$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    move-result p4

    aget p4, v1, p4

    const/4 v1, 0x1

    if-eq p4, v1, :cond_1

    const/4 p2, 0x2

    if-ne p4, p2, :cond_0

    iget-object p2, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {p2, p1, p3}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->getFlowVariationsRequest(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    iget-object p4, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {p4, p1, p2, p3}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->getOnboardingVariationsRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    :goto_0
    const-class p2, Lcom/adapty/internal/data/models/Variations;

    invoke-interface {v0, p1, p2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1
.end method

.method public final getVariationsFallback(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/VariationType;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/Variations;",
            ">;"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationType"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    sget-object v1, Lcom/adapty/internal/data/cloud/CloudRepository$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    invoke-virtual {v1, p1}, Lcom/adapty/internal/data/cloud/AuxRequestFactory;->getFlowVariationsFallbackRequest(Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object v1

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_1
    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    invoke-virtual {v1, p1, p2}, Lcom/adapty/internal/data/cloud/AuxRequestFactory;->getOnboardingVariationsFallbackRequest(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object v1

    :goto_0
    const-class v2, Lcom/adapty/internal/data/models/Variations;

    invoke-interface {v0, v1, v2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1
    :try_end_0
    .catch Lcom/adapty/internal/data/cloud/Response$Error; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :goto_1
    invoke-virtual {v0}, Lcom/adapty/errors/AdaptyError;->getAdaptyErrorCode()Lcom/adapty/errors/AdaptyErrorCode;

    move-result-object v1

    sget-object v2, Lcom/adapty/errors/AdaptyErrorCode;->BAD_REQUEST:Lcom/adapty/errors/AdaptyErrorCode;

    if-ne v1, v2, :cond_2

    const-string v1, "en"

    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    invoke-virtual {p0, p1, v1, p3}, Lcom/adapty/internal/data/cloud/CloudRepository;->getVariationsFallback(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1

    :cond_2
    throw v0
.end method

.method public final getVariationsUntargeted(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/VariationType;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/Variations;",
            ">;"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationType"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    sget-object v1, Lcom/adapty/internal/data/cloud/CloudRepository$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    invoke-virtual {v1, p1}, Lcom/adapty/internal/data/cloud/AuxRequestFactory;->getFlowVariationsUntargetedRequest(Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object v1

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_1
    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    invoke-virtual {v1, p1, p2}, Lcom/adapty/internal/data/cloud/AuxRequestFactory;->getOnboardingVariationsUntargetedRequest(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object v1

    :goto_0
    const-class v2, Lcom/adapty/internal/data/models/Variations;

    invoke-interface {v0, v1, v2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1
    :try_end_0
    .catch Lcom/adapty/internal/data/cloud/Response$Error; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :goto_1
    invoke-virtual {v0}, Lcom/adapty/errors/AdaptyError;->getAdaptyErrorCode()Lcom/adapty/errors/AdaptyErrorCode;

    move-result-object v1

    sget-object v2, Lcom/adapty/errors/AdaptyErrorCode;->BAD_REQUEST:Lcom/adapty/errors/AdaptyErrorCode;

    if-ne v1, v2, :cond_2

    const-string v1, "en"

    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    invoke-virtual {p0, p1, v1, p3}, Lcom/adapty/internal/data/cloud/CloudRepository;->getVariationsUntargeted(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1

    :cond_2
    throw v0
.end method

.method public final registerInstall(Lcom/adapty/internal/data/models/InstallRegistrationData;JJ)Lcom/adapty/internal/data/cloud/Response;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/models/InstallRegistrationData;",
            "JJ)",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/InstallRegistrationResponseData;",
            ">;"
        }
    .end annotation

    const-string v0, "installRegistrationData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    move-object v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-virtual/range {v1 .. v6}, Lcom/adapty/internal/data/cloud/AuxRequestFactory;->registerInstallRequest(Lcom/adapty/internal/data/models/InstallRegistrationData;JJ)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    const-class p2, Lcom/adapty/internal/data/models/InstallRegistrationResponseData;

    invoke-interface {v0, p1, p2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1
.end method

.method public final reportTransactionWithVariation(Ljava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/Purchase;Lcom/android/billingclient/api/ProductDetails;)Lcom/adapty/internal/data/cloud/Response;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/android/billingclient/api/Purchase;",
            "Lcom/android/billingclient/api/ProductDetails;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/ValidationResult;",
            ">;"
        }
    .end annotation

    const-string v0, "transactionId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "purchase"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "product"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->reportTransactionWithVariationRequest(Ljava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/Purchase;Lcom/android/billingclient/api/ProductDetails;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object v6

    iget-object p1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    const-class p2, Lcom/adapty/internal/data/models/ValidationResult;

    invoke-interface {p1, v6, p2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/internal/data/models/ValidationResult;

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/ValidationResult;->getErrors()Ljava/util/ArrayList;

    move-result-object p2

    invoke-static {p2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/internal/data/models/ValidationResult$SideError;

    if-eqz p2, :cond_1

    new-instance v1, Lcom/adapty/internal/data/cloud/Response$Error;

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/ValidationResult$SideError;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    move-object v3, p1

    sget-object v4, Lcom/adapty/errors/AdaptyErrorCode;->BAD_REQUEST:Lcom/adapty/errors/AdaptyErrorCode;

    const/16 v7, 0x9

    const/4 v8, 0x0

    const/4 v2, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v8}, Lcom/adapty/internal/data/cloud/Response$Error;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;Lcom/adapty/internal/data/models/BackendError;Lcom/adapty/internal/data/cloud/Request;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v1

    :cond_1
    return-object p1
.end method

.method public final restorePurchases(Ljava/util/List;)Lcom/adapty/internal/data/cloud/Response;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/internal/data/models/RestoreProductInfo;",
            ">;)",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/ProfileDto;",
            ">;"
        }
    .end annotation

    const-string v0, "purchases"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v1, p1}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->restorePurchasesRequest(Ljava/util/List;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    const-class v1, Lcom/adapty/internal/data/models/ProfileDto;

    invoke-interface {v0, p1, v1}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1
.end method

.method public final setIntegrationIdentifiers(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "keyValues"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v1, p1}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->setIntegrationIdentifiersRequest(Ljava/util/Map;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    const-class v1, Ljava/lang/Object;

    invoke-interface {v0, p1, v1}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    return-void
.end method

.method public final setVariationId(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "transactionId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v1, p1, p2}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->setVariationIdRequest(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    const-class p2, Ljava/lang/Object;

    invoke-interface {v0, p1, p2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    return-void
.end method

.method public final updateAttribution(Lcom/adapty/internal/data/models/AttributionData;)Lcom/adapty/internal/data/cloud/Response;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/models/AttributionData;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/ProfileDto;",
            ">;"
        }
    .end annotation

    const-string v0, "attributionData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v1, p1}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->updateAttributionRequest(Lcom/adapty/internal/data/models/AttributionData;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    const-class v1, Lcom/adapty/internal/data/models/ProfileDto;

    invoke-interface {v0, p1, v1}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1
.end method

.method public final updateProfile(Lcom/adapty/models/AdaptyProfileParameters;Lcom/adapty/internal/data/models/InstallationMeta;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/models/AdaptyProfileParameters;",
            "Lcom/adapty/internal/data/models/InstallationMeta;",
            "Ljava/lang/String;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/ProfileDto;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v1, p1, p2, p3}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->updateProfileRequest(Lcom/adapty/models/AdaptyProfileParameters;Lcom/adapty/internal/data/models/InstallationMeta;Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object p1

    const-class p2, Lcom/adapty/internal/data/models/ProfileDto;

    invoke-interface {v0, p1, p2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    return-object p1
.end method

.method public final validatePurchase(Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;Lcom/android/billingclient/api/Purchase;)Lcom/adapty/internal/data/cloud/Response;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;",
            "Lcom/android/billingclient/api/Purchase;",
            ")",
            "Lcom/adapty/internal/data/cloud/Response<",
            "Lcom/adapty/internal/data/models/ValidationResult;",
            ">;"
        }
    .end annotation

    const-string v0, "validateData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->mainRequestFactory:Lcom/adapty/internal/data/cloud/MainRequestFactory;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/data/cloud/MainRequestFactory;->validatePurchaseRequest(Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;Lcom/android/billingclient/api/Purchase;)Lcom/adapty/internal/data/cloud/Request;

    move-result-object v6

    iget-object p1, p0, Lcom/adapty/internal/data/cloud/CloudRepository;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    const-class p2, Lcom/adapty/internal/data/models/ValidationResult;

    invoke-interface {p1, v6, p2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/internal/data/models/ValidationResult;

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/ValidationResult;->getErrors()Ljava/util/ArrayList;

    move-result-object p2

    invoke-static {p2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/internal/data/models/ValidationResult$SideError;

    if-eqz p2, :cond_1

    new-instance v1, Lcom/adapty/internal/data/cloud/Response$Error;

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/ValidationResult$SideError;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    move-object v3, p1

    sget-object v4, Lcom/adapty/errors/AdaptyErrorCode;->BAD_REQUEST:Lcom/adapty/errors/AdaptyErrorCode;

    const/16 v7, 0x9

    const/4 v8, 0x0

    const/4 v2, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v8}, Lcom/adapty/internal/data/cloud/Response$Error;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;Lcom/adapty/internal/data/models/BackendError;Lcom/adapty/internal/data/cloud/Request;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v1

    :cond_1
    return-object p1
.end method
