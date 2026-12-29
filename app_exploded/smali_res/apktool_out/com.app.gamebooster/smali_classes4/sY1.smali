.class public final LsY1;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "LsY1;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo-splash-screen_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public c:Z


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

    const-class v0, Lexpo/modules/splashscreen/SplashScreenOptions;

    const-class v2, Ljava/lang/Object;

    const-class v3, LZA0;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-class v5, LsY1;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ".ModuleDefinition"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "[ExpoModulesCore] "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v4, LXw;

    const/4 v5, 0x0

    invoke-direct {v4, v1, v5}, LXw;-><init>(Ln11;Z)V

    iget-object v6, v4, LXw;->d:Ljava/util/LinkedHashMap;

    iget-object v7, v4, LXw;->f:Ljava/util/LinkedHashMap;

    const-string v8, "ExpoSplashScreen"

    iput-object v8, v4, LXw;->k:Ljava/lang/String;

    const-string v10, "preventAutoHideAsync"

    new-array v11, v5, [Lje;

    new-instance v12, LrY1;

    invoke-direct {v12, v1, v5}, LrY1;-><init>(LsY1;I)V

    const-class v8, Ljava/lang/Boolean;

    sget-object v15, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    invoke-virtual {v8, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-class v13, Ljava/lang/String;

    sget-object v14, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    sget-object v5, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    move-object/from16 v16, v13

    sget-object v13, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-eqz v9, :cond_0

    :try_start_1
    new-instance v9, Lmp;

    move-object v8, v13

    const/4 v13, 0x0

    move-object/from16 v17, v14

    const/4 v14, 0x3

    invoke-direct/range {v9 .. v14}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_0
    move-object/from16 v24, v17

    move-object/from16 v17, v2

    move-object v2, v8

    move-object/from16 v8, v16

    move-object/from16 v16, v4

    move-object/from16 v4, v24

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_4

    :cond_0
    move-object v9, v13

    move-object/from16 v17, v14

    invoke-virtual {v8, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_1

    move-object v13, v9

    new-instance v9, Lmp;

    move-object v8, v13

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v9 .. v14}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_1
    invoke-virtual {v8, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_2

    move-object v13, v9

    new-instance v9, Lmp;

    move-object v8, v13

    const/4 v13, 0x0

    const/4 v14, 0x1

    invoke-direct/range {v9 .. v14}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_2
    move-object v13, v9

    move-object/from16 v9, v17

    invoke-virtual {v8, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_3

    move-object/from16 v17, v9

    new-instance v9, Lmp;

    move-object v8, v13

    const/4 v13, 0x0

    const/4 v14, 0x2

    invoke-direct/range {v9 .. v14}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_0

    :cond_3
    move-object/from16 v17, v9

    move-object/from16 v9, v16

    invoke-virtual {v8, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    move-object/from16 v16, v9

    new-instance v9, Lmp;

    move-object v8, v13

    const/4 v13, 0x0

    const/4 v14, 0x4

    move-object/from16 v24, v17

    move-object/from16 v17, v2

    move-object v2, v8

    move-object/from16 v8, v16

    move-object/from16 v16, v4

    move-object/from16 v4, v24

    invoke-direct/range {v9 .. v14}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_4
    move-object/from16 v16, v4

    move-object v8, v9

    move-object/from16 v4, v17

    move-object/from16 v17, v2

    move-object v2, v13

    new-instance v9, LIi;

    invoke-direct {v9, v10, v11, v12}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_1
    invoke-interface {v7, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v19, "internalPreventAutoHideAsync"

    const/4 v9, 0x0

    new-array v10, v9, [Lje;

    new-instance v9, LMH;

    const/16 v11, 0x16

    invoke-direct {v9, v11}, LMH;-><init>(I)V

    const-class v11, LTi2;

    invoke-virtual {v11, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_5

    new-instance v18, Lmp;

    const/16 v22, 0x0

    const/16 v23, 0x3

    move-object/from16 v21, v9

    move-object/from16 v20, v10

    invoke-direct/range {v18 .. v23}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_2
    move-object/from16 v8, v18

    move-object/from16 v2, v19

    goto :goto_3

    :cond_5
    move-object/from16 v21, v9

    move-object/from16 v20, v10

    invoke-virtual {v11, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    new-instance v18, Lmp;

    const/16 v22, 0x0

    const/16 v23, 0x0

    invoke-direct/range {v18 .. v23}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_6
    invoke-virtual {v11, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    new-instance v18, Lmp;

    const/16 v22, 0x0

    const/16 v23, 0x1

    invoke-direct/range {v18 .. v23}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_7
    invoke-virtual {v11, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    new-instance v18, Lmp;

    const/16 v22, 0x0

    const/16 v23, 0x2

    invoke-direct/range {v18 .. v23}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_8
    invoke-virtual {v11, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9

    new-instance v18, Lmp;

    const/16 v22, 0x0

    const/16 v23, 0x4

    invoke-direct/range {v18 .. v23}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v2, v19

    move-object/from16 v8, v18

    goto :goto_3

    :cond_9
    move-object/from16 v2, v19

    move-object/from16 v4, v20

    move-object/from16 v5, v21

    new-instance v8, LIi;

    invoke-direct {v8, v2, v4, v5}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_3
    invoke-interface {v7, v2, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "setOptions"

    new-instance v4, Lr42;

    sget-object v5, Lme;->a:LGV0;

    new-instance v5, Lkotlin/Pair;

    sget-object v8, LIF1;->a:LJF1;

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v5, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v9, Lme;->a:LGV0;

    invoke-virtual {v9, v5}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lje;

    if-nez v5, :cond_a

    sget-object v5, Lh61;->r:Lh61;

    new-instance v9, Lje;

    new-instance v10, LqL0;

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    const/4 v11, 0x0

    invoke-direct {v10, v0, v11, v5}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v0, 0x0

    invoke-direct {v9, v10, v0}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v5, v9

    :cond_a
    filled-new-array {v5}, [Lje;

    move-result-object v0

    sget-object v5, LvI1;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v8, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-virtual {v5, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LuI1;

    if-nez v9, :cond_b

    new-instance v9, LuI1;

    invoke-virtual {v8, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v9, v10}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v8, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-interface {v5, v3, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    new-instance v3, LrY1;

    const/4 v10, 0x2

    invoke-direct {v3, v1, v10}, LrY1;-><init>(LsY1;I)V

    invoke-direct {v4, v2, v0, v9, v3}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v6, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "hide"

    new-instance v2, Lr42;

    const/4 v9, 0x0

    new-array v3, v9, [Lje;

    move-object/from16 v4, v17

    invoke-virtual {v8, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-virtual {v5, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LuI1;

    if-nez v9, :cond_c

    new-instance v9, LuI1;

    invoke-virtual {v8, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v9, v10}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v8, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-interface {v5, v4, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    new-instance v4, LMH;

    const/16 v5, 0x18

    invoke-direct {v4, v5}, LMH;-><init>(I)V

    invoke-direct {v2, v0, v3, v9, v4}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v6, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "hideAsync"

    const/4 v9, 0x0

    new-array v2, v9, [Lje;

    new-instance v3, LMH;

    const/16 v4, 0x17

    invoke-direct {v3, v4}, LMH;-><init>(I)V

    new-instance v4, LIi;

    invoke-direct {v4, v0, v2, v3}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v7, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "internalMaybeHideAsync"

    const/4 v9, 0x0

    new-array v2, v9, [Lje;

    new-instance v3, LrY1;

    const/4 v4, 0x1

    invoke-direct {v3, v1, v4}, LrY1;-><init>(LsY1;I)V

    new-instance v4, LIi;

    invoke-direct {v4, v0, v2, v3}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v7, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v0, v16

    iget-object v2, v0, LXw;->o:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashMap;

    sget-object v3, LA20;->b:LA20;

    new-instance v4, LWm;

    new-instance v5, LaT;

    const/4 v6, 0x7

    invoke-direct {v5, v6}, LaT;-><init>(I)V

    invoke-direct {v4, v3, v5}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method
