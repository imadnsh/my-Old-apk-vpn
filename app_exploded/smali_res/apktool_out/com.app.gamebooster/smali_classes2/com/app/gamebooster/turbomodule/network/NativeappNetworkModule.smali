.class public final Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;
.super Lcom/app/gamebooster/turbomodule/NativeappNetworkSpec;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 \'2\u00020\u0001:\u0001(B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0010J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&\u00a8\u0006)"
    }
    d2 = {
        "Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;",
        "Lcom/app/gamebooster/turbomodule/NativeappNetworkSpec;",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "LIU;",
        "dispatchers",
        "<init>",
        "(Lcom/facebook/react/bridge/ReactApplicationContext;LIU;)V",
        "",
        "type",
        "LTi2;",
        "emitNetworkTypeChanged",
        "(I)V",
        "Lcom/facebook/react/bridge/Promise;",
        "promise",
        "getNetworkType",
        "(Lcom/facebook/react/bridge/Promise;)V",
        "isIPV6NetworkSupported",
        "",
        "dnsServer",
        "dnsUdpTester",
        "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V",
        "endpoints",
        "setWSEndpoints",
        "(Ljava/lang/String;)V",
        "isNetworkConnectedAndroid",
        "getWifiInfoAndroid",
        "invalidate",
        "()V",
        "LIU;",
        "LSG;",
        "scope",
        "LSG;",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "canEmitNetworkTypeChanged",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "LKi2;",
        "underlyingNetworkMonitor",
        "LKi2;",
        "Companion",
        "M51",
        "app_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:LM51;

.field private static final DNS_PROBE_TIMEOUT_MS:I = 0x1b58

.field public static final NAME:Ljava/lang/String; = "NativeappNetwork"


# instance fields
.field private final canEmitNetworkTypeChanged:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final dispatchers:LIU;

.field private final scope:LSG;

.field private final underlyingNetworkMonitor:LKi2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LM51;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->Companion:LM51;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;LIU;)V
    .locals 2

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatchers"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeappNetworkSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object p2, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->dispatchers:LIU;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p2

    new-instance v0, LOG;

    const-string v1, "NativeappNetwork"

    invoke-direct {v0, v1}, LOG;-><init>(Ljava/lang/String;)V

    invoke-static {p2, v0}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p2

    invoke-static {p2}, LZI;->b(LHG;)LuF;

    move-result-object p2

    iput-object p2, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->scope:LSG;

    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x1

    invoke-direct {p2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p2, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->canEmitNetworkTypeChanged:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p2, LKi2;

    new-instance v0, LjV0;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, LjV0;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p2, p1, v0}, LKi2;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LjV0;)V

    iput-object p2, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->underlyingNetworkMonitor:LKi2;

    invoke-virtual {p1, p2}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    const-class v0, Landroid/net/ConnectivityManager;

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/net/ConnectivityManager;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, LW4;

    const/4 v1, 0x4

    invoke-direct {v0, p2, v1}, LW4;-><init>(Ljava/lang/Object;I)V

    :try_start_0
    new-instance v1, Landroid/net/NetworkRequest$Builder;

    invoke-direct {v1}, Landroid/net/NetworkRequest$Builder;-><init>()V

    invoke-virtual {v1}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Landroid/net/ConnectivityManager;->registerNetworkCallback(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V

    iput-object v0, p2, LKi2;->e:LW4;
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_0
    return-void
.end method

.method public static synthetic a(Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;I)LTi2;
    .locals 0

    invoke-static {p0, p1}, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->underlyingNetworkMonitor$lambda$0(Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;I)LTi2;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getReactApplicationContext(Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;)Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 0

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p0

    return-object p0
.end method

.method private final emitNetworkTypeChanged(I)V
    .locals 2

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->canEmitNetworkTypeChanged:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/facebook/react/bridge/BaseJavaModule;->mEventEmitterCallback:Lcom/facebook/react/bridge/CxxCallbackImpl;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "type"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-virtual {p0, v0}, Lcom/app/gamebooster/turbomodule/NativeappNetworkSpec;->emitOnNetworkTypeChanged(Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private static final getNetworkType$lambda$2(ILcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 1

    const-string v0, "$this$ok"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final getWifiInfoAndroid$lambda$4(LYs2;Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 2

    const-string v0, "$this$ok"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "level"

    iget v1, p0, LYs2;->a:I

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "rssi"

    iget v1, p0, LYs2;->b:I

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v0, "percent"

    iget p0, p0, LYs2;->c:I

    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final isNetworkConnectedAndroid$lambda$3(ZLcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 1

    const-string v0, "$this$ok"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final underlyingNetworkMonitor$lambda$0(Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;I)LTi2;
    .locals 0

    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->emitNetworkTypeChanged(I)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public dnsUdpTester(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    const-string v0, "dnsServer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->scope:LSG;

    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->dispatchers:LIU;

    check-cast v1, LSN;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LJU;->a:LAP;

    sget-object v1, LIO;->b:LIO;

    new-instance v2, LN51;

    const/4 v3, 0x0

    invoke-direct {v2, p1, p2, v3}, LN51;-><init>(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;LyF;)V

    const/4 p1, 0x2

    invoke-static {v0, v1, v3, v2, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public getNetworkType(Lcom/facebook/react/bridge/Promise;)V
    .locals 5

    const-string v0, "createMap(...)"

    const-string v1, "promise"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    invoke-static {v1}, LU51;->A(Landroid/content/Context;)I

    move-result v1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v2}, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->getNetworkType$lambda$2(ILcom/facebook/react/bridge/WritableMap;)LTi2;

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_0

    const-string v1, "Failed to read network type."

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "code"

    const-string v4, "NETWORK_TYPE_UNAVAILABLE"

    invoke-static {v2, v0, v3, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "message"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "error"

    invoke-interface {v2, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public getWifiInfoAndroid(Lcom/facebook/react/bridge/Promise;)V
    .locals 8

    const-string v0, "error"

    const-string v1, "message"

    const-string v2, "code"

    const-string v3, "createMap(...)"

    const-string v4, "promise"

    invoke-static {p1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v4

    invoke-virtual {v4}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v4

    if-nez v4, :cond_0

    const/4 v4, 0x0

    goto :goto_0

    :cond_0
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1f

    if-lt v5, v6, :cond_1

    sget-object v4, LZI;->c:LYs2;

    goto :goto_0

    :cond_1
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    const-string v5, "wifi"

    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type android.net.wifi.WifiManager"

    invoke-static {v4, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Landroid/net/wifi/WifiManager;

    invoke-virtual {v4}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v4

    invoke-virtual {v4}, Landroid/net/wifi/WifiInfo;->getRssi()I

    move-result v4

    const/16 v5, 0x14

    invoke-static {v4, v5}, Landroid/net/wifi/WifiManager;->calculateSignalLevel(II)I

    move-result v5

    new-instance v6, LYs2;

    mul-int/lit8 v7, v5, 0x5

    invoke-direct {v6, v5, v4, v7}, LYs2;-><init>(III)V

    move-object v4, v6

    :goto_0
    if-nez v4, :cond_2

    const-string v4, "WIFI_INFO_UNAVAILABLE"

    const-string v5, "Wi-Fi info is not available (no association or permission)."

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v6

    invoke-static {v6, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v7

    invoke-interface {v7, v2, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v7, v1, v5}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v6, v0, v7}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p1, v6}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception v4

    goto :goto_1

    :cond_2
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v5

    invoke-static {v5, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4, v5}, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->getWifiInfoAndroid$lambda$4(LYs2;Lcom/facebook/react/bridge/WritableMap;)LTi2;

    invoke-interface {p1, v5}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :goto_1
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_3

    const-string v4, "Failed to read Wi-Fi info."

    :cond_3
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v5

    const-string v6, "WIFI_INFO_READ_FAILED"

    invoke-static {v5, v3, v2, v6}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {v2, v1, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v5, v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p1, v5}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public invalidate()V
    .locals 4

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->canEmitNetworkTypeChanged:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->underlyingNetworkMonitor:LKi2;

    iget-object v1, v0, LKi2;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v1, v0}, Lcom/facebook/react/bridge/ReactContext;->removeLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    iget-object v1, v0, LKi2;->c:Landroid/os/Handler;

    iget-object v2, v0, LKi2;->d:LeA1;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v1, v0, LKi2;->e:LW4;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iput-object v2, v0, LKi2;->e:LW4;

    iget-object v0, v0, LKi2;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-class v3, Landroid/net/ConnectivityManager;

    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/net/ConnectivityManager;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    :try_start_0
    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_0
    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->scope:LSG;

    invoke-static {v0, v2}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->invalidate()V

    return-void
.end method

.method public isIPV6NetworkSupported(Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    const-string v0, "promise"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->scope:LSG;

    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->dispatchers:LIU;

    check-cast v1, LSN;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LJU;->a:LAP;

    sget-object v1, LIO;->b:LIO;

    new-instance v2, LO51;

    const/4 v3, 0x0

    invoke-direct {v2, p0, p1, v3}, LO51;-><init>(Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;Lcom/facebook/react/bridge/Promise;LyF;)V

    const/4 p1, 0x2

    invoke-static {v0, v1, v3, v2, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public isNetworkConnectedAndroid(Lcom/facebook/react/bridge/Promise;)V
    .locals 5

    const-string v0, "createMap(...)"

    const-string v1, "promise"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    const-string v3, "connectivity"

    invoke-virtual {v1, v3}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    check-cast v1, Landroid/net/ConnectivityManager;

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    move-result-object v3

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v1, v3}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v2

    :goto_1
    const/4 v1, 0x0

    if-nez v2, :cond_3

    goto :goto_2

    :cond_3
    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v4

    if-nez v4, :cond_4

    const/4 v4, 0x3

    invoke-virtual {v2, v4}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v4

    if-nez v4, :cond_4

    invoke-virtual {v2, v1}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v2

    if-eqz v2, :cond_5

    :cond_4
    move v1, v3

    :cond_5
    :goto_2
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v2}, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->isNetworkConnectedAndroid$lambda$3(ZLcom/facebook/react/bridge/WritableMap;)LTi2;

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_6

    const-string v1, "Failed to determine connectivity status."

    :cond_6
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "code"

    const-string v4, "NETWORK_CONNECTIVITY_UNAVAILABLE"

    invoke-static {v2, v0, v3, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "message"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "error"

    invoke-interface {v2, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public setWSEndpoints(Ljava/lang/String;)V
    .locals 1

    const-string v0, "endpoints"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->setWSEndpoints(Ljava/lang/String;)V

    return-void
.end method
