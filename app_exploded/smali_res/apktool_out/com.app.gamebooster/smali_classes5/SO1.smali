.class public LSO1;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "LSO1;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo-secure-store_release"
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
.field public final c:LyV0;

.field public d:Ljava/security/KeyStore;

.field public e:LxZ1;

.field public f:LiV1;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ln11;-><init>()V

    new-instance v0, LyV0;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, LyV0;-><init>(I)V

    iput-object v0, p0, LSO1;->c:LyV0;

    return-void
.end method

.method public static final d(LSO1;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;LP32;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, LSO1;->k()Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-virtual {p2}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, LSO1;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0, p1, v0, p2, p3}, LSO1;->l(Ljava/lang/String;Landroid/content/SharedPreferences;Lexpo/modules/securestore/SecureStoreOptions;LAF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-interface {v0, p1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0, p1, v0, p2, p3}, LSO1;->l(Ljava/lang/String;Landroid/content/SharedPreferences;Lexpo/modules/securestore/SecureStoreOptions;LAF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "-"

    invoke-static {p1, v0, p0}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static n(Lorg/json/JSONObject;Landroid/content/SharedPreferences;Ljava/lang/String;ZLjava/lang/String;)V
    .locals 2

    const-string v0, "usesKeystoreSuffix"

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "keystoreAlias"

    invoke-virtual {p0, v0, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "requireAuthentication"

    invoke-virtual {p0, v0, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    invoke-virtual {p0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p3, "toString(...)"

    invoke-static {p0, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p3

    if-eqz p3, :cond_0

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1, p2, p0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void

    :cond_0
    new-instance p1, Lexpo/modules/securestore/WriteException;

    const-string p3, "Could not JSON-encode the encrypted item for SecureStore - the string "

    const-string v0, " is null or empty"

    invoke-static {p3, p0, v0}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/4 p3, 0x0

    invoke-direct {p1, p0, p2, p4, p3}, Lexpo/modules/securestore/WriteException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    throw p1
.end method


# virtual methods
.method public final a()Lq11;
    .locals 28

    move-object/from16 v1, p0

    const-class v0, Ljava/lang/Object;

    const-class v2, LTi2;

    const-class v3, Lexpo/modules/securestore/SecureStoreOptions;

    const-class v4, Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ".ModuleDefinition"

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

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

    const-string v8, "ExpoSecureStore"

    iput-object v8, v5, LXw;->k:Ljava/lang/String;

    const-string v8, "setValueWithKeyAsync"

    invoke-virtual {v5, v8}, LXw;->a(Ljava/lang/String;)LEi;

    move-result-object v8

    new-instance v9, LM32;

    iget-object v10, v8, LEi;->a:Ljava/lang/String;

    iget-object v11, v8, LEi;->b:Lmg2;

    sget-object v12, Lme;->a:LGV0;

    new-instance v12, Lkotlin/Pair;

    sget-object v13, LIF1;->a:LJF1;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v14

    sget-object v15, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v12, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v14, Lme;->a:LGV0;

    invoke-virtual {v14, v12}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lje;

    if-nez v12, :cond_0

    sget-object v12, Lh61;->h:Lh61;

    new-instance v6, Lje;

    move-object/from16 v16, v0

    new-instance v0, LqL0;

    move-object/from16 v17, v7

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    move-object/from16 v18, v2

    const/4 v2, 0x1

    invoke-direct {v0, v7, v2, v12}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v6, v0, v11}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v12, v6

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_0
    move-object/from16 v16, v0

    move-object/from16 v18, v2

    move-object/from16 v17, v7

    :goto_0
    new-instance v0, Lkotlin/Pair;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-direct {v0, v2, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v14, v0}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lje;

    if-nez v0, :cond_1

    sget-object v0, Lh61;->i:Lh61;

    new-instance v2, Lje;

    new-instance v6, LqL0;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    move-object/from16 v19, v15

    const/4 v15, 0x1

    invoke-direct {v6, v7, v15, v0}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v2, v6, v11}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v0, v2

    goto :goto_1

    :cond_1
    move-object/from16 v19, v15

    :goto_1
    new-instance v2, Lkotlin/Pair;

    invoke-virtual {v13, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v2, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v14, v2}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lje;

    if-nez v2, :cond_2

    sget-object v2, Lh61;->j:Lh61;

    new-instance v6, Lje;

    new-instance v15, LqL0;

    move-object/from16 v20, v14

    invoke-virtual {v13, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v14

    move-object/from16 v21, v3

    const/4 v3, 0x0

    invoke-direct {v15, v14, v3, v2}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v6, v15, v11}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v2, v6

    goto :goto_2

    :cond_2
    move-object/from16 v21, v3

    move-object/from16 v20, v14

    :goto_2
    filled-new-array {v12, v0, v2}, [Lje;

    move-result-object v0

    new-instance v2, LPO1;

    const/4 v3, 0x0

    const/4 v6, 0x0

    invoke-direct {v2, v3, v1, v6}, LPO1;-><init>(LyF;LSO1;I)V

    invoke-direct {v9, v10, v0, v2}, LM32;-><init>(Ljava/lang/String;[Lje;LHe0;)V

    iput-object v9, v8, LEi;->c:LM32;

    const-string v0, "getValueWithKeyAsync"

    invoke-virtual {v5, v0}, LXw;->a(Ljava/lang/String;)LEi;

    move-result-object v0

    new-instance v2, LM32;

    iget-object v6, v0, LEi;->a:Ljava/lang/String;

    iget-object v8, v0, LEi;->b:Lmg2;

    new-instance v9, Lkotlin/Pair;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v9, v10, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v10, v20

    invoke-virtual {v10, v9}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lje;

    if-nez v9, :cond_3

    sget-object v9, Lh61;->k:Lh61;

    new-instance v11, Lje;

    new-instance v12, LqL0;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v14

    const/4 v15, 0x0

    invoke-direct {v12, v14, v15, v9}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v11, v12, v8}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v9, v11

    :cond_3
    new-instance v11, Lkotlin/Pair;

    move-object/from16 v12, v21

    invoke-virtual {v13, v12}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v14

    invoke-direct {v11, v14, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v11}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lje;

    if-nez v11, :cond_4

    sget-object v11, Lh61;->l:Lh61;

    new-instance v14, Lje;

    new-instance v15, LqL0;

    invoke-virtual {v13, v12}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    move-object/from16 v21, v5

    const/4 v5, 0x0

    invoke-direct {v15, v3, v5, v11}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v14, v15, v8}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v11, v14

    goto :goto_3

    :cond_4
    move-object/from16 v21, v5

    :goto_3
    filled-new-array {v9, v11}, [Lje;

    move-result-object v3

    new-instance v5, LPO1;

    const/4 v8, 0x0

    const/4 v15, 0x1

    invoke-direct {v5, v8, v1, v15}, LPO1;-><init>(LyF;LSO1;I)V

    invoke-direct {v2, v6, v3, v5}, LM32;-><init>(Ljava/lang/String;[Lje;LHe0;)V

    iput-object v2, v0, LEi;->c:LM32;

    const-string v0, "setValueWithKeySync"

    new-instance v2, Lr42;

    new-instance v3, Lkotlin/Pair;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    move-object/from16 v6, v19

    invoke-direct {v3, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v3}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lje;

    if-nez v3, :cond_5

    sget-object v3, Lh61;->m:Lh61;

    new-instance v5, Lje;

    new-instance v8, LqL0;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v8, v9, v15, v3}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v3, 0x0

    invoke-direct {v5, v8, v3}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v3, v5

    :cond_5
    new-instance v5, Lkotlin/Pair;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    invoke-direct {v5, v8, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v5}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lje;

    if-nez v5, :cond_6

    sget-object v5, Lh61;->n:Lh61;

    new-instance v6, Lje;

    new-instance v8, LqL0;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    const/4 v15, 0x1

    invoke-direct {v8, v9, v15, v5}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v5, 0x0

    invoke-direct {v6, v8, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v5, v6

    :cond_6
    new-instance v6, Lkotlin/Pair;

    invoke-virtual {v13, v12}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    invoke-direct {v6, v8, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v6}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lje;

    if-nez v6, :cond_7

    sget-object v6, Lh61;->o:Lh61;

    new-instance v8, Lje;

    new-instance v9, LqL0;

    invoke-virtual {v13, v12}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v11

    const/4 v15, 0x0

    invoke-direct {v9, v11, v15, v6}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v6, 0x0

    invoke-direct {v8, v9, v6}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v6, v8

    :cond_7
    filled-new-array {v3, v5, v6}, [Lje;

    move-result-object v3

    sget-object v5, LvI1;->a:Ljava/util/LinkedHashMap;

    move-object/from16 v6, v18

    invoke-virtual {v13, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LuI1;

    if-nez v8, :cond_8

    new-instance v8, LuI1;

    invoke-virtual {v13, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-direct {v8, v9}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v13, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-interface {v5, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_8
    new-instance v9, LOO1;

    const/4 v15, 0x1

    invoke-direct {v9, v1, v15}, LOO1;-><init>(LSO1;I)V

    invoke-direct {v2, v0, v3, v8, v9}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v3, v17

    invoke-interface {v3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "getValueWithKeySync"

    new-instance v2, Lr42;

    new-instance v8, Lkotlin/Pair;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-direct {v8, v9, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v8}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lje;

    if-nez v8, :cond_9

    sget-object v8, Lh61;->p:Lh61;

    new-instance v9, Lje;

    new-instance v11, LqL0;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v14

    const/4 v15, 0x0

    invoke-direct {v11, v14, v15, v8}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v8, 0x0

    invoke-direct {v9, v11, v8}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v8, v9

    :cond_9
    new-instance v9, Lkotlin/Pair;

    invoke-virtual {v13, v12}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v11

    invoke-direct {v9, v11, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v9}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lje;

    if-nez v9, :cond_a

    sget-object v9, Lh61;->q:Lh61;

    new-instance v11, Lje;

    new-instance v14, LqL0;

    invoke-virtual {v13, v12}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    move-object/from16 v18, v6

    const/4 v6, 0x0

    invoke-direct {v14, v15, v6, v9}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v6, 0x0

    invoke-direct {v11, v14, v6}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v9, v11

    goto :goto_4

    :cond_a
    move-object/from16 v18, v6

    :goto_4
    filled-new-array {v8, v9}, [Lje;

    move-result-object v6

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LuI1;

    if-nez v8, :cond_b

    new-instance v8, LuI1;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-direct {v8, v9}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-interface {v5, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    new-instance v9, LOO1;

    const/4 v11, 0x2

    invoke-direct {v9, v1, v11}, LOO1;-><init>(LSO1;I)V

    invoke-direct {v2, v0, v6, v8, v9}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v23, "deleteValueWithKeyAsync"

    new-instance v0, Lkotlin/Pair;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-direct {v0, v2, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v0}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lje;

    if-nez v0, :cond_c

    sget-object v0, Lh61;->f:Lh61;

    new-instance v2, Lje;

    new-instance v6, LqL0;

    invoke-virtual {v13, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    const/4 v15, 0x0

    invoke-direct {v6, v8, v15, v0}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v8, 0x0

    invoke-direct {v2, v6, v8}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v0, v2

    :cond_c
    new-instance v2, Lkotlin/Pair;

    invoke-virtual {v13, v12}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-direct {v2, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v2}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lje;

    if-nez v2, :cond_d

    sget-object v2, Lh61;->g:Lh61;

    new-instance v6, Lje;

    new-instance v7, LqL0;

    invoke-virtual {v13, v12}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    const/4 v15, 0x0

    invoke-direct {v7, v8, v15, v2}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v8, 0x0

    invoke-direct {v6, v7, v8}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v2, v6

    :cond_d
    filled-new-array {v0, v2}, [Lje;

    move-result-object v24

    new-instance v0, LOO1;

    const/4 v15, 0x0

    invoke-direct {v0, v1, v15}, LOO1;-><init>(LSO1;I)V

    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    move-object/from16 v6, v18

    invoke-virtual {v6, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_e

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x3

    move-object/from16 v25, v0

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_5
    move-object/from16 v2, v21

    move-object/from16 v6, v22

    move-object/from16 v0, v23

    goto :goto_6

    :cond_e
    move-object/from16 v25, v0

    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    invoke-virtual {v6, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x0

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_5

    :cond_f
    sget-object v0, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    invoke-virtual {v6, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x1

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_5

    :cond_10
    sget-object v0, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    invoke-virtual {v6, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x2

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_5

    :cond_11
    invoke-virtual {v6, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    new-instance v22, Lmp;

    const/16 v26, 0x0

    const/16 v27, 0x4

    invoke-direct/range {v22 .. v27}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v23

    move-object/from16 v2, v21

    move-object/from16 v6, v22

    goto :goto_6

    :cond_12
    move-object/from16 v0, v23

    move-object/from16 v2, v24

    move-object/from16 v4, v25

    new-instance v6, LIi;

    invoke-direct {v6, v0, v2, v4}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v2, v21

    :goto_6
    iget-object v4, v2, LXw;->f:Ljava/util/LinkedHashMap;

    invoke-interface {v4, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "canUseBiometricAuthentication"

    new-instance v4, Lr42;

    const/4 v15, 0x0

    new-array v6, v15, [Lje;

    move-object/from16 v7, v16

    invoke-virtual {v13, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LuI1;

    if-nez v8, :cond_13

    new-instance v8, LuI1;

    invoke-virtual {v13, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-direct {v8, v9}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v13, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    invoke-interface {v5, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_13
    new-instance v5, LOO1;

    const/4 v7, 0x3

    invoke-direct {v5, v1, v7}, LOO1;-><init>(LSO1;I)V

    invoke-direct {v4, v0, v6, v8, v5}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v3, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v2, LXw;->o:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    sget-object v3, LA20;->a:LA20;

    new-instance v4, LWm;

    new-instance v5, LvM1;

    const/4 v15, 0x1

    invoke-direct {v5, v1, v15}, LvM1;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v4, v3, v5}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v2}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_7
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.method public final f(Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;)V
    .locals 6

    invoke-virtual {p0}, LSO1;->k()Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-virtual {p2}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, LSO1;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, LSO1;->j()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    invoke-static {v2}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    invoke-interface {v3, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v4

    :goto_0
    invoke-interface {v0, p1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v3

    const/4 v5, 0x0

    if-eqz v3, :cond_2

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    move-result v0

    if-eqz v0, :cond_1

    if-eqz v1, :cond_1

    move v1, v4

    goto :goto_1

    :cond_1
    move v1, v5

    :cond_2
    :goto_1
    invoke-interface {v2, p1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    move-result v0

    if-eqz v0, :cond_3

    if-eqz v1, :cond_3

    goto :goto_2

    :cond_3
    move v4, v5

    :goto_2
    move v1, v4

    :cond_4
    if-eqz v1, :cond_5

    return-void

    :cond_5
    new-instance v0, Lexpo/modules/securestore/DeleteException;

    const-string v1, "Could not delete the item from SecureStore"

    invoke-virtual {p2}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object p2

    const/4 v2, 0x0

    invoke-direct {v0, v1, p1, p2, v2}, Lexpo/modules/securestore/DeleteException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    throw v0
.end method

.method public final g(Ljava/lang/Class;LMF0;Lexpo/modules/securestore/SecureStoreOptions;Z)Ljava/security/KeyStore$Entry;
    .locals 1

    invoke-interface {p2, p3, p4}, LMF0;->k(Lexpo/modules/securestore/SecureStoreOptions;Z)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, LSO1;->d:Ljava/security/KeyStore;

    const-string p4, "keyStore"

    const/4 v0, 0x0

    if-eqz p3, :cond_4

    invoke-virtual {p3, p2}, Ljava/security/KeyStore;->containsAlias(Ljava/lang/String;)Z

    move-result p3

    if-eqz p3, :cond_3

    iget-object p3, p0, LSO1;->d:Ljava/security/KeyStore;

    if-eqz p3, :cond_2

    invoke-virtual {p3, p2, v0}, Ljava/security/KeyStore;->getEntry(Ljava/lang/String;Ljava/security/KeyStore$ProtectionParameter;)Ljava/security/KeyStore$Entry;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p4

    const-string v0, "The entry for the keystore alias \""

    if-eqz p4, :cond_1

    invoke-virtual {p1, p3}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/security/KeyStore$Entry;

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    new-instance p1, Lexpo/modules/securestore/KeyStoreException;

    const-string p3, "\" couldn\'t be cast to correct class"

    invoke-static {v0, p2, p3}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lexpo/modules/securestore/KeyStoreException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p3, Lexpo/modules/securestore/KeyStoreException;

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    const-string p4, "\" is not a "

    invoke-static {v0, p2, p4, p1}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p1}, Lexpo/modules/securestore/KeyStoreException;-><init>(Ljava/lang/String;)V

    throw p3

    :cond_2
    invoke-static {p4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_3
    return-object v0

    :cond_4
    invoke-static {p4}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0
.end method

.method public final h(Ljava/lang/Class;LMF0;Lexpo/modules/securestore/SecureStoreOptions;ZZ)Ljava/security/KeyStore$Entry;
    .locals 2

    if-eqz p5, :cond_0

    invoke-virtual {p0, p1, p2, p3, p4}, LSO1;->g(Ljava/lang/Class;LMF0;Lexpo/modules/securestore/SecureStoreOptions;Z)Ljava/security/KeyStore$Entry;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-interface {p2, p3}, LMF0;->y(Lexpo/modules/securestore/SecureStoreOptions;)Ljava/lang/String;

    move-result-object p4

    iget-object p5, p0, LSO1;->d:Ljava/security/KeyStore;

    const/4 v0, 0x0

    const-string v1, "keyStore"

    if-eqz p5, :cond_4

    invoke-interface {p2, p3}, LMF0;->y(Lexpo/modules/securestore/SecureStoreOptions;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p5, p2}, Ljava/security/KeyStore;->containsAlias(Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    iget-object p2, p0, LSO1;->d:Ljava/security/KeyStore;

    if-eqz p2, :cond_3

    invoke-virtual {p2, p4, v0}, Ljava/security/KeyStore;->getEntry(Ljava/lang/String;Ljava/security/KeyStore$ProtectionParameter;)Ljava/security/KeyStore$Entry;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_2

    :goto_0
    return-object v0

    :cond_2
    invoke-virtual {p1, p2}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/security/KeyStore$Entry;

    return-object p1

    :cond_3
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_4
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0
.end method

.method public final i(LMF0;Lexpo/modules/securestore/SecureStoreOptions;Z)Ljava/security/KeyStore$Entry;
    .locals 1

    const-class v0, Ljava/security/KeyStore$SecretKeyEntry;

    invoke-virtual {p0, v0, p1, p2, p3}, LSO1;->g(Ljava/lang/Class;LMF0;Lexpo/modules/securestore/SecureStoreOptions;Z)Ljava/security/KeyStore$Entry;

    move-result-object v0

    if-nez v0, :cond_3

    const/4 v0, 0x0

    if-eqz p3, :cond_1

    iget-object p3, p0, LSO1;->f:LiV1;

    if-eqz p3, :cond_0

    invoke-virtual {p3}, LiV1;->c()V

    goto :goto_0

    :cond_0
    const-string p1, "authenticationHelper"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    iget-object p3, p0, LSO1;->d:Ljava/security/KeyStore;

    if-eqz p3, :cond_2

    invoke-interface {p1, p3, p2}, LMF0;->C(Ljava/security/KeyStore;Lexpo/modules/securestore/SecureStoreOptions;)Ljava/security/KeyStore$Entry;

    move-result-object p1

    return-object p1

    :cond_2
    const-string p1, "keyStore"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_3
    return-object v0
.end method

.method public final j()Lcom/facebook/react/bridge/ReactApplicationContext;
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

.method public final k()Landroid/content/SharedPreferences;
    .locals 3

    invoke-virtual {p0}, LSO1;->j()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v1, "SecureStore"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "getSharedPreferences(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final l(Ljava/lang/String;Landroid/content/SharedPreferences;Lexpo/modules/securestore/SecureStoreOptions;LAF;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v7, p1

    move-object/from16 v0, p2

    move-object/from16 v2, p4

    const-string v3, "The item for key "

    const-string v8, "An entry was found for key "

    instance-of v4, v2, LQO1;

    if-eqz v4, :cond_0

    move-object v4, v2

    check-cast v4, LQO1;

    iget v5, v4, LQO1;->j:I

    const/high16 v6, -0x80000000

    and-int v9, v5, v6

    if-eqz v9, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, LQO1;->j:I

    :goto_0
    move-object v9, v4

    goto :goto_1

    :cond_0
    new-instance v4, LQO1;

    invoke-direct {v4, v1, v2}, LQO1;-><init>(LSO1;LAF;)V

    goto :goto_0

    :goto_1
    iget-object v2, v9, LQO1;->h:Ljava/lang/Object;

    sget-object v10, LTG;->a:LTG;

    iget v4, v9, LQO1;->j:I

    const-string v11, " under keychain "

    const/4 v12, 0x2

    const/4 v13, 0x1

    const-string v14, "ExpoSecureStore"

    const/4 v15, 0x0

    if-eqz v4, :cond_3

    if-eq v4, v13, :cond_2

    if-ne v4, v12, :cond_1

    iget-object v3, v9, LQO1;->g:Lexpo/modules/securestore/SecureStoreOptions;

    iget-object v4, v9, LQO1;->f:Ljava/lang/String;

    :goto_2
    :try_start_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljavax/crypto/BadPaddingException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :catch_0
    move-exception v0

    move-object v13, v1

    move-object v1, v4

    move-object v4, v3

    goto/16 :goto_16

    :catch_1
    move-exception v0

    move-object v13, v1

    goto/16 :goto_17

    :catch_2
    move-exception v0

    move-object v13, v1

    move-object v1, v4

    move-object v4, v3

    goto/16 :goto_18

    :catch_3
    move-object v13, v1

    move-object v1, v4

    move-object v4, v3

    goto/16 :goto_19

    :catch_4
    move-object v13, v1

    goto/16 :goto_1a

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v3, v9, LQO1;->g:Lexpo/modules/securestore/SecureStoreOptions;

    iget-object v4, v9, LQO1;->f:Ljava/lang/String;

    goto :goto_2

    :cond_3
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual/range {p3 .. p3}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v2

    invoke-static {v7, v2}, LSO1;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v7, v15}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0, v2, v15}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    move-object v4, v0

    :goto_3
    if-nez v4, :cond_5

    move-object v13, v1

    goto/16 :goto_e

    :cond_5
    :try_start_1
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1f

    const-string v2, "scheme"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_6

    goto :goto_4

    :cond_6
    move-object v2, v15

    :goto_4
    if-eqz v2, :cond_11

    const-string v4, "requireAuthentication"

    const/4 v5, 0x0

    invoke-virtual {v0, v4, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v4

    const-string v6, "usesKeystoreSuffix"

    invoke-virtual {v0, v6, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v6

    :try_start_2
    const-string v5, "aes"

    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5
    :try_end_2
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljavax/crypto/BadPaddingException; {:try_start_2 .. :try_end_2} :catch_1d
    .catch Ljava/security/GeneralSecurityException; {:try_start_2 .. :try_end_2} :catch_1c
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1b

    const-string v16, "authenticationHelper"

    if-eqz v5, :cond_a

    :try_start_3
    const-class v2, Ljava/security/KeyStore$SecretKeyEntry;

    iget-object v3, v1, LSO1;->c:LyV0;

    move v5, v4

    move-object/from16 v4, p3

    invoke-virtual/range {v1 .. v6}, LSO1;->h(Ljava/lang/Class;LMF0;Lexpo/modules/securestore/SecureStoreOptions;ZZ)Ljava/security/KeyStore$Entry;

    move-result-object v2
    :try_end_3
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljavax/crypto/BadPaddingException; {:try_start_3 .. :try_end_3} :catch_13
    .catch Ljava/security/GeneralSecurityException; {:try_start_3 .. :try_end_3} :catch_12
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_3 .. :try_end_3} :catch_11
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_10

    move-object v12, v1

    :try_start_4
    move-object v3, v2

    check-cast v3, Ljava/security/KeyStore$SecretKeyEntry;
    :try_end_4
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_4 .. :try_end_4} :catch_9
    .catch Ljavax/crypto/BadPaddingException; {:try_start_4 .. :try_end_4} :catch_f
    .catch Ljava/security/GeneralSecurityException; {:try_start_4 .. :try_end_4} :catch_e
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_4 .. :try_end_4} :catch_6
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_d

    if-nez v3, :cond_7

    :try_start_5
    invoke-virtual {v4}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", but there is no corresponding KeyStore key. This situation occurs when the app is reinstalled. The value will be removed to avoid future errors. Returning null"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v14, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v12, v7, v4}, LSO1;->f(Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;)V
    :try_end_5
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_5 .. :try_end_5} :catch_9
    .catch Ljavax/crypto/BadPaddingException; {:try_start_5 .. :try_end_5} :catch_8
    .catch Ljava/security/GeneralSecurityException; {:try_start_5 .. :try_end_5} :catch_7
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_5 .. :try_end_5} :catch_6
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    return-object v15

    :catch_5
    move-exception v0

    :goto_5
    move-object v1, v7

    :goto_6
    move-object v13, v12

    goto/16 :goto_16

    :catch_6
    move-exception v0

    :goto_7
    move-object v13, v12

    goto/16 :goto_17

    :catch_7
    move-exception v0

    :goto_8
    move-object v1, v7

    :goto_9
    move-object v13, v12

    goto/16 :goto_18

    :catch_8
    :goto_a
    move-object v1, v7

    :goto_b
    move-object v13, v12

    goto/16 :goto_19

    :catch_9
    move-object v13, v12

    goto/16 :goto_1a

    :cond_7
    move-object v2, v0

    :try_start_6
    iget-object v0, v12, LSO1;->c:LyV0;

    iget-object v5, v12, LSO1;->f:LiV1;

    if-eqz v5, :cond_9

    iput-object v7, v9, LQO1;->f:Ljava/lang/String;

    iput-object v4, v9, LQO1;->g:Lexpo/modules/securestore/SecureStoreOptions;

    iput v13, v9, LQO1;->j:I
    :try_end_6
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_6 .. :try_end_6} :catch_9
    .catch Ljavax/crypto/BadPaddingException; {:try_start_6 .. :try_end_6} :catch_f
    .catch Ljava/security/GeneralSecurityException; {:try_start_6 .. :try_end_6} :catch_e
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_6 .. :try_end_6} :catch_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_d

    move-object v1, v7

    move-object v6, v9

    :try_start_7
    invoke-virtual/range {v0 .. v6}, LyV0;->i(Ljava/lang/String;Lorg/json/JSONObject;Ljava/security/KeyStore$SecretKeyEntry;Lexpo/modules/securestore/SecureStoreOptions;LiV1;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_7
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_7 .. :try_end_7} :catch_9
    .catch Ljavax/crypto/BadPaddingException; {:try_start_7 .. :try_end_7} :catch_c
    .catch Ljava/security/GeneralSecurityException; {:try_start_7 .. :try_end_7} :catch_b
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_7 .. :try_end_7} :catch_6
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_a

    if-ne v0, v10, :cond_8

    move-object v13, v12

    goto/16 :goto_f

    :cond_8
    return-object v0

    :catch_a
    move-exception v0

    move-object v7, v1

    move-object/from16 v4, p3

    goto :goto_6

    :catch_b
    move-exception v0

    move-object v7, v1

    move-object/from16 v4, p3

    goto :goto_9

    :catch_c
    move-object v7, v1

    move-object/from16 v4, p3

    goto :goto_b

    :catch_d
    move-exception v0

    :goto_c
    move-object/from16 v4, p3

    goto :goto_5

    :catch_e
    move-exception v0

    :goto_d
    move-object/from16 v4, p3

    goto :goto_8

    :catch_f
    move-object/from16 v4, p3

    goto :goto_a

    :cond_9
    :try_start_8
    invoke-static/range {v16 .. v16}, Lbz0;->d0(Ljava/lang/String;)V

    throw v15
    :try_end_8
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_8 .. :try_end_8} :catch_9
    .catch Ljavax/crypto/BadPaddingException; {:try_start_8 .. :try_end_8} :catch_f
    .catch Ljava/security/GeneralSecurityException; {:try_start_8 .. :try_end_8} :catch_e
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_8 .. :try_end_8} :catch_6
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_d

    :catch_10
    move-exception v0

    move-object v12, v1

    goto :goto_c

    :catch_11
    move-exception v0

    move-object v12, v1

    goto :goto_7

    :catch_12
    move-exception v0

    move-object v12, v1

    goto :goto_d

    :catch_13
    move-object/from16 v4, p3

    move-object v13, v1

    move-object v1, v7

    goto/16 :goto_19

    :cond_a
    move-object v8, v0

    move v5, v4

    move-object v0, v9

    :try_start_9
    const-string v4, "hybrid"

    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_10

    const-class v2, Ljava/security/KeyStore$PrivateKeyEntry;

    iget-object v3, v1, LSO1;->e:LxZ1;
    :try_end_9
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_9 .. :try_end_9} :catch_4
    .catch Ljavax/crypto/BadPaddingException; {:try_start_9 .. :try_end_9} :catch_1d
    .catch Ljava/security/GeneralSecurityException; {:try_start_9 .. :try_end_9} :catch_1c
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_9 .. :try_end_9} :catch_1
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1b

    const-string v9, "hybridAESEncryptor"

    if-eqz v3, :cond_f

    move-object/from16 v4, p3

    :try_start_a
    invoke-virtual/range {v1 .. v6}, LSO1;->h(Ljava/lang/Class;LMF0;Lexpo/modules/securestore/SecureStoreOptions;ZZ)Ljava/security/KeyStore$Entry;

    move-result-object v2
    :try_end_a
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_a .. :try_end_a} :catch_4
    .catch Ljavax/crypto/BadPaddingException; {:try_start_a .. :try_end_a} :catch_1d
    .catch Ljava/security/GeneralSecurityException; {:try_start_a .. :try_end_a} :catch_1c
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_a .. :try_end_a} :catch_1
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_1b

    move-object v13, v1

    :try_start_b
    move-object v3, v2

    check-cast v3, Ljava/security/KeyStore$PrivateKeyEntry;

    if-nez v3, :cond_b

    :goto_e
    return-object v15

    :cond_b
    iget-object v1, v13, LSO1;->e:LxZ1;

    if-eqz v1, :cond_e

    iget-object v5, v13, LSO1;->f:LiV1;

    if-eqz v5, :cond_d

    iput-object v7, v0, LQO1;->f:Ljava/lang/String;

    iput-object v4, v0, LQO1;->g:Lexpo/modules/securestore/SecureStoreOptions;

    iput v12, v0, LQO1;->j:I
    :try_end_b
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_b .. :try_end_b} :catch_1e
    .catch Ljavax/crypto/BadPaddingException; {:try_start_b .. :try_end_b} :catch_1a
    .catch Ljava/security/GeneralSecurityException; {:try_start_b .. :try_end_b} :catch_19
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_b .. :try_end_b} :catch_15
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_18

    move-object v6, v0

    move-object v0, v1

    move-object v1, v7

    move-object v2, v8

    :try_start_c
    invoke-virtual/range {v0 .. v6}, LxZ1;->P(Ljava/lang/String;Lorg/json/JSONObject;Ljava/security/KeyStore$PrivateKeyEntry;Lexpo/modules/securestore/SecureStoreOptions;LiV1;LQO1;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v10, :cond_c

    :goto_f
    return-object v10

    :cond_c
    return-object v0

    :catch_14
    move-exception v0

    :goto_10
    move-object/from16 v4, p3

    goto :goto_16

    :catch_15
    move-exception v0

    goto/16 :goto_17

    :catch_16
    move-exception v0

    :goto_11
    move-object/from16 v4, p3

    goto/16 :goto_18

    :catch_17
    :goto_12
    move-object/from16 v4, p3

    goto/16 :goto_19

    :catch_18
    move-exception v0

    :goto_13
    move-object v1, v7

    goto :goto_10

    :catch_19
    move-exception v0

    :goto_14
    move-object v1, v7

    goto :goto_11

    :catch_1a
    :goto_15
    move-object v1, v7

    goto :goto_12

    :cond_d
    move-object v1, v7

    invoke-static/range {v16 .. v16}, Lbz0;->d0(Ljava/lang/String;)V

    throw v15

    :cond_e
    move-object v1, v7

    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v15

    :catch_1b
    move-exception v0

    move-object v13, v1

    goto :goto_13

    :catch_1c
    move-exception v0

    move-object v13, v1

    goto :goto_14

    :catch_1d
    move-object v13, v1

    goto :goto_15

    :cond_f
    move-object v13, v1

    move-object v1, v7

    invoke-static {v9}, Lbz0;->d0(Ljava/lang/String;)V

    throw v15

    :cond_10
    move-object v13, v1

    move-object v1, v7

    new-instance v0, Lexpo/modules/securestore/DecryptException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " in SecureStore has an unknown encoding scheme "

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ")"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {p3 .. p3}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v2, v1, v3, v15}, Lexpo/modules/securestore/DecryptException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    throw v0
    :try_end_c
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_c .. :try_end_c} :catch_1e
    .catch Ljavax/crypto/BadPaddingException; {:try_start_c .. :try_end_c} :catch_17
    .catch Ljava/security/GeneralSecurityException; {:try_start_c .. :try_end_c} :catch_16
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_c .. :try_end_c} :catch_15
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_14

    :goto_16
    new-instance v2, Lexpo/modules/securestore/DecryptException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v1, v4, v0}, Lexpo/modules/securestore/DecryptException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    throw v2

    :goto_17
    throw v0

    :goto_18
    new-instance v2, Lexpo/modules/securestore/DecryptException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v1, v4, v0}, Lexpo/modules/securestore/DecryptException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    throw v2

    :goto_19
    invoke-virtual {v4}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Failed to decrypt the entry for "

    const-string v3, ". The entry in shared preferences is out of sync with the keystore. It will be removed, returning null."

    invoke-static {v2, v1, v11, v0, v3}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v14, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v13, v1, v4}, LSO1;->f(Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;)V

    return-object v15

    :catch_1e
    :goto_1a
    const-string v0, "The requested key has been permanently invalidated. Returning null"

    invoke-static {v14, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-object v15

    :cond_11
    move-object v13, v1

    move-object v1, v7

    new-instance v0, Lexpo/modules/securestore/DecryptException;

    const-string v2, "Could not find the encryption scheme used for key: "

    invoke-static {v2, v1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {p3 .. p3}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v2, v1, v3, v15}, Lexpo/modules/securestore/DecryptException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    throw v0

    :catch_1f
    move-exception v0

    move-object v13, v1

    move-object v1, v7

    new-instance v2, Lexpo/modules/securestore/DecryptException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    const-string v4, "Could not parse the encrypted JSON item in SecureStore: "

    invoke-static {v4, v3}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p3 .. p3}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v1, v4, v0}, Lexpo/modules/securestore/DecryptException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    throw v2
.end method

.method public final m(Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    iget-object v0, p0, LSO1;->d:Ljava/security/KeyStore;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v0, p1}, Ljava/security/KeyStore;->deleteEntry(Ljava/lang/String;)V

    invoke-virtual {p0}, LSO1;->k()Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    move-result-object v0

    const-string v2, "getAll(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :catch_0
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    instance-of v4, v2, Ljava/lang/String;

    if-eqz v4, :cond_1

    check-cast v2, Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object v2, v1

    :goto_1
    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    :try_start_0
    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    const-string v2, "keystoreAlias"

    invoke-virtual {v4, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    const-string v5, "requireAuthentication"

    const/4 v6, 0x0

    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-static {p2, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Removing entry: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " due to the encryption key being deleted"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "ExpoSecureStore"

    invoke-static {v3, v2}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_4
    return-void

    :cond_5
    const-string p1, "keyStore"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public final o(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;ZLAF;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v4, p2

    move-object/from16 v10, p3

    move/from16 v11, p4

    move-object/from16 v0, p5

    instance-of v3, v0, LRO1;

    if-eqz v3, :cond_0

    move-object v3, v0

    check-cast v3, LRO1;

    iget v5, v3, LRO1;->n:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v3, LRO1;->n:I

    :goto_0
    move-object v6, v3

    goto :goto_1

    :cond_0
    new-instance v3, LRO1;

    invoke-direct {v3, v1, v0}, LRO1;-><init>(LSO1;LAF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v6, LRO1;->l:Ljava/lang/Object;

    sget-object v12, LTG;->a:LTG;

    iget v3, v6, LRO1;->n:I

    const/4 v13, 0x2

    const/4 v5, 0x1

    sget-object v14, LTi2;->a:LTi2;

    const/4 v15, 0x0

    if-eqz v3, :cond_3

    if-eq v3, v5, :cond_2

    if-ne v3, v13, :cond_1

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    return-object v14

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-boolean v2, v6, LRO1;->k:Z

    iget-object v3, v6, LRO1;->j:Landroid/content/SharedPreferences;

    iget-object v4, v6, LRO1;->i:Ljava/lang/String;

    iget-object v5, v6, LRO1;->h:Lexpo/modules/securestore/SecureStoreOptions;

    iget-object v7, v6, LRO1;->g:Ljava/lang/String;

    iget-object v8, v6, LRO1;->f:Ljava/lang/String;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move v11, v2

    move-object v10, v5

    move-object v2, v8

    goto/16 :goto_4

    :catch_0
    move-exception v0

    move-object v10, v5

    move-object v2, v8

    goto/16 :goto_6

    :catch_1
    move-exception v0

    goto/16 :goto_7

    :catch_2
    move-exception v0

    move-object v10, v5

    move-object v2, v8

    goto/16 :goto_8

    :catch_3
    move-exception v0

    move v11, v2

    move-object v4, v5

    move-object v3, v7

    move-object v2, v8

    goto/16 :goto_9

    :cond_3
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v10}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, LSO1;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1}, LSO1;->k()Landroid/content/SharedPreferences;

    move-result-object v3

    if-nez v4, :cond_5

    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    invoke-interface {v3, v0, v15}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    move-result v0

    if-eqz v0, :cond_4

    goto/16 :goto_b

    :cond_4
    new-instance v0, Lexpo/modules/securestore/WriteException;

    const-string v3, "Could not write a null value to SecureStore"

    invoke-virtual {v10}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v0, v3, v2, v4, v15}, Lexpo/modules/securestore/WriteException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    throw v0

    :cond_5
    iget-object v7, v1, LSO1;->c:LyV0;

    if-eqz v11, :cond_6

    :try_start_1
    invoke-virtual {v10}, Lexpo/modules/securestore/SecureStoreOptions;->getRequireAuthentication()Z

    move-result v8

    invoke-virtual {v7, v10, v8}, LyV0;->k(Lexpo/modules/securestore/SecureStoreOptions;Z)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v10}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v8, v9}, LSO1;->m(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_1 .. :try_end_1} :catch_6
    .catch Ljava/security/GeneralSecurityException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_4

    goto :goto_3

    :catch_4
    move-exception v0

    goto/16 :goto_6

    :catch_5
    move-exception v0

    goto/16 :goto_8

    :catch_6
    move-exception v0

    move-object v3, v4

    :goto_2
    move-object v4, v10

    goto/16 :goto_9

    :cond_6
    :goto_3
    :try_start_2
    invoke-virtual {v10}, Lexpo/modules/securestore/SecureStoreOptions;->getRequireAuthentication()Z

    move-result v8

    invoke-virtual {v1, v7, v10, v8}, LSO1;->i(LMF0;Lexpo/modules/securestore/SecureStoreOptions;Z)Ljava/security/KeyStore$Entry;

    move-result-object v7

    check-cast v7, Ljava/security/KeyStore$SecretKeyEntry;

    iget-object v8, v1, LSO1;->c:LyV0;

    invoke-virtual {v10}, Lexpo/modules/securestore/SecureStoreOptions;->getRequireAuthentication()Z

    move-result v9

    move-object/from16 v16, v7

    invoke-virtual {v10}, Lexpo/modules/securestore/SecureStoreOptions;->getAuthenticationPrompt()Ljava/lang/String;

    move-result-object v7

    move-object/from16 v17, v8

    iget-object v8, v1, LSO1;->f:LiV1;

    if-eqz v8, :cond_8

    iput-object v2, v6, LRO1;->f:Ljava/lang/String;

    iput-object v4, v6, LRO1;->g:Ljava/lang/String;

    iput-object v10, v6, LRO1;->h:Lexpo/modules/securestore/SecureStoreOptions;

    iput-object v0, v6, LRO1;->i:Ljava/lang/String;

    iput-object v3, v6, LRO1;->j:Landroid/content/SharedPreferences;

    iput-boolean v11, v6, LRO1;->k:Z

    iput v5, v6, LRO1;->n:I
    :try_end_2
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_2 .. :try_end_2} :catch_9
    .catch Ljava/security/GeneralSecurityException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4

    move v5, v9

    move-object v9, v6

    move v6, v5

    move-object/from16 v5, v16

    move-object/from16 v16, v3

    move-object/from16 v3, v17

    :try_start_3
    invoke-virtual/range {v3 .. v9}, LyV0;->h(Ljava/lang/String;Ljava/security/KeyStore$SecretKeyEntry;ZLjava/lang/String;LiV1;LAF;)Ljava/lang/Object;

    move-result-object v3
    :try_end_3
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_3 .. :try_end_3} :catch_8
    .catch Ljava/security/GeneralSecurityException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4

    move-object v6, v9

    if-ne v3, v12, :cond_7

    goto/16 :goto_a

    :cond_7
    move-object/from16 v7, p2

    move-object v4, v0

    move-object v0, v3

    move-object/from16 v3, v16

    :goto_4
    :try_start_4
    check-cast v0, Lorg/json/JSONObject;

    const-string v5, "scheme"

    const-string v8, "aes"

    invoke-virtual {v0, v5, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v10}, Lexpo/modules/securestore/SecureStoreOptions;->getRequireAuthentication()Z

    move-result v5

    invoke-virtual {v10}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v8

    invoke-static {v0, v3, v4, v5, v8}, LSO1;->n(Lorg/json/JSONObject;Landroid/content/SharedPreferences;Ljava/lang/String;ZLjava/lang/String;)V

    invoke-interface {v3, v2}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_4
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Ljava/security/GeneralSecurityException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    return-object v14

    :catch_7
    move-exception v0

    move-object v3, v7

    goto :goto_2

    :catch_8
    move-exception v0

    move-object v6, v9

    :goto_5
    move-object/from16 v3, p2

    goto :goto_2

    :catch_9
    move-exception v0

    goto :goto_5

    :cond_8
    :try_start_5
    const-string v0, "authenticationHelper"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v15
    :try_end_5
    .catch Landroid/security/keystore/KeyPermanentlyInvalidatedException; {:try_start_5 .. :try_end_5} :catch_9
    .catch Ljava/security/GeneralSecurityException; {:try_start_5 .. :try_end_5} :catch_5
    .catch Lexpo/modules/kotlin/exception/CodedException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    :goto_6
    new-instance v3, Lexpo/modules/securestore/WriteException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v10}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v2, v5, v0}, Lexpo/modules/securestore/WriteException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    throw v3

    :goto_7
    throw v0

    :goto_8
    new-instance v3, Lexpo/modules/securestore/EncryptException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v10}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v2, v5, v0}, Lexpo/modules/securestore/EncryptException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/security/GeneralSecurityException;)V

    throw v3

    :goto_9
    if-nez v11, :cond_a

    const-string v0, "ExpoSecureStore"

    const-string v5, "Key has been invalidated, retrying with the key deleted"

    invoke-static {v0, v5}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    iput-object v15, v6, LRO1;->f:Ljava/lang/String;

    iput-object v15, v6, LRO1;->g:Ljava/lang/String;

    iput-object v15, v6, LRO1;->h:Lexpo/modules/securestore/SecureStoreOptions;

    iput-object v15, v6, LRO1;->i:Ljava/lang/String;

    iput-object v15, v6, LRO1;->j:Landroid/content/SharedPreferences;

    iput v13, v6, LRO1;->n:I

    const/4 v5, 0x1

    invoke-virtual/range {v1 .. v6}, LSO1;->o(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;ZLAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v12, :cond_9

    :goto_a
    return-object v12

    :cond_9
    :goto_b
    return-object v14

    :cond_a
    new-instance v1, Lexpo/modules/securestore/EncryptException;

    const-string v3, "Encryption Failed. The key "

    const-string v5, " has been permanently invalidated and cannot be reinitialized"

    invoke-static {v3, v2, v5}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4}, Lexpo/modules/securestore/SecureStoreOptions;->getKeychainService()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v3, v2, v4, v0}, Lexpo/modules/securestore/EncryptException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/security/GeneralSecurityException;)V

    throw v1
.end method
