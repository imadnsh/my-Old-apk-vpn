.class public final Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;
.super Lcom/app/gamebooster/turbomodule/NativeOptimizationSpec;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 :2\u00020\u0001:\u0001;B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010&\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010)\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008+\u0010\u0011J\u001f\u0010-\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u0010/\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008/\u0010\u001bJ\u000f\u00100\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u00080\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109\u00a8\u0006<"
    }
    d2 = {
        "Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;",
        "Lcom/app/gamebooster/turbomodule/NativeOptimizationSpec;",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "LX70;",
        "finalServers",
        "LG01;",
        "mobileIsp",
        "<init>",
        "(Lcom/facebook/react/bridge/ReactApplicationContext;LX70;LG01;)V",
        "Lcom/app/gamebooster/FinalServerData;",
        "finalServerData",
        "Lorg/json/JSONObject;",
        "createFinalServerJson",
        "(Lcom/app/gamebooster/FinalServerData;)Lorg/json/JSONObject;",
        "Lcom/facebook/react/bridge/WritableMap;",
        "getappApplications",
        "()Lcom/facebook/react/bridge/WritableMap;",
        "",
        "appId",
        "getFinalServers",
        "(D)Lcom/facebook/react/bridge/WritableMap;",
        "getAppRegions",
        "",
        "enabled",
        "LTi2;",
        "setIPv4Enabled",
        "(Z)V",
        "setIPv6Enabled",
        "finalServerId",
        "finalServerHasIPv6Route",
        "(D)Z",
        "",
        "packageName",
        "getAppData",
        "(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;",
        "Lcom/facebook/react/bridge/Promise;",
        "promise",
        "cancelInitialDataDownload",
        "(Lcom/facebook/react/bridge/Promise;)V",
        "perEndpointTimeoutSecs",
        "downloadInitialData",
        "(DLcom/facebook/react/bridge/Promise;)V",
        "getInitialPingRule",
        "isMobileISP",
        "getPingRule",
        "(ZLcom/facebook/react/bridge/Promise;)V",
        "setIsMobileISP",
        "invalidate",
        "()V",
        "LX70;",
        "LG01;",
        "LIv0;",
        "initialDataLoadController",
        "LIv0;",
        "LSG;",
        "moduleScope",
        "LSG;",
        "Companion",
        "j61",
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

.field public static final Companion:Lj61;

.field private static final MAX_INITIAL_DATA_PER_ENDPOINT_TIMEOUT_SECS:I = 0x7fffffff

.field public static final NAME:Ljava/lang/String; = "NativeOptimization"


# instance fields
.field private final finalServers:LX70;

.field private final initialDataLoadController:LIv0;

.field private final mobileIsp:LG01;

.field private final moduleScope:LSG;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lj61;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->Companion:Lj61;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;LX70;LG01;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "finalServers"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mobileIsp"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeOptimizationSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object p2, p0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->finalServers:LX70;

    iput-object p3, p0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->mobileIsp:LG01;

    new-instance p1, LIv0;

    new-instance p2, LjV0;

    const/4 p3, 0x6

    invoke-direct {p2, p0, p3}, LjV0;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p1, p2}, LIv0;-><init>(LjV0;)V

    iput-object p1, p0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->initialDataLoadController:LIv0;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p1

    sget-object p2, LJU;->a:LAP;

    sget-object p2, LIO;->b:LIO;

    invoke-static {p1, p2}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->moduleScope:LSG;

    return-void
.end method

.method public static synthetic a(Lcom/facebook/react/bridge/Promise;)LTi2;
    .locals 0

    invoke-static {p0}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->cancelInitialDataDownload$lambda$6(Lcom/facebook/react/bridge/Promise;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;I)LTi2;
    .locals 0

    invoke-static {p0, p1}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->initialDataLoadController$lambda$1(Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;I)LTi2;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Lcom/facebook/react/bridge/Promise;LLv0;)LTi2;
    .locals 0

    invoke-static {p0, p1}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->downloadInitialData$lambda$7(Lcom/facebook/react/bridge/Promise;LLv0;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method private static final cancelInitialDataDownload$lambda$6(Lcom/facebook/react/bridge/Promise;)LTi2;
    .locals 1

    const/4 v0, 0x0

    invoke-interface {p0, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private final createFinalServerJson(Lcom/app/gamebooster/FinalServerData;)Lorg/json/JSONObject;
    .locals 3

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "id"

    iget v2, p1, Lcom/app/gamebooster/FinalServerData;->id:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "alias"

    iget-object v2, p1, Lcom/app/gamebooster/FinalServerData;->alias:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "name"

    iget-object p1, p1, Lcom/app/gamebooster/FinalServerData;->name:Ljava/lang/String;

    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object v0
.end method

.method private static final downloadInitialData$lambda$7(Lcom/facebook/react/bridge/Promise;LLv0;)LTi2;
    .locals 3

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LKv0;

    if-eqz v0, :cond_0

    check-cast p1, LKv0;

    iget p1, p1, LKv0;->a:I

    int-to-double v0, p1

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    sget-object v0, LJv0;->a:LJv0;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "createMap(...)"

    const-string v1, "code"

    const-string v2, "OPTIMIZATION_INITIAL_DATA_LOAD_ALREADY_IN_PROGRESS"

    invoke-static {p1, v0, v1, v2}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "message"

    const-string v2, "An initial optimization data load is already in progress."

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "error"

    invoke-interface {p1, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0

    :cond_1
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method private static final getAppRegions$lambda$4(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 1

    const-string v0, "$this$ok"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final getappApplications$lambda$2(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 1

    const-string v0, "$this$ok"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final getFinalServers$lambda$3(Lorg/json/JSONArray;Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 1

    const-string v0, "$this$ok"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-virtual {p0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final getInitialPingRule$lambda$8(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 1

    const-string v0, "$this$ok"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final initialDataLoadController$lambda$1(Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;I)LTi2;
    .locals 2

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "progress"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-virtual {p0, v0}, Lcom/app/gamebooster/turbomodule/NativeOptimizationSpec;->emitOnInitialDataLoadProgress(Lcom/facebook/react/bridge/ReadableMap;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public cancelInitialDataDownload(Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    const-string v0, "promise"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->initialDataLoadController:LIv0;

    new-instance v1, LfG;

    const/16 v2, 0x13

    invoke-direct {v1, p1, v2}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, v0, LIv0;->c:LuF;

    new-instance v2, Lyv0;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v1, v3}, Lyv0;-><init>(LIv0;LfG;LyF;)V

    const/4 v0, 0x3

    invoke-static {p1, v3, v3, v2, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public downloadInitialData(DLcom/facebook/react/bridge/Promise;)V
    .locals 3

    const-string v0, "promise"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v0

    if-nez v0, :cond_1

    const-wide/16 v0, 0x0

    cmpg-double v0, p1, v0

    if-ltz v0, :cond_1

    const-wide v0, 0x41dfffffffc00000L    # 2.147483647E9

    cmpl-double v0, p1, v0

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    double-to-int p1, p1

    iget-object p2, p0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->initialDataLoadController:LIv0;

    new-instance v0, LQ51;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p3}, LQ51;-><init>(ILcom/facebook/react/bridge/Promise;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p3, p2, LIv0;->c:LuF;

    new-instance v1, LAv0;

    const/4 v2, 0x0

    invoke-direct {v1, p2, v0, p1, v2}, LAv0;-><init>(LIv0;LQ51;ILyF;)V

    const/4 p1, 0x3

    invoke-static {p3, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_1
    :goto_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string p2, "createMap(...)"

    const-string v0, "code"

    const-string v1, "OPTIMIZATION_INITIAL_DATA_LOAD_INVALID_PER_ENDPOINT_TIMEOUT"

    invoke-static {p1, p2, v0, v1}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    const-string v0, "message"

    const-string v1, "perEndpointTimeoutSecs must be finite, greater than or equal to 0, and less than or equal to 2147483647."

    invoke-interface {p2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-interface {p1, v0, p2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p3, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public finalServerHasIPv6Route(D)Z
    .locals 0

    double-to-int p1, p1

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->hasIPv6Route(I)Z

    move-result p1

    return p1
.end method

.method public getAppData(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;
    .locals 6

    const-string v0, "packageName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    const-string v1, "error"

    const-string v2, "message"

    const-string v3, "code"

    const-string v4, "createMap(...)"

    if-nez v0, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "OPTIMIZATION_APP_DATA_ACTIVITY_UNAVAILABLE"

    invoke-static {p1, v4, v3, v0}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "Activity unavailable."

    invoke-interface {v0, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object p1

    :cond_0
    const/4 v5, 0x0

    invoke-static {v0, v5, p1}, Ls81;->i(Landroid/content/Context;ILjava/lang/String;)Ljg;

    move-result-object v0

    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v5, "Package "

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " was not found."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v5, "OPTIMIZATION_APP_DATA_PACKAGE_NOT_FOUND"

    invoke-static {v0, v4, v3, v5}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-interface {v3, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object v0

    :cond_1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-static {p1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "package"

    iget-object v2, v0, Ljg;->c:Ljava/lang/String;

    invoke-interface {p1, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "name"

    iget-object v2, v0, Ljg;->a:Ljava/lang/String;

    invoke-interface {p1, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "icon"

    iget-object v0, v0, Ljg;->b:Ljava/lang/String;

    invoke-interface {p1, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1
.end method

.method public getAppRegions(D)Lcom/facebook/react/bridge/WritableMap;
    .locals 2

    double-to-int p1, p1

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->getRegions(I)Ljava/lang/String;

    move-result-object p1

    const-string p2, "createMap(...)"

    if-nez p1, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "code"

    const-string v1, "OPTIMIZATION_APP_REGIONS_UNAVAILABLE"

    invoke-static {p1, p2, v0, v1}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    const-string v0, "message"

    const-string v1, "App regions are unavailable for the requested app."

    invoke-interface {p2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-interface {p1, v0, p2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object p1

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-static {v0, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, v0}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->getAppRegions$lambda$4(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;

    return-object v0
.end method

.method public getappApplications()Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    invoke-static {}, Lcom/app/gamebooster/Utils;->getApplicationList()Ljava/lang/String;

    move-result-object v0

    const-string v1, "createMap(...)"

    if-nez v0, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "code"

    const-string v3, "OPTIMIZATION_APP_LIST_UNAVAILABLE"

    invoke-static {v0, v1, v2, v3}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "message"

    const-string v3, "Failed to get app application list."

    invoke-interface {v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "error"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object v0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_1

    const-string v0, "[]"

    :cond_1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v2}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->getappApplications$lambda$2(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;

    return-object v2
.end method

.method public getFinalServers(D)Lcom/facebook/react/bridge/WritableMap;
    .locals 6

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->finalServers:LX70;

    double-to-int p1, p1

    iget-object p2, v0, LX70;->a:Lo30;

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->getFinalServersList(I)[Lcom/app/gamebooster/FinalServerData;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lli;->u0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-static {}, LE12;->n0()V

    sget-object p2, Ljava/lang/String;->CASE_INSENSITIVE_ORDER:Ljava/util/Comparator;

    const-string v0, "comparator"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Lza;

    const/4 v0, 0x3

    invoke-direct {p2, v0}, Lza;-><init>(I)V

    new-instance v0, LW70;

    const/4 v1, 0x0

    invoke-direct {v0, p2, v1}, LW70;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, p1}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    :goto_0
    const-string p2, "error"

    const-string v0, "message"

    const-string v1, "code"

    const-string v2, "OPTIMIZATION_FINAL_SERVERS_UNAVAILABLE"

    const-string v3, "createMap(...)"

    if-nez p1, :cond_1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-static {p1, v3, v1, v2}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "No final servers available for the requested app."

    invoke-interface {v1, v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1, p2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object p1

    :cond_1
    new-instance v4, Lorg/json/JSONArray;

    invoke-direct {v4}, Lorg/json/JSONArray;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/app/gamebooster/FinalServerData;

    :try_start_0
    invoke-direct {p0, v5}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->createFinalServerJson(Lcom/app/gamebooster/FinalServerData;)Lorg/json/JSONObject;

    move-result-object v5

    invoke-virtual {v4, v5}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-static {p1, v3, v1, v2}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "Failed to build final servers payload."

    invoke-interface {v1, v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1, p2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object p1

    :cond_2
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-static {p1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4, p1}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->getFinalServers$lambda$3(Lorg/json/JSONArray;Lcom/facebook/react/bridge/WritableMap;)LTi2;

    return-object p1
.end method

.method public getInitialPingRule()Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    invoke-static {}, Lcom/app/gamebooster/Utils;->getInitialPingRule()Ljava/lang/String;

    move-result-object v0

    const-string v1, "createMap(...)"

    if-nez v0, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "code"

    const-string v3, "OPTIMIZATION_INITIAL_PING_RULE_UNAVAILABLE"

    invoke-static {v0, v1, v2, v3}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "message"

    const-string v3, "No initial ping rule available."

    invoke-interface {v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "error"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object v0

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v2}, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->getInitialPingRule$lambda$8(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;

    return-object v2
.end method

.method public getPingRule(ZLcom/facebook/react/bridge/Promise;)V
    .locals 3

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->moduleScope:LSG;

    new-instance v1, Lk61;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p2, v2}, Lk61;-><init>(ZLcom/facebook/react/bridge/Promise;LyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public invalidate()V
    .locals 4

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->initialDataLoadController:LIv0;

    iget-object v1, v0, LIv0;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-virtual {v1, v3, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v3, v0, LIv0;->n:Z

    iget-object v1, v0, LIv0;->b:LU20;

    new-instance v3, LBv0;

    invoke-direct {v3, v0, v2}, LBv0;-><init>(LIv0;LyF;)V

    invoke-static {v1, v3}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    iget-object v1, v0, LIv0;->c:LuF;

    invoke-static {v1, v2}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    iget-object v0, v0, LIv0;->b:LU20;

    invoke-virtual {v0}, LU20;->close()V

    :goto_0
    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->moduleScope:LSG;

    invoke-static {v0, v2}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->invalidate()V

    return-void
.end method

.method public setIPv4Enabled(Z)V
    .locals 0

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->setIPv4Enabled(Z)V

    return-void
.end method

.method public setIPv6Enabled(Z)V
    .locals 0

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->setIPv6Enabled(Z)V

    return-void
.end method

.method public setIsMobileISP(Z)V
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/optimization/NativeOptimizationModule;->mobileIsp:LG01;

    iput-boolean p1, v0, LG01;->a:Z

    return-void
.end method
