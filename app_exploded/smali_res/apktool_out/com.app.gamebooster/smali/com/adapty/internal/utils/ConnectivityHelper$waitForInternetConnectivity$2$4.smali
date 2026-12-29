.class final Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$4;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/utils/ConnectivityHelper;->waitForInternetConnectivity(LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u00022\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "LTi2;",
        "invoke",
        "(Ljava/lang/Throwable;)V",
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
.field final synthetic $callback:Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;

.field final synthetic $isResumed:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final synthetic this$0:Lcom/adapty/internal/utils/ConnectivityHelper;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/adapty/internal/utils/ConnectivityHelper;Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$4;->$isResumed:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p2, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$4;->this$0:Lcom/adapty/internal/utils/ConnectivityHelper;

    iput-object p3, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$4;->$callback:Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$4;->invoke(Ljava/lang/Throwable;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 2

    .line 2
    iget-object p1, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$4;->$isResumed:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$4;->this$0:Lcom/adapty/internal/utils/ConnectivityHelper;

    invoke-static {p1}, Lcom/adapty/internal/utils/ConnectivityHelper;->access$getConnectivityManager$p(Lcom/adapty/internal/utils/ConnectivityHelper;)Landroid/net/ConnectivityManager;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$4;->$callback:Lcom/adapty/internal/utils/ConnectivityHelper$waitForInternetConnectivity$2$callback$1;

    invoke-static {p1, v0, v1}, Lcom/adapty/internal/utils/ConnectivityHelper;->access$unregisterNetworkCallbackQuietly(Lcom/adapty/internal/utils/ConnectivityHelper;Landroid/net/ConnectivityManager;Landroid/net/ConnectivityManager$NetworkCallback;)V

    :cond_0
    return-void
.end method
