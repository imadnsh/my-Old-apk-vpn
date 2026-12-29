.class public final Lio/sentry/clientreport/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/z0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lio/sentry/clientreport/a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/a;
    .locals 5

    invoke-interface {p0}, Lio/sentry/o1;->beginObject()V

    new-instance v0, Lio/sentry/protocol/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    :cond_0
    :goto_0
    invoke-interface {p0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v2

    sget-object v3, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v2, v3, :cond_f

    invoke-interface {p0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    const/4 v4, -0x1

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v3, "is_split_apks"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    goto/16 :goto_1

    :cond_1
    const/16 v4, 0xc

    goto/16 :goto_1

    :sswitch_1
    const-string v3, "app_build"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    goto/16 :goto_1

    :cond_2
    const/16 v4, 0xb

    goto/16 :goto_1

    :sswitch_2
    const-string v3, "app_name"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    goto/16 :goto_1

    :cond_3
    const/16 v4, 0xa

    goto/16 :goto_1

    :sswitch_3
    const-string v3, "permissions"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    goto/16 :goto_1

    :cond_4
    const/16 v4, 0x9

    goto/16 :goto_1

    :sswitch_4
    const-string v3, "app_start_time"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    goto/16 :goto_1

    :cond_5
    const/16 v4, 0x8

    goto/16 :goto_1

    :sswitch_5
    const-string v3, "app_identifier"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    goto :goto_1

    :cond_6
    const/4 v4, 0x7

    goto :goto_1

    :sswitch_6
    const-string v3, "build_type"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    goto :goto_1

    :cond_7
    const/4 v4, 0x6

    goto :goto_1

    :sswitch_7
    const-string v3, "in_foreground"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    goto :goto_1

    :cond_8
    const/4 v4, 0x5

    goto :goto_1

    :sswitch_8
    const-string v3, "app_version"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    goto :goto_1

    :cond_9
    const/4 v4, 0x4

    goto :goto_1

    :sswitch_9
    const-string v3, "view_names"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    goto :goto_1

    :cond_a
    const/4 v4, 0x3

    goto :goto_1

    :sswitch_a
    const-string v3, "start_type"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_b

    goto :goto_1

    :cond_b
    const/4 v4, 0x2

    goto :goto_1

    :sswitch_b
    const-string v3, "device_app_hash"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    goto :goto_1

    :cond_c
    const/4 v4, 0x1

    goto :goto_1

    :sswitch_c
    const-string v3, "split_names"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_d

    goto :goto_1

    :cond_d
    const/4 v4, 0x0

    :goto_1
    packed-switch v4, :pswitch_data_0

    if-nez v1, :cond_e

    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_e
    invoke-interface {p0, p1, v1, v2}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_0
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->l:Ljava/lang/Boolean;

    goto/16 :goto_0

    :pswitch_1
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->g:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_2
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->e:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_3
    invoke-interface {p0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map;

    invoke-static {v2}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->h:Ljava/util/AbstractMap;

    goto/16 :goto_0

    :pswitch_4
    invoke-interface {p0, p1}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->b:Ljava/util/Date;

    goto/16 :goto_0

    :pswitch_5
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->a:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_6
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->d:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_7
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->k:Ljava/lang/Boolean;

    goto/16 :goto_0

    :pswitch_8
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->f:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_9
    invoke-interface {p0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_0

    iput-object v2, v0, Lio/sentry/protocol/a;->i:Ljava/util/List;

    goto/16 :goto_0

    :pswitch_a
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->j:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_b
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/a;->c:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_c
    invoke-interface {p0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_0

    iput-object v2, v0, Lio/sentry/protocol/a;->m:Ljava/util/List;

    goto/16 :goto_0

    :cond_f
    iput-object v1, v0, Lio/sentry/protocol/a;->n:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {p0}, Lio/sentry/o1;->endObject()V

    return-object v0

    :sswitch_data_0
    .sparse-switch
        -0x743ce61d -> :sswitch_c
        -0x7121ffcb -> :sswitch_b
        -0x5dc40f09 -> :sswitch_a
        -0x5adfdad2 -> :sswitch_9
        -0x35c17346 -> :sswitch_8
        -0x26c68763 -> :sswitch_7
        -0x1c09a995 -> :sswitch_6
        0x2c7b9987 -> :sswitch_5
        0x2f2ea168 -> :sswitch_4
        0x4392f484 -> :sswitch_3
        0x4598e5e9 -> :sswitch_2
        0x6ce3c6d0 -> :sswitch_1
        0x751f9211 -> :sswitch_0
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

.method public static c(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/e;
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    new-instance v2, Lio/sentry/protocol/e;

    invoke-direct {v2}, Lio/sentry/protocol/e;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    :cond_0
    :goto_0
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v3

    sget-object v4, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v3, v4, :cond_38

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v4

    const/16 v5, 0xb

    const/16 v8, 0x8

    const/4 v9, 0x7

    const-string v10, "art"

    const/4 v11, 0x6

    const/4 v12, 0x5

    const-string v13, "feedback"

    const-string v14, "profile"

    const/4 v15, 0x4

    const/16 v16, 0x3

    const/16 v17, 0x2

    const/16 v18, 0x1

    const/16 v19, 0x0

    const/16 v20, -0x1

    sparse-switch v4, :sswitch_data_0

    :goto_1
    move/from16 v4, v20

    goto/16 :goto_2

    :sswitch_0
    const-string v4, "runtime"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    goto :goto_1

    :cond_1
    const/16 v4, 0xc

    goto/16 :goto_2

    :sswitch_1
    const-string v4, "browser"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_1

    :cond_2
    move v4, v5

    goto/16 :goto_2

    :sswitch_2
    const-string v4, "trace"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    goto :goto_1

    :cond_3
    const/16 v4, 0xa

    goto/16 :goto_2

    :sswitch_3
    const-string v4, "flags"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    goto :goto_1

    :cond_4
    const/16 v4, 0x9

    goto/16 :goto_2

    :sswitch_4
    const-string v4, "gpu"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    goto :goto_1

    :cond_5
    move v4, v8

    goto/16 :goto_2

    :sswitch_5
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_1

    :cond_6
    move v4, v9

    goto :goto_2

    :sswitch_6
    const-string v4, "app"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7

    goto :goto_1

    :cond_7
    move v4, v11

    goto :goto_2

    :sswitch_7
    const-string v4, "os"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_8

    goto :goto_1

    :cond_8
    move v4, v12

    goto :goto_2

    :sswitch_8
    invoke-virtual {v3, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_9

    goto :goto_1

    :cond_9
    move v4, v15

    goto :goto_2

    :sswitch_9
    invoke-virtual {v3, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a

    goto :goto_1

    :cond_a
    move/from16 v4, v16

    goto :goto_2

    :sswitch_a
    const-string v4, "response"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_b

    goto :goto_1

    :cond_b
    move/from16 v4, v17

    goto :goto_2

    :sswitch_b
    const-string v4, "spring"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_c

    goto/16 :goto_1

    :cond_c
    move/from16 v4, v18

    goto :goto_2

    :sswitch_c
    const-string v4, "device"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_d

    goto/16 :goto_1

    :cond_d
    move/from16 v4, v19

    :goto_2
    const-string v6, "version"

    const-string v7, "name"

    const/16 v21, 0x0

    packed-switch v4, :pswitch_data_0

    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v2, v4, v3}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto/16 :goto_0

    :pswitch_0
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/protocol/y;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    move-object/from16 v4, v21

    :goto_3
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v8, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v8, :cond_12

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v8

    sparse-switch v8, :sswitch_data_1

    :goto_4
    move/from16 v8, v20

    goto :goto_5

    :sswitch_d
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_e

    goto :goto_4

    :cond_e
    move/from16 v8, v17

    goto :goto_5

    :sswitch_e
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_f

    goto :goto_4

    :cond_f
    move/from16 v8, v18

    goto :goto_5

    :sswitch_f
    const-string v8, "raw_description"

    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_10

    goto :goto_4

    :cond_10
    move/from16 v8, v19

    :goto_5
    packed-switch v8, :pswitch_data_1

    if-nez v4, :cond_11

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_11
    invoke-interface {v0, v1, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_3

    :pswitch_1
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/y;->b:Ljava/lang/String;

    goto :goto_3

    :pswitch_2
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/y;->a:Ljava/lang/String;

    goto :goto_3

    :pswitch_3
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/y;->c:Ljava/lang/String;

    goto :goto_3

    :cond_12
    iput-object v4, v3, Lio/sentry/protocol/y;->d:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    invoke-virtual {v2, v3}, Lio/sentry/protocol/e;->v(Lio/sentry/protocol/y;)V

    goto/16 :goto_0

    :pswitch_4
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/protocol/d;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    move-object/from16 v4, v21

    :goto_6
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v8, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v8, :cond_16

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_15

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_14

    if-nez v4, :cond_13

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_13
    invoke-interface {v0, v1, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_6

    :cond_14
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/d;->b:Ljava/lang/String;

    goto :goto_6

    :cond_15
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/d;->a:Ljava/lang/String;

    goto :goto_6

    :cond_16
    iput-object v4, v3, Lio/sentry/protocol/d;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    invoke-virtual {v2, v3}, Lio/sentry/protocol/e;->p(Lio/sentry/protocol/d;)V

    goto/16 :goto_0

    :pswitch_5
    invoke-static/range {p0 .. p1}, Lio/sentry/f;->d(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/h3;

    move-result-object v3

    invoke-virtual {v2, v3}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    goto/16 :goto_0

    :pswitch_6
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v3, v21

    :goto_7
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v4

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v4, v6, :cond_19

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "values"

    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_18

    if-nez v3, :cond_17

    new-instance v3, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_17
    invoke-interface {v0, v1, v3, v4}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_7

    :cond_18
    new-instance v4, Lio/sentry/clientreport/a;

    invoke-direct {v4, v5}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v1, v4}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object v4

    move-object/from16 v21, v4

    goto :goto_7

    :cond_19
    if-nez v21, :cond_1a

    new-instance v21, Ljava/util/ArrayList;

    invoke-direct/range {v21 .. v21}, Ljava/util/ArrayList;-><init>()V

    :cond_1a
    move-object/from16 v4, v21

    new-instance v5, Lio/sentry/protocol/j;

    invoke-direct {v5, v4}, Lio/sentry/protocol/j;-><init>(Ljava/util/List;)V

    iput-object v3, v5, Lio/sentry/protocol/j;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    invoke-virtual {v2, v5}, Lio/sentry/protocol/e;->r(Lio/sentry/protocol/j;)V

    goto/16 :goto_0

    :pswitch_7
    invoke-static/range {p0 .. p1}, Lio/sentry/clientreport/a;->f(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/m;

    move-result-object v3

    invoke-virtual {v2, v3}, Lio/sentry/protocol/e;->s(Lio/sentry/protocol/m;)V

    goto/16 :goto_0

    :pswitch_8
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/protocol/c;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    move-object/from16 v4, v21

    :goto_8
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_27

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_2

    :goto_9
    move/from16 v6, v20

    goto/16 :goto_a

    :sswitch_10
    const-string v6, "memory.max"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1b

    goto :goto_9

    :cond_1b
    const/16 v6, 0xa

    goto/16 :goto_a

    :sswitch_11
    const-string v6, "gc.total_count"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1c

    goto :goto_9

    :cond_1c
    const/16 v6, 0x9

    goto/16 :goto_a

    :sswitch_12
    const-string v6, "gc.blocking_count"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1d

    goto :goto_9

    :cond_1d
    move v6, v8

    goto/16 :goto_a

    :sswitch_13
    const-string v6, "memory.free"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1e

    goto :goto_9

    :cond_1e
    move v6, v9

    goto :goto_a

    :sswitch_14
    const-string v6, "gc.pre_oome_count"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1f

    goto :goto_9

    :cond_1f
    move v6, v11

    goto :goto_a

    :sswitch_15
    const-string v6, "memory.total"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_20

    goto :goto_9

    :cond_20
    move v6, v12

    goto :goto_a

    :sswitch_16
    const-string v6, "memory.free_until_oome"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_21

    goto :goto_9

    :cond_21
    move v6, v15

    goto :goto_a

    :sswitch_17
    const-string v6, "gc.waiting_time"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_22

    goto :goto_9

    :cond_22
    move/from16 v6, v16

    goto :goto_a

    :sswitch_18
    const-string v6, "gc.blocking_time"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_23

    goto :goto_9

    :cond_23
    move/from16 v6, v17

    goto :goto_a

    :sswitch_19
    const-string v6, "memory.free_until_gc"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_24

    goto :goto_9

    :cond_24
    move/from16 v6, v18

    goto :goto_a

    :sswitch_1a
    const-string v6, "gc.total_time"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_25

    goto/16 :goto_9

    :cond_25
    move/from16 v6, v19

    :goto_a
    packed-switch v6, :pswitch_data_2

    if-nez v4, :cond_26

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_26
    invoke-interface {v0, v1, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_8

    :pswitch_9
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/c;->k:Ljava/lang/Long;

    goto/16 :goto_8

    :pswitch_a
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/c;->a:Ljava/lang/Long;

    goto/16 :goto_8

    :pswitch_b
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/c;->c:Ljava/lang/Long;

    goto/16 :goto_8

    :pswitch_c
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/c;->g:Ljava/lang/Long;

    goto/16 :goto_8

    :pswitch_d
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/c;->e:Ljava/lang/Long;

    goto/16 :goto_8

    :pswitch_e
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/c;->j:Ljava/lang/Long;

    goto/16 :goto_8

    :pswitch_f
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/c;->i:Ljava/lang/Long;

    goto/16 :goto_8

    :pswitch_10
    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/c;->f:Ljava/lang/Double;

    goto/16 :goto_8

    :pswitch_11
    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/c;->d:Ljava/lang/Double;

    goto/16 :goto_8

    :pswitch_12
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/c;->h:Ljava/lang/Long;

    goto/16 :goto_8

    :pswitch_13
    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/c;->b:Ljava/lang/Double;

    goto/16 :goto_8

    :cond_27
    iput-object v4, v3, Lio/sentry/protocol/c;->l:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    invoke-virtual {v2, v3, v10}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto/16 :goto_0

    :pswitch_14
    invoke-static/range {p0 .. p1}, Lio/sentry/clientreport/a;->b(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/a;

    move-result-object v3

    invoke-virtual {v2, v3}, Lio/sentry/protocol/e;->o(Lio/sentry/protocol/a;)V

    goto/16 :goto_0

    :pswitch_15
    invoke-static/range {p0 .. p1}, Lio/sentry/clientreport/a;->g(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/q;

    move-result-object v3

    invoke-virtual {v2, v3}, Lio/sentry/protocol/e;->t(Lio/sentry/protocol/q;)V

    goto/16 :goto_0

    :pswitch_16
    invoke-static/range {p0 .. p1}, Lio/sentry/clientreport/a;->e(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/k;

    move-result-object v3

    invoke-virtual {v2, v3, v13}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto/16 :goto_0

    :pswitch_17
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/v1;

    sget-object v4, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-direct {v3, v4}, Lio/sentry/v1;-><init>(Lio/sentry/protocol/w;)V

    move-object/from16 v4, v21

    :cond_28
    :goto_b
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_2b

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "profiler_id"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2a

    if-nez v4, :cond_29

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_29
    invoke-interface {v0, v1, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_b

    :cond_2a
    new-instance v5, Lio/sentry/clientreport/a;

    const/16 v6, 0x17

    invoke-direct {v5, v6}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v1, v5}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/protocol/w;

    if-eqz v5, :cond_28

    iput-object v5, v3, Lio/sentry/v1;->a:Lio/sentry/protocol/w;

    goto :goto_b

    :cond_2b
    iput-object v4, v3, Lio/sentry/v1;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    invoke-virtual {v2, v3, v14}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    goto/16 :goto_0

    :pswitch_18
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/protocol/s;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    move-object/from16 v4, v21

    :cond_2c
    :goto_c
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_33

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_3

    :goto_d
    move/from16 v6, v20

    goto :goto_e

    :sswitch_1b
    const-string v6, "body_size"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2d

    goto :goto_d

    :cond_2d
    move v6, v15

    goto :goto_e

    :sswitch_1c
    const-string v6, "cookies"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2e

    goto :goto_d

    :cond_2e
    move/from16 v6, v16

    goto :goto_e

    :sswitch_1d
    const-string v6, "headers"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2f

    goto :goto_d

    :cond_2f
    move/from16 v6, v17

    goto :goto_e

    :sswitch_1e
    const-string v6, "data"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_30

    goto :goto_d

    :cond_30
    move/from16 v6, v18

    goto :goto_e

    :sswitch_1f
    const-string v6, "status_code"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_31

    goto :goto_d

    :cond_31
    move/from16 v6, v19

    :goto_e
    packed-switch v6, :pswitch_data_3

    if-nez v4, :cond_32

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_32
    invoke-interface {v0, v1, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_c

    :pswitch_19
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/s;->d:Ljava/lang/Long;

    goto :goto_c

    :pswitch_1a
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/s;->a:Ljava/lang/String;

    goto :goto_c

    :pswitch_1b
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map;

    if-eqz v5, :cond_2c

    invoke-static {v5}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/s;->b:Ljava/util/concurrent/ConcurrentHashMap;

    goto :goto_c

    :pswitch_1c
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/s;->e:Ljava/lang/Object;

    goto/16 :goto_c

    :pswitch_1d
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/s;->c:Ljava/lang/Integer;

    goto/16 :goto_c

    :cond_33
    iput-object v4, v3, Lio/sentry/protocol/s;->f:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    invoke-virtual {v2, v3}, Lio/sentry/protocol/e;->u(Lio/sentry/protocol/s;)V

    goto/16 :goto_0

    :pswitch_1e
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/protocol/G;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    move-object/from16 v4, v21

    :cond_34
    :goto_f
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_37

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "active_profiles"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_36

    if-nez v4, :cond_35

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_35
    invoke-interface {v0, v1, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_f

    :cond_36
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    if-eqz v5, :cond_34

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    new-array v6, v6, [Ljava/lang/String;

    invoke-interface {v5, v6}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    iput-object v6, v3, Lio/sentry/protocol/G;->a:[Ljava/lang/String;

    goto :goto_f

    :cond_37
    iput-object v4, v3, Lio/sentry/protocol/G;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    invoke-virtual {v2, v3}, Lio/sentry/protocol/e;->w(Lio/sentry/protocol/G;)V

    goto/16 :goto_0

    :pswitch_1f
    invoke-static/range {p0 .. p1}, Lio/sentry/clientreport/a;->d(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/h;

    move-result-object v3

    invoke-virtual {v2, v3}, Lio/sentry/protocol/e;->q(Lio/sentry/protocol/h;)V

    goto/16 :goto_0

    :cond_38
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v2

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4f94e1aa -> :sswitch_c
        -0x3562fdf3 -> :sswitch_b
        -0x1448ebbf -> :sswitch_a
        -0x12717657 -> :sswitch_9
        -0xb6a147b -> :sswitch_8
        0xde4 -> :sswitch_7
        0x17a21 -> :sswitch_6
        0x17a63 -> :sswitch_5
        0x190ac -> :sswitch_4
        0x5cfee87 -> :sswitch_3
        0x697f145 -> :sswitch_2
        0x8ff2b28 -> :sswitch_1
        0x5c71cfd8 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1f
        :pswitch_1e
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x1437619b -> :sswitch_f
        0x337a8b -> :sswitch_e
        0x14f51cd8 -> :sswitch_d
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        -0x7888b4c6 -> :sswitch_1a
        -0x73e97c5d -> :sswitch_19
        -0x4fd970fb -> :sswitch_18
        -0x398dbeaf -> :sswitch_17
        -0x1f77fb81 -> :sswitch_16
        -0x1602ffe9 -> :sswitch_15
        0x1d8143f6 -> :sswitch_14
        0x51d88b39 -> :sswitch_13
        0x53be9bd7 -> :sswitch_12
        0x66856642 -> :sswitch_11
        0x7640e2f7 -> :sswitch_10
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
    .end packed-switch

    :sswitch_data_3
    .sparse-switch
        -0x352641e6 -> :sswitch_1f
        0x2eefaa -> :sswitch_1e
        0x2f676f86 -> :sswitch_1d
        0x38c1428f -> :sswitch_1c
        0x4aaf147e -> :sswitch_1b
    .end sparse-switch

    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
    .end packed-switch
.end method

.method public static d(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/h;
    .locals 6

    invoke-interface {p0}, Lio/sentry/o1;->beginObject()V

    new-instance v0, Lio/sentry/protocol/h;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    :cond_0
    :goto_0
    invoke-interface {p0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v2

    sget-object v3, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v2, v3, :cond_24

    invoke-interface {p0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    const/16 v4, 0xa

    const/4 v5, -0x1

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v3, "screen_height_pixels"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    goto/16 :goto_1

    :cond_1
    const/16 v5, 0x21

    goto/16 :goto_1

    :sswitch_1
    const-string v3, "free_storage"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    goto/16 :goto_1

    :cond_2
    const/16 v5, 0x20

    goto/16 :goto_1

    :sswitch_2
    const-string v3, "external_free_storage"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    goto/16 :goto_1

    :cond_3
    const/16 v5, 0x1f

    goto/16 :goto_1

    :sswitch_3
    const-string v3, "charging"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    goto/16 :goto_1

    :cond_4
    const/16 v5, 0x1e

    goto/16 :goto_1

    :sswitch_4
    const-string v3, "memory_size"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    goto/16 :goto_1

    :cond_5
    const/16 v5, 0x1d

    goto/16 :goto_1

    :sswitch_5
    const-string v3, "usable_memory"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    goto/16 :goto_1

    :cond_6
    const/16 v5, 0x1c

    goto/16 :goto_1

    :sswitch_6
    const-string v3, "storage_size"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    goto/16 :goto_1

    :cond_7
    const/16 v5, 0x1b

    goto/16 :goto_1

    :sswitch_7
    const-string v3, "external_storage_size"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    goto/16 :goto_1

    :cond_8
    const/16 v5, 0x1a

    goto/16 :goto_1

    :sswitch_8
    const-string v3, "screen_width_pixels"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    goto/16 :goto_1

    :cond_9
    const/16 v5, 0x19

    goto/16 :goto_1

    :sswitch_9
    const-string v3, "chipset"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    goto/16 :goto_1

    :cond_a
    const/16 v5, 0x18

    goto/16 :goto_1

    :sswitch_a
    const-string v3, "connection_type"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_b

    goto/16 :goto_1

    :cond_b
    const/16 v5, 0x17

    goto/16 :goto_1

    :sswitch_b
    const-string v3, "processor_frequency"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    goto/16 :goto_1

    :cond_c
    const/16 v5, 0x16

    goto/16 :goto_1

    :sswitch_c
    const-string v3, "cpu_description"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_d

    goto/16 :goto_1

    :cond_d
    const/16 v5, 0x15

    goto/16 :goto_1

    :sswitch_d
    const-string v3, "model"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_e

    goto/16 :goto_1

    :cond_e
    const/16 v5, 0x14

    goto/16 :goto_1

    :sswitch_e
    const-string v3, "brand"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_f

    goto/16 :goto_1

    :cond_f
    const/16 v5, 0x13

    goto/16 :goto_1

    :sswitch_f
    const-string v3, "archs"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_10

    goto/16 :goto_1

    :cond_10
    const/16 v5, 0x12

    goto/16 :goto_1

    :sswitch_10
    const-string v3, "low_memory"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_11

    goto/16 :goto_1

    :cond_11
    const/16 v5, 0x11

    goto/16 :goto_1

    :sswitch_11
    const-string v3, "name"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_12

    goto/16 :goto_1

    :cond_12
    const/16 v5, 0x10

    goto/16 :goto_1

    :sswitch_12
    const-string v3, "id"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_13

    goto/16 :goto_1

    :cond_13
    const/16 v5, 0xf

    goto/16 :goto_1

    :sswitch_13
    const-string v3, "free_memory"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_14

    goto/16 :goto_1

    :cond_14
    const/16 v5, 0xe

    goto/16 :goto_1

    :sswitch_14
    const-string v3, "screen_dpi"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_15

    goto/16 :goto_1

    :cond_15
    const/16 v5, 0xd

    goto/16 :goto_1

    :sswitch_15
    const-string v3, "screen_density"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_16

    goto/16 :goto_1

    :cond_16
    const/16 v5, 0xc

    goto/16 :goto_1

    :sswitch_16
    const-string v3, "model_id"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_17

    goto/16 :goto_1

    :cond_17
    const/16 v5, 0xb

    goto/16 :goto_1

    :sswitch_17
    const-string v3, "battery_level"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_18

    goto/16 :goto_1

    :cond_18
    move v5, v4

    goto/16 :goto_1

    :sswitch_18
    const-string v3, "online"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_19

    goto/16 :goto_1

    :cond_19
    const/16 v5, 0x9

    goto/16 :goto_1

    :sswitch_19
    const-string v3, "locale"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1a

    goto/16 :goto_1

    :cond_1a
    const/16 v5, 0x8

    goto/16 :goto_1

    :sswitch_1a
    const-string v3, "family"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1b

    goto :goto_1

    :cond_1b
    const/4 v5, 0x7

    goto :goto_1

    :sswitch_1b
    const-string v3, "battery_temperature"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1c

    goto :goto_1

    :cond_1c
    const/4 v5, 0x6

    goto :goto_1

    :sswitch_1c
    const-string v3, "orientation"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1d

    goto :goto_1

    :cond_1d
    const/4 v5, 0x5

    goto :goto_1

    :sswitch_1d
    const-string v3, "processor_count"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1e

    goto :goto_1

    :cond_1e
    const/4 v5, 0x4

    goto :goto_1

    :sswitch_1e
    const-string v3, "manufacturer"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1f

    goto :goto_1

    :cond_1f
    const/4 v5, 0x3

    goto :goto_1

    :sswitch_1f
    const-string v3, "simulator"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_20

    goto :goto_1

    :cond_20
    const/4 v5, 0x2

    goto :goto_1

    :sswitch_20
    const-string v3, "boot_time"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_21

    goto :goto_1

    :cond_21
    const/4 v5, 0x1

    goto :goto_1

    :sswitch_21
    const-string v3, "timezone"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_22

    goto :goto_1

    :cond_22
    const/4 v5, 0x0

    :goto_1
    packed-switch v5, :pswitch_data_0

    if-nez v1, :cond_23

    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_23
    invoke-interface {p0, p1, v1, v2}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_0
    invoke-interface {p0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->v:Ljava/lang/Integer;

    goto/16 :goto_0

    :pswitch_1
    invoke-interface {p0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->r:Ljava/lang/Long;

    goto/16 :goto_0

    :pswitch_2
    invoke-interface {p0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->t:Ljava/lang/Long;

    goto/16 :goto_0

    :pswitch_3
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->i:Ljava/lang/Boolean;

    goto/16 :goto_0

    :pswitch_4
    invoke-interface {p0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->m:Ljava/lang/Long;

    goto/16 :goto_0

    :pswitch_5
    invoke-interface {p0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->o:Ljava/lang/Long;

    goto/16 :goto_0

    :pswitch_6
    invoke-interface {p0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->q:Ljava/lang/Long;

    goto/16 :goto_0

    :pswitch_7
    invoke-interface {p0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->s:Ljava/lang/Long;

    goto/16 :goto_0

    :pswitch_8
    invoke-interface {p0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->u:Ljava/lang/Integer;

    goto/16 :goto_0

    :pswitch_9
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->H:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_a
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->C:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_b
    invoke-interface {p0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->F:Ljava/lang/Double;

    goto/16 :goto_0

    :pswitch_c
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->G:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_d
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->e:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_e
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->c:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_f
    invoke-interface {p0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_0

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    new-array v3, v3, [Ljava/lang/String;

    invoke-interface {v2, v3}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    iput-object v3, v0, Lio/sentry/protocol/h;->g:[Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_10
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->p:Ljava/lang/Boolean;

    goto/16 :goto_0

    :pswitch_11
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->a:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_12
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->A:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_13
    invoke-interface {p0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->n:Ljava/lang/Long;

    goto/16 :goto_0

    :pswitch_14
    invoke-interface {p0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->x:Ljava/lang/Integer;

    goto/16 :goto_0

    :pswitch_15
    invoke-interface {p0}, Lio/sentry/o1;->Z()Ljava/lang/Float;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->w:Ljava/lang/Float;

    goto/16 :goto_0

    :pswitch_16
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->f:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_17
    invoke-interface {p0}, Lio/sentry/o1;->Z()Ljava/lang/Float;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->h:Ljava/lang/Float;

    goto/16 :goto_0

    :pswitch_18
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->j:Ljava/lang/Boolean;

    goto/16 :goto_0

    :pswitch_19
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->B:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_1a
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->d:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_1b
    invoke-interface {p0}, Lio/sentry/o1;->Z()Ljava/lang/Float;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->D:Ljava/lang/Float;

    goto/16 :goto_0

    :pswitch_1c
    new-instance v2, Lio/sentry/clientreport/a;

    invoke-direct {v2, v4}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {p0, p1, v2}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/protocol/g;

    iput-object v2, v0, Lio/sentry/protocol/h;->k:Lio/sentry/protocol/g;

    goto/16 :goto_0

    :pswitch_1d
    invoke-interface {p0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->E:Ljava/lang/Integer;

    goto/16 :goto_0

    :pswitch_1e
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->b:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_1f
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->l:Ljava/lang/Boolean;

    goto/16 :goto_0

    :pswitch_20
    invoke-interface {p0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v2

    sget-object v3, Lio/sentry/vendor/gson/stream/b;->STRING:Lio/sentry/vendor/gson/stream/b;

    if-ne v2, v3, :cond_0

    invoke-interface {p0, p1}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->y:Ljava/util/Date;

    goto/16 :goto_0

    :pswitch_21
    invoke-interface {p0, p1}, Lio/sentry/o1;->r(Lio/sentry/ILogger;)Ljava/util/TimeZone;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/h;->z:Ljava/util/TimeZone;

    goto/16 :goto_0

    :cond_24
    iput-object v1, v0, Lio/sentry/protocol/h;->I:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {p0}, Lio/sentry/o1;->endObject()V

    return-object v0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7bc0b807 -> :sswitch_21
        -0x77f42806 -> :sswitch_20
        -0x7618bbfc -> :sswitch_1f
        -0x7561dc2f -> :sswitch_1e
        -0x5fd834de -> :sswitch_1d
        -0x55cd0a30 -> :sswitch_1c
        -0x5412d9be -> :sswitch_1b
        -0x4c67a49c -> :sswitch_1a
        -0x4169f1a6 -> :sswitch_19
        -0x3c5549ad -> :sswitch_18
        -0x3449d12e -> :sswitch_17
        -0x24e5c60f -> :sswitch_16
        -0x21df2feb -> :sswitch_15
        -0x18dba0f6 -> :sswitch_14
        -0x8232dcc -> :sswitch_13
        0xd1b -> :sswitch_12
        0x337a8b -> :sswitch_11
        0x386704c -> :sswitch_10
        0x58c3add -> :sswitch_f
        0x59a4b87 -> :sswitch_e
        0x633fb29 -> :sswitch_d
        0x6e627e5 -> :sswitch_c
        0xe92bdef -> :sswitch_b
        0x2b9f63fb -> :sswitch_a
        0x2c7d3496 -> :sswitch_9
        0x30bf1c39 -> :sswitch_8
        0x311b7339 -> :sswitch_7
        0x357dab45 -> :sswitch_6
        0x4f5c8e28 -> :sswitch_5
        0x5490d47f -> :sswitch_4
        0x55996271 -> :sswitch_3
        0x56769b9c -> :sswitch_2
        0x5ad8d3a8 -> :sswitch_1
        0x5cc30632 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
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
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static e(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/k;
    .locals 10

    invoke-interface {p0}, Lio/sentry/o1;->beginObject()V

    const/4 v0, 0x0

    move-object v1, v0

    move-object v2, v1

    move-object v3, v2

    move-object v4, v3

    move-object v5, v4

    move-object v6, v5

    :goto_0
    invoke-interface {p0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v7

    sget-object v8, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v7, v8, :cond_7

    invoke-interface {p0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v8

    const/4 v9, -0x1

    sparse-switch v8, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v8, "message"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_0

    goto :goto_1

    :cond_0
    const/4 v9, 0x5

    goto :goto_1

    :sswitch_1
    const-string v8, "contact_email"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1

    goto :goto_1

    :cond_1
    const/4 v9, 0x4

    goto :goto_1

    :sswitch_2
    const-string v8, "name"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_2

    goto :goto_1

    :cond_2
    const/4 v9, 0x3

    goto :goto_1

    :sswitch_3
    const-string v8, "url"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_3

    goto :goto_1

    :cond_3
    const/4 v9, 0x2

    goto :goto_1

    :sswitch_4
    const-string v8, "replay_id"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_4

    goto :goto_1

    :cond_4
    const/4 v9, 0x1

    goto :goto_1

    :sswitch_5
    const-string v8, "associated_event_id"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_5

    goto :goto_1

    :cond_5
    const/4 v9, 0x0

    :goto_1
    packed-switch v9, :pswitch_data_0

    if-nez v6, :cond_6

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    :cond_6
    invoke-interface {p0, p1, v6, v7}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_0

    :pswitch_0
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :pswitch_1
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :pswitch_2
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :pswitch_3
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    goto :goto_0

    :pswitch_4
    new-instance v4, Lio/sentry/protocol/w;

    invoke-interface {p0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v4, v7}, Lio/sentry/protocol/w;-><init>(Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_5
    new-instance v3, Lio/sentry/protocol/w;

    invoke-interface {p0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v3, v7}, Lio/sentry/protocol/w;-><init>(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_7
    invoke-interface {p0}, Lio/sentry/o1;->endObject()V

    if-eqz v0, :cond_8

    new-instance p0, Lio/sentry/protocol/k;

    invoke-direct {p0, v0}, Lio/sentry/protocol/k;-><init>(Ljava/lang/String;)V

    iput-object v1, p0, Lio/sentry/protocol/k;->b:Ljava/lang/String;

    iput-object v2, p0, Lio/sentry/protocol/k;->c:Ljava/lang/String;

    iput-object v3, p0, Lio/sentry/protocol/k;->d:Lio/sentry/protocol/w;

    iput-object v4, p0, Lio/sentry/protocol/k;->e:Lio/sentry/protocol/w;

    iput-object v5, p0, Lio/sentry/protocol/k;->f:Ljava/lang/String;

    iput-object v6, p0, Lio/sentry/protocol/k;->g:Ljava/util/AbstractMap;

    return-object p0

    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Missing required field \"message\""

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {p1, v1, v0, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x39809c07 -> :sswitch_5
        -0x1b1b338d -> :sswitch_4
        0x1c56f -> :sswitch_3
        0x337a8b -> :sswitch_2
        0x38723abd -> :sswitch_1
        0x38eb0007 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static f(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/m;
    .locals 5

    invoke-interface {p0}, Lio/sentry/o1;->beginObject()V

    new-instance v0, Lio/sentry/protocol/m;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    :goto_0
    invoke-interface {p0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v2

    sget-object v3, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v2, v3, :cond_a

    invoke-interface {p0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    const/4 v4, -0x1

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v3, "memory_size"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    goto/16 :goto_1

    :cond_0
    const/16 v4, 0x8

    goto/16 :goto_1

    :sswitch_1
    const-string v3, "api_type"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    const/4 v4, 0x7

    goto :goto_1

    :sswitch_2
    const-string v3, "version"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    const/4 v4, 0x6

    goto :goto_1

    :sswitch_3
    const-string v3, "vendor_name"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    goto :goto_1

    :cond_3
    const/4 v4, 0x5

    goto :goto_1

    :sswitch_4
    const-string v3, "name"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    goto :goto_1

    :cond_4
    const/4 v4, 0x4

    goto :goto_1

    :sswitch_5
    const-string v3, "id"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    goto :goto_1

    :cond_5
    const/4 v4, 0x3

    goto :goto_1

    :sswitch_6
    const-string v3, "multi_threaded_rendering"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    goto :goto_1

    :cond_6
    const/4 v4, 0x2

    goto :goto_1

    :sswitch_7
    const-string v3, "vendor_id"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    goto :goto_1

    :cond_7
    const/4 v4, 0x1

    goto :goto_1

    :sswitch_8
    const-string v3, "npot_support"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    goto :goto_1

    :cond_8
    const/4 v4, 0x0

    :goto_1
    packed-switch v4, :pswitch_data_0

    if-nez v1, :cond_9

    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_9
    invoke-interface {p0, p1, v1, v2}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_0
    invoke-interface {p0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/m;->e:Ljava/lang/Integer;

    goto/16 :goto_0

    :pswitch_1
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/m;->f:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_2
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/m;->h:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_3
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/m;->d:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_4
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/m;->a:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_5
    invoke-interface {p0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/m;->b:Ljava/lang/Integer;

    goto/16 :goto_0

    :pswitch_6
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/m;->g:Ljava/lang/Boolean;

    goto/16 :goto_0

    :pswitch_7
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/m;->c:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_8
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/m;->i:Ljava/lang/String;

    goto/16 :goto_0

    :cond_a
    iput-object v1, v0, Lio/sentry/protocol/m;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {p0}, Lio/sentry/o1;->endObject()V

    return-object v0

    :sswitch_data_0
    .sparse-switch
        -0x54c03d49 -> :sswitch_8
        -0x40ba988e -> :sswitch_7
        -0x3c27b144 -> :sswitch_6
        0xd1b -> :sswitch_5
        0x337a8b -> :sswitch_4
        0x38b9b22 -> :sswitch_3
        0x14f51cd8 -> :sswitch_2
        0x39aa0e3f -> :sswitch_1
        0x5490d47f -> :sswitch_0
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

.method public static g(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/q;
    .locals 5

    invoke-interface {p0}, Lio/sentry/o1;->beginObject()V

    new-instance v0, Lio/sentry/protocol/q;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    :goto_0
    invoke-interface {p0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v2

    sget-object v3, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v2, v3, :cond_7

    invoke-interface {p0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    const/4 v4, -0x1

    sparse-switch v3, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v3, "kernel_version"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_1

    :cond_0
    const/4 v4, 0x5

    goto :goto_1

    :sswitch_1
    const-string v3, "version"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    const/4 v4, 0x4

    goto :goto_1

    :sswitch_2
    const-string v3, "build"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    const/4 v4, 0x3

    goto :goto_1

    :sswitch_3
    const-string v3, "name"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    goto :goto_1

    :cond_3
    const/4 v4, 0x2

    goto :goto_1

    :sswitch_4
    const-string v3, "raw_description"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    goto :goto_1

    :cond_4
    const/4 v4, 0x1

    goto :goto_1

    :sswitch_5
    const-string v3, "rooted"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    goto :goto_1

    :cond_5
    const/4 v4, 0x0

    :goto_1
    packed-switch v4, :pswitch_data_0

    if-nez v1, :cond_6

    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_6
    invoke-interface {p0, p1, v1, v2}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_0

    :pswitch_0
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/q;->e:Ljava/lang/String;

    goto :goto_0

    :pswitch_1
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/q;->b:Ljava/lang/String;

    goto :goto_0

    :pswitch_2
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/q;->d:Ljava/lang/String;

    goto :goto_0

    :pswitch_3
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/q;->a:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_4
    invoke-interface {p0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/q;->c:Ljava/lang/String;

    goto/16 :goto_0

    :pswitch_5
    invoke-interface {p0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, v0, Lio/sentry/protocol/q;->f:Ljava/lang/Boolean;

    goto/16 :goto_0

    :cond_7
    iput-object v1, v0, Lio/sentry/protocol/q;->g:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {p0}, Lio/sentry/o1;->endObject()V

    return-object v0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x372722ff -> :sswitch_5
        -0x1437619b -> :sswitch_4
        0x337a8b -> :sswitch_3
        0x59bc66e -> :sswitch_2
        0x14f51cd8 -> :sswitch_1
        0x782282d6 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static h(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;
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

.method public static i(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;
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

.method public static j(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;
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
    .locals 35

    move-object/from16 v0, p1

    move-object/from16 v1, p0

    move-object/from16 v2, p2

    iget v3, v1, Lio/sentry/clientreport/a;->a:I

    const-string v5, "module"

    const-string v6, "image_addr"

    const-string v7, "value"

    const-string v8, "type"

    const-string v9, "data"

    const-string v11, "version"

    const-string v12, "name"

    const-string v13, "timestamp"

    const/16 v15, 0x8

    const/16 v16, 0x6

    const/4 v4, 0x7

    const/16 v17, 0x5

    const/16 v18, 0x4

    const/4 v10, 0x3

    const/16 v19, 0x2

    const/16 v20, -0x1

    const/4 v14, 0x1

    const/16 v21, 0x0

    const/16 v22, 0x0

    packed-switch v3, :pswitch_data_0

    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v0

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lio/sentry/protocol/B;->valueOf(Ljava/lang/String;)Lio/sentry/protocol/B;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v3, Lio/sentry/protocol/C;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v4, v22

    :goto_0
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_5

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_0

    :goto_1
    move/from16 v6, v20

    goto :goto_2

    :sswitch_0
    const-string v6, "snapshot"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_0

    goto :goto_1

    :cond_0
    move v6, v10

    goto :goto_2

    :sswitch_1
    const-string v6, "registers"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1

    goto :goto_1

    :cond_1
    move/from16 v6, v19

    goto :goto_2

    :sswitch_2
    const-string v6, "instruction_addr_adjustment"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2

    goto :goto_1

    :cond_2
    move v6, v14

    goto :goto_2

    :sswitch_3
    const-string v6, "frames"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3

    goto :goto_1

    :cond_3
    move/from16 v6, v21

    :goto_2
    packed-switch v6, :pswitch_data_1

    if-nez v4, :cond_4

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_4
    invoke-interface {v0, v2, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_0

    :pswitch_1
    invoke-interface {v0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/C;->c:Ljava/lang/Boolean;

    goto :goto_0

    :pswitch_2
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map;

    invoke-static {v5}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/C;->b:Ljava/util/AbstractMap;

    goto :goto_0

    :pswitch_3
    new-instance v5, Lio/sentry/clientreport/a;

    const/16 v6, 0x1d

    invoke-direct {v5, v6}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v5}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/protocol/B;

    iput-object v5, v3, Lio/sentry/protocol/C;->d:Lio/sentry/protocol/B;

    goto :goto_0

    :pswitch_4
    new-instance v5, Lio/sentry/clientreport/a;

    const/16 v6, 0x1b

    invoke-direct {v5, v6}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v5}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/C;->a:Ljava/util/List;

    goto/16 :goto_0

    :cond_5
    iput-object v4, v3, Lio/sentry/protocol/C;->e:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v3

    :pswitch_5
    new-instance v3, Lio/sentry/protocol/A;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v7, v22

    :goto_3
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v8

    sget-object v9, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v8, v9, :cond_1c

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    move-result v9

    sparse-switch v9, :sswitch_data_1

    :goto_4
    move/from16 v9, v20

    goto/16 :goto_5

    :sswitch_4
    const-string v9, "platform"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_6

    goto :goto_4

    :cond_6
    const/16 v9, 0x14

    goto/16 :goto_5

    :sswitch_5
    const-string v9, "abs_path"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_7

    goto :goto_4

    :cond_7
    const/16 v9, 0x13

    goto/16 :goto_5

    :sswitch_6
    const-string v9, "function"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_8

    goto :goto_4

    :cond_8
    const/16 v9, 0x12

    goto/16 :goto_5

    :sswitch_7
    const-string v9, "context_line"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_9

    goto :goto_4

    :cond_9
    const/16 v9, 0x11

    goto/16 :goto_5

    :sswitch_8
    const-string v9, "addr_mode"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_a

    goto :goto_4

    :cond_a
    const/16 v9, 0x10

    goto/16 :goto_5

    :sswitch_9
    const-string v9, "pre_context"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_b

    goto :goto_4

    :cond_b
    const/16 v9, 0xf

    goto/16 :goto_5

    :sswitch_a
    const-string v9, "instruction_addr"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_c

    goto :goto_4

    :cond_c
    const/16 v9, 0xe

    goto/16 :goto_5

    :sswitch_b
    const-string v9, "colno"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_d

    goto :goto_4

    :cond_d
    const/16 v9, 0xd

    goto/16 :goto_5

    :sswitch_c
    const-string v9, "vars"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_e

    goto :goto_4

    :cond_e
    const/16 v9, 0xc

    goto/16 :goto_5

    :sswitch_d
    const-string v9, "lock"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_f

    goto/16 :goto_4

    :cond_f
    const/16 v9, 0xb

    goto/16 :goto_5

    :sswitch_e
    const-string v9, "symbol_addr"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_10

    goto/16 :goto_4

    :cond_10
    const/16 v9, 0xa

    goto/16 :goto_5

    :sswitch_f
    const-string v9, "filename"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_11

    goto/16 :goto_4

    :cond_11
    const/16 v9, 0x9

    goto/16 :goto_5

    :sswitch_10
    const-string v9, "package"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_12

    goto/16 :goto_4

    :cond_12
    move v9, v15

    goto/16 :goto_5

    :sswitch_11
    const-string v9, "symbol"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_13

    goto/16 :goto_4

    :cond_13
    move v9, v4

    goto :goto_5

    :sswitch_12
    const-string v9, "native"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_14

    goto/16 :goto_4

    :cond_14
    move/from16 v9, v16

    goto :goto_5

    :sswitch_13
    invoke-virtual {v8, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_15

    goto/16 :goto_4

    :cond_15
    move/from16 v9, v17

    goto :goto_5

    :sswitch_14
    const-string v9, "lineno"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_16

    goto/16 :goto_4

    :cond_16
    move/from16 v9, v18

    goto :goto_5

    :sswitch_15
    const-string v9, "raw_function"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_17

    goto/16 :goto_4

    :cond_17
    move v9, v10

    goto :goto_5

    :sswitch_16
    const-string v9, "in_app"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_18

    goto/16 :goto_4

    :cond_18
    move/from16 v9, v19

    goto :goto_5

    :sswitch_17
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_19

    goto/16 :goto_4

    :cond_19
    move v9, v14

    goto :goto_5

    :sswitch_18
    const-string v9, "post_context"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_1a

    goto/16 :goto_4

    :cond_1a
    move/from16 v9, v21

    :goto_5
    packed-switch v9, :pswitch_data_2

    if-nez v7, :cond_1b

    new-instance v7, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v7}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_1b
    invoke-interface {v0, v2, v7, v8}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_6
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->n:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_7
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->i:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_8
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->e:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_9
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->j:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_a
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->r:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_b
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/List;

    iput-object v8, v3, Lio/sentry/protocol/A;->a:Ljava/util/List;

    goto/16 :goto_3

    :pswitch_c
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->q:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_d
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->h:Ljava/lang/Integer;

    goto/16 :goto_3

    :pswitch_e
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Map;

    iput-object v8, v3, Lio/sentry/protocol/A;->c:Ljava/util/Map;

    goto/16 :goto_3

    :pswitch_f
    new-instance v8, Lio/sentry/f;

    const/16 v9, 0xc

    invoke-direct {v8, v9}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v8}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lio/sentry/u2;

    iput-object v8, v3, Lio/sentry/protocol/A;->v:Lio/sentry/u2;

    goto/16 :goto_3

    :pswitch_10
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->p:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_11
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->d:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_12
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->l:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_13
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->s:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_14
    invoke-interface {v0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->m:Ljava/lang/Boolean;

    goto/16 :goto_3

    :pswitch_15
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->f:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_16
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->g:Ljava/lang/Integer;

    goto/16 :goto_3

    :pswitch_17
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->u:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_18
    invoke-interface {v0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->k:Ljava/lang/Boolean;

    goto/16 :goto_3

    :pswitch_19
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v3, Lio/sentry/protocol/A;->o:Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_1a
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/List;

    iput-object v8, v3, Lio/sentry/protocol/A;->b:Ljava/util/List;

    goto/16 :goto_3

    :cond_1c
    iput-object v7, v3, Lio/sentry/protocol/A;->t:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v3

    :pswitch_1b
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v3, v22

    move-object v5, v3

    move-object v6, v5

    move-object/from16 v23, v6

    move-object/from16 v24, v23

    move-object/from16 v25, v24

    move-object/from16 v26, v25

    move-object/from16 v27, v26

    move-object/from16 v28, v27

    move-object/from16 v29, v28

    move-object/from16 v30, v29

    move-object/from16 v31, v30

    move-object/from16 v34, v31

    :goto_6
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v7

    sget-object v8, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v7, v8, :cond_2c

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v8

    sparse-switch v8, :sswitch_data_2

    :goto_7
    move/from16 v8, v20

    goto/16 :goto_8

    :sswitch_19
    const-string v8, "trace_id"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1d

    goto :goto_7

    :cond_1d
    const/16 v8, 0xb

    goto/16 :goto_8

    :sswitch_1a
    invoke-virtual {v7, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1e

    goto :goto_7

    :cond_1e
    const/16 v8, 0xa

    goto/16 :goto_8

    :sswitch_1b
    const-string v8, "tags"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1f

    goto :goto_7

    :cond_1f
    const/16 v8, 0x9

    goto/16 :goto_8

    :sswitch_1c
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_20

    goto :goto_7

    :cond_20
    move v8, v15

    goto/16 :goto_8

    :sswitch_1d
    const-string v8, "op"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_21

    goto :goto_7

    :cond_21
    move v8, v4

    goto :goto_8

    :sswitch_1e
    const-string v8, "measurements"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_22

    goto :goto_7

    :cond_22
    move/from16 v8, v16

    goto :goto_8

    :sswitch_1f
    const-string v8, "status"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_23

    goto :goto_7

    :cond_23
    move/from16 v8, v17

    goto :goto_8

    :sswitch_20
    const-string v8, "origin"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_24

    goto :goto_7

    :cond_24
    move/from16 v8, v18

    goto :goto_8

    :sswitch_21
    const-string v8, "start_timestamp"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_25

    goto :goto_7

    :cond_25
    move v8, v10

    goto :goto_8

    :sswitch_22
    const-string v8, "description"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_26

    goto :goto_7

    :cond_26
    move/from16 v8, v19

    goto :goto_8

    :sswitch_23
    const-string v8, "parent_span_id"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_27

    goto/16 :goto_7

    :cond_27
    move v8, v14

    goto :goto_8

    :sswitch_24
    const-string v8, "span_id"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_28

    goto/16 :goto_7

    :cond_28
    move/from16 v8, v21

    :goto_8
    const-wide v11, 0x408f400000000000L    # 1000.0

    packed-switch v8, :pswitch_data_3

    if-nez v3, :cond_29

    new-instance v3, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_29
    invoke-interface {v0, v2, v3, v7}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_6

    :pswitch_1c
    new-instance v7, Lio/sentry/protocol/w;

    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v8

    invoke-direct {v7, v8}, Lio/sentry/protocol/w;-><init>(Ljava/lang/String;)V

    move-object/from16 v25, v7

    goto/16 :goto_6

    :pswitch_1d
    :try_start_0
    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v24
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_6

    :catch_0
    invoke-interface/range {p1 .. p2}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v7

    if-eqz v7, :cond_2a

    invoke-virtual {v7}, Ljava/util/Date;->getTime()J

    move-result-wide v7

    long-to-double v7, v7

    div-double/2addr v7, v11

    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v7

    move-object/from16 v24, v7

    goto/16 :goto_6

    :cond_2a
    move-object/from16 v24, v22

    goto/16 :goto_6

    :pswitch_1e
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map;

    goto/16 :goto_6

    :pswitch_1f
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v34, v7

    check-cast v34, Ljava/util/Map;

    goto/16 :goto_6

    :pswitch_20
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v28

    goto/16 :goto_6

    :pswitch_21
    new-instance v6, Lio/sentry/clientreport/a;

    const/16 v7, 0xf

    invoke-direct {v6, v7}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v6}, Lio/sentry/o1;->P(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/HashMap;

    move-result-object v6

    goto/16 :goto_6

    :pswitch_22
    new-instance v7, Lio/sentry/f;

    const/16 v8, 0x18

    invoke-direct {v7, v8}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v7}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v30, v7

    check-cast v30, Lio/sentry/l3;

    goto/16 :goto_6

    :pswitch_23
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v31

    goto/16 :goto_6

    :pswitch_24
    :try_start_1
    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v23
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_6

    :catch_1
    invoke-interface/range {p1 .. p2}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v7

    if-eqz v7, :cond_2b

    invoke-virtual {v7}, Ljava/util/Date;->getTime()J

    move-result-wide v7

    long-to-double v7, v7

    div-double/2addr v7, v11

    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v7

    move-object/from16 v23, v7

    goto/16 :goto_6

    :cond_2b
    move-object/from16 v23, v22

    goto/16 :goto_6

    :pswitch_25
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v29

    goto/16 :goto_6

    :pswitch_26
    new-instance v7, Lio/sentry/f;

    const/16 v8, 0x17

    invoke-direct {v7, v8}, Lio/sentry/f;-><init>(I)V

    invoke-interface {v0, v2, v7}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v27, v7

    check-cast v27, Lio/sentry/j3;

    goto/16 :goto_6

    :pswitch_27
    new-instance v7, Lio/sentry/j3;

    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v8

    invoke-direct {v7, v8}, Lio/sentry/j3;-><init>(Ljava/lang/String;)V

    move-object/from16 v26, v7

    goto/16 :goto_6

    :cond_2c
    if-eqz v23, :cond_32

    if-eqz v25, :cond_31

    if-eqz v26, :cond_30

    if-eqz v28, :cond_2f

    if-nez v5, :cond_2d

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    :cond_2d
    move-object/from16 v32, v5

    if-nez v6, :cond_2e

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    :cond_2e
    move-object/from16 v33, v6

    new-instance v22, Lio/sentry/protocol/z;

    invoke-direct/range {v22 .. v34}, Lio/sentry/protocol/z;-><init>(Ljava/lang/Double;Ljava/lang/Double;Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Ljava/lang/String;Ljava/lang/String;Lio/sentry/l3;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V

    move-object/from16 v2, v22

    iput-object v3, v2, Lio/sentry/protocol/z;->m:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v2

    :cond_2f
    const-string v0, "op"

    invoke-static {v0, v2}, Lio/sentry/clientreport/a;->j(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :cond_30
    const-string v0, "span_id"

    invoke-static {v0, v2}, Lio/sentry/clientreport/a;->j(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :cond_31
    const-string v0, "trace_id"

    invoke-static {v0, v2}, Lio/sentry/clientreport/a;->j(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :cond_32
    const-string v0, "start_timestamp"

    invoke-static {v0, v2}, Lio/sentry/clientreport/a;->j(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :pswitch_28
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/protocol/y;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    move-object/from16 v4, v22

    :goto_9
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_37

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_3

    :goto_a
    move/from16 v6, v20

    goto :goto_b

    :sswitch_25
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_33

    goto :goto_a

    :cond_33
    move/from16 v6, v19

    goto :goto_b

    :sswitch_26
    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_34

    goto :goto_a

    :cond_34
    move v6, v14

    goto :goto_b

    :sswitch_27
    const-string v6, "raw_description"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_35

    goto :goto_a

    :cond_35
    move/from16 v6, v21

    :goto_b
    packed-switch v6, :pswitch_data_4

    if-nez v4, :cond_36

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_36
    invoke-interface {v0, v2, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_9

    :pswitch_29
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/y;->b:Ljava/lang/String;

    goto :goto_9

    :pswitch_2a
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/y;->a:Ljava/lang/String;

    goto :goto_9

    :pswitch_2b
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/y;->c:Ljava/lang/String;

    goto :goto_9

    :cond_37
    iput-object v4, v3, Lio/sentry/protocol/y;->d:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v3

    :pswitch_2c
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v3, v22

    move-object v4, v3

    move-object v5, v4

    :goto_c
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v6

    sget-object v7, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v6, v7, :cond_3b

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v6, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_3a

    invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_39

    if-nez v5, :cond_38

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    :cond_38
    invoke-interface {v0, v2, v5, v6}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_c

    :cond_39
    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v4

    goto :goto_c

    :cond_3a
    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v3

    goto :goto_c

    :cond_3b
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v3, :cond_3d

    if-eqz v4, :cond_3c

    new-instance v0, Lio/sentry/protocol/x;

    invoke-direct {v0, v3, v4}, Lio/sentry/protocol/x;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v5, v0, Lio/sentry/protocol/x;->c:Ljava/util/HashMap;

    return-object v0

    :cond_3c
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v3, "Missing required field \"version\""

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v4, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_3d
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v3, "Missing required field \"name\""

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v4, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_2d
    new-instance v2, Lio/sentry/protocol/w;

    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Lio/sentry/protocol/w;-><init>(Ljava/lang/String;)V

    return-object v2

    :pswitch_2e
    new-instance v3, Lio/sentry/protocol/v;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v4, v22

    :goto_d
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v6

    sget-object v9, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v6, v9, :cond_45

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    move-result v9

    sparse-switch v9, :sswitch_data_4

    :goto_e
    move/from16 v9, v20

    goto :goto_f

    :sswitch_28
    const-string v9, "stacktrace"

    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_3e

    goto :goto_e

    :cond_3e
    move/from16 v9, v17

    goto :goto_f

    :sswitch_29
    const-string v9, "mechanism"

    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_3f

    goto :goto_e

    :cond_3f
    move/from16 v9, v18

    goto :goto_f

    :sswitch_2a
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_40

    goto :goto_e

    :cond_40
    move v9, v10

    goto :goto_f

    :sswitch_2b
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_41

    goto :goto_e

    :cond_41
    move/from16 v9, v19

    goto :goto_f

    :sswitch_2c
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_42

    goto :goto_e

    :cond_42
    move v9, v14

    goto :goto_f

    :sswitch_2d
    const-string v9, "thread_id"

    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_43

    goto :goto_e

    :cond_43
    move/from16 v9, v21

    :goto_f
    packed-switch v9, :pswitch_data_5

    if-nez v4, :cond_44

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    :cond_44
    invoke-interface {v0, v2, v4, v6}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_d

    :pswitch_2f
    new-instance v6, Lio/sentry/clientreport/a;

    const/16 v9, 0x1c

    invoke-direct {v6, v9}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v6}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/protocol/C;

    iput-object v6, v3, Lio/sentry/protocol/v;->e:Lio/sentry/protocol/C;

    goto :goto_d

    :pswitch_30
    new-instance v6, Lio/sentry/clientreport/a;

    const/16 v9, 0x10

    invoke-direct {v6, v9}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v6}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/protocol/o;

    iput-object v6, v3, Lio/sentry/protocol/v;->f:Lio/sentry/protocol/o;

    goto/16 :goto_d

    :pswitch_31
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/v;->b:Ljava/lang/String;

    goto/16 :goto_d

    :pswitch_32
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/v;->a:Ljava/lang/String;

    goto/16 :goto_d

    :pswitch_33
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/v;->c:Ljava/lang/String;

    goto/16 :goto_d

    :pswitch_34
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/v;->d:Ljava/lang/Long;

    goto/16 :goto_d

    :cond_45
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    iput-object v4, v3, Lio/sentry/protocol/v;->g:Ljava/util/HashMap;

    return-object v3

    :pswitch_35
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v5, v22

    move-object v6, v5

    move-object v7, v6

    :cond_46
    :goto_10
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v8

    sget-object v9, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v8, v9, :cond_4c

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    move-result v9

    sparse-switch v9, :sswitch_data_5

    :goto_11
    move/from16 v9, v20

    goto :goto_12

    :sswitch_2e
    const-string v9, "integrations"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_47

    goto :goto_11

    :cond_47
    move v9, v10

    goto :goto_12

    :sswitch_2f
    const-string v9, "packages"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_48

    goto :goto_11

    :cond_48
    move/from16 v9, v19

    goto :goto_12

    :sswitch_30
    invoke-virtual {v8, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_49

    goto :goto_11

    :cond_49
    move v9, v14

    goto :goto_12

    :sswitch_31
    invoke-virtual {v8, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_4a

    goto :goto_11

    :cond_4a
    move/from16 v9, v21

    :goto_12
    packed-switch v9, :pswitch_data_6

    if-nez v7, :cond_4b

    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    :cond_4b
    invoke-interface {v0, v2, v7, v8}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_10

    :pswitch_36
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/List;

    if-eqz v8, :cond_46

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_10

    :pswitch_37
    new-instance v8, Lio/sentry/clientreport/a;

    const/16 v9, 0x18

    invoke-direct {v8, v9}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v8}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object v8

    if-eqz v8, :cond_46

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_10

    :pswitch_38
    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v6

    goto :goto_10

    :pswitch_39
    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v5

    goto :goto_10

    :cond_4c
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v5, :cond_4e

    if-eqz v6, :cond_4d

    new-instance v0, Lio/sentry/protocol/u;

    invoke-direct {v0, v5, v6}, Lio/sentry/protocol/u;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v2, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {v2, v3}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>(Ljava/util/Collection;)V

    iput-object v2, v0, Lio/sentry/protocol/u;->c:Ljava/util/concurrent/CopyOnWriteArraySet;

    new-instance v2, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {v2, v4}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>(Ljava/util/Collection;)V

    iput-object v2, v0, Lio/sentry/protocol/u;->d:Ljava/util/concurrent/CopyOnWriteArraySet;

    iput-object v7, v0, Lio/sentry/protocol/u;->e:Ljava/util/HashMap;

    return-object v0

    :cond_4d
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v3, "Missing required field \"version\""

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v4, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_4e
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v3, "Missing required field \"name\""

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v4, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_3a
    new-instance v3, Lio/sentry/protocol/t;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v4, v22

    :goto_13
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_54

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_6

    :goto_14
    move/from16 v6, v20

    goto :goto_15

    :sswitch_32
    const-string v6, "version_minor"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4f

    goto :goto_14

    :cond_4f
    move v6, v10

    goto :goto_15

    :sswitch_33
    const-string v6, "version_major"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_50

    goto :goto_14

    :cond_50
    move/from16 v6, v19

    goto :goto_15

    :sswitch_34
    const-string v6, "version_patchlevel"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_51

    goto :goto_14

    :cond_51
    move v6, v14

    goto :goto_15

    :sswitch_35
    const-string v6, "sdk_name"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_52

    goto :goto_14

    :cond_52
    move/from16 v6, v21

    :goto_15
    packed-switch v6, :pswitch_data_7

    if-nez v4, :cond_53

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    :cond_53
    invoke-interface {v0, v2, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_13

    :pswitch_3b
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/t;->c:Ljava/lang/Integer;

    goto :goto_13

    :pswitch_3c
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/t;->b:Ljava/lang/Integer;

    goto :goto_13

    :pswitch_3d
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/t;->d:Ljava/lang/Integer;

    goto :goto_13

    :pswitch_3e
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/t;->a:Ljava/lang/String;

    goto :goto_13

    :cond_54
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    iput-object v4, v3, Lio/sentry/protocol/t;->e:Ljava/util/HashMap;

    return-object v3

    :pswitch_3f
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/protocol/r;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    move-object/from16 v5, v22

    :cond_55
    :goto_16
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v6

    sget-object v7, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v6, v7, :cond_62

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_7

    :goto_17
    move/from16 v7, v20

    goto/16 :goto_18

    :sswitch_36
    const-string v7, "api_target"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_56

    goto :goto_17

    :cond_56
    const/16 v7, 0xa

    goto/16 :goto_18

    :sswitch_37
    const-string v7, "query_string"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_57

    goto :goto_17

    :cond_57
    const/16 v7, 0x9

    goto/16 :goto_18

    :sswitch_38
    const-string v7, "body_size"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_58

    goto :goto_17

    :cond_58
    move v7, v15

    goto/16 :goto_18

    :sswitch_39
    const-string v7, "cookies"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_59

    goto :goto_17

    :cond_59
    move v7, v4

    goto :goto_18

    :sswitch_3a
    const-string v7, "headers"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_5a

    goto :goto_17

    :cond_5a
    move/from16 v7, v16

    goto :goto_18

    :sswitch_3b
    const-string v7, "other"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_5b

    goto :goto_17

    :cond_5b
    move/from16 v7, v17

    goto :goto_18

    :sswitch_3c
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_5c

    goto :goto_17

    :cond_5c
    move/from16 v7, v18

    goto :goto_18

    :sswitch_3d
    const-string v7, "url"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_5d

    goto :goto_17

    :cond_5d
    move v7, v10

    goto :goto_18

    :sswitch_3e
    const-string v7, "env"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_5e

    goto :goto_17

    :cond_5e
    move/from16 v7, v19

    goto :goto_18

    :sswitch_3f
    const-string v7, "method"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_5f

    goto :goto_17

    :cond_5f
    move v7, v14

    goto :goto_18

    :sswitch_40
    const-string v7, "fragment"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_60

    goto/16 :goto_17

    :cond_60
    move/from16 v7, v21

    :goto_18
    packed-switch v7, :pswitch_data_8

    if-nez v5, :cond_61

    new-instance v5, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v5}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_61
    invoke-interface {v0, v2, v5, v6}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_16

    :pswitch_40
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/r;->k:Ljava/lang/String;

    goto/16 :goto_16

    :pswitch_41
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/r;->c:Ljava/lang/String;

    goto/16 :goto_16

    :pswitch_42
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/r;->h:Ljava/lang/Long;

    goto/16 :goto_16

    :pswitch_43
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/r;->e:Ljava/lang/String;

    goto/16 :goto_16

    :pswitch_44
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map;

    if-eqz v6, :cond_55

    invoke-static {v6}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/r;->f:Ljava/util/concurrent/ConcurrentHashMap;

    goto/16 :goto_16

    :pswitch_45
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map;

    if-eqz v6, :cond_55

    invoke-static {v6}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/r;->i:Ljava/util/concurrent/ConcurrentHashMap;

    goto/16 :goto_16

    :pswitch_46
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/r;->d:Ljava/lang/Object;

    goto/16 :goto_16

    :pswitch_47
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/r;->a:Ljava/lang/String;

    goto/16 :goto_16

    :pswitch_48
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map;

    if-eqz v6, :cond_55

    invoke-static {v6}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/r;->g:Ljava/util/concurrent/ConcurrentHashMap;

    goto/16 :goto_16

    :pswitch_49
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/r;->b:Ljava/lang/String;

    goto/16 :goto_16

    :pswitch_4a
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/r;->j:Ljava/lang/String;

    goto/16 :goto_16

    :cond_62
    iput-object v5, v3, Lio/sentry/protocol/r;->l:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v3

    :pswitch_4b
    invoke-static/range {p1 .. p2}, Lio/sentry/clientreport/a;->g(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/q;

    move-result-object v0

    return-object v0

    :pswitch_4c
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/protocol/p;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    move-object/from16 v4, v22

    :cond_63
    :goto_19
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_68

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_8

    :goto_1a
    move/from16 v6, v20

    goto :goto_1b

    :sswitch_41
    const-string v6, "formatted"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_64

    goto :goto_1a

    :cond_64
    move/from16 v6, v19

    goto :goto_1b

    :sswitch_42
    const-string v6, "message"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_65

    goto :goto_1a

    :cond_65
    move v6, v14

    goto :goto_1b

    :sswitch_43
    const-string v6, "params"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_66

    goto :goto_1a

    :cond_66
    move/from16 v6, v21

    :goto_1b
    packed-switch v6, :pswitch_data_9

    if-nez v4, :cond_67

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_67
    invoke-interface {v0, v2, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_19

    :pswitch_4d
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/p;->a:Ljava/lang/String;

    goto :goto_19

    :pswitch_4e
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/p;->b:Ljava/lang/String;

    goto :goto_19

    :pswitch_4f
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    if-eqz v5, :cond_63

    iput-object v5, v3, Lio/sentry/protocol/p;->c:Ljava/util/List;

    goto :goto_19

    :cond_68
    iput-object v4, v3, Lio/sentry/protocol/p;->d:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v3

    :pswitch_50
    new-instance v3, Lio/sentry/protocol/o;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v5, v22

    :goto_1c
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v6

    sget-object v7, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v6, v7, :cond_74

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_9

    :goto_1d
    move/from16 v7, v20

    goto/16 :goto_1e

    :sswitch_44
    const-string v7, "parent_id"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_69

    goto :goto_1d

    :cond_69
    const/16 v7, 0x9

    goto/16 :goto_1e

    :sswitch_45
    const-string v7, "help_link"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_6a

    goto :goto_1d

    :cond_6a
    move v7, v15

    goto/16 :goto_1e

    :sswitch_46
    const-string v7, "is_exception_group"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_6b

    goto :goto_1d

    :cond_6b
    move v7, v4

    goto :goto_1e

    :sswitch_47
    const-string v7, "synthetic"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_6c

    goto :goto_1d

    :cond_6c
    move/from16 v7, v16

    goto :goto_1e

    :sswitch_48
    const-string v7, "handled"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_6d

    goto :goto_1d

    :cond_6d
    move/from16 v7, v17

    goto :goto_1e

    :sswitch_49
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_6e

    goto :goto_1d

    :cond_6e
    move/from16 v7, v18

    goto :goto_1e

    :sswitch_4a
    const-string v7, "meta"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_6f

    goto :goto_1d

    :cond_6f
    move v7, v10

    goto :goto_1e

    :sswitch_4b
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_70

    goto :goto_1d

    :cond_70
    move/from16 v7, v19

    goto :goto_1e

    :sswitch_4c
    const-string v7, "exception_id"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_71

    goto :goto_1d

    :cond_71
    move v7, v14

    goto :goto_1e

    :sswitch_4d
    const-string v7, "description"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_72

    goto :goto_1d

    :cond_72
    move/from16 v7, v21

    :goto_1e
    packed-switch v7, :pswitch_data_a

    if-nez v5, :cond_73

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    :cond_73
    invoke-interface {v0, v2, v5, v6}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_1c

    :pswitch_51
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/o;->i:Ljava/lang/Integer;

    goto/16 :goto_1c

    :pswitch_52
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/o;->c:Ljava/lang/String;

    goto/16 :goto_1c

    :pswitch_53
    invoke-interface {v0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/o;->j:Ljava/lang/Boolean;

    goto/16 :goto_1c

    :pswitch_54
    invoke-interface {v0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/o;->g:Ljava/lang/Boolean;

    goto/16 :goto_1c

    :pswitch_55
    invoke-interface {v0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/o;->d:Ljava/lang/Boolean;

    goto/16 :goto_1c

    :pswitch_56
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/o;->a:Ljava/lang/String;

    goto/16 :goto_1c

    :pswitch_57
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map;

    invoke-static {v6}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/o;->e:Ljava/util/AbstractMap;

    goto/16 :goto_1c

    :pswitch_58
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map;

    invoke-static {v6}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/o;->f:Ljava/util/concurrent/ConcurrentHashMap;

    goto/16 :goto_1c

    :pswitch_59
    invoke-interface {v0}, Lio/sentry/o1;->K()Ljava/lang/Integer;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/o;->h:Ljava/lang/Integer;

    goto/16 :goto_1c

    :pswitch_5a
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/o;->b:Ljava/lang/String;

    goto/16 :goto_1c

    :cond_74
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    iput-object v5, v3, Lio/sentry/protocol/o;->k:Ljava/util/HashMap;

    return-object v3

    :pswitch_5b
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v3, v22

    move-object v4, v3

    move-object v5, v4

    :goto_1f
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v6

    sget-object v8, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v6, v8, :cond_78

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v8, "unit"

    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_77

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_76

    if-nez v5, :cond_75

    new-instance v5, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v5}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_75
    invoke-interface {v0, v2, v5, v6}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_1f

    :cond_76
    invoke-interface {v0}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    goto :goto_1f

    :cond_77
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    goto :goto_1f

    :cond_78
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v3, :cond_79

    new-instance v0, Lio/sentry/protocol/n;

    invoke-direct {v0, v3, v4}, Lio/sentry/protocol/n;-><init>(Ljava/lang/Number;Ljava/lang/String;)V

    iput-object v5, v0, Lio/sentry/protocol/n;->d:Ljava/util/AbstractMap;

    return-object v0

    :cond_79
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v3, "Missing required field \"value\""

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v4, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_5c
    invoke-static/range {p1 .. p2}, Lio/sentry/clientreport/a;->f(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/m;

    move-result-object v0

    return-object v0

    :pswitch_5d
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/protocol/l;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    move-object/from16 v4, v22

    :goto_20
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_7e

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_a

    :goto_21
    move/from16 v6, v20

    goto :goto_22

    :sswitch_4e
    const-string v6, "country_code"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7a

    goto :goto_21

    :cond_7a
    move/from16 v6, v19

    goto :goto_22

    :sswitch_4f
    const-string v6, "city"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7b

    goto :goto_21

    :cond_7b
    move v6, v14

    goto :goto_22

    :sswitch_50
    const-string v6, "region"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_7c

    goto :goto_21

    :cond_7c
    move/from16 v6, v21

    :goto_22
    packed-switch v6, :pswitch_data_b

    if-nez v4, :cond_7d

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_7d
    invoke-interface {v0, v2, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_20

    :pswitch_5e
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/l;->b:Ljava/lang/String;

    goto :goto_20

    :pswitch_5f
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/l;->a:Ljava/lang/String;

    goto :goto_20

    :pswitch_60
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/l;->c:Ljava/lang/String;

    goto :goto_20

    :cond_7e
    iput-object v4, v3, Lio/sentry/protocol/l;->d:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v3

    :pswitch_61
    invoke-static/range {p1 .. p2}, Lio/sentry/clientreport/a;->e(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/k;

    move-result-object v0

    return-object v0

    :pswitch_62
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v3, v22

    move-object v4, v3

    :goto_23
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_82

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "result"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_81

    const-string v6, "flag"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_80

    if-nez v4, :cond_7f

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_7f
    invoke-interface {v0, v2, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_23

    :cond_80
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    goto :goto_23

    :cond_81
    invoke-interface {v0}, Lio/sentry/o1;->y()Ljava/lang/Boolean;

    move-result-object v5

    move-object/from16 v22, v5

    goto :goto_23

    :cond_82
    if-eqz v3, :cond_84

    if-eqz v22, :cond_83

    new-instance v2, Lio/sentry/protocol/i;

    invoke-virtual/range {v22 .. v22}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    invoke-direct {v2, v3, v5}, Lio/sentry/protocol/i;-><init>(Ljava/lang/String;Z)V

    iput-object v4, v2, Lio/sentry/protocol/i;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v2

    :cond_83
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v3, "Missing required field \"result\""

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v4, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_84
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v3, "Missing required field \"flag\""

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v2, v4, v3, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_63
    invoke-interface {v0}, Lio/sentry/o1;->nextString()Ljava/lang/String;

    move-result-object v0

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lio/sentry/protocol/g;->valueOf(Ljava/lang/String;)Lio/sentry/protocol/g;

    move-result-object v0

    return-object v0

    :pswitch_64
    invoke-static/range {p1 .. p2}, Lio/sentry/clientreport/a;->d(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/h;

    move-result-object v0

    return-object v0

    :pswitch_65
    new-instance v3, Lio/sentry/protocol/f;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v5, v22

    :goto_24
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v6

    sget-object v7, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v6, v7, :cond_88

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v7, "images"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_87

    const-string v7, "sdk_info"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_86

    if-nez v5, :cond_85

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    :cond_85
    invoke-interface {v0, v2, v5, v6}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_24

    :cond_86
    new-instance v6, Lio/sentry/clientreport/a;

    const/16 v7, 0x14

    invoke-direct {v6, v7}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v6}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/protocol/t;

    iput-object v6, v3, Lio/sentry/protocol/f;->a:Lio/sentry/protocol/t;

    goto :goto_24

    :cond_87
    new-instance v6, Lio/sentry/clientreport/a;

    invoke-direct {v6, v4}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v6}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object v6

    iput-object v6, v3, Lio/sentry/protocol/f;->b:Ljava/util/List;

    goto :goto_24

    :cond_88
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    iput-object v5, v3, Lio/sentry/protocol/f;->c:Ljava/util/HashMap;

    return-object v3

    :pswitch_66
    new-instance v3, Lio/sentry/protocol/DebugImage;

    invoke-direct {v3}, Lio/sentry/protocol/DebugImage;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v5, v22

    :goto_25
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v7

    sget-object v9, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v7, v9, :cond_93

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v9

    sparse-switch v9, :sswitch_data_b

    :goto_26
    move/from16 v9, v20

    goto/16 :goto_27

    :sswitch_51
    const-string v9, "code_id"

    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_89

    goto :goto_26

    :cond_89
    move v9, v15

    goto/16 :goto_27

    :sswitch_52
    const-string v9, "debug_id"

    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_8a

    goto :goto_26

    :cond_8a
    move v9, v4

    goto :goto_27

    :sswitch_53
    const-string v9, "uuid"

    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_8b

    goto :goto_26

    :cond_8b
    move/from16 v9, v16

    goto :goto_27

    :sswitch_54
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_8c

    goto :goto_26

    :cond_8c
    move/from16 v9, v17

    goto :goto_27

    :sswitch_55
    const-string v9, "arch"

    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_8d

    goto :goto_26

    :cond_8d
    move/from16 v9, v18

    goto :goto_27

    :sswitch_56
    const-string v9, "code_file"

    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_8e

    goto :goto_26

    :cond_8e
    move v9, v10

    goto :goto_27

    :sswitch_57
    const-string v9, "image_size"

    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_8f

    goto :goto_26

    :cond_8f
    move/from16 v9, v19

    goto :goto_27

    :sswitch_58
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_90

    goto :goto_26

    :cond_90
    move v9, v14

    goto :goto_27

    :sswitch_59
    const-string v9, "debug_file"

    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_91

    goto :goto_26

    :cond_91
    move/from16 v9, v21

    :goto_27
    packed-switch v9, :pswitch_data_c

    if-nez v5, :cond_92

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    :cond_92
    invoke-interface {v0, v2, v5, v7}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto/16 :goto_25

    :pswitch_67
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Lio/sentry/protocol/DebugImage;->access$402(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String;

    goto/16 :goto_25

    :pswitch_68
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Lio/sentry/protocol/DebugImage;->access$202(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String;

    goto/16 :goto_25

    :pswitch_69
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Lio/sentry/protocol/DebugImage;->access$002(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String;

    goto/16 :goto_25

    :pswitch_6a
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Lio/sentry/protocol/DebugImage;->access$102(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String;

    goto/16 :goto_25

    :pswitch_6b
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Lio/sentry/protocol/DebugImage;->access$802(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String;

    goto/16 :goto_25

    :pswitch_6c
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Lio/sentry/protocol/DebugImage;->access$502(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String;

    goto/16 :goto_25

    :pswitch_6d
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v7

    invoke-static {v3, v7}, Lio/sentry/protocol/DebugImage;->access$702(Lio/sentry/protocol/DebugImage;Ljava/lang/Long;)Ljava/lang/Long;

    goto/16 :goto_25

    :pswitch_6e
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Lio/sentry/protocol/DebugImage;->access$602(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String;

    goto/16 :goto_25

    :pswitch_6f
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Lio/sentry/protocol/DebugImage;->access$302(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String;

    goto/16 :goto_25

    :cond_93
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    invoke-virtual {v3, v5}, Lio/sentry/protocol/DebugImage;->setUnknown(Ljava/util/Map;)V

    return-object v3

    :pswitch_70
    invoke-static/range {p1 .. p2}, Lio/sentry/clientreport/a;->c(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/e;

    move-result-object v0

    return-object v0

    :pswitch_71
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/protocol/d;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    move-object/from16 v4, v22

    :goto_28
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_97

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_96

    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_95

    if-nez v4, :cond_94

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_94
    invoke-interface {v0, v2, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_28

    :cond_95
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/d;->b:Ljava/lang/String;

    goto :goto_28

    :cond_96
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/d;->a:Ljava/lang/String;

    goto :goto_28

    :cond_97
    iput-object v4, v3, Lio/sentry/protocol/d;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v3

    :pswitch_72
    invoke-static/range {p1 .. p2}, Lio/sentry/clientreport/a;->b(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/a;

    move-result-object v0

    return-object v0

    :pswitch_73
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/profilemeasurements/b;

    const-wide/16 v4, 0x0

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-direct {v3, v6, v8, v4, v5}, Lio/sentry/profilemeasurements/b;-><init>(Ljava/lang/Long;Ljava/lang/Number;J)V

    move-object/from16 v4, v22

    :cond_98
    :goto_29
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_9e

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_c

    :goto_2a
    move/from16 v6, v20

    goto :goto_2b

    :sswitch_5a
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_99

    goto :goto_2a

    :cond_99
    move/from16 v6, v19

    goto :goto_2b

    :sswitch_5b
    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_9a

    goto :goto_2a

    :cond_9a
    move v6, v14

    goto :goto_2b

    :sswitch_5c
    const-string v6, "elapsed_since_start_ns"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_9b

    goto :goto_2a

    :cond_9b
    move/from16 v6, v21

    :goto_2b
    packed-switch v6, :pswitch_data_d

    if-nez v4, :cond_9c

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_9c
    invoke-interface {v0, v2, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_29

    :pswitch_74
    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v5

    if-eqz v5, :cond_98

    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    iput-wide v5, v3, Lio/sentry/profilemeasurements/b;->d:D

    goto :goto_29

    :pswitch_75
    :try_start_2
    invoke-interface {v0}, Lio/sentry/o1;->v()Ljava/lang/Double;

    move-result-object v5
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2c

    :catch_2
    invoke-interface/range {p1 .. p2}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v5

    if-eqz v5, :cond_9d

    invoke-virtual {v5}, Ljava/util/Date;->getTime()J

    move-result-wide v5

    long-to-double v5, v5

    const-wide v8, 0x408f400000000000L    # 1000.0

    div-double/2addr v5, v8

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    goto :goto_2c

    :cond_9d
    move-object/from16 v5, v22

    :goto_2c
    if-eqz v5, :cond_98

    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    iput-wide v5, v3, Lio/sentry/profilemeasurements/b;->b:D

    goto :goto_29

    :pswitch_76
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_98

    iput-object v5, v3, Lio/sentry/profilemeasurements/b;->c:Ljava/lang/String;

    goto/16 :goto_29

    :cond_9e
    iput-object v4, v3, Lio/sentry/profilemeasurements/b;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v3

    :pswitch_77
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    new-instance v3, Lio/sentry/profilemeasurements/a;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    const-string v5, "unknown"

    invoke-direct {v3, v5, v4}, Lio/sentry/profilemeasurements/a;-><init>(Ljava/lang/String;Ljava/util/AbstractCollection;)V

    move-object/from16 v4, v22

    :cond_9f
    :goto_2d
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v5

    sget-object v6, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v5, v6, :cond_a3

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "values"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_a2

    const-string v6, "unit"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_a1

    if-nez v4, :cond_a0

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :cond_a0
    invoke-interface {v0, v2, v4, v5}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_2d

    :cond_a1
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_9f

    iput-object v5, v3, Lio/sentry/profilemeasurements/a;->b:Ljava/lang/String;

    goto :goto_2d

    :cond_a2
    new-instance v5, Lio/sentry/clientreport/a;

    invoke-direct {v5, v10}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v5}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object v5

    if-eqz v5, :cond_9f

    iput-object v5, v3, Lio/sentry/profilemeasurements/a;->c:Ljava/util/Collection;

    goto :goto_2d

    :cond_a3
    iput-object v4, v3, Lio/sentry/profilemeasurements/a;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    return-object v3

    :pswitch_78
    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v3, v22

    move-object v4, v3

    move-object v5, v4

    move-object v6, v5

    :goto_2e
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v7

    sget-object v8, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v7, v8, :cond_a8

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v8

    sparse-switch v8, :sswitch_data_d

    :goto_2f
    move/from16 v8, v20

    goto :goto_30

    :sswitch_5d
    const-string v8, "category"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_a4

    goto :goto_2f

    :cond_a4
    move/from16 v8, v19

    goto :goto_30

    :sswitch_5e
    const-string v8, "reason"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_a5

    goto :goto_2f

    :cond_a5
    move v8, v14

    goto :goto_30

    :sswitch_5f
    const-string v8, "quantity"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_a6

    goto :goto_2f

    :cond_a6
    move/from16 v8, v21

    :goto_30
    packed-switch v8, :pswitch_data_e

    if-nez v6, :cond_a7

    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    :cond_a7
    invoke-interface {v0, v2, v6, v7}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_2e

    :pswitch_79
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v4

    goto :goto_2e

    :pswitch_7a
    invoke-interface {v0}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object v3

    goto :goto_2e

    :pswitch_7b
    invoke-interface {v0}, Lio/sentry/o1;->N()Ljava/lang/Long;

    move-result-object v5

    goto :goto_2e

    :cond_a8
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v3, :cond_ab

    if-eqz v4, :cond_aa

    if-eqz v5, :cond_a9

    new-instance v0, Lio/sentry/clientreport/e;

    invoke-direct {v0, v3, v4, v5}, Lio/sentry/clientreport/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V

    iput-object v6, v0, Lio/sentry/clientreport/e;->d:Ljava/util/HashMap;

    return-object v0

    :cond_a9
    const-string v0, "quantity"

    invoke-static {v0, v2}, Lio/sentry/clientreport/a;->i(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :cond_aa
    const-string v0, "category"

    invoke-static {v0, v2}, Lio/sentry/clientreport/a;->i(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :cond_ab
    const-string v0, "reason"

    invoke-static {v0, v2}, Lio/sentry/clientreport/a;->i(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :pswitch_7c
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Lio/sentry/o1;->beginObject()V

    move-object/from16 v4, v22

    move-object v5, v4

    :goto_31
    invoke-interface {v0}, Lio/sentry/o1;->peek()Lio/sentry/vendor/gson/stream/b;

    move-result-object v6

    sget-object v7, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    if-ne v6, v7, :cond_af

    invoke-interface {v0}, Lio/sentry/o1;->nextName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v7, "discarded_events"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_ae

    invoke-virtual {v6, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_ad

    if-nez v5, :cond_ac

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    :cond_ac
    invoke-interface {v0, v2, v5, v6}, Lio/sentry/o1;->o(Lio/sentry/ILogger;Ljava/util/AbstractMap;Ljava/lang/String;)V

    goto :goto_31

    :cond_ad
    invoke-interface/range {p1 .. p2}, Lio/sentry/o1;->w(Lio/sentry/ILogger;)Ljava/util/Date;

    move-result-object v4

    goto :goto_31

    :cond_ae
    new-instance v6, Lio/sentry/clientreport/a;

    invoke-direct {v6, v14}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {v0, v2, v6}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_31

    :cond_af
    invoke-interface {v0}, Lio/sentry/o1;->endObject()V

    if-eqz v4, :cond_b1

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_b0

    new-instance v0, Lio/sentry/clientreport/b;

    invoke-direct {v0, v4, v3}, Lio/sentry/clientreport/b;-><init>(Ljava/util/Date;Ljava/util/ArrayList;)V

    iput-object v5, v0, Lio/sentry/clientreport/b;->c:Ljava/util/HashMap;

    return-object v0

    :cond_b0
    const-string v0, "discarded_events"

    invoke-static {v0, v2}, Lio/sentry/clientreport/a;->h(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :cond_b1
    invoke-static {v13, v2}, Lio/sentry/clientreport/a;->h(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/IllegalStateException;

    move-result-object v0

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7c
        :pswitch_78
        :pswitch_77
        :pswitch_73
        :pswitch_72
        :pswitch_71
        :pswitch_70
        :pswitch_66
        :pswitch_65
        :pswitch_64
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_50
        :pswitch_4c
        :pswitch_4b
        :pswitch_3f
        :pswitch_3a
        :pswitch_35
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_28
        :pswitch_1b
        :pswitch_5
        :pswitch_0
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        -0x4b7d7b5a -> :sswitch_3
        -0x3c3e2336 -> :sswitch_2
        0x4a9a630 -> :sswitch_1
        0x10fad5c4 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x61d72af0 -> :sswitch_18
        -0x5607b3ab -> :sswitch_17
        -0x469863f9 -> :sswitch_16
        -0x426465f1 -> :sswitch_15
        -0x41b96f4b -> :sswitch_14
        -0x3fb45994 -> :sswitch_13
        -0x3ebdafe9 -> :sswitch_12
        -0x34e68a68 -> :sswitch_11
        -0x301acbba -> :sswitch_10
        -0x2bcbadf9 -> :sswitch_f
        -0x13af61c8 -> :sswitch_e
        0x32c52b -> :sswitch_d
        0x371e2c -> :sswitch_c
        0x5a72f41 -> :sswitch_b
        0x18731102 -> :sswitch_a
        0x31093c13 -> :sswitch_9
        0x33c92531 -> :sswitch_8
        0x428f6884 -> :sswitch_7
        0x524f73d8 -> :sswitch_6
        0x66211bd2 -> :sswitch_5
        0x6fbd6873 -> :sswitch_4
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        -0x77ea41d0 -> :sswitch_24
        -0x68c5dc65 -> :sswitch_23
        -0x66ca7c04 -> :sswitch_22
        -0x5b03aa87 -> :sswitch_21
        -0x3c1e50da -> :sswitch_20
        -0x3532300e -> :sswitch_1f
        -0x159763c9 -> :sswitch_1e
        0xde1 -> :sswitch_1d
        0x2eefaa -> :sswitch_1c
        0x363419 -> :sswitch_1b
        0x3492916 -> :sswitch_1a
        0x4bb73e55 -> :sswitch_19
    .end sparse-switch

    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
    .end packed-switch

    :sswitch_data_3
    .sparse-switch
        -0x1437619b -> :sswitch_27
        0x337a8b -> :sswitch_26
        0x14f51cd8 -> :sswitch_25
    .end sparse-switch

    :pswitch_data_4
    .packed-switch 0x0
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
    .end packed-switch

    :sswitch_data_4
    .sparse-switch
        -0x5d1dd090 -> :sswitch_2d
        -0x3fb45994 -> :sswitch_2c
        0x368f3a -> :sswitch_2b
        0x6ac9171 -> :sswitch_2a
        0x49056359 -> :sswitch_29
        0x7a8983bd -> :sswitch_28
    .end sparse-switch

    :pswitch_data_5
    .packed-switch 0x0
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
    .end packed-switch

    :sswitch_data_5
    .sparse-switch
        0x337a8b -> :sswitch_31
        0x14f51cd8 -> :sswitch_30
        0x2cc154ed -> :sswitch_2f
        0x58a2451f -> :sswitch_2e
    .end sparse-switch

    :pswitch_data_6
    .packed-switch 0x0
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
    .end packed-switch

    :sswitch_data_6
    .sparse-switch
        0x101b0b70 -> :sswitch_35
        0x297daa03 -> :sswitch_34
        0x423c3392 -> :sswitch_33
        0x423fe58e -> :sswitch_32
    .end sparse-switch

    :pswitch_data_7
    .packed-switch 0x0
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
    .end packed-switch

    :sswitch_data_7
    .sparse-switch
        -0x625d1db0 -> :sswitch_40
        -0x403a2f1f -> :sswitch_3f
        0x188ed -> :sswitch_3e
        0x1c56f -> :sswitch_3d
        0x2eefaa -> :sswitch_3c
        0x6527f10 -> :sswitch_3b
        0x2f676f86 -> :sswitch_3a
        0x38c1428f -> :sswitch_39
        0x4aaf147e -> :sswitch_38
        0x5f165368 -> :sswitch_37
        0x760e4356 -> :sswitch_36
    .end sparse-switch

    :pswitch_data_8
    .packed-switch 0x0
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
    .end packed-switch

    :sswitch_data_8
    .sparse-switch
        -0x3b55067a -> :sswitch_43
        0x38eb0007 -> :sswitch_42
        0x6bfab0bc -> :sswitch_41
    .end sparse-switch

    :pswitch_data_9
    .packed-switch 0x0
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
    .end packed-switch

    :sswitch_data_9
    .sparse-switch
        -0x66ca7c04 -> :sswitch_4d
        -0xffc74f5 -> :sswitch_4c
        0x2eefaa -> :sswitch_4b
        0x331605 -> :sswitch_4a
        0x368f3a -> :sswitch_49
        0x294b573c -> :sswitch_48
        0x3af4e745 -> :sswitch_47
        0x3d83417a -> :sswitch_46
        0x4d50fa38 -> :sswitch_45
        0x7b66b0d0 -> :sswitch_44
    .end sparse-switch

    :pswitch_data_a
    .packed-switch 0x0
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
    .end packed-switch

    :sswitch_data_a
    .sparse-switch
        -0x37b7d90c -> :sswitch_50
        0x2e996b -> :sswitch_4f
        0x58475cf6 -> :sswitch_4e
    .end sparse-switch

    :pswitch_data_b
    .packed-switch 0x0
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
    .end packed-switch

    :sswitch_data_b
    .sparse-switch
        -0x6db5ec18 -> :sswitch_59
        -0x5607b3ab -> :sswitch_58
        -0x55ff6f9b -> :sswitch_57
        -0x43335372 -> :sswitch_56
        0x2dd056 -> :sswitch_55
        0x368f3a -> :sswitch_54
        0x36f3bb -> :sswitch_53
        0x20a6d687 -> :sswitch_52
        0x382360ad -> :sswitch_51
    .end sparse-switch

    :pswitch_data_c
    .packed-switch 0x0
        :pswitch_6f
        :pswitch_6e
        :pswitch_6d
        :pswitch_6c
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
        :pswitch_68
        :pswitch_67
    .end packed-switch

    :sswitch_data_c
    .sparse-switch
        -0x65e390b6 -> :sswitch_5c
        0x3492916 -> :sswitch_5b
        0x6ac9171 -> :sswitch_5a
    .end sparse-switch

    :pswitch_data_d
    .packed-switch 0x0
        :pswitch_76
        :pswitch_75
        :pswitch_74
    .end packed-switch

    :sswitch_data_d
    .sparse-switch
        -0x4c979b75 -> :sswitch_5f
        -0x37ba6dbc -> :sswitch_5e
        0x302bcfe -> :sswitch_5d
    .end sparse-switch

    :pswitch_data_e
    .packed-switch 0x0
        :pswitch_7b
        :pswitch_7a
        :pswitch_79
    .end packed-switch
.end method
