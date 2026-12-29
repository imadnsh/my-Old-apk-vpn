.class public final Lry;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Lry;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "ly",
        "expo-clipboard_release"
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
.field public final c:Lv42;

.field public d:Lly;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ln11;-><init>()V

    new-instance v0, LV7;

    const/16 v1, 0x18

    invoke-direct {v0, p0, v1}, LV7;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lry;->c:Lv42;

    return-void
.end method

.method public static final d(Lry;Landroid/content/ClipboardManager;)Landroid/content/ClipData$Item;
    .locals 1

    invoke-virtual {p1}, Landroid/content/ClipboardManager;->getPrimaryClip()Landroid/content/ClipData;

    move-result-object p0

    const/4 p1, 0x0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/content/ClipData;->getItemCount()I

    move-result v0

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object p0, p1

    :goto_0
    if-eqz p0, :cond_1

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    move-result-object p0

    return-object p0

    :cond_1
    return-object p1
.end method


# virtual methods
.method public final a()Lq11;
    .locals 33

    move-object/from16 v1, p0

    const-class v0, Lexpo/modules/clipboard/GetImageOptions;

    const-class v2, Lexpo/modules/clipboard/SetStringOptions;

    const-class v3, Ljava/lang/Boolean;

    const-class v4, Lexpo/modules/clipboard/GetStringOptions;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-class v6, Lry;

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

    iget-object v7, v5, LXw;->f:Ljava/util/LinkedHashMap;

    iget-object v8, v5, LXw;->o:Ljava/lang/Object;

    check-cast v8, Ljava/util/LinkedHashMap;

    const-string v9, "ExpoClipboard"

    iput-object v9, v5, LXw;->k:Ljava/lang/String;

    const-string v11, "getStringAsync"

    const-class v9, Lkt1;

    invoke-virtual {v4, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v10, 0x1

    sget-object v13, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    sget-object v14, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    sget-object v15, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    move-object/from16 v16, v14

    sget-object v14, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    move-object/from16 v17, v14

    const-class v14, Ljava/lang/String;

    if-eqz v9, :cond_0

    :try_start_1
    new-instance v4, LIi;

    new-array v9, v6, [Lje;

    new-instance v12, Lgh;

    invoke-direct {v12, v1, v10}, Lgh;-><init>(Ln11;I)V

    invoke-direct {v4, v11, v9, v12}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    move-object v10, v4

    move-object v9, v13

    move-object v6, v15

    move-object/from16 v4, v16

    move-object/from16 v16, v8

    move-object/from16 v8, v17

    move-object/from16 v17, v0

    move-object v0, v14

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_b

    :cond_0
    sget-object v9, Lme;->a:LGV0;

    new-instance v9, Lkotlin/Pair;

    sget-object v12, LIF1;->a:LJF1;

    invoke-virtual {v12, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v9, v10, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v6, Lme;->a:LGV0;

    invoke-virtual {v6, v9}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lje;

    if-nez v6, :cond_1

    sget-object v6, Lhh;->l:Lhh;

    new-instance v9, Lje;

    new-instance v10, LqL0;

    invoke-virtual {v12, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    const/4 v12, 0x0

    invoke-direct {v10, v4, v12, v6}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v4, 0x0

    invoke-direct {v9, v10, v4}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v6, v9

    goto :goto_0

    :cond_1
    const/4 v4, 0x0

    :goto_0
    filled-new-array {v6}, [Lje;

    move-result-object v12

    new-instance v6, Loy;

    const/4 v9, 0x0

    invoke-direct {v6, v1, v9}, Loy;-><init>(Lry;I)V

    invoke-virtual {v14, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_2

    new-instance v10, Lmp;

    move-object v9, v14

    const/4 v14, 0x0

    move-object/from16 v18, v15

    const/4 v15, 0x3

    move-object/from16 v4, v16

    move-object/from16 v16, v8

    move-object/from16 v8, v17

    move-object/from16 v17, v0

    move-object v0, v9

    move-object v9, v13

    move-object v13, v6

    move-object/from16 v6, v18

    invoke-direct/range {v10 .. v15}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_2
    move-object v9, v13

    move-object/from16 v4, v16

    move-object v13, v6

    move-object/from16 v16, v8

    move-object v6, v15

    move-object/from16 v8, v17

    move-object/from16 v17, v0

    move-object v0, v14

    invoke-virtual {v0, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3

    new-instance v10, Lmp;

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-direct/range {v10 .. v15}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_3
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    new-instance v10, Lmp;

    const/4 v14, 0x0

    const/4 v15, 0x1

    invoke-direct/range {v10 .. v15}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_4
    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_5

    new-instance v10, Lmp;

    const/4 v14, 0x0

    const/4 v15, 0x2

    invoke-direct/range {v10 .. v15}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_5
    invoke-virtual {v0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_6

    new-instance v10, Lmp;

    const/4 v14, 0x0

    const/4 v15, 0x4

    invoke-direct/range {v10 .. v15}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_1

    :cond_6
    new-instance v10, LIi;

    invoke-direct {v10, v11, v12, v13}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_1
    invoke-interface {v7, v11, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v20, "setStringAsync"

    sget-object v10, Lme;->a:LGV0;

    new-instance v10, Lkotlin/Pair;

    sget-object v11, LIF1;->a:LJF1;

    invoke-virtual {v11, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v10, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v12, Lme;->a:LGV0;

    invoke-virtual {v12, v10}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lje;

    if-nez v10, :cond_7

    sget-object v10, Lhh;->m:Lhh;

    new-instance v14, Lje;

    new-instance v15, LqL0;

    move-object/from16 v25, v5

    invoke-virtual {v11, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    move-object/from16 v26, v7

    const/4 v7, 0x0

    invoke-direct {v15, v5, v7, v10}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v5, 0x0

    invoke-direct {v14, v15, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v10, v14

    goto :goto_2

    :cond_7
    move-object/from16 v25, v5

    move-object/from16 v26, v7

    :goto_2
    new-instance v5, Lkotlin/Pair;

    invoke-virtual {v11, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    invoke-direct {v5, v7, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v12, v5}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lje;

    if-nez v5, :cond_8

    sget-object v5, Lhh;->n:Lhh;

    new-instance v7, Lje;

    new-instance v14, LqL0;

    invoke-virtual {v11, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    const/4 v15, 0x0

    invoke-direct {v14, v2, v15, v5}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v5, 0x0

    invoke-direct {v7, v14, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v5, v7

    :cond_8
    filled-new-array {v10, v5}, [Lje;

    move-result-object v21

    new-instance v2, Loy;

    const/4 v5, 0x1

    invoke-direct {v2, v1, v5}, Loy;-><init>(Lry;I)V

    invoke-virtual {v3, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_9

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x3

    move-object/from16 v22, v2

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_3
    move-object/from16 v10, v19

    move-object/from16 v2, v20

    :goto_4
    move-object/from16 v5, v26

    goto :goto_5

    :cond_9
    move-object/from16 v22, v2

    invoke-virtual {v3, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_3

    :cond_a
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_b

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x1

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_3

    :cond_b
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x2

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_3

    :cond_c
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x4

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v2, v20

    move-object/from16 v10, v19

    goto :goto_4

    :cond_d
    move-object/from16 v2, v20

    move-object/from16 v5, v21

    move-object/from16 v7, v22

    new-instance v10, LIi;

    invoke-direct {v10, v2, v5, v7}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    goto :goto_4

    :goto_5
    invoke-interface {v5, v2, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v20, "hasStringAsync"

    const/4 v15, 0x0

    new-array v2, v15, [Lje;

    new-instance v7, Loy;

    const/4 v10, 0x2

    invoke-direct {v7, v1, v10}, Loy;-><init>(Lry;I)V

    invoke-virtual {v3, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_e

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x3

    move-object/from16 v21, v2

    move-object/from16 v22, v7

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_6
    move-object/from16 v15, v19

    move-object/from16 v2, v20

    goto :goto_7

    :cond_e
    move-object/from16 v21, v2

    move-object/from16 v22, v7

    invoke-virtual {v3, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_f

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_6

    :cond_f
    invoke-virtual {v3, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x1

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_6

    :cond_10
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_11

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x2

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_6

    :cond_11
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_12

    new-instance v19, Lmp;

    const/16 v23, 0x0

    const/16 v24, 0x4

    invoke-direct/range {v19 .. v24}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v2, v20

    move-object/from16 v15, v19

    goto :goto_7

    :cond_12
    move-object/from16 v2, v20

    move-object/from16 v7, v21

    move-object/from16 v14, v22

    new-instance v15, LIi;

    invoke-direct {v15, v2, v7, v14}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_7
    invoke-interface {v5, v2, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "getImageAsync"

    move-object/from16 v7, v25

    invoke-virtual {v7, v2}, LXw;->a(Ljava/lang/String;)LEi;

    move-result-object v2

    new-instance v14, LM32;

    iget-object v15, v2, LEi;->a:Ljava/lang/String;

    iget-object v10, v2, LEi;->b:Lmg2;

    move-object/from16 v26, v5

    new-instance v5, Lkotlin/Pair;

    move-object/from16 v20, v4

    move-object/from16 v4, v17

    move-object/from16 v17, v6

    invoke-virtual {v11, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-direct {v5, v6, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v12, v5}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lje;

    if-nez v5, :cond_13

    sget-object v5, Lhh;->o:Lhh;

    new-instance v6, Lje;

    move-object/from16 v21, v8

    new-instance v8, LqL0;

    invoke-virtual {v11, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    move-object/from16 v22, v3

    const/4 v3, 0x0

    invoke-direct {v8, v4, v3, v5}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v6, v8, v10}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v5, v6

    goto :goto_8

    :cond_13
    move-object/from16 v22, v3

    move-object/from16 v21, v8

    :goto_8
    filled-new-array {v5}, [Lje;

    move-result-object v3

    new-instance v4, Lpy;

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct {v4, v5, v1, v6}, Lpy;-><init>(LyF;Lry;I)V

    invoke-direct {v14, v15, v3, v4}, LM32;-><init>(Ljava/lang/String;[Lje;LHe0;)V

    iput-object v14, v2, LEi;->c:LM32;

    const-string v2, "setImageAsync"

    invoke-virtual {v7, v2}, LXw;->a(Ljava/lang/String;)LEi;

    move-result-object v2

    new-instance v3, LM32;

    iget-object v4, v2, LEi;->a:Ljava/lang/String;

    iget-object v5, v2, LEi;->b:Lmg2;

    new-instance v6, Lkotlin/Pair;

    invoke-virtual {v11, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    invoke-direct {v6, v8, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v12, v6}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lje;

    if-nez v6, :cond_14

    sget-object v6, Lhh;->p:Lhh;

    new-instance v8, Lje;

    new-instance v10, LqL0;

    invoke-virtual {v11, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v11

    const/4 v15, 0x0

    invoke-direct {v10, v11, v15, v6}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v8, v10, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v6, v8

    :cond_14
    filled-new-array {v6}, [Lje;

    move-result-object v5

    new-instance v6, Lpy;

    const/4 v8, 0x1

    const/4 v10, 0x0

    invoke-direct {v6, v10, v1, v8}, Lpy;-><init>(LyF;Lry;I)V

    invoke-direct {v3, v4, v5, v6}, LM32;-><init>(Ljava/lang/String;[Lje;LHe0;)V

    iput-object v3, v2, LEi;->c:LM32;

    const-string v28, "hasImageAsync"

    const/4 v15, 0x0

    new-array v2, v15, [Lje;

    new-instance v3, Loy;

    const/4 v4, 0x3

    invoke-direct {v3, v1, v4}, Loy;-><init>(Lry;I)V

    move-object/from16 v5, v22

    invoke-virtual {v5, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_15

    new-instance v27, Lmp;

    const/16 v31, 0x0

    const/16 v32, 0x3

    move-object/from16 v29, v2

    move-object/from16 v30, v3

    invoke-direct/range {v27 .. v32}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_9
    move-object/from16 v2, v26

    move-object/from16 v5, v27

    move-object/from16 v0, v28

    goto :goto_a

    :cond_15
    move-object/from16 v29, v2

    move-object/from16 v30, v3

    move-object/from16 v8, v21

    invoke-virtual {v5, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_16

    new-instance v27, Lmp;

    const/16 v31, 0x0

    const/16 v32, 0x0

    invoke-direct/range {v27 .. v32}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_9

    :cond_16
    move-object/from16 v6, v17

    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_17

    new-instance v27, Lmp;

    const/16 v31, 0x0

    const/16 v32, 0x1

    invoke-direct/range {v27 .. v32}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_9

    :cond_17
    move-object/from16 v2, v20

    invoke-virtual {v5, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_18

    new-instance v27, Lmp;

    const/16 v31, 0x0

    const/16 v32, 0x2

    invoke-direct/range {v27 .. v32}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_9

    :cond_18
    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_19

    new-instance v27, Lmp;

    const/16 v31, 0x0

    const/16 v32, 0x4

    invoke-direct/range {v27 .. v32}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v28

    move-object/from16 v2, v26

    move-object/from16 v5, v27

    goto :goto_a

    :cond_19
    move-object/from16 v0, v28

    move-object/from16 v2, v29

    move-object/from16 v3, v30

    new-instance v5, LIi;

    invoke-direct {v5, v0, v2, v3}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v2, v26

    :goto_a
    invoke-interface {v2, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "onClipboardChanged"

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, LXw;->b([Ljava/lang/String;)V

    sget-object v0, LA20;->a:LA20;

    new-instance v2, LWm;

    new-instance v3, Lqy;

    const/4 v5, 0x2

    invoke-direct {v3, v1, v5}, Lqy;-><init>(Lry;I)V

    invoke-direct {v2, v0, v3}, LWm;-><init>(LA20;Lte0;)V

    move-object/from16 v8, v16

    invoke-interface {v8, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LA20;->b:LA20;

    new-instance v2, LWm;

    new-instance v3, Lqy;

    invoke-direct {v3, v1, v4}, Lqy;-><init>(Lry;I)V

    invoke-direct {v2, v0, v3}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v8, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LA20;->d:LA20;

    new-instance v2, LWm;

    new-instance v3, Lqy;

    const/4 v15, 0x0

    invoke-direct {v3, v1, v15}, Lqy;-><init>(Lry;I)V

    invoke-direct {v2, v0, v3}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v8, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LA20;->c:LA20;

    new-instance v2, LWm;

    new-instance v3, Lqy;

    const/4 v5, 0x1

    invoke-direct {v3, v1, v5}, Lqy;-><init>(Lry;I)V

    invoke-direct {v2, v0, v3}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v8, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v7}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_b
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.method public final e()Landroid/content/ClipboardManager;
    .locals 2

    invoke-virtual {p0}, Lry;->f()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v1, "clipboard"

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Landroid/content/ClipboardManager;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/content/ClipboardManager;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    new-instance v0, Lexpo/modules/clipboard/ClipboardUnavailableException;

    invoke-direct {v0}, Lexpo/modules/clipboard/ClipboardUnavailableException;-><init>()V

    throw v0
.end method

.method public final f()Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 2

    invoke-virtual {p0}, Ln11;->b()Lhg;

    move-result-object v0

    invoke-virtual {v0}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "React Application Context is null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
