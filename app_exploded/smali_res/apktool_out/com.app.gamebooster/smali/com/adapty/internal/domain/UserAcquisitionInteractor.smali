.class public final Lcom/adapty/internal/domain/UserAcquisitionInteractor;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/domain/UserAcquisitionInteractor$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u0000 .2\u00020\u0001:\u0001.BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00162\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0013\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u001dJ\u0013\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ\u0019\u0010\"\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020!0 0\u0016\u00a2\u0006\u0004\u0008\"\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010%R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\'R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010(R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010)R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-\u00a8\u0006/"
    }
    d2 = {
        "Lcom/adapty/internal/domain/UserAcquisitionInteractor;",
        "",
        "Lcom/adapty/internal/domain/AuthInteractor;",
        "authInteractor",
        "Lcom/adapty/internal/data/cloud/ReferrerManager;",
        "referrerManager",
        "Lcom/adapty/internal/utils/AdIdRetriever;",
        "adIdRetriever",
        "Lcom/adapty/internal/utils/AppSetIdRetriever;",
        "appSetIdRetriever",
        "Lcom/adapty/internal/utils/MetaInfoRetriever;",
        "metaInfoRetriever",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "cloudRepository",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;",
        "installationStatusMapper",
        "<init>",
        "(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/data/cloud/ReferrerManager;Lcom/adapty/internal/utils/AdIdRetriever;Lcom/adapty/internal/utils/AppSetIdRetriever;Lcom/adapty/internal/utils/MetaInfoRetriever;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;)V",
        "Lcom/adapty/internal/data/models/InstallData;",
        "installData",
        "Ly90;",
        "LTi2;",
        "registerInstall",
        "(Lcom/adapty/internal/data/models/InstallData;)Ly90;",
        "handleFirstLaunch",
        "()V",
        "handleNewSession",
        "()Ly90;",
        "Lcom/adapty/models/AdaptyInstallationStatus;",
        "getCurrentInstallationStatus",
        "Lcom/adapty/utils/AdaptyResult;",
        "Lcom/adapty/models/AdaptyInstallationDetails;",
        "subscribeOnInstallRegistration",
        "Lcom/adapty/internal/domain/AuthInteractor;",
        "Lcom/adapty/internal/data/cloud/ReferrerManager;",
        "Lcom/adapty/internal/utils/AdIdRetriever;",
        "Lcom/adapty/internal/utils/AppSetIdRetriever;",
        "Lcom/adapty/internal/utils/MetaInfoRetriever;",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;",
        "LaQ1;",
        "registerInstallSemaphore",
        "LaQ1;",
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
.field private static final Companion:Lcom/adapty/internal/domain/UserAcquisitionInteractor$Companion;

.field public static final REGISTER_INSTALL_MAX_RETRIES:J = 0xaL
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final adIdRetriever:Lcom/adapty/internal/utils/AdIdRetriever;

.field private final appSetIdRetriever:Lcom/adapty/internal/utils/AppSetIdRetriever;

.field private final authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

.field private final installationStatusMapper:Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;

.field private final metaInfoRetriever:Lcom/adapty/internal/utils/MetaInfoRetriever;

.field private final referrerManager:Lcom/adapty/internal/data/cloud/ReferrerManager;

.field private final registerInstallSemaphore:LaQ1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->Companion:Lcom/adapty/internal/domain/UserAcquisitionInteractor$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/data/cloud/ReferrerManager;Lcom/adapty/internal/utils/AdIdRetriever;Lcom/adapty/internal/utils/AppSetIdRetriever;Lcom/adapty/internal/utils/MetaInfoRetriever;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;)V
    .locals 1

    const-string v0, "authInteractor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "referrerManager"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adIdRetriever"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appSetIdRetriever"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "metaInfoRetriever"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cloudRepository"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "installationStatusMapper"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    iput-object p2, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->referrerManager:Lcom/adapty/internal/data/cloud/ReferrerManager;

    iput-object p3, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->adIdRetriever:Lcom/adapty/internal/utils/AdIdRetriever;

    iput-object p4, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->appSetIdRetriever:Lcom/adapty/internal/utils/AppSetIdRetriever;

    iput-object p5, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->metaInfoRetriever:Lcom/adapty/internal/utils/MetaInfoRetriever;

    iput-object p6, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    iput-object p7, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    iput-object p8, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->installationStatusMapper:Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;

    sget p1, LfQ1;->a:I

    new-instance p1, LeQ1;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, LdQ1;-><init>(I)V

    iput-object p1, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->registerInstallSemaphore:LaQ1;

    return-void
.end method

.method public static final synthetic access$getAuthInteractor$p(Lcom/adapty/internal/domain/UserAcquisitionInteractor;)Lcom/adapty/internal/domain/AuthInteractor;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    return-object p0
.end method

.method public static final synthetic access$getCacheRepository$p(Lcom/adapty/internal/domain/UserAcquisitionInteractor;)Lcom/adapty/internal/data/cache/CacheRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-object p0
.end method

.method public static final synthetic access$getCloudRepository$p(Lcom/adapty/internal/domain/UserAcquisitionInteractor;)Lcom/adapty/internal/data/cloud/CloudRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    return-object p0
.end method

.method public static final synthetic access$getInstallationStatusMapper$p(Lcom/adapty/internal/domain/UserAcquisitionInteractor;)Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->installationStatusMapper:Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;

    return-object p0
.end method

.method public static final synthetic access$getMetaInfoRetriever$p(Lcom/adapty/internal/domain/UserAcquisitionInteractor;)Lcom/adapty/internal/utils/MetaInfoRetriever;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->metaInfoRetriever:Lcom/adapty/internal/utils/MetaInfoRetriever;

    return-object p0
.end method

.method public static final synthetic access$getRegisterInstallSemaphore$p(Lcom/adapty/internal/domain/UserAcquisitionInteractor;)LaQ1;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->registerInstallSemaphore:LaQ1;

    return-object p0
.end method

.method public static final synthetic access$registerInstall(Lcom/adapty/internal/domain/UserAcquisitionInteractor;Lcom/adapty/internal/data/models/InstallData;)Ly90;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->registerInstall(Lcom/adapty/internal/data/models/InstallData;)Ly90;

    move-result-object p0

    return-object p0
.end method

.method private final registerInstall(Lcom/adapty/internal/data/models/InstallData;)Ly90;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/models/InstallData;",
            ")",
            "Ly90;"
        }
    .end annotation

    const/4 v0, 0x1

    .line 2
    sget-object v1, LTi2;->a:LTi2;

    if-eqz p1, :cond_6

    iget-object v2, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheRepository;->getInstallRegistrationResponseData()Lcom/adapty/internal/data/models/InstallRegistrationResponseData;

    move-result-object v2

    if-eqz v2, :cond_0

    goto/16 :goto_1

    .line 3
    :cond_0
    iget-object v2, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->registerInstallSemaphore:LaQ1;

    check-cast v2, LdQ1;

    .line 4
    iget v3, v2, LdQ1;->a:I

    .line 5
    sget-object v4, LdQ1;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 6
    :cond_1
    :goto_0
    invoke-virtual {v4, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result v5

    if-le v5, v3, :cond_3

    .line 7
    :cond_2
    invoke-virtual {v4, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result v5

    if-le v5, v3, :cond_1

    .line 8
    invoke-virtual {v4, v2, v5, v3}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_2

    goto :goto_0

    :cond_3
    if-gtz v5, :cond_4

    .line 9
    new-instance p1, LfK;

    invoke-direct {p1, v1, v0}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object p1

    :cond_4
    add-int/lit8 v6, v5, -0x1

    .line 10
    invoke-virtual {v4, v2, v5, v6}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    move-result v5

    if-eqz v5, :cond_1

    .line 11
    iget-object v2, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheRepository;->getInstallRegistrationResponseData()Lcom/adapty/internal/data/models/InstallRegistrationResponseData;

    move-result-object v2

    if-eqz v2, :cond_5

    .line 12
    iget-object p1, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->registerInstallSemaphore:LaQ1;

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->releaseQuietly(LaQ1;)V

    .line 13
    new-instance p1, LfK;

    invoke-direct {p1, v1, v0}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object p1

    .line 14
    :cond_5
    iget-object v1, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->adIdRetriever:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-virtual {v1}, Lcom/adapty/internal/utils/AdIdRetriever;->getAdIdIfAvailable()Ly90;

    move-result-object v1

    .line 15
    iget-object v2, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->referrerManager:Lcom/adapty/internal/data/cloud/ReferrerManager;

    invoke-virtual {v2}, Lcom/adapty/internal/data/cloud/ReferrerManager;->getData()Ly90;

    move-result-object v2

    .line 16
    iget-object v3, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->appSetIdRetriever:Lcom/adapty/internal/utils/AppSetIdRetriever;

    invoke-virtual {v3}, Lcom/adapty/internal/utils/AppSetIdRetriever;->getAppSetIdIfAvailable()Ly90;

    move-result-object v3

    .line 17
    new-instance v4, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$1;

    const/4 v5, 0x0

    invoke-direct {v4, p0, p1, v5}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$1;-><init>(Lcom/adapty/internal/domain/UserAcquisitionInteractor;Lcom/adapty/internal/data/models/InstallData;LyF;)V

    const/4 p1, 0x3

    .line 18
    new-array p1, p1, [Ly90;

    const/4 v6, 0x0

    aput-object v1, p1, v6

    aput-object v2, p1, v0

    const/4 v0, 0x2

    aput-object v3, p1, v0

    .line 19
    new-instance v1, LW90;

    invoke-direct {v1, p1, v4}, LW90;-><init>([Ly90;LIe0;)V

    .line 20
    new-instance p1, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2;

    invoke-direct {p1, p0, v5}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2;-><init>(Lcom/adapty/internal/domain/UserAcquisitionInteractor;LyF;)V

    invoke-static {v1, p1}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object p1

    .line 21
    new-instance v1, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$$inlined$map$1;

    invoke-direct {v1, p1, p0}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/UserAcquisitionInteractor;)V

    .line 22
    new-instance p1, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$4;

    invoke-direct {p1, p0, v5}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$4;-><init>(Lcom/adapty/internal/domain/UserAcquisitionInteractor;LyF;)V

    .line 23
    new-instance v2, LW90;

    invoke-direct {v2, v1, p1, v0}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    .line 24
    new-instance p1, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$5;

    invoke-direct {p1, p0, v5}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$5;-><init>(Lcom/adapty/internal/domain/UserAcquisitionInteractor;LyF;)V

    .line 25
    new-instance v0, LJ90;

    invoke-direct {v0, v2, p1}, LJ90;-><init>(Ly90;LHe0;)V

    return-object v0

    .line 26
    :cond_6
    :goto_1
    new-instance p1, LfK;

    invoke-direct {p1, v1, v0}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object p1
.end method


# virtual methods
.method public final getCurrentInstallationStatus()Ly90;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    new-instance v4, Lcom/adapty/internal/domain/UserAcquisitionInteractor$getCurrentInstallationStatus$1;

    const/4 v1, 0x0

    invoke-direct {v4, p0, v1}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$getCurrentInstallationStatus$1;-><init>(Lcom/adapty/internal/domain/UserAcquisitionInteractor;LyF;)V

    const/4 v5, 0x3

    const/4 v6, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, Lcom/adapty/internal/domain/AuthInteractor;->runWhenAuthDataSynced$default(Lcom/adapty/internal/domain/AuthInteractor;JLte0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object v0

    return-object v0
.end method

.method public final handleFirstLaunch()V
    .locals 4

    iget-object v0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->metaInfoRetriever:Lcom/adapty/internal/utils/MetaInfoRetriever;

    invoke-virtual {v0}, Lcom/adapty/internal/utils/MetaInfoRetriever;->isJustInstalled()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    new-instance v1, Lcom/adapty/internal/data/models/InstallData;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v2

    invoke-direct {v1, v2, v3}, Lcom/adapty/internal/data/models/InstallData;-><init>(J)V

    invoke-virtual {v0, v1}, Lcom/adapty/internal/data/cache/CacheRepository;->saveInstallData(Lcom/adapty/internal/data/models/InstallData;)V

    return-void
.end method

.method public final handleNewSession()Ly90;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$handleNewSession$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$handleNewSession$1;-><init>(Lcom/adapty/internal/domain/UserAcquisitionInteractor;LyF;)V

    new-instance v2, LfK;

    invoke-direct {v2, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    new-instance v0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$handleNewSession$2;

    invoke-direct {v0, p0, v1}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$handleNewSession$2;-><init>(Lcom/adapty/internal/domain/UserAcquisitionInteractor;LyF;)V

    invoke-static {v2, v0}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object v0

    return-object v0
.end method

.method public final registerInstall()Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getInstallData()Lcom/adapty/internal/data/models/InstallData;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->registerInstall(Lcom/adapty/internal/data/models/InstallData;)Ly90;

    move-result-object v0

    return-object v0
.end method

.method public final subscribeOnInstallRegistration()Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->subscribeOnInstallRegistration()Ly90;

    move-result-object v0

    new-instance v1, Lcom/adapty/internal/domain/UserAcquisitionInteractor$subscribeOnInstallRegistration$$inlined$mapNotNull$1;

    invoke-direct {v1, v0, p0}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$subscribeOnInstallRegistration$$inlined$mapNotNull$1;-><init>(Ly90;Lcom/adapty/internal/domain/UserAcquisitionInteractor;)V

    return-object v1
.end method
