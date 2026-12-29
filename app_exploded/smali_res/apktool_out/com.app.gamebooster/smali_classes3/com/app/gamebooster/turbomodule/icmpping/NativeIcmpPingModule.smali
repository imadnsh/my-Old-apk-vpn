.class public final Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;
.super Lcom/app/gamebooster/turbomodule/NativeIcmpPingSpec;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001d\u00a8\u0006 "
    }
    d2 = {
        "Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;",
        "Lcom/app/gamebooster/turbomodule/NativeIcmpPingSpec;",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "LQp0;",
        "eventBus",
        "LIU;",
        "dispatchers",
        "<init>",
        "(Lcom/facebook/react/bridge/ReactApplicationContext;LQp0;LIU;)V",
        "",
        "forceTcp",
        "Lcom/facebook/react/bridge/Promise;",
        "promise",
        "LTi2;",
        "icmpSinglePing",
        "(ZLcom/facebook/react/bridge/Promise;)V",
        "",
        "intervalMillis",
        "Lcom/facebook/react/bridge/WritableMap;",
        "startIcmpPingService",
        "(DZ)Lcom/facebook/react/bridge/WritableMap;",
        "stopIcmpPingService",
        "()Lcom/facebook/react/bridge/WritableMap;",
        "cancelIcmpPingIOS",
        "()V",
        "invalidate",
        "LSG;",
        "scope",
        "LSG;",
        "Companion",
        "T51",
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

.field public static final Companion:LT51;

.field public static final NAME:Ljava/lang/String; = "NativeIcmpPing"

.field private static final TAG:Ljava/lang/String; = "NativeIcmpPingModule"


# instance fields
.field private final scope:LSG;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LT51;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->Companion:LT51;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;LQp0;LIU;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "eventBus"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatchers"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeIcmpPingSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p1

    sget-object p3, LJU;->a:LAP;

    invoke-static {p1, p3}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    new-instance p3, LOG;

    const-string v0, "NativeIcmpPing"

    invoke-direct {p3, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p3}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->scope:LSG;

    new-instance p3, LS51;

    const/4 v0, 0x0

    invoke-direct {p3, p2, p0, v0}, LS51;-><init>(LQp0;Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;LyF;)V

    const/4 p2, 0x3

    invoke-static {p1, v0, v0, p3, p2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public static synthetic a(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)LTi2;
    .locals 0

    invoke-static {p0, p1}, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->icmpSinglePing$lambda$1(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$emitOnIcmpPingError(Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeIcmpPingSpec;->emitOnIcmpPingError(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static final synthetic access$emitOnIcmpPingUpdate(Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeIcmpPingSpec;->emitOnIcmpPingUpdate(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public static synthetic b(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)LTi2;
    .locals 0

    invoke-static {p0, p1}, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->icmpSinglePing$lambda$2(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method private static final icmpSinglePing$lambda$1(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)LTi2;
    .locals 2

    const-string v0, "metricsJson"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, v0}, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->icmpSinglePing$lambda$1$lambda$0(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;

    invoke-interface {p0, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final icmpSinglePing$lambda$1$lambda$0(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 1

    const-string v0, "$this$ok"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final icmpSinglePing$lambda$2(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)LTi2;
    .locals 5

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "createMap(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "code"

    const-string v4, "ICMP_PING_SINGLE_PING_FAILED"

    invoke-interface {v2, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "message"

    invoke-interface {v2, v3, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p0, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final startIcmpPingService$lambda$3(Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 2

    const-string v0, "$this$ok"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    const/4 v1, 0x1

    invoke-interface {p0, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private static final stopIcmpPingService$lambda$4(Lcom/facebook/react/bridge/WritableMap;)LTi2;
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
.method public cancelIcmpPingIOS()V
    .locals 0

    return-void
.end method

.method public icmpSinglePing(ZLcom/facebook/react/bridge/Promise;)V
    .locals 9

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v1, "getReactApplicationContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lbv2;->v(Landroid/content/ContextWrapper;)Ljava/lang/String;

    move-result-object v4

    new-instance v6, LQ51;

    const/4 v0, 0x0

    invoke-direct {v6, v0, p2}, LQ51;-><init>(ILcom/facebook/react/bridge/Promise;)V

    new-instance v7, LQ51;

    const/4 v0, 0x1

    invoke-direct {v7, v0, p2}, LQ51;-><init>(ILcom/facebook/react/bridge/Promise;)V

    sget-object p2, Le81;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0, v1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    :cond_0
    sget-object v0, LJU;->a:LAP;

    sget-object v0, LIO;->b:LIO;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v2

    invoke-virtual {v0, v2}, Lr0;->plus(LHG;)LHG;

    move-result-object v0

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v5

    invoke-virtual {p2, v5}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    new-instance v2, Ld81;

    const/4 v8, 0x0

    move v3, p1

    invoke-direct/range {v2 .. v8}, Ld81;-><init>(ZLjava/lang/String;LuF;LQ51;LQ51;LyF;)V

    const/4 p1, 0x3

    invoke-static {v5, v1, v1, v2, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public invalidate()V
    .locals 2

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->scope:LSG;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->invalidate()V

    return-void
.end method

.method public startIcmpPingService(DZ)Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    const-string v0, "createMap(...)"

    :try_start_0
    new-instance v1, Landroid/content/Intent;

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    const-class v3, Lcom/app/gamebooster/features/ping/NetworkPingService;

    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "intervalMillis"

    double-to-int p1, p1

    const/4 p2, 0x1

    if-ge p1, p2, :cond_0

    move p1, p2

    :cond_0
    invoke-virtual {v1, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const-string p1, "forceTcp"

    invoke-virtual {v1, p1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->startIcmpPingService$lambda$3(Lcom/facebook/react/bridge/WritableMap;)LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p1

    :catchall_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_1

    const-string p1, "Failed to start ping service."

    :cond_1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    const-string p3, "code"

    const-string v1, "ICMP_PING_SERVICE_START_FAILED"

    invoke-static {p2, v0, p3, v1}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p3

    const-string v0, "message"

    invoke-interface {p3, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "error"

    invoke-interface {p2, p1, p3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object p2
.end method

.method public stopIcmpPingService()Lcom/facebook/react/bridge/WritableMap;
    .locals 5

    const-string v0, "createMap(...)"

    :try_start_0
    new-instance v1, Landroid/content/Intent;

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    const-class v3, Lcom/app/gamebooster/features/ping/NetworkPingService;

    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "com.app.gamebooster.STOP_NETWORK_PING"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-static {v1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lcom/app/gamebooster/turbomodule/icmpping/NativeIcmpPingModule;->stopIcmpPingService$lambda$4(Lcom/facebook/react/bridge/WritableMap;)LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v1

    :catchall_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_0

    const-string v1, "Failed to stop ping service."

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "code"

    const-string v4, "ICMP_PING_SERVICE_STOP_FAILED"

    invoke-static {v2, v0, v3, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "message"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "error"

    invoke-interface {v2, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object v2
.end method
