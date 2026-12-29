.class public final LI51;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;

.field public final synthetic g:Lkotlin/jvm/functions/Function1;

.field public final synthetic h:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;Lkotlin/jvm/functions/Function1;Ljava/util/List;LyF;)V
    .locals 0

    iput-object p1, p0, LI51;->f:Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;

    iput-object p2, p0, LI51;->g:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, LI51;->h:Ljava/util/List;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LI51;

    iget-object v0, p0, LI51;->g:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, LI51;->h:Ljava/util/List;

    iget-object v2, p0, LI51;->f:Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;

    invoke-direct {p1, v2, v0, v1, p2}, LI51;-><init>(Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;Lkotlin/jvm/functions/Function1;Ljava/util/List;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LI51;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LI51;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LI51;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    const-string v0, "error"

    const-string v1, "message"

    const-string v2, "code"

    const-string v3, "createMap(...)"

    sget-object v4, LTi2;->a:LTi2;

    iget-object v5, p0, LI51;->f:Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;

    iget-object v6, p0, LI51;->g:Lkotlin/jvm/functions/Function1;

    sget-object v7, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_0
    invoke-static {v5}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;->access$getInvalidated$p(Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {v5}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;->access$moduleInvalidatedError(Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-interface {v6, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v4

    :catch_0
    move-exception p1

    goto/16 :goto_2

    :cond_0
    iget-object p1, p0, LI51;->h:Ljava/util/List;
    :try_end_0
    .catch Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v7, LtQ;

    const/4 v8, 0x1

    invoke-direct {v7, v8}, LtQ;-><init>(I)V

    invoke-virtual {v7, p1}, LtQ;->b(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-static {v5}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;->access$getInvalidated$p(Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v7

    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-static {v5}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;->access$moduleInvalidatedError(Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-interface {v6, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v4

    :cond_1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v5

    const-string v7, "createArray(...)"

    invoke-static {v5, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LhV;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v8

    const-string v9, "server"

    iget-object v10, v7, LhV;->a:Ljava/lang/String;

    invoke-interface {v8, v9, v10}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v9, "success"

    iget-boolean v10, v7, LhV;->b:Z

    invoke-interface {v8, v9, v10}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    iget-object v7, v7, LhV;->c:Ljava/lang/Double;
    :try_end_2
    .catch Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-string v9, "latencyMs"

    if-nez v7, :cond_2

    :try_start_3
    invoke-interface {v8, v9}, Lcom/facebook/react/bridge/WritableMap;->putNull(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v10

    invoke-interface {v8, v9, v10, v11}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    :goto_1
    invoke-interface {v5, v8}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_3
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-static {p1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "results"

    invoke-interface {p1, v7, v5}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    invoke-interface {v6, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v4

    :catch_1
    move-exception p1

    new-instance v5, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;

    const-string v7, "DNS_OPTIMIZER_ROUND_SETUP_FAILED"

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_4

    const-string p1, "The DNS benchmark round could not be initialized."

    :cond_4
    invoke-direct {v5, v7, p1}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw v5
    :try_end_3
    .catch Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catchall_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v5, "DNS_OPTIMIZER_INTERNAL_FAILURE"

    invoke-static {p1, v3, v2, v5}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "Unexpected DNS optimizer failure."

    invoke-interface {v2, v1, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1, v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v6, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :goto_2
    iget-object v5, p1, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;->a:Ljava/lang/String;

    invoke-static {v5, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, Lcom/app/gamebooster/turbomodule/dnsoptimizer/DnsOptimizerOperationException;->b:Ljava/lang/String;

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v7

    invoke-static {v7, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-interface {v3, v2, v5}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v3, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v7, v0, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v6, v7}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_3
    return-object v4
.end method
