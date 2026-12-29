.class public final Lor2;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lor2;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo-web-browser_release"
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
.field public c:LOw2;

.field public d:LJI;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ln11;-><init>()V

    return-void
.end method

.method public static final d(Lor2;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-nez p1, :cond_1

    invoke-virtual {p0}, Lor2;->f()LOw2;

    move-result-object p0

    invoke-virtual {p0}, LOw2;->n()Ljava/util/ArrayList;

    move-result-object p1

    iget-object p0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast p0, Lhg;

    invoke-virtual {p0}, Lhg;->c()Landroid/app/Activity;

    move-result-object p0

    const/4 v1, 0x0

    invoke-static {p0, p1, v1}, LGI;->b(Landroid/content/Context;Ljava/util/List;Z)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Lexpo/modules/core/errors/CurrentActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lexpo/modules/webbrowser/PackageManagerNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    new-instance p0, Lexpo/modules/webbrowser/NoPreferredPackageFound;

    invoke-direct {p0}, Lexpo/modules/webbrowser/NoPreferredPackageFound;-><init>()V

    throw p0

    :catch_1
    new-instance p0, Lexpo/modules/webbrowser/NoPreferredPackageFound;

    invoke-direct {p0}, Lexpo/modules/webbrowser/NoPreferredPackageFound;-><init>()V

    throw p0

    :cond_1
    :goto_1
    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p0

    if-lez p0, :cond_2

    move-object v0, p1

    :cond_2
    if-eqz v0, :cond_3

    return-object v0

    :cond_3
    new-instance p0, Lexpo/modules/webbrowser/NoPreferredPackageFound;

    invoke-direct {p0}, Lexpo/modules/webbrowser/NoPreferredPackageFound;-><init>()V

    throw p0
.end method


# virtual methods
.method public final a()Lq11;
    .locals 27

    move-object/from16 v1, p0

    const-class v0, Lexpo/modules/webbrowser/OpenBrowserOptions;

    const-class v2, Lkt1;

    const-class v3, Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-class v5, Lor2;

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

    iget-object v6, v4, LXw;->f:Ljava/util/LinkedHashMap;

    iget-object v7, v4, LXw;->o:Ljava/lang/Object;

    check-cast v7, Ljava/util/LinkedHashMap;

    const-string v8, "ExpoWebBrowser"

    iput-object v8, v4, LXw;->k:Ljava/lang/String;

    sget-object v8, LA20;->a:LA20;

    new-instance v9, LWm;

    new-instance v10, Lnr2;

    const/4 v11, 0x1

    invoke-direct {v10, v1, v11}, Lnr2;-><init>(Lor2;I)V

    invoke-direct {v9, v8, v10}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v7, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v8, LA20;->e:LA20;

    new-instance v9, LWm;

    new-instance v10, Lnr2;

    invoke-direct {v10, v1, v5}, Lnr2;-><init>(Lor2;I)V

    invoke-direct {v9, v8, v10}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v7, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v13, "warmUpAsync"

    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    sget-object v10, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    sget-object v12, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const-class v14, Landroid/os/Bundle;

    if-eqz v7, :cond_0

    :try_start_1
    new-instance v7, LIi;

    new-array v15, v5, [Lje;

    new-instance v11, Lmr2;

    invoke-direct {v11, v1, v5}, Lmr2;-><init>(Lor2;I)V

    invoke-direct {v7, v13, v15, v11}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    move-object v5, v12

    move-object v12, v7

    move-object v7, v5

    move-object/from16 v18, v4

    move-object v4, v14

    const/4 v5, 0x0

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_d

    :cond_0
    sget-object v7, Lme;->a:LGV0;

    new-instance v7, Lkotlin/Pair;

    sget-object v11, LIF1;->a:LJF1;

    invoke-virtual {v11, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v7, v15, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v5, Lme;->a:LGV0;

    invoke-virtual {v5, v7}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lje;

    if-nez v5, :cond_1

    sget-object v5, Lh61;->v:Lh61;

    new-instance v7, Lje;

    new-instance v15, LqL0;

    invoke-virtual {v11, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v11

    move-object/from16 v18, v4

    const/4 v4, 0x1

    invoke-direct {v15, v11, v4, v5}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v4, 0x0

    invoke-direct {v7, v15, v4}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v5, v7

    goto :goto_0

    :cond_1
    move-object/from16 v18, v4

    const/4 v4, 0x0

    :goto_0
    filled-new-array {v5}, [Lje;

    move-result-object v5

    new-instance v15, Llr2;

    const/4 v7, 0x2

    invoke-direct {v15, v1, v7}, Llr2;-><init>(Lor2;I)V

    invoke-virtual {v14, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    move-object v7, v12

    new-instance v12, Lmp;

    const/16 v16, 0x0

    const/16 v17, 0x3

    move-object/from16 v26, v5

    move-object v5, v4

    move-object v4, v14

    move-object/from16 v14, v26

    invoke-direct/range {v12 .. v17}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_2
    move-object v7, v5

    move-object v5, v4

    move-object v4, v14

    move-object v14, v7

    move-object v7, v12

    invoke-virtual {v4, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_3

    new-instance v12, Lmp;

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-direct/range {v12 .. v17}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_3
    invoke-virtual {v4, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4

    new-instance v12, Lmp;

    const/16 v16, 0x0

    const/16 v17, 0x1

    invoke-direct/range {v12 .. v17}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_4
    invoke-virtual {v4, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_5

    new-instance v12, Lmp;

    const/16 v16, 0x0

    const/16 v17, 0x2

    invoke-direct/range {v12 .. v17}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_5
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_6

    new-instance v12, Lmp;

    const/16 v16, 0x0

    const/16 v17, 0x4

    invoke-direct/range {v12 .. v17}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_6
    new-instance v11, LIi;

    invoke-direct {v11, v13, v14, v15}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object v12, v11

    :goto_1
    invoke-interface {v6, v13, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v11, "coolDownAsync"

    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    new-instance v2, LIi;

    const/4 v12, 0x0

    new-array v13, v12, [Lje;

    new-instance v12, Lmr2;

    const/4 v14, 0x1

    invoke-direct {v12, v1, v14}, Lmr2;-><init>(Lor2;I)V

    invoke-direct {v2, v11, v13, v12}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v26, v11

    move-object v11, v2

    move-object/from16 v2, v26

    goto/16 :goto_4

    :cond_7
    sget-object v2, Lme;->a:LGV0;

    new-instance v2, Lkotlin/Pair;

    sget-object v12, LIF1;->a:LJF1;

    invoke-virtual {v12, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v2, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v13, Lme;->a:LGV0;

    invoke-virtual {v13, v2}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lje;

    if-nez v2, :cond_8

    sget-object v2, Lh61;->w:Lh61;

    new-instance v13, Lje;

    new-instance v14, LqL0;

    invoke-virtual {v12, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    const/4 v15, 0x1

    invoke-direct {v14, v12, v15, v2}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v13, v14, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v2, v13

    :cond_8
    filled-new-array {v2}, [Lje;

    move-result-object v21

    new-instance v2, Llr2;

    const/4 v12, 0x3

    invoke-direct {v2, v1, v12}, Llr2;-><init>(Lor2;I)V

    invoke-virtual {v4, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_9

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x3

    move-object/from16 v22, v2

    move-object/from16 v20, v11

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_2
    move-object/from16 v2, v20

    goto :goto_3

    :cond_9
    move-object/from16 v22, v2

    move-object/from16 v20, v11

    invoke-virtual {v4, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_a
    invoke-virtual {v4, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_b

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x1

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_b
    invoke-virtual {v4, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x2

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_2

    :cond_c
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x4

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v2, v20

    goto :goto_3

    :cond_d
    move-object/from16 v2, v20

    move-object/from16 v11, v21

    move-object/from16 v12, v22

    new-instance v13, LIi;

    invoke-direct {v13, v2, v11, v12}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v19, v13

    :goto_3
    move-object/from16 v11, v19

    :goto_4
    invoke-interface {v6, v2, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v13, "mayInitWithUrlAsync"

    sget-object v2, Lme;->a:LGV0;

    new-instance v2, Lkotlin/Pair;

    sget-object v11, LIF1;->a:LJF1;

    invoke-virtual {v11, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v2, v12, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v12, Lme;->a:LGV0;

    invoke-virtual {v12, v2}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lje;

    if-nez v2, :cond_e

    sget-object v2, Lh61;->x:Lh61;

    new-instance v15, Lje;

    new-instance v5, LqL0;

    move-object/from16 v16, v13

    invoke-virtual {v11, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    move-object/from16 v17, v14

    const/4 v14, 0x0

    invoke-direct {v5, v13, v14, v2}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v2, 0x0

    invoke-direct {v15, v5, v2}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v2, v15

    goto :goto_5

    :cond_e
    move-object/from16 v16, v13

    move-object/from16 v17, v14

    :goto_5
    new-instance v5, Lkotlin/Pair;

    invoke-virtual {v11, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v5, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v12, v5}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lje;

    if-nez v5, :cond_f

    sget-object v5, Lh61;->y:Lh61;

    new-instance v13, Lje;

    new-instance v14, LqL0;

    invoke-virtual {v11, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    move-object/from16 v20, v12

    const/4 v12, 0x1

    invoke-direct {v14, v15, v12, v5}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v5, 0x0

    invoke-direct {v13, v14, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v5, v13

    goto :goto_6

    :cond_f
    move-object/from16 v20, v12

    :goto_6
    filled-new-array {v2, v5}, [Lje;

    move-result-object v14

    new-instance v15, Llr2;

    const/4 v2, 0x4

    invoke-direct {v15, v1, v2}, Llr2;-><init>(Lor2;I)V

    invoke-virtual {v4, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    new-instance v12, Lmp;

    move-object/from16 v13, v16

    const/16 v16, 0x0

    move-object/from16 v2, v17

    const/16 v17, 0x3

    move-object/from16 v5, v20

    invoke-direct/range {v12 .. v17}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_7

    :cond_10
    move-object/from16 v13, v16

    move-object/from16 v2, v17

    move-object/from16 v5, v20

    invoke-virtual {v4, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_11

    new-instance v12, Lmp;

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-direct/range {v12 .. v17}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_7

    :cond_11
    invoke-virtual {v4, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_12

    new-instance v12, Lmp;

    const/16 v16, 0x0

    const/16 v17, 0x1

    invoke-direct/range {v12 .. v17}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_7

    :cond_12
    invoke-virtual {v4, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_13

    new-instance v12, Lmp;

    const/16 v16, 0x0

    const/16 v17, 0x2

    invoke-direct/range {v12 .. v17}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_7

    :cond_13
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_14

    new-instance v12, Lmp;

    const/16 v16, 0x0

    const/16 v17, 0x4

    invoke-direct/range {v12 .. v17}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_7

    :cond_14
    new-instance v12, LIi;

    invoke-direct {v12, v13, v14, v15}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_7
    invoke-interface {v6, v13, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v21, "getCustomTabsSupportingBrowsersAsync"

    const/4 v12, 0x0

    new-array v13, v12, [Lje;

    new-instance v14, Llr2;

    invoke-direct {v14, v1, v12}, Llr2;-><init>(Lor2;I)V

    invoke-virtual {v4, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_15

    new-instance v20, Lmp;

    const/16 v24, 0x0

    const/16 v25, 0x3

    move-object/from16 v22, v13

    move-object/from16 v23, v14

    invoke-direct/range {v20 .. v25}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_8
    move-object/from16 v15, v20

    move-object/from16 v12, v21

    goto :goto_9

    :cond_15
    move-object/from16 v22, v13

    move-object/from16 v23, v14

    invoke-virtual {v4, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_16

    new-instance v20, Lmp;

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-direct/range {v20 .. v25}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_8

    :cond_16
    invoke-virtual {v4, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_17

    new-instance v20, Lmp;

    const/16 v24, 0x0

    const/16 v25, 0x1

    invoke-direct/range {v20 .. v25}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_8

    :cond_17
    invoke-virtual {v4, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_18

    new-instance v20, Lmp;

    const/16 v24, 0x0

    const/16 v25, 0x2

    invoke-direct/range {v20 .. v25}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_8

    :cond_18
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_19

    new-instance v20, Lmp;

    const/16 v24, 0x0

    const/16 v25, 0x4

    invoke-direct/range {v20 .. v25}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v12, v21

    move-object/from16 v15, v20

    goto :goto_9

    :cond_19
    move-object/from16 v12, v21

    move-object/from16 v13, v22

    move-object/from16 v14, v23

    new-instance v15, LIi;

    invoke-direct {v15, v12, v13, v14}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_9
    invoke-interface {v6, v12, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v21, "openBrowserAsync"

    new-instance v12, Lkotlin/Pair;

    invoke-virtual {v11, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-direct {v12, v13, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v5, v12}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lje;

    if-nez v12, :cond_1a

    sget-object v12, Lh61;->t:Lh61;

    new-instance v13, Lje;

    new-instance v14, LqL0;

    invoke-virtual {v11, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    move-object/from16 v16, v6

    const/4 v6, 0x0

    invoke-direct {v14, v15, v6, v12}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v6, 0x0

    invoke-direct {v13, v14, v6}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v12, v13

    goto :goto_a

    :cond_1a
    move-object/from16 v16, v6

    :goto_a
    new-instance v6, Lkotlin/Pair;

    invoke-virtual {v11, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-direct {v6, v13, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v5, v6}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lje;

    if-nez v2, :cond_1b

    sget-object v2, Lh61;->u:Lh61;

    new-instance v5, Lje;

    new-instance v6, LqL0;

    invoke-virtual {v11, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    const/4 v14, 0x0

    invoke-direct {v6, v0, v14, v2}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v2, 0x0

    invoke-direct {v5, v6, v2}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v2, v5

    :cond_1b
    filled-new-array {v12, v2}, [Lje;

    move-result-object v22

    new-instance v0, Llr2;

    const/4 v15, 0x1

    invoke-direct {v0, v1, v15}, Llr2;-><init>(Lor2;I)V

    invoke-virtual {v4, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1c

    new-instance v20, Lmp;

    const/16 v24, 0x0

    const/16 v25, 0x3

    move-object/from16 v23, v0

    invoke-direct/range {v20 .. v25}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_b
    move-object/from16 v2, v16

    move-object/from16 v4, v20

    move-object/from16 v0, v21

    goto :goto_c

    :cond_1c
    move-object/from16 v23, v0

    invoke-virtual {v4, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1d

    new-instance v20, Lmp;

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-direct/range {v20 .. v25}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_b

    :cond_1d
    invoke-virtual {v4, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1e

    new-instance v20, Lmp;

    const/16 v24, 0x0

    const/16 v25, 0x1

    invoke-direct/range {v20 .. v25}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_b

    :cond_1e
    invoke-virtual {v4, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1f

    new-instance v20, Lmp;

    const/16 v24, 0x0

    const/16 v25, 0x2

    invoke-direct/range {v20 .. v25}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_b

    :cond_1f
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_20

    new-instance v20, Lmp;

    const/16 v24, 0x0

    const/16 v25, 0x4

    invoke-direct/range {v20 .. v25}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v21

    move-object/from16 v2, v16

    move-object/from16 v4, v20

    goto :goto_c

    :cond_20
    move-object/from16 v0, v21

    move-object/from16 v2, v22

    move-object/from16 v3, v23

    new-instance v4, LIi;

    invoke-direct {v4, v0, v2, v3}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v2, v16

    :goto_c
    invoke-interface {v2, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual/range {v18 .. v18}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_d
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.method public final e()LJI;
    .locals 1

    iget-object v0, p0, Lor2;->d:LJI;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "connectionHelper"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final f()LOw2;
    .locals 1

    iget-object v0, p0, Lor2;->c:LOw2;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "customTabsResolver"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method
