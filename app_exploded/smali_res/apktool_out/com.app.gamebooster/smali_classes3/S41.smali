.class public final LS41;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lcom/facebook/react/bridge/Promise;

.field public final synthetic i:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/Promise;Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Lkotlin/jvm/functions/Function1;LyF;)V
    .locals 0

    iput-object p1, p0, LS41;->h:Lcom/facebook/react/bridge/Promise;

    iput-object p2, p0, LS41;->i:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

    iput-object p3, p0, LS41;->j:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LS41;

    iget-object v1, p0, LS41;->i:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

    iget-object v2, p0, LS41;->j:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, LS41;->h:Lcom/facebook/react/bridge/Promise;

    invoke-direct {v0, v3, v1, v2, p2}, LS41;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Lkotlin/jvm/functions/Function1;LyF;)V

    iput-object p1, v0, LS41;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LS41;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LS41;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LS41;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, LS41;->g:Ljava/lang/Object;

    check-cast v0, LSG;

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LS41;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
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

    iget-object p1, p0, LS41;->i:Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;

    iget-object v1, p0, LS41;->j:Lkotlin/jvm/functions/Function1;

    :try_start_1
    invoke-static {p1}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->access$getRepository$p(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;)Ldk;

    move-result-object v3

    invoke-static {p1}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->access$getReactApplicationContext(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p1

    const-string v4, "access$getReactApplicationContext(...)"

    invoke-static {p1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v4, 0x0

    iput-object v4, p0, LS41;->g:Ljava/lang/Object;

    iput v2, p0, LS41;->f:I

    iget-object v2, v3, Ldk;->a:LIU;

    check-cast v2, LSN;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v5, Lck;

    invoke-direct {v5, v3, p1, v1, v4}, Lck;-><init>(Ldk;Lcom/facebook/react/bridge/ReactApplicationContext;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v2, v5, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, LjT0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :goto_1
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_2
    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    sget-object v1, LTi2;->a:LTi2;

    const-string v2, "error"

    const-string v3, "message"

    const-string v4, "code"

    const-string v5, "createMap(...)"

    iget-object v6, p0, LS41;->h:Lcom/facebook/react/bridge/Promise;

    if-nez v0, :cond_5

    check-cast p1, LjT0;

    instance-of v0, p1, LhT0;

    if-eqz v0, :cond_3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LhT0;

    iget p1, p1, LhT0;->a:I

    const-string v2, "value"

    invoke-interface {v0, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-interface {v6, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    sget-object v0, LiT0;->a:LiT0;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "AUTH_HARDWARE_ID_UNAVAILABLE"

    invoke-static {p1, v5, v4, v0}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v4, "Hardware ID is unavailable."

    invoke-interface {v0, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v6, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_3
    return-object v1

    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_6

    const-string p1, "Login failed."

    :cond_6
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v7, "AUTH_LOGIN_FAILED"

    invoke-static {v0, v5, v4, v7}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    invoke-interface {v4, v3, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v2, v4}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v6, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-object v1
.end method
