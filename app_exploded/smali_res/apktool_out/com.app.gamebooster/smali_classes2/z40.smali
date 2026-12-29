.class public final Lz40;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lz40;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic g:I


# instance fields
.field public final c:Lv42;

.field public final d:Lv42;

.field public final e:Lv42;

.field public final f:Lv42;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ln11;-><init>()V

    new-instance v0, Lv40;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lv40;-><init>(Lz40;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lz40;->c:Lv42;

    new-instance v0, Lv40;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lv40;-><init>(Lz40;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lz40;->d:Lv42;

    new-instance v0, Lv40;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lv40;-><init>(Lz40;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lz40;->e:Lv42;

    new-instance v0, Lv40;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, Lv40;-><init>(Lz40;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lz40;->f:Lv42;

    return-void
.end method


# virtual methods
.method public final a()Lq11;
    .locals 40

    move-object/from16 v1, p0

    const-class v0, [B

    const-class v2, Lexpo/modules/fetch/NativeRequestInit;

    const-class v3, Ljava/net/URL;

    const-class v4, LTi2;

    const-class v5, Lkt1;

    const-string v6, "constructor"

    const-class v7, Ljava/lang/Integer;

    const-class v8, Ljava/util/List;

    const-class v9, Ljava/lang/Boolean;

    const-string v10, "get"

    const-class v11, Ljava/lang/Object;

    const-class v12, Lexpo/modules/fetch/NativeRequest;

    const-class v13, Ljava/lang/String;

    const-class v14, Lexpo/modules/fetch/NativeResponse;

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v16, v2

    const-class v2, Lz40;

    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ".ModuleDefinition"

    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v15, Ljava/lang/StringBuilder;

    move-object/from16 v17, v3

    const-string v3, "[ExpoModulesCore] "

    invoke-direct {v15, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v2, LXw;

    invoke-direct {v2, v1}, LXw;-><init>(Ln11;)V

    iget-object v3, v2, LXw;->l:Ljava/util/ArrayList;

    iget-object v15, v2, LXw;->m:Ljava/lang/Object;

    check-cast v15, Ln11;

    move-object/from16 v18, v7

    iget-object v7, v2, LXw;->o:Ljava/lang/Object;

    check-cast v7, Ljava/util/LinkedHashMap;

    move-object/from16 v19, v8

    const-string v8, "ExpoFetchModule"

    iput-object v8, v2, LXw;->k:Ljava/lang/String;

    sget-object v8, LA20;->a:LA20;

    move-object/from16 v20, v2

    new-instance v2, LWm;

    move-object/from16 v21, v9

    new-instance v9, Lx40;

    move-object/from16 v22, v11

    const/4 v11, 0x0

    invoke-direct {v9, v1, v11}, Lx40;-><init>(Lz40;I)V

    invoke-direct {v2, v8, v9}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v7, v8, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, LA20;->b:LA20;

    new-instance v8, LWm;

    new-instance v9, Lx40;

    const/4 v11, 0x1

    invoke-direct {v9, v1, v11}, Lx40;-><init>(Lz40;I)V

    invoke-direct {v8, v2, v9}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v7, v2, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v14}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v26

    new-instance v23, LXw;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v2, "Required value was null."

    if-eqz v15, :cond_22

    :try_start_1
    invoke-virtual {v15}, Ln11;->b()Lhg;

    move-result-object v24

    invoke-static/range {v26 .. v26}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v25

    sget-object v7, Lme;->a:LGV0;

    new-instance v7, Lkotlin/Pair;

    invoke-static {v14}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v8

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v7, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v8

    invoke-virtual {v8, v7}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lje;

    if-nez v7, :cond_0

    sget-object v7, LLH;->h:LLH;

    new-instance v11, Lje;

    new-instance v8, LqL0;

    move-object/from16 v29, v15

    invoke-static {v14}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v15

    move-object/from16 v30, v2

    const/4 v2, 0x0

    invoke-direct {v8, v15, v2, v7}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v2, 0x0

    invoke-direct {v11, v8, v2}, Lje;-><init>(LzF0;Lmg2;)V

    move-object/from16 v27, v11

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_c

    :cond_0
    move-object/from16 v30, v2

    move-object/from16 v29, v15

    move-object/from16 v27, v7

    :goto_0
    invoke-virtual/range {v20 .. v20}, LXw;->g()Lmg2;

    move-result-object v28

    invoke-direct/range {v23 .. v28}, LXw;-><init>(Lhg;Ljava/lang/String;LXD0;Lje;Lmg2;)V

    move-object/from16 v2, v23

    new-instance v7, Lr42;

    const/4 v8, 0x0

    new-array v11, v8, [Lje;

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v8

    invoke-static/range {v22 .. v22}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v15

    invoke-virtual {v8, v15}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LuI1;

    if-nez v8, :cond_1

    new-instance v8, LuI1;

    invoke-static/range {v22 .. v22}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v15

    invoke-direct {v8, v15}, LuI1;-><init>(LXD0;)V

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v15

    move-object/from16 v23, v12

    invoke-static/range {v22 .. v22}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-interface {v15, v12, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    move-object/from16 v23, v12

    :goto_1
    new-instance v12, Ly40;

    const/4 v15, 0x0

    invoke-direct {v12, v1, v15}, Ly40;-><init>(Lz40;I)V

    invoke-direct {v7, v6, v11, v8, v12}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    iput-object v7, v2, LXw;->o:Ljava/lang/Object;

    const-string v7, "startStreaming"

    invoke-static {v14, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    new-instance v8, LIi;

    const/4 v15, 0x0

    new-array v11, v15, [Lje;

    new-instance v12, LI;

    const/16 v15, 0xf

    invoke-direct {v12, v15}, LI;-><init>(I)V

    invoke-direct {v8, v7, v11, v12}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v24, v2

    move-object/from16 v25, v14

    goto :goto_3

    :cond_2
    invoke-virtual {v2}, LXw;->g()Lmg2;

    move-result-object v8

    new-instance v11, Lkotlin/Pair;

    invoke-static {v14}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v11, v12, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v12

    invoke-virtual {v12, v11}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lje;

    if-nez v11, :cond_3

    sget-object v11, LLH;->j:LLH;

    new-instance v12, Lje;

    new-instance v15, LqL0;

    move-object/from16 v24, v2

    invoke-static {v14}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v2

    move-object/from16 v25, v14

    const/4 v14, 0x0

    invoke-direct {v15, v2, v14, v11}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v12, v15, v8}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v11, v12

    goto :goto_2

    :cond_3
    move-object/from16 v24, v2

    move-object/from16 v25, v14

    :goto_2
    filled-new-array {v11}, [Lje;

    move-result-object v2

    new-instance v8, LMH;

    const/4 v11, 0x6

    invoke-direct {v8, v11}, LMH;-><init>(I)V

    new-instance v11, LIi;

    invoke-direct {v11, v7, v2, v8}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    move-object v8, v11

    :goto_3
    invoke-virtual/range {v24 .. v24}, LXw;->f()Ljava/util/LinkedHashMap;

    move-result-object v2

    invoke-interface {v2, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "cancelStreaming"

    invoke-virtual/range {v24 .. v24}, LXw;->g()Lmg2;

    move-result-object v7

    new-instance v8, Lkotlin/Pair;

    invoke-static/range {v25 .. v25}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v11

    invoke-direct {v8, v11, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v11

    invoke-virtual {v11, v8}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lje;

    if-nez v8, :cond_4

    sget-object v8, LLH;->k:LLH;

    new-instance v11, Lje;

    new-instance v12, LqL0;

    invoke-static/range {v25 .. v25}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v14

    const/4 v15, 0x0

    invoke-direct {v12, v14, v15, v8}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v11, v12, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v8, v11

    :cond_4
    new-instance v11, Lkotlin/Pair;

    invoke-static {v13}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v11, v12, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v12

    invoke-virtual {v12, v11}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lje;

    if-nez v11, :cond_5

    sget-object v11, LLH;->l:LLH;

    new-instance v12, Lje;

    new-instance v14, LqL0;

    invoke-static {v13}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v15

    move-object/from16 v26, v5

    const/4 v5, 0x0

    invoke-direct {v14, v15, v5, v11}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v12, v14, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v11, v12

    goto :goto_4

    :cond_5
    move-object/from16 v26, v5

    :goto_4
    filled-new-array {v8, v11}, [Lje;

    move-result-object v5

    new-instance v7, LMH;

    const/4 v8, 0x7

    invoke-direct {v7, v8}, LMH;-><init>(I)V

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    invoke-static {v4, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sget-object v12, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    sget-object v14, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    sget-object v15, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-eqz v11, :cond_6

    :try_start_2
    new-instance v11, Lmp;

    move-object/from16 v31, v8

    const/4 v8, 0x3

    invoke-direct {v11, v2, v5, v7, v8}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;I)V

    goto :goto_5

    :cond_6
    move-object/from16 v31, v8

    invoke-static {v4, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_7

    new-instance v11, Lmp;

    const/4 v8, 0x0

    invoke-direct {v11, v2, v5, v7, v8}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;I)V

    goto :goto_5

    :cond_7
    invoke-static {v4, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_8

    new-instance v11, Lmp;

    const/4 v8, 0x1

    invoke-direct {v11, v2, v5, v7, v8}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;I)V

    goto :goto_5

    :cond_8
    invoke-static {v4, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_9

    new-instance v11, Lmp;

    const/4 v8, 0x2

    invoke-direct {v11, v2, v5, v7, v8}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;I)V

    goto :goto_5

    :cond_9
    invoke-static {v4, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_a

    new-instance v11, Lmp;

    const/4 v8, 0x4

    invoke-direct {v11, v2, v5, v7, v8}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;I)V

    goto :goto_5

    :cond_a
    new-instance v11, LIi;

    invoke-direct {v11, v2, v5, v7}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    :goto_5
    invoke-virtual/range {v24 .. v24}, LXw;->f()Ljava/util/LinkedHashMap;

    move-result-object v5

    invoke-interface {v5, v2, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "bodyUsed"

    new-instance v5, Lyt1;

    invoke-virtual/range {v24 .. v24}, LXw;->h()Lje;

    move-result-object v7

    invoke-virtual {v7}, Lje;->a()LzF0;

    move-result-object v7

    invoke-direct {v5, v7, v2}, Lyt1;-><init>(LzF0;Ljava/lang/String;)V

    new-instance v7, Lr42;

    new-instance v8, Lje;

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v11

    invoke-direct {v8, v11}, Lje;-><init>(LzF0;)V

    filled-new-array {v8}, [Lje;

    move-result-object v8

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v11

    move-object/from16 v32, v13

    invoke-static/range {v21 .. v21}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-virtual {v11, v13}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LuI1;

    if-nez v11, :cond_b

    new-instance v11, LuI1;

    invoke-static/range {v21 .. v21}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-direct {v11, v13}, LuI1;-><init>(LXD0;)V

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v13

    move-object/from16 v33, v12

    invoke-static/range {v21 .. v21}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-interface {v13, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_6

    :cond_b
    move-object/from16 v33, v12

    :goto_6
    new-instance v12, LMH;

    const/16 v13, 0x8

    invoke-direct {v12, v13}, LMH;-><init>(I)V

    invoke-direct {v7, v10, v8, v11, v12}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v8

    invoke-virtual {v7, v8}, Lhe;->f(LzF0;)V

    invoke-virtual {v7}, Lhe;->e()V

    invoke-virtual {v5, v7}, Lxt1;->a(Lr42;)V

    invoke-virtual/range {v24 .. v24}, LXw;->i()Ljava/util/LinkedHashMap;

    move-result-object v7

    invoke-interface {v7, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "_rawHeaders"

    new-instance v5, Lyt1;

    invoke-virtual/range {v24 .. v24}, LXw;->h()Lje;

    move-result-object v7

    invoke-virtual {v7}, Lje;->a()LzF0;

    move-result-object v7

    invoke-direct {v5, v7, v2}, Lyt1;-><init>(LzF0;Ljava/lang/String;)V

    new-instance v7, Lr42;

    new-instance v8, Lje;

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v11

    invoke-direct {v8, v11}, Lje;-><init>(LzF0;)V

    filled-new-array {v8}, [Lje;

    move-result-object v8

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v11

    invoke-static/range {v19 .. v19}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LuI1;

    if-nez v11, :cond_c

    new-instance v11, LuI1;

    invoke-static/range {v19 .. v19}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v11, v12}, LuI1;-><init>(LXD0;)V

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v12

    invoke-static/range {v19 .. v19}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-interface {v12, v13, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    new-instance v12, LMH;

    const/16 v13, 0x9

    invoke-direct {v12, v13}, LMH;-><init>(I)V

    invoke-direct {v7, v10, v8, v11, v12}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v8

    invoke-virtual {v7, v8}, Lhe;->f(LzF0;)V

    invoke-virtual {v7}, Lhe;->e()V

    invoke-virtual {v5, v7}, Lxt1;->a(Lr42;)V

    invoke-virtual/range {v24 .. v24}, LXw;->i()Ljava/util/LinkedHashMap;

    move-result-object v7

    invoke-interface {v7, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "status"

    new-instance v5, Lyt1;

    invoke-virtual/range {v24 .. v24}, LXw;->h()Lje;

    move-result-object v7

    invoke-virtual {v7}, Lje;->a()LzF0;

    move-result-object v7

    invoke-direct {v5, v7, v2}, Lyt1;-><init>(LzF0;Ljava/lang/String;)V

    new-instance v7, Lr42;

    new-instance v8, Lje;

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v11

    invoke-direct {v8, v11}, Lje;-><init>(LzF0;)V

    filled-new-array {v8}, [Lje;

    move-result-object v8

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v11

    invoke-static/range {v18 .. v18}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LuI1;

    if-nez v11, :cond_d

    new-instance v11, LuI1;

    invoke-static/range {v18 .. v18}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v11, v12}, LuI1;-><init>(LXD0;)V

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v12

    invoke-static/range {v18 .. v18}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-interface {v12, v13, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_d
    new-instance v12, LMH;

    const/16 v13, 0xa

    invoke-direct {v12, v13}, LMH;-><init>(I)V

    invoke-direct {v7, v10, v8, v11, v12}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v8

    invoke-virtual {v7, v8}, Lhe;->f(LzF0;)V

    invoke-virtual {v7}, Lhe;->e()V

    invoke-virtual {v5, v7}, Lxt1;->a(Lr42;)V

    invoke-virtual/range {v24 .. v24}, LXw;->i()Ljava/util/LinkedHashMap;

    move-result-object v7

    invoke-interface {v7, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "statusText"

    new-instance v5, Lyt1;

    invoke-virtual/range {v24 .. v24}, LXw;->h()Lje;

    move-result-object v7

    invoke-virtual {v7}, Lje;->a()LzF0;

    move-result-object v7

    invoke-direct {v5, v7, v2}, Lyt1;-><init>(LzF0;Ljava/lang/String;)V

    new-instance v7, Lr42;

    new-instance v8, Lje;

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v11

    invoke-direct {v8, v11}, Lje;-><init>(LzF0;)V

    filled-new-array {v8}, [Lje;

    move-result-object v8

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v11

    invoke-static/range {v32 .. v32}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LuI1;

    if-nez v11, :cond_e

    new-instance v11, LuI1;

    invoke-static/range {v32 .. v32}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v11, v12}, LuI1;-><init>(LXD0;)V

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v12

    invoke-static/range {v32 .. v32}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-interface {v12, v13, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_e
    new-instance v12, LMH;

    const/16 v13, 0xb

    invoke-direct {v12, v13}, LMH;-><init>(I)V

    invoke-direct {v7, v10, v8, v11, v12}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v8

    invoke-virtual {v7, v8}, Lhe;->f(LzF0;)V

    invoke-virtual {v7}, Lhe;->e()V

    invoke-virtual {v5, v7}, Lxt1;->a(Lr42;)V

    invoke-virtual/range {v24 .. v24}, LXw;->i()Ljava/util/LinkedHashMap;

    move-result-object v7

    invoke-interface {v7, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "url"

    new-instance v5, Lyt1;

    invoke-virtual/range {v24 .. v24}, LXw;->h()Lje;

    move-result-object v7

    invoke-virtual {v7}, Lje;->a()LzF0;

    move-result-object v7

    invoke-direct {v5, v7, v2}, Lyt1;-><init>(LzF0;Ljava/lang/String;)V

    new-instance v7, Lr42;

    new-instance v8, Lje;

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v11

    invoke-direct {v8, v11}, Lje;-><init>(LzF0;)V

    filled-new-array {v8}, [Lje;

    move-result-object v8

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v11

    invoke-static/range {v32 .. v32}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LuI1;

    if-nez v11, :cond_f

    new-instance v11, LuI1;

    invoke-static/range {v32 .. v32}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v11, v12}, LuI1;-><init>(LXD0;)V

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v12

    invoke-static/range {v32 .. v32}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-interface {v12, v13, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f
    new-instance v12, LMH;

    const/16 v13, 0xc

    invoke-direct {v12, v13}, LMH;-><init>(I)V

    invoke-direct {v7, v10, v8, v11, v12}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v8

    invoke-virtual {v7, v8}, Lhe;->f(LzF0;)V

    invoke-virtual {v7}, Lhe;->e()V

    invoke-virtual {v5, v7}, Lxt1;->a(Lr42;)V

    invoke-virtual/range {v24 .. v24}, LXw;->i()Ljava/util/LinkedHashMap;

    move-result-object v7

    invoke-interface {v7, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "redirected"

    new-instance v5, Lyt1;

    invoke-virtual/range {v24 .. v24}, LXw;->h()Lje;

    move-result-object v7

    invoke-virtual {v7}, Lje;->a()LzF0;

    move-result-object v7

    invoke-direct {v5, v7, v2}, Lyt1;-><init>(LzF0;Ljava/lang/String;)V

    new-instance v7, Lr42;

    new-instance v8, Lje;

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v11

    invoke-direct {v8, v11}, Lje;-><init>(LzF0;)V

    filled-new-array {v8}, [Lje;

    move-result-object v8

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v11

    invoke-static/range {v21 .. v21}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LuI1;

    if-nez v11, :cond_10

    new-instance v11, LuI1;

    invoke-static/range {v21 .. v21}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    invoke-direct {v11, v12}, LuI1;-><init>(LXD0;)V

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v12

    invoke-static/range {v21 .. v21}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v13

    invoke-interface {v12, v13, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_10
    new-instance v12, LMH;

    const/16 v13, 0xd

    invoke-direct {v12, v13}, LMH;-><init>(I)V

    invoke-direct {v7, v10, v8, v11, v12}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v5}, Lyt1;->b()LzF0;

    move-result-object v8

    invoke-virtual {v7, v8}, Lhe;->f(LzF0;)V

    invoke-virtual {v7}, Lhe;->e()V

    invoke-virtual {v5, v7}, Lxt1;->a(Lr42;)V

    invoke-virtual/range {v24 .. v24}, LXw;->i()Ljava/util/LinkedHashMap;

    move-result-object v7

    invoke-interface {v7, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "arrayBuffer"

    new-instance v5, LIi;

    invoke-virtual/range {v24 .. v24}, LXw;->g()Lmg2;

    move-result-object v7

    new-instance v8, Lkotlin/Pair;

    invoke-static/range {v25 .. v25}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v8, v10, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v10

    invoke-virtual {v10, v8}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lje;

    if-nez v8, :cond_11

    sget-object v8, LLH;->m:LLH;

    new-instance v10, Lje;

    new-instance v11, LqL0;

    invoke-static/range {v25 .. v25}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    const/4 v13, 0x0

    invoke-direct {v11, v12, v13, v8}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v10, v11, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v8, v10

    :cond_11
    filled-new-array {v8}, [Lje;

    move-result-object v7

    new-instance v8, LI;

    const/16 v10, 0x10

    invoke-direct {v8, v10}, LI;-><init>(I)V

    invoke-direct {v5, v2, v7, v8}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual/range {v24 .. v24}, LXw;->f()Ljava/util/LinkedHashMap;

    move-result-object v7

    invoke-interface {v7, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "text"

    new-instance v5, LIi;

    invoke-virtual/range {v24 .. v24}, LXw;->g()Lmg2;

    move-result-object v7

    new-instance v8, Lkotlin/Pair;

    invoke-static/range {v25 .. v25}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v8, v10, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v10

    invoke-virtual {v10, v8}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lje;

    if-nez v8, :cond_12

    sget-object v8, LLH;->n:LLH;

    new-instance v10, Lje;

    new-instance v11, LqL0;

    invoke-static/range {v25 .. v25}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    const/4 v13, 0x0

    invoke-direct {v11, v12, v13, v8}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v10, v11, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v8, v10

    :cond_12
    filled-new-array {v8}, [Lje;

    move-result-object v7

    new-instance v8, LI;

    const/16 v10, 0x11

    invoke-direct {v8, v10}, LI;-><init>(I)V

    invoke-direct {v5, v2, v7, v8}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual/range {v24 .. v24}, LXw;->f()Ljava/util/LinkedHashMap;

    move-result-object v7

    invoke-interface {v7, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual/range {v24 .. v24}, LXw;->c()Lcx;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static/range {v23 .. v23}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v37

    new-instance v34, LXw;

    if-eqz v29, :cond_21

    invoke-virtual/range {v29 .. v29}, Ln11;->b()Lhg;

    move-result-object v35

    invoke-static/range {v37 .. v37}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v36

    new-instance v2, Lkotlin/Pair;

    invoke-static/range {v23 .. v23}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v5

    invoke-direct {v2, v5, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v5

    invoke-virtual {v5, v2}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lje;

    if-nez v2, :cond_13

    sget-object v2, LLH;->i:LLH;

    new-instance v5, Lje;

    new-instance v7, LqL0;

    invoke-static/range {v23 .. v23}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v8

    const/4 v13, 0x0

    invoke-direct {v7, v8, v13, v2}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v2, 0x0

    invoke-direct {v5, v7, v2}, Lje;-><init>(LzF0;Lmg2;)V

    move-object/from16 v38, v5

    goto :goto_7

    :cond_13
    move-object/from16 v38, v2

    :goto_7
    invoke-virtual/range {v20 .. v20}, LXw;->g()Lmg2;

    move-result-object v39

    invoke-direct/range {v34 .. v39}, LXw;-><init>(Lhg;Ljava/lang/String;LXD0;Lje;Lmg2;)V

    move-object/from16 v2, v34

    new-instance v5, Lr42;

    invoke-virtual {v2}, LXw;->g()Lmg2;

    move-result-object v7

    new-instance v8, Lkotlin/Pair;

    invoke-static/range {v25 .. v25}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v8, v10, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v10

    invoke-virtual {v10, v8}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lje;

    if-nez v8, :cond_14

    sget-object v8, LLH;->t:LLH;

    new-instance v10, Lje;

    new-instance v11, LqL0;

    invoke-static/range {v25 .. v25}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    const/4 v13, 0x0

    invoke-direct {v11, v12, v13, v8}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v10, v11, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v8, v10

    :cond_14
    filled-new-array {v8}, [Lje;

    move-result-object v7

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v8

    invoke-static/range {v22 .. v22}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-virtual {v8, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LuI1;

    if-nez v8, :cond_15

    new-instance v8, LuI1;

    invoke-static/range {v22 .. v22}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v8, v10}, LuI1;-><init>(LXD0;)V

    invoke-static {}, LvI1;->a()Ljava/util/LinkedHashMap;

    move-result-object v10

    invoke-static/range {v22 .. v22}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v11

    invoke-interface {v10, v11, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_15
    new-instance v10, Ly40;

    const/4 v11, 0x1

    invoke-direct {v10, v1, v11}, Ly40;-><init>(Lz40;I)V

    invoke-direct {v5, v6, v7, v8, v10}, Lr42;-><init>(Ljava/lang/String;[Lje;LuI1;Lkotlin/jvm/functions/Function1;)V

    iput-object v5, v2, LXw;->o:Ljava/lang/Object;

    const-string v5, "start"

    new-instance v6, LIi;

    invoke-virtual {v2}, LXw;->g()Lmg2;

    move-result-object v7

    new-instance v8, Lkotlin/Pair;

    invoke-static/range {v23 .. v23}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v10

    invoke-direct {v8, v10, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v10

    invoke-virtual {v10, v8}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lje;

    if-nez v8, :cond_16

    sget-object v8, LLH;->p:LLH;

    new-instance v10, Lje;

    new-instance v11, LqL0;

    invoke-static/range {v23 .. v23}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v12

    const/4 v13, 0x0

    invoke-direct {v11, v12, v13, v8}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v10, v11, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v8, v10

    :cond_16
    new-instance v10, Lkotlin/Pair;

    invoke-static/range {v17 .. v17}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v11

    invoke-direct {v10, v11, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v11

    invoke-virtual {v11, v10}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lje;

    if-nez v10, :cond_17

    sget-object v10, LLH;->q:LLH;

    new-instance v11, Lje;

    new-instance v12, LqL0;

    invoke-static/range {v17 .. v17}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v13

    move-object/from16 v34, v2

    const/4 v2, 0x0

    invoke-direct {v12, v13, v2, v10}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v11, v12, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v10, v11

    goto :goto_8

    :cond_17
    move-object/from16 v34, v2

    :goto_8
    new-instance v2, Lkotlin/Pair;

    invoke-static/range {v16 .. v16}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v11

    invoke-direct {v2, v11, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v11

    invoke-virtual {v11, v2}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lje;

    if-nez v2, :cond_18

    sget-object v2, LLH;->r:LLH;

    new-instance v11, Lje;

    new-instance v12, LqL0;

    invoke-static/range {v16 .. v16}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v13

    move-object/from16 v16, v3

    const/4 v3, 0x0

    invoke-direct {v12, v13, v3, v2}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v11, v12, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v2, v11

    goto :goto_9

    :cond_18
    move-object/from16 v16, v3

    :goto_9
    new-instance v3, Lkotlin/Pair;

    invoke-static {v0}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v11

    sget-object v12, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v3, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v11

    invoke-virtual {v11, v3}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lje;

    if-nez v3, :cond_19

    sget-object v3, LLH;->s:LLH;

    new-instance v11, Lje;

    new-instance v12, LqL0;

    invoke-static {v0}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v0

    const/4 v13, 0x1

    invoke-direct {v12, v0, v13, v3}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v11, v12, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v3, v11

    :cond_19
    filled-new-array {v8, v10, v2, v3}, [Lje;

    move-result-object v0

    new-instance v2, Lgh;

    const/4 v3, 0x5

    invoke-direct {v2, v1, v3}, Lgh;-><init>(Ln11;I)V

    invoke-direct {v6, v5, v0, v2}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual/range {v34 .. v34}, LXw;->f()Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-interface {v0, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "cancel"

    move-object/from16 v3, v23

    move-object/from16 v2, v26

    invoke-static {v3, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1a

    new-instance v2, LIi;

    const/4 v13, 0x0

    new-array v3, v13, [Lje;

    new-instance v4, LI;

    const/16 v5, 0x12

    invoke-direct {v4, v5}, LI;-><init>(I)V

    invoke-direct {v2, v0, v3, v4}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function2;)V

    goto/16 :goto_b

    :cond_1a
    invoke-virtual/range {v34 .. v34}, LXw;->g()Lmg2;

    move-result-object v2

    new-instance v5, Lkotlin/Pair;

    invoke-static {v3}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-direct {v5, v6, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {}, Lme;->a()LGV0;

    move-result-object v6

    invoke-virtual {v6, v5}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lje;

    if-nez v5, :cond_1b

    sget-object v5, LLH;->o:LLH;

    new-instance v6, Lje;

    new-instance v7, LqL0;

    invoke-static {v3}, LIF1;->a(Ljava/lang/Class;)LXD0;

    move-result-object v3

    const/4 v13, 0x0

    invoke-direct {v7, v3, v13, v5}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v6, v7, v2}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v5, v6

    :cond_1b
    filled-new-array {v5}, [Lje;

    move-result-object v2

    new-instance v3, LMH;

    const/16 v5, 0xe

    invoke-direct {v3, v5}, LMH;-><init>(I)V

    move-object/from16 v5, v31

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1c

    new-instance v4, Lmp;

    const/4 v8, 0x3

    invoke-direct {v4, v0, v2, v3, v8}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;I)V

    :goto_a
    move-object v2, v4

    goto :goto_b

    :cond_1c
    invoke-static {v4, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1d

    new-instance v4, Lmp;

    const/4 v13, 0x0

    invoke-direct {v4, v0, v2, v3, v13}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;I)V

    goto :goto_a

    :cond_1d
    invoke-static {v4, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1e

    new-instance v4, Lmp;

    const/4 v8, 0x1

    invoke-direct {v4, v0, v2, v3, v8}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;I)V

    goto :goto_a

    :cond_1e
    move-object/from16 v5, v33

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1f

    new-instance v4, Lmp;

    const/4 v8, 0x2

    invoke-direct {v4, v0, v2, v3, v8}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;I)V

    goto :goto_a

    :cond_1f
    move-object/from16 v5, v32

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_20

    new-instance v4, Lmp;

    const/4 v8, 0x4

    invoke-direct {v4, v0, v2, v3, v8}, Lmp;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;I)V

    goto :goto_a

    :cond_20
    new-instance v4, LIi;

    invoke-direct {v4, v0, v2, v3}, LIi;-><init>(Ljava/lang/String;[Lje;Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    :goto_b
    invoke-virtual/range {v34 .. v34}, LXw;->f()Ljava/util/LinkedHashMap;

    move-result-object v3

    invoke-interface {v3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual/range {v34 .. v34}, LXw;->c()Lcx;

    move-result-object v0

    move-object/from16 v2, v16

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual/range {v20 .. v20}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-static {}, Lth0;->s()V

    return-object v0

    :cond_21
    :try_start_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    move-object/from16 v2, v30

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_22
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_c
    invoke-static {}, Lth0;->s()V

    throw v0
.end method

.method public final d()Lcom/facebook/react/bridge/ReactContext;
    .locals 1

    invoke-virtual {p0}, Ln11;->b()Lhg;

    move-result-object v0

    invoke-virtual {v0}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    new-instance v0, Lexpo/modules/kotlin/exception/Exceptions$ReactContextLost;

    invoke-direct {v0}, Lexpo/modules/kotlin/exception/Exceptions$ReactContextLost;-><init>()V

    throw v0
.end method
