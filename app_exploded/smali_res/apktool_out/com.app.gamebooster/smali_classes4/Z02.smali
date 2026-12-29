.class public final LZ02;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "LZ02;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo-store-review_release"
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
    .locals 22

    move-object/from16 v1, p0

    const-class v0, Lkt1;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-class v3, LZ02;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ".ModuleDefinition"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "[ExpoModulesCore] "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v2, LXw;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, LXw;-><init>(Ln11;Z)V

    iget-object v4, v2, LXw;->f:Ljava/util/LinkedHashMap;

    const-string v5, "ExpoStoreReview"

    iput-object v5, v2, LXw;->k:Ljava/lang/String;

    const-string v7, "isAvailableAsync"

    new-array v8, v3, [Lje;

    new-instance v9, LY02;

    invoke-direct {v9, v1, v3}, LY02;-><init>(LZ02;I)V

    const-class v5, Ljava/lang/Boolean;

    sget-object v12, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    invoke-virtual {v5, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-class v13, Ljava/lang/String;

    sget-object v14, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    sget-object v15, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    sget-object v10, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-eqz v6, :cond_0

    :try_start_1
    new-instance v6, Lmp;

    move-object v5, v10

    const/4 v10, 0x0

    const/4 v11, 0x3

    invoke-direct/range {v6 .. v11}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_4

    :cond_0
    move-object v6, v10

    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1

    move-object v10, v6

    new-instance v6, Lmp;

    move-object v5, v10

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_1
    invoke-virtual {v5, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2

    move-object v10, v6

    new-instance v6, Lmp;

    move-object v5, v10

    const/4 v10, 0x0

    const/4 v11, 0x1

    invoke-direct/range {v6 .. v11}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_2
    invoke-virtual {v5, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3

    move-object v10, v6

    new-instance v6, Lmp;

    move-object v5, v10

    const/4 v10, 0x0

    const/4 v11, 0x2

    invoke-direct/range {v6 .. v11}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_3
    invoke-virtual {v5, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    move-object v5, v6

    new-instance v6, Lmp;

    const/4 v10, 0x0

    const/4 v11, 0x4

    invoke-direct/range {v6 .. v11}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_4
    move-object v5, v6

    new-instance v6, LIi;

    invoke-direct {v6, v7, v8, v9}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_0
    invoke-interface {v4, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v6, "requestReview"

    invoke-virtual {v0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    new-instance v0, LIi;

    new-array v3, v3, [Lje;

    new-instance v5, Lgh;

    const/4 v7, 0x7

    invoke-direct {v5, v1, v7}, Lgh;-><init>(Ln11;I)V

    invoke-direct {v0, v6, v3, v5}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    move-object v3, v0

    move-object v0, v6

    goto/16 :goto_3

    :cond_5
    sget-object v7, Lme;->a:LGV0;

    new-instance v7, Lkotlin/Pair;

    sget-object v8, LIF1;->a:LJF1;

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v7, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v9, Lme;->a:LGV0;

    invoke-virtual {v9, v7}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lje;

    if-nez v7, :cond_6

    sget-object v7, Lh61;->s:Lh61;

    new-instance v9, Lje;

    new-instance v10, LqL0;

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-direct {v10, v0, v3, v7}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v0, 0x0

    invoke-direct {v9, v10, v0}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v7, v9

    :cond_6
    filled-new-array {v7}, [Lje;

    move-result-object v18

    new-instance v0, LY02;

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, LY02;-><init>(LZ02;I)V

    const-class v3, LTi2;

    invoke-virtual {v3, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7

    new-instance v16, Lmp;

    const/16 v20, 0x0

    const/16 v21, 0x3

    move-object/from16 v19, v0

    move-object/from16 v17, v6

    invoke-direct/range {v16 .. v21}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_1
    move-object/from16 v0, v17

    goto :goto_2

    :cond_7
    move-object/from16 v19, v0

    move-object/from16 v17, v6

    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v16, Lmp;

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-direct/range {v16 .. v21}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_8
    invoke-virtual {v3, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    new-instance v16, Lmp;

    const/16 v20, 0x0

    const/16 v21, 0x1

    invoke-direct/range {v16 .. v21}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_9
    invoke-virtual {v3, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    new-instance v16, Lmp;

    const/16 v20, 0x0

    const/16 v21, 0x2

    invoke-direct/range {v16 .. v21}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_a
    invoke-virtual {v3, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    new-instance v16, Lmp;

    const/16 v20, 0x0

    const/16 v21, 0x4

    invoke-direct/range {v16 .. v21}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v17

    goto :goto_2

    :cond_b
    move-object/from16 v0, v17

    move-object/from16 v3, v18

    move-object/from16 v5, v19

    new-instance v6, LIi;

    invoke-direct {v6, v0, v3, v5}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v16, v6

    :goto_2
    move-object/from16 v3, v16

    :goto_3
    invoke-interface {v4, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v2}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method
