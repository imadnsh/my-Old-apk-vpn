.class public final Lcom/adapty/internal/domain/ProfileInteractor;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/domain/ProfileInteractor$NothingToUpdateException;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0001\u0018\u00002\u00020\u0001:\u0001IBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J-\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00192\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0016H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ#\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00192\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u001d\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020&0\u00192\u0008\u0008\u0002\u0010%\u001a\u00020$\u00a2\u0006\u0004\u0008\'\u0010(J\'\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00192\u0008\u0010*\u001a\u0004\u0018\u00010)2\u0008\u0008\u0002\u0010%\u001a\u00020$\u00a2\u0006\u0004\u0008+\u0010,J\u0013\u0010-\u001a\u0008\u0012\u0004\u0012\u00020&0\u0019\u00a2\u0006\u0004\u0008-\u0010.J\u0013\u0010/\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u0019\u00a2\u0006\u0004\u0008/\u0010.J/\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00192\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00162\u0006\u00101\u001a\u00020\u0017\u00a2\u0006\u0004\u0008 \u00102J#\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00103\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u0017\u00a2\u0006\u0004\u0008 \u00104J!\u00108\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00192\u000c\u00107\u001a\u0008\u0012\u0004\u0012\u00020605\u00a2\u0006\u0004\u00088\u00109J\u001f\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00192\n\u0008\u0002\u0010:\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008;\u0010<J\u0013\u0010=\u001a\u0008\u0012\u0004\u0012\u00020&0\u0019\u00a2\u0006\u0004\u0008=\u0010.J\u001f\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120>0\u0019\u00a2\u0006\u0004\u0008?\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010BR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010CR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010DR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010ER\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010FR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010GR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010H\u00a8\u0006J"
    }
    d2 = {
        "Lcom/adapty/internal/domain/ProfileInteractor;",
        "",
        "Lcom/adapty/internal/domain/AuthInteractor;",
        "authInteractor",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "cloudRepository",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "Lcom/adapty/internal/utils/ProfileMapper;",
        "profileMapper",
        "Lcom/adapty/internal/utils/AttributionHelper;",
        "attributionHelper",
        "Lcom/adapty/internal/utils/CustomAttributeValidator;",
        "customAttributeValidator",
        "Lcom/adapty/internal/utils/IPv4Retriever;",
        "iPv4Retriever",
        "Lcom/adapty/internal/utils/OfflineProfileManager;",
        "offlineProfileManager",
        "",
        "allowLocalPAL",
        "<init>",
        "(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/ProfileMapper;Lcom/adapty/internal/utils/AttributionHelper;Lcom/adapty/internal/utils/CustomAttributeValidator;Lcom/adapty/internal/utils/IPv4Retriever;Lcom/adapty/internal/utils/OfflineProfileManager;Z)V",
        "",
        "",
        "attrs",
        "Ly90;",
        "LTi2;",
        "validateCustomAttributes",
        "(Ljava/util/Map;)Ly90;",
        "Lkotlin/Function0;",
        "Lcom/adapty/internal/data/models/AttributionData;",
        "attributionData",
        "updateAttribution",
        "(Lte0;)Ly90;",
        "sendIpWhenReceived",
        "()V",
        "",
        "maxAttemptCount",
        "Lcom/adapty/models/AdaptyProfile;",
        "getProfile",
        "(J)Ly90;",
        "Lcom/adapty/models/AdaptyProfileParameters;",
        "params",
        "updateProfile",
        "(Lcom/adapty/models/AdaptyProfileParameters;J)Ly90;",
        "getProfileOnStart",
        "()Ly90;",
        "syncMetaOnStart",
        "attribution",
        "source",
        "(Ljava/util/Map;Ljava/lang/String;)Ly90;",
        "attributionJson",
        "(Ljava/lang/String;Ljava/lang/String;)Ly90;",
        "",
        "Lcom/adapty/models/AdaptyIntegrationIdentifier;",
        "identifiers",
        "setIntegrationIdentifiers",
        "(Ljava/util/List;)Ly90;",
        "replacementProfileId",
        "syncCrossPlacementInfo",
        "(Ljava/lang/String;)Ly90;",
        "subscribeOnProfileChanges",
        "Lkotlin/Pair;",
        "subscribeOnEventsForStartRequests",
        "Lcom/adapty/internal/domain/AuthInteractor;",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "Lcom/adapty/internal/utils/ProfileMapper;",
        "Lcom/adapty/internal/utils/AttributionHelper;",
        "Lcom/adapty/internal/utils/CustomAttributeValidator;",
        "Lcom/adapty/internal/utils/IPv4Retriever;",
        "Lcom/adapty/internal/utils/OfflineProfileManager;",
        "Z",
        "NothingToUpdateException",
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
.field private final allowLocalPAL:Z

.field private final attributionHelper:Lcom/adapty/internal/utils/AttributionHelper;

.field private final authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

.field private final customAttributeValidator:Lcom/adapty/internal/utils/CustomAttributeValidator;

.field private final iPv4Retriever:Lcom/adapty/internal/utils/IPv4Retriever;

.field private final offlineProfileManager:Lcom/adapty/internal/utils/OfflineProfileManager;

.field private final profileMapper:Lcom/adapty/internal/utils/ProfileMapper;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/ProfileMapper;Lcom/adapty/internal/utils/AttributionHelper;Lcom/adapty/internal/utils/CustomAttributeValidator;Lcom/adapty/internal/utils/IPv4Retriever;Lcom/adapty/internal/utils/OfflineProfileManager;Z)V
    .locals 1

    const-string v0, "authInteractor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cloudRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "profileMapper"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributionHelper"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "customAttributeValidator"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "iPv4Retriever"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "offlineProfileManager"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/domain/ProfileInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    iput-object p2, p0, Lcom/adapty/internal/domain/ProfileInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    iput-object p3, p0, Lcom/adapty/internal/domain/ProfileInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    iput-object p4, p0, Lcom/adapty/internal/domain/ProfileInteractor;->profileMapper:Lcom/adapty/internal/utils/ProfileMapper;

    iput-object p5, p0, Lcom/adapty/internal/domain/ProfileInteractor;->attributionHelper:Lcom/adapty/internal/utils/AttributionHelper;

    iput-object p6, p0, Lcom/adapty/internal/domain/ProfileInteractor;->customAttributeValidator:Lcom/adapty/internal/utils/CustomAttributeValidator;

    iput-object p7, p0, Lcom/adapty/internal/domain/ProfileInteractor;->iPv4Retriever:Lcom/adapty/internal/utils/IPv4Retriever;

    iput-object p8, p0, Lcom/adapty/internal/domain/ProfileInteractor;->offlineProfileManager:Lcom/adapty/internal/utils/OfflineProfileManager;

    iput-boolean p9, p0, Lcom/adapty/internal/domain/ProfileInteractor;->allowLocalPAL:Z

    return-void
.end method

.method public static final synthetic access$getAttributionHelper$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/utils/AttributionHelper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->attributionHelper:Lcom/adapty/internal/utils/AttributionHelper;

    return-object p0
.end method

.method public static final synthetic access$getAuthInteractor$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/domain/AuthInteractor;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    return-object p0
.end method

.method public static final synthetic access$getCacheRepository$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/data/cache/CacheRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-object p0
.end method

.method public static final synthetic access$getCloudRepository$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/data/cloud/CloudRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    return-object p0
.end method

.method public static final synthetic access$getCustomAttributeValidator$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/utils/CustomAttributeValidator;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->customAttributeValidator:Lcom/adapty/internal/utils/CustomAttributeValidator;

    return-object p0
.end method

.method public static final synthetic access$getIPv4Retriever$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/utils/IPv4Retriever;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->iPv4Retriever:Lcom/adapty/internal/utils/IPv4Retriever;

    return-object p0
.end method

.method public static final synthetic access$getProfileMapper$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/utils/ProfileMapper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->profileMapper:Lcom/adapty/internal/utils/ProfileMapper;

    return-object p0
.end method

.method public static final synthetic access$sendIpWhenReceived(Lcom/adapty/internal/domain/ProfileInteractor;)V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/internal/domain/ProfileInteractor;->sendIpWhenReceived()V

    return-void
.end method

.method public static synthetic getProfile$default(Lcom/adapty/internal/domain/ProfileInteractor;JILjava/lang/Object;)Ly90;
    .locals 0

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    const-wide/16 p1, 0x3

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/domain/ProfileInteractor;->getProfile(J)Ly90;

    move-result-object p0

    return-object p0
.end method

.method private final sendIpWhenReceived()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->iPv4Retriever:Lcom/adapty/internal/utils/IPv4Retriever;

    new-instance v1, Lcom/adapty/internal/domain/ProfileInteractor$sendIpWhenReceived$1;

    invoke-direct {v1, p0}, Lcom/adapty/internal/domain/ProfileInteractor$sendIpWhenReceived$1;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;)V

    invoke-virtual {v0, v1}, Lcom/adapty/internal/utils/IPv4Retriever;->setOnValueReceived(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public static synthetic syncCrossPlacementInfo$default(Lcom/adapty/internal/domain/ProfileInteractor;Ljava/lang/String;ILjava/lang/Object;)Ly90;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    :cond_0
    invoke-virtual {p0, p1}, Lcom/adapty/internal/domain/ProfileInteractor;->syncCrossPlacementInfo(Ljava/lang/String;)Ly90;

    move-result-object p0

    return-object p0
.end method

.method private final updateAttribution(Lte0;)Ly90;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")",
            "Ly90;"
        }
    .end annotation

    .line 3
    iget-object v0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    new-instance v4, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$3;

    const/4 v1, 0x0

    invoke-direct {v4, p0, p1, v1}, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$3;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;Lte0;LyF;)V

    const/4 v5, 0x3

    const/4 v6, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, Lcom/adapty/internal/domain/AuthInteractor;->runWhenAuthDataSynced$default(Lcom/adapty/internal/domain/AuthInteractor;JLte0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object p1

    .line 4
    new-instance v0, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$$inlined$map$1;

    invoke-direct {v0, p1, p0}, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/ProfileInteractor;)V

    return-object v0
.end method

.method public static synthetic updateProfile$default(Lcom/adapty/internal/domain/ProfileInteractor;Lcom/adapty/models/AdaptyProfileParameters;JILjava/lang/Object;)Ly90;
    .locals 0

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    const-wide/16 p2, 0x3

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/domain/ProfileInteractor;->updateProfile(Lcom/adapty/models/AdaptyProfileParameters;J)Ly90;

    move-result-object p0

    return-object p0
.end method

.method private final validateCustomAttributes(Ljava/util/Map;)Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ly90;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/domain/ProfileInteractor$validateCustomAttributes$1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, v1}, Lcom/adapty/internal/domain/ProfileInteractor$validateCustomAttributes$1;-><init>(Ljava/util/Map;Lcom/adapty/internal/domain/ProfileInteractor;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method


# virtual methods
.method public final getProfile(J)Ly90;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    new-instance v4, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$1;

    const/4 v7, 0x0

    invoke-direct {v4, p0, v7}, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$1;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;LyF;)V

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/4 v3, 0x0

    move-wide v1, p1

    invoke-static/range {v0 .. v6}, Lcom/adapty/internal/domain/AuthInteractor;->runWhenAuthDataSynced$default(Lcom/adapty/internal/domain/AuthInteractor;JLte0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$$inlined$map$1;

    invoke-direct {p2, p1, p0}, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/ProfileInteractor;)V

    new-instance p1, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;

    invoke-direct {p1, p0, v7}, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;LyF;)V

    new-instance v0, LJ90;

    invoke-direct {v0, p2, p1}, LJ90;-><init>(Ly90;LHe0;)V

    iget-boolean p1, p0, Lcom/adapty/internal/domain/ProfileInteractor;->allowLocalPAL:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/adapty/internal/domain/ProfileInteractor;->offlineProfileManager:Lcom/adapty/internal/utils/OfflineProfileManager;

    invoke-virtual {p1}, Lcom/adapty/internal/utils/OfflineProfileManager;->getLocalPAL()Ly90;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$1;

    invoke-direct {p2, p0, v7}, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$1;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;LyF;)V

    new-instance v1, LiA;

    invoke-direct {v1, p1, v0, p2}, LiA;-><init>(Ly90;Ly90;LHe0;)V

    return-object v1

    :cond_0
    new-instance p1, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$$inlined$map$2;

    invoke-direct {p1, v0, p0}, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$$inlined$map$2;-><init>(Ly90;Lcom/adapty/internal/domain/ProfileInteractor;)V

    return-object p1
.end method

.method public final getProfileOnStart()Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    const-wide/16 v0, -0x1

    invoke-virtual {p0, v0, v1}, Lcom/adapty/internal/domain/ProfileInteractor;->getProfile(J)Ly90;

    move-result-object v0

    return-object v0
.end method

.method public final setIntegrationIdentifiers(Ljava/util/List;)Ly90;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyIntegrationIdentifier;",
            ">;)",
            "Ly90;"
        }
    .end annotation

    const-string v0, "identifiers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adapty/internal/domain/ProfileInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    new-instance v5, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;

    const/4 v0, 0x0

    invoke-direct {v5, p0, p1, v0}, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;Ljava/util/List;LyF;)V

    const/4 v6, 0x3

    const/4 v7, 0x0

    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v7}, Lcom/adapty/internal/domain/AuthInteractor;->runWhenAuthDataSynced$default(Lcom/adapty/internal/domain/AuthInteractor;JLte0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object p1

    return-object p1
.end method

.method public final subscribeOnEventsForStartRequests()Ly90;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->subscribeOnProfileChanges()LS31;

    move-result-object v0

    invoke-static {v0}, LC90;->u(Ly90;)Ly90;

    move-result-object v0

    new-instance v1, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnEventsForStartRequests$1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnEventsForStartRequests$1;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;LyF;)V

    new-instance v3, LJ90;

    invoke-direct {v3, v0, v1}, LJ90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;)V

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, v2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnEventsForStartRequests$2;

    invoke-direct {v1, v2}, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnEventsForStartRequests$2;-><init>(LyF;)V

    new-instance v2, LiA;

    invoke-direct {v2, v0, v3, v1}, LiA;-><init>(Lkotlin/Pair;LJ90;LHe0;)V

    new-instance v0, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$map$1;

    invoke-direct {v0, v2}, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$map$1;-><init>(Ly90;)V

    new-instance v1, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$filter$1;

    invoke-direct {v1, v0}, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnEventsForStartRequests$$inlined$filter$1;-><init>(Ly90;)V

    return-object v1
.end method

.method public final subscribeOnProfileChanges()Ly90;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-boolean v0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->allowLocalPAL:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->subscribeOnProfileChanges()LS31;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/domain/ProfileInteractor;->offlineProfileManager:Lcom/adapty/internal/utils/OfflineProfileManager;

    invoke-virtual {v1}, Lcom/adapty/internal/utils/OfflineProfileManager;->getLocalPAL()Ly90;

    move-result-object v1

    new-instance v2, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnProfileChanges$1;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnProfileChanges$1;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;LyF;)V

    new-instance v3, LiA;

    invoke-direct {v3, v1, v0, v2}, LiA;-><init>(Ly90;Ly90;LHe0;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->subscribeOnProfileChanges()LS31;

    move-result-object v0

    new-instance v3, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1;

    invoke-direct {v3, v0, p0}, Lcom/adapty/internal/domain/ProfileInteractor$subscribeOnProfileChanges$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/ProfileInteractor;)V

    :goto_0
    invoke-static {v3}, LC90;->u(Ly90;)Ly90;

    move-result-object v0

    return-object v0
.end method

.method public final syncCrossPlacementInfo(Ljava/lang/String;)Ly90;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/ProfileInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    new-instance v4, Lcom/adapty/internal/domain/ProfileInteractor$syncCrossPlacementInfo$1;

    const/4 v1, 0x0

    invoke-direct {v4, p0, p1, v1}, Lcom/adapty/internal/domain/ProfileInteractor$syncCrossPlacementInfo$1;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;Ljava/lang/String;LyF;)V

    const/4 v5, 0x3

    const/4 v6, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, Lcom/adapty/internal/domain/AuthInteractor;->runWhenAuthDataSynced$default(Lcom/adapty/internal/domain/AuthInteractor;JLte0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object p1

    new-instance v0, Lcom/adapty/internal/domain/ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1;

    invoke-direct {v0, p1, p0}, Lcom/adapty/internal/domain/ProfileInteractor$syncCrossPlacementInfo$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/ProfileInteractor;)V

    return-object v0
.end method

.method public final syncMetaOnStart()Ly90;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    const/4 v0, 0x0

    const-wide/16 v1, -0x1

    invoke-virtual {p0, v0, v1, v2}, Lcom/adapty/internal/domain/ProfileInteractor;->updateProfile(Lcom/adapty/models/AdaptyProfileParameters;J)Ly90;

    move-result-object v0

    return-object v0
.end method

.method public final updateAttribution(Ljava/lang/String;Ljava/lang/String;)Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "attributionJson"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$2;

    invoke-direct {v0, p0, p1, p2}, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$2;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/adapty/internal/domain/ProfileInteractor;->updateAttribution(Lte0;)Ly90;

    move-result-object p1

    return-object p1
.end method

.method public final updateAttribution(Ljava/util/Map;Ljava/lang/String;)Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "attribution"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$1;

    invoke-direct {v0, p0, p1, p2}, Lcom/adapty/internal/domain/ProfileInteractor$updateAttribution$1;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;Ljava/util/Map;Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/adapty/internal/domain/ProfileInteractor;->updateAttribution(Lte0;)Ly90;

    move-result-object p1

    return-object p1
.end method

.method public final updateProfile(Lcom/adapty/models/AdaptyProfileParameters;J)Ly90;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/models/AdaptyProfileParameters;",
            "J)",
            "Ly90;"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyProfileParameters;->getCustomAttributes()Lcom/adapty/utils/ImmutableMap;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/adapty/utils/ImmutableMap;->getMap$adapty_release()Ljava/util/Map;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    invoke-direct {p0, v1}, Lcom/adapty/internal/domain/ProfileInteractor;->validateCustomAttributes(Ljava/util/Map;)Ly90;

    move-result-object v1

    new-instance v2, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$1;

    invoke-direct {v2, p0, v0}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$1;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;LyF;)V

    invoke-static {v1, v2}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object v0

    new-instance v1, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;

    const/4 v6, 0x0

    move-object v2, p0

    move-object v5, p1

    move-wide v3, p2

    invoke-direct/range {v1 .. v6}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;JLcom/adapty/models/AdaptyProfileParameters;LyF;)V

    invoke-static {v0, v1}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object p1

    if-eqz v5, :cond_1

    invoke-virtual {v5}, Lcom/adapty/models/AdaptyProfileParameters;->getAnalyticsDisabled()Ljava/lang/Boolean;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    xor-int/lit8 p2, p2, 0x1

    iget-object p3, v2, Lcom/adapty/internal/domain/ProfileInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p3, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveExternalAnalyticsEnabled(Z)V

    :cond_1
    return-object p1
.end method
