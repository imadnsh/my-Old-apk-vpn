.class public final Lsr0;
.super Lnm;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public synthetic constructor <init>(ILcom/facebook/react/bridge/Promise;)V
    .locals 0

    iput p1, p0, Lsr0;->a:I

    iput-object p2, p0, Lsr0;->b:Lcom/facebook/react/bridge/Promise;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final d(LNJ;)V
    .locals 2

    iget v0, p0, Lsr0;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lt0;

    invoke-virtual {p1}, Lt0;->c()Ljava/lang/Throwable;

    move-result-object p1

    iget-object v0, p0, Lsr0;->b:Lcom/facebook/react/bridge/Promise;

    const-string v1, "E_GET_SIZE_FAILURE"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :pswitch_0
    check-cast p1, Lt0;

    invoke-virtual {p1}, Lt0;->c()Ljava/lang/Throwable;

    move-result-object p1

    iget-object v0, p0, Lsr0;->b:Lcom/facebook/react/bridge/Promise;

    const-string v1, "E_GET_SIZE_FAILURE"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final e(Lt0;)V
    .locals 7

    iget v0, p0, Lsr0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, Lt0;->f()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    invoke-interface {p1}, LNJ;->getResult()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LAN;

    const-string v0, "E_GET_SIZE_FAILURE"

    iget-object v1, p0, Lsr0;->b:Lcom/facebook/react/bridge/Promise;

    if-eqz p1, :cond_1

    :try_start_0
    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LVy;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "createMap(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v4, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    const-string v5, "width"

    invoke-interface {v2}, LVy;->getWidth()I

    move-result v6

    invoke-virtual {v4, v5, v6}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;I)V

    const-string v5, "height"

    invoke-interface {v2}, LVy;->getHeight()I

    move-result v2

    invoke-virtual {v4, v5, v2}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;I)V

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    invoke-virtual {p1}, LAN;->close()V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_1

    :catch_0
    move-exception v2

    :try_start_1
    invoke-interface {v1, v0, v2}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :goto_1
    invoke-virtual {p1}, LAN;->close()V

    throw v0

    :cond_1
    const-string p1, "Failed to get the size of the image"

    invoke-interface {v1, v0, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    return-void

    :pswitch_0
    invoke-virtual {p1}, Lt0;->f()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_5

    :cond_2
    invoke-interface {p1}, LNJ;->getResult()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LAN;

    const-string v0, "E_GET_SIZE_FAILURE"

    iget-object v1, p0, Lsr0;->b:Lcom/facebook/react/bridge/Promise;

    if-eqz p1, :cond_3

    :try_start_2
    invoke-virtual {p1}, LAN;->p()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LVy;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "createMap(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v4, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    const-string v5, "width"

    invoke-interface {v2}, LVy;->getWidth()I

    move-result v6

    invoke-virtual {v4, v5, v6}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;I)V

    const-string v5, "height"

    invoke-interface {v2}, LVy;->getHeight()I

    move-result v2

    invoke-virtual {v4, v5, v2}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;I)V

    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_3
    invoke-virtual {p1}, LAN;->close()V

    goto :goto_5

    :catchall_1
    move-exception v0

    goto :goto_4

    :catch_1
    move-exception v2

    :try_start_3
    invoke-interface {v1, v0, v2}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_3

    :goto_4
    invoke-virtual {p1}, LAN;->close()V

    throw v0

    :cond_3
    const-string p1, "Failed to get the size of the image"

    invoke-interface {v1, v0, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    :goto_5
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
