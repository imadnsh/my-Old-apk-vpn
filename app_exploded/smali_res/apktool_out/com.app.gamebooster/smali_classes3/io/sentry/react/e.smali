.class public final synthetic Lio/sentry/react/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/I1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/bridge/ReadableMap;


# direct methods
.method public synthetic constructor <init>(ILcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    iput p1, p0, Lio/sentry/react/e;->a:I

    iput-object p2, p0, Lio/sentry/react/e;->b:Lcom/facebook/react/bridge/ReadableMap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final h(Lio/sentry/f0;)V
    .locals 9

    iget v0, p0, Lio/sentry/react/e;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/react/e;->b:Lcom/facebook/react/bridge/ReadableMap;

    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableMap;->toHashMap()Ljava/util/HashMap;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Lio/sentry/W1;

    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lio/sentry/W1;-><init>(Ljava/lang/Object;I)V

    goto :goto_1

    :cond_0
    new-instance v1, Lio/sentry/W1;

    new-instance v2, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Lio/sentry/W1;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    new-instance v4, Lio/sentry/U1;

    invoke-direct {v4, v3, v2}, Lio/sentry/U1;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v1, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    move-object v0, v1

    :goto_1
    invoke-interface {p1, v0}, Lio/sentry/f0;->O(Lio/sentry/W1;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/react/e;->b:Lcom/facebook/react/bridge/ReadableMap;

    sget-object v1, Lio/sentry/react/g;->r:Lio/sentry/react/b;

    const-string v2, "react-native"

    const-string v3, "timestamp"

    :try_start_0
    invoke-static {v0}, Lio/sentry/react/c;->c(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/HashMap;

    move-result-object v4

    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    instance-of v6, v5, Ljava/lang/Number;

    if-eqz v6, :cond_3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v5

    const-wide v7, 0x408f400000000000L    # 1000.0

    mul-double/2addr v5, v7

    double-to-long v5, v5

    new-instance v7, Ljava/util/Date;

    invoke-direct {v7, v5, v6}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v7}, Ljava/util/Date;->getTime()J

    move-result-wide v5

    invoke-static {v5, v6}, Lio/sentry/config/a;->E(J)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v4, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :catch_0
    move-exception v3

    goto :goto_3

    :cond_3
    :goto_2
    new-instance v3, Lio/sentry/util/i;

    invoke-direct {v3, v4}, Lio/sentry/util/i;-><init>(Ljava/util/Map;)V

    invoke-static {v3, v1}, Lio/sentry/f;->b(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/g;

    move-result-object v3

    iget-object v4, v3, Lio/sentry/g;->i:Lio/sentry/t2;

    if-nez v4, :cond_4

    sget-object v4, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    iput-object v4, v3, Lio/sentry/g;->i:Lio/sentry/t2;

    :cond_4
    iget-object v4, v3, Lio/sentry/g;->h:Ljava/lang/String;

    if-nez v4, :cond_5

    iput-object v2, v3, Lio/sentry/g;->h:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :goto_3
    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v5, "Failed to deserialize breadcrumb from map."

    invoke-virtual {v1, v4, v5, v3}, Lio/sentry/react/b;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v3, Lio/sentry/g;

    invoke-direct {v3}, Lio/sentry/g;-><init>()V

    iput-object v2, v3, Lio/sentry/g;->h:Ljava/lang/String;

    :cond_5
    :goto_4
    invoke-interface {p1, v3}, Lio/sentry/f0;->e(Lio/sentry/g;)V

    const-string v1, "to"

    const-string v2, "category"

    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_6

    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_5

    :cond_6
    move-object v2, v4

    :goto_5
    if-eqz v2, :cond_a

    const-string v3, "navigation"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_7

    :cond_7
    const-string v2, "data"

    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v0

    goto :goto_6

    :cond_8
    move-object v0, v4

    :goto_6
    if-nez v0, :cond_9

    goto :goto_7

    :cond_9
    :try_start_1
    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    :cond_a
    :goto_7
    if-eqz v4, :cond_b

    invoke-interface {p1, v4}, Lio/sentry/f0;->M(Ljava/lang/String;)V

    :cond_b
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
