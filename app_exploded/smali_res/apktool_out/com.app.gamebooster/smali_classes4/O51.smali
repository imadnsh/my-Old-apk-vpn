.class public final LO51;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;

.field public final synthetic h:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public constructor <init>(Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;Lcom/facebook/react/bridge/Promise;LyF;)V
    .locals 0

    iput-object p1, p0, LO51;->g:Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;

    iput-object p2, p0, LO51;->h:Lcom/facebook/react/bridge/Promise;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LO51;

    iget-object v0, p0, LO51;->g:Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;

    iget-object v1, p0, LO51;->h:Lcom/facebook/react/bridge/Promise;

    invoke-direct {p1, v0, v1, p2}, LO51;-><init>(Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;Lcom/facebook/react/bridge/Promise;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LO51;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LO51;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LO51;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LO51;->f:I

    const-string v2, "createMap(...)"

    iget-object v3, p0, LO51;->h:Lcom/facebook/react/bridge/Promise;

    const/4 v4, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v4, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    sget-object p1, LPo0;->a:LPo0;

    iget-object p1, p0, LO51;->g:Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;

    invoke-static {p1}, Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;->access$getReactApplicationContext(Lcom/app/gamebooster/turbomodule/network/NativeappNetworkModule;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p1

    const-string v1, "access$getReactApplicationContext(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput v4, p0, LO51;->f:I

    invoke-static {p1, p0}, LPo0;->b(Lcom/facebook/react/bridge/ReactApplicationContext;LO51;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "value"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    invoke-interface {v3, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_3

    const-string p1, "Failed to determine IPv6 support."

    :cond_3
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "code"

    const-string v4, "IPV6_SUPPORT_UNAVAILABLE"

    invoke-static {v0, v2, v1, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "message"

    invoke-interface {v1, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "error"

    invoke-interface {v0, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v3, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :catch_0
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
