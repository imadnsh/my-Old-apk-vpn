.class public final Lexpo/modules/crypto/b;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lexpo/modules/crypto/b;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo-crypto_release"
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


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ln11;-><init>()V

    new-instance v0, Ly2;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, Ly2;-><init>(I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lexpo/modules/crypto/b;->c:Lv42;

    return-void
.end method

.method public static final d(Lexpo/modules/crypto/b;Lexpo/modules/crypto/DigestAlgorithm;Ljava/lang/String;Lexpo/modules/crypto/DigestOptions;)Ljava/lang/String;
    .locals 0

    invoke-virtual {p1}, Lexpo/modules/crypto/DigestAlgorithm;->getValue()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object p0

    sget-object p1, Lfw;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p2, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    const-string p2, "getBytes(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/security/MessageDigest;->update([B)V

    invoke-virtual {p0}, Ljava/security/MessageDigest;->digest()[B

    move-result-object p0

    const-string p1, "digest(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3}, Lexpo/modules/crypto/DigestOptions;->getEncoding()Lexpo/modules/crypto/DigestOptions$Encoding;

    move-result-object p1

    sget-object p2, Lexpo/modules/crypto/a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p2, p1

    const/4 p2, 0x1

    const/4 p3, 0x2

    if-eq p1, p2, :cond_1

    if-ne p1, p3, :cond_0

    new-instance p1, LEb;

    const/16 p2, 0x10

    invoke-direct {p1, p2}, LEb;-><init>(I)V

    const/16 p2, 0x1e

    const-string p3, ""

    invoke-static {p0, p3, p1, p2}, Lli;->E0([BLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_1
    invoke-static {p0, p3}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p0
.end method

.method public static final e(Lexpo/modules/crypto/b;I)Ljava/lang/String;
    .locals 0

    new-array p1, p1, [B

    iget-object p0, p0, Lexpo/modules/crypto/b;->c:Lv42;

    invoke-virtual {p0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/security/SecureRandom;

    invoke-virtual {p0, p1}, Ljava/security/SecureRandom;->nextBytes([B)V

    const/4 p0, 0x2

    invoke-static {p1, p0}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object p0

    const-string p1, "encodeToString(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method


# virtual methods
.method public final a()Lq11;
    .locals 31

    move-object/from16 v1, p0

    const-class v0, Ljava/lang/Object;

    const-class v2, Lexpo/modules/crypto/DigestOptions;

    const-class v3, Ljava/lang/Integer;

    const-class v4, LTi2;

    const-class v5, LYg2;

    const-class v6, Lexpo/modules/crypto/DigestAlgorithm;

    const-class v7, Ljava/lang/String;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-class v9, Lexpo/modules/crypto/b;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v9, ".ModuleDefinition"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "[ExpoModulesCore] "

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v8, LXw;

    const/4 v9, 0x0

    invoke-direct {v8, v1, v9}, LXw;-><init>(Ln11;Z)V

    iget-object v10, v8, LXw;->f:Ljava/util/LinkedHashMap;

    iget-object v11, v8, LXw;->d:Ljava/util/LinkedHashMap;

    const-string v12, "ExpoCrypto"

    iput-object v12, v8, LXw;->k:Ljava/lang/String;

    const-string v12, "digestString"

    new-instance v13, Lr42;

    sget-object v14, Lme;->a:LGV0;

    new-instance v14, Lkotlin/Pair;

    sget-object v15, LIF1;->a:LJF1;

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    move-object/from16 v16, v8

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v14, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v9, Lme;->a:LGV0;

    invoke-virtual {v9, v14}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lje;

    move-object/from16 v17, v14

    if-nez v17, :cond_0

    sget-object v14, Lhh;->B:Lhh;

    move-object/from16 v18, v0

    new-instance v0, Lje;

    move-object/from16 v19, v4

    new-instance v4, LqL0;

    move-object/from16 v20, v5

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    move-object/from16 v21, v3

    const/4 v3, 0x0

    invoke-direct {v4, v5, v3, v14}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v3, 0x0

    invoke-direct {v0, v4, v3}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v14, v0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_9

    :cond_0
    move-object/from16 v18, v0

    move-object/from16 v21, v3

    move-object/from16 v19, v4

    move-object/from16 v20, v5

    move-object/from16 v14, v17

    :goto_0
    new-instance v0, Lkotlin/Pair;

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-direct {v0, v3, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v0}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lje;

    if-nez v0, :cond_1

    sget-object v0, Lhh;->C:Lhh;

    new-instance v3, Lje;

    new-instance v4, LqL0;

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    move-object/from16 v17, v10

    const/4 v10, 0x0

    invoke-direct {v4, v5, v10, v0}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v0, 0x0

    invoke-direct {v3, v4, v0}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v0, v3

    goto :goto_1

    :cond_1
    move-object/from16 v17, v10

    :goto_1
    new-instance v3, Lkotlin/Pair;

    invoke-virtual {v15, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-direct {v3, v4, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v3}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lje;

    if-nez v3, :cond_2

    sget-object v3, Lhh;->D:Lhh;

    new-instance v4, Lje;

    new-instance v5, LqL0;

    invoke-virtual {v15, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    move-object/from16 v22, v2

    const/4 v2, 0x0

    invoke-direct {v5, v10, v2, v3}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v3, 0x0

    invoke-direct {v4, v5, v3}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v3, v4

    goto :goto_2

    :cond_2
    move-object/from16 v22, v2

    :goto_2
    filled-new-array {v14, v0, v3}, [Lje;

    move-result-object v0

    sget-object v2, LvI1;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LuI1;

    if-nez v3, :cond_3

    new-instance v3, LuI1;

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-direct {v3, v4}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    new-instance v4, LKH;

    const/4 v5, 0x2

    invoke-direct {v4, v1, v5}, LKH;-><init>(Lexpo/modules/crypto/b;I)V

    invoke-direct {v13, v12, v0, v3, v4}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v11, v12, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v24, "digestStringAsync"

    new-instance v0, Lkotlin/Pair;

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-direct {v0, v3, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v0}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lje;

    if-nez v0, :cond_4

    sget-object v0, Lhh;->v:Lhh;

    new-instance v3, Lje;

    new-instance v4, LqL0;

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    const/4 v10, 0x0

    invoke-direct {v4, v5, v10, v0}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v0, 0x0

    invoke-direct {v3, v4, v0}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v0, v3

    :cond_4
    new-instance v3, Lkotlin/Pair;

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-direct {v3, v4, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v3}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lje;

    if-nez v3, :cond_5

    sget-object v3, Lhh;->w:Lhh;

    new-instance v4, Lje;

    new-instance v5, LqL0;

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    const/4 v12, 0x0

    invoke-direct {v5, v10, v12, v3}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v3, 0x0

    invoke-direct {v4, v5, v3}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v3, v4

    :cond_5
    new-instance v4, Lkotlin/Pair;

    move-object/from16 v5, v22

    invoke-virtual {v15, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v4, v10, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v4}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lje;

    if-nez v4, :cond_6

    sget-object v4, Lhh;->x:Lhh;

    new-instance v10, Lje;

    new-instance v12, LqL0;

    invoke-virtual {v15, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    const/4 v13, 0x0

    invoke-direct {v12, v5, v13, v4}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v4, 0x0

    invoke-direct {v10, v12, v4}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v4, v10

    :cond_6
    filled-new-array {v0, v3, v4}, [Lje;

    move-result-object v25

    new-instance v0, LKH;

    const/4 v10, 0x0

    invoke-direct {v0, v1, v10}, LKH;-><init>(Lexpo/modules/crypto/b;I)V

    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    invoke-virtual {v7, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v5, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    sget-object v10, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    sget-object v12, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-eqz v4, :cond_7

    :try_start_1
    new-instance v23, Lmp;

    const/16 v27, 0x0

    const/16 v28, 0x3

    move-object/from16 v26, v0

    invoke-direct/range {v23 .. v28}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_3
    move-object/from16 v4, v17

    move-object/from16 v14, v23

    move-object/from16 v0, v24

    goto :goto_4

    :cond_7
    move-object/from16 v26, v0

    invoke-virtual {v7, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v23, Lmp;

    const/16 v27, 0x0

    const/16 v28, 0x0

    invoke-direct/range {v23 .. v28}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_3

    :cond_8
    invoke-virtual {v7, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    new-instance v23, Lmp;

    const/16 v27, 0x0

    const/16 v28, 0x1

    invoke-direct/range {v23 .. v28}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_3

    :cond_9
    invoke-virtual {v7, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    new-instance v23, Lmp;

    const/16 v27, 0x0

    const/16 v28, 0x2

    invoke-direct/range {v23 .. v28}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_3

    :cond_a
    invoke-virtual {v7, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    new-instance v23, Lmp;

    const/16 v27, 0x0

    const/16 v28, 0x4

    invoke-direct/range {v23 .. v28}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v24

    move-object/from16 v4, v17

    move-object/from16 v14, v23

    goto :goto_4

    :cond_b
    move-object/from16 v0, v24

    move-object/from16 v4, v25

    move-object/from16 v13, v26

    new-instance v14, LIi;

    invoke-direct {v14, v0, v4, v13}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v4, v17

    :goto_4
    invoke-interface {v4, v0, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "getRandomBase64String"

    new-instance v13, Lr42;

    new-instance v14, Lkotlin/Pair;

    move-object/from16 v17, v6

    move-object/from16 v6, v21

    move-object/from16 v21, v4

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-direct {v14, v4, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v14}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lje;

    if-nez v4, :cond_c

    sget-object v4, Lhh;->E:Lhh;

    new-instance v14, Lje;

    move-object/from16 v22, v5

    new-instance v5, LqL0;

    move-object/from16 v23, v10

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    move-object/from16 v24, v12

    const/4 v12, 0x0

    invoke-direct {v5, v10, v12, v4}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v4, 0x0

    invoke-direct {v14, v5, v4}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v4, v14

    goto :goto_5

    :cond_c
    move-object/from16 v22, v5

    move-object/from16 v23, v10

    move-object/from16 v24, v12

    :goto_5
    filled-new-array {v4}, [Lje;

    move-result-object v4

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LuI1;

    if-nez v5, :cond_d

    new-instance v5, LuI1;

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v5, v10}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-interface {v2, v10, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_d
    new-instance v10, LKH;

    const/4 v12, 0x3

    invoke-direct {v10, v1, v12}, LKH;-><init>(Lexpo/modules/crypto/b;I)V

    invoke-direct {v13, v0, v4, v5, v10}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v11, v0, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "getRandomBase64StringAsync"

    const-class v4, Lkt1;

    invoke-virtual {v6, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_e

    new-instance v3, LIi;

    const/4 v10, 0x0

    new-array v4, v10, [Lje;

    new-instance v5, Lgh;

    invoke-direct {v5, v1, v12}, Lgh;-><init>(Ln11;I)V

    invoke-direct {v3, v0, v4, v5}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    :goto_6
    move-object/from16 v4, v21

    goto/16 :goto_8

    :cond_e
    new-instance v4, Lkotlin/Pair;

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    invoke-direct {v4, v5, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v4}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lje;

    if-nez v4, :cond_f

    sget-object v4, Lhh;->y:Lhh;

    new-instance v5, Lje;

    new-instance v10, LqL0;

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    const/4 v12, 0x0

    invoke-direct {v10, v6, v12, v4}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v4, 0x0

    invoke-direct {v5, v10, v4}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v4, v5

    :cond_f
    filled-new-array {v4}, [Lje;

    move-result-object v27

    new-instance v4, LKH;

    const/4 v5, 0x1

    invoke-direct {v4, v1, v5}, LKH;-><init>(Lexpo/modules/crypto/b;I)V

    invoke-virtual {v7, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_10

    new-instance v25, Lmp;

    const/16 v29, 0x0

    const/16 v30, 0x3

    move-object/from16 v26, v0

    move-object/from16 v28, v4

    invoke-direct/range {v25 .. v30}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    :goto_7
    move-object/from16 v3, v25

    move-object/from16 v0, v26

    goto :goto_6

    :cond_10
    move-object/from16 v26, v0

    move-object/from16 v28, v4

    move-object/from16 v0, v24

    invoke-virtual {v7, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    new-instance v25, Lmp;

    const/16 v29, 0x0

    const/16 v30, 0x0

    invoke-direct/range {v25 .. v30}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_7

    :cond_11
    move-object/from16 v0, v23

    invoke-virtual {v7, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    new-instance v25, Lmp;

    const/16 v29, 0x0

    const/16 v30, 0x1

    invoke-direct/range {v25 .. v30}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_7

    :cond_12
    move-object/from16 v0, v22

    invoke-virtual {v7, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    new-instance v25, Lmp;

    const/16 v29, 0x0

    const/16 v30, 0x2

    invoke-direct/range {v25 .. v30}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    goto :goto_7

    :cond_13
    invoke-virtual {v7, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    new-instance v25, Lmp;

    const/16 v29, 0x0

    const/16 v30, 0x4

    invoke-direct/range {v25 .. v30}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;ZI)V

    move-object/from16 v0, v26

    move-object/from16 v3, v25

    goto/16 :goto_6

    :cond_14
    move-object/from16 v0, v26

    move-object/from16 v3, v27

    move-object/from16 v4, v28

    new-instance v5, LIi;

    invoke-direct {v5, v0, v3, v4}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object v3, v5

    goto/16 :goto_6

    :goto_8
    invoke-interface {v4, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "getRandomValues"

    new-instance v3, Lr42;

    new-instance v4, Lkotlin/Pair;

    move-object/from16 v5, v20

    invoke-virtual {v15, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-direct {v4, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v4}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lje;

    if-nez v4, :cond_15

    sget-object v4, LLH;->b:LLH;

    new-instance v6, Lje;

    new-instance v7, LqL0;

    invoke-virtual {v15, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    const/4 v12, 0x0

    invoke-direct {v7, v10, v12, v4}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v4, 0x0

    invoke-direct {v6, v7, v4}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v4, v6

    :cond_15
    filled-new-array {v4}, [Lje;

    move-result-object v4

    move-object/from16 v6, v19

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    invoke-virtual {v2, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LuI1;

    if-nez v7, :cond_16

    new-instance v7, LuI1;

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v7, v10}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-interface {v2, v10, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_16
    new-instance v10, LKH;

    const/4 v12, 0x4

    invoke-direct {v10, v1, v12}, LKH;-><init>(Lexpo/modules/crypto/b;I)V

    invoke-direct {v3, v0, v4, v7, v10}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v11, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "digest"

    new-instance v3, Lr42;

    new-instance v4, Lkotlin/Pair;

    move-object/from16 v7, v17

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v4, v10, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v4}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lje;

    if-nez v4, :cond_17

    sget-object v4, LLH;->c:LLH;

    new-instance v10, Lje;

    new-instance v12, LqL0;

    invoke-virtual {v15, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    const/4 v13, 0x0

    invoke-direct {v12, v7, v13, v4}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v4, 0x0

    invoke-direct {v10, v12, v4}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v4, v10

    :cond_17
    new-instance v7, Lkotlin/Pair;

    invoke-virtual {v15, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v7, v10, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v7}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lje;

    if-nez v7, :cond_18

    sget-object v7, Lhh;->z:Lhh;

    new-instance v10, Lje;

    new-instance v12, LqL0;

    invoke-virtual {v15, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    const/4 v14, 0x0

    invoke-direct {v12, v13, v14, v7}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v7, 0x0

    invoke-direct {v10, v12, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v7, v10

    :cond_18
    new-instance v10, Lkotlin/Pair;

    invoke-virtual {v15, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v10, v12, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v9, v10}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lje;

    if-nez v8, :cond_19

    sget-object v8, Lhh;->A:Lhh;

    new-instance v9, Lje;

    new-instance v10, LqL0;

    invoke-virtual {v15, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    const/4 v12, 0x0

    invoke-direct {v10, v5, v12, v8}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v5, 0x0

    invoke-direct {v9, v10, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v8, v9

    :cond_19
    filled-new-array {v4, v7, v8}, [Lje;

    move-result-object v4

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LuI1;

    if-nez v5, :cond_1a

    new-instance v5, LuI1;

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    invoke-direct {v5, v7}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v15, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-interface {v2, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1a
    new-instance v6, LOF1;

    const/16 v7, 0x1d

    invoke-direct {v6, v1, v7}, LOF1;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v3, v0, v4, v5, v6}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v11, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "randomUUID"

    new-instance v3, Lr42;

    const/4 v12, 0x0

    new-array v4, v12, [Lje;

    move-object/from16 v5, v18

    invoke-virtual {v15, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-virtual {v2, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LuI1;

    if-nez v6, :cond_1b

    new-instance v6, LuI1;

    invoke-virtual {v15, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    invoke-direct {v6, v7}, LuI1;-><init>(LXD0;)V

    invoke-virtual {v15, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    invoke-interface {v2, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1b
    new-instance v2, LMH;

    const/4 v12, 0x0

    invoke-direct {v2, v12}, LMH;-><init>(I)V

    invoke-direct {v3, v0, v4, v6, v2}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v11, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual/range {v16 .. v16}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_9
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method
