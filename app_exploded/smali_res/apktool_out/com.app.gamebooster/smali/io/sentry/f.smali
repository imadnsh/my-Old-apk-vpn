.class public final Lio/sentry/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/z0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lio/sentry/f;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/g;
    .locals 12

    invoke-interface {p0}, Lio/sentry/o1;->beginObject()V

    new-instance v0, Ljava/util/Date;

    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    const/4 v1, 0x0

    move-object v2, v1

    move-object v3, v2

    move-object v4, v3

    move-object v5, v4

    move-object v6, v5

    move-object v7, v6

    :cond_0
    :goto_0
    invoke-interface {p0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v8

    sget-object v9, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v8, v9, :cond_9

    invoke-interface {p0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    move-result v9

    const/4 v10, 0x0

    const/4 v11, -0x1

    sparse-switch v9, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v9, "message"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_1

    goto :goto_1

    :cond_1
    const/4 v11, 0x6

    goto :goto_1

    :sswitch_1
    const-string v9, "level"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_2

    goto :goto_1

    :cond_2
    const/4 v11, 0x5

    goto :goto_1

    :sswitch_2
    const-string v9, "timestamp"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_3

    goto :goto_1

    :cond_3
    const/4 v11, 0x4

    goto :goto_1

    :sswitch_3
    const-string v9, "category"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_4

    goto :goto_1

    :cond_4
    const/4 v11, 0x3

    goto :goto_1

    :sswitch_4
    const-string v9, "type"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_5

    goto :goto_1

    :cond_5
    const/4 v11, 0x2

    goto :goto_1

    :sswitch_5
    const-string v9, "data"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_6

    goto :goto_1

    :cond_6
    const/4 v11, 0x1

    goto :goto_1

    :sswitch_6
    const-string v9, "origin"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_7

    goto :goto_1

    :cond_7
    move v11, v10

    :goto_1
    packed-switch v11, :pswitch_data_0

    if-nez v7, :cond_8

    new-instance v7, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v7}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_8
    invoke-interface {p0, p1, v7, v8}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_0

    :pswitch_0
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :pswitch_1
    :try_start_0
    invoke-interface {p0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v8

    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v8, v9}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lio/sentry/t2;->valueOf(Ljava/lang/String;)Lio/sentry/t2;

    move-result-object v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_0

    :catch_0
    move-exception v8

    sget-object v9, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v11, "Error when deserializing SentryLevel"

    new-array v10, v10, [Ljava/lang/Object;

    invoke-interface {p1, v9, v8, v11, v10}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_2
    invoke-interface {p0, p1}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v8

    if-eqz v8, :cond_0

    move-object v0, v8

    goto/16 :goto_0

    :pswitch_3
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    goto/16 :goto_0

    :pswitch_4
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    goto/16 :goto_0

    :pswitch_5
    invoke-interface {p0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Map;

    invoke-static {v8}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v8

    if-eqz v8, :cond_0

    invoke-virtual {v8}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_0

    move-object v3, v8

    goto/16 :goto_0

    :pswitch_6
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    goto/16 :goto_0

    :cond_9
    new-instance p1, Lio/sentry/g;

    invoke-direct {p1, v0}, Lio/sentry/g;-><init>(Ljava/util/Date;)V

    iput-object v1, p1, Lio/sentry/g;->d:Ljava/lang/String;

    iput-object v2, p1, Lio/sentry/g;->e:Ljava/lang/String;

    if-eqz v3, :cond_a

    iput-object v3, p1, Lio/sentry/g;->f:Ljava/util/Map;

    :cond_a
    iput-object v4, p1, Lio/sentry/g;->g:Ljava/lang/String;

    iput-object v5, p1, Lio/sentry/g;->h:Ljava/lang/String;

    iput-object v6, p1, Lio/sentry/g;->i:Lio/sentry/t2;

    iput-object v7, p1, Lio/sentry/g;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {p0}, Lio/sentry/o1;->endObject()V

    return-object p1

    :sswitch_data_0
    .sparse-switch
        -0x3c1e50da -> :sswitch_6
        0x2eefaa -> :sswitch_5
        0x368f3a -> :sswitch_4
        0x302bcfe -> :sswitch_3
        0x3492916 -> :sswitch_2
        0x6219b84 -> :sswitch_1
        0x38eb0007 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static c(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/T1;
    .locals 7

    invoke-interface {p0}, Lio/sentry/o1;->beginObject()V

    new-instance v0, Lio/sentry/T1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput-boolean v1, v0, Lio/sentry/T1;->c:Z

    const/4 v2, 0x0

    iput-object v2, v0, Lio/sentry/T1;->d:Ljava/lang/Double;

    iput-boolean v1, v0, Lio/sentry/T1;->a:Z

    iput-object v2, v0, Lio/sentry/T1;->b:Ljava/lang/Double;

    iput-boolean v1, v0, Lio/sentry/T1;->i:Z

    iput-object v2, v0, Lio/sentry/T1;->e:Ljava/lang/String;

    iput-boolean v1, v0, Lio/sentry/T1;->f:Z

    iput-boolean v1, v0, Lio/sentry/T1;->g:Z

    sget-object v3, Lio/sentry/w1;->MANUAL:Lio/sentry/w1;

    iput-object v3, v0, Lio/sentry/T1;->m:Lio/sentry/w1;

    iput v1, v0, Lio/sentry/T1;->h:I

    const/4 v3, 0x1

    iput-boolean v3, v0, Lio/sentry/T1;->j:Z

    iput-boolean v1, v0, Lio/sentry/T1;->k:Z

    iput-boolean v3, v0, Lio/sentry/T1;->l:Z

    :cond_0
    :goto_0
    invoke-interface {p0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v4

    sget-object v5, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v4, v5, :cond_f

    invoke-interface {p0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v5

    const/4 v6, -0x1

    sparse-switch v5, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v5, "profile_sample_rate"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    goto/16 :goto_1

    :cond_1
    const/16 v6, 0xc

    goto/16 :goto_1

    :sswitch_1
    const-string v5, "enable_legacy_profiling"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    goto/16 :goto_1

    :cond_2
    const/16 v6, 0xb

    goto/16 :goto_1

    :sswitch_2
    const-string v5, "trace_sample_rate"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    goto/16 :goto_1

    :cond_3
    const/16 v6, 0xa

    goto/16 :goto_1

    :sswitch_3
    const-string v5, "profiling_traces_hz"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    goto/16 :goto_1

    :cond_4
    const/16 v6, 0x9

    goto/16 :goto_1

    :sswitch_4
    const-string v5, "continuous_profile_sampled"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    goto/16 :goto_1

    :cond_5
    const/16 v6, 0x8

    goto/16 :goto_1

    :sswitch_5
    const-string v5, "profile_lifecycle"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6

    goto :goto_1

    :cond_6
    const/4 v6, 0x7

    goto :goto_1

    :sswitch_6
    const-string v5, "profile_sampled"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    goto :goto_1

    :cond_7
    const/4 v6, 0x6

    goto :goto_1

    :sswitch_7
    const-string v5, "is_start_profiler_on_app_start"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8

    goto :goto_1

    :cond_8
    const/4 v6, 0x5

    goto :goto_1

    :sswitch_8
    const-string v5, "is_profiling_enabled"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9

    goto :goto_1

    :cond_9
    const/4 v6, 0x4

    goto :goto_1

    :sswitch_9
    const-string v5, "is_continuous_profiling_enabled"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a

    goto :goto_1

    :cond_a
    const/4 v6, 0x3

    goto :goto_1

    :sswitch_a
    const-string v5, "profiling_traces_dir_path"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_b

    goto :goto_1

    :cond_b
    const/4 v6, 0x2

    goto :goto_1

    :sswitch_b
    const-string v5, "trace_sampled"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c

    goto :goto_1

    :cond_c
    move v6, v3

    goto :goto_1

    :sswitch_c
    const-string v5, "is_enable_app_start_profiling"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d

    goto :goto_1

    :cond_d
    move v6, v1

    :goto_1
    packed-switch v6, :pswitch_data_0

    if-nez v2, :cond_e

    new-instance v2, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_e
    invoke-interface {p0, p1, v2, v4}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_0
    invoke-interface {p0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_0

    iput-object v4, v0, Lio/sentry/T1;->b:Ljava/lang/Double;

    goto/16 :goto_0

    :pswitch_1
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iput-boolean v4, v0, Lio/sentry/T1;->l:Z

    goto/16 :goto_0

    :pswitch_2
    invoke-interface {p0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_0

    iput-object v4, v0, Lio/sentry/T1;->d:Ljava/lang/Double;

    goto/16 :goto_0

    :pswitch_3
    invoke-interface {p0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    iput v4, v0, Lio/sentry/T1;->h:I

    goto/16 :goto_0

    :pswitch_4
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iput-boolean v4, v0, Lio/sentry/T1;->i:Z

    goto/16 :goto_0

    :pswitch_5
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_0

    :try_start_0
    invoke-static {v4}, Lio/sentry/w1;->valueOf(Ljava/lang/String;)Lio/sentry/w1;

    move-result-object v5

    iput-object v5, v0, Lio/sentry/T1;->m:Lio/sentry/w1;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_0

    :catch_0
    sget-object v5, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v6, "Error when deserializing ProfileLifecycle: "

    invoke-virtual {v6, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-array v6, v1, [Ljava/lang/Object;

    invoke-interface {p1, v5, v4, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_6
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iput-boolean v4, v0, Lio/sentry/T1;->a:Z

    goto/16 :goto_0

    :pswitch_7
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iput-boolean v4, v0, Lio/sentry/T1;->k:Z

    goto/16 :goto_0

    :pswitch_8
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iput-boolean v4, v0, Lio/sentry/T1;->f:Z

    goto/16 :goto_0

    :pswitch_9
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iput-boolean v4, v0, Lio/sentry/T1;->g:Z

    goto/16 :goto_0

    :pswitch_a
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_0

    iput-object v4, v0, Lio/sentry/T1;->e:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_b
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iput-boolean v4, v0, Lio/sentry/T1;->c:Z

    goto/16 :goto_0

    :pswitch_c
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iput-boolean v4, v0, Lio/sentry/T1;->j:Z

    goto/16 :goto_0

    :cond_f
    iput-object v2, v0, Lio/sentry/T1;->n:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {p0}, Lio/sentry/o1;->endObject()V

    return-object v0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x2fc0721c -> :sswitch_c
        -0x21c03d00 -> :sswitch_b
        -0x1ad38c31 -> :sswitch_a
        -0x1a0bb613 -> :sswitch_9
        -0x6f7b3ad -> :sswitch_8
        -0x63526b8 -> :sswitch_7
        -0x426489c -> :sswitch_6
        0x17ed2c54 -> :sswitch_5
        0x5381e234 -> :sswitch_4
        0x5e67e24a -> :sswitch_3
        0x62951a5b -> :sswitch_2
        0x6784fa6c -> :sswitch_1
        0x7f963cbf -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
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

.method public static d(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/h3;
    .locals 13

    invoke-interface {p0}, Lio/sentry/o1;->beginObject()V

    const/4 v0, 0x0

    move-object v1, v0

    move-object v2, v1

    move-object v3, v2

    move-object v4, v3

    move-object v5, v4

    move-object v6, v5

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    :goto_0
    invoke-interface {p0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v10

    sget-object v11, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v10, v11, :cond_a

    invoke-interface {p0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    move-result v11

    const/4 v12, -0x1

    sparse-switch v11, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v11, "trace_id"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_0

    goto/16 :goto_1

    :cond_0
    const/16 v12, 0x8

    goto/16 :goto_1

    :sswitch_1
    const-string v11, "tags"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_1

    goto :goto_1

    :cond_1
    const/4 v12, 0x7

    goto :goto_1

    :sswitch_2
    const-string v11, "data"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_2

    goto :goto_1

    :cond_2
    const/4 v12, 0x6

    goto :goto_1

    :sswitch_3
    const-string v11, "op"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_3

    goto :goto_1

    :cond_3
    const/4 v12, 0x5

    goto :goto_1

    :sswitch_4
    const-string v11, "status"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_4

    goto :goto_1

    :cond_4
    const/4 v12, 0x4

    goto :goto_1

    :sswitch_5
    const-string v11, "origin"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_5

    goto :goto_1

    :cond_5
    const/4 v12, 0x3

    goto :goto_1

    :sswitch_6
    const-string v11, "description"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_6

    goto :goto_1

    :cond_6
    const/4 v12, 0x2

    goto :goto_1

    :sswitch_7
    const-string v11, "parent_span_id"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_7

    goto :goto_1

    :cond_7
    const/4 v12, 0x1

    goto :goto_1

    :sswitch_8
    const-string v11, "span_id"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_8

    goto :goto_1

    :cond_8
    const/4 v12, 0x0

    :goto_1
    packed-switch v12, :pswitch_data_0

    if-nez v3, :cond_9

    new-instance v3, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_9
    invoke-interface {p0, p1, v3, v10}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_0
    new-instance v0, Lio/sentry/protocol/w;

    invoke-interface {p0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v10

    invoke-direct {v0, v10}, Lio/sentry/protocol/w;-><init>(Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_1
    invoke-interface {p0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Map;

    invoke-static {v8}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v8

    goto/16 :goto_0

    :pswitch_2
    invoke-interface {p0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/Map;

    goto/16 :goto_0

    :pswitch_3
    invoke-interface {p0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v2

    goto/16 :goto_0

    :pswitch_4
    new-instance v6, Lio/sentry/f;

    const/16 v10, 0x18

    invoke-direct {v6, v10}, Lio/sentry/f;-><init>(I)V

    invoke-interface {p0, p1, v6}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/l3;

    goto/16 :goto_0

    :pswitch_5
    invoke-interface {p0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v7

    goto/16 :goto_0

    :pswitch_6
    invoke-interface {p0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v5

    goto/16 :goto_0

    :pswitch_7
    new-instance v4, Lio/sentry/f;

    const/16 v10, 0x17

    invoke-direct {v4, v10}, Lio/sentry/f;-><init>(I)V

    invoke-interface {p0, p1, v4}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/j3;

    goto/16 :goto_0

    :pswitch_8
    new-instance v1, Lio/sentry/j3;

    invoke-interface {p0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lio/sentry/j3;-><init>(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_a
    if-eqz v0, :cond_f

    if-eqz v1, :cond_e

    if-nez v2, :cond_b

    const-string v2, ""

    :cond_b
    new-instance p1, Lio/sentry/h3;

    invoke-direct {p1, v0, v1, v2, v4}, Lio/sentry/h3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Ljava/lang/String;Lio/sentry/j3;)V

    iput-object v5, p1, Lio/sentry/h3;->f:Ljava/lang/String;

    iput-object v6, p1, Lio/sentry/h3;->g:Lio/sentry/l3;

    iput-object v7, p1, Lio/sentry/h3;->i:Ljava/lang/String;

    if-eqz v8, :cond_c

    iput-object v8, p1, Lio/sentry/h3;->h:Ljava/util/concurrent/ConcurrentHashMap;

    :cond_c
    if-eqz v9, :cond_d

    iput-object v9, p1, Lio/sentry/h3;->j:Ljava/util/Map;

    :cond_d
    iput-object v3, p1, Lio/sentry/h3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {p0}, Lio/sentry/o1;->endObject()V

    return-object p1

    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Missing required field \"span_id\""

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {p1, v1, v0, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p0

    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Missing required field \"trace_id\""

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {p1, v1, v0, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x77ea41d0 -> :sswitch_8
        -0x68c5dc65 -> :sswitch_7
        -0x66ca7c04 -> :sswitch_6
        -0x3c1e50da -> :sswitch_5
        -0x3532300e -> :sswitch_4
        0xde1 -> :sswitch_3
        0x2eefaa -> :sswitch_2
        0x363419 -> :sswitch_1
        0x4bb73e55 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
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

.method public static e(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;
    .locals 2

    const-string v0, "Missing required field \""

    const-string v1, "\""

    invoke-static {v0, p0, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {p1, v1, p0, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public static f(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;
    .locals 2

    const-string v0, "Missing required field \""

    const-string v1, "\""

    invoke-static {v0, p0, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {p1, v1, p0, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0
.end method


# virtual methods
.method public final a(Lio/sentry/o1;Lio/sentry/ILogger;)Ljava/lang/Object;
    .locals 43

    move-object/from16 v0, p1

    move-object/from16 v1, p0

    move-object/from16 v2, p2

    iget v3, v1, Lio/sentry/f;->a:I

    const/16 v4, 0x11

    const-string v5, "name"

    const/16 v6, 0xb

    const/16 v7, 0xa

    const-string v8, "release"

    const-string v9, "environment"

    const-string v11, "type"

    const-string v12, "trace_id"

    const-string v13, "timestamp"

    const/16 v17, 0x6

    const/16 v18, -0x1

    const/4 v15, 0x1

    const/4 v14, 0x0

    packed-switch v3, :pswitch_data_0

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    :goto_0
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v9

    sget-object v10, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v9, v10, :cond_5

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    move-result v10

    sparse-switch v10, :sswitch_data_0

    :goto_1
    move/from16 v10, v18

    goto :goto_2

    :sswitch_0
    const-string v10, "event_id"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_0

    goto :goto_1

    :cond_0
    const/4 v10, 0x3

    goto :goto_2

    :sswitch_1
    const-string v10, "email"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1

    goto :goto_1

    :cond_1
    const/4 v10, 0x2

    goto :goto_2

    :sswitch_2
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2

    goto :goto_1

    :cond_2
    move v10, v15

    goto :goto_2

    :sswitch_3
    const-string v10, "comments"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_3

    goto :goto_1

    :cond_3
    move v10, v14

    :goto_2
    packed-switch v10, :pswitch_data_1

    if-nez v8, :cond_4

    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    :cond_4
    invoke-interface {v0, v2, v8, v9}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_0

    :pswitch_0
    new-instance v3, Lio/sentry/protocol/w;

    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v9

    invoke-direct {v3, v9}, Lio/sentry/protocol/w;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :pswitch_1
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    goto :goto_0

    :pswitch_2
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    goto :goto_0

    :pswitch_3
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v7

    goto :goto_0

    :cond_5
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v3, :cond_6

    new-instance v0, Lio/sentry/s3;

    invoke-direct {v0, v3, v4, v6, v7}, Lio/sentry/s3;-><init>(Lio/sentry/protocol/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v8, v0, Lio/sentry/s3;->e:Ljava/util/HashMap;

    return-object v0

    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v3, "Missing required field \"event_id\""

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v4, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_4
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    :goto_3
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v7

    sget-object v1, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v7, v1, :cond_12

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_1

    :goto_4
    move/from16 v7, v18

    goto/16 :goto_5

    :sswitch_4
    const-string v7, "transaction"

    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_7

    goto :goto_4

    :cond_7
    const/16 v7, 0x9

    goto/16 :goto_5

    :sswitch_5
    const-string v7, "public_key"

    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_8

    goto :goto_4

    :cond_8
    const/16 v7, 0x8

    goto :goto_5

    :sswitch_6
    const-string v7, "sampled"

    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_9

    goto :goto_4

    :cond_9
    const/4 v7, 0x7

    goto :goto_5

    :sswitch_7
    invoke-virtual {v1, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_a

    goto :goto_4

    :cond_a
    move/from16 v7, v17

    goto :goto_5

    :sswitch_8
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_b

    goto :goto_4

    :cond_b
    const/4 v7, 0x5

    goto :goto_5

    :sswitch_9
    const-string v7, "sample_rate"

    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_c

    goto :goto_4

    :cond_c
    const/4 v7, 0x4

    goto :goto_5

    :sswitch_a
    const-string v7, "sample_rand"

    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_d

    goto :goto_4

    :cond_d
    const/4 v7, 0x3

    goto :goto_5

    :sswitch_b
    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_e

    goto :goto_4

    :cond_e
    const/4 v7, 0x2

    goto :goto_5

    :sswitch_c
    const-string v7, "user_id"

    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_f

    goto :goto_4

    :cond_f
    const/4 v7, 0x1

    goto :goto_5

    :sswitch_d
    const-string v7, "replay_id"

    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_10

    goto :goto_4

    :cond_10
    const/4 v7, 0x0

    :goto_5
    packed-switch v7, :pswitch_data_2

    if-nez v5, :cond_11

    new-instance v5, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v5}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_11
    invoke-interface {v0, v2, v5, v1}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_6

    :pswitch_5
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v1

    move-object v11, v1

    goto :goto_6

    :pswitch_6
    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v21, v1

    goto :goto_6

    :pswitch_7
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v1

    move-object v13, v1

    goto :goto_6

    :pswitch_8
    new-instance v1, Lio/sentry/protocol/w;

    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v1, v6}, Lio/sentry/protocol/w;-><init>(Ljava/lang/String;)V

    move-object v6, v1

    goto :goto_6

    :pswitch_9
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v19, v1

    goto :goto_6

    :pswitch_a
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v1

    move-object v4, v1

    goto :goto_6

    :pswitch_b
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v1

    move-object v15, v1

    goto :goto_6

    :pswitch_c
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v1

    move-object v3, v1

    goto :goto_6

    :pswitch_d
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v1

    move-object v10, v1

    goto :goto_6

    :pswitch_e
    new-instance v1, Lio/sentry/protocol/w;

    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v1, v7}, Lio/sentry/protocol/w;-><init>(Ljava/lang/String;)V

    move-object v14, v1

    :goto_6
    move-object/from16 v1, p0

    goto/16 :goto_3

    :cond_12
    if-eqz v6, :cond_14

    if-eqz v21, :cond_13

    move-object v1, v5

    new-instance v5, Lio/sentry/n3;

    move-object v9, v3

    move-object v12, v4

    move-object/from16 v8, v19

    move-object/from16 v7, v21

    invoke-direct/range {v5 .. v15}, Lio/sentry/n3;-><init>(Lio/sentry/protocol/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/sentry/protocol/w;Ljava/lang/String;)V

    iput-object v1, v5, Lio/sentry/n3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v5

    :cond_13
    const-string v0, "public_key"

    invoke-static {v0, v2}, Lio/sentry/f;->f(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :cond_14
    invoke-static {v12, v2}, Lio/sentry/f;->f(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :pswitch_f
    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lio/sentry/l3;->valueOf(Ljava/lang/String;)Lio/sentry/l3;

    move-result-object v0

    return-object v0

    :pswitch_10
    new-instance v1, Lio/sentry/j3;

    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lio/sentry/j3;-><init>(Ljava/lang/String;)V

    return-object v1

    :pswitch_11
    invoke-static/range {p1 .. p2}, Lio/sentry/f;->d(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/h3;

    move-result-object v0

    return-object v0

    :pswitch_12
    move v1, v7

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v14, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    :cond_15
    :goto_7
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v7, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v7, :cond_2b

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_2

    :goto_8
    move/from16 v7, v18

    goto/16 :goto_9

    :sswitch_e
    const-string v7, "non_terminating_unhandled_error"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_16

    goto :goto_8

    :cond_16
    move v7, v6

    goto/16 :goto_9

    :sswitch_f
    const-string v7, "abnormal_mechanism"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_17

    goto :goto_8

    :cond_17
    move v7, v1

    goto/16 :goto_9

    :sswitch_10
    const-string v7, "attrs"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_18

    goto :goto_8

    :cond_18
    const/16 v7, 0x9

    goto/16 :goto_9

    :sswitch_11
    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_19

    goto :goto_8

    :cond_19
    const/16 v7, 0x8

    goto/16 :goto_9

    :sswitch_12
    const-string v7, "init"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1a

    goto :goto_8

    :cond_1a
    const/4 v7, 0x7

    goto :goto_9

    :sswitch_13
    const-string v7, "sid"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1b

    goto :goto_8

    :cond_1b
    move/from16 v7, v17

    goto :goto_9

    :sswitch_14
    const-string v7, "seq"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1c

    goto :goto_8

    :cond_1c
    const/4 v7, 0x5

    goto :goto_9

    :sswitch_15
    const-string v7, "did"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1d

    goto :goto_8

    :cond_1d
    const/4 v7, 0x4

    goto :goto_9

    :sswitch_16
    const-string v7, "status"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1e

    goto :goto_8

    :cond_1e
    const/4 v7, 0x3

    goto :goto_9

    :sswitch_17
    const-string v7, "errors"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1f

    goto :goto_8

    :cond_1f
    const/4 v7, 0x2

    goto :goto_9

    :sswitch_18
    const-string v7, "started"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_20

    goto :goto_8

    :cond_20
    const/4 v7, 0x1

    goto :goto_9

    :sswitch_19
    const-string v7, "duration"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_21

    goto/16 :goto_8

    :cond_21
    const/4 v7, 0x0

    :goto_9
    packed-switch v7, :pswitch_data_3

    if-nez v3, :cond_22

    new-instance v3, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_22
    invoke-interface {v0, v2, v3, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_7

    :pswitch_13
    invoke-interface {v0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v4

    if-eqz v4, :cond_23

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_23

    const/4 v4, 0x1

    goto/16 :goto_7

    :cond_23
    const/4 v4, 0x0

    goto/16 :goto_7

    :pswitch_14
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v36, v5

    goto/16 :goto_7

    :pswitch_15
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    :goto_a
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v7, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v7, :cond_28

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_3

    :goto_b
    move/from16 v5, v18

    goto :goto_c

    :sswitch_1a
    const-string v7, "user_agent"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_24

    goto :goto_b

    :cond_24
    const/4 v5, 0x3

    goto :goto_c

    :sswitch_1b
    const-string v7, "ip_address"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_25

    goto :goto_b

    :cond_25
    const/4 v5, 0x2

    goto :goto_c

    :sswitch_1c
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_26

    goto :goto_b

    :cond_26
    const/4 v5, 0x1

    goto :goto_c

    :sswitch_1d
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_27

    goto :goto_b

    :cond_27
    const/4 v5, 0x0

    :goto_c
    packed-switch v5, :pswitch_data_4

    invoke-interface {v0}, Lio/sentry/o1;->skipValue()V

    goto :goto_a

    :pswitch_16
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v33, v5

    goto :goto_a

    :pswitch_17
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v32, v5

    goto :goto_a

    :pswitch_18
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v35, v5

    goto :goto_a

    :pswitch_19
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v34, v5

    goto :goto_a

    :cond_28
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    goto/16 :goto_7

    :pswitch_1a
    invoke-interface/range {p1 .. p2}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v5

    move-object/from16 v25, v5

    goto/16 :goto_7

    :pswitch_1b
    invoke-interface {v0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v5

    move-object/from16 v29, v5

    goto/16 :goto_7

    :pswitch_1c
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_2a

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v7

    const/16 v10, 0x24

    if-eq v7, v10, :cond_29

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v7

    const/16 v10, 0x20

    if-ne v7, v10, :cond_2a

    :cond_29
    move-object/from16 v28, v5

    goto/16 :goto_7

    :cond_2a
    sget-object v7, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v10, "%s sid is not valid."

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v2, v7, v10, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_7

    :pswitch_1d
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v5

    move-object/from16 v30, v5

    goto/16 :goto_7

    :pswitch_1e
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v27, v5

    goto/16 :goto_7

    :pswitch_1f
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lio/sentry/util/q;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_15

    invoke-static {v5}, Lio/sentry/e3;->valueOf(Ljava/lang/String;)Lio/sentry/e3;

    move-result-object v5

    move-object/from16 v23, v5

    goto/16 :goto_7

    :pswitch_20
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v5

    move-object v14, v5

    goto/16 :goto_7

    :pswitch_21
    invoke-interface/range {p1 .. p2}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v5

    move-object/from16 v24, v5

    goto/16 :goto_7

    :pswitch_22
    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v5

    move-object/from16 v31, v5

    goto/16 :goto_7

    :cond_2b
    if-eqz v23, :cond_2f

    if-eqz v24, :cond_2e

    if-eqz v14, :cond_2d

    if-eqz v35, :cond_2c

    new-instance v22, Lio/sentry/f3;

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v26

    invoke-direct/range {v22 .. v36}, Lio/sentry/f3;-><init>(Lio/sentry/e3;Ljava/util/Date;Ljava/util/Date;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v1, v22

    iput-boolean v4, v1, Lio/sentry/f3;->o:Z

    iput-object v3, v1, Lio/sentry/f3;->q:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v1

    :cond_2c
    invoke-static {v8, v2}, Lio/sentry/f;->e(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :cond_2d
    const-string v0, "errors"

    invoke-static {v0, v2}, Lio/sentry/f;->e(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :cond_2e
    const-string v0, "started"

    invoke-static {v0, v2}, Lio/sentry/f;->e(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :cond_2f
    const-string v0, "status"

    invoke-static {v0, v2}, Lio/sentry/f;->e(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :pswitch_23
    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lio/sentry/V2;->valueOf(Ljava/lang/String;)Lio/sentry/V2;

    move-result-object v0

    return-object v0

    :pswitch_24
    new-instance v1, Lio/sentry/W2;

    invoke-direct {v1}, Lio/sentry/W2;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v19, 0x0

    :goto_d
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v10

    move-object/from16 v22, v5

    sget-object v5, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v10, v5, :cond_3c

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v10

    sparse-switch v10, :sswitch_data_4

    :goto_e
    move/from16 v10, v18

    goto/16 :goto_f

    :sswitch_1e
    const-string v10, "segment_id"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_30

    goto :goto_e

    :cond_30
    const/16 v10, 0x9

    goto/16 :goto_f

    :sswitch_1f
    const-string v10, "replay_type"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_31

    goto :goto_e

    :cond_31
    const/16 v10, 0x8

    goto :goto_f

    :sswitch_20
    const-string v10, "trace_ids"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_32

    goto :goto_e

    :cond_32
    const/4 v10, 0x7

    goto :goto_f

    :sswitch_21
    const-string v10, "error_ids"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_33

    goto :goto_e

    :cond_33
    move/from16 v10, v17

    goto :goto_f

    :sswitch_22
    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_34

    goto :goto_e

    :cond_34
    const/4 v10, 0x5

    goto :goto_f

    :sswitch_23
    const-string v10, "urls"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_35

    goto :goto_e

    :cond_35
    const/4 v10, 0x4

    goto :goto_f

    :sswitch_24
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_36

    goto :goto_e

    :cond_36
    const/4 v10, 0x3

    goto :goto_f

    :sswitch_25
    const-string v10, "replay_start_timestamp"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_37

    goto :goto_e

    :cond_37
    const/4 v10, 0x2

    goto :goto_f

    :sswitch_26
    const-string v10, "replay_id"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_38

    goto :goto_e

    :cond_38
    const/4 v10, 0x1

    goto :goto_f

    :sswitch_27
    const-string v10, "segment_names"

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_39

    goto :goto_e

    :cond_39
    const/4 v10, 0x0

    :goto_f
    packed-switch v10, :pswitch_data_5

    invoke-static {v1, v5, v0, v2}, Lio/sentry/config/a;->m(Lio/sentry/Y1;Ljava/lang/String;Lio/sentry/o1;Lio/sentry/ILogger;)Z

    move-result v10

    if-nez v10, :cond_3b

    if-nez v22, :cond_3a

    new-instance v10, Ljava/util/HashMap;

    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    goto :goto_10

    :cond_3a
    move-object/from16 v10, v22

    :goto_10
    invoke-interface {v0, v2, v10, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    move-object v5, v10

    goto/16 :goto_d

    :cond_3b
    :goto_11
    move-object/from16 v5, v22

    goto/16 :goto_d

    :pswitch_25
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v5

    move-object/from16 v19, v5

    goto :goto_11

    :pswitch_26
    new-instance v3, Lio/sentry/f;

    const/16 v5, 0x14

    invoke-direct {v3, v5}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v3}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/V2;

    goto :goto_11

    :pswitch_27
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    move-object v12, v5

    goto :goto_11

    :pswitch_28
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    move-object v9, v5

    goto :goto_11

    :pswitch_29
    invoke-interface/range {p1 .. p2}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v4

    goto :goto_11

    :pswitch_2a
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    move-object v8, v5

    goto :goto_11

    :pswitch_2b
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    move-object v14, v5

    goto :goto_11

    :pswitch_2c
    invoke-interface/range {p1 .. p2}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v5

    move-object v7, v5

    goto :goto_11

    :pswitch_2d
    new-instance v5, Lio/sentry/clientreport/a;

    const/16 v6, 0x17

    invoke-direct {v5, v6}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v5}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/protocol/w;

    move-object v6, v5

    goto :goto_11

    :pswitch_2e
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    move-object v15, v5

    goto :goto_11

    :cond_3c
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v14, :cond_3d

    iput-object v14, v1, Lio/sentry/W2;->q:Ljava/lang/String;

    :cond_3d
    if-eqz v3, :cond_3e

    iput-object v3, v1, Lio/sentry/W2;->r:Lio/sentry/V2;

    :cond_3e
    if-eqz v19, :cond_3f

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, v1, Lio/sentry/W2;->t:I

    :cond_3f
    if-eqz v4, :cond_40

    iput-object v4, v1, Lio/sentry/W2;->u:Ljava/util/Date;

    :cond_40
    iput-object v6, v1, Lio/sentry/W2;->s:Lio/sentry/protocol/w;

    iput-object v7, v1, Lio/sentry/W2;->v:Ljava/util/Date;

    iput-object v8, v1, Lio/sentry/W2;->w:Ljava/util/List;

    iput-object v9, v1, Lio/sentry/W2;->x:Ljava/util/List;

    iput-object v12, v1, Lio/sentry/W2;->y:Ljava/util/List;

    iput-object v15, v1, Lio/sentry/W2;->z:Ljava/util/List;

    move-object/from16 v5, v22

    iput-object v5, v1, Lio/sentry/W2;->A:Ljava/util/HashMap;

    return-object v1

    :pswitch_2f
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v1, 0x0

    const/4 v14, 0x0

    :goto_12
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v3

    sget-object v5, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v3, v5, :cond_43

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, "items"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_42

    if-nez v1, :cond_41

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    :cond_41
    invoke-interface {v0, v2, v1, v3}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_12

    :cond_42
    new-instance v3, Lio/sentry/f;

    invoke-direct {v3, v4}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v3}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object v3

    move-object v14, v3

    goto :goto_12

    :cond_43
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v14, :cond_44

    new-instance v0, Lio/sentry/B2;

    invoke-direct {v0, v14}, Lio/sentry/B2;-><init>(Ljava/util/List;)V

    iput-object v1, v0, Lio/sentry/B2;->b:Ljava/util/HashMap;

    return-object v0

    :cond_44
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"items\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_30
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v14, 0x0

    :goto_13
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v15

    move-object/from16 v16, v4

    sget-object v4, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v15, v4, :cond_4e

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v15

    sparse-switch v15, :sswitch_data_5

    :goto_14
    move/from16 v15, v18

    goto :goto_15

    :sswitch_28
    invoke-virtual {v4, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_45

    goto :goto_14

    :cond_45
    const/4 v15, 0x7

    goto :goto_15

    :sswitch_29
    const-string v15, "attributes"

    invoke-virtual {v4, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_46

    goto :goto_14

    :cond_46
    move/from16 v15, v17

    goto :goto_15

    :sswitch_2a
    const-string v15, "value"

    invoke-virtual {v4, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_47

    goto :goto_14

    :cond_47
    const/4 v15, 0x5

    goto :goto_15

    :sswitch_2b
    invoke-virtual {v4, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_48

    goto :goto_14

    :cond_48
    const/4 v15, 0x4

    goto :goto_15

    :sswitch_2c
    const-string v15, "unit"

    invoke-virtual {v4, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_49

    goto :goto_14

    :cond_49
    const/4 v15, 0x3

    goto :goto_15

    :sswitch_2d
    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_4a

    goto :goto_14

    :cond_4a
    const/4 v15, 0x2

    goto :goto_15

    :sswitch_2e
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_4b

    goto :goto_14

    :cond_4b
    const/4 v15, 0x1

    goto :goto_15

    :sswitch_2f
    const-string v15, "span_id"

    invoke-virtual {v4, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_4c

    goto :goto_14

    :cond_4c
    const/4 v15, 0x0

    :goto_15
    packed-switch v15, :pswitch_data_6

    if-nez v16, :cond_4d

    new-instance v15, Ljava/util/HashMap;

    invoke-direct {v15}, Ljava/util/HashMap;-><init>()V

    goto :goto_16

    :cond_4d
    move-object/from16 v15, v16

    :goto_16
    invoke-interface {v0, v2, v15, v4}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    move-object v4, v15

    goto :goto_13

    :pswitch_31
    new-instance v4, Lio/sentry/clientreport/a;

    const/16 v14, 0x17

    invoke-direct {v4, v14}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v4}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/protocol/w;

    move-object v14, v4

    :goto_17
    move-object/from16 v4, v16

    goto/16 :goto_13

    :pswitch_32
    new-instance v4, Lio/sentry/f;

    const/16 v8, 0xe

    invoke-direct {v4, v8}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v4}, Lio/sentry/o1;->P(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/HashMap;

    move-result-object v4

    move-object v8, v4

    goto :goto_17

    :pswitch_33
    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v4

    move-object v7, v4

    goto :goto_17

    :pswitch_34
    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v1

    goto :goto_17

    :pswitch_35
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    move-object v10, v4

    goto :goto_17

    :pswitch_36
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    goto :goto_17

    :pswitch_37
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    move-object v6, v4

    goto :goto_17

    :pswitch_38
    new-instance v4, Lio/sentry/f;

    const/16 v9, 0x17

    invoke-direct {v4, v9}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v4}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/j3;

    move-object v9, v4

    goto :goto_17

    :cond_4e
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v14, :cond_53

    if-eqz v1, :cond_52

    if-eqz v3, :cond_51

    if-eqz v6, :cond_50

    if-eqz v7, :cond_4f

    new-instance v0, Lio/sentry/A2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v14, v0, Lio/sentry/A2;->a:Lio/sentry/protocol/w;

    iput-object v1, v0, Lio/sentry/A2;->c:Ljava/lang/Double;

    iput-object v6, v0, Lio/sentry/A2;->d:Ljava/lang/String;

    iput-object v3, v0, Lio/sentry/A2;->f:Ljava/lang/String;

    iput-object v7, v0, Lio/sentry/A2;->g:Ljava/lang/Double;

    iput-object v8, v0, Lio/sentry/A2;->h:Ljava/util/Map;

    iput-object v9, v0, Lio/sentry/A2;->b:Lio/sentry/j3;

    iput-object v10, v0, Lio/sentry/A2;->e:Ljava/lang/String;

    move-object/from16 v4, v16

    iput-object v4, v0, Lio/sentry/A2;->i:Ljava/util/HashMap;

    return-object v0

    :cond_4f
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"value\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_50
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"name\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_51
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"type\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_52
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"timestamp\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_53
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"trace_id\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_39
    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lio/sentry/x2;->valueOf(Ljava/lang/String;)Lio/sentry/x2;

    move-result-object v0

    return-object v0

    :pswitch_3a
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v1, 0x0

    const/4 v14, 0x0

    :goto_18
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v3

    sget-object v4, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v3, v4, :cond_56

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "items"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_55

    if-nez v1, :cond_54

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    :cond_54
    invoke-interface {v0, v2, v1, v3}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_18

    :cond_55
    new-instance v3, Lio/sentry/f;

    const/16 v4, 0xd

    invoke-direct {v3, v4}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v3}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object v3

    move-object v14, v3

    goto :goto_18

    :cond_56
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v14, :cond_57

    new-instance v0, Lio/sentry/w2;

    const/4 v2, 0x0

    invoke-direct {v0, v14, v2}, Lio/sentry/w2;-><init>(Ljava/lang/Object;I)V

    iput-object v1, v0, Lio/sentry/w2;->c:Ljava/util/AbstractMap;

    return-object v0

    :cond_57
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"items\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_3b
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v14, 0x0

    :goto_19
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v4

    sget-object v5, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v4, v5, :cond_5b

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5a

    const-string v5, "value"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_59

    if-nez v3, :cond_58

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    :cond_58
    invoke-interface {v0, v2, v3, v4}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_19

    :cond_59
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v1

    goto :goto_19

    :cond_5a
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    move-object v14, v4

    goto :goto_19

    :cond_5b
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v14, :cond_5c

    new-instance v0, Lio/sentry/protocol/n;

    invoke-direct {v0, v14, v1}, Lio/sentry/protocol/n;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v3, v0, Lio/sentry/protocol/n;->d:Ljava/util/AbstractMap;

    return-object v0

    :cond_5c
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"type\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_3c
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v14, 0x0

    :goto_1a
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v9

    sget-object v10, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v9, v10, :cond_65

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    move-result v10

    sparse-switch v10, :sswitch_data_6

    :goto_1b
    move/from16 v10, v18

    goto :goto_1c

    :sswitch_30
    invoke-virtual {v9, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_5d

    goto :goto_1b

    :cond_5d
    move/from16 v10, v17

    goto :goto_1c

    :sswitch_31
    const-string v10, "attributes"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_5e

    goto :goto_1b

    :cond_5e
    const/4 v10, 0x5

    goto :goto_1c

    :sswitch_32
    const-string v10, "level"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_5f

    goto :goto_1b

    :cond_5f
    const/4 v10, 0x4

    goto :goto_1c

    :sswitch_33
    invoke-virtual {v9, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_60

    goto :goto_1b

    :cond_60
    const/4 v10, 0x3

    goto :goto_1c

    :sswitch_34
    const-string v10, "body"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_61

    goto :goto_1b

    :cond_61
    const/4 v10, 0x2

    goto :goto_1c

    :sswitch_35
    const-string v10, "severity_number"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_62

    goto :goto_1b

    :cond_62
    const/4 v10, 0x1

    goto :goto_1c

    :sswitch_36
    const-string v10, "span_id"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_63

    goto :goto_1b

    :cond_63
    const/4 v10, 0x0

    :goto_1c
    packed-switch v10, :pswitch_data_7

    if-nez v4, :cond_64

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    :cond_64
    invoke-interface {v0, v2, v4, v9}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_1a

    :pswitch_3d
    new-instance v9, Lio/sentry/clientreport/a;

    const/16 v14, 0x17

    invoke-direct {v9, v14}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v9}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lio/sentry/protocol/w;

    move-object v14, v9

    goto :goto_1a

    :pswitch_3e
    new-instance v6, Lio/sentry/f;

    const/16 v9, 0xe

    invoke-direct {v6, v9}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v6}, Lio/sentry/o1;->P(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/HashMap;

    move-result-object v6

    goto/16 :goto_1a

    :pswitch_3f
    new-instance v5, Lio/sentry/f;

    const/16 v9, 0x10

    invoke-direct {v5, v9}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v5}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/x2;

    goto/16 :goto_1a

    :pswitch_40
    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v1

    goto/16 :goto_1a

    :pswitch_41
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    goto/16 :goto_1a

    :pswitch_42
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v7

    goto/16 :goto_1a

    :pswitch_43
    new-instance v8, Lio/sentry/f;

    const/16 v9, 0x17

    invoke-direct {v8, v9}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v8}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lio/sentry/j3;

    goto/16 :goto_1a

    :cond_65
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v14, :cond_69

    if-eqz v1, :cond_68

    if-eqz v3, :cond_67

    if-eqz v5, :cond_66

    new-instance v0, Lio/sentry/v2;

    invoke-direct {v0, v14, v1, v3, v5}, Lio/sentry/v2;-><init>(Lio/sentry/protocol/w;Ljava/lang/Double;Ljava/lang/String;Lio/sentry/x2;)V

    iput-object v6, v0, Lio/sentry/v2;->g:Ljava/util/Map;

    iput-object v7, v0, Lio/sentry/v2;->f:Ljava/lang/Integer;

    iput-object v8, v0, Lio/sentry/v2;->b:Lio/sentry/j3;

    iput-object v4, v0, Lio/sentry/v2;->h:Ljava/util/HashMap;

    return-object v0

    :cond_66
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"level\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_67
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"body\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_68
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"timestamp\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_69
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"trace_id\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_44
    new-instance v1, Lio/sentry/u2;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v14, 0x0

    :goto_1d
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v3

    sget-object v4, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v3, v4, :cond_70

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v4

    sparse-switch v4, :sswitch_data_7

    :goto_1e
    move/from16 v4, v18

    goto :goto_1f

    :sswitch_37
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6a

    goto :goto_1e

    :cond_6a
    const/4 v4, 0x4

    goto :goto_1f

    :sswitch_38
    const-string v4, "class_name"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6b

    goto :goto_1e

    :cond_6b
    const/4 v4, 0x3

    goto :goto_1f

    :sswitch_39
    const-string v4, "address"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6c

    goto :goto_1e

    :cond_6c
    const/4 v4, 0x2

    goto :goto_1f

    :sswitch_3a
    const-string v4, "thread_id"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6d

    goto :goto_1e

    :cond_6d
    const/4 v4, 0x1

    goto :goto_1f

    :sswitch_3b
    const-string v4, "package_name"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6e

    goto :goto_1e

    :cond_6e
    const/4 v4, 0x0

    :goto_1f
    packed-switch v4, :pswitch_data_8

    if-nez v14, :cond_6f

    new-instance v14, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v14}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_6f
    invoke-interface {v0, v2, v14, v3}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_1d

    :pswitch_45
    invoke-interface {v0}, Lio/sentry/o1;->nextInt()I

    move-result v3

    iput v3, v1, Lio/sentry/u2;->a:I

    goto :goto_1d

    :pswitch_46
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v1, Lio/sentry/u2;->d:Ljava/lang/String;

    goto :goto_1d

    :pswitch_47
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v1, Lio/sentry/u2;->b:Ljava/lang/String;

    goto :goto_1d

    :pswitch_48
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v3

    iput-object v3, v1, Lio/sentry/u2;->e:Ljava/lang/Long;

    goto :goto_1d

    :pswitch_49
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v1, Lio/sentry/u2;->c:Ljava/lang/String;

    goto :goto_1d

    :cond_70
    iput-object v14, v1, Lio/sentry/u2;->f:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v1

    :pswitch_4a
    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lio/sentry/t2;->valueOf(Ljava/lang/String;)Lio/sentry/t2;

    move-result-object v0

    return-object v0

    :pswitch_4b
    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lio/sentry/s2;->valueOfLabel(Ljava/lang/String;)Lio/sentry/s2;

    move-result-object v0

    return-object v0

    :pswitch_4c
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v1, Lio/sentry/k2;

    invoke-direct {v1}, Lio/sentry/k2;-><init>()V

    const/4 v14, 0x0

    :cond_71
    :goto_20
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v3

    sget-object v5, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v3, v5, :cond_7c

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_8

    :goto_21
    move/from16 v5, v18

    goto/16 :goto_22

    :sswitch_3c
    const-string v5, "transaction"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_72

    goto :goto_21

    :cond_72
    const/16 v5, 0x8

    goto/16 :goto_22

    :sswitch_3d
    const-string v5, "exception"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_73

    goto :goto_21

    :cond_73
    const/4 v5, 0x7

    goto :goto_22

    :sswitch_3e
    const-string v5, "modules"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_74

    goto :goto_21

    :cond_74
    move/from16 v5, v17

    goto :goto_22

    :sswitch_3f
    const-string v5, "message"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_75

    goto :goto_21

    :cond_75
    const/4 v5, 0x5

    goto :goto_22

    :sswitch_40
    const-string v5, "level"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_76

    goto :goto_21

    :cond_76
    const/4 v5, 0x4

    goto :goto_22

    :sswitch_41
    invoke-virtual {v3, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_77

    goto :goto_21

    :cond_77
    const/4 v5, 0x3

    goto :goto_22

    :sswitch_42
    const-string v5, "logger"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_78

    goto :goto_21

    :cond_78
    const/4 v5, 0x2

    goto :goto_22

    :sswitch_43
    const-string v5, "threads"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_79

    goto :goto_21

    :cond_79
    const/4 v5, 0x1

    goto :goto_22

    :sswitch_44
    const-string v5, "fingerprint"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7a

    goto :goto_21

    :cond_7a
    const/4 v5, 0x0

    :goto_22
    packed-switch v5, :pswitch_data_9

    invoke-static {v1, v3, v0, v2}, Lio/sentry/config/a;->m(Lio/sentry/Y1;Ljava/lang/String;Lio/sentry/o1;Lio/sentry/ILogger;)Z

    move-result v5

    if-nez v5, :cond_71

    if-nez v14, :cond_7b

    new-instance v14, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v14}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_7b
    invoke-interface {v0, v2, v14, v3}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_20

    :pswitch_4d
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v1, Lio/sentry/k2;->v:Ljava/lang/String;

    goto/16 :goto_20

    :pswitch_4e
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    new-instance v3, Lio/sentry/J0;

    new-instance v5, Lio/sentry/clientreport/a;

    const/16 v7, 0x16

    invoke-direct {v5, v7}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v5}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object v5

    invoke-direct {v3, v5}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    iput-object v3, v1, Lio/sentry/k2;->t:Lio/sentry/J0;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    goto/16 :goto_20

    :pswitch_4f
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map;

    invoke-static {v3}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v3

    iput-object v3, v1, Lio/sentry/k2;->y:Ljava/util/AbstractMap;

    goto/16 :goto_20

    :pswitch_50
    new-instance v3, Lio/sentry/clientreport/a;

    invoke-direct {v3, v4}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v3}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/protocol/p;

    iput-object v3, v1, Lio/sentry/k2;->q:Lio/sentry/protocol/p;

    goto/16 :goto_20

    :pswitch_51
    new-instance v3, Lio/sentry/f;

    invoke-direct {v3, v6}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v3}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/t2;

    iput-object v3, v1, Lio/sentry/k2;->u:Lio/sentry/t2;

    goto/16 :goto_20

    :pswitch_52
    invoke-interface/range {p1 .. p2}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v3

    if-eqz v3, :cond_71

    iput-object v3, v1, Lio/sentry/k2;->p:Ljava/util/Date;

    goto/16 :goto_20

    :pswitch_53
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v1, Lio/sentry/k2;->r:Ljava/lang/String;

    goto/16 :goto_20

    :pswitch_54
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    new-instance v3, Lio/sentry/J0;

    new-instance v5, Lio/sentry/protocol/D;

    const/4 v7, 0x0

    invoke-direct {v5, v7}, Lio/sentry/protocol/D;-><init>(I)V

    invoke-interface {v0, v2, v5}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object v5

    invoke-direct {v3, v5}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    iput-object v3, v1, Lio/sentry/k2;->s:Lio/sentry/J0;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    goto/16 :goto_20

    :pswitch_55
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    if-eqz v3, :cond_71

    iput-object v3, v1, Lio/sentry/k2;->w:Ljava/util/List;

    goto/16 :goto_20

    :cond_7c
    iput-object v14, v1, Lio/sentry/k2;->x:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v1

    :pswitch_56
    move v1, v7

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    :goto_23
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_86

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_9

    :goto_24
    move/from16 v6, v18

    goto/16 :goto_25

    :sswitch_45
    const-string v6, "platform"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7d

    goto :goto_24

    :cond_7d
    const/4 v6, 0x7

    goto :goto_25

    :sswitch_46
    const-string v6, "content_type"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7e

    goto :goto_24

    :cond_7e
    move/from16 v6, v17

    goto :goto_25

    :sswitch_47
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7f

    goto :goto_24

    :cond_7f
    const/4 v6, 0x5

    goto :goto_25

    :sswitch_48
    const-string v6, "attachment_type"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_80

    goto :goto_24

    :cond_80
    const/4 v6, 0x4

    goto :goto_25

    :sswitch_49
    const-string v6, "filename"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_81

    goto :goto_24

    :cond_81
    const/4 v6, 0x3

    goto :goto_25

    :sswitch_4a
    const-string v6, "length"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_82

    goto :goto_24

    :cond_82
    const/4 v6, 0x2

    goto :goto_25

    :sswitch_4b
    const-string v6, "meta_length"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_83

    goto :goto_24

    :cond_83
    const/4 v6, 0x1

    goto :goto_25

    :sswitch_4c
    const-string v6, "item_count"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_84

    goto :goto_24

    :cond_84
    const/4 v6, 0x0

    :goto_25
    packed-switch v6, :pswitch_data_a

    if-nez v4, :cond_85

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    :cond_85
    invoke-interface {v0, v2, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_23

    :pswitch_57
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v29

    goto/16 :goto_23

    :pswitch_58
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v26

    goto/16 :goto_23

    :pswitch_59
    new-instance v5, Lio/sentry/f;

    invoke-direct {v5, v1}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v5}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v23, v5

    check-cast v23, Lio/sentry/s2;

    goto/16 :goto_23

    :pswitch_5a
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v28

    goto/16 :goto_23

    :pswitch_5b
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v27

    goto/16 :goto_23

    :pswitch_5c
    invoke-interface {v0}, Lio/sentry/o1;->nextInt()I

    move-result v5

    move/from16 v24, v5

    goto/16 :goto_23

    :pswitch_5d
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v3

    goto/16 :goto_23

    :pswitch_5e
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v30

    goto/16 :goto_23

    :cond_86
    if-eqz v23, :cond_88

    new-instance v22, Lio/sentry/j2;

    if-eqz v3, :cond_87

    new-instance v14, Lnr;

    const/16 v1, 0xc

    invoke-direct {v14, v3, v1}, Lnr;-><init>(Ljava/lang/Object;I)V

    move-object/from16 v31, v14

    goto :goto_26

    :cond_87
    const/16 v31, 0x0

    :goto_26
    const/16 v25, 0x0

    invoke-direct/range {v22 .. v31}, Lio/sentry/j2;-><init>(Lio/sentry/s2;ILjava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/concurrent/Callable;)V

    move-object/from16 v1, v22

    iput-object v4, v1, Lio/sentry/j2;->j:Ljava/util/HashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v1

    :cond_88
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Missing required field \"type\""

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v3, v1, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_5f
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v14, 0x0

    :goto_27
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v6

    sget-object v7, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v6, v7, :cond_8e

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_a

    :goto_28
    move/from16 v7, v18

    goto :goto_29

    :sswitch_4d
    const-string v7, "sent_at"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_89

    goto :goto_28

    :cond_89
    const/4 v7, 0x3

    goto :goto_29

    :sswitch_4e
    const-string v7, "event_id"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_8a

    goto :goto_28

    :cond_8a
    const/4 v7, 0x2

    goto :goto_29

    :sswitch_4f
    const-string v7, "trace"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_8b

    goto :goto_28

    :cond_8b
    const/4 v7, 0x1

    goto :goto_29

    :sswitch_50
    const-string v7, "sdk"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_8c

    goto :goto_28

    :cond_8c
    const/4 v7, 0x0

    :goto_29
    packed-switch v7, :pswitch_data_b

    if-nez v5, :cond_8d

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    :cond_8d
    invoke-interface {v0, v2, v5, v6}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_27

    :pswitch_60
    invoke-interface/range {p1 .. p2}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v4

    goto :goto_27

    :pswitch_61
    new-instance v6, Lio/sentry/clientreport/a;

    const/16 v14, 0x17

    invoke-direct {v6, v14}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v6}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/protocol/w;

    move-object v14, v6

    goto :goto_27

    :pswitch_62
    new-instance v3, Lio/sentry/f;

    const/16 v6, 0x19

    invoke-direct {v3, v6}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v3}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/n3;

    goto :goto_27

    :pswitch_63
    new-instance v1, Lio/sentry/clientreport/a;

    const/16 v6, 0x15

    invoke-direct {v1, v6}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v1}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/protocol/u;

    goto/16 :goto_27

    :cond_8e
    new-instance v2, Lio/sentry/d2;

    invoke-direct {v2, v14, v1, v3}, Lio/sentry/d2;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/u;Lio/sentry/n3;)V

    iput-object v4, v2, Lio/sentry/d2;->d:Ljava/util/Date;

    iput-object v5, v2, Lio/sentry/d2;->e:Ljava/util/HashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v2

    :pswitch_64
    invoke-static/range {p1 .. p2}, Lio/sentry/f;->c(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/T1;

    move-result-object v0

    return-object v0

    :pswitch_65
    new-instance v1, Lio/sentry/C1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_2a
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_91

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "segment_id"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_90

    if-nez v3, :cond_8f

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    :cond_8f
    invoke-interface {v0, v2, v3, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_2a

    :cond_90
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v4

    goto :goto_2a

    :cond_91
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    const/4 v7, 0x1

    invoke-interface {v0, v7}, Lio/sentry/o1;->setLenient(Z)V

    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    const/4 v10, 0x0

    invoke-interface {v0, v10}, Lio/sentry/o1;->setLenient(Z)V

    if-eqz v5, :cond_9f

    new-instance v14, Ljava/util/ArrayList;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v0

    invoke-direct {v14, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    instance-of v6, v5, Ljava/util/Map;

    if-eqz v6, :cond_9e

    check-cast v5, Ljava/util/Map;

    new-instance v6, Lio/sentry/util/i;

    invoke-direct {v6, v5}, Lio/sentry/util/i;-><init>(Ljava/util/Map;)V

    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_2c
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_9e

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/Map$Entry;

    invoke-interface {v9}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_9c

    invoke-static {}, Lio/sentry/rrweb/c;->values()[Lio/sentry/rrweb/c;

    move-result-object v12

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    aget-object v9, v12, v9

    sget-object v12, Lio/sentry/B1;->b:[I

    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    move-result v13

    aget v12, v12, v13

    const-string v13, "data"

    if-eq v12, v7, :cond_98

    const/4 v15, 0x2

    if-eq v12, v15, :cond_97

    const-string v15, "Unsupported rrweb event type %s"

    const/4 v10, 0x3

    if-eq v12, v10, :cond_92

    sget-object v12, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v9

    invoke-interface {v2, v12, v15, v9}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_2f

    :cond_92
    invoke-interface {v5, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/Map;

    if-nez v12, :cond_93

    sget-object v12, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    :cond_93
    const-string v13, "tag"

    invoke-interface {v12, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    if-eqz v12, :cond_9d

    invoke-virtual {v12}, Ljava/lang/String;->hashCode()I

    move-result v13

    sparse-switch v13, :sswitch_data_b

    :goto_2d
    move/from16 v12, v18

    goto :goto_2e

    :sswitch_51
    const-string v13, "breadcrumb"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_94

    goto :goto_2d

    :cond_94
    const/4 v12, 0x2

    goto :goto_2e

    :sswitch_52
    const-string v13, "video"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_95

    goto :goto_2d

    :cond_95
    move v12, v7

    goto :goto_2e

    :sswitch_53
    const-string v13, "performanceSpan"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_96

    goto :goto_2d

    :cond_96
    const/4 v12, 0x0

    :goto_2e
    packed-switch v12, :pswitch_data_c

    sget-object v12, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v9

    invoke-interface {v2, v12, v15, v9}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_2f

    :pswitch_66
    invoke-static {v6, v2}, Lio/sentry/protocol/D;->c(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/rrweb/a;

    move-result-object v9

    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    :pswitch_67
    invoke-static {v6, v2}, Lio/sentry/protocol/D;->h(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/rrweb/m;

    move-result-object v9

    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    :pswitch_68
    invoke-static {v6, v2}, Lio/sentry/protocol/D;->g(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/rrweb/l;

    move-result-object v9

    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    :cond_97
    const/4 v10, 0x3

    invoke-static {v6, v2}, Lio/sentry/protocol/D;->f(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/rrweb/j;

    move-result-object v9

    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    :cond_98
    const/4 v10, 0x3

    invoke-interface {v5, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/Map;

    if-nez v9, :cond_99

    sget-object v9, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    :cond_99
    const-string v12, "source"

    invoke-interface {v9, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    if-eqz v9, :cond_9d

    invoke-static {}, Lio/sentry/rrweb/d;->values()[Lio/sentry/rrweb/d;

    move-result-object v12

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    aget-object v9, v12, v9

    sget-object v12, Lio/sentry/B1;->a:[I

    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    move-result v13

    aget v12, v12, v13

    if-eq v12, v7, :cond_9b

    const/4 v15, 0x2

    if-eq v12, v15, :cond_9a

    sget-object v12, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v13, "Unsupported rrweb incremental snapshot type %s"

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v9

    invoke-interface {v2, v12, v13, v9}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_2f

    :cond_9a
    invoke-static {v6, v2}, Lio/sentry/protocol/D;->e(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/rrweb/i;

    move-result-object v9

    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    :cond_9b
    invoke-static {v6, v2}, Lio/sentry/protocol/D;->d(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/rrweb/g;

    move-result-object v9

    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    :cond_9c
    const/4 v10, 0x3

    :cond_9d
    :goto_2f
    const/4 v10, 0x0

    goto/16 :goto_2c

    :cond_9e
    const/4 v10, 0x3

    const/4 v10, 0x0

    goto/16 :goto_2b

    :cond_9f
    const/4 v14, 0x0

    :cond_a0
    iput-object v4, v1, Lio/sentry/C1;->a:Ljava/lang/Integer;

    iput-object v14, v1, Lio/sentry/C1;->b:Ljava/util/List;

    iput-object v3, v1, Lio/sentry/C1;->c:Ljava/util/HashMap;

    return-object v1

    :pswitch_69
    move v7, v15

    const/4 v10, 0x3

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v1, Lio/sentry/y1;

    const-wide/16 v3, 0x0

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    sget-object v4, Lio/sentry/l1;->a:Lio/sentry/l1;

    invoke-direct {v1, v4, v3, v3}, Lio/sentry/y1;-><init>(Lio/sentry/r0;Ljava/lang/Long;Ljava/lang/Long;)V

    const/4 v14, 0x0

    :cond_a1
    :goto_30
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v3

    sget-object v4, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v3, v4, :cond_aa

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v4

    sparse-switch v4, :sswitch_data_c

    :goto_31
    move/from16 v4, v18

    goto :goto_32

    :sswitch_54
    const-string v4, "relative_cpu_start_ms"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a2

    goto :goto_31

    :cond_a2
    move/from16 v4, v17

    goto :goto_32

    :sswitch_55
    const-string v4, "relative_cpu_end_ms"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a3

    goto :goto_31

    :cond_a3
    const/4 v4, 0x5

    goto :goto_32

    :sswitch_56
    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a4

    goto :goto_31

    :cond_a4
    const/4 v4, 0x4

    goto :goto_32

    :sswitch_57
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a5

    goto :goto_31

    :cond_a5
    move v4, v10

    goto :goto_32

    :sswitch_58
    const-string v4, "id"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a6

    goto :goto_31

    :cond_a6
    const/4 v4, 0x2

    goto :goto_32

    :sswitch_59
    const-string v4, "relative_end_ns"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a7

    goto :goto_31

    :cond_a7
    move v4, v7

    goto :goto_32

    :sswitch_5a
    const-string v4, "relative_start_ns"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a8

    goto :goto_31

    :cond_a8
    const/4 v4, 0x0

    :goto_32
    packed-switch v4, :pswitch_data_d

    if-nez v14, :cond_a9

    new-instance v14, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v14}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_a9
    invoke-interface {v0, v2, v14, v3}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_30

    :pswitch_6a
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_a1

    iput-object v3, v1, Lio/sentry/y1;->f:Ljava/lang/Long;

    goto :goto_30

    :pswitch_6b
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_a1

    iput-object v3, v1, Lio/sentry/y1;->g:Ljava/lang/Long;

    goto/16 :goto_30

    :pswitch_6c
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_a1

    iput-object v3, v1, Lio/sentry/y1;->b:Ljava/lang/String;

    goto/16 :goto_30

    :pswitch_6d
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_a1

    iput-object v3, v1, Lio/sentry/y1;->c:Ljava/lang/String;

    goto/16 :goto_30

    :pswitch_6e
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_a1

    iput-object v3, v1, Lio/sentry/y1;->a:Ljava/lang/String;

    goto/16 :goto_30

    :pswitch_6f
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_a1

    iput-object v3, v1, Lio/sentry/y1;->e:Ljava/lang/Long;

    goto/16 :goto_30

    :pswitch_70
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_a1

    iput-object v3, v1, Lio/sentry/y1;->d:Ljava/lang/Long;

    goto/16 :goto_30

    :cond_aa
    iput-object v14, v1, Lio/sentry/y1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v1

    :pswitch_71
    move v1, v7

    move v7, v15

    const/4 v10, 0x3

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v22, Lio/sentry/x1;

    new-instance v3, Ljava/io/File;

    const-string v5, "dummy"

    invoke-direct {v3, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    new-instance v24, Ljava/util/Date;

    invoke-direct/range {v24 .. v24}, Ljava/util/Date;-><init>()V

    new-instance v25, Ljava/util/ArrayList;

    invoke-direct/range {v25 .. v25}, Ljava/util/ArrayList;-><init>()V

    sget-object v5, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v5}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v27

    new-instance v8, Lio/sentry/h3;

    sget-object v11, Lio/sentry/j3;->b:Lio/sentry/j3;

    const-string v14, "op"

    const/4 v15, 0x0

    invoke-direct {v8, v5, v11, v14, v15}, Lio/sentry/h3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Ljava/lang/String;Lio/sentry/j3;)V

    iget-object v5, v8, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    invoke-virtual {v5}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v28

    new-instance v5, Lio/sentry/M;

    invoke-direct {v5, v7}, Lio/sentry/M;-><init>(I)V

    new-instance v42, Ljava/util/HashMap;

    invoke-direct/range {v42 .. v42}, Ljava/util/HashMap;-><init>()V

    const-string v26, ""

    const-string v29, "0"

    const/16 v30, 0x0

    const-string v31, ""

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-string v41, "normal"

    move-object/from16 v23, v3

    move-object/from16 v32, v5

    invoke-direct/range {v22 .. v42}, Lio/sentry/x1;-><init>(Ljava/io/File;Ljava/util/Date;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    move-object/from16 v3, v22

    move-object v14, v15

    :cond_ab
    :goto_33
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v8, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v8, :cond_c7

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v8

    sparse-switch v8, :sswitch_data_d

    :goto_34
    move/from16 v8, v18

    goto/16 :goto_35

    :sswitch_5b
    const-string v8, "transactions"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_ac

    goto :goto_34

    :cond_ac
    const/16 v8, 0x19

    goto/16 :goto_35

    :sswitch_5c
    const-string v8, "sampled_profile"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_ad

    goto :goto_34

    :cond_ad
    const/16 v8, 0x18

    goto/16 :goto_35

    :sswitch_5d
    const-string v8, "platform"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_ae

    goto :goto_34

    :cond_ae
    const/16 v8, 0x17

    goto/16 :goto_35

    :sswitch_5e
    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_af

    goto :goto_34

    :cond_af
    const/16 v8, 0x16

    goto/16 :goto_35

    :sswitch_5f
    const-string v8, "truncation_reason"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_b0

    goto :goto_34

    :cond_b0
    const/16 v8, 0x15

    goto/16 :goto_35

    :sswitch_60
    const-string v8, "device_os_version"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_b1

    goto :goto_34

    :cond_b1
    const/16 v8, 0x14

    goto/16 :goto_35

    :sswitch_61
    const-string v8, "transaction_id"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_b2

    goto :goto_34

    :cond_b2
    const/16 v8, 0x13

    goto/16 :goto_35

    :sswitch_62
    const-string v8, "architecture"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_b3

    goto :goto_34

    :cond_b3
    const/16 v8, 0x12

    goto/16 :goto_35

    :sswitch_63
    const-string v8, "device_os_name"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_b4

    goto :goto_34

    :cond_b4
    move v8, v4

    goto/16 :goto_35

    :sswitch_64
    const-string v8, "transaction_name"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_b5

    goto :goto_34

    :cond_b5
    const/16 v8, 0x10

    goto/16 :goto_35

    :sswitch_65
    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_b6

    goto/16 :goto_34

    :cond_b6
    const/16 v8, 0xf

    goto/16 :goto_35

    :sswitch_66
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_b7

    goto/16 :goto_34

    :cond_b7
    const/16 v8, 0xe

    goto/16 :goto_35

    :sswitch_67
    const-string v8, "version_name"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_b8

    goto/16 :goto_34

    :cond_b8
    const/16 v8, 0xd

    goto/16 :goto_35

    :sswitch_68
    const-string v8, "version_code"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_b9

    goto/16 :goto_34

    :cond_b9
    const/16 v8, 0xc

    goto/16 :goto_35

    :sswitch_69
    const-string v8, "device_cpu_frequencies"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_ba

    goto/16 :goto_34

    :cond_ba
    move v8, v6

    goto/16 :goto_35

    :sswitch_6a
    const-string v8, "device_physical_memory_bytes"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_bb

    goto/16 :goto_34

    :cond_bb
    move v8, v1

    goto/16 :goto_35

    :sswitch_6b
    const-string v8, "measurements"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_bc

    goto/16 :goto_34

    :cond_bc
    const/16 v8, 0x9

    goto/16 :goto_35

    :sswitch_6c
    const-string v8, "duration_ns"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_bd

    goto/16 :goto_34

    :cond_bd
    const/16 v8, 0x8

    goto/16 :goto_35

    :sswitch_6d
    const-string v8, "device_is_emulator"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_be

    goto/16 :goto_34

    :cond_be
    const/4 v8, 0x7

    goto :goto_35

    :sswitch_6e
    const-string v8, "device_model"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_bf

    goto/16 :goto_34

    :cond_bf
    move/from16 v8, v17

    goto :goto_35

    :sswitch_6f
    const-string v8, "device_os_build_number"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_c0

    goto/16 :goto_34

    :cond_c0
    const/4 v8, 0x5

    goto :goto_35

    :sswitch_70
    const-string v8, "profile_id"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_c1

    goto/16 :goto_34

    :cond_c1
    const/4 v8, 0x4

    goto :goto_35

    :sswitch_71
    const-string v8, "device_locale"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_c2

    goto/16 :goto_34

    :cond_c2
    move v8, v10

    goto :goto_35

    :sswitch_72
    const-string v8, "build_id"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_c3

    goto/16 :goto_34

    :cond_c3
    const/4 v8, 0x2

    goto :goto_35

    :sswitch_73
    const-string v8, "android_api_level"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_c4

    goto/16 :goto_34

    :cond_c4
    move v8, v7

    goto :goto_35

    :sswitch_74
    const-string v8, "device_manufacturer"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_c5

    goto/16 :goto_34

    :cond_c5
    const/4 v8, 0x0

    :goto_35
    packed-switch v8, :pswitch_data_e

    if-nez v14, :cond_c6

    new-instance v14, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v14}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_c6
    invoke-interface {v0, v2, v14, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    const/4 v11, 0x4

    goto/16 :goto_33

    :pswitch_72
    new-instance v5, Lio/sentry/f;

    const/4 v11, 0x4

    invoke-direct {v5, v11}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v5}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object v5

    if-eqz v5, :cond_ab

    iget-object v8, v3, Lio/sentry/x1;->p:Ljava/util/ArrayList;

    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto/16 :goto_33

    :pswitch_73
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->B:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_74
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->n:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_75
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->v:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_76
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->y:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_77
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->i:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_78
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->u:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_79
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->k:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_7a
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->h:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_7b
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->q:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_7c
    const/4 v11, 0x4

    invoke-interface/range {p1 .. p2}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->z:Ljava/util/Date;

    goto/16 :goto_33

    :pswitch_7d
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->x:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_7e
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->t:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_7f
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->s:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_80
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->l:Ljava/util/List;

    goto/16 :goto_33

    :pswitch_81
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->m:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_82
    const/4 v11, 0x4

    new-instance v5, Lio/sentry/clientreport/a;

    const/4 v15, 0x2

    invoke-direct {v5, v15}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v5}, Lio/sentry/o1;->P(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/HashMap;

    move-result-object v5

    if-eqz v5, :cond_ab

    iget-object v8, v3, Lio/sentry/x1;->A:Ljava/util/Map;

    invoke-interface {v8, v5}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    goto/16 :goto_33

    :pswitch_83
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->r:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_84
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v5

    if-eqz v5, :cond_ab

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    iput-boolean v5, v3, Lio/sentry/x1;->j:Z

    goto/16 :goto_33

    :pswitch_85
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->f:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_86
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->g:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_87
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->w:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_88
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->d:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_89
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->o:Ljava/lang/String;

    goto/16 :goto_33

    :pswitch_8a
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_ab

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    iput v5, v3, Lio/sentry/x1;->c:I

    goto/16 :goto_33

    :pswitch_8b
    const/4 v11, 0x4

    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_ab

    iput-object v5, v3, Lio/sentry/x1;->e:Ljava/lang/String;

    goto/16 :goto_33

    :cond_c7
    iput-object v14, v3, Lio/sentry/x1;->C:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v3

    :pswitch_8c
    const/4 v15, 0x0

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v1, Lio/sentry/v1;

    sget-object v3, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-direct {v1, v3}, Lio/sentry/v1;-><init>(Lio/sentry/protocol/w;)V

    move-object v14, v15

    :cond_c8
    :goto_36
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v3

    sget-object v4, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v3, v4, :cond_cb

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "profiler_id"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_ca

    if-nez v14, :cond_c9

    new-instance v14, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v14}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_c9
    invoke-interface {v0, v2, v14, v3}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_36

    :cond_ca
    new-instance v3, Lio/sentry/clientreport/a;

    const/16 v9, 0x17

    invoke-direct {v3, v9}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v3}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/protocol/w;

    if-eqz v3, :cond_c8

    iput-object v3, v1, Lio/sentry/v1;->a:Lio/sentry/protocol/w;

    goto :goto_36

    :cond_cb
    iput-object v14, v1, Lio/sentry/v1;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v1

    :pswitch_8d
    move v1, v7

    move v7, v15

    const/4 v10, 0x3

    const/4 v11, 0x4

    const/4 v15, 0x0

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v22, Lio/sentry/u1;

    sget-object v23, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    new-instance v26, Ljava/util/HashMap;

    invoke-direct/range {v26 .. v26}, Ljava/util/HashMap;-><init>()V

    const-wide/16 v3, 0x0

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v27

    const-string v28, "android"

    invoke-static {}, Lio/sentry/U2;->empty()Lio/sentry/U2;

    move-result-object v29

    const/16 v25, 0x0

    move-object/from16 v24, v23

    invoke-direct/range {v22 .. v29}, Lio/sentry/u1;-><init>(Lio/sentry/protocol/w;Lio/sentry/protocol/w;Ljava/io/File;Ljava/util/AbstractMap;Ljava/lang/Double;Ljava/lang/String;Lio/sentry/U2;)V

    move-object/from16 v3, v22

    move-object v14, v15

    :goto_37
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v4

    sget-object v5, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v4, v5, :cond_de

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_e

    :goto_38
    move/from16 v20, v18

    goto/16 :goto_39

    :sswitch_75
    const-string v5, "chunk_id"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_cc

    goto :goto_38

    :cond_cc
    const/16 v20, 0xc

    goto/16 :goto_39

    :sswitch_76
    const-string v5, "sampled_profile"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_cd

    goto :goto_38

    :cond_cd
    move/from16 v20, v6

    goto/16 :goto_39

    :sswitch_77
    const-string v5, "platform"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_ce

    goto :goto_38

    :cond_ce
    move/from16 v20, v1

    goto/16 :goto_39

    :sswitch_78
    const-string v5, "client_sdk"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_cf

    goto :goto_38

    :cond_cf
    const/16 v20, 0x9

    goto/16 :goto_39

    :sswitch_79
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d0

    goto :goto_38

    :cond_d0
    const/16 v20, 0x8

    goto/16 :goto_39

    :sswitch_7a
    const-string v5, "content_type"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d1

    goto :goto_38

    :cond_d1
    const/16 v20, 0x7

    goto :goto_39

    :sswitch_7b
    const-string v5, "version"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d2

    goto :goto_38

    :cond_d2
    move/from16 v20, v17

    goto :goto_39

    :sswitch_7c
    const-string v5, "profiler_id"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d3

    goto :goto_38

    :cond_d3
    const/16 v20, 0x5

    goto :goto_39

    :sswitch_7d
    invoke-virtual {v4, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d4

    goto :goto_38

    :cond_d4
    move/from16 v20, v11

    goto :goto_39

    :sswitch_7e
    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d5

    goto :goto_38

    :cond_d5
    move/from16 v20, v10

    goto :goto_39

    :sswitch_7f
    const-string v5, "profile"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d6

    goto/16 :goto_38

    :cond_d6
    const/16 v20, 0x2

    goto :goto_39

    :sswitch_80
    const-string v5, "measurements"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d7

    goto/16 :goto_38

    :cond_d7
    move/from16 v20, v7

    goto :goto_39

    :sswitch_81
    const-string v5, "debug_meta"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d8

    goto/16 :goto_38

    :cond_d8
    const/16 v20, 0x0

    :goto_39
    packed-switch v20, :pswitch_data_f

    if-nez v14, :cond_d9

    new-instance v14, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v14}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_d9
    invoke-interface {v0, v2, v14, v4}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    :cond_da
    :goto_3a
    const/4 v5, 0x5

    :cond_db
    :goto_3b
    const/16 v6, 0x8

    const/4 v15, 0x2

    goto/16 :goto_3c

    :pswitch_8e
    new-instance v4, Lio/sentry/clientreport/a;

    const/16 v5, 0x17

    invoke-direct {v4, v5}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v4}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/protocol/w;

    if-eqz v4, :cond_da

    iput-object v4, v3, Lio/sentry/u1;->c:Lio/sentry/protocol/w;

    goto :goto_3a

    :pswitch_8f
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_da

    iput-object v4, v3, Lio/sentry/u1;->m:Ljava/lang/String;

    goto :goto_3a

    :pswitch_90
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_da

    iput-object v4, v3, Lio/sentry/u1;->f:Ljava/lang/String;

    goto :goto_3a

    :pswitch_91
    new-instance v4, Lio/sentry/clientreport/a;

    const/16 v5, 0x15

    invoke-direct {v4, v5}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v4}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/protocol/u;

    if-eqz v4, :cond_da

    iput-object v4, v3, Lio/sentry/u1;->d:Lio/sentry/protocol/u;

    goto :goto_3a

    :pswitch_92
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_da

    iput-object v4, v3, Lio/sentry/u1;->g:Ljava/lang/String;

    goto :goto_3a

    :pswitch_93
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_da

    iput-object v4, v3, Lio/sentry/u1;->k:Ljava/lang/String;

    goto :goto_3a

    :pswitch_94
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_da

    iput-object v4, v3, Lio/sentry/u1;->i:Ljava/lang/String;

    goto :goto_3a

    :pswitch_95
    new-instance v4, Lio/sentry/clientreport/a;

    const/16 v5, 0x17

    invoke-direct {v4, v5}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v4}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/protocol/w;

    if-eqz v4, :cond_da

    iput-object v4, v3, Lio/sentry/u1;->b:Lio/sentry/protocol/w;

    goto :goto_3a

    :pswitch_96
    const/16 v5, 0x17

    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_da

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    iput-wide v5, v3, Lio/sentry/u1;->j:D

    goto :goto_3a

    :pswitch_97
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_da

    iput-object v4, v3, Lio/sentry/u1;->h:Ljava/lang/String;

    goto/16 :goto_3a

    :pswitch_98
    new-instance v4, Lio/sentry/protocol/D;

    const/4 v5, 0x5

    invoke-direct {v4, v5}, Lio/sentry/protocol/D;-><init>(I)V

    invoke-interface {v0, v2, v4}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/protocol/profiling/a;

    if-eqz v4, :cond_db

    iput-object v4, v3, Lio/sentry/u1;->n:Lio/sentry/protocol/profiling/a;

    goto/16 :goto_3b

    :pswitch_99
    const/4 v5, 0x5

    new-instance v4, Lio/sentry/clientreport/a;

    const/4 v15, 0x2

    invoke-direct {v4, v15}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v4}, Lio/sentry/o1;->P(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/HashMap;

    move-result-object v4

    if-eqz v4, :cond_dc

    iget-object v6, v3, Lio/sentry/u1;->e:Ljava/util/Map;

    invoke-interface {v6, v4}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    :cond_dc
    const/16 v6, 0x8

    goto :goto_3c

    :pswitch_9a
    const/4 v5, 0x5

    const/4 v15, 0x2

    new-instance v4, Lio/sentry/clientreport/a;

    const/16 v6, 0x8

    invoke-direct {v4, v6}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v4}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/protocol/f;

    if-eqz v4, :cond_dd

    iput-object v4, v3, Lio/sentry/u1;->a:Lio/sentry/protocol/f;

    :cond_dd
    :goto_3c
    const/16 v6, 0xb

    goto/16 :goto_37

    :cond_de
    iput-object v14, v3, Lio/sentry/u1;->o:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v3

    :pswitch_9b
    invoke-static/range {p1 .. p2}, Lio/sentry/f;->b(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/g;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9b
        :pswitch_8d
        :pswitch_8c
        :pswitch_71
        :pswitch_69
        :pswitch_65
        :pswitch_64
        :pswitch_5f
        :pswitch_56
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_44
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_30
        :pswitch_2f
        :pswitch_24
        :pswitch_23
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_4
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        -0x23e8220c -> :sswitch_3
        0x337a8b -> :sswitch_2
        0x5c24b9c -> :sswitch_1
        0x1093c0e0 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x1b1b338d -> :sswitch_d
        -0x8c511f1 -> :sswitch_c
        -0x51ecded -> :sswitch_b
        0x921899a -> :sswitch_a
        0x9218a55 -> :sswitch_9
        0x41012807 -> :sswitch_8
        0x4bb73e55 -> :sswitch_7
        0x6f273ffa -> :sswitch_6
        0x71892389 -> :sswitch_5
        0x7fa0d2de -> :sswitch_4
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        -0x76bbb26c -> :sswitch_19
        -0x7114bf7f -> :sswitch_18
        -0x4d2a9095 -> :sswitch_17
        -0x3532300e -> :sswitch_16
        0x1847f -> :sswitch_15
        0x1bc5f -> :sswitch_14
        0x1bcce -> :sswitch_13
        0x316510 -> :sswitch_12
        0x3492916 -> :sswitch_11
        0x58d64a2 -> :sswitch_10
        0xcbd1022 -> :sswitch_f
        0x642c6379 -> :sswitch_e
    .end sparse-switch

    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_15
        :pswitch_14
        :pswitch_13
    .end packed-switch

    :sswitch_data_3
    .sparse-switch
        -0x51ecded -> :sswitch_1d
        0x41012807 -> :sswitch_1c
        0x583738dc -> :sswitch_1b
        0x724f4d91 -> :sswitch_1a
    .end sparse-switch

    :pswitch_data_4
    .packed-switch 0x0
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
    .end packed-switch

    :sswitch_data_4
    .sparse-switch
        -0x245898c4 -> :sswitch_27
        -0x1b1b338d -> :sswitch_26
        -0xfbcbadf -> :sswitch_25
        0x368f3a -> :sswitch_24
        0x36e8e4 -> :sswitch_23
        0x3492916 -> :sswitch_22
        0x13a95401 -> :sswitch_21
        0x2b308cbe -> :sswitch_20
        0x3ee8d892 -> :sswitch_1f
        0x403ba1a7 -> :sswitch_1e
    .end sparse-switch

    :pswitch_data_5
    .packed-switch 0x0
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
    .end packed-switch

    :sswitch_data_5
    .sparse-switch
        -0x77ea41d0 -> :sswitch_2f
        0x337a8b -> :sswitch_2e
        0x368f3a -> :sswitch_2d
        0x36d984 -> :sswitch_2c
        0x3492916 -> :sswitch_2b
        0x6ac9171 -> :sswitch_2a
        0x182da957 -> :sswitch_29
        0x4bb73e55 -> :sswitch_28
    .end sparse-switch

    :pswitch_data_6
    .packed-switch 0x0
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
    .end packed-switch

    :sswitch_data_6
    .sparse-switch
        -0x77ea41d0 -> :sswitch_36
        -0x60432135 -> :sswitch_35
        0x2e39a2 -> :sswitch_34
        0x3492916 -> :sswitch_33
        0x6219b84 -> :sswitch_32
        0x182da957 -> :sswitch_31
        0x4bb73e55 -> :sswitch_30
    .end sparse-switch

    :pswitch_data_7
    .packed-switch 0x0
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
    .end packed-switch

    :sswitch_data_7
    .sparse-switch
        -0x6fe3451c -> :sswitch_3b
        -0x5d1dd090 -> :sswitch_3a
        -0x4468640c -> :sswitch_39
        -0x11504b0e -> :sswitch_38
        0x368f3a -> :sswitch_37
    .end sparse-switch

    :pswitch_data_8
    .packed-switch 0x0
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
    .end packed-switch

    :sswitch_data_8
    .sparse-switch
        -0x5203171c -> :sswitch_44
        -0x4fbf4c57 -> :sswitch_43
        -0x41680a70 -> :sswitch_42
        0x3492916 -> :sswitch_41
        0x6219b84 -> :sswitch_40
        0x38eb0007 -> :sswitch_3f
        0x49292787 -> :sswitch_3e
        0x584fd04f -> :sswitch_3d
        0x7fa0d2de -> :sswitch_3c
    .end sparse-switch

    :pswitch_data_9
    .packed-switch 0x0
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
    .end packed-switch

    :sswitch_data_9
    .sparse-switch
        -0x753cab1d -> :sswitch_4c
        -0x4ed3bda0 -> :sswitch_4b
        -0x41f1c51a -> :sswitch_4a
        -0x2bcbadf9 -> :sswitch_49
        -0x281cd32a -> :sswitch_48
        0x368f3a -> :sswitch_47
        0x3194f740 -> :sswitch_46
        0x6fbd6873 -> :sswitch_45
    .end sparse-switch

    :pswitch_data_a
    .packed-switch 0x0
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
    .end packed-switch

    :sswitch_data_a
    .sparse-switch
        0x1bc3a -> :sswitch_50
        0x697f145 -> :sswitch_4f
        0x1093c0e0 -> :sswitch_4e
        0x760a5a3a -> :sswitch_4d
    .end sparse-switch

    :pswitch_data_b
    .packed-switch 0x0
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_60
    .end packed-switch

    :sswitch_data_b
    .sparse-switch
        -0xd791c66 -> :sswitch_53
        0x6b0147b -> :sswitch_52
        0x41f73003 -> :sswitch_51
    .end sparse-switch

    :pswitch_data_c
    .packed-switch 0x0
        :pswitch_68
        :pswitch_67
        :pswitch_66
    .end packed-switch

    :sswitch_data_c
    .sparse-switch
        -0x6b2a92b -> :sswitch_5a
        -0x50b0384 -> :sswitch_59
        0xd1b -> :sswitch_58
        0x337a8b -> :sswitch_57
        0x4bb73e55 -> :sswitch_56
        0x5d612954 -> :sswitch_55
        0x716221ed -> :sswitch_54
    .end sparse-switch

    :pswitch_data_d
    .packed-switch 0x0
        :pswitch_70
        :pswitch_6f
        :pswitch_6e
        :pswitch_6d
        :pswitch_6c
        :pswitch_6b
        :pswitch_6a
    .end packed-switch

    :sswitch_data_d
    .sparse-switch
        -0x7f2b14e6 -> :sswitch_74
        -0x761ad0b1 -> :sswitch_73
        -0x55461374 -> :sswitch_72
        -0x45ddbf9d -> :sswitch_71
        -0x41b8e48f -> :sswitch_70
        -0x2ab74f34 -> :sswitch_6f
        -0x233b1c00 -> :sswitch_6e
        -0x1e8c4ddf -> :sswitch_6d
        -0x1c7eb3b0 -> :sswitch_6c
        -0x159763c9 -> :sswitch_6b
        -0x13d06b14 -> :sswitch_6a
        -0xca6e506 -> :sswitch_69
        -0x6236f0c -> :sswitch_68
        -0x61ea26e -> :sswitch_67
        -0x51ecded -> :sswitch_66
        0x3492916 -> :sswitch_65
        0x1e547b4c -> :sswitch_64
        0x2f79431d -> :sswitch_63
        0x320c6953 -> :sswitch_62
        0x3c3c4a1c -> :sswitch_61
        0x3ebcb306 -> :sswitch_60
        0x4560227a -> :sswitch_5f
        0x4bb73e55 -> :sswitch_5e
        0x6fbd6873 -> :sswitch_5d
        0x746ad664 -> :sswitch_5c
        0x74798955 -> :sswitch_5b
    .end sparse-switch

    :pswitch_data_e
    .packed-switch 0x0
        :pswitch_8b
        :pswitch_8a
        :pswitch_89
        :pswitch_88
        :pswitch_87
        :pswitch_86
        :pswitch_85
        :pswitch_84
        :pswitch_83
        :pswitch_82
        :pswitch_81
        :pswitch_80
        :pswitch_7f
        :pswitch_7e
        :pswitch_7d
        :pswitch_7c
        :pswitch_7b
        :pswitch_7a
        :pswitch_79
        :pswitch_78
        :pswitch_77
        :pswitch_76
        :pswitch_75
        :pswitch_74
        :pswitch_73
        :pswitch_72
    .end packed-switch

    :sswitch_data_e
    .sparse-switch
        -0x6db2cb8f -> :sswitch_81
        -0x159763c9 -> :sswitch_80
        -0x12717657 -> :sswitch_7f
        -0x51ecded -> :sswitch_7e
        0x3492916 -> :sswitch_7d
        0xaa4d131 -> :sswitch_7c
        0x14f51cd8 -> :sswitch_7b
        0x3194f740 -> :sswitch_7a
        0x41012807 -> :sswitch_79
        0x41bb01c6 -> :sswitch_78
        0x6fbd6873 -> :sswitch_77
        0x746ad664 -> :sswitch_76
        0x77839c2d -> :sswitch_75
    .end sparse-switch

    :pswitch_data_f
    .packed-switch 0x0
        :pswitch_9a
        :pswitch_99
        :pswitch_98
        :pswitch_97
        :pswitch_96
        :pswitch_95
        :pswitch_94
        :pswitch_93
        :pswitch_92
        :pswitch_91
        :pswitch_90
        :pswitch_8f
        :pswitch_8e
    .end packed-switch
.end method
