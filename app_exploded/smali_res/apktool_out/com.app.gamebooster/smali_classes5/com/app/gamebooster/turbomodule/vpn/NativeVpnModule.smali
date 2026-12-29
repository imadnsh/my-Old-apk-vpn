.class public final Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;
.super Lcom/app/gamebooster/turbomodule/NativeVpnSpec;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\nJ\u0017\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;",
        "Lcom/app/gamebooster/turbomodule/NativeVpnSpec;",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "LOq2;",
        "sessionRepository",
        "<init>",
        "(Lcom/facebook/react/bridge/ReactApplicationContext;LOq2;)V",
        "LTi2;",
        "startSoftrouterService",
        "()V",
        "Lcom/facebook/react/bridge/ReadableMap;",
        "options",
        "Lcom/facebook/react/bridge/Promise;",
        "promise",
        "prepareVpn",
        "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V",
        "disconnectVpn",
        "stopOptimizationEngine",
        "(Lcom/facebook/react/bridge/Promise;)V",
        "invalidate",
        "LOq2;",
        "LL4;",
        "activityResultDispatcher",
        "LL4;",
        "Lcom/facebook/react/bridge/ActivityEventListener;",
        "activityEventListener",
        "Lcom/facebook/react/bridge/ActivityEventListener;",
        "Companion",
        "Q61",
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

.field public static final Companion:LQ61;

.field public static final NAME:Ljava/lang/String; = "NativeVpn"

.field private static final TAG:Ljava/lang/String; = "NativeVpnModule"

.field private static final VPN_PERMISSION_REQUEST_CODE:I

.field private static instance:Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;


# instance fields
.field private final activityEventListener:Lcom/facebook/react/bridge/ActivityEventListener;

.field private final activityResultDispatcher:LL4;

.field private final sessionRepository:LOq2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LQ61;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    sget-object v0, LL4;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    sget-object v0, LL4;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    move-result v0

    sput v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->VPN_PERMISSION_REQUEST_CODE:I

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;LOq2;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeVpnSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object p2, p0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->sessionRepository:LOq2;

    new-instance p2, LL4;

    invoke-direct {p2}, LL4;-><init>()V

    iput-object p2, p0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->activityResultDispatcher:LL4;

    new-instance p2, Lmq;

    const/4 v0, 0x2

    invoke-direct {p2, p0, v0}, Lmq;-><init>(Lcom/facebook/react/bridge/ReactContextBaseJavaModule;I)V

    iput-object p2, p0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->activityEventListener:Lcom/facebook/react/bridge/ActivityEventListener;

    sput-object p0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->instance:Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;

    invoke-virtual {p1, p2}, Lcom/facebook/react/bridge/ReactContext;->addActivityEventListener(Lcom/facebook/react/bridge/ActivityEventListener;)V

    return-void
.end method

.method public static synthetic a(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/Promise;ILandroid/content/Intent;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->prepareVpn$lambda$2(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/Promise;ILandroid/content/Intent;)V

    return-void
.end method

.method public static final synthetic access$emitOnVpnAnalysisOutcome(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeVpnSpec;->emitOnVpnAnalysisOutcome(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$emitOnVpnAnalysisProgress(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeVpnSpec;->emitOnVpnAnalysisProgress(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$emitOnVpnPrepare(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeVpnSpec;->emitOnVpnPrepare(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$emitOnVpnStatus(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeVpnSpec;->emitOnVpnStatus(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$getActivityResultDispatcher$p(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;)LL4;
    .locals 0

    iget-object p0, p0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->activityResultDispatcher:LL4;

    return-object p0
.end method

.method public static final synthetic access$getInstance$cp()Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;
    .locals 1

    sget-object v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->instance:Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;

    return-object v0
.end method

.method public static final emitAnalysisOutcome(Ljava/lang/String;Lhy1;)V
    .locals 1

    sget-object v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0, p1}, LQ61;->a(Ljava/lang/String;Lhy1;)V

    return-void
.end method

.method public static final emitAnalysisProgress(Lgq2;)V
    .locals 1

    sget-object v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, LQ61;->b(Lgq2;)V

    return-void
.end method

.method public static final emitVpnPrepareStatus(LPq2;)V
    .locals 1

    sget-object v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, LQ61;->c(LPq2;)V

    return-void
.end method

.method public static final emitVpnStatus(LPq2;)V
    .locals 1

    sget-object v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, LQ61;->d(LPq2;)V

    return-void
.end method

.method private static final prepareVpn$lambda$2(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/Promise;ILandroid/content/Intent;)V
    .locals 1

    const/4 p3, -0x1

    const-string v0, "createMap(...)"

    if-ne p2, p3, :cond_0

    sget-object p2, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    sget-object p3, LPq2;->b:LPq2;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p3}, LQ61;->c(LPq2;)V

    invoke-direct {p0}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->startSoftrouterService()V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p0

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->prepareVpn$lambda$2$lambda$0(Lcom/facebook/react/bridge/WritableMap;)LTi2;

    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    sget-object p0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    sget-object p2, LPq2;->c:LPq2;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LQ61;->c(LPq2;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p0

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->prepareVpn$lambda$2$lambda$1(Lcom/facebook/react/bridge/WritableMap;)LTi2;

    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method private static final prepareVpn$lambda$2$lambda$0(Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 2

    const-string v0, "$this$ok"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LPq2;->b:LPq2;

    const-string v0, "started"

    const-string v1, "status"

    invoke-interface {p0, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final prepareVpn$lambda$2$lambda$1(Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 2

    const-string v0, "$this$ok"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LPq2;->b:LPq2;

    const-string v0, "cancelled"

    const-string v1, "status"

    invoke-interface {p0, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final prepareVpn$lambda$3(Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 2

    const-string v0, "$this$ok"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LPq2;->b:LPq2;

    const-string v0, "started"

    const-string v1, "status"

    invoke-interface {p0, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private final startSoftrouterService()V
    .locals 4

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->sessionRepository:LOq2;

    iget-object v0, v0, LOq2;->a:Lmq2;

    if-nez v0, :cond_0

    const-string v0, "NativeVpnModule"

    const-string v1, "No prepared session; not starting the VPN service."

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    sget v1, Lcom/app/gamebooster/SoftrouterService;->j:I

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v1

    if-eqz v1, :cond_1

    new-instance v2, Landroid/content/Intent;

    const-class v3, Lcom/app/gamebooster/SoftrouterService;

    invoke-direct {v2, v1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v3, "com.app.gamebooster.START"

    invoke-virtual {v2, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string v3, "com.app.gamebooster.SESSION_CONFIG"

    invoke-virtual {v2, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    invoke-virtual {v1, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    :cond_1
    return-void
.end method

.method private static final stopOptimizationEngine$lambda$4(Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 2

    const-string v0, "$this$ok"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    const/4 v1, 0x1

    invoke-interface {p0, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public disconnectVpn()V
    .locals 1

    sget v0, Lcom/app/gamebooster/SoftrouterService;->j:I

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-static {v0}, Lsh0;->X(Landroid/content/Context;)V

    return-void
.end method

.method public invalidate()V
    .locals 2

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->activityResultDispatcher:LL4;

    sget v1, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->VPN_PERMISSION_REQUEST_CODE:I

    invoke-virtual {v0, v1}, LL4;->b(I)V

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    iget-object v1, p0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->activityEventListener:Lcom/facebook/react/bridge/ActivityEventListener;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->removeActivityEventListener(Lcom/facebook/react/bridge/ActivityEventListener;)V

    sget-object v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->instance:Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;

    if-ne v0, p0, :cond_0

    const/4 v0, 0x0

    sput-object v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->instance:Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;

    :cond_0
    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->invalidate()V

    return-void
.end method

.method public prepareVpn(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 46

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    const-string v3, "options"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "promise"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v13, "tcpRoutes"

    const-string v14, "udpRoutes"

    const-string v4, "finalServer"

    const-string v5, "regionId"

    const-string v6, "continent"

    const-string v7, "pingType"

    const-string v8, "pingExperiments"

    const-string v9, "pingPackets"

    const-string v10, "simultaneousPing"

    const-string v11, "appId"

    const-string v12, "rateLimitPercent"

    filled-new-array/range {v4 .. v14}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    const-string v4, "launcherRulesEnabled"

    const-string v5, "allowMultiBridgeRoute"

    filled-new-array {v4, v5}, [Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    const-string v7, "dnsServers"

    invoke-static {v7}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    check-cast v3, Ljava/util/Collection;

    check-cast v6, Ljava/lang/Iterable;

    invoke-static {v6, v3}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v3

    check-cast v8, Ljava/lang/Iterable;

    invoke-static {v8, v3}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v3

    const-string v6, "packages"

    invoke-static {v6}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    check-cast v8, Ljava/lang/Iterable;

    invoke-static {v8, v3}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    const-string v9, "error"

    const-string v10, "message"

    const-string v11, "code"

    const-string v12, "createMap(...)"

    if-eqz v8, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-interface {v0, v8}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_1

    invoke-interface {v0, v8}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Missing required option: "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "."

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "VPN_PREPARE_INVALID_OPTIONS"

    invoke-static {v3, v12, v11, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    invoke-interface {v4, v10, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v3, v9, v4}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_2
    const-string v3, "finalServer"

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v13

    const-string v3, "regionId"

    move-wide v15, v13

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v13

    const-string v3, "continent"

    move-wide/from16 v17, v13

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v13

    const-string v3, "pingType"

    move-wide/from16 v19, v13

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v13

    const-string v3, "pingExperiments"

    move-wide/from16 v21, v13

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v13

    const-string v3, "pingPackets"

    move-wide/from16 v23, v13

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v13

    const-string v3, "simultaneousPing"

    move-wide/from16 v25, v13

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v13

    const-string v3, "appId"

    move-wide/from16 v27, v13

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v13

    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v3

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, v7}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v39

    invoke-static/range {v39 .. v39}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v40

    const-string v4, "rateLimitPercent"

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v6

    invoke-interface {v0, v5}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v42

    const-string v4, "tcpRoutes"

    invoke-interface {v0, v4}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v4

    const-string v8, "udpRoutes"

    move-wide/from16 v29, v4

    invoke-interface {v0, v8}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v4

    const-string v8, "proxyRules"

    invoke-interface {v0, v8}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v31

    if-eqz v31, :cond_3

    invoke-interface {v0, v8}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v31

    if-nez v31, :cond_3

    invoke-interface {v0, v8}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_0
    move-object/from16 v45, v0

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    const-wide/16 v31, 0x0

    cmpg-double v0, v17, v31

    if-gez v0, :cond_4

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "VPN_PREPARE_INVALID_REGION"

    invoke-static {v0, v12, v11, v3}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "Region id should not be less than 0."

    invoke-interface {v3, v10, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v9, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_4
    double-to-int v0, v13

    if-gtz v0, :cond_5

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "VPN_PREPARE_INVALID_APP_ID"

    invoke-static {v0, v12, v11, v3}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "App id should be greater than 0."

    invoke-interface {v3, v10, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v9, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_5
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v13

    const/4 v14, 0x0

    :goto_2
    if-ge v14, v13, :cond_8

    move/from16 v37, v0

    invoke-interface {v3, v14}, Lcom/facebook/react/bridge/ReadableArray;->getType(I)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    move/from16 p1, v13

    sget-object v13, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-eq v0, v13, :cond_6

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Expected String at packages["

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "]."

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "VPN_PREPARE_INVALID_PACKAGE_TYPE"

    invoke-static {v3, v12, v11, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    invoke-interface {v4, v10, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v3, v9, v4}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_6
    invoke-interface {v3, v14}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_7

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Package at index "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " is null."

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "VPN_PREPARE_NULL_PACKAGE"

    invoke-static {v3, v12, v11, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    invoke-interface {v4, v10, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v3, v9, v4}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_7
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v14, v14, 0x1

    move/from16 v13, p1

    move/from16 v0, v37

    goto :goto_2

    :cond_8
    move/from16 v37, v0

    iget-object v0, v1, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->sessionRepository:LOq2;

    move-wide/from16 v13, v29

    new-instance v29, Lmq2;

    move-wide/from16 v30, v13

    move-wide v13, v15

    double-to-int v3, v13

    move-wide/from16 v13, v17

    double-to-int v13, v13

    move-wide/from16 v14, v19

    double-to-int v14, v14

    move v15, v13

    move/from16 v32, v14

    move-wide/from16 v13, v21

    double-to-int v13, v13

    move/from16 v33, v13

    move-wide/from16 v13, v23

    double-to-int v13, v13

    move/from16 v34, v13

    move-wide/from16 v13, v25

    double-to-int v13, v13

    move/from16 v35, v13

    move-wide/from16 v13, v27

    double-to-int v13, v13

    double-to-int v6, v6

    move/from16 v41, v6

    move-wide/from16 v6, v30

    double-to-int v6, v6

    double-to-int v4, v4

    move/from16 v30, v3

    move/from16 v44, v4

    move/from16 v43, v6

    move-object/from16 v38, v8

    move/from16 v36, v13

    move/from16 v31, v15

    invoke-direct/range {v29 .. v45}, Lmq2;-><init>(IIIIIIIILjava/util/ArrayList;Ljava/lang/String;ZIZIILjava/lang/String;)V

    move-object/from16 v3, v29

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v3, v0, LOq2;->a:Lmq2;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-static {v0}, Landroid/net/VpnService;->prepare(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object v0

    if-eqz v0, :cond_c

    invoke-virtual {v1}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v3

    invoke-virtual {v3}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v3

    if-nez v3, :cond_9

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "VPN_PREPARE_NO_ACTIVITY"

    invoke-static {v0, v12, v11, v3}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "Activity doesn\'t exist."

    invoke-interface {v3, v10, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v9, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_9
    :try_start_0
    iget-object v4, v1, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->activityResultDispatcher:LL4;

    sget v5, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->VPN_PERMISSION_REQUEST_CODE:I

    new-instance v6, Lu41;

    invoke-direct {v6, v1, v2}, Lu41;-><init>(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/Promise;)V

    invoke-virtual {v4, v5, v3, v0, v6}, LL4;->c(ILandroid/app/Activity;Landroid/content/Intent;Lu41;)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_a

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "VPN_PREPARE_ALREADY_IN_FLIGHT"

    invoke-static {v0, v12, v11, v3}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "A VPN permission request is already in flight."

    invoke-interface {v3, v10, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v9, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :cond_a
    return-void

    :catchall_0
    move-exception v0

    iget-object v3, v1, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->activityResultDispatcher:LL4;

    sget v4, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->VPN_PERMISSION_REQUEST_CODE:I

    invoke-virtual {v3, v4}, LL4;->b(I)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_b

    const-string v0, "Failed to request VPN preparation."

    :cond_b
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "VPN_PREPARE_PERMISSION_EXCEPTION"

    invoke-static {v3, v12, v11, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    invoke-interface {v4, v10, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v3, v9, v4}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_c
    sget-object v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    sget-object v3, LPq2;->b:LPq2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, LQ61;->c(LPq2;)V

    invoke-direct {v1}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->startSoftrouterService()V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-static {v0, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->prepareVpn$lambda$3(Lcom/facebook/react/bridge/WritableMap;)LTi2;

    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public stopOptimizationEngine(Lcom/facebook/react/bridge/Promise;)V
    .locals 5

    const-string v0, "createMap(...)"

    const-string v1, "promise"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-static {}, Lcom/app/gamebooster/SoftrouterService;->stopClient()V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-static {v1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->stopOptimizationEngine$lambda$4(Lcom/facebook/react/bridge/WritableMap;)LTi2;

    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_0

    const-string v1, "Failed to stop the optimization engine."

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "code"

    const-string v4, "VPN_STOP_OPTIMIZATION_ENGINE_FAILED"

    invoke-static {v2, v0, v3, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "message"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "error"

    invoke-interface {v2, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method
