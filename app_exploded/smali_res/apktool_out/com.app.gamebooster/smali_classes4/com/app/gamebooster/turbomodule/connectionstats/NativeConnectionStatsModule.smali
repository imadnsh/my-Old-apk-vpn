.class public final Lcom/app/gamebooster/turbomodule/connectionstats/NativeConnectionStatsModule;
.super Lcom/app/gamebooster/turbomodule/NativeConnectionStatsSpec;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00082\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/app/gamebooster/turbomodule/connectionstats/NativeConnectionStatsModule;",
        "Lcom/app/gamebooster/turbomodule/NativeConnectionStatsSpec;",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "<init>",
        "(Lcom/facebook/react/bridge/ReactApplicationContext;)V",
        "Lcom/facebook/react/bridge/Promise;",
        "promise",
        "LTi2;",
        "getAllConnections",
        "(Lcom/facebook/react/bridge/Promise;)V",
        "getAllConnectionsCount",
        "",
        "enabled",
        "setRttStatEnabled",
        "(Z)V",
        "getLastRttStat",
        "invalidate",
        "()V",
        "LSG;",
        "moduleScope",
        "LSG;",
        "Companion",
        "q51",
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

.field public static final Companion:Lq51;

.field public static final NAME:Ljava/lang/String; = "NativeConnectionStats"


# instance fields
.field private final moduleScope:LSG;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq51;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/app/gamebooster/turbomodule/connectionstats/NativeConnectionStatsModule;->Companion:Lq51;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeConnectionStatsSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p1

    sget-object v0, LJU;->a:LAP;

    sget-object v0, LIO;->b:LIO;

    invoke-static {p1, v0}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, Lcom/app/gamebooster/turbomodule/connectionstats/NativeConnectionStatsModule;->moduleScope:LSG;

    return-void
.end method

.method private static final getLastRttStat$lambda$0(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 1

    const-string v0, "$this$ok"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public getAllConnections(Lcom/facebook/react/bridge/Promise;)V
    .locals 3

    const-string v0, "promise"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/connectionstats/NativeConnectionStatsModule;->moduleScope:LSG;

    new-instance v1, Lr51;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Lr51;-><init>(Lcom/facebook/react/bridge/Promise;LyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public getAllConnectionsCount(Lcom/facebook/react/bridge/Promise;)V
    .locals 3

    const-string v0, "promise"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/connectionstats/NativeConnectionStatsModule;->moduleScope:LSG;

    new-instance v1, Ls51;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Ls51;-><init>(Lcom/facebook/react/bridge/Promise;LyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method public getLastRttStat(Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    const-string v0, "promise"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/app/gamebooster/Utils;->getLastRttStat()Ljava/lang/String;

    move-result-object v0

    const-string v1, "createMap(...)"

    if-nez v0, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v2, "code"

    const-string v3, "CONNECTION_STATS_LAST_RTT_STAT_UNAVAILABLE"

    invoke-static {v0, v1, v2, v3}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "message"

    const-string v3, "Last RTT statistics are not available."

    invoke-interface {v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "error"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v2}, Lcom/app/gamebooster/turbomodule/connectionstats/NativeConnectionStatsModule;->getLastRttStat$lambda$0(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;

    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public invalidate()V
    .locals 2

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/connectionstats/NativeConnectionStatsModule;->moduleScope:LSG;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->invalidate()V

    return-void
.end method

.method public setRttStatEnabled(Z)V
    .locals 0

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->setRttStatEnabled(Z)V

    return-void
.end method
