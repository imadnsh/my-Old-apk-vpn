.class public final LJ51;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;

.field public final synthetic g:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;Lkotlin/jvm/functions/Function1;LyF;)V
    .locals 0

    iput-object p1, p0, LJ51;->f:Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;

    iput-object p2, p0, LJ51;->g:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LJ51;

    iget-object v0, p0, LJ51;->f:Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;

    iget-object v1, p0, LJ51;->g:Lkotlin/jvm/functions/Function1;

    invoke-direct {p1, v0, v1, p2}, LJ51;-><init>(Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;Lkotlin/jvm/functions/Function1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LJ51;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LJ51;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LJ51;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    const-string v1, "createMap(...)"

    iget-object v2, v0, LJ51;->g:Lkotlin/jvm/functions/Function1;

    sget-object v3, LTG;->a:LTG;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v3

    const-string v4, "createArray(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v0, LJ51;->f:Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;

    invoke-static {v4}, Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;->access$getReactApplicationContext(Lcom/app/gamebooster/turbomodule/dnsoptimizer/NativeDnsOptimizerModule;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v4

    const-string v5, "access$getReactApplicationContext(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, LC90;->t(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v6

    const-string v7, "server"

    invoke-interface {v6, v7, v5}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v7, "isLocalDns"

    invoke-static {v5}, LdV;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v8, 0x0

    if-nez v5, :cond_0

    goto/16 :goto_5

    :cond_0
    :try_start_1
    invoke-static {v5}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v5

    invoke-virtual {v5}, Ljava/net/InetAddress;->getAddress()[B

    move-result-object v5

    array-length v9, v5

    const/4 v10, 0x4

    const/16 v11, 0xc0

    const/16 v12, 0xfe

    const/4 v13, 0x1

    if-ne v9, v10, :cond_4

    aget-byte v9, v5, v8

    and-int/lit16 v9, v9, 0xff

    aget-byte v5, v5, v13

    and-int/lit16 v5, v5, 0xff

    const/16 v10, 0xa

    if-eq v9, v10, :cond_3

    const/16 v10, 0x7f

    if-eq v9, v10, :cond_3

    const/16 v10, 0xa9

    if-ne v9, v10, :cond_1

    if-eq v5, v12, :cond_3

    :cond_1
    const/16 v10, 0xac

    if-ne v9, v10, :cond_2

    const/16 v10, 0x10

    if-lt v5, v10, :cond_2

    const/16 v10, 0x1f

    if-le v5, v10, :cond_3

    :cond_2
    if-ne v9, v11, :cond_9

    const/16 v9, 0xa8

    if-ne v5, v9, :cond_9

    :cond_3
    :goto_1
    move v8, v13

    goto :goto_5

    :cond_4
    aget-byte v9, v5, v8

    and-int/lit16 v10, v9, 0xff

    aget-byte v14, v5, v13

    move v15, v8

    move/from16 v16, v13

    :goto_2
    const/16 v8, 0xf

    if-ge v15, v8, :cond_6

    aget-byte v8, v5, v15

    if-nez v8, :cond_5

    move v8, v13

    goto :goto_3

    :cond_5
    const/4 v8, 0x0

    :goto_3
    and-int v16, v16, v8

    add-int/lit8 v15, v15, 0x1

    goto :goto_2

    :cond_6
    aget-byte v5, v5, v8
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne v5, v13, :cond_7

    move v5, v13

    goto :goto_4

    :cond_7
    const/4 v5, 0x0

    :goto_4
    and-int v5, v16, v5

    if-nez v5, :cond_3

    and-int/lit16 v5, v9, 0xfe

    const/16 v8, 0xfc

    if-eq v5, v8, :cond_3

    if-ne v10, v12, :cond_8

    and-int/lit16 v5, v14, 0xc0

    const/16 v8, 0x80

    if-ne v5, v8, :cond_8

    goto :goto_1

    :catch_0
    :cond_8
    const/4 v8, 0x0

    :cond_9
    :goto_5
    :try_start_2
    invoke-interface {v6, v7, v8}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    invoke-interface {v3, v6}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    goto/16 :goto_0

    :cond_a
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    invoke-static {v4, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "servers"

    invoke-interface {v4, v5, v3}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    invoke-interface {v2, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_6

    :catchall_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "code"

    const-string v5, "DNS_OPTIMIZER_DNS_DETECTION_FAILED"

    invoke-static {v3, v1, v4, v5}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v4, "message"

    const-string v5, "Current DNS servers could not be detected."

    invoke-interface {v1, v4, v5}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v4, "error"

    invoke-interface {v3, v4, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_6
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
