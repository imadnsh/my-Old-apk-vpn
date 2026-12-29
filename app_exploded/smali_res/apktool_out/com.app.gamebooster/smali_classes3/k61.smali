.class public final Lk61;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Z

.field public final synthetic g:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public constructor <init>(ZLcom/facebook/react/bridge/Promise;LyF;)V
    .locals 0

    iput-boolean p1, p0, Lk61;->f:Z

    iput-object p2, p0, Lk61;->g:Lcom/facebook/react/bridge/Promise;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lk61;

    iget-boolean v0, p0, Lk61;->f:Z

    iget-object v1, p0, Lk61;->g:Lcom/facebook/react/bridge/Promise;

    invoke-direct {p1, v0, v1, p2}, Lk61;-><init>(ZLcom/facebook/react/bridge/Promise;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lk61;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lk61;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lk61;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p1, p0, Lk61;->f:Z

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->getPingRule(Z)Ljava/lang/String;

    move-result-object p1

    sget-object v0, LTi2;->a:LTi2;

    const-string v1, "createMap(...)"

    iget-object v2, p0, Lk61;->g:Lcom/facebook/react/bridge/Promise;

    if-nez p1, :cond_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v3, "code"

    const-string v4, "OPTIMIZATION_PING_RULE_UNAVAILABLE"

    invoke-static {p1, v1, v3, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v3, "message"

    const-string v4, "No ping rule available for the requested ISP state."

    invoke-interface {v1, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "error"

    invoke-interface {p1, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-object v0

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-static {v3, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "value"

    invoke-interface {v3, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v2, v3}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-object v0
.end method
