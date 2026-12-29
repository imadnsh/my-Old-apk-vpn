.class public final Lcom/adapty/internal/utils/StoreCountryRetriever;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001b\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000cR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/adapty/internal/utils/StoreCountryRetriever;",
        "",
        "Lcom/adapty/internal/data/cloud/StoreManager;",
        "storeManager",
        "<init>",
        "(Lcom/adapty/internal/data/cloud/StoreManager;)V",
        "",
        "forceUpdate",
        "Ly90;",
        "",
        "getStoreCountryIfAvailable",
        "(Z)Ly90;",
        "Lcom/adapty/internal/data/cloud/StoreManager;",
        "LaQ1;",
        "semaphore",
        "LaQ1;",
        "cachedStoreCountry",
        "Ljava/lang/String;",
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
.field private volatile cachedStoreCountry:Ljava/lang/String;

.field private final semaphore:LaQ1;

.field private final storeManager:Lcom/adapty/internal/data/cloud/StoreManager;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cloud/StoreManager;)V
    .locals 1

    const-string v0, "storeManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    sget p1, LfQ1;->a:I

    new-instance p1, LeQ1;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, LdQ1;-><init>(I)V

    iput-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever;->semaphore:LaQ1;

    new-instance p1, Lcom/adapty/internal/utils/StoreCountryRetriever$1;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, Lcom/adapty/internal/utils/StoreCountryRetriever$1;-><init>(Lcom/adapty/internal/utils/StoreCountryRetriever;LyF;)V

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    return-void
.end method

.method public static final synthetic access$getCachedStoreCountry$p(Lcom/adapty/internal/utils/StoreCountryRetriever;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/StoreCountryRetriever;->cachedStoreCountry:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getSemaphore$p(Lcom/adapty/internal/utils/StoreCountryRetriever;)LaQ1;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/StoreCountryRetriever;->semaphore:LaQ1;

    return-object p0
.end method

.method public static final synthetic access$getStoreManager$p(Lcom/adapty/internal/utils/StoreCountryRetriever;)Lcom/adapty/internal/data/cloud/StoreManager;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/StoreCountryRetriever;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    return-object p0
.end method

.method public static final synthetic access$setCachedStoreCountry$p(Lcom/adapty/internal/utils/StoreCountryRetriever;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/utils/StoreCountryRetriever;->cachedStoreCountry:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final getStoreCountryIfAvailable(Z)Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ly90;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, v1}, Lcom/adapty/internal/utils/StoreCountryRetriever$getStoreCountryIfAvailable$1;-><init>(ZLcom/adapty/internal/utils/StoreCountryRetriever;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method
