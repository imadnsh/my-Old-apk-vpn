.class public final synthetic Lwg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lgz2;ZLcom/facebook/react/bridge/Promise;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    iput v0, p0, Lwg;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lwg;->c:Ljava/lang/Object;

    iput-boolean p2, p0, Lwg;->b:Z

    iput-object p3, p0, Lwg;->d:Ljava/lang/Object;

    iput-object p4, p0, Lwg;->e:Ljava/lang/Object;

    iput-object p5, p0, Lwg;->f:Ljava/lang/Object;

    iput-object p6, p0, Lwg;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V
    .locals 0

    .line 2
    iput p7, p0, Lwg;->a:I

    iput-object p1, p0, Lwg;->c:Ljava/lang/Object;

    iput-object p2, p0, Lwg;->d:Ljava/lang/Object;

    iput-object p3, p0, Lwg;->e:Ljava/lang/Object;

    iput-object p4, p0, Lwg;->f:Ljava/lang/Object;

    iput-object p5, p0, Lwg;->g:Ljava/lang/Object;

    iput-boolean p6, p0, Lwg;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    iget v0, p0, Lwg;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lwg;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lgz2;

    iget-object v0, p0, Lwg;->d:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lcom/facebook/react/bridge/Promise;

    iget-object v0, p0, Lwg;->e:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, Ljava/lang/String;

    iget-object v0, p0, Lwg;->f:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Ljava/lang/String;

    const-string v9, "error"

    const-string v10, "createMap(...)"

    const-string v11, "message"

    const-string v12, "code"

    new-instance v3, LYE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lcv2;

    iget-object v5, p0, Lwg;->g:Ljava/lang/Object;

    iget-boolean v6, p0, Lwg;->b:Z

    invoke-direct/range {v1 .. v8}, Lcv2;-><init>(Lgz2;LYE1;Lcom/facebook/react/bridge/Promise;Ljava/lang/Object;ZLjava/lang/String;Ljava/lang/String;)V

    iput-object v1, v3, LYE1;->a:Ljava/lang/Object;

    :try_start_0
    iget-object v0, v2, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Lu31;

    invoke-virtual {v0, v1}, LSP0;->e(Lld1;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    move-object v1, v0

    :try_start_1
    iget-object v0, v2, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, Lu31;

    iget-object v2, v3, LYE1;->a:Ljava/lang/Object;

    if-eqz v2, :cond_3

    check-cast v2, Lld1;

    invoke-virtual {v0, v2}, LSP0;->h(Lld1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v6, :cond_1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v8, v0

    :goto_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-static {v0, v10, v12, v7}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-interface {v1, v11, v8}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v9, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v4, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    move-object v8, v0

    :goto_1
    invoke-interface {v4, v7, v8, v1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    return-void

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_3
    :try_start_2
    const-string v0, "stateObserver"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_3
    if-eqz v6, :cond_5

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_4

    goto :goto_4

    :cond_4
    move-object v8, v1

    :goto_4
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-static {v1, v10, v12, v7}, Lt92;->g(Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-interface {v2, v11, v8}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v9, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    invoke-interface {v4, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_6

    :cond_5
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_6

    goto :goto_5

    :cond_6
    move-object v8, v2

    :goto_5
    invoke-interface {v4, v7, v8, v1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_6
    throw v0

    :pswitch_0
    iget-object v0, p0, Lwg;->c:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v1, p0, Lwg;->d:Ljava/lang/Object;

    check-cast v1, Landroid/util/Pair;

    iget-object v2, p0, Lwg;->e:Ljava/lang/Object;

    move-object v6, v2

    check-cast v6, LYP0;

    iget-object v2, p0, Lwg;->f:Ljava/lang/Object;

    move-object v7, v2

    check-cast v7, LhY0;

    iget-object v2, p0, Lwg;->g:Ljava/lang/Object;

    move-object v8, v2

    check-cast v8, Ljava/io/IOException;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LGY0;

    iget-object v0, v0, LGY0;->h:LJ7;

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v4

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object v5, v1

    check-cast v5, LrY0;

    move-object v3, v0

    check-cast v3, LWM;

    iget-boolean v9, p0, Lwg;->b:Z

    invoke-virtual/range {v3 .. v9}, LWM;->i(ILrY0;LYP0;LhY0;Ljava/io/IOException;Z)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lwg;->c:Ljava/lang/Object;

    check-cast v0, LwY0;

    iget-object v1, p0, Lwg;->e:Ljava/lang/Object;

    move-object v5, v1

    check-cast v5, LYP0;

    iget-object v1, p0, Lwg;->f:Ljava/lang/Object;

    move-object v6, v1

    check-cast v6, LhY0;

    iget-object v1, p0, Lwg;->g:Ljava/lang/Object;

    move-object v7, v1

    check-cast v7, Ljava/io/IOException;

    iget v3, v0, LwY0;->a:I

    iget-object v4, v0, LwY0;->b:LrY0;

    iget-object v2, p0, Lwg;->d:Ljava/lang/Object;

    iget-boolean v8, p0, Lwg;->b:Z

    invoke-interface/range {v2 .. v8}, LxY0;->i(ILrY0;LYP0;LhY0;Ljava/io/IOException;Z)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lwg;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    iget-object v0, p0, Lwg;->d:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lcom/applovin/mediation/MaxAdFormat;

    iget-object v0, p0, Lwg;->e:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    iget-object v0, p0, Lwg;->f:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/lang/String;

    iget-object v0, p0, Lwg;->g:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Landroid/graphics/Point;

    iget-boolean v6, p0, Lwg;->b:Z

    invoke-static/range {v1 .. v6}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->i(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Point;Z)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
