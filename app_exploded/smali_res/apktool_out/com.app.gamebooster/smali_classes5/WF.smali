.class public final LWF;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "LWF;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo-modules-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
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
    .locals 23

    move-object/from16 v1, p0

    const-class v0, Ljava/lang/Object;

    const-string v2, "get"

    const-class v3, Ljava/util/Map;

    const-class v4, Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-class v6, LWF;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, ".ModuleDefinition"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "[ExpoModulesCore] "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v5, LXw;

    const/4 v6, 0x0

    invoke-direct {v5, v1, v6}, LXw;-><init>(Ln11;Z)V

    iget-object v7, v5, LXw;->d:Ljava/util/LinkedHashMap;

    iget-object v8, v5, LXw;->h:Ljava/util/LinkedHashMap;

    const-string v9, "expoModulesCoreVersion"

    new-instance v10, Lxt1;

    invoke-direct {v10, v9}, Lxt1;-><init>(Ljava/lang/String;)V

    new-instance v11, Lr42;

    new-array v12, v6, [Lje;

    sget-object v13, LvI1;->a:Ljava/util/LinkedHashMap;

    sget-object v14, LIF1;->a:LJF1;

    invoke-virtual {v14, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    invoke-virtual {v13, v15}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LuI1;

    if-nez v15, :cond_0

    new-instance v15, LuI1;

    invoke-virtual {v14, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-direct {v15, v6}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v14, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-interface {v13, v6, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_4

    :cond_0
    :goto_0
    new-instance v6, LOF1;

    move-object/from16 v16, v5

    const/16 v5, 0x1c

    invoke-direct {v6, v5}, LOF1;-><init>(I)V

    invoke-direct {v11, v2, v12, v15, v6}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    iput-object v11, v10, Lxt1;->b:Lr42;

    invoke-interface {v8, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "cacheDir"

    new-instance v6, Lxt1;

    invoke-direct {v6, v5}, Lxt1;-><init>(Ljava/lang/String;)V

    new-instance v9, Lr42;

    const/4 v10, 0x0

    new-array v11, v10, [Lje;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-virtual {v13, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LuI1;

    if-nez v10, :cond_1

    new-instance v10, LuI1;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v10, v12}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-interface {v13, v12, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    new-instance v12, LTF;

    const/4 v15, 0x2

    invoke-direct {v12, v1, v15}, LTF;-><init>(LWF;I)V

    invoke-direct {v9, v2, v11, v10, v12}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    iput-object v9, v6, Lxt1;->b:Lr42;

    invoke-interface {v8, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "documentsDir"

    new-instance v6, Lxt1;

    invoke-direct {v6, v5}, Lxt1;-><init>(Ljava/lang/String;)V

    new-instance v9, Lr42;

    const/4 v10, 0x0

    new-array v11, v10, [Lje;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-virtual {v13, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LuI1;

    if-nez v10, :cond_2

    new-instance v10, LuI1;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v10, v12}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-interface {v13, v12, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    new-instance v12, LTF;

    const/4 v15, 0x3

    invoke-direct {v12, v1, v15}, LTF;-><init>(LWF;I)V

    invoke-direct {v9, v2, v11, v10, v12}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    iput-object v9, v6, Lxt1;->b:Lr42;

    invoke-interface {v8, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "uuidv4"

    new-instance v5, Lr42;

    const/4 v10, 0x0

    new-array v6, v10, [Lje;

    invoke-virtual {v14, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    invoke-virtual {v13, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LuI1;

    if-nez v8, :cond_3

    new-instance v8, LuI1;

    invoke-virtual {v14, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-direct {v8, v9}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v14, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v13, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    new-instance v0, LOF1;

    const/16 v9, 0x1b

    invoke-direct {v0, v9}, LOF1;-><init>(I)V

    invoke-direct {v5, v2, v6, v8, v0}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v7, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "uuidv5"

    new-instance v2, Lr42;

    sget-object v5, Lme;->a:LGV0;

    new-instance v5, Lkotlin/Pair;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v5, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v6, Lme;->a:LGV0;

    invoke-virtual {v6, v5}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lje;

    const/4 v9, 0x0

    if-nez v5, :cond_4

    sget-object v5, Lhh;->r:Lhh;

    new-instance v10, Lje;

    new-instance v11, LqL0;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    const/4 v15, 0x0

    invoke-direct {v11, v12, v15, v5}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v10, v11, v9}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v5, v10

    :cond_4
    new-instance v10, Lkotlin/Pair;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v11

    invoke-direct {v10, v11, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v6, v10}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lje;

    if-nez v10, :cond_5

    sget-object v10, Lhh;->s:Lhh;

    new-instance v11, Lje;

    new-instance v12, LqL0;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    const/4 v9, 0x0

    invoke-direct {v12, v15, v9, v10}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v9, 0x0

    invoke-direct {v11, v12, v9}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v10, v11

    :cond_5
    filled-new-array {v5, v10}, [Lje;

    move-result-object v5

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-virtual {v13, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LuI1;

    if-nez v9, :cond_6

    new-instance v9, LuI1;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v9, v10}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-interface {v13, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    new-instance v10, LOF1;

    const/16 v11, 0x1a

    invoke-direct {v10, v11}, LOF1;-><init>(I)V

    invoke-direct {v2, v0, v5, v9, v10}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v7, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "getViewConfig"

    new-instance v2, Lr42;

    new-instance v5, Lkotlin/Pair;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-direct {v5, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v6, v5}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lje;

    if-nez v5, :cond_7

    sget-object v5, Lhh;->t:Lhh;

    new-instance v9, Lje;

    new-instance v10, LqL0;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v11

    const/4 v15, 0x0

    invoke-direct {v10, v11, v15, v5}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v5, 0x0

    invoke-direct {v9, v10, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v5, v9

    :cond_7
    new-instance v9, Lkotlin/Pair;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v6, v9}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lje;

    const/4 v10, 0x1

    if-nez v9, :cond_8

    sget-object v9, Lhh;->u:Lhh;

    new-instance v11, Lje;

    new-instance v12, LqL0;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    invoke-direct {v12, v15, v10, v9}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v9, 0x0

    invoke-direct {v11, v12, v9}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v9, v11

    :cond_8
    filled-new-array {v5, v9}, [Lje;

    move-result-object v5

    invoke-virtual {v14, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-virtual {v13, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LuI1;

    if-nez v9, :cond_9

    new-instance v9, LuI1;

    invoke-virtual {v14, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v11

    invoke-direct {v9, v11}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v14, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-interface {v13, v3, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    new-instance v3, LTF;

    invoke-direct {v3, v1, v10}, LTF;-><init>(LWF;I)V

    invoke-direct {v2, v0, v5, v9, v3}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v7, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "reloadAppAsync"

    const-class v2, Lkt1;

    invoke-virtual {v4, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a

    new-instance v2, LIi;

    const/4 v10, 0x0

    new-array v3, v10, [Lje;

    new-instance v4, Lgh;

    const/4 v5, 0x2

    invoke-direct {v4, v1, v5}, Lgh;-><init>(Ln11;I)V

    invoke-direct {v2, v0, v3, v4}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    :goto_1
    move-object/from16 v3, v16

    goto/16 :goto_3

    :cond_a
    new-instance v2, Lkotlin/Pair;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-direct {v2, v3, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v6, v2}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lje;

    if-nez v2, :cond_b

    sget-object v2, Lhh;->q:Lhh;

    new-instance v3, Lje;

    new-instance v5, LqL0;

    invoke-virtual {v14, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    const/4 v10, 0x0

    invoke-direct {v5, v6, v10, v2}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v9, 0x0

    invoke-direct {v3, v5, v9}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v2, v3

    :cond_b
    filled-new-array {v2}, [Lje;

    move-result-object v19

    new-instance v2, LTF;

    const/4 v10, 0x0

    invoke-direct {v2, v1, v10}, LTF;-><init>(LWF;I)V

    const-class v3, LTi2;

    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_c

    new-instance v17, Lmp;

    const/16 v21, 0x0

    const/16 v22, 0x3

    move-object/from16 v18, v0

    move-object/from16 v20, v2

    invoke-direct/range {v17 .. v22}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_2
    move-object/from16 v2, v17

    move-object/from16 v0, v18

    goto :goto_1

    :cond_c
    move-object/from16 v18, v0

    move-object/from16 v20, v2

    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v17, Lmp;

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-direct/range {v17 .. v22}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_d
    sget-object v0, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    new-instance v17, Lmp;

    const/16 v21, 0x0

    const/16 v22, 0x1

    invoke-direct/range {v17 .. v22}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_e
    sget-object v0, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    new-instance v17, Lmp;

    const/16 v21, 0x0

    const/16 v22, 0x2

    invoke-direct/range {v17 .. v22}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_f
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    new-instance v17, Lmp;

    const/16 v21, 0x0

    const/16 v22, 0x4

    invoke-direct/range {v17 .. v22}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v18

    move-object/from16 v2, v17

    goto/16 :goto_1

    :cond_10
    move-object/from16 v0, v18

    move-object/from16 v2, v19

    move-object/from16 v3, v20

    new-instance v4, LIi;

    invoke-direct {v4, v0, v2, v3}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object v2, v4

    goto/16 :goto_1

    :goto_3
    iget-object v4, v3, LXw;->f:Ljava/util/LinkedHashMap;

    invoke-interface {v4, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method
