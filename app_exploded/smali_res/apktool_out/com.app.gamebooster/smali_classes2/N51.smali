.class public final LN51;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;LyF;)V
    .locals 0

    iput-object p1, p0, LN51;->f:Ljava/lang/String;

    iput-object p2, p0, LN51;->g:Lcom/facebook/react/bridge/Promise;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LN51;

    iget-object v0, p0, LN51;->f:Ljava/lang/String;

    iget-object v1, p0, LN51;->g:Lcom/facebook/react/bridge/Promise;

    invoke-direct {p1, v0, v1, p2}, LN51;-><init>(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LN51;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LN51;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LN51;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    const-string v0, "createMap(...)"

    iget-object v1, p0, LN51;->g:Lcom/facebook/react/bridge/Promise;

    sget-object v2, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_0
    iget-object p1, p0, LN51;->f:Ljava/lang/String;

    invoke-static {p1}, Lbz2;->E(Ljava/lang/String;)Z

    move-result p1

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "value"

    invoke-interface {v2, v3, p1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    const-string p1, "Failed to probe DNS server."

    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "code"

    const-string v4, "DNS_UDP_PROBE_FAILED"

    invoke-static {v2, v0, v3, v4}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v3, "message"

    invoke-interface {v0, v3, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "error"

    invoke-interface {v2, p1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
