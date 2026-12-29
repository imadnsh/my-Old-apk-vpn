.class public final Lhy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lhy2;->a:I

    iput-object p2, p0, Lhy2;->b:Ljava/lang/Object;

    iput-object p3, p0, Lhy2;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ZLjava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lhy2;->a:I

    iput-object p1, p0, Lhy2;->c:Ljava/lang/Object;

    iput-object p3, p0, Lhy2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a()V
    .locals 11

    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :try_start_0
    iget-object v2, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v2, LmA2;

    iget-wide v2, v2, LmA2;->r:J

    const-wide/16 v4, -0x1

    cmp-long v2, v2, v4

    if-nez v2, :cond_0

    iget-object v2, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v2, LmA2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v2, LmA2;->r:J

    goto :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_e

    :cond_0
    :goto_0
    iget-object v2, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v2, LmA2;

    invoke-static {}, LTz2;->b()LTz2;

    move-result-object v3

    iput-object v3, v2, LmA2;->n:LTz2;

    iget-object v2, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v2, LmA2;

    iget-object v2, v2, LmA2;->n:LTz2;

    monitor-enter v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iput-boolean v0, v2, LTz2;->j:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    :try_start_2
    monitor-exit v2

    iget-object v2, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v2, LmA2;

    iget-object v2, v2, LmA2;->n:LTz2;

    monitor-enter v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :try_start_3
    iput-boolean v0, v2, LTz2;->m:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    :try_start_4
    monitor-exit v2

    sget-boolean v2, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->z:Z

    if-eqz v2, :cond_1

    const-string v0, "! ThroughputModule::IS_ACTIVE_WIFI_SPEED_TEST == true. SKIP DATA "

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object v2, p0, Lhy2;->b:Ljava/lang/Object;

    check-cast v2, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    const/4 v3, 0x0

    aget-object v2, v2, v3

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->B()Ljava/lang/Integer;

    move-result-object v4

    iget-object v5, p0, Lhy2;->b:Ljava/lang/Object;

    check-cast v5, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    array-length v6, v5

    move v7, v3

    :goto_1
    if-ge v7, v6, :cond_3

    aget-object v8, v5, v7

    iget v9, v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v10

    if-ne v9, v10, :cond_2

    move-object v2, v8

    goto :goto_2

    :cond_2
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_3
    :goto_2
    if-nez v2, :cond_4

    const-string v0, "! ThroughputModule::pState == NULL"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_4
    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget v5, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    iput v5, v4, LmA2;->q:I

    iget-object v2, v2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tActiveConnection:Ljava/lang/String;

    sget-boolean v4, Lcom/speedchecker/android/sdk/Services/PassiveMeasurementsService;->y:Z

    if-nez v4, :cond_5

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "_NOACTIVE"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :cond_5
    :try_start_5
    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v5, v4, LmA2;->o:Lcom/speedchecker/android/sdk/Models/Config/Config;

    if-nez v5, :cond_6

    iget-object v5, v4, LmA2;->a:Landroid/content/Context;

    invoke-static {v5}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v5

    invoke-virtual {v5}, LDz2;->B()Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v5

    iput-object v5, v4, LmA2;->o:Lcom/speedchecker/android/sdk/Models/Config/Config;

    goto :goto_3

    :catch_1
    move-exception v3

    goto :goto_4

    :cond_6
    :goto_3
    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v4, v4, LmA2;->o:Lcom/speedchecker/android/sdk/Models/Config/Config;

    if-eqz v4, :cond_8

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v4

    if-eqz v4, :cond_8

    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v4, v4, LmA2;->o:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v4

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v4

    if-eqz v4, :cond_8

    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v5, v4, LmA2;->o:Lcom/speedchecker/android/sdk/Models/Config/Config;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v5

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v5

    iget-object v6, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v6, LmA2;

    iget-object v6, v6, LmA2;->a:Landroid/content/Context;

    invoke-virtual {v5, v6}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getSendThroughputDetailResults(Landroid/content/Context;)I

    move-result v5

    if-ne v5, v0, :cond_7

    move v3, v0

    :cond_7
    iput-boolean v3, v4, LmA2;->p:Z
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    goto :goto_5

    :goto_4
    :try_start_6
    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_8
    :goto_5
    iget-object v3, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v3, LmA2;

    iget-object v3, v3, LmA2;->n:LTz2;

    monitor-enter v3
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    :try_start_7
    iget-wide v4, v3, LTz2;->f:D
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :try_start_8
    monitor-exit v3

    double-to-int v3, v4

    if-ltz v3, :cond_b

    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v4, v4, LmA2;->d:Ljava/util/HashMap;

    invoke-virtual {v4, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_9

    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v5, v4, LmA2;->d:Ljava/util/HashMap;

    invoke-virtual {v5, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/HashMap;

    iput-object v5, v4, LmA2;->b:Ljava/util/HashMap;

    goto :goto_6

    :cond_9
    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    iput-object v5, v4, LmA2;->b:Ljava/util/HashMap;

    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v5, v4, LmA2;->d:Ljava/util/HashMap;

    iget-object v4, v4, LmA2;->b:Ljava/util/HashMap;

    invoke-virtual {v5, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_6
    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v4, v4, LmA2;->b:Ljava/util/HashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a

    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v4, v4, LmA2;->b:Ljava/util/HashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v4, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_7

    :cond_a
    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v4, v4, LmA2;->b:Ljava/util/HashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iget-object v6, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v6, LmA2;

    iget-object v6, v6, LmA2;->b:Ljava/util/HashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v6, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    add-int/2addr v3, v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    :goto_7
    iget-object v3, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v3, LmA2;

    iget-object v3, v3, LmA2;->n:LTz2;

    monitor-enter v3
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    :try_start_9
    iget-wide v4, v3, LTz2;->g:D
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    :try_start_a
    monitor-exit v3

    double-to-int v3, v4

    if-ltz v3, :cond_e

    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v4, v4, LmA2;->e:Ljava/util/HashMap;

    invoke-virtual {v4, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_c

    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v5, v4, LmA2;->e:Ljava/util/HashMap;

    invoke-virtual {v5, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/HashMap;

    iput-object v5, v4, LmA2;->c:Ljava/util/HashMap;

    goto :goto_8

    :cond_c
    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    iput-object v5, v4, LmA2;->c:Ljava/util/HashMap;

    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v5, v4, LmA2;->e:Ljava/util/HashMap;

    iget-object v4, v4, LmA2;->c:Ljava/util/HashMap;

    invoke-virtual {v5, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_8
    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v4, v4, LmA2;->c:Ljava/util/HashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_d

    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v4, v4, LmA2;->c:Ljava/util/HashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v4, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_9

    :cond_d
    iget-object v4, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LmA2;

    iget-object v4, v4, LmA2;->c:Ljava/util/HashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iget-object v6, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v6, LmA2;

    iget-object v6, v6, LmA2;->c:Ljava/util/HashMap;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v6, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    add-int/2addr v3, v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_e
    :goto_9
    iget-object v3, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v3, LmA2;

    iget-boolean v4, v3, LmA2;->p:Z

    if-eqz v4, :cond_16

    iget-object v3, v3, LmA2;->n:LTz2;

    invoke-virtual {v3}, LTz2;->e()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_f
    :goto_a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_12

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->intValue()I

    move-result v4

    if-ltz v4, :cond_f

    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v5, v5, LmA2;->h:Ljava/util/HashMap;

    invoke-virtual {v5, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_10

    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v6, v5, LmA2;->h:Ljava/util/HashMap;

    invoke-virtual {v6, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/HashMap;

    iput-object v6, v5, LmA2;->f:Ljava/util/HashMap;

    goto :goto_b

    :cond_10
    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    iput-object v6, v5, LmA2;->f:Ljava/util/HashMap;

    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v6, v5, LmA2;->h:Ljava/util/HashMap;

    iget-object v5, v5, LmA2;->f:Ljava/util/HashMap;

    invoke-virtual {v6, v2, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_b
    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v5, v5, LmA2;->f:Ljava/util/HashMap;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_11

    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v5, v5, LmA2;->f:Ljava/util/HashMap;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v5, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    :cond_11
    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v5, v5, LmA2;->f:Ljava/util/HashMap;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iget-object v7, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v7, LmA2;

    iget-object v7, v7, LmA2;->f:Ljava/util/HashMap;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v7, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    add-int/2addr v4, v0

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v5, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_a

    :cond_12
    iget-object v3, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v3, LmA2;

    iget-object v3, v3, LmA2;->n:LTz2;

    invoke-virtual {v3}, LTz2;->f()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_13
    :goto_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_17

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->intValue()I

    move-result v4

    if-ltz v4, :cond_13

    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v5, v5, LmA2;->i:Ljava/util/HashMap;

    invoke-virtual {v5, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_14

    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v6, v5, LmA2;->i:Ljava/util/HashMap;

    invoke-virtual {v6, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/HashMap;

    iput-object v6, v5, LmA2;->g:Ljava/util/HashMap;

    goto :goto_d

    :cond_14
    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    iput-object v6, v5, LmA2;->g:Ljava/util/HashMap;

    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v6, v5, LmA2;->i:Ljava/util/HashMap;

    iget-object v5, v5, LmA2;->g:Ljava/util/HashMap;

    invoke-virtual {v6, v2, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_d
    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v5, v5, LmA2;->g:Ljava/util/HashMap;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15

    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v5, v5, LmA2;->g:Ljava/util/HashMap;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v5, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_c

    :cond_15
    iget-object v5, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LmA2;

    iget-object v5, v5, LmA2;->g:Ljava/util/HashMap;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iget-object v7, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v7, LmA2;

    iget-object v7, v7, LmA2;->g:Ljava/util/HashMap;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v7, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    add-int/2addr v4, v0

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v5, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_c

    :cond_16
    iget-object v0, v3, LmA2;->n:LTz2;

    invoke-virtual {v0}, LTz2;->e()Ljava/util/ArrayList;

    iget-object v0, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LmA2;

    iget-object v0, v0, LmA2;->n:LTz2;

    invoke-virtual {v0}, LTz2;->f()Ljava/util/ArrayList;

    :cond_17
    iget-object v0, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LmA2;

    iget-object v0, v0, LmA2;->n:LTz2;

    monitor-enter v0
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_0

    :try_start_b
    new-instance v1, Ljava/util/ArrayList;

    iget-object v3, v0, LTz2;->k:Ljava/util/ArrayList;

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object v3, v0, LTz2;->k:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    :try_start_c
    monitor-exit v0

    iget-object v0, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LmA2;

    iget-object v0, v0, LmA2;->n:LTz2;

    monitor-enter v0
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_0

    :try_start_d
    new-instance v3, Ljava/util/ArrayList;

    iget-object v4, v0, LTz2;->l:Ljava/util/ArrayList;

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object v4, v0, LTz2;->l:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    :try_start_e
    monitor-exit v0

    iget-object v0, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LmA2;

    iget-object v0, v0, LmA2;->j:Ljava/util/HashMap;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_18

    iget-object v0, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LmA2;

    iget-object v0, v0, LmA2;->j:Ljava/util/HashMap;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_19

    :cond_18
    iget-object v0, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LmA2;

    iget-object v0, v0, LmA2;->j:Ljava/util/HashMap;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_19
    iget-object v0, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LmA2;

    iget-object v0, v0, LmA2;->j:Ljava/util/HashMap;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object v0, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LmA2;

    iget-object v0, v0, LmA2;->k:Ljava/util/HashMap;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1a

    iget-object v0, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LmA2;

    iget-object v0, v0, LmA2;->k:Ljava/util/HashMap;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1b

    :cond_1a
    iget-object v0, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LmA2;

    iget-object v0, v0, LmA2;->k:Ljava/util/HashMap;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1b
    iget-object v0, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LmA2;

    iget-object v0, v0, LmA2;->k:Ljava/util/HashMap;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_0

    goto :goto_f

    :catchall_0
    move-exception v1

    :try_start_f
    monitor-exit v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    :try_start_10
    throw v1
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_0

    :catchall_1
    move-exception v1

    :try_start_11
    monitor-exit v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    :try_start_12
    throw v1
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_0

    :catchall_2
    move-exception v0

    :try_start_13
    monitor-exit v3
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_2

    :try_start_14
    throw v0
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_0

    :catchall_3
    move-exception v0

    :try_start_15
    monitor-exit v3
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_3

    :try_start_16
    throw v0
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_0

    :catchall_4
    move-exception v0

    :try_start_17
    monitor-exit v2
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_4

    :try_start_18
    throw v0
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_0

    :catchall_5
    move-exception v0

    :try_start_19
    monitor-exit v2
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_5

    :try_start_1a
    throw v0
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_0

    :goto_e
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_f
    return-void
.end method

.method private final b()V
    .locals 21

    move-object/from16 v1, p0

    :try_start_0
    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LxA2;

    iget-wide v2, v0, LxA2;->a:J

    const-wide/16 v4, -0x1

    cmp-long v0, v2, v4

    if-nez v0, :cond_0

    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LxA2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, LxA2;->a:J

    goto :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_26

    :cond_0
    :goto_0
    iget-object v0, v1, Lhy2;->b:Ljava/lang/Object;

    check-cast v0, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    array-length v2, v0

    const/4 v3, 0x0

    move v6, v3

    :goto_1
    if-ge v6, v2, :cond_52

    aget-object v7, v0, v6

    iget-object v8, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v8, LxA2;

    iget-object v8, v8, LxA2;->e:Ljava/util/HashMap;

    iget v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    iget-object v8, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v8, LxA2;

    iget-object v8, v8, LxA2;->e:Ljava/util/HashMap;

    iget v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    if-nez v8, :cond_2

    :cond_1
    iget-object v8, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v8, LxA2;

    iget-object v8, v8, LxA2;->e:Ljava/util/HashMap;

    iget v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    new-instance v10, LuA2;

    invoke-direct {v10}, LuA2;-><init>()V

    invoke-virtual {v8, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    iget-object v8, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v8, LxA2;

    iget-object v8, v8, LxA2;->e:Ljava/util/HashMap;

    iget v9, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LuA2;

    sget-object v9, LxA2;->f:Ljava/util/HashMap;

    iget v10, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3

    iget v10, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_4

    :cond_3
    iget v10, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    new-instance v11, LvA2;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    new-instance v12, Ljava/util/Stack;

    invoke-direct {v12}, Ljava/util/Stack;-><init>()V

    iput-object v12, v11, LvA2;->a:Ljava/util/Stack;

    iput-boolean v3, v11, LvA2;->b:Z

    const/4 v12, -0x1

    iput v12, v11, LvA2;->c:I

    invoke-virtual {v9, v10, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    iget v10, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LvA2;

    const v10, 0x7fffffff

    iput v10, v8, LuA2;->o:I

    iput v10, v8, LuA2;->n:I

    iput v10, v8, LuA2;->r:I

    iput v10, v8, LuA2;->p:I

    iput v10, v8, LuA2;->q:I

    iget v11, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceState:I

    const/4 v12, 0x1

    if-ne v11, v12, :cond_5

    move v11, v12

    goto :goto_2

    :cond_5
    move v11, v3

    :goto_2
    iput-boolean v11, v8, LuA2;->m:Z

    iget-boolean v11, v8, LuA2;->m:Z

    if-eqz v11, :cond_6

    iget-object v11, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v11, LxA2;

    iget-object v11, v11, LxA2;->c:Landroid/content/Context;

    invoke-static {v11}, LSw2;->S(Landroid/content/Context;)Z

    move-result v11

    if-eqz v11, :cond_6

    new-instance v11, Landroid/os/Bundle;

    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    const-string v13, "state"

    const-string v14, "PM_OOS"

    invoke-virtual {v11, v13, v14}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v13, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v13, LxA2;

    iget-object v13, v13, LxA2;->c:Landroid/content/Context;

    invoke-static {v13, v11}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    :cond_6
    iget-object v11, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    if-eqz v11, :cond_b

    invoke-virtual {v11}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmRssi()Ljava/lang/Integer;

    move-result-object v13

    if-eqz v13, :cond_7

    invoke-virtual {v11}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmRssi()Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    iput v13, v8, LuA2;->q:I

    :cond_7
    invoke-virtual {v11}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmBer()Ljava/lang/Integer;

    move-result-object v13

    if-eqz v13, :cond_8

    invoke-virtual {v11}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmBer()Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    iput v13, v8, LuA2;->p:I

    :cond_8
    invoke-virtual {v11}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getWcdmaRscp()Ljava/lang/Integer;

    move-result-object v13

    if-eqz v13, :cond_9

    invoke-virtual {v11}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getWcdmaRscp()Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    iput v13, v8, LuA2;->r:I

    :cond_9
    invoke-virtual {v11}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrp()Ljava/lang/Integer;

    move-result-object v13

    if-eqz v13, :cond_a

    invoke-virtual {v11}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrp()Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    iput v13, v8, LuA2;->n:I

    :cond_a
    invoke-virtual {v11}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrq()Ljava/lang/Integer;

    move-result-object v13

    if-eqz v13, :cond_c

    invoke-virtual {v11}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrq()Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v11

    iput v11, v8, LuA2;->o:I

    goto :goto_3

    :cond_b
    iget v11, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI_RAW:I

    iput v11, v8, LuA2;->q:I

    iget v11, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER_RAW:I

    iput v11, v8, LuA2;->p:I

    iget v11, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP_RAW:I

    iput v11, v8, LuA2;->r:I

    iget v11, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP_RAW:I

    iput v11, v8, LuA2;->n:I

    iget v11, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ_RAW:I

    iput v11, v8, LuA2;->o:I

    iget v11, v8, LuA2;->p:I

    const/16 v13, 0x63

    if-ne v11, v13, :cond_c

    iput v10, v8, LuA2;->p:I

    :cond_c
    :goto_3
    iget v11, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    iget v13, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    if-ne v13, v10, :cond_d

    iget v13, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCallState:I

    :cond_d
    if-eq v11, v10, :cond_e

    if-ne v13, v10, :cond_f

    :cond_e
    move v13, v3

    goto/16 :goto_25

    :cond_f
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->y()Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    iget v7, v7, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    const/4 v15, 0x2

    if-eq v14, v7, :cond_10

    if-ne v13, v15, :cond_10

    move v13, v3

    :cond_10
    if-eqz v11, :cond_11

    iput v11, v8, LuA2;->E:I

    :cond_11
    if-ne v13, v15, :cond_12

    iget v7, v8, LuA2;->l:I

    add-int/2addr v7, v12

    iput v7, v8, LuA2;->l:I

    :cond_12
    const-wide/32 v4, 0x7fffffff

    if-eq v13, v15, :cond_14

    if-ne v13, v12, :cond_13

    goto :goto_4

    :cond_13
    move/from16 v18, v11

    move/from16 v16, v12

    move v14, v13

    goto :goto_6

    :cond_14
    :goto_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v16

    move v7, v12

    move v14, v13

    iget-wide v12, v8, LuA2;->z:J

    sub-long v16, v16, v12

    const-wide/16 v12, 0x7530

    cmp-long v16, v16, v12

    if-gez v16, :cond_15

    move/from16 v16, v7

    iget v7, v8, LuA2;->f:I

    add-int/lit8 v7, v7, 0x1

    iput v7, v8, LuA2;->f:I

    iput-wide v4, v8, LuA2;->z:J

    goto :goto_5

    :cond_15
    move/from16 v16, v7

    :goto_5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    move-wide/from16 v19, v12

    iget-wide v12, v8, LuA2;->A:J

    sub-long v17, v17, v12

    cmp-long v7, v17, v19

    if-gez v7, :cond_16

    iget v7, v8, LuA2;->g:I

    add-int/lit8 v7, v7, 0x1

    iput v7, v8, LuA2;->g:I

    iput-wide v4, v8, LuA2;->A:J

    :cond_16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    move/from16 v18, v11

    iget-wide v10, v8, LuA2;->B:J

    sub-long/2addr v12, v10

    cmp-long v7, v12, v19

    if-gez v7, :cond_17

    iget v7, v8, LuA2;->h:I

    add-int/lit8 v7, v7, 0x1

    iput v7, v8, LuA2;->h:I

    iput-wide v4, v8, LuA2;->B:J

    :cond_17
    :goto_6
    iget v7, v8, LuA2;->q:I

    const v10, 0x7fffffff

    if-eq v7, v10, :cond_18

    iget v7, v8, LuA2;->q:I

    const/16 v10, -0x5f

    if-lt v7, v10, :cond_19

    :cond_18
    iget v7, v8, LuA2;->p:I

    const v10, 0x7fffffff

    if-eq v7, v10, :cond_1a

    iget v7, v8, LuA2;->p:I

    const/4 v10, 0x4

    if-le v7, v10, :cond_1a

    :cond_19
    move/from16 v10, v16

    goto :goto_7

    :cond_1a
    move v10, v3

    :goto_7
    if-eqz v10, :cond_1c

    invoke-static/range {v18 .. v18}, LSw2;->t(I)Z

    move-result v7

    if-eqz v7, :cond_1c

    if-ne v14, v15, :cond_1c

    iget-boolean v7, v8, LuA2;->w:Z

    if-eqz v7, :cond_1b

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    iput-wide v11, v8, LuA2;->t:J

    :cond_1b
    move/from16 v7, v16

    iput-boolean v7, v8, LuA2;->w:Z

    goto :goto_8

    :cond_1c
    iput-boolean v3, v8, LuA2;->w:Z

    :goto_8
    if-ne v14, v15, :cond_1e

    iget-boolean v11, v8, LuA2;->m:Z

    if-eqz v11, :cond_1e

    invoke-static/range {v18 .. v18}, LSw2;->t(I)Z

    move-result v11

    if-nez v11, :cond_1d

    iget v11, v8, LuA2;->E:I

    invoke-static {v11}, LSw2;->t(I)Z

    move-result v11

    if-eqz v11, :cond_1e

    :cond_1d
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    iput-wide v11, v8, LuA2;->t:J

    :cond_1e
    iget v11, v8, LuA2;->r:I

    const v12, 0x7fffffff

    if-eq v11, v12, :cond_1f

    iget v11, v8, LuA2;->r:I

    const/16 v12, -0x63

    if-ge v11, v12, :cond_1f

    const/4 v11, 0x1

    goto :goto_9

    :cond_1f
    move v11, v3

    :goto_9
    if-eqz v11, :cond_21

    invoke-static/range {v18 .. v18}, LSw2;->A(I)Z

    move-result v12

    if-eqz v12, :cond_21

    if-ne v14, v15, :cond_21

    iget-boolean v12, v8, LuA2;->x:Z

    if-eqz v12, :cond_20

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    iput-wide v12, v8, LuA2;->u:J

    :cond_20
    const/4 v7, 0x1

    iput-boolean v7, v8, LuA2;->x:Z

    goto :goto_a

    :cond_21
    iput-boolean v3, v8, LuA2;->x:Z

    :goto_a
    if-ne v14, v15, :cond_23

    iget-boolean v12, v8, LuA2;->m:Z

    if-eqz v12, :cond_23

    invoke-static/range {v18 .. v18}, LSw2;->A(I)Z

    move-result v12

    if-nez v12, :cond_22

    iget v12, v8, LuA2;->E:I

    invoke-static {v12}, LSw2;->A(I)Z

    move-result v12

    if-eqz v12, :cond_23

    :cond_22
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    iput-wide v12, v8, LuA2;->u:J

    :cond_23
    iget v12, v8, LuA2;->n:I

    const v13, 0x7fffffff

    if-eq v12, v13, :cond_24

    iget v12, v8, LuA2;->n:I

    const/16 v13, -0x71

    if-lt v12, v13, :cond_25

    :cond_24
    iget v12, v8, LuA2;->o:I

    const v13, 0x7fffffff

    if-eq v12, v13, :cond_26

    iget v12, v8, LuA2;->o:I

    const/16 v13, -0x12

    if-ge v12, v13, :cond_26

    :cond_25
    const/4 v12, 0x1

    goto :goto_b

    :cond_26
    move v12, v3

    :goto_b
    if-eqz v12, :cond_28

    invoke-static/range {v18 .. v18}, LSw2;->H(I)Z

    move-result v13

    if-eqz v13, :cond_28

    if-ne v14, v15, :cond_28

    iget-boolean v13, v8, LuA2;->y:Z

    if-eqz v13, :cond_27

    move-wide/from16 v16, v4

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-wide v4, v8, LuA2;->v:J

    :goto_c
    const/4 v7, 0x1

    goto :goto_d

    :cond_27
    move-wide/from16 v16, v4

    goto :goto_c

    :goto_d
    iput-boolean v7, v8, LuA2;->y:Z

    goto :goto_e

    :cond_28
    move-wide/from16 v16, v4

    iput-boolean v3, v8, LuA2;->y:Z

    :goto_e
    if-ne v14, v15, :cond_2a

    iget-boolean v4, v8, LuA2;->m:Z

    if-eqz v4, :cond_2a

    invoke-static/range {v18 .. v18}, LSw2;->H(I)Z

    move-result v4

    if-nez v4, :cond_29

    iget v4, v8, LuA2;->E:I

    invoke-static {v4}, LSw2;->H(I)Z

    move-result v4

    if-eqz v4, :cond_2a

    :cond_29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-wide v4, v8, LuA2;->v:J

    :cond_2a
    if-ne v14, v15, :cond_33

    iget-boolean v4, v8, LuA2;->m:Z

    if-eqz v4, :cond_33

    iget-wide v4, v8, LuA2;->C:J

    cmp-long v4, v4, v16

    if-nez v4, :cond_2b

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-wide v4, v8, LuA2;->C:J

    :cond_2b
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    move-wide/from16 v19, v4

    iget-wide v3, v8, LuA2;->C:J

    sub-long v4, v19, v3

    const-wide/16 v19, 0xfa0

    cmp-long v3, v4, v19

    if-ltz v3, :cond_32

    invoke-static/range {v18 .. v18}, LSw2;->t(I)Z

    move-result v3

    if-nez v3, :cond_31

    iget v3, v8, LuA2;->E:I

    invoke-static {v3}, LSw2;->t(I)Z

    move-result v3

    if-eqz v3, :cond_2c

    goto :goto_12

    :cond_2c
    invoke-static/range {v18 .. v18}, LSw2;->A(I)Z

    move-result v3

    if-nez v3, :cond_30

    iget v3, v8, LuA2;->E:I

    invoke-static {v3}, LSw2;->A(I)Z

    move-result v3

    if-eqz v3, :cond_2d

    goto :goto_11

    :cond_2d
    invoke-static/range {v18 .. v18}, LSw2;->H(I)Z

    move-result v3

    if-nez v3, :cond_2f

    iget v3, v8, LuA2;->E:I

    invoke-static {v3}, LSw2;->H(I)Z

    move-result v3

    if-eqz v3, :cond_2e

    goto :goto_10

    :cond_2e
    :goto_f
    move-wide/from16 v3, v16

    goto :goto_13

    :cond_2f
    :goto_10
    iget v3, v8, LuA2;->h:I

    const/4 v7, 0x1

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->h:I

    goto :goto_f

    :cond_30
    :goto_11
    iget v3, v8, LuA2;->g:I

    const/4 v7, 0x1

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->g:I

    goto :goto_f

    :cond_31
    :goto_12
    iget v3, v8, LuA2;->f:I

    const/4 v7, 0x1

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->f:I

    goto :goto_f

    :goto_13
    iput-wide v3, v8, LuA2;->C:J

    :cond_32
    const-wide/32 v3, 0x7fffffff

    goto :goto_14

    :cond_33
    const-wide/32 v3, 0x7fffffff

    iput-wide v3, v8, LuA2;->C:J

    :goto_14
    if-nez v14, :cond_3a

    iget-boolean v5, v8, LuA2;->m:Z

    if-eqz v5, :cond_3a

    move-wide/from16 v16, v3

    iget-wide v3, v8, LuA2;->D:J

    cmp-long v3, v3, v16

    if-eqz v3, :cond_3a

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    move v5, v14

    iget-wide v13, v8, LuA2;->D:J

    sub-long/2addr v3, v13

    const-wide/16 v13, 0x2710

    cmp-long v3, v3, v13

    if-gtz v3, :cond_3b

    invoke-static/range {v18 .. v18}, LSw2;->t(I)Z

    move-result v3

    if-nez v3, :cond_39

    iget v3, v8, LuA2;->E:I

    invoke-static {v3}, LSw2;->t(I)Z

    move-result v3

    if-eqz v3, :cond_34

    goto :goto_18

    :cond_34
    invoke-static/range {v18 .. v18}, LSw2;->A(I)Z

    move-result v3

    if-nez v3, :cond_38

    iget v3, v8, LuA2;->E:I

    invoke-static {v3}, LSw2;->A(I)Z

    move-result v3

    if-eqz v3, :cond_35

    goto :goto_17

    :cond_35
    invoke-static/range {v18 .. v18}, LSw2;->H(I)Z

    move-result v3

    if-nez v3, :cond_37

    iget v3, v8, LuA2;->E:I

    invoke-static {v3}, LSw2;->H(I)Z

    move-result v3

    if-eqz v3, :cond_36

    goto :goto_16

    :cond_36
    :goto_15
    const-wide/32 v3, 0x7fffffff

    goto :goto_19

    :cond_37
    :goto_16
    iget v3, v8, LuA2;->h:I

    const/4 v7, 0x1

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->h:I

    goto :goto_15

    :cond_38
    :goto_17
    iget v3, v8, LuA2;->g:I

    const/4 v7, 0x1

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->g:I

    goto :goto_15

    :cond_39
    :goto_18
    iget v3, v8, LuA2;->f:I

    const/4 v7, 0x1

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->f:I

    goto :goto_15

    :goto_19
    iput-wide v3, v8, LuA2;->D:J

    goto :goto_1a

    :cond_3a
    move v5, v14

    :cond_3b
    :goto_1a
    if-nez v5, :cond_3e

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iget-wide v13, v8, LuA2;->t:J

    sub-long/2addr v3, v13

    const-wide/16 v13, 0x1388

    cmp-long v3, v3, v13

    if-gtz v3, :cond_3c

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v8, LuA2;->z:J

    const-wide/16 v3, -0x1

    iput-wide v3, v8, LuA2;->t:J

    :cond_3c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    move-wide/from16 v16, v13

    iget-wide v13, v8, LuA2;->u:J

    sub-long/2addr v3, v13

    cmp-long v3, v3, v16

    if-gtz v3, :cond_3d

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v8, LuA2;->A:J

    const-wide/16 v3, -0x1

    iput-wide v3, v8, LuA2;->u:J

    :cond_3d
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iget-wide v13, v8, LuA2;->v:J

    sub-long/2addr v3, v13

    cmp-long v3, v3, v16

    if-gtz v3, :cond_3e

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v8, LuA2;->B:J

    const-wide/16 v3, -0x1

    iput-wide v3, v8, LuA2;->v:J

    :goto_1b
    move v14, v5

    goto :goto_1c

    :cond_3e
    const-wide/16 v3, -0x1

    goto :goto_1b

    :goto_1c
    if-ne v14, v15, :cond_3f

    if-nez v10, :cond_40

    if-nez v11, :cond_40

    if-nez v12, :cond_40

    iget-boolean v5, v8, LuA2;->m:Z

    if-eqz v5, :cond_3f

    goto :goto_1d

    :cond_3f
    const/4 v13, 0x0

    goto :goto_1e

    :cond_40
    :goto_1d
    iget v5, v8, LuA2;->s:I

    const/4 v7, 0x1

    add-int/2addr v5, v7

    iput v5, v8, LuA2;->s:I

    goto :goto_1f

    :goto_1e
    iput v13, v8, LuA2;->s:I

    :goto_1f
    if-ne v14, v15, :cond_41

    invoke-static/range {v18 .. v18}, LSw2;->t(I)Z

    move-result v5

    if-eqz v5, :cond_41

    iget v5, v8, LuA2;->F:I

    invoke-static {v5}, LSw2;->A(I)Z

    move-result v5

    if-eqz v5, :cond_41

    iget v5, v8, LuA2;->j:I

    const/4 v7, 0x1

    add-int/2addr v5, v7

    iput v5, v8, LuA2;->j:I

    :cond_41
    if-ne v14, v15, :cond_48

    iget v5, v8, LuA2;->s:I

    const/4 v3, 0x3

    if-ge v5, v3, :cond_42

    iget-boolean v3, v8, LuA2;->m:Z

    if-eqz v3, :cond_48

    :cond_42
    if-nez v10, :cond_43

    iget-boolean v3, v8, LuA2;->m:Z

    if-eqz v3, :cond_44

    invoke-static/range {v18 .. v18}, LSw2;->t(I)Z

    move-result v3

    if-nez v3, :cond_43

    iget v3, v8, LuA2;->E:I

    invoke-static {v3}, LSw2;->t(I)Z

    move-result v3

    if-eqz v3, :cond_44

    :cond_43
    iget v3, v8, LuA2;->i:I

    const/4 v7, 0x1

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->i:I

    :cond_44
    if-nez v11, :cond_45

    iget-boolean v3, v8, LuA2;->m:Z

    if-eqz v3, :cond_46

    invoke-static/range {v18 .. v18}, LSw2;->A(I)Z

    move-result v3

    if-nez v3, :cond_45

    iget v3, v8, LuA2;->E:I

    invoke-static {v3}, LSw2;->A(I)Z

    move-result v3

    if-eqz v3, :cond_46

    :cond_45
    iget v3, v8, LuA2;->j:I

    const/4 v7, 0x1

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->j:I

    :cond_46
    if-nez v12, :cond_47

    iget-boolean v3, v8, LuA2;->m:Z

    if-eqz v3, :cond_48

    invoke-static/range {v18 .. v18}, LSw2;->H(I)Z

    move-result v3

    if-nez v3, :cond_47

    iget v3, v8, LuA2;->E:I

    invoke-static {v3}, LSw2;->H(I)Z

    move-result v3

    if-eqz v3, :cond_48

    :cond_47
    iget v3, v8, LuA2;->k:I

    const/4 v7, 0x1

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->k:I

    :cond_48
    const/16 v3, 0xd

    move/from16 v4, v18

    if-ne v4, v3, :cond_49

    iget v3, v8, LuA2;->e:I

    const/4 v7, 0x1

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->e:I

    goto :goto_20

    :cond_49
    const/4 v7, 0x1

    :goto_20
    iget v3, v9, LvA2;->c:I

    if-ne v3, v7, :cond_4a

    if-ne v14, v15, :cond_4a

    iput-boolean v7, v9, LvA2;->b:Z

    :cond_4a
    if-ne v14, v15, :cond_4c

    iget-boolean v5, v9, LvA2;->b:Z

    if-eqz v5, :cond_4b

    iget v5, v8, LuA2;->c:I

    const/4 v7, 0x1

    add-int/2addr v5, v7

    iput v5, v8, LuA2;->c:I

    goto :goto_21

    :cond_4b
    const/4 v7, 0x1

    iget v5, v8, LuA2;->d:I

    add-int/2addr v5, v7

    iput v5, v8, LuA2;->d:I

    :cond_4c
    :goto_21
    if-eq v3, v14, :cond_50

    iput v14, v9, LvA2;->c:I

    if-nez v14, :cond_4f

    iget-object v3, v9, LvA2;->a:Ljava/util/Stack;

    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_4e

    iget-object v3, v9, LvA2;->a:Ljava/util/Stack;

    invoke-virtual {v3}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v3, v15, :cond_4e

    iget-object v3, v9, LvA2;->a:Ljava/util/Stack;

    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_4d

    iget-object v3, v9, LvA2;->a:Ljava/util/Stack;

    invoke-virtual {v3}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const/4 v7, 0x1

    if-ne v3, v7, :cond_4d

    iget v3, v8, LuA2;->a:I

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->a:I

    goto :goto_22

    :cond_4d
    iget v3, v8, LuA2;->b:I

    const/4 v7, 0x1

    add-int/2addr v3, v7

    iput v3, v8, LuA2;->b:I

    :goto_22
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    iput-wide v10, v8, LuA2;->D:J

    :cond_4e
    const/4 v13, 0x0

    iput-boolean v13, v9, LvA2;->b:Z

    iget-object v3, v9, LvA2;->a:Ljava/util/Stack;

    invoke-virtual {v3}, Ljava/util/AbstractCollection;->clear()V

    goto :goto_23

    :cond_4f
    const/4 v13, 0x0

    iget-object v3, v9, LvA2;->a:Ljava/util/Stack;

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_23

    :cond_50
    const/4 v13, 0x0

    :goto_23
    if-eqz v4, :cond_51

    move v11, v4

    goto :goto_24

    :cond_51
    iget v11, v8, LuA2;->E:I

    :goto_24
    iput v11, v8, LuA2;->F:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_25
    add-int/lit8 v6, v6, 0x1

    move v3, v13

    const-wide/16 v4, -0x1

    goto/16 :goto_1

    :cond_52
    return-void

    :goto_26
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method private final c()V
    .locals 6

    iget-object v0, p0, Lhy2;->b:Ljava/lang/Object;

    check-cast v0, LGB2;

    iget-object v1, p0, Lhy2;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    iget-object v2, v0, LGB2;->k:Landroid/os/IInterface;

    const/4 v3, 0x4

    if-nez v2, :cond_3

    iget-boolean v2, v0, LGB2;->f:Z

    if-nez v2, :cond_3

    const-string v2, "ServiceConnMgrImpl"

    invoke-static {v2, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v2

    if-eqz v2, :cond_0

    const-string v2, "ServiceConnMgrImpl"

    const-string v4, "Initiate binding to the service."

    invoke-static {v2, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-object v2, v0, LGB2;->d:Ljava/util/ArrayList;

    monitor-enter v2

    :try_start_0
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    new-instance v1, LN21;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LN21;-><init>(Ljava/lang/Object;I)V

    iput-object v1, v0, LGB2;->j:LN21;

    iput-boolean v2, v0, LGB2;->f:Z

    iget-object v2, v0, LGB2;->b:Landroid/content/Context;

    iget-object v4, v0, LGB2;->g:Landroid/content/Intent;

    const/16 v5, 0x41

    invoke-virtual {v2, v4, v1, v5}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    move-result v1

    if-nez v1, :cond_2

    const-string v1, "ServiceConnMgrImpl"

    invoke-static {v1, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "ServiceConnMgrImpl"

    const-string v2, "Failed to bind to the service."

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    const/4 v1, 0x0

    iput-boolean v1, v0, LGB2;->f:Z

    iget-object v0, v0, LGB2;->d:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1

    :cond_2
    return-void

    :catchall_1
    move-exception v0

    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0

    :cond_3
    iget-boolean v2, v0, LGB2;->f:Z

    if-eqz v2, :cond_5

    const-string v2, "ServiceConnMgrImpl"

    invoke-static {v2, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v2

    if-eqz v2, :cond_4

    const-string v2, "ServiceConnMgrImpl"

    const-string v3, "Waiting to bind to the service."

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_4
    iget-object v0, v0, LGB2;->d:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_3
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    monitor-exit v0

    return-void

    :catchall_2
    move-exception v1

    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    throw v1

    :cond_5
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 18

    move-object/from16 v1, p0

    iget v0, v1, Lhy2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, Lhy2;->b:Ljava/lang/Object;

    check-cast v0, LsB2;

    iget-object v2, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v2, Landroid/os/Bundle;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "HsdpClientImpl"

    :try_start_0
    iget-object v4, v0, LsB2;->b:LGB2;

    iget-object v4, v4, LGB2;->k:Landroid/os/IInterface;

    check-cast v4, LaC2;

    if-nez v4, :cond_0

    goto :goto_2

    :cond_0
    iget-object v0, v0, LsB2;->d:LmB2;

    check-cast v4, LUB2;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zza()Landroid/os/Parcel;

    move-result-object v5

    invoke-static {v5, v2}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzc(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    invoke-static {v5, v0}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzd(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/4 v0, 0x4

    invoke-virtual {v4, v0, v5}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zzb(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_1

    :goto_0
    const-string v2, "Failed to call hsdpService.endSession"

    invoke-static {v3, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_2

    :goto_1
    const-string v2, "hsdpService is dead"

    invoke-static {v3, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_2
    return-void

    :pswitch_0
    iget-object v0, v1, Lhy2;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LN21;

    iget-object v0, v2, LN21;->b:Ljava/lang/Object;

    check-cast v0, LGB2;

    iget-object v3, v0, LGB2;->h:LCB2;

    iget-object v4, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, Landroid/os/IBinder;

    invoke-interface {v3, v4}, LCB2;->zza(Landroid/os/IBinder;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/os/IInterface;

    iput-object v3, v0, LGB2;->k:Landroid/os/IInterface;

    const-string v3, "ServiceConnMgrImpl"

    const-string v4, "notifyOnConnected"

    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v3, v0, LGB2;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LsB2;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "HsdpClientImpl"

    const-string v5, "HSDP bound service connected"

    invoke-static {v4, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_3

    :cond_1
    const-string v3, "ServiceConnMgrImpl"

    const/4 v4, 0x4

    invoke-static {v3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v3

    if-eqz v3, :cond_2

    const-string v3, "ServiceConnMgrImpl"

    const-string v4, "linkToDeath"

    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    const/4 v3, 0x0

    :try_start_1
    iget-object v4, v0, LGB2;->k:Landroid/os/IInterface;

    if-eqz v4, :cond_3

    check-cast v4, Landroid/os/IInterface;

    invoke-interface {v4}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v4

    iget-object v0, v0, LGB2;->i:LFB2;

    invoke-interface {v4, v0, v3}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V

    goto :goto_5

    :catch_2
    move-exception v0

    goto :goto_4

    :cond_3
    const/4 v0, 0x0

    throw v0
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_2

    :goto_4
    const-string v4, "ServiceConnMgrImpl"

    const-string v5, "linkToDeath failed"

    invoke-static {v4, v5, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_5
    iget-object v0, v2, LN21;->b:Ljava/lang/Object;

    check-cast v0, LGB2;

    iput-boolean v3, v0, LGB2;->f:Z

    iget-object v2, v0, LGB2;->d:Ljava/util/ArrayList;

    monitor-enter v2

    :try_start_2
    iget-object v3, v0, LGB2;->d:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Runnable;

    invoke-interface {v4}, Ljava/lang/Runnable;->run()V

    goto :goto_6

    :catchall_0
    move-exception v0

    goto :goto_7

    :cond_4
    iget-object v0, v0, LGB2;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    monitor-exit v2

    return-void

    :goto_7
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :pswitch_1
    invoke-direct {v1}, Lhy2;->c()V

    return-void

    :pswitch_2
    iget-object v0, v1, Lhy2;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LpI1;

    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    const-string v3, "HsdpLoadingPanel"

    const-string v4, "hideLoading"

    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :try_start_3
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    if-eqz v4, :cond_5

    iget-object v4, v2, LpI1;->c:Ljava/lang/Object;

    check-cast v4, Landroid/view/WindowManager;

    invoke-interface {v4, v0}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_8

    :catch_3
    move-exception v0

    const-string v4, "Error removing view from WindowManager"

    invoke-static {v3, v4, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_5
    :goto_8
    const/4 v0, 0x0

    iput-object v0, v2, LpI1;->d:Ljava/lang/Object;

    return-void

    :pswitch_3
    invoke-direct {v1}, Lhy2;->b()V

    return-void

    :pswitch_4
    invoke-direct {v1}, Lhy2;->a()V

    return-void

    :pswitch_5
    :try_start_4
    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LRw2;

    iget-wide v2, v0, LRw2;->c:J

    const-wide/16 v4, -0x1

    cmp-long v0, v2, v4

    if-nez v0, :cond_6

    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LRw2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, LRw2;->c:J

    goto :goto_9

    :catch_4
    move-exception v0

    goto/16 :goto_d

    :cond_6
    :goto_9
    iget-object v0, v1, Lhy2;->b:Ljava/lang/Object;

    check-cast v0, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    array-length v2, v0

    const/4 v3, 0x0

    :goto_a
    if-ge v3, v2, :cond_b

    aget-object v4, v0, v3

    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LRw2;

    iget-object v5, v5, LRw2;->e:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LRw2;

    iget-object v5, v5, LRw2;->e:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_8

    :cond_7
    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LRw2;

    iget-object v5, v5, LRw2;->e:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    new-instance v7, LZz2;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    new-instance v8, Landroid/util/SparseIntArray;

    invoke-direct {v8}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v8, v7, LZz2;->a:Landroid/util/SparseIntArray;

    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_8
    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LRw2;

    iget-object v5, v5, LRw2;->e:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LZz2;

    iget-object v4, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellInfoList:Ljava/util/List;

    if-eqz v4, :cond_a

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_9

    goto :goto_b

    :cond_9
    iget-object v5, v5, LZz2;->a:Landroid/util/SparseIntArray;

    invoke-static {v4, v5}, LRw2;->d(Ljava/util/List;Landroid/util/SparseIntArray;)V

    goto :goto_c

    :cond_a
    :goto_b
    const-string v4, "@ PoorDominanceModule:: cellInfoList.isEmpty()"

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    :goto_c
    add-int/lit8 v3, v3, 0x1

    goto :goto_a

    :goto_d
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_b
    return-void

    :pswitch_6
    :try_start_5
    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LVz2;

    iget-wide v2, v0, LVz2;->b:J

    const-wide/16 v4, -0x1

    cmp-long v0, v2, v4

    if-nez v0, :cond_c

    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LVz2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, LVz2;->b:J

    goto :goto_e

    :catch_5
    move-exception v0

    goto/16 :goto_12

    :cond_c
    :goto_e
    iget-object v0, v1, Lhy2;->b:Ljava/lang/Object;

    check-cast v0, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    array-length v2, v0

    const/4 v3, 0x0

    move v4, v3

    :goto_f
    if-ge v4, v2, :cond_18

    aget-object v5, v0, v4

    iget-object v6, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v6, LVz2;

    iget-object v6, v6, LVz2;->a:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_d

    iget-object v6, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v6, LVz2;

    iget-object v6, v6, LVz2;->a:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_e

    :cond_d
    iget-object v6, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v6, LVz2;

    iget-object v6, v6, LVz2;->a:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-instance v8, LSz2;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v6, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_e
    iget-object v6, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v6, LVz2;

    iget-object v6, v6, LVz2;->a:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LSz2;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    const v8, 0x7fffffff

    if-ne v7, v8, :cond_f

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCallState:I

    :cond_f
    iget v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    if-ne v9, v8, :cond_10

    iget v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDataConnection:I

    :cond_10
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->y()Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    iget v5, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    const/4 v11, 0x2

    if-eq v10, v5, :cond_11

    if-ne v7, v11, :cond_11

    move v7, v3

    :cond_11
    if-eq v7, v8, :cond_17

    if-eq v9, v8, :cond_17

    const/4 v5, 0x1

    if-eqz v7, :cond_12

    move v7, v5

    goto :goto_10

    :cond_12
    move v7, v3

    :goto_10
    if-ne v9, v11, :cond_13

    move v8, v5

    goto :goto_11

    :cond_13
    move v8, v3

    :goto_11
    if-nez v7, :cond_14

    if-nez v8, :cond_14

    iget v9, v6, LSz2;->a:I

    add-int/2addr v9, v5

    iput v9, v6, LSz2;->a:I

    :cond_14
    if-eqz v7, :cond_15

    if-nez v8, :cond_15

    iget v9, v6, LSz2;->b:I

    add-int/2addr v9, v5

    iput v9, v6, LSz2;->b:I

    :cond_15
    if-nez v7, :cond_16

    if-eqz v8, :cond_16

    iget v9, v6, LSz2;->c:I

    add-int/2addr v9, v5

    iput v9, v6, LSz2;->c:I

    :cond_16
    if-eqz v7, :cond_17

    if-eqz v8, :cond_17

    iget v7, v6, LSz2;->d:I

    add-int/2addr v7, v5

    iput v7, v6, LSz2;->d:I
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    :cond_17
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_f

    :goto_12
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_18
    return-void

    :pswitch_7
    :try_start_6
    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LQx2;

    invoke-static {}, LTz2;->b()LTz2;

    move-result-object v2

    iput-object v2, v0, LQx2;->c:Ljava/lang/Object;

    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LQx2;

    iget-wide v2, v0, LQx2;->e:J

    const-wide/16 v4, -0x1

    cmp-long v0, v2, v4

    if-nez v0, :cond_19

    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LQx2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, LQx2;->e:J

    goto :goto_13

    :catch_6
    move-exception v0

    goto/16 :goto_17

    :cond_19
    :goto_13
    iget-object v0, v1, Lhy2;->b:Ljava/lang/Object;

    check-cast v0, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    array-length v2, v0

    const/4 v3, 0x0

    :goto_14
    if-ge v3, v2, :cond_2a

    aget-object v4, v0, v3

    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v5, v5, LQx2;->f:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a

    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v5, v5, LQx2;->f:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_1b

    :cond_1a
    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v5, v5, LQx2;->f:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    new-instance v7, LKz2;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1b
    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v5, v5, LQx2;->f:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LKz2;

    iget v4, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-ne v4, v6, :cond_1c

    iget v8, v5, LKz2;->i:I

    add-int/2addr v8, v7

    iput v8, v5, LKz2;->i:I

    :cond_1c
    if-ne v4, v7, :cond_1d

    iget v8, v5, LKz2;->j:I

    add-int/2addr v8, v7

    iput v8, v5, LKz2;->j:I

    :cond_1d
    if-nez v4, :cond_1e

    iget v8, v5, LKz2;->k:I

    add-int/2addr v8, v7

    iput v8, v5, LKz2;->k:I

    :cond_1e
    const/4 v8, 0x3

    if-ne v4, v8, :cond_1f

    iget v8, v5, LKz2;->l:I

    add-int/2addr v8, v7

    iput v8, v5, LKz2;->l:I

    :cond_1f
    const/4 v8, -0x1

    if-ne v4, v8, :cond_20

    iget v8, v5, LKz2;->m:I

    add-int/2addr v8, v7

    iput v8, v5, LKz2;->m:I

    :cond_20
    if-eq v4, v6, :cond_21

    goto/16 :goto_16

    :cond_21
    iget-object v4, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LQx2;

    iget-object v4, v4, LQx2;->c:Ljava/lang/Object;

    check-cast v4, LTz2;

    monitor-enter v4
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_6

    :try_start_7
    iget-wide v8, v4, LTz2;->f:D
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :try_start_8
    monitor-exit v4

    const-wide/16 v10, 0x0

    cmpl-double v4, v8, v10

    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    const-wide/high16 v14, 0x4008000000000000L    # 3.0

    const-wide/high16 v16, 0x4014000000000000L    # 5.0

    if-ltz v4, :cond_25

    cmpl-double v4, v8, v16

    if-ltz v4, :cond_22

    iget v4, v5, LKz2;->a:I

    add-int/2addr v4, v7

    iput v4, v5, LKz2;->a:I

    goto :goto_15

    :cond_22
    cmpl-double v4, v8, v14

    if-ltz v4, :cond_23

    iget v4, v5, LKz2;->b:I

    add-int/2addr v4, v7

    iput v4, v5, LKz2;->b:I

    goto :goto_15

    :cond_23
    cmpl-double v4, v8, v12

    if-ltz v4, :cond_24

    iget v4, v5, LKz2;->c:I

    add-int/2addr v4, v7

    iput v4, v5, LKz2;->c:I

    goto :goto_15

    :cond_24
    iget v4, v5, LKz2;->d:I

    add-int/2addr v4, v7

    iput v4, v5, LKz2;->d:I

    :cond_25
    :goto_15
    iget-object v4, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v4, LQx2;

    iget-object v4, v4, LQx2;->c:Ljava/lang/Object;

    check-cast v4, LTz2;

    monitor-enter v4
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_6

    :try_start_9
    iget-wide v8, v4, LTz2;->g:D
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :try_start_a
    monitor-exit v4

    cmpl-double v4, v8, v10

    if-ltz v4, :cond_29

    cmpl-double v4, v8, v16

    if-ltz v4, :cond_26

    iget v4, v5, LKz2;->e:I

    add-int/2addr v4, v7

    iput v4, v5, LKz2;->e:I

    goto :goto_16

    :cond_26
    cmpl-double v4, v8, v14

    if-ltz v4, :cond_27

    iget v4, v5, LKz2;->f:I

    add-int/2addr v4, v7

    iput v4, v5, LKz2;->f:I

    goto :goto_16

    :cond_27
    cmpl-double v4, v8, v12

    if-ltz v4, :cond_28

    iget v4, v5, LKz2;->g:I

    add-int/2addr v4, v7

    iput v4, v5, LKz2;->g:I

    goto :goto_16

    :cond_28
    iget v4, v5, LKz2;->h:I

    add-int/2addr v4, v7

    iput v4, v5, LKz2;->h:I
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_6

    :cond_29
    :goto_16
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_14

    :catchall_1
    move-exception v0

    :try_start_b
    monitor-exit v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    :try_start_c
    throw v0
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_6

    :catchall_2
    move-exception v0

    :try_start_d
    monitor-exit v4
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    :try_start_e
    throw v0
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_6

    :goto_17
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_2a
    return-void

    :pswitch_8
    :try_start_f
    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LQx2;

    iget-wide v2, v0, LQx2;->e:J

    const-wide/16 v4, -0x1

    cmp-long v0, v2, v4

    if-nez v0, :cond_2b

    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LQx2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, LQx2;->e:J

    goto :goto_18

    :catch_7
    move-exception v0

    goto :goto_1a

    :cond_2b
    :goto_18
    iget-object v0, v1, Lhy2;->b:Ljava/lang/Object;

    check-cast v0, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    array-length v2, v0

    const/4 v3, 0x0

    :goto_19
    if-ge v3, v2, :cond_2e

    aget-object v4, v0, v3

    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v5, v5, LQx2;->f:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2c

    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v5, v5, LQx2;->f:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_2d

    :cond_2c
    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v5, v5, LQx2;->f:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    new-instance v7, Lwz2;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    new-instance v8, Lorg/json/JSONObject;

    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    iput-object v8, v7, Lwz2;->a:Lorg/json/JSONObject;

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    iput-object v8, v7, Lwz2;->b:Ljava/util/ArrayList;

    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2d
    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v6, v5, LQx2;->f:Ljava/util/HashMap;

    iget v7, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lwz2;

    invoke-static {v5, v6, v4}, LQx2;->b(LQx2;Lwz2;Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_7

    add-int/lit8 v3, v3, 0x1

    goto :goto_19

    :goto_1a
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_2e
    return-void

    :pswitch_9
    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, Ljz2;

    iget-object v0, v0, Ljz2;->c:Landroid/content/Context;

    iget-object v2, v1, Lhy2;->b:Ljava/lang/Object;

    check-cast v2, Landroid/location/Location;

    invoke-static {v0, v2}, LUr2;->h(Landroid/content/Context;Landroid/location/Location;)V

    return-void

    :pswitch_a
    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, Ldz2;

    iget-object v0, v0, Ldz2;->m:Landroid/webkit/WebView;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "javascript:"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, v1, Lhy2;->b:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    const-string v0, "ProbeWebView:: executeScript %s"

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :pswitch_b
    :try_start_10
    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LRw2;

    iget-wide v2, v0, LRw2;->c:J

    const-wide/16 v4, -0x1

    cmp-long v0, v2, v4

    if-nez v0, :cond_2f

    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, LRw2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, LRw2;->c:J

    goto :goto_1b

    :catch_8
    move-exception v0

    goto :goto_1d

    :cond_2f
    :goto_1b
    iget-object v0, v1, Lhy2;->b:Ljava/lang/Object;

    check-cast v0, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    array-length v2, v0

    const/4 v3, 0x0

    :goto_1c
    if-ge v3, v2, :cond_32

    aget-object v4, v0, v3

    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LRw2;

    iget-object v5, v5, LRw2;->e:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_30

    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LRw2;

    iget-object v5, v5, LRw2;->e:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_31

    :cond_30
    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LRw2;

    iget-object v5, v5, LRw2;->e:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    new-instance v7, LMy2;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    const v8, 0x7fffffff

    iput v8, v7, LMy2;->z:I

    const/4 v8, -0x1

    iput v8, v7, LMy2;->A:I

    iput v8, v7, LMy2;->B:I

    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_31
    iget-object v5, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v5, LRw2;

    iget-object v5, v5, LRw2;->e:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LMy2;

    iget-object v6, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v6, LRw2;

    invoke-static {v6, v5, v4}, LRw2;->c(LRw2;LMy2;Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_8

    add-int/lit8 v3, v3, 0x1

    goto :goto_1c

    :goto_1d
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_32
    return-void

    :pswitch_c
    iget-object v0, v1, Lhy2;->c:Ljava/lang/Object;

    check-cast v0, Luy2;

    iget-object v0, v0, Luy2;->g:Landroid/content/Context;

    iget-object v2, v1, Lhy2;->b:Ljava/lang/Object;

    check-cast v2, Landroid/location/Location;

    invoke-static {v0, v2}, LUr2;->h(Landroid/content/Context;Landroid/location/Location;)V

    return-void

    :pswitch_d
    :try_start_11
    invoke-static {}, Landroid/os/Looper;->prepare()V

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    iget-object v2, v1, Lhy2;->b:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lbz2;->x(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v0

    new-instance v2, Lsw2;

    const/4 v3, 0x1

    invoke-direct {v2, v1, v0, v3}, Lsw2;-><init>(Ljava/lang/Runnable;Landroid/telephony/TelephonyManager;I)V

    const/16 v3, 0x100

    invoke-virtual {v0, v2, v3}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    invoke-static {}, Landroid/os/Looper;->loop()V
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_9

    goto :goto_1e

    :catch_9
    move-exception v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "@ GetSignalStrengthString::tempThread() -> "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_1e
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
