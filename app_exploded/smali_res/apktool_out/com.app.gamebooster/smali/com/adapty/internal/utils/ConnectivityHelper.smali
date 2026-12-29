.class public final Lcom/adapty/internal/utils/ConnectivityHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0013\u0010\u0008\u001a\u00020\u0007*\u00020\u0006H\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001b\u0010\r\u001a\u00020\u000c*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u000cH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0013\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/internal/utils/ConnectivityHelper;",
        "",
        "Landroid/net/ConnectivityManager;",
        "connectivityManager",
        "<init>",
        "(Landroid/net/ConnectivityManager;)V",
        "Landroid/net/NetworkCapabilities;",
        "",
        "isInternetAvailable",
        "(Landroid/net/NetworkCapabilities;)Z",
        "Landroid/net/ConnectivityManager$NetworkCallback;",
        "callback",
        "LTi2;",
        "unregisterNetworkCallbackQuietly",
        "(Landroid/net/ConnectivityManager;Landroid/net/ConnectivityManager$NetworkCallback;)V",
        "hasInternetConnectivity",
        "()Z",
        "waitForInternetConnectivity",
        "(LyF;)Ljava/lang/Object;",
        "Landroid/net/ConnectivityManager;",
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
.field private final connectivityManager:Landroid/net/ConnectivityManager;


# direct methods
.method public constructor <init>(Landroid/net/ConnectivityManager;)V
    .locals 1

    const-string v0, "connectivityManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/utils/ConnectivityHelper;->connectivityManager:Landroid/net/ConnectivityManager;

    return-void
.end method

.method public static final synthetic access$getConnectivityManager$p(Lcom/adapty/internal/utils/ConnectivityHelper;)Landroid/net/ConnectivityManager;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/utils/ConnectivityHelper;->connectivityManager:Landroid/net/ConnectivityManager;

    return-object p0
.end method

.method public static final synthetic access$isInternetAvailable(Lcom/adapty/internal/utils/ConnectivityHelper;Landroid/net/NetworkCapabilities;)Z
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/utils/ConnectivityHelper;->isInternetAvailable(Landroid/net/NetworkCapabilities;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic access$unregisterNetworkCallbackQuietly(Lcom/adapty/internal/utils/ConnectivityHelper;Landroid/net/ConnectivityManager;Landroid/net/ConnectivityManager$NetworkCallback;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/utils/ConnectivityHelper;->unregisterNetworkCallbackQuietly(Landroid/net/ConnectivityManager;Landroid/net/ConnectivityManager$NetworkCallback;)V

    return-void
.end method

.method public static final synthetic access$waitForInternetConnectivity$lambda$3$onNetworkAvailable(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/adapty/internal/utils/ConnectivityHelper;Llu;Landroid/net/ConnectivityManager$NetworkCallback;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/internal/utils/ConnectivityHelper;->waitForInternetConnectivity$lambda$3$onNetworkAvailable(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/adapty/internal/utils/ConnectivityHelper;Llu;Landroid/net/ConnectivityManager$NetworkCallback;)V

    return-void
.end method

.method private final isInternetAvailable(Landroid/net/NetworkCapabilities;)Z
    .locals 1

    const/16 v0, 0xc

    invoke-virtual {p1, v0}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x10

    invoke-virtual {p1, v0}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method private final unregisterNetworkCallbackQuietly(Landroid/net/ConnectivityManager;Landroid/net/ConnectivityManager$NetworkCallback;)V
    .locals 0

    :try_start_0
    invoke-virtual {p1, p2}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    return-void
.end method

.method private static final waitForInternetConnectivity$lambda$3$onNetworkAvailable(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/adapty/internal/utils/ConnectivityHelper;Llu;Landroid/net/ConnectivityManager$NetworkCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/atomic/AtomicBoolean;",
            "Lcom/adapty/internal/utils/ConnectivityHelper;",
            "Llu;",
            "Landroid/net/ConnectivityManager$NetworkCallback;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result p0

    if-eqz p0, :cond_0

    iget-object p0, p1, Lcom/adapty/internal/utils/ConnectivityHelper;->connectivityManager:Landroid/net/ConnectivityManager;

    invoke-direct {p1, p0, p3}, Lcom/adapty/internal/utils/ConnectivityHelper;->unregisterNetworkCallbackQuietly(Landroid/net/ConnectivityManager;Landroid/net/ConnectivityManager$NetworkCallback;)V

    sget-object p0, LTi2;->a:LTi2;

    sget-object p1, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$onNetworkAvailable$1;->INSTANCE:Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$onNetworkAvailable$1;

    invoke-interface {p2, p0, p1}, Llu;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final hasInternetConnectivity()Z
    .locals 3

    iget-object v0, p0, Lcom/adapty/internal/utils/ConnectivityHelper;->connectivityManager:Landroid/net/ConnectivityManager;

    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/utils/ConnectivityHelper;->connectivityManager:Landroid/net/ConnectivityManager;

    invoke-virtual {v1, v0}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-direct {p0, v0}, Lcom/adapty/internal/utils/ConnectivityHelper;->isInternetAvailable(Landroid/net/NetworkCapabilities;)Z

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    return v2

    :cond_0
    return v1
.end method

.method public final waitForInternetConnectivity(LyF;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lnu;

    invoke-static {p1}, Lbv2;->y(LyF;)LyF;

    move-result-object p1

    const/4 v1, 0x1

    invoke-direct {v0, v1, p1}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    invoke-virtual {p0}, Lcom/adapty/internal/utils/ConnectivityHelper;->hasInternetConnectivity()Z

    move-result p1

    sget-object v2, LTi2;->a:LTi2;

    if-eqz p1, :cond_0

    sget-object p1, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$1;->INSTANCE:Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$1;

    invoke-virtual {v0, v2, p1}, Lnu;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x0

    invoke-direct {p1, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    new-instance v4, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;

    invoke-direct {v4, p1, p0, v0}, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;-><init>(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/adapty/internal/utils/ConnectivityHelper;Llu;)V

    new-instance v5, Landroid/net/NetworkRequest$Builder;

    invoke-direct {v5}, Landroid/net/NetworkRequest$Builder;-><init>()V

    const/16 v6, 0xc

    invoke-virtual {v5, v6}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    move-result-object v5

    const/16 v6, 0x10

    invoke-virtual {v5, v6}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    move-result-object v5

    invoke-virtual {v5}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    move-result-object v5

    :try_start_0
    invoke-static {p0}, Lcom/adapty/internal/utils/ConnectivityHelper;->access$getConnectivityManager$p(Lcom/adapty/internal/utils/ConnectivityHelper;)Landroid/net/ConnectivityManager;

    move-result-object v6

    invoke-virtual {v6, v5, v4}, Landroid/net/ConnectivityManager;->registerNetworkCallback(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v5, v2

    goto :goto_0

    :catchall_0
    move-exception v5

    invoke-static {v5}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v5

    :goto_0
    invoke-static {v5}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v5

    if-eqz v5, :cond_1

    invoke-virtual {p1, v3, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result p1

    if-eqz p1, :cond_2

    sget-object p1, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$3$1;->INSTANCE:Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$3$1;

    invoke-virtual {v0, v2, p1}, Lnu;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    goto :goto_1

    :cond_1
    new-instance v1, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$4;

    invoke-direct {v1, p1, p0, v4}, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$4;-><init>(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/adapty/internal/utils/ConnectivityHelper;Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;)V

    invoke-virtual {v0, v1}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    :cond_2
    :goto_1
    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LTG;->a:LTG;

    if-ne p1, v0, :cond_3

    return-object p1

    :cond_3
    return-object v2
.end method
