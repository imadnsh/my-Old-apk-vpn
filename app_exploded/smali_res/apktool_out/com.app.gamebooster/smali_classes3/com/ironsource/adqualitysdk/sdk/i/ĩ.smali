.class public final Lcom/ironsource/adqualitysdk/sdk/i/ĩ;
.super Lcom/ironsource/adqualitysdk/sdk/i/ι;
.source "SourceFile"


# instance fields
.field public final synthetic ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ċ;


# direct methods
.method public constructor <init>(Lcom/ironsource/adqualitysdk/sdk/i/ċ;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ĩ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ċ;

    invoke-direct {p0}, Lcom/ironsource/adqualitysdk/sdk/i/ι;-><init>()V

    return-void
.end method


# virtual methods
.method public final ﾒ()V
    .locals 10

    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ĩ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ċ;

    iget-boolean v1, v0, Lcom/ironsource/adqualitysdk/sdk/i/ċ;->ﾒ:Z

    if-eqz v1, :cond_6

    iget-object v1, v0, Lcom/ironsource/adqualitysdk/sdk/i/ċ;->ﻏ:Lcom/ironsource/adqualitysdk/sdk/i/ｲ;

    iget-object v1, v1, Lcom/ironsource/adqualitysdk/sdk/i/ｲ;->ﮌ:Lcom/ironsource/adqualitysdk/sdk/i/ւ;

    iget-object v0, v0, Lcom/ironsource/adqualitysdk/sdk/i/ċ;->ﾇ:Landroid/content/Context;

    new-instance v2, Lcom/ironsource/adqualitysdk/sdk/i/ɽ;

    invoke-direct {v2, p0}, Lcom/ironsource/adqualitysdk/sdk/i/ɽ;-><init>(Lcom/ironsource/adqualitysdk/sdk/i/ĩ;)V

    iget-object v3, v1, Lcom/ironsource/adqualitysdk/sdk/i/ւ;->ﾒ:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    if-eqz v3, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/ἴ;->ﱡ()Lcom/ironsource/adqualitysdk/sdk/i/ἴ;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ironsource/adqualitysdk/sdk/i/ἴ;->ﭴ()Z

    move-result v3

    sput-boolean v3, Lcom/ironsource/adqualitysdk/sdk/i/s;->ﮉ:Z

    invoke-static {}, Lcom/ironsource/adqualitysdk/sdk/i/ἴ;->ﱡ()Lcom/ironsource/adqualitysdk/sdk/i/ἴ;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ironsource/adqualitysdk/sdk/i/ἴ;->ﭸ()Z

    move-result v3

    sput-boolean v3, Lcom/ironsource/adqualitysdk/sdk/i/ᒧ;->ﱡ:Z

    monitor-enter v1

    :try_start_0
    iget-boolean v3, v1, Lcom/ironsource/adqualitysdk/sdk/i/ւ;->ﾇ:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    if-eqz v3, :cond_1

    new-instance v0, Lcom/ironsource/adqualitysdk/sdk/i/ܬ;

    invoke-direct {v0, v2}, Lcom/ironsource/adqualitysdk/sdk/i/ܬ;-><init>(Lcom/ironsource/adqualitysdk/sdk/i/ɽ;)V

    invoke-static {v0}, Lcom/ironsource/adqualitysdk/sdk/i/n;->ﻛ(Lcom/ironsource/adqualitysdk/sdk/i/ι;)V

    return-void

    :cond_1
    sget-object v3, Lcom/ironsource/adqualitysdk/sdk/i/ᔉ;->ﾒ:Ljava/lang/String;

    new-instance v3, Ljava/util/ArrayList;

    sget-object v4, Lcom/ironsource/adqualitysdk/sdk/i/ᔉ;->ｋ:Ljava/util/Map;

    invoke-interface {v4}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-direct {v4}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    sget-object v6, Lcom/ironsource/adqualitysdk/sdk/i/ᔉ;->ｋ:Ljava/util/Map;

    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    if-eqz v6, :cond_2

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_3
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/ironsource/adqualitysdk/sdk/i/ʇ;

    invoke-static {v8}, Lcom/ironsource/adqualitysdk/sdk/i/ᔉ;->ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ʇ;)Z

    move-result v9

    if-eqz v9, :cond_3

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    invoke-interface {v4, v5, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_5
    invoke-virtual {v1, v0, v2, v4}, Lcom/ironsource/adqualitysdk/sdk/i/ւ;->ﾒ(Landroid/content/Context;Lcom/ironsource/adqualitysdk/sdk/i/ɽ;Ljava/util/LinkedHashMap;)V

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0

    :cond_6
    :goto_2
    return-void
.end method
