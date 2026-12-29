.class public final Lcom/adapty/internal/domain/AuthInteractor;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/domain/AuthInteractor$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0016H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\r\u0010\"\u001a\u00020!\u00a2\u0006\u0004\u0008\"\u0010#J\u0015\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001a\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\'\u0010(J\u001b\u0010,\u001a\u0008\u0012\u0004\u0012\u00020+0\u00162\u0006\u0010*\u001a\u00020)\u00a2\u0006\u0004\u0008,\u0010-J!\u00100\u001a\u00020!2\u0008\u0010.\u001a\u0004\u0018\u00010\u001a2\u0008\u0010/\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u00080\u00101JX\u0010:\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\u0008\u0000\u001022\u0008\u0008\u0002\u00104\u001a\u0002032\u0012\u0008\u0002\u00106\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u0001052\u001c\u00109\u001a\u0018\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u000008\u0012\u0006\u0012\u0004\u0018\u00010\u000107\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010>R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010@R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010AR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010BR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010CR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010G\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006H"
    }
    d2 = {
        "Lcom/adapty/internal/domain/AuthInteractor;",
        "",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "cloudRepository",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "Lcom/adapty/internal/utils/LifecycleManager;",
        "lifecycleManager",
        "Lcom/adapty/internal/utils/InstallationMetaCreator;",
        "installationMetaCreator",
        "Lcom/adapty/internal/utils/AdIdRetriever;",
        "adIdRetriever",
        "Lcom/adapty/internal/utils/AppSetIdRetriever;",
        "appSetIdRetriever",
        "Lcom/adapty/internal/utils/StoreCountryRetriever;",
        "storeCountryRetriever",
        "Lcom/adapty/internal/utils/HashingHelper;",
        "hashingHelper",
        "Lcom/adapty/internal/utils/ProfileStateChangeChecker;",
        "profileStateChangeChecker",
        "<init>",
        "(Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/utils/InstallationMetaCreator;Lcom/adapty/internal/utils/AdIdRetriever;Lcom/adapty/internal/utils/AppSetIdRetriever;Lcom/adapty/internal/utils/StoreCountryRetriever;Lcom/adapty/internal/utils/HashingHelper;Lcom/adapty/internal/utils/ProfileStateChangeChecker;)V",
        "Ly90;",
        "Lcom/adapty/internal/domain/models/ProfileRequestResult;",
        "createProfileIfNeeded",
        "(LyF;)Ljava/lang/Object;",
        "",
        "newProfileId",
        "Lcom/adapty/internal/data/models/CrossPlacementInfo;",
        "syncCrossPlacementInfoOnProfileChange",
        "(Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "activateOrIdentify",
        "()Ly90;",
        "LTi2;",
        "clearDataOnLogout",
        "()V",
        "appKey",
        "handleAppKey",
        "(Ljava/lang/String;)V",
        "getCustomerUserId",
        "()Ljava/lang/String;",
        "",
        "isCreatingProfile",
        "Lcom/adapty/internal/data/models/InstallationMeta;",
        "createInstallationMeta",
        "(Z)Ly90;",
        "newCustomerUserId",
        "newObfuscatedAccountId",
        "prepareAuthDataToSync",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "T",
        "",
        "maxAttemptCount",
        "Lkotlin/Function0;",
        "switchIfProfileCreationFailed",
        "Lkotlin/Function1;",
        "LyF;",
        "call",
        "runWhenAuthDataSynced",
        "(JLte0;Lkotlin/jvm/functions/Function1;)Ly90;",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "Lcom/adapty/internal/utils/LifecycleManager;",
        "Lcom/adapty/internal/utils/InstallationMetaCreator;",
        "Lcom/adapty/internal/utils/AdIdRetriever;",
        "Lcom/adapty/internal/utils/AppSetIdRetriever;",
        "Lcom/adapty/internal/utils/StoreCountryRetriever;",
        "Lcom/adapty/internal/utils/HashingHelper;",
        "Lcom/adapty/internal/utils/ProfileStateChangeChecker;",
        "LaQ1;",
        "authSemaphore",
        "LaQ1;",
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
.field private final adIdRetriever:Lcom/adapty/internal/utils/AdIdRetriever;

.field private final appSetIdRetriever:Lcom/adapty/internal/utils/AppSetIdRetriever;

.field private final authSemaphore:LaQ1;

.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

.field private final hashingHelper:Lcom/adapty/internal/utils/HashingHelper;

.field private final installationMetaCreator:Lcom/adapty/internal/utils/InstallationMetaCreator;

.field private final lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

.field private final profileStateChangeChecker:Lcom/adapty/internal/utils/ProfileStateChangeChecker;

.field private final storeCountryRetriever:Lcom/adapty/internal/utils/StoreCountryRetriever;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/utils/InstallationMetaCreator;Lcom/adapty/internal/utils/AdIdRetriever;Lcom/adapty/internal/utils/AppSetIdRetriever;Lcom/adapty/internal/utils/StoreCountryRetriever;Lcom/adapty/internal/utils/HashingHelper;Lcom/adapty/internal/utils/ProfileStateChangeChecker;)V
    .locals 1

    const-string v0, "cloudRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lifecycleManager"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "installationMetaCreator"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adIdRetriever"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appSetIdRetriever"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "storeCountryRetriever"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hashingHelper"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "profileStateChangeChecker"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/domain/AuthInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    iput-object p2, p0, Lcom/adapty/internal/domain/AuthInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    iput-object p3, p0, Lcom/adapty/internal/domain/AuthInteractor;->lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

    iput-object p4, p0, Lcom/adapty/internal/domain/AuthInteractor;->installationMetaCreator:Lcom/adapty/internal/utils/InstallationMetaCreator;

    iput-object p5, p0, Lcom/adapty/internal/domain/AuthInteractor;->adIdRetriever:Lcom/adapty/internal/utils/AdIdRetriever;

    iput-object p6, p0, Lcom/adapty/internal/domain/AuthInteractor;->appSetIdRetriever:Lcom/adapty/internal/utils/AppSetIdRetriever;

    iput-object p7, p0, Lcom/adapty/internal/domain/AuthInteractor;->storeCountryRetriever:Lcom/adapty/internal/utils/StoreCountryRetriever;

    iput-object p8, p0, Lcom/adapty/internal/domain/AuthInteractor;->hashingHelper:Lcom/adapty/internal/utils/HashingHelper;

    iput-object p9, p0, Lcom/adapty/internal/domain/AuthInteractor;->profileStateChangeChecker:Lcom/adapty/internal/utils/ProfileStateChangeChecker;

    sget p1, LfQ1;->a:I

    new-instance p1, LeQ1;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, LdQ1;-><init>(I)V

    iput-object p1, p0, Lcom/adapty/internal/domain/AuthInteractor;->authSemaphore:LaQ1;

    return-void
.end method

.method public static final synthetic access$createProfileIfNeeded(Lcom/adapty/internal/domain/AuthInteractor;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/domain/AuthInteractor;->createProfileIfNeeded(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getAuthSemaphore$p(Lcom/adapty/internal/domain/AuthInteractor;)LaQ1;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/AuthInteractor;->authSemaphore:LaQ1;

    return-object p0
.end method

.method public static final synthetic access$getCacheRepository$p(Lcom/adapty/internal/domain/AuthInteractor;)Lcom/adapty/internal/data/cache/CacheRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/AuthInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-object p0
.end method

.method public static final synthetic access$getCloudRepository$p(Lcom/adapty/internal/domain/AuthInteractor;)Lcom/adapty/internal/data/cloud/CloudRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/AuthInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    return-object p0
.end method

.method public static final synthetic access$getInstallationMetaCreator$p(Lcom/adapty/internal/domain/AuthInteractor;)Lcom/adapty/internal/utils/InstallationMetaCreator;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/AuthInteractor;->installationMetaCreator:Lcom/adapty/internal/utils/InstallationMetaCreator;

    return-object p0
.end method

.method public static final synthetic access$getProfileStateChangeChecker$p(Lcom/adapty/internal/domain/AuthInteractor;)Lcom/adapty/internal/utils/ProfileStateChangeChecker;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/AuthInteractor;->profileStateChangeChecker:Lcom/adapty/internal/utils/ProfileStateChangeChecker;

    return-object p0
.end method

.method public static final synthetic access$syncCrossPlacementInfoOnProfileChange(Lcom/adapty/internal/domain/AuthInteractor;Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/domain/AuthInteractor;->syncCrossPlacementInfoOnProfileChange(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final createProfileIfNeeded(LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$1;

    iget v1, v0, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$1;-><init>(Lcom/adapty/internal/domain/AuthInteractor;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/domain/AuthInteractor;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/AuthInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getUnsyncedAuthData()Lkotlin/Pair;

    move-result-object p1

    iget-object v2, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/internal/domain/models/IdentityParams;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_4

    :cond_3
    if-nez p1, :cond_4

    sget-object p1, Lcom/adapty/internal/domain/models/ProfileRequestResult$ProfileIdSame;->INSTANCE:Lcom/adapty/internal/domain/models/ProfileRequestResult$ProfileIdSame;

    new-instance v0, LfK;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object v0

    :cond_4
    iget-object p1, p0, Lcom/adapty/internal/domain/AuthInteractor;->authSemaphore:LaQ1;

    iput-object p0, v0, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$1;->label:I

    check-cast p1, LdQ1;

    invoke-virtual {p1, v0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    :cond_5
    move-object v0, p0

    :goto_1
    iget-object p1, v0, Lcom/adapty/internal/domain/AuthInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getUnsyncedAuthData()Lkotlin/Pair;

    move-result-object p1

    iget-object v1, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/internal/domain/models/IdentityParams;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_7

    :cond_6
    if-nez p1, :cond_7

    iget-object p1, v0, Lcom/adapty/internal/domain/AuthInteractor;->authSemaphore:LaQ1;

    check-cast p1, LdQ1;

    invoke-virtual {p1}, LdQ1;->c()V

    sget-object p1, Lcom/adapty/internal/domain/models/ProfileRequestResult$ProfileIdSame;->INSTANCE:Lcom/adapty/internal/domain/models/ProfileRequestResult$ProfileIdSame;

    new-instance v0, LfK;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object v0

    :cond_7
    invoke-virtual {v0, v3}, Lcom/adapty/internal/domain/AuthInteractor;->createInstallationMeta(Z)Ly90;

    move-result-object v1

    new-instance v2, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$$inlined$map$1;

    invoke-direct {v2, v1, v0, p1}, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/domain/models/IdentityParams;)V

    new-instance p1, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$4;

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$4;-><init>(Lcom/adapty/internal/domain/AuthInteractor;LyF;)V

    new-instance v3, LW90;

    const/4 v4, 0x2

    invoke-direct {v3, v2, p1, v4}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    new-instance p1, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$5;

    invoke-direct {p1, v0, v1}, Lcom/adapty/internal/domain/AuthInteractor$createProfileIfNeeded$5;-><init>(Lcom/adapty/internal/domain/AuthInteractor;LyF;)V

    new-instance v0, LJ90;

    invoke-direct {v0, v3, p1}, LJ90;-><init>(Ly90;LHe0;)V

    return-object v0
.end method

.method public static synthetic runWhenAuthDataSynced$default(Lcom/adapty/internal/domain/AuthInteractor;JLte0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    const-wide/16 p1, 0x3

    :cond_0
    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_1

    const/4 p3, 0x0

    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/internal/domain/AuthInteractor;->runWhenAuthDataSynced(JLte0;Lkotlin/jvm/functions/Function1;)Ly90;

    move-result-object p0

    return-object p0
.end method

.method private final syncCrossPlacementInfoOnProfileChange(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;

    iget v1, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;-><init>(Lcom/adapty/internal/domain/AuthInteractor;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object p2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->L$1:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v2, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/internal/domain/AuthInteractor;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_0
    iget-object p2, p0, Lcom/adapty/internal/domain/AuthInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    invoke-virtual {p2, p1}, Lcom/adapty/internal/data/cloud/CloudRepository;->getCrossPlacementInfo(Ljava/lang/String;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p1

    :catchall_0
    iput-object p0, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->L$1:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->label:I

    const-wide/16 v4, 0x1f4

    invoke-static {v4, v5, v0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v2, p0

    :goto_1
    const/4 p2, 0x0

    iput-object p2, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->label:I

    invoke-direct {v2, p1, v0}, Lcom/adapty/internal/domain/AuthInteractor;->syncCrossPlacementInfoOnProfileChange(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    return-object p1
.end method


# virtual methods
.method public final activateOrIdentify()Ly90;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/AuthInteractor;->lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

    invoke-virtual {v0}, Lcom/adapty/internal/utils/LifecycleManager;->onActivateAllowed()Ly90;

    move-result-object v0

    new-instance v1, Lcom/adapty/internal/domain/AuthInteractor$activateOrIdentify$1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lcom/adapty/internal/domain/AuthInteractor$activateOrIdentify$1;-><init>(Lcom/adapty/internal/domain/AuthInteractor;LyF;)V

    invoke-static {v0, v1}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object v3

    const/4 v7, 0x2

    const/4 v8, 0x0

    const-wide/16 v4, 0x3

    const/4 v6, 0x0

    invoke-static/range {v3 .. v8}, Lcom/adapty/internal/utils/UtilsKt;->retryIfNecessary$default(Ly90;JLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object v0

    return-object v0
.end method

.method public final clearDataOnLogout()V
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/domain/AuthInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->clearOnLogout()V

    return-void
.end method

.method public final createInstallationMeta(Z)Ly90;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/AuthInteractor;->adIdRetriever:Lcom/adapty/internal/utils/AdIdRetriever;

    invoke-virtual {v0}, Lcom/adapty/internal/utils/AdIdRetriever;->getAdIdIfAvailable()Ly90;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/domain/AuthInteractor;->storeCountryRetriever:Lcom/adapty/internal/utils/StoreCountryRetriever;

    const/4 v2, 0x1

    xor-int/2addr p1, v2

    invoke-virtual {v1, p1}, Lcom/adapty/internal/utils/StoreCountryRetriever;->getStoreCountryIfAvailable(Z)Ly90;

    move-result-object p1

    iget-object v1, p0, Lcom/adapty/internal/domain/AuthInteractor;->appSetIdRetriever:Lcom/adapty/internal/utils/AppSetIdRetriever;

    invoke-virtual {v1}, Lcom/adapty/internal/utils/AppSetIdRetriever;->getAppSetIdIfAvailable()Ly90;

    move-result-object v1

    new-instance v3, Lcom/adapty/internal/domain/AuthInteractor$createInstallationMeta$1;

    const/4 v4, 0x0

    invoke-direct {v3, p0, v4}, Lcom/adapty/internal/domain/AuthInteractor$createInstallationMeta$1;-><init>(Lcom/adapty/internal/domain/AuthInteractor;LyF;)V

    const/4 v4, 0x3

    new-array v4, v4, [Ly90;

    const/4 v5, 0x0

    aput-object v0, v4, v5

    aput-object p1, v4, v2

    const/4 p1, 0x2

    aput-object v1, v4, p1

    new-instance p1, LW90;

    invoke-direct {p1, v4, v3}, LW90;-><init>([Ly90;LIe0;)V

    return-object p1
.end method

.method public final getCustomerUserId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/domain/AuthInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getCustomerUserId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final handleAppKey(Ljava/lang/String;)V
    .locals 3

    const-string v0, "appKey"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/domain/AuthInteractor;->hashingHelper:Lcom/adapty/internal/utils/HashingHelper;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/utils/HashingHelper;->sha256(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lcom/adapty/internal/domain/AuthInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getAppKey()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/adapty/internal/domain/AuthInteractor;->hashingHelper:Lcom/adapty/internal/utils/HashingHelper;

    invoke-virtual {v1, v0}, Lcom/adapty/internal/utils/HashingHelper;->sha256(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/adapty/internal/domain/AuthInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->clearOnAppKeyChanged()V

    :cond_1
    :goto_0
    sget-object v0, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    iget v2, v1, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {v0, v2}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v2

    if-eqz v2, :cond_2

    const-string v2, "changing apiKeyHash = "

    invoke-static {v2, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {v1, v2, v0}, LLz;->t(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V

    :cond_2
    iget-object v0, p0, Lcom/adapty/internal/domain/AuthInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->saveAppKey(Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public final prepareAuthDataToSync(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/domain/AuthInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->prepareProfileIdToSync()V

    iget-object v0, p0, Lcom/adapty/internal/domain/AuthInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    sget-object v1, Lcom/adapty/internal/domain/models/IdentityParams;->Companion:Lcom/adapty/internal/domain/models/IdentityParams$Companion;

    invoke-virtual {v1, p1, p2}, Lcom/adapty/internal/domain/models/IdentityParams$Companion;->from(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/domain/models/IdentityParams;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->prepareIdentityParamsToSync(Lcom/adapty/internal/domain/models/IdentityParams;)V

    return-void
.end method

.method public final runWhenAuthDataSynced(JLte0;Lkotlin/jvm/functions/Function1;)Ly90;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(J",
            "Lte0;",
            "Lkotlin/jvm/functions/Function1;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "call"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/domain/AuthInteractor;->lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

    invoke-virtual {v0}, Lcom/adapty/internal/utils/LifecycleManager;->onActivateAllowed()Ly90;

    move-result-object v0

    new-instance v1, Lcom/adapty/internal/domain/AuthInteractor$runWhenAuthDataSynced$1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lcom/adapty/internal/domain/AuthInteractor$runWhenAuthDataSynced$1;-><init>(Lcom/adapty/internal/domain/AuthInteractor;LyF;)V

    invoke-static {v0, v1}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object v0

    new-instance v1, Lcom/adapty/internal/domain/AuthInteractor$runWhenAuthDataSynced$2;

    invoke-direct {v1, p3, v2}, Lcom/adapty/internal/domain/AuthInteractor$runWhenAuthDataSynced$2;-><init>(Lte0;LyF;)V

    new-instance v3, LJ90;

    invoke-direct {v3, v0, v1}, LJ90;-><init>(Ly90;LHe0;)V

    new-instance v0, Lcom/adapty/internal/domain/AuthInteractor$runWhenAuthDataSynced$3;

    invoke-direct {v0, p3, p4, v2}, Lcom/adapty/internal/domain/AuthInteractor$runWhenAuthDataSynced$3;-><init>(Lte0;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v3, v0}, LC90;->T(Ly90;Lkotlin/jvm/functions/Function2;)LIv;

    move-result-object v4

    const/4 v8, 0x2

    const/4 v9, 0x0

    const/4 v7, 0x0

    move-wide v5, p1

    invoke-static/range {v4 .. v9}, Lcom/adapty/internal/utils/UtilsKt;->retryIfNecessary$default(Ly90;JLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object p1

    return-object p1
.end method
