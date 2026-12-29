.class public final Lcom/adapty/internal/utils/AdIdRetriever;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0013\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adapty/internal/utils/AdIdRetriever;",
        "",
        "",
        "disabled",
        "Landroid/content/Context;",
        "appContext",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "<init>",
        "(ZLandroid/content/Context;Lcom/adapty/internal/data/cache/CacheRepository;)V",
        "Ly90;",
        "",
        "getAdIdIfAvailable",
        "()Ly90;",
        "Z",
        "Landroid/content/Context;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "LaQ1;",
        "adIdSemaphore",
        "LaQ1;",
        "cachedAdvertisingId",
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
.field private final adIdSemaphore:LaQ1;

.field private final appContext:Landroid/content/Context;

.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private volatile cachedAdvertisingId:Ljava/lang/String;

.field private final disabled:Z


# direct methods
.method public constructor <init>(ZLandroid/content/Context;Lcom/adapty/internal/data/cache/CacheRepository;)V
    .locals 1

    const-string v0, "appContext"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/adapty/internal/utils/AdIdRetriever;->disabled:Z

    iput-object p2, p0, Lcom/adapty/internal/utils/AdIdRetriever;->appContext:Landroid/content/Context;

    iput-object p3, p0, Lcom/adapty/internal/utils/AdIdRetriever;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    sget p1, LfQ1;->a:I

    new-instance p1, LeQ1;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, LdQ1;-><init>(I)V

    iput-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever;->adIdSemaphore:LaQ1;

    new-instance p1, Lcom/adapty/internal/utils/AdIdRetriever$1;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lcom/adapty/internal/utils/AdIdRetriever$1;-><init>(Lcom/adapty/internal/utils/AdIdRetriever;LyF;)V

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    return-void
.end method

.method public static final synthetic access$getAdIdSemaphore$p(Lcom/adapty/internal/utils/AdIdRetriever;)LaQ1;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/AdIdRetriever;->adIdSemaphore:LaQ1;

    return-object p0
.end method

.method public static final synthetic access$getAppContext$p(Lcom/adapty/internal/utils/AdIdRetriever;)Landroid/content/Context;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/AdIdRetriever;->appContext:Landroid/content/Context;

    return-object p0
.end method

.method public static final synthetic access$getCacheRepository$p(Lcom/adapty/internal/utils/AdIdRetriever;)Lcom/adapty/internal/data/cache/CacheRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/AdIdRetriever;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-object p0
.end method

.method public static final synthetic access$getCachedAdvertisingId$p(Lcom/adapty/internal/utils/AdIdRetriever;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/AdIdRetriever;->cachedAdvertisingId:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getDisabled$p(Lcom/adapty/internal/utils/AdIdRetriever;)Z
    .locals 0

    iget-boolean p0, p0, Lcom/adapty/internal/utils/AdIdRetriever;->disabled:Z

    return p0
.end method

.method public static final synthetic access$setCachedAdvertisingId$p(Lcom/adapty/internal/utils/AdIdRetriever;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/utils/AdIdRetriever;->cachedAdvertisingId:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final getAdIdIfAvailable()Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/adapty/internal/utils/AdIdRetriever$getAdIdIfAvailable$1;-><init>(Lcom/adapty/internal/utils/AdIdRetriever;LyF;)V

    new-instance v1, LfK;

    invoke-direct {v1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object v1
.end method
