.class public final LyO0;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "LyO0;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "expo-linear-gradient_release"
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
    .locals 17

    const-class v0, Ljava/lang/Boolean;

    const-class v1, [I

    const-class v2, LzO0;

    const-class v3, Lkotlin/Pair;

    const-class v4, [F

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-class v6, LyO0;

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

    move-object/from16 v7, p0

    invoke-direct {v5, v7, v6}, LXw;-><init>(Ln11;Z)V

    const-string v8, "ExpoLinearGradient"

    iput-object v8, v5, LXw;->k:Ljava/lang/String;

    sget-object v8, LIF1;->a:LJF1;

    invoke-virtual {v8, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    new-instance v10, LXx2;

    new-instance v11, LqL0;

    invoke-virtual {v8, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    sget-object v12, LLH;->x:LLH;

    invoke-direct {v11, v2, v6, v12}, LqL0;-><init>(LXD0;ZLte0;)V

    invoke-direct {v10, v9, v11}, LXx2;-><init>(LXD0;LqL0;)V

    invoke-static {v10}, LCg2;->i(LXx2;)V

    const-string v2, "colors"

    sget-object v9, LI;->g:LI;

    iget-object v11, v10, LXx2;->d:Ljava/lang/Object;

    check-cast v11, Ljava/util/LinkedHashMap;

    new-instance v12, LbD;

    sget-object v13, Lme;->a:LGV0;

    new-instance v13, Lkotlin/Pair;

    invoke-virtual {v8, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v14

    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v14, Lme;->a:LGV0;

    invoke-virtual {v14, v13}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lje;

    if-nez v13, :cond_0

    sget-object v13, LLH;->y:LLH;

    new-instance v15, Lje;

    new-instance v6, LqL0;

    invoke-virtual {v8, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    const/4 v7, 0x0

    invoke-direct {v6, v1, v7, v13}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v1, 0x0

    invoke-direct {v15, v6, v1}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v13, v15

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_2

    :cond_0
    :goto_0
    invoke-direct {v12, v2, v13, v9}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v11, v2, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "locations"

    sget-object v2, LI;->h:LI;

    iget-object v6, v10, LXx2;->d:Ljava/lang/Object;

    check-cast v6, Ljava/util/LinkedHashMap;

    new-instance v7, LbD;

    new-instance v9, Lkotlin/Pair;

    invoke-virtual {v8, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v11

    sget-object v12, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v9, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v14, v9}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lje;

    const/4 v11, 0x1

    if-nez v9, :cond_1

    sget-object v9, LLH;->z:LLH;

    new-instance v13, Lje;

    new-instance v15, LqL0;

    move-object/from16 v16, v5

    invoke-virtual {v8, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    invoke-direct {v15, v5, v11, v9}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v5, 0x0

    invoke-direct {v13, v15, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v9, v13

    goto :goto_1

    :cond_1
    move-object/from16 v16, v5

    :goto_1
    invoke-direct {v7, v1, v9, v2}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v6, v1, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "startPoint"

    sget-object v2, LI;->i:LI;

    iget-object v5, v10, LXx2;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/LinkedHashMap;

    new-instance v6, LbD;

    new-instance v7, Lkotlin/Pair;

    invoke-virtual {v8, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-direct {v7, v9, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v14, v7}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lje;

    if-nez v7, :cond_2

    sget-object v7, LLH;->A:LLH;

    new-instance v9, Lje;

    new-instance v13, LqL0;

    invoke-virtual {v8, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v15

    invoke-direct {v13, v15, v11, v7}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v7, 0x0

    invoke-direct {v9, v13, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v7, v9

    :cond_2
    invoke-direct {v6, v1, v7, v2}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v5, v1, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "endPoint"

    sget-object v2, LI;->j:LI;

    iget-object v5, v10, LXx2;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/LinkedHashMap;

    new-instance v6, LbD;

    new-instance v7, Lkotlin/Pair;

    invoke-virtual {v8, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    invoke-direct {v7, v9, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v14, v7}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lje;

    if-nez v7, :cond_3

    sget-object v7, LLH;->B:LLH;

    new-instance v9, Lje;

    new-instance v13, LqL0;

    invoke-virtual {v8, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-direct {v13, v3, v11, v7}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v7, 0x0

    invoke-direct {v9, v13, v7}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v7, v9

    :cond_3
    invoke-direct {v6, v1, v7, v2}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v5, v1, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "borderRadii"

    sget-object v2, LI;->k:LI;

    iget-object v3, v10, LXx2;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    new-instance v5, LbD;

    new-instance v6, Lkotlin/Pair;

    invoke-virtual {v8, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    invoke-direct {v6, v7, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v14, v6}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lje;

    if-nez v6, :cond_4

    sget-object v6, LLH;->C:LLH;

    new-instance v7, Lje;

    new-instance v9, LqL0;

    invoke-virtual {v8, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-direct {v9, v4, v11, v6}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v4, 0x0

    invoke-direct {v7, v9, v4}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v6, v7

    :cond_4
    invoke-direct {v5, v1, v6, v2}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v3, v1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "dither"

    sget-object v2, LI;->l:LI;

    iget-object v3, v10, LXx2;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    new-instance v4, LbD;

    new-instance v5, Lkotlin/Pair;

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-direct {v5, v6, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v14, v5}, LGV0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lje;

    if-nez v5, :cond_5

    sget-object v5, LLH;->D:LLH;

    new-instance v6, Lje;

    new-instance v7, LqL0;

    invoke-virtual {v8, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-direct {v7, v0, v11, v5}, LqL0;-><init>(LXD0;ZLte0;)V

    const/4 v5, 0x0

    invoke-direct {v6, v7, v5}, Lje;-><init>(LzF0;Lmg2;)V

    move-object v5, v6

    :cond_5
    invoke-direct {v4, v1, v5, v2}, LbD;-><init>(Ljava/lang/String;Lje;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v3, v1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v10}, LXx2;->D()LTn2;

    move-result-object v0

    move-object/from16 v1, v16

    invoke-virtual {v1, v0}, LXw;->j(LTn2;)V

    invoke-virtual {v1}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method
