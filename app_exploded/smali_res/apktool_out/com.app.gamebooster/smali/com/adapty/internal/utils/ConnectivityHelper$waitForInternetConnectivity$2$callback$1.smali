.class public final Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/utils/ConnectivityHelper;->waitForInternetConnectivity(LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "com/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1",
        "Landroid/net/ConnectivityManager$NetworkCallback;",
        "Landroid/net/Network;",
        "network",
        "LTi2;",
        "onAvailable",
        "(Landroid/net/Network;)V",
        "Landroid/net/NetworkCapabilities;",
        "networkCapabilities",
        "onCapabilitiesChanged",
        "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V",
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
.field final synthetic $continuation:Llu;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Llu;"
        }
    .end annotation
.end field

.field final synthetic $isResumed:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final synthetic this$0:Lcom/adapty/internal/utils/ConnectivityHelper;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/adapty/internal/utils/ConnectivityHelper;Llu;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/atomic/AtomicBoolean;",
            "Lcom/adapty/internal/utils/ConnectivityHelper;",
            "Llu;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;->$isResumed:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p2, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;->this$0:Lcom/adapty/internal/utils/ConnectivityHelper;

    iput-object p3, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;->$continuation:Llu;

    invoke-direct {p0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public onAvailable(Landroid/net/Network;)V
    .locals 2

    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;->$isResumed:Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v0, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;->this$0:Lcom/adapty/internal/utils/ConnectivityHelper;

    iget-object v1, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;->$continuation:Llu;

    invoke-static {p1, v0, v1, p0}, Lcom/adapty/internal/utils/ConnectivityHelper;->access$waitForInternetConnectivity$lambda$3$onNetworkAvailable(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/adapty/internal/utils/ConnectivityHelper;Llu;Landroid/net/ConnectivityManager$NetworkCallback;)V

    return-void
.end method

.method public onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V
    .locals 1

    const-string v0, "network"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "networkCapabilities"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;->this$0:Lcom/adapty/internal/utils/ConnectivityHelper;

    invoke-static {p1, p2}, Lcom/adapty/internal/utils/ConnectivityHelper;->access$isInternetAvailable(Lcom/adapty/internal/utils/ConnectivityHelper;Landroid/net/NetworkCapabilities;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;->$isResumed:Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object p2, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;->this$0:Lcom/adapty/internal/utils/ConnectivityHelper;

    iget-object v0, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;->$continuation:Llu;

    invoke-static {p1, p2, v0, p0}, Lcom/adapty/internal/utils/ConnectivityHelper;->access$waitForInternetConnectivity$lambda$3$onNetworkAvailable(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/adapty/internal/utils/ConnectivityHelper;Llu;Landroid/net/ConnectivityManager$NetworkCallback;)V

    :cond_0
    return-void
.end method
