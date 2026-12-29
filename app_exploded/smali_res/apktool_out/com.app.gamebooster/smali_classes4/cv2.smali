.class public final synthetic Lcv2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lld1;


# instance fields
.field public final synthetic a:Lgz2;

.field public final synthetic b:LYE1;

.field public final synthetic c:Lcom/facebook/react/bridge/Promise;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lgz2;LYE1;Lcom/facebook/react/bridge/Promise;Ljava/lang/Object;ZLjava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcv2;->a:Lgz2;

    iput-object p2, p0, Lcv2;->b:LYE1;

    iput-object p3, p0, Lcv2;->c:Lcom/facebook/react/bridge/Promise;

    iput-object p4, p0, Lcv2;->d:Ljava/lang/Object;

    iput-boolean p5, p0, Lcv2;->e:Z

    iput-object p6, p0, Lcv2;->f:Ljava/lang/String;

    iput-object p7, p0, Lcv2;->g:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 6

    check-cast p1, LMf1;

    const-string v0, "state"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, LLf1;

    const/4 v1, 0x0

    iget-object v2, p0, Lcv2;->a:Lgz2;

    iget-object v3, p0, Lcv2;->b:LYE1;

    iget-object v4, p0, Lcv2;->c:Lcom/facebook/react/bridge/Promise;

    const-string v5, "stateObserver"

    if-eqz v0, :cond_1

    iget-object p1, v2, Lgz2;->b:Ljava/lang/Object;

    check-cast p1, Lu31;

    iget-object v0, v3, LYE1;->a:Ljava/lang/Object;

    if-eqz v0, :cond_0

    check-cast v0, Lld1;

    invoke-virtual {p1, v0}, LSP0;->h(Lld1;)V

    iget-object p1, p0, Lcv2;->d:Ljava/lang/Object;

    invoke-interface {v4, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-static {v5}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_1
    instance-of v0, p1, LJf1;

    if-eqz v0, :cond_6

    iget-object v0, v2, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Lu31;

    iget-object v2, v3, LYE1;->a:Ljava/lang/Object;

    if-eqz v2, :cond_5

    check-cast v2, Lld1;

    invoke-virtual {v0, v2}, LSP0;->h(Lld1;)V

    check-cast p1, LJf1;

    iget-object p1, p1, LJf1;->a:Ljava/lang/Throwable;

    iget-boolean v0, p0, Lcv2;->e:Z

    iget-object v1, p0, Lcv2;->f:Ljava/lang/String;

    iget-object v2, p0, Lcv2;->g:Ljava/lang/String;

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    move-object v2, p1

    :goto_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "createMap(...)"

    const-string v3, "code"

    invoke-static {p1, v0, v3, v1}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "message"

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "error"

    invoke-interface {p1, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v4, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    move-object v2, v0

    :goto_1
    invoke-interface {v4, v1, v2, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_5
    invoke-static {v5}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_6
    return-void
.end method
