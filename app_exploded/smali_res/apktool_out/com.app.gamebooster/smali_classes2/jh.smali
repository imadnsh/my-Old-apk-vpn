.class public final Ljh;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Ljh;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo-application_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ln11;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lq11;
    .locals 25

    move-object/from16 v1, p0

    const-class v0, Ljava/lang/Double;

    const-class v2, Lkt1;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-class v4, Ljh;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ".ModuleDefinition"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "[ExpoModulesCore] "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v3, LXw;

    const/4 v4, 0x0

    invoke-direct {v3, v1, v4}, LXw;-><init>(Ln11;Z)V

    iget-object v5, v3, LXw;->f:Ljava/util/LinkedHashMap;

    iget-object v6, v3, LXw;->i:Ljava/util/LinkedHashMap;

    const-string v7, "ExpoApplication"

    iput-object v7, v3, LXw;->k:Ljava/lang/String;

    const-string v7, "applicationName"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, Lih;

    invoke-direct {v9, v1, v4}, Lih;-><init>(Ljh;I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "applicationId"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, Lih;

    const/4 v10, 0x1

    invoke-direct {v9, v1, v10}, Lih;-><init>(Ljh;I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "nativeApplicationVersion"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, Lih;

    const/4 v11, 0x2

    invoke-direct {v9, v1, v11}, Lih;-><init>(Ljh;I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "nativeBuildVersion"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, Lih;

    const/4 v12, 0x3

    invoke-direct {v9, v1, v12}, Lih;-><init>(Ljh;I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "androidId"

    new-instance v8, LJD;

    invoke-direct {v8, v7}, LJD;-><init>(Ljava/lang/String;)V

    new-instance v9, Lih;

    const/4 v12, 0x4

    invoke-direct {v9, v1, v12}, Lih;-><init>(Ljh;I)V

    iput-object v9, v8, LJD;->b:Lte0;

    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v14, "getInstallationTimeAsync"

    new-array v15, v4, [Lje;

    new-instance v6, Lfh;

    invoke-direct {v6, v1, v4}, Lfh;-><init>(Ljh;I)V

    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    invoke-virtual {v0, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-class v9, Ljava/lang/String;

    sget-object v12, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    sget-object v13, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    sget-object v11, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-eqz v8, :cond_0

    move-object v8, v13

    :try_start_1
    new-instance v13, Lmp;

    const/16 v17, 0x0

    const/16 v18, 0x3

    move-object/from16 v16, v6

    invoke-direct/range {v13 .. v18}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_5

    :cond_0
    move-object/from16 v16, v6

    move-object v8, v13

    invoke-virtual {v0, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    new-instance v13, Lmp;

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-direct/range {v13 .. v18}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    new-instance v13, Lmp;

    const/16 v17, 0x0

    const/16 v18, 0x1

    invoke-direct/range {v13 .. v18}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_2
    invoke-virtual {v0, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    new-instance v13, Lmp;

    const/16 v17, 0x0

    const/16 v18, 0x2

    invoke-direct/range {v13 .. v18}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_3
    invoke-virtual {v0, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    new-instance v13, Lmp;

    const/16 v17, 0x0

    const/16 v18, 0x4

    invoke-direct/range {v13 .. v18}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_4
    move-object/from16 v6, v16

    new-instance v13, LIi;

    invoke-direct {v13, v14, v15, v6}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_0
    invoke-interface {v5, v14, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v20, "getLastUpdateTimeAsync"

    new-array v6, v4, [Lje;

    new-instance v13, Lfh;

    invoke-direct {v13, v1, v10}, Lfh;-><init>(Ljh;I)V

    invoke-virtual {v0, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_5

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x3

    move-object/from16 v21, v6

    move-object/from16 v22, v13

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_1
    move-object/from16 v13, v19

    move-object/from16 v0, v20

    goto :goto_2

    :cond_5
    move-object/from16 v21, v6

    move-object/from16 v22, v13

    invoke-virtual {v0, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_6
    invoke-virtual {v0, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x1

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_7
    invoke-virtual {v0, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x2

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_8
    invoke-virtual {v0, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x4

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v20

    move-object/from16 v13, v19

    goto :goto_2

    :cond_9
    move-object/from16 v0, v20

    move-object/from16 v6, v21

    move-object/from16 v10, v22

    new-instance v13, LIi;

    invoke-direct {v13, v0, v6, v10}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_2
    invoke-interface {v5, v0, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "getInstallReferrerAsync"

    invoke-virtual {v2, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_a

    new-instance v2, LIi;

    new-array v6, v4, [Lje;

    new-instance v7, Lgh;

    invoke-direct {v7, v1, v4}, Lgh;-><init>(Ln11;I)V

    invoke-direct {v2, v0, v6, v7}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    goto/16 :goto_4

    :cond_a
    sget-object v6, Lme;->a:LGV0;

    new-instance v6, Lkotlin/Pair;

    sget-object v10, LIF1;->a:LJF1;

    invoke-virtual {v10, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v6, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v13, Lme;->a:LGV0;

    invoke-virtual {v13, v6}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lje;

    if-nez v6, :cond_b

    sget-object v6, Lhh;->b:Lhh;

    new-instance v13, Lje;

    new-instance v14, LqL0;

    invoke-virtual {v10, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-direct {v14, v2, v4, v6}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v2, 0x0

    invoke-direct {v13, v14, v2}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v6, v13

    :cond_b
    filled-new-array {v6}, [Lje;

    move-result-object v21

    new-instance v2, Lfh;

    const/4 v4, 0x2

    invoke-direct {v2, v1, v4}, Lfh;-><init>(Ljh;I)V

    const-class v4, LTi2;

    invoke-virtual {v4, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_c

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x3

    move-object/from16 v20, v0

    move-object/from16 v22, v2

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_3
    move-object/from16 v2, v19

    move-object/from16 v0, v20

    goto :goto_4

    :cond_c
    move-object/from16 v20, v0

    move-object/from16 v22, v2

    invoke-virtual {v4, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_3

    :cond_d
    invoke-virtual {v4, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x1

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_3

    :cond_e
    invoke-virtual {v4, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x2

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_3

    :cond_f
    invoke-virtual {v4, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x4

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v20

    move-object/from16 v2, v19

    goto :goto_4

    :cond_10
    move-object/from16 v0, v20

    move-object/from16 v2, v21

    move-object/from16 v4, v22

    new-instance v6, LIi;

    invoke-direct {v6, v0, v2, v4}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object v2, v6

    :goto_4
    invoke-interface {v5, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.method public final d()Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 1

    invoke-virtual {p0}, Ln11;->b()Lhg;

    move-result-object v0

    invoke-virtual {v0}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Lexpo/modules/kotlin/exception/Exceptions$ReactContextLost;

    invoke-direct {v0}, Lexpo/modules/kotlin/exception/Exceptions$ReactContextLost;-><init>()V

    throw v0
.end method
